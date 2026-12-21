// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jjo {
    public static String bbw(String string) {
        String[] stringArray = string.toLowerCase().split("\\+");
        StringBuilder stringBuilder = new StringBuilder("");
        for (int i = 0; i < stringArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append("-");
            }
            stringBuilder.append(jjo.bbx(stringArray[i]));
        }
        return stringBuilder.toString();
    }

    private static String bbx(String string) {
        if (string.contains("shift")) {
            return string.contains("right") ? "RS" : "LS";
        }
        if (string.contains("ctrl")) {
            return string.contains("right") ? "RC" : "LC";
        }
        if (string.contains("alt")) {
            return string.contains("right") ? "RA" : "LA";
        }
        if (string.contains("wheel")) {
            return string.contains("up") ? "MWU" : "MWD";
        }
        if (string.contains("numpad")) {
            return "NUM" + string.substring(string.indexOf("d") + 1);
        }
        if (string.contains("button")) {
            return "M" + string.substring(string.indexOf("_") + 1);
        }
        return string.toUpperCase();
    }

    public static boolean bby(String string) {
        return string.contains("+") || string.toLowerCase().contains("button") || string.toLowerCase().contains("wheel");
    }

    public static String aaa(lmn lmn2) {
        String string = "";
        if (lmn2 != null) {
            string = lmn2.qgx().fjh();
        }
        if (jjo.bby(string)) {
            string = jjo.bbw(string);
        } else if (!njm.bsx(string).equals("Unknown")) {
            string = njm.bsx(string);
        }
        return string;
    }
}

