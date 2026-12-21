// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public abstract class eab
extends SFStatsDatabaseObject {
    private static final int aauc = 64;

    protected eab() {
    }

    public static String aaa(Timestamp timestamp, int n, String string, SFVector3 sFVector3, gsy[] gsyArray) {
        if (timestamp == null || sFVector3 == null) {
            return null;
        }
        String string2 = eab.aaa(gsyArray);
        return "CALL insertDeathDropKill(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + eab.aoj(timestamp.toString()) + ", " + n + ", " + (string == null ? "''" : eab.aoj(string)) + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + eab.aoj(eab.agw(sFVector3)) + ", " + eab.aoj(string2) + ")";
    }

    static String aaa(gsy[] gsyArray) {
        if (gsyArray == null || gsyArray.length == 0) {
            return "[]";
        }
        StringBuilder stringBuilder = new StringBuilder(256);
        stringBuilder.append('[');
        boolean bl = true;
        for (int i = 0; i < gsyArray.length; ++i) {
            gsy gsy2 = gsyArray[i];
            if (gsy2 == null) continue;
            if (!bl) {
                stringBuilder.append(',');
            }
            bl = false;
            eab.aaa(stringBuilder, gsy2);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    private static void aaa(StringBuilder stringBuilder, gsy gsy2) {
        stringBuilder.append('{');
        eab.aaa(stringBuilder, "resourceType", gsy2.ResourceType, true);
        eab.aaa(stringBuilder, "quantity", gsy2.gjm, false);
        eab.aaa(stringBuilder, "durability", gsy2.ajtw, false);
        eab.aaa(stringBuilder, "durabilityMax", gsy2.ajtx, false);
        eab.aaa(stringBuilder, "quality", gsy2.ajty, false);
        eab.aaa(stringBuilder, "itemGrade", gsy2.hij, false);
        eab.aaa(stringBuilder, "maker", gsy2.ont, 64, false);
        eab.aaa(stringBuilder, "equipped", gsy2.ajtz, false);
        eab.aaa(stringBuilder, "equipSlot", gsy2.ajua, false);
        eab.aaa(stringBuilder, "customName", gsy2.ajub, 64, false);
        stringBuilder.append(",\"enchants\":");
        eab.aaa(stringBuilder, gsy2.ajuc);
        stringBuilder.append('}');
    }

    private static void aaa(StringBuilder stringBuilder, gsx[] gsxArray) {
        if (gsxArray == null || gsxArray.length == 0) {
            stringBuilder.append("[]");
            return;
        }
        stringBuilder.append('[');
        boolean bl = true;
        for (int i = 0; i < gsxArray.length; ++i) {
            gsx gsx2 = gsxArray[i];
            if (gsx2 == null) continue;
            if (!bl) {
                stringBuilder.append(',');
            }
            bl = false;
            stringBuilder.append("{\"slot\":");
            stringBuilder.append(gsx2.ajtv);
            stringBuilder.append(",\"type\":");
            stringBuilder.append(gsx2.EnchantmentType);
            stringBuilder.append(",\"strength\":");
            stringBuilder.append(gsx2.cxh);
            stringBuilder.append('}');
        }
        stringBuilder.append(']');
    }

    private static void aaa(StringBuilder stringBuilder, String string, int n, boolean bl) {
        if (!bl) {
            stringBuilder.append(',');
        }
        stringBuilder.append('\"').append(string).append("\":").append(n);
    }

    private static void aaa(StringBuilder stringBuilder, String string, boolean bl, boolean bl2) {
        if (!bl2) {
            stringBuilder.append(',');
        }
        stringBuilder.append('\"').append(string).append("\":").append(bl ? "true" : "false");
    }

    private static void aaa(StringBuilder stringBuilder, String string, String string2, int n, boolean bl) {
        if (!bl) {
            stringBuilder.append(',');
        }
        stringBuilder.append('\"').append(string).append("\":");
        if (string2 == null) {
            stringBuilder.append("null");
            return;
        }
        String string3 = string2.length() > n ? string2.substring(0, n) : string2;
        stringBuilder.append('\"');
        eab.aaa(stringBuilder, string3);
        stringBuilder.append('\"');
    }

    private static void aaa(StringBuilder stringBuilder, String string) {
        int n = string.length();
        block9: for (int i = 0; i < n; ++i) {
            char c = string.charAt(i);
            switch (c) {
                case '\"': {
                    stringBuilder.append("\\\"");
                    continue block9;
                }
                case '\\': {
                    stringBuilder.append("\\\\");
                    continue block9;
                }
                case '\b': {
                    stringBuilder.append("\\b");
                    continue block9;
                }
                case '\f': {
                    stringBuilder.append("\\f");
                    continue block9;
                }
                case '\n': {
                    stringBuilder.append("\\n");
                    continue block9;
                }
                case '\r': {
                    stringBuilder.append("\\r");
                    continue block9;
                }
                case '\t': {
                    stringBuilder.append("\\t");
                    continue block9;
                }
                default: {
                    if (c < ' ') {
                        stringBuilder.append("\\u");
                        String string2 = Integer.toHexString(c);
                        for (int j = string2.length(); j < 4; ++j) {
                            stringBuilder.append('0');
                        }
                        stringBuilder.append(string2);
                        continue block9;
                    }
                    stringBuilder.append(c);
                }
            }
        }
    }
}

