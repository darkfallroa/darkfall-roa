// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public final class rrf {
    public static final String cqgx = "prop/all/rune_glyph_01.xml";
    public static final String cqgy = "AttachPoint_Player_Spawn_Location";
    public static final int cqgz = 0;
    public static final int cqha = 1;
    public static final int cqhb = 2;
    public static final int cqhc = 3;

    private rrf() {
    }

    public static int aag(boolean bl, boolean bl2, boolean bl3) {
        if (!bl) {
            return 0;
        }
        if (!bl2) {
            return 2;
        }
        if (!bl3) {
            return 3;
        }
        return 1;
    }

    public static String ade(int n, String string) {
        return n == 1 ? cqgx : string;
    }

    public static boolean acm(Map map2) {
        if (map2 == null) {
            return false;
        }
        Object v = map2.get(cqgy);
        return v instanceof afk && ((afk)v).amy() != null;
    }

    public static String cnm(String string) {
        if (string == null) {
            return null;
        }
        return string.toLowerCase().replace("\\", "/").replace("//", "/");
    }

    public static boolean cnn(String string) {
        if (string == null) {
            return false;
        }
        return cqgx.equals(string) || cqgx.equals(rrf.cnm(string));
    }

    public static String abd(int n, String string, String string2) {
        String string3 = "rune glyph stone '" + string + "'";
        switch (n) {
            case 1: {
                return string3 + " wears the rune glyph mesh prop/all/rune_glyph_01.xml (classic " + string2 + ")";
            }
            case 2: {
                return string3 + " keeps the classic mesh " + string2 + ": the prop def xml/prop/all/rune_glyph_01.xml is missing on this server (deploy the glyph mesh data before the jar)";
            }
            case 3: {
                return string3 + " keeps the classic mesh " + string2 + ": gamelogicinfo/attachpoints.xml has no AttachPoint_Player_Spawn_Location for prop/all/rune_glyph_01.xml (the bind stone setup needs it)";
            }
        }
        return null;
    }
}

