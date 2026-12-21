// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class DfChatCommands {
    public static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.chatcmd", "true"));
    public static final String[] TIER_NAMES = new String[]{"Player", "Support", "GM", "Admin"};
    public static final int[] TIER_MIN = new int[]{0, 1, 15, 16};
    public static final int PLAYER = 0;
    public static final int SUPPORT = 1;
    public static final int GM = 2;
    public static final int ADMIN = 3;
    static final Map<String, Cmd> COMMANDS = new LinkedHashMap<String, Cmd>();
    static int taken = 0;
    static int forwarded = 0;
    static int handled = 0;
    static int denied = 0;
    static int unknown = 0;
    static final List<Pending> pending = new ArrayList<Pending>();

    public static int tierOf(int n) {
        int n2 = 0;
        for (int i = 0; i < TIER_MIN.length; ++i) {
            if (n < TIER_MIN[i]) continue;
            n2 = i;
        }
        return n2;
    }

    public static String needs(int n) {
        int n2 = DfChatCommands.tierOf(n);
        return TIER_NAMES[n2] + (n2 == TIER_NAMES.length - 1 ? "" : " or higher");
    }

    static int minLevel(String string, int n) {
        String string2 = System.getProperty("dfhost.chatcmd.tier." + string);
        if (string2 != null) {
            for (int i = 0; i < TIER_NAMES.length; ++i) {
                if (!TIER_NAMES[i].equalsIgnoreCase(string2.trim())) continue;
                return TIER_MIN[i];
            }
        }
        return TIER_MIN[n];
    }

    static int intProp(String string, int n) {
        try {
            return Integer.parseInt(System.getProperty(string, String.valueOf(n)));
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }

    public static void register(String string, String string2, String string3, String[] stringArray, int n, Handler handler) {
        COMMANDS.put(string.toLowerCase(), new Cmd(string.toLowerCase(), string2, string3, stringArray, n, handler, null));
    }

    static void registerExternal(String string, String string2, String string3, String string4) {
        COMMANDS.put(string.toLowerCase(), new Cmd(string.toLowerCase(), string2, string3, new String[0], 0, null, string4));
    }

    public static boolean isCommand(String string) {
        if (!ENABLED || string == null) {
            return false;
        }
        String string2 = string.trim();
        if (string2.length() < 2 || string2.charAt(0) != '!') {
            return false;
        }
        int n = string2.indexOf(32);
        Cmd cmd = COMMANDS.get((n < 0 ? string2.substring(1) : string2.substring(1, n)).toLowerCase());
        return cmd != null && cmd.handler != null;
    }

    public static String forward(Object object) {
        Object var3_3;
        if (!(object instanceof cmt)) {
            return "chatcmd: not a chat line: " + object;
        }
        cmt cmt2 = (cmt)object;
        Map map = DfRecall.chatClients();
        Object v0 = var3_3 = map == null || cmt2.cC() == null ? null : map.get(bvd.i((SFGUID)bvd.cXO, (int)cmt2.cC().getNodeID()));
        if (!(var3_3 instanceof ffj) || ((ffj)var3_3).mu == null) {
            return "chatcmd: no chat client record for " + cmt2.cC();
        }
        String string = DfOwnership.denyChat((Object)cmt2, var3_3, (String)"chatcmd");
        if (string != null) {
            return string;
        }
        kof kof2 = jej.gcl.br(bvd.cWb);
        exv exv2 = ((esw)kof2).getMessageDelegator();
        cmt cmt3 = (cmt)exv2.a(2316, cmt2.cC(), ((ffj)var3_3).mu);
        cmt3.dNi = cmt2.dNi;
        cmt3.dNj = cmt2.dNj;
        cmt3.dNk = cmt2.dNk;
        cmt3.dNl = cmt2.dNl;
        cmt3.dNm = cmt2.dNm;
        cmt3.dNn = cmt2.dNn;
        exv2.w((SFMessageBase)cmt3);
        ++forwarded;
        return "chatcmd: chat '" + cmt2.dNk.trim() + "' from " + cmt2.cC() + " -> 2316 to " + ((ffj)var3_3).mu;
    }

    public static String handle(Object object) {
        if (!(object instanceof cmt)) {
            return "chatcmd: unexpected " + object;
        }
        cmt cmt2 = (cmt)object;
        jis jis2 = DfChatCommands.pso(cmt2.alC());
        if (jis2 == null) {
            return "chatcmd: chat line without a player target on this GameLogic: " + cmt2.alC();
        }
        String string = DfOwnership.deny((Object)object, (String)"chatcmd");
        if (string != null) {
            ++denied;
            return string;
        }
        String string2 = cmt2.dNk == null ? "" : cmt2.dNk.trim();
        String[] stringArray = string2.substring(string2.startsWith("!") ? 1 : 0).trim().split("\\s+");
        Cmd cmd = COMMANDS.get(stringArray[0].toLowerCase());
        if (cmd == null || cmd.handler == null) {
            ++unknown;
            DfChatCommands.say(jis2, "(error) unknown command: " + stringArray[0].toLowerCase(), true);
            return "chatcmd: unknown '" + string2 + "' from " + jis2.kQ();
        }
        Ctx ctx = new Ctx();
        ctx.pso = jis2;
        ctx.name = cmd.name;
        ctx.line = string2;
        ctx.args = new String[stringArray.length - 1];
        System.arraycopy(stringArray, 1, ctx.args, 0, ctx.args.length);
        ctx.level = DfChatCommands.level(jis2);
        ctx.message = object;
        ++handled;
        if (ctx.level < cmd.level) {
            ++denied;
            ++cmd.refused;
            DfChatCommands.say(jis2, DfChatCommands.tierOf(ctx.level) == 0 ? "(error) unknown command: " + cmd.name : "Needs " + DfChatCommands.needs(cmd.level) + ".", true);
            return "chatcmd: DENIED /" + cmd.name + " for " + jis2.kQ() + " (level " + ctx.level + " < " + cmd.level + ", needs " + DfChatCommands.needs(cmd.level) + ")";
        }
        try {
            ++cmd.used;
            cmd.handler.run(ctx);
        }
        catch (Throwable throwable) {
            ++cmd.failed;
            DfChatCommands.say(jis2, "/" + cmd.name + " failed: " + throwable + ". Nothing more was done.", true);
            dkh.c((int)5, (String)"DfChatCommands", (String)("/" + cmd.name + " failed for " + jis2.kQ() + ": " + throwable));
            StringWriter stringWriter = new StringWriter();
            throwable.printStackTrace(new PrintWriter(stringWriter));
            return "chatcmd: FAILED '" + string2 + "' from " + jis2.kQ() + ": " + stringWriter;
        }
        return "chatcmd: ran '" + string2 + "' for " + jis2.kQ();
    }

    public static void tick() {
        try {
            DfPartyCommands.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DfTesterToken.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DfSlayer.tick();
        DfInstruments.tick();
        if (pending.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        Iterator<Pending> iterator = pending.iterator();
        while (iterator.hasNext()) {
            Pending pending = iterator.next();
            if (l < pending.due) continue;
            iterator.remove();
            try {
                pending.run();
            }
            catch (Throwable throwable) {
                dkh.c((int)5, (String)"DfChatCommands", (String)("follow-up: " + throwable));
            }
        }
    }

    public static String report() {
        StringBuilder stringBuilder = new StringBuilder("chatcmd: lines=" + handled + " forwarded=" + forwarded + " denied=" + denied + " unknown=" + unknown);
        for (Cmd cmd : COMMANDS.values()) {
            if (cmd.handler == null) continue;
            stringBuilder.append(" | !").append(cmd.name).append(" used=").append(cmd.used).append(" refused=").append(cmd.refused).append(" failed=").append(cmd.failed);
        }
        return stringBuilder.toString();
    }

    static void later(long l, Pending pending) {
        pending.due = System.currentTimeMillis() + l;
        DfChatCommands.pending.add(pending);
    }

    static jis pso(SFGUID sFGUID) {
        if (sFGUID == null || jej.gcl == null) {
            return null;
        }
        kof kof2 = jej.gcl.br(sFGUID);
        if (kof2 instanceof jis) {
            return (jis)kof2;
        }
        if (kof2 instanceof beo) {
            return ((beo)kof2).Kw();
        }
        return null;
    }

    static beo body(jis jis2) {
        beo beo2 = jis2 == null ? null : jis2.bQR();
        return beo2 instanceof beo ? beo2 : null;
    }

    static int level(jis jis2) {
        SFPlayerAccessLevelType sFPlayerAccessLevelType = jis2.bRw();
        return sFPlayerAccessLevelType == null ? 0 : sFPlayerAccessLevelType.ordinal();
    }

    static String norm(String string) {
        return string == null ? "" : string.trim().replaceAll("\\s+", " ");
    }

    static jis findPlayer(String string) {
        String string2 = DfChatCommands.norm(string);
        if (jej.gcl == null) {
            return null;
        }
        try {
            Field field = SFObjectSpaceManager.class.getDeclaredField("aFw");
            field.setAccessible(true);
            Object[] objectArray = ((List)field.get(jej.gcl)).toArray();
            for (int i = 0; i < objectArray.length; ++i) {
                kof kof2;
                SFGUID sFGUID;
                if (!(objectArray[i] instanceof guv) || (sFGUID = ((guv)objectArray[i]).getGUID()) == null || !((kof2 = ((guv)objectArray[i]).br(new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 50))) instanceof jis) || ((jis)kof2).bQR() == null || !DfChatCommands.norm(((jis)kof2).kQ()).equalsIgnoreCase(string2)) continue;
                return (jis)kof2;
            }
        }
        catch (Throwable throwable) {
            dkh.c((int)5, (String)"DfChatCommands", (String)("player lookup failed: " + throwable));
        }
        return null;
    }

    static void say(jis jis2, String string, boolean bl) {
        try {
            jis2.g(bl ? SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR : SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns(string)});
        }
        catch (Throwable throwable) {
            dkh.c((int)5, (String)"DfChatCommands", (String)("say: " + throwable));
        }
    }

    static void audit(String string) {
        try {
            HostBridge.hostLog((String)("[chatcmd] AUDIT " + string));
        }
        catch (Throwable throwable) {
            dkh.c((int)3, (String)"DfChatCommands", (String)("AUDIT " + string));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void gmCityBuild(Ctx ctx) {
        boolean bl = false;
        for (int i = 0; i < ctx.args.length; ++i) {
            if (!ctx.args[i].equalsIgnoreCase("clan")) continue;
            bl = true;
        }
        if (!(ctx.message instanceof cmt) || !bl || ctx.args.length < 4) {
            ctx.error("Usage: /gmcitybuild rank <rank> clan <Clan Name>");
            return;
        }
        cmt cmt2 = (cmt)ctx.message;
        String string = cmt2.dNk;
        cmt2.dNk = "!citybuild " + ctx.rest(0);
        DfCityRights.gmTool = true;
        try {
            DfChatCommands.audit("/gmcitybuild " + ctx.rest(0) + " by " + ctx.pso.kQ() + " (level " + ctx.level + "): " + DfCityRights.handle((Object)cmt2));
        }
        finally {
            DfCityRights.gmTool = false;
            cmt2.dNk = string;
        }
    }

    static void help(Ctx ctx) {
        if (ctx.args.length > 0) {
            String string = ctx.args[0].toLowerCase().replaceFirst("^[!/]", "");
            Cmd cmd = COMMANDS.get(string);
            if (cmd == null || cmd.level > ctx.level || cmd.requiresClass != null && !DfChatCommands.exists(cmd.requiresClass)) {
                ctx.error("(error) unknown command: " + string);
                return;
            }
            ctx.say("/" + cmd.show + (cmd.usage.length() > 0 ? " " + cmd.usage : "") + " - " + cmd.summary);
            for (String string2 : cmd.details) {
                ctx.say("  " + string2);
            }
            if (cmd.level > 0) {
                ctx.say("  Needs " + DfChatCommands.needs(cmd.level) + ".");
            }
            return;
        }
        ctx.say("Staff chat commands for " + TIER_NAMES[DfChatCommands.tierOf(ctx.level)] + " (<> = required, [] = optional):");
        for (Cmd cmd : COMMANDS.values()) {
            if (cmd.level > ctx.level || cmd.requiresClass != null && !DfChatCommands.exists(cmd.requiresClass)) continue;
            ctx.say("/" + cmd.show + (cmd.usage.length() > 0 ? " " + cmd.usage : "") + " - " + cmd.summary + (cmd.level > 0 ? " [" + DfChatCommands.needs(cmd.level) + "]" : ""));
        }
        ctx.say("/gmhelp <command> shows the details of one command. /stuck is the game's own (everyone).");
    }

    static boolean exists(String string) {
        try {
            Class.forName(string);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        DfChatCommands.register("gmhelp", "[command]", "lists the staff chat commands you may use", new String[]{"/gmhelp            the commands you may use, with their syntax", "/gmhelp <command>  the details of one command"}, 1, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.register("attributes", "[<value|max|min> [First Last]] | show [First Last]", "sets or shows ALL seven attributes in one go (GM)", DfAttributesCommand.DETAILS, 2, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.register("give", "<item[:qty]> <First Last> [--all]", "create an item in another player's backpack", DfStaffCommands.GIVE_DETAILS, 2, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.register("gmunstuck", "<First Last>", "unstick another player (a player's own is /unstuck)", DfStaffCommands.UNSTUCK_DETAILS, 1, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.COMMANDS.get((Object)"gmunstuck").show = "unstuck";
        DfChatCommands.register("gmcitybuild", "rank <rank> clan <Clan Name>", "staff tool: set ANOTHER clan's city building rule (clan players use /citybuild)", new String[]{"/gmcitybuild rank <Recruit|Private|...|Supreme General|1-10> clan <Clan Name>", "Clan features follow the player's clan rank only (/citybuild); this is the separate staff override for fixing a clan."}, 2, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.register("partykick", "<First Last>", "remove a member from your party (party leader)", DfPartyCommands.KICK_DETAILS, 0, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.register("partyleader", "[First Last]", "show the party leader / make another member the leader (party leader)", DfPartyCommands.LEADER_DETAILS, 0, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.register("spawninfo", "[metres] [all]", "spawnpoints near you: state and why nothing spawns (GM)", DfSpawnInfo.DETAILS, 2, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.register("testertoken", "[First Last]", "give a Tester's Token to an online player / show the token state (GM)", DfTesterToken.DETAILS, 2, (Handler)new /* Unavailable Anonymous Inner Class!! */);
        DfChatCommands.registerExternal("citybuild", "[rank <rank> [clan <Clan Name>]]", "clan leaders: who in the clan may build in the city (players)", "DfCityRights");
        DfChatCommands.registerExternal("unstuck", "", "get out of a below-the-world or stuck spot (players; /stuck is the game's own)", "DfFallRescue");
        DfLootBoxes.register();
        DfBatchDestroy.register();
        DfBatchMove.register();
        DfSmite.register();
        DfSlayer.register();
        DfTownProjects.register();
        DfExperience.register();
    }
}

