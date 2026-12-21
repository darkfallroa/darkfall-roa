











public final class DfAccessGate {
    private DfAccessGate() {
    }

    static int checks = 0, denied = 0;


    public static int needGnw(int fo, boolean flag) {
        String[] cmds = DfGnwCommands.commands(fo);
        if (fo == 7) cmds = new String[] {flag ? "gm_ban" : "gm_kick"};
        int need = -1;
        for (int i = 0; i < cmds.length; i++) {
            int o = DfCommandLevels.override(cmds[i]);
            int n = o > 0 ? o : DfCommandLevels.GM;
            need = need < 0 ? n : Math.min(need, n);
        }
        return need < 0 ? DfCommandLevels.GM : need;
    }

    public static boolean gnw(Enum level, gnw m) {
        int lv = level.ordinal();
        int need = needGnw(m.FO, m.hwl);
        boolean ok = lv >= need;
        checks++;
        if (!ok) {
            denied++;
            if (denied <= 20) note("GameMaster command FO " + m.FO + (m.hwl ? "+" : "") + " " + java.util.Arrays.asList(DfGnwCommands.commands(m.FO)) + " refused at level " + lv + " (needs " + need + ")");
        }
        return ok;
    }


    public static int needAction(int code) {
        return code == 10 ? DfCommandLevels.effective("action_revive", DfCommandLevels.ADMIN) : DfCommandLevels.ADMIN;
    }

    public static boolean action(Enum level, lgn m) {
        int lv = level.ordinal();
        int need = needAction(m.mL);
        boolean ok = lv >= need;
        checks++;
        if (!ok) {
            denied++;
            if (denied <= 20) note("action command " + m.mL + " refused at level " + lv + " (needs " + need + ")");
        }
        return ok;
    }

    static void note(String s) {
        try {
            dfhost.HostBridge.hostLog("[accessgate] " + s);
        } catch (Throwable e) {
            dkh.c(3, "DfAccessGate", s);
        }
    }

    public static String report() {
        return "accessgate: checks=" + checks + " denied=" + denied + " table=" + DfCommandLevels.source() + " (" + DfCommandLevels.size() + " commands)";
    }
}
