// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class DfTesterToken {
    public static final String RESOURCE = "r_Testers Token";
    static final String NAME = "Tester's Token";
    static final long MAX_PASS_MS = 3000L;
    static final long VERIFY_MS = 15000L;
    static boolean giveNew = true;
    static boolean useOn = true;
    static boolean testNoGold = false;
    static int gold = 1000000;
    static String file = System.getProperty("dfhost.testerToken.file", "../tester_token.properties");
    static String ledgerFile = System.getProperty("dfhost.testerToken.ledger", "../tester_token_ledger.txt");
    static long fileStamp = -1L;
    static long nextFileCheck = 0L;
    static int tokenType = -2;
    static int goldType = -2;
    static boolean newCharDone = false;
    static int used = 0;
    static int failed = 0;
    static int refused = 0;
    static int givenByGm = 0;
    static final Map<String, Pending> pending = new LinkedHashMap<String, Pending>();
    static final Map<String, String> ledger = new HashMap<String, String>();
    static boolean ledgerLoaded = false;
    static final String[] DETAILS = new String[]{"/testertoken First Last   gives one Tester's Token to an online player (also: /give \"r_Testers Token\" First Last)", "/testertoken              shows the state (new characters get one: giveNew; tokens used / failed)", "Double-clicking the token maxes the character (every skill, spell, attribute) and puts 1,000,000 gold in the bank; one use; bound (no drop / trade / bank / sell / loot)."};

    private DfTesterToken() {
    }

    static boolean bool(Properties properties, String string, boolean bl) {
        String string2 = properties.getProperty(string, System.getProperty("dfhost.testerToken." + string));
        return string2 == null ? bl : !"false".equalsIgnoreCase(string2.trim());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void readConfig(boolean bl) {
        long l;
        File file = new File(DfTesterToken.file);
        long l2 = l = file.exists() ? file.lastModified() : 0L;
        if (!bl && l == fileStamp) {
            return;
        }
        fileStamp = l;
        Properties properties = new Properties();
        if (l != 0L) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    properties.load(fileInputStream);
                }
                finally {
                    fileInputStream.close();
                }
            }
            catch (Exception exception) {
                DfTesterToken.log("could not read " + file + ": " + exception);
            }
        }
        giveNew = DfTesterToken.bool(properties, "giveNew", true);
        useOn = DfTesterToken.bool(properties, "use", true);
        testNoGold = DfTesterToken.bool(properties, "testNoGold", false);
        try {
            gold = Integer.parseInt(properties.getProperty("gold", System.getProperty("dfhost.testerToken.gold", "1000000")).trim());
        }
        catch (NumberFormatException numberFormatException) {
            gold = 1000000;
        }
        if (gold < 0) {
            gold = 0;
        }
        DfTesterToken.log("config (" + (l != 0L ? file.getPath() : "no file " + file.getPath() + ", -D / defaults") + "): giveNew=" + giveNew + " use=" + useOn + " gold=" + gold + (testNoGold ? " testNoGold=true (TEST: no gold is created)" : ""));
    }

    static int tokenType() {
        if (tokenType == -2) {
            tokenType = hsj.bvJ().getType(RESOURCE);
        }
        return tokenType;
    }

    static int goldType() {
        if (goldType == -2) {
            goldType = hsj.bvJ().getType("r_Gold");
        }
        return goldType;
    }

    static String key(SFGUID sFGUID) {
        return sFGUID.getObjectSpaceGUID() + "." + sFGUID.getObjectGUID();
    }

    static void log(String string) {
        try {
            HostBridge.hostLog("[testertoken] " + string);
        }
        catch (Throwable throwable) {
            dkh.c((int)3, (String)"DfTesterToken", (String)string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void loadLedger() {
        if (ledgerLoaded) {
            return;
        }
        ledgerLoaded = true;
        File file = new File(ledgerFile);
        if (!file.exists()) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));
            try {
                String string;
                while ((string = bufferedReader.readLine()) != null) {
                    String[] stringArray = string.trim().split("\\s+");
                    if (stringArray.length < 3) continue;
                    ledger.put(stringArray[2], stringArray[1]);
                }
            }
            finally {
                bufferedReader.close();
            }
            DfTesterToken.log("ledger " + file.getPath() + ": " + ledger.size() + " token(s) known");
        }
        catch (Exception exception) {
            DfTesterToken.log("could not read the ledger " + file + ": " + exception);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static boolean ledger(String string, String string2, String string3) {
        try {
            File file = new File(ledgerFile);
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                String string4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'").format(new Date(System.currentTimeMillis() - (long)TimeZone.getDefault().getOffset(System.currentTimeMillis())));
                fileOutputStream.write((string4 + " " + string + " " + string2 + " " + string3 + "\n").getBytes("UTF-8"));
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
            }
            finally {
                fileOutputStream.close();
            }
            ledger.put(string2, string);
            return true;
        }
        catch (Exception exception) {
            DfTesterToken.log("LEDGER WRITE FAILED (" + string + " " + string2 + " " + string3 + "): " + exception);
            return false;
        }
    }

    static void syncNewChar() {
        try {
            Map map2 = hsj.bwo();
            int n = DfTesterToken.tokenType();
            if (map2 == null || n <= 0) {
                if (!newCharDone) {
                    DfTesterToken.log("the item r_Testers Token is not in the resource tree - nothing is given to new characters");
                }
                newCharDone = true;
                return;
            }
            ft ft2 = (ft)map2.get("new_char");
            ArrayList<ft> arrayList = new ArrayList<ft>();
            boolean bl = false;
            if (ft2 != null) {
                for (ft ft3 : ft2) {
                    if (ft3 != null && ft3.ResourceType == n) {
                        bl = true;
                        continue;
                    }
                    if (ft3 == null) continue;
                    arrayList.add(ft3);
                }
            }
            if (giveNew) {
                ft ft4 = new ft();
                ft4.ResourceType = n;
                ft4.jW = 1;
                arrayList.add(ft4);
            }
            if (bl != giveNew) {
                map2.put("new_char", arrayList.toArray(new ft[arrayList.size()]));
                DfTesterToken.log("new characters " + (giveNew ? "get" : "no longer get") + " a " + NAME + " (new_char equipment: " + arrayList.size() + " item(s))");
            }
            newCharDone = true;
        }
        catch (Throwable throwable) {
            newCharDone = true;
            DfTesterToken.log("new_char equipment could not be changed: " + throwable);
        }
    }

    public static ayz onUse(yr yr2, int n, ayz ayz2) {
        try {
            if (ayz2 == null || ayz2.caC() != 9239 || !(ayz2 instanceof ghu)) {
                return ayz2;
            }
            int n2 = DfTesterToken.tokenType();
            if (n2 <= 0 || !ayz2.SourceObjectGUID.equalsObjectSpace(yr2.GUID)) {
                return ayz2;
            }
            kof kof2 = yr2.MessageDelegator.br(ayz2.SourceObjectGUID);
            if (!(kof2 instanceof beo)) {
                return ayz2;
            }
            beo beo2 = (beo)kof2;
            gxu gxu2 = (gxu)beo2.eR().rK();
            buk buk2 = gxu2.e(((ghu)ayz2).hoB);
            if (buk2 == null || buk2.br() != n2) {
                return ayz2;
            }
            String string = DfTesterToken.use(beo2, gxu2, buk2);
            if (ayz2.Cq()) {
                DfTesterToken.reply(yr2, ayz2, string == null);
            }
            return null;
        }
        catch (Throwable throwable) {
            DfTesterToken.log("use hook failed: " + throwable);
            return ayz2;
        }
    }

    static void reply(yr yr2, ayz ayz2, boolean bl) {
        try {
            aw aw2 = (aw)yr2.MessageDelegator.a(9219, yr2.GUID, ayz2.cC());
            aw2.bu = ayz2.bu;
            aw2.bt = ayz2.bt;
            aw2.bs = bl;
            yr2.MessageDelegator.w((SFMessageBase)aw2);
        }
        catch (Throwable throwable) {
            DfTesterToken.log("reply failed: " + throwable);
        }
    }

    static String use(beo beo2, gxu gxu2, buk buk2) {
        Object object;
        jis jis2 = beo2.Kw();
        String string = jis2 == null ? String.valueOf(beo2.getGUID()) : jis2.kQ();
        int n = beo2.getGUID().getObjectSpaceGUID();
        String string2 = DfTesterToken.key(buk2.getGUID());
        DfTesterToken.loadLedger();
        String string3 = null;
        String string4 = ledger.get(string2);
        if (!useOn) {
            string3 = "The Tester's Token cannot be used on this server right now.";
        } else if (pending.containsKey(string2)) {
            string3 = "Your Tester's Token is already being used - one moment.";
        } else if (DfTesterToken.busyChar(n)) {
            string3 = "You are already using a Tester's Token - one moment.";
        } else {
            if ("USED".equals(string4) || "DONE".equals(string4)) {
                boolean bl = gxu2.ccX().ix(buk2.getGUID()) && gxu2.it(buk2.getGUID());
                ++refused;
                DfTesterToken.log("REFUSED " + string + " (M=" + n + "): token " + string2 + " was already redeemed (" + string4 + ")" + (bl ? ", stale token removed" : ""));
                DfTesterToken.say(jis2, "This Tester's Token was already redeemed" + (bl ? " and has been removed" : "") + ". Ask a GM if something is missing.", true);
                return "redeemed";
            }
            if (!gxu2.ccX().ix(buk2.getGUID())) {
                string3 = "Your Tester's Token is busy (an inventory action is in progress). Try again in a moment.";
            } else if (beo2.KB()) {
                string3 = "You cannot use the Tester's Token right now.";
            }
        }
        gxu gxu3 = null;
        hty hty2 = null;
        if (string3 == null) {
            object = beo2.yg();
            hty2 = object instanceof hnd ? ((hnd)((Object)object)).bsI() : null;
            gxu gxu4 = gxu3 = hty2 == null || hty2.eR() == null ? null : (gxu)hty2.eR().rK();
            if (gxu3 == null || DfTesterToken.goldType() <= 0) {
                string3 = "Your bank is not available right now. Your Tester's Token was not used; try again in a moment.";
            } else if (gold > 0 && gxu3.ccW().aoX().size() >= 1990) {
                string3 = "Your bank is full. Make room in your bank, then use the Tester's Token again (it was not used).";
            }
        }
        if (string3 != null) {
            ++refused;
            DfTesterToken.say(jis2, string3, true);
            DfTesterToken.log("REFUSED " + string + " (M=" + n + ") token " + string2 + ": " + string3);
            return string3;
        }
        if (!DfTesterToken.ledger("USED", string2, "M=" + n + " " + string.replace(' ', '_'))) {
            ++refused;
            DfTesterToken.say(jis2, "The Tester's Token could not be used (server ledger error). It was not used; please tell a GM.", true);
            return "ledger";
        }
        object = new Pending();
        ((Pending)object).key = string2;
        ((Pending)object).who = string;
        ((Pending)object).m = n;
        ((Pending)object).token = buk2.getGUID();
        ((Pending)object).body = beo2;
        ((Pending)object).bank = gxu3;
        ((Pending)object).bankBefore = gxu3.ccY().sN(DfTesterToken.goldType());
        ((Pending)object).at = System.currentTimeMillis();
        pending.put(string2, (Pending)object);
        try {
            DfMaxOut.Start start = DfMaxOut.start(beo2);
            ((Pending)object).maxStart = start.toString();
            ((Pending)object).maxPending = true;
            ((Pending)object).maxAt = ((Pending)object).at + 3000L;
        }
        catch (Throwable throwable) {
            ((Pending)object).maxStart = "max-out pass 1 failed: " + throwable;
            DfTesterToken.log(string + ": " + ((Pending)object).maxStart);
        }
        if (gold > 0 && !testNoGold) {
            try {
                DfTesterToken.createIn(beo2, hty2.getGUID(), DfTesterToken.goldType(), gold);
            }
            catch (Throwable throwable) {
                DfTesterToken.log(string + ": gold creation failed: " + throwable);
            }
        }
        DfTesterToken.say(jis2, "Your Tester's Token is working: every skill, spell and attribute goes to its maximum" + (gold > 0 ? " and " + DfTesterToken.money(gold) + " gold goes to your bank" : "") + ".", false);
        return null;
    }

    static boolean busyChar(int n) {
        for (Pending pending : DfTesterToken.pending.values()) {
            if (pending.m != n) continue;
            return true;
        }
        return false;
    }

    static void createIn(beo beo2, SFGUID sFGUID, int n, int n2) throws Exception {
        ft ft2 = new ft();
        ft2.ResourceType = n;
        ft2.jW = n2;
        Method method = DfStaffCommands.createMethod(beo2);
        if (method == null) {
            throw new IllegalStateException("no item creation method on beo");
        }
        method.setAccessible(true);
        method.invoke((Object)beo2, sFGUID, new ft[]{ft2}, Boolean.FALSE, Boolean.FALSE);
    }

    public static void tick() {
        long l = System.currentTimeMillis();
        if (l >= nextFileCheck) {
            nextFileCheck = l + 10000L;
            boolean bl = fileStamp == -1L;
            boolean bl2 = giveNew;
            DfTesterToken.readConfig(bl);
            if (bl) {
                DfTesterToken.loadLedger();
            }
            if (bl || bl2 != giveNew) {
                newCharDone = false;
            }
        }
        if (!newCharDone) {
            DfTesterToken.syncNewChar();
        }
        if (pending.isEmpty()) {
            return;
        }
        Iterator<Pending> iterator = pending.values().iterator();
        while (iterator.hasNext()) {
            Pending pending = iterator.next();
            try {
                if (!DfTesterToken.step(pending, l)) continue;
                iterator.remove();
            }
            catch (Throwable throwable) {
                DfTesterToken.log(pending.who + ": tick failed: " + throwable);
            }
        }
    }

    static boolean step(Pending pending, long l) {
        boolean bl;
        boolean bl2;
        boolean bl3 = bl2 = pending.body.Kw() != null && pending.body.getMessageDelegator() != null;
        if (pending.maxPending && !bl2) {
            pending.maxPending = false;
            pending.maxStart = pending.maxStart + "; pass 2 skipped (the character left the world)";
        }
        if (pending.maxPending && l >= pending.maxAt && bl2) {
            pending.maxPending = false;
            try {
                pending.maxStart = pending.maxStart + "; " + DfMaxOut.finish(pending.body);
            }
            catch (Throwable throwable) {
                pending.maxStart = pending.maxStart + "; pass 2 failed: " + throwable;
            }
        }
        int n = -1;
        try {
            n = pending.bank.ccY().sN(DfTesterToken.goldType());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        boolean bl4 = bl = gold <= 0 || n >= 0 && (long)n >= (long)pending.bankBefore + (long)gold;
        if (bl && pending.done == null) {
            boolean bl5 = false;
            try {
                gxu gxu2 = (gxu)pending.body.eR().rK();
                if (gxu2.e(pending.token) == null) {
                    bl5 = true;
                } else if (gxu2.ccX().ix(pending.token)) {
                    bl5 = gxu2.it(pending.token);
                }
            }
            catch (Throwable throwable) {
                DfTesterToken.log(pending.who + ": token removal failed: " + throwable);
            }
            if (!bl5 && l - pending.at < 15000L) {
                return false;
            }
            DfTesterToken.ledger("DONE", pending.key, "M=" + pending.m + " " + pending.who.replace(' ', '_') + (bl5 ? "" : " token-not-removed"));
            pending.done = "bank gold " + pending.bankBefore + " -> " + n + " (+" + gold + "); token " + (bl5 ? "removed" : "NOT removed (still blocked by the ledger)") + " after " + (l - pending.at) + " ms";
            pending.bankAfter = n;
        }
        if (pending.done != null && !pending.maxPending) {
            ++used;
            DfTesterToken.log("USED by " + pending.who + " (M=" + pending.m + ") token " + pending.key + ": " + pending.maxStart + "; " + pending.done + "; " + (l - pending.at) + " ms");
            DfTesterToken.say(pending.body.Kw(), "Your character is maxed out" + (gold > 0 ? " and " + DfTesterToken.money(gold) + " gold is in your bank (bank gold now " + DfTesterToken.money(pending.bankAfter) + ")" : "") + ". The " + NAME + " is used up. Have fun testing!", false);
            return true;
        }
        if (pending.done != null) {
            return false;
        }
        if (l - pending.at >= 15000L) {
            ++failed;
            DfTesterToken.ledger("FAILED", pending.key, "M=" + pending.m + " " + pending.who.replace(' ', '_') + " bank " + pending.bankBefore + "->" + n);
            DfTesterToken.log("FAILED for " + pending.who + " (M=" + pending.m + ") token " + pending.key + ": the gold did not arrive in the bank within " + 15L + " s (bank gold " + pending.bankBefore + " -> " + n + "); token KEPT; " + pending.maxStart);
            DfTesterToken.say(bl2 ? pending.body.Kw() : null, "The gold could not be put into your bank (is it full?). Your Tester's Token was NOT used up - make room and use it again, or ask a GM.", true);
            return true;
        }
        return false;
    }

    static void command(DfChatCommands.Ctx ctx) throws Exception {
        jis jis2;
        String string = ctx.rest(0);
        if (string.length() == 0) {
            ctx.say("Tester's Token: new characters get one: " + giveNew + "; use enabled: " + useOn + "; gold per token: " + DfTesterToken.money(gold) + "; used " + used + ", failed " + failed + ", refused " + refused + ", given by GMs " + givenByGm + (pending.isEmpty() ? "" : ", in progress " + pending.size()) + ".");
            ctx.say("Usage: /testertoken <First Last>   (gives one token to an online player)");
            return;
        }
        int n = DfTesterToken.tokenType();
        if (n <= 0) {
            ctx.error("The item r_Testers Token is not in this server's data.");
            return;
        }
        jis jis3 = jis2 = DfChatCommands.norm(string).equalsIgnoreCase(DfChatCommands.norm(ctx.pso.kQ())) ? ctx.pso : DfChatCommands.findPlayer(string);
        if (jis2 == null) {
            ctx.error("No player '" + (string.length() > 40 ? string.substring(0, 40) : string) + "' is online on this server node (spell the name as First Last).");
            return;
        }
        beo beo2 = DfChatCommands.body(jis2);
        if (beo2 == null) {
            ctx.error(jis2.kQ() + " is not in the world right now.");
            return;
        }
        gxu gxu2 = (gxu)beo2.eR().rK();
        int n2 = gxu2.ccY().sM(n);
        DfTesterToken.createIn(beo2, beo2.getGUID(), n, 1);
        ++givenByGm;
        ctx.say("Gave a Tester's Token to " + jis2.kQ() + (n2 > 0 ? " (they already had " + n2 + ")" : "") + ".");
        if (jis2 != ctx.pso) {
            DfChatCommands.say(jis2, ctx.pso.kQ() + " gave you a " + NAME + ". Double-click it in your backpack.", false);
        }
        DfChatCommands.audit("/testertoken by " + ctx.pso.kQ() + " (level " + ctx.level + ", M=" + ctx.pso.getGUID().getObjectSpaceGUID() + ") to " + jis2.kQ() + " (M=" + jis2.getGUID().getObjectSpaceGUID() + ")" + (n2 > 0 ? " had " + n2 : ""));
        DfTesterToken.log("given by " + ctx.pso.kQ() + " to " + jis2.kQ() + " (M=" + jis2.getGUID().getObjectSpaceGUID() + ")");
    }

    public static String report() {
        return "testertoken: giveNew=" + giveNew + " use=" + useOn + " gold=" + gold + " used=" + used + " failed=" + failed + " refused=" + refused + " gm=" + givenByGm + " pending=" + pending.size();
    }

    static void say(jis jis2, String string, boolean bl) {
        if (jis2 != null) {
            DfChatCommands.say(jis2, string, bl);
        }
    }

    static String money(long l) {
        return String.format("%,d", l);
    }

    static final class Pending {
        String key;
        String who;
        int m;
        SFGUID token;
        beo body;
        gxu bank;
        int bankBefore;
        long at;
        long maxAt;
        boolean maxPending;
        String maxStart;
        String done;
        int bankAfter;

        Pending() {
        }
    }
}

