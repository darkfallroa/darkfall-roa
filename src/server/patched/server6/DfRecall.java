






















import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$Races;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfRecall {
    public static final int ROA_CAPITAL=1073538612;
    static final String[] TYPES = {"bind", "house", "capital"};
    static final String[] LABEL = {"your bindstone", "your house", "your capital"};
    static final double CHANNEL = dbl("dfhost.recall.channelSeconds", 10);
    static final double COMBAT = dbl("dfhost.recall.combatSeconds", 30);
    static final double MOVE_TOLERANCE = dbl("dfhost.recall.moveTolerance", 1.5);
    static final long[] COOLDOWN = {(long) (dbl("dfhost.recall.cooldown.bind", 600) * 1000), (long) (dbl("dfhost.recall.cooldown.house", 600) * 1000),
            (long) (dbl("dfhost.recall.cooldown.capital", 3600) * 1000)};
    static final File FILE = new File(System.getProperty("dfhost.recall.file", "../recall_cooldowns.properties"));

    static final Map CAPITALS = new HashMap();

    static {
        CAPITALS.put("DF_RACE_HUMAN_ENUM", System.getProperty("dfhost.recall.capital.human", "Sanguine"));
        CAPITALS.put("DF_RACE_DWARF_ENUM", System.getProperty("dfhost.recall.capital.dwarf", "Ymir's Tear"));
        CAPITALS.put("DF_RACE_ALFAR_ENUM", System.getProperty("dfhost.recall.capital.alfar", "Shoal"));
        CAPITALS.put("DF_RACE_MAHIRIM_ENUM", System.getProperty("dfhost.recall.capital.mahirim", "Red Moon"));
        CAPITALS.put("DF_RACE_MIRDAIN_ENUM", System.getProperty("dfhost.recall.capital.mirdain", "Charybdis"));
        CAPITALS.put("DF_RACE_ORK_ENUM", System.getProperty("dfhost.recall.capital.ork", "Flaming Skull"));
    }

    static final class Channel {
        beo player;
        jis pso;
        int type;
        long start;
        SFVector3 from;
        SFVector3 dest;
        String where;
        cgs nativeRequest;
        double seconds = CHANNEL;
        float nativeHealth;
    }


    static final Map lastUse = new HashMap();

    static final Map lastCombat = new HashMap();
    static final Map lastHealth = new HashMap();
    static final Map channels = new HashMap();
    static boolean loaded = false;
    static long nextPoll = 0;
    static int done = 0, refused = 0, cancelled = 0;

    private DfRecall() {
    }

    static double dbl(String key, double def) {
        try {
            return Double.parseDouble(System.getProperty(key, String.valueOf(def)));
        } catch (NumberFormatException e) {
            return def;
        }
    }




    public static final int CODE_STATUS = -0x52430001, CODE_CANCEL = -0x52430002, CODE_CAPITAL = -0x52430003;



    public static final int CODE_RELEASE = -0x52430004;
    public static final int CODE_SYNC_COOLDOWNS = -0x52430005;

    public static boolean isRequestCode(int skill) {
        return skill == arc.aQB || skill == arc.aQE || skill == CODE_STATUS || skill == CODE_CANCEL || skill == CODE_CAPITAL
                || skill == CODE_RELEASE || ((skill == CODE_SYNC_COOLDOWNS || skill == ROA_CAPITAL) && "roa64".equals(System.getProperty("dfhost.clientProfile")));
    }





    public static String forward(Object message) {
        if (!(message instanceof cmt)) return "recall: not a chat line: " + message;
        cmt c = (cmt) message;
        Map clients = chatClients();
        Object f = clients == null || c.cC() == null ? null : clients.get(bvd.i(bvd.cXO, c.cC().getNodeID()));
        if (!(f instanceof ffj) || ((ffj) f).mu == null) return "recall: no chat client record for " + c.cC();
        String own = DfOwnership.denyChat(c, f, "recall");
        if (own != null) return own;
        String[] w = c.dNk.trim().toLowerCase().split(" +");
        String what = w.length > 1 ? w[1] : "status";
        int code = what.startsWith("bind") ? arc.aQB : what.startsWith("house") ? arc.aQE : what.startsWith("cap") ? CODE_CAPITAL
                : what.equals("cancel") || what.equals("stop") ? CODE_CANCEL : what.equals("release") ? CODE_RELEASE : CODE_STATUS;
        Object ccs = jej.gcl.br(bvd.cWb);
        exv md = ((esw) ccs).getMessageDelegator();
        cgs g = (cgs) md.a(4617, c.cC(), ((ffj) f).mu);
        g.SkillType = code;
        md.w(g);
        return "recall: chat '" + c.dNk.trim() + "' from " + c.cC() + " -> 4617 code " + code + " to " + ((ffj) f).mu;
    }


    public static String handle(Object message) {
        load();
        if (message instanceof cmt) return forward(message);
        if (message instanceof cgs) {
            cgs g = (cgs) message;

            String own = DfOwnership.deny(message, "recall");
            if (own != null) return own;
            kof o = jej.gcl == null ? null : jej.gcl.br(g.alC());
            if (o instanceof jis) o = ((jis) o).bQR();
            if (!(o instanceof beo)) return "recall: cgs target " + g.alC() + " is not a player object or PSO";
            int k = g.SkillType;
            if (k == CODE_SYNC_COOLDOWNS) {
                try {
                    restoreNativeCooldown((beo)o, System.currentTimeMillis());
                } catch (RuntimeException error) {
                    return "recall cooldown display sync failed (recalls remain enabled): " + error;
                }
                return "recall cooldown world-entry sync: character=" + ((beo)o).Kw().getGUID().getObjectSpaceGUID();
            }
            if (k == CODE_RELEASE) return DfGank.release((beo) o);
            beo player = (beo)o;
            boolean nativeSkill = "roa64".equals(System.getProperty("dfhost.clientProfile")) && g.hQ > 0
                    && (k == arc.aQB || k == arc.aQE || k == ROA_CAPITAL);
            String result = request(player, k == arc.aQB ? "bind" : k == arc.aQE ? "house" : k == CODE_CAPITAL || k == ROA_CAPITAL ? "capital" : k == CODE_CANCEL ? "cancel" : "status", nativeSkill ? g : null);
            if (nativeSkill) {
                Channel channel = (Channel)channels.get(Integer.valueOf(player.Kw().getGUID().getObjectSpaceGUID()));
                if (result.startsWith("recall: ") && result.indexOf(" channels ") >= 0 && channel != null) {
                    dfhost.HostBridge.hostLog("recall native start: skill=" + k + " session=" + g.hQ + " seconds=" + channel.seconds);
                } else nativeStop(player, g);
            }
            return result;
        }
        return "recall: unexpected " + message;
    }


    static void nativeStop(beo player, cgs request) {
        if (request == null) return;
        SFGUID source = new SFGUID(player.getGUID().getNodeID(), request.cC().getObjectSpaceGUID(), request.cC().getObjectGUID());
        aow stop = (aow)player.getMessageDelegator().a(4618, source, player.atU().boz());
        stop.SkillType = request.SkillType;
        stop.hQ = request.hQ;
        stop.aNl = true;
        stop.aNm = true;
        player.getMessageDelegator().w(stop);
        dfhost.HostBridge.hostLog("recall native stop: skill=" + stop.SkillType + " session=" + stop.hQ);
    }

    public static String interrupt(Object message) {
        spenefett.gamelogic.message.SFMessageBase base = (spenefett.gamelogic.message.SFMessageBase)message;
        String denied = DfOwnership.deny(message, "recall interrupt");
        if (denied != null) return denied;
        kof object = jej.gcl.br(base.alC());
        if (object instanceof jis) object = ((jis)object).bQR();
        if (!(object instanceof beo)) return "recall interrupt: target is not a player";
        beo player = (beo)object;
        int session = message instanceof aow ? ((aow)message).hQ : ((kas)message).hQ;
        int skill = message instanceof aow ? ((aow)message).SkillType : ((kas)message).SkillType;
        Channel channel = (Channel)channels.get(Integer.valueOf(player.Kw().getGUID().getObjectSpaceGUID()));
        if (channel != null && channel.nativeRequest != null && channel.nativeRequest.hQ == session
                && channel.nativeRequest.SkillType == skill) cancel(channel, "request", "you cancelled the recall");
        return "recall native interrupt: skill=" + skill + " session=" + session;
    }


    public static void action(Object message) {
        if (!(message instanceof cgs)) return;
        cgs g = (cgs) message;
        kof o = jej.gcl == null ? null : jej.gcl.br(g.alC());
        if (!(o instanceof beo)) return;

        String own = DfOwnership.deny(message, "recall action");
        if (own != null) {
            if (DfOwnership.denied <= 20 || DfOwnership.denied % 100 == 0) DfOwnership.log(own);
            return;
        }
        beo player = (beo) o;
        if (player.Kw() == null) return;
        Integer m = new Integer(player.Kw().getGUID().getObjectSpaceGUID());
        Channel ch = (Channel) channels.get(m);
        if (ch != null && !movementSkill(g.SkillType)) cancel(ch, "attack", "you used a skill");
    }

    static boolean movementSkill(int skill) {
        String n = null;
        try {
            n = hsj.bvK().getName(skill);
        } catch (Throwable ignored) {
        }
        if (n == null) return false;
        n = n.toLowerCase();
        return n.equals("s_run") || n.equals("s_sprint") || n.equals("s_jump") || n.equals("s_walk") || n.contains("crouch") || n.contains("swim")
                || n.equals("s_mahirim run");
    }

    public static void tick() {
        long now = System.currentTimeMillis();
        if (now >= nextPoll) {
            nextPoll = now + 500;
            pollCombat(now);
        }
        if (channels.isEmpty()) return;
        for (Iterator it = channels.values().iterator(); it.hasNext();) {
            Channel ch = (Channel) it.next();
            String bad = blocker(ch.player, false);
            if (ch.nativeRequest != null && "armed".equals(bad)) bad = null;
            if (bad == null && ch.player.bu() != null) {
                SFVector3 p = ch.player.bu().getPosition();
                float dx = p.x - ch.from.x, dy = p.y - ch.from.y, dz = p.z - ch.from.z;
                if (Math.sqrt(dx * dx + dy * dy + dz * dz) > MOVE_TOLERANCE) bad = "moved";
            }
            if (bad == null) {
                if (ch.nativeRequest != null) {
                    if (ch.player.aup().q(352) < ch.nativeHealth - .01f) bad = "damage";
                } else {
                    Long c = (Long) lastCombat.get(new Integer(m(ch)));
                    if (c != null && c.longValue() > ch.start) bad = "damage";
                }
            }
            if (bad != null) {
                it.remove();
                cancelled++;
                nativeStop(ch.player, ch.nativeRequest);
                say(ch.pso, "Recall to " + ch.where + " interrupted (" + reason(bad) + ").", "cancel " + TYPES[ch.type] + " " + bad);
                continue;
            }
            if (now - ch.start >= (long) (ch.seconds * 1000)) {
                it.remove();
                teleport(ch, now);
            }
        }
    }



    static String request(beo player, String what) {
        return request(player, what, null);
    }

    static String request(beo player, String what, cgs nativeRequest) {
        jis pso = player.Kw();
        if (pso == null) return "recall: player " + player.getGUID() + " has no PSO";
        int m = pso.getGUID().getObjectSpaceGUID();
        if (what.equals("status")) {
            say(pso, null, status(player, pso, m));
            return "recall: status for " + m;
        }
        if (what.equals("cancel")) {
            Channel ch = (Channel) channels.remove(new Integer(m));
            if (ch != null) {
                cancelled++;
                nativeStop(ch.player, ch.nativeRequest);
                say(pso, "Recall cancelled.", "cancel " + TYPES[ch.type] + " request");
            } else {
                say(pso, null, "cancel none");
            }
            return "recall: cancel for " + m;
        }
        int type = what.startsWith("bind") ? 0 : what.startsWith("house") ? 1 : what.startsWith("cap") ? 2 : -1;
        if (type < 0) {
            say(pso, "Usage: !recall bind | house | capital | status | cancel", "refused ? unknown");
            return "recall: unknown '" + what + "' from " + m;
        }
        if (channels.containsKey(new Integer(m))) return refuse(pso, type, "busy", "you are already recalling");
        long now = System.currentTimeMillis();
        long left = remaining(player, m, type, now);
        if (left > 0) return refuse(pso, type, "cooldown " + (left + 999) / 1000, "it is ready again in " + clock((left + 999) / 1000));
        String bad = blocker(player, true);

        if (nativeRequest != null && "armed".equals(bad)) bad = null;
        if (bad != null) return refuse(pso, type, bad, reason(bad));
        Long c = (Long) lastCombat.get(new Integer(m));
        if (nativeRequest == null && c != null && now - c.longValue() < (long) (COMBAT * 1000)) {
            long wait = ((long) (COMBAT * 1000) - (now - c.longValue()) + 999) / 1000;
            return refuse(pso, type, "combat " + wait, "you were in combat; wait " + wait + " s");
        }
        Channel ch = new Channel();
        ch.player = player;
        ch.pso = pso;
        ch.type = type;
        ch.start = now;
        SFVector3 position = player.bu() == null ? new SFVector3() : player.bu().getPosition();
        ch.from = new SFVector3(position.x, position.y, position.z);
        ch.nativeRequest = nativeRequest;
        if (nativeRequest != null) {
            kor skill = player.aty().jm(nativeRequest.SkillType);
            ch.seconds = dfhost.proxy.Roa64RecallTiming.duration(skill == null ? 100 : skill.cdw());
            ch.nativeHealth = player.aup().q(352);
        }
        String[] where = new String[1];
        ch.dest = destination(pso, type, where);
        ch.where = where[0];
        if (ch.dest == null) return refuse(pso, type, type == 1 ? "no-house" : "no-destination", where[0]);
        channels.put(new Integer(m), ch);
        say(pso, "Recalling to " + ch.where + " in " + (int)ch.seconds + " s - stand still.", "start " + TYPES[type] + " " + (int)ch.seconds);
        return "recall: " + m + " channels " + TYPES[type] + " to " + ch.where + " " + ch.dest;
    }

    static String refuse(jis pso, int type, String code, String why) {
        refused++;
        say(pso, "Cannot recall to " + LABEL[type] + ": " + why + ".", "refused " + TYPES[type] + " " + code);
        return "recall: refused " + TYPES[type] + " for " + pso.getGUID().getObjectSpaceGUID() + ": " + code;
    }

    static void cancel(Channel ch, String code, String why) {
        channels.remove(new Integer(m(ch)));
        cancelled++;
        nativeStop(ch.player, ch.nativeRequest);
        say(ch.pso, "Recall to " + ch.where + " interrupted (" + why + ").", "cancel " + TYPES[ch.type] + " " + code);
    }

    static int m(Channel ch) {
        return ch.pso.getGUID().getObjectSpaceGUID();
    }


    static String blocker(beo player, boolean initial) {
        if (player.bu() == null || player.iH() == null || player.iH().LI() == null) return "no-body";
        keb s = player.iH().LI();
        if (!s.isAlive()) return "dead";
        if (s.bXY()) return "mounted";
        if (s.aYH() == 7 || s.bYc()) return "swimming";
        if (s.bXU()) return "climbing";
        if (s.bXK() == 2 || s.bXK() == 3) return "armed";
        return null;
    }

    static String reason(String code) {
        if (code.equals("dead")) return "you are dead";
        if (code.equals("mounted")) return "dismount first";
        if (code.equals("swimming")) return "not while swimming";
        if (code.equals("climbing")) return "not while climbing";
        if (code.equals("armed")) return "sheathe your weapon or spell first";
        if (code.equals("moved")) return "you moved";
        if (code.equals("damage")) return "you took damage";
        if (code.equals("no-body")) return "your character is not in the world";
        return code;
    }



    static SFVector3 destination(jis pso, int type, String[] where) {
        if (type == 0) {
            kpe k = pso.bRd();
            SFVector3 p = k == null ? null : k.aGL();
            where[0] = "your bindstone";
            if (p == null || (p.x == 0f && p.y == 0f && p.z == 0f)) {
                where[0] = "you are not bound to a bindstone";
                return null;
            }
            return new SFVector3(p);
        }
        if (type == 1) {
            icm h = pso.bRB();
            if (h == null || h.bBq() == null || h.bBp() == null) {
                where[0] = "you do not own a house";
                return null;
            }
            where[0] = "your house";
            return new SFVector3(h.bBp());
        }
        String race = raceName(pso);
        String stone = (String) CAPITALS.get(race);
        if (stone == null) {
            where[0] = "your race has no capital (" + race + ")";
            return null;
        }
        where[0] = stone;
        SFVector3 p = bindstoneSpawn(stone);
        if (p == null) where[0] = "the bindstone of " + stone + " is not loaded on this server";
        return p;
    }

    static String raceName(jis pso) {
        Object[] v = SFDarkfallConstants$Races.class.getEnumConstants();
        int r = pso.uw();
        return r >= 0 && r < v.length ? v[r].toString() : "race " + r;
    }


    static SFVector3 bindstoneSpawn(String name) {
        try {
            Object bi = jej.gcl.br(bvd.cWz);
            java.lang.reflect.Field f = bi.getClass().getDeclaredField("cn");
            f.setAccessible(true);
            Map stones = (Map) f.get(bi);
            for (Iterator it = stones.values().iterator(); it.hasNext();) {
                jxq s = (jxq) it.next();
                if (name.equalsIgnoreCase(s.wC()) && s.tj() != null) return new SFVector3(s.tj());
            }
        } catch (Throwable e) {
            dkh.c(5, "DfRecall", "bindstoneSpawn(" + name + ") " + e);
        }
        return null;
    }



    static void teleport(Channel ch, long now) {
        nativeStop(ch.player, ch.nativeRequest);
        arw session = ch.player.yg();
        if (session == null) {
            say(ch.pso, "Recall failed: no session.", "cancel " + TYPES[ch.type] + " no-session");
            return;
        }
        bts b = (bts) ch.player.getMessageDelegator().a(11052, ch.player.getGUID(), session.getGUID());
        b.a(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        b.Position = ch.dest;
        b.cQt = ch.type == 0;
        int m = m(ch);
        long[] t = uses(m);
        t[ch.type] = now;
        save();
        done++;
        say(ch.pso, "Recalled to " + ch.where + ".", "done " + TYPES[ch.type] + " " + cooldown(ch.player, ch.type) / 1000);
        dkh.c(3, "DfRecall", "recall " + TYPES[ch.type] + " of " + m + " to " + ch.where + " " + ch.dest + " (done=" + done + ")");
        ((esw) session).receiveMessage(b);
    }




    static void pollCombat(long now) {
        Map clients = chatClients();
        if (clients == null) return;
        for (Iterator it = clients.values().iterator(); it.hasNext();) {
            Object f = it.next();
            if (!(f instanceof ffj)) continue;
            ffj c = (ffj) f;
            if (c.mu == null || c.kT == null) continue;
            kof o = jej.gcl.br(c.mu);
            if (!(o instanceof beo)) continue;
            beo p = (beo) o;
            Integer m = new Integer(c.kT.getObjectSpaceGUID());
            float h;
            try {
                h = p.aup().q(352);
            } catch (Throwable e) {
                continue;
            }
            Float before = (Float) lastHealth.put(m, new Float(h));
            boolean combat = before != null && h < before.floatValue() - 0.01f;
            keb s = p.iH() == null ? null : p.iH().LI();
            if (s != null && (s.bXK() == 2 || s.bXK() == 3)) combat = true;
            if (combat) lastCombat.put(m, new Long(now));
        }
    }


    static void restoreNativeCooldown(beo player, long now) {
        if (player == null || player.aty() == null
                || player.atU() == null || player.atU().boz() == null || player.Kw() == null) return;
        load();
        int character = player.Kw().getGUID().getObjectSpaceGUID();
        int[] skills = {arc.aQB, arc.aQE,ROA_CAPITAL};
        for (int i = 0; i < skills.length; i++) {
            long left = remaining(player, character, i, now);
            if (left <= 0) continue;
            double begin = Math.max(.001, dfhost.HostBridge.gameTimeSeconds());
            player.aty().bR(skills[i], skills[i]);
            player.aty().b(skills[i], begin, begin + left / 1000.0, skills[i]);
            dfhost.HostBridge.hostLog("recall cooldown restored: character=" + character
                    + " skill=" + skills[i] + " remainingSeconds=" + left / 1000.0);
        }
    }

    static Map chatClients() {
        try {
            Object ccs = jej.gcl.br(bvd.cWb);
            java.lang.reflect.Field f = ccs.getClass().getDeclaredField("dyp");
            f.setAccessible(true);
            return (Map) f.get(ccs);
        } catch (Throwable e) {
            return null;
        }
    }

    static beo playerOfChatClient(SFGUID from) {
        Map clients = chatClients();
        if (clients == null || from == null) return null;
        Object f = clients.get(bvd.i(bvd.cXO, from.getNodeID()));
        if (!(f instanceof ffj) || ((ffj) f).mu == null) return null;
        kof o = jej.gcl.br(((ffj) f).mu);
        return o instanceof beo ? (beo) o : null;
    }



    static long[] uses(int m) {
        long[] t = (long[]) lastUse.get(new Integer(m));
        if (t == null) {
            t = new long[3];
            lastUse.put(new Integer(m), t);
        }
        return t;
    }

    static long cooldown(beo player, int type) {
        if(type==2 && "roa64".equals(System.getProperty("dfhost.clientProfile"))
                && System.getProperty("dfhost.recall.cooldown.capital")==null) {
            int alignment=player.aup().jv(1296);
            return (alignment>=1000?1800L:alignment>=750?3600L:alignment>=200?7200L:14400L)*1000;
        }
        if (type < 2 && "roa64".equals(System.getProperty("dfhost.clientProfile"))
                && System.getProperty("dfhost.recall.cooldown." + TYPES[type]) == null) {
            kor skill = player.aty().jm(type == 0 ? arc.aQB : arc.aQE);
            return Math.round(dfhost.proxy.Roa64RecallTiming.cooldown(skill == null ? 100 : skill.cdw()) * 1000.0);
        }
        return COOLDOWN[type];
    }

    static long remaining(beo player, int m, int type, long now) {
        long t = uses(m)[type];
        if (t <= 0) return 0;
        long left = t + cooldown(player, type) - now;
        return left > 0 ? left : 0;
    }

    static String status(beo player, jis pso, int m) {
        long now = System.currentTimeMillis();
        icm h = pso.bRB();
        boolean house = h != null && h.bBq() != null && h.bBp() != null;
        Channel ch = (Channel) channels.get(new Integer(m));
        String chan = ch == null ? "none" : TYPES[ch.type] + ":" + Math.max(0, (long) (CHANNEL * 1000) - (now - ch.start) + 999) / 1000;
        return "status bind=" + (remaining(player, m, 0, now) + 999) / 1000 + " house=" + (house ? String.valueOf((remaining(player, m, 1, now) + 999) / 1000) : "-1")
                + " capital=" + (remaining(player, m, 2, now) + 999) / 1000 + " channel=" + chan
                + " cd=" + cooldown(player, 0) / 1000 + "," + cooldown(player, 1) / 1000 + "," + cooldown(player, 2) / 1000;
    }

    static void load() {
        if (loaded) return;
        loaded = true;
        for (Iterator it = CAPITALS.entrySet().iterator(); it.hasNext();) {
            Map.Entry e = (Map.Entry) it.next();
            dkh.c(3, "DfRecall", "capital of " + e.getKey() + " = '" + e.getValue() + "' player spawn " + bindstoneSpawn((String) e.getValue()));
        }
        if (!FILE.isFile()) return;
        Properties p = new Properties();
        try {
            FileInputStream in = new FileInputStream(FILE);
            try {
                p.load(in);
            } finally {
                in.close();
            }
        } catch (Exception e) {
            dkh.c(5, "DfRecall", "load " + FILE + ": " + e);
            return;
        }
        for (Iterator it = p.keySet().iterator(); it.hasNext();) {
            String k = (String) it.next();
            int dot = k.indexOf('.');
            if (dot < 0) continue;
            try {
                int m = Integer.parseInt(k.substring(0, dot));
                String t = k.substring(dot + 1);
                for (int i = 0; i < TYPES.length; i++) if (TYPES[i].equals(t)) uses(m)[i] = Long.parseLong(p.getProperty(k));
            } catch (NumberFormatException ignored) {
            }
        }
    }

    static void save() {
        Properties p = new Properties();
        for (Iterator it = lastUse.entrySet().iterator(); it.hasNext();) {
            Map.Entry e = (Map.Entry) it.next();
            long[] t = (long[]) e.getValue();
            for (int i = 0; i < TYPES.length; i++) if (t[i] > 0) p.setProperty(e.getKey() + "." + TYPES[i], String.valueOf(t[i]));
        }
        try {
            File tmp = new File(FILE.getPath() + ".tmp");
            FileOutputStream out = new FileOutputStream(tmp);
            try {
                p.store(out, "dfhost recall cooldowns: <character id>.<bind|house|capital> = last use, epoch ms (DfRecall)");
            } finally {
                out.close();
            }
            if (FILE.exists() && !FILE.delete()) dkh.c(5, "DfRecall", "could not replace " + FILE);
            if (!tmp.renameTo(FILE)) dkh.c(5, "DfRecall", "could not write " + FILE);
        } catch (Exception e) {
            dkh.c(5, "DfRecall", "save " + FILE + ": " + e);
        }
    }



    static String clock(long s) {
        return s >= 60 ? (s / 60) + " min " + (s % 60) + " s" : s + " s";
    }


    static void say(jis pso, String text, String machine) {
        try {
            if (text != null) pso.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns(text)});
            pso.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns("[recall] " + machine)});
        } catch (Throwable e) {
            dkh.c(5, "DfRecall", "say: " + e);
        }
    }

    public static String report() {
        return "recall: done=" + done + " refused=" + refused + " cancelled=" + cancelled + " channelling=" + channels.size();
    }
}
