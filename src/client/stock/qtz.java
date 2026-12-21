// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qtz {
    private static final int cios = 8;

    private qtz() {
    }

    public static SFSize aaa(SFGuiDarkfall sFGuiDarkfall, lfq lfq2, String string) {
        SFSize sFSize = sFGuiDarkfall.aaa(lfq2.bbug.bapz, string == null ? "" : string);
        SFSize sFSize2 = lfq2.aaq(sFSize);
        return new SFSize(sFSize2.W + 8, sFSize2.H);
    }

    public static int aab(SFGuiDarkfall sFGuiDarkfall, lfq lfq2, String string) {
        return qtz.aaa((SFGuiDarkfall)sFGuiDarkfall, (lfq)lfq2, (String)string).W;
    }

    public static int aaa(SFGuiDarkfall sFGuiDarkfall, lfq lfq2, String[] stringArray) {
        int n = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            int n2 = qtz.aab(sFGuiDarkfall, lfq2, stringArray[i]);
            if (n2 <= n) continue;
            n = n2;
        }
        return n;
    }

    public static lfp aaa(SFGuiDarkfall sFGuiDarkfall, lfq lfq2, int n, int n2, String string) {
        return new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), qtz.aaa(sFGuiDarkfall, lfq2, string), SFControlButton$Mode.Click, lfq2, string);
    }

    public static lfp aaa(SFGuiDarkfall sFGuiDarkfall, lfq lfq2, int n, int n2, int n3, String string) {
        SFSize sFSize = qtz.aaa(sFGuiDarkfall, lfq2, string);
        return new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, sFSize.H), SFControlButton$Mode.Click, lfq2, string);
    }

    public static String aaa(SFGuiDarkfall sFGuiDarkfall, kwy kwy2, String string, int n) {
        if (string == null) {
            return "";
        }
        if (n <= 0) {
            return "";
        }
        if (sFGuiDarkfall.aaa((kbp)kwy2.bapz, (String)string).W <= n) {
            return string;
        }
        String string2 = "...";
        int n2 = sFGuiDarkfall.aaa((kbp)kwy2.bapz, (String)string2).W;
        if (n2 >= n) {
            return "";
        }
        int n3 = 0;
        int n4 = string.length();
        while (n3 < n4) {
            int n5 = (n3 + n4 + 1) / 2;
            int n6 = sFGuiDarkfall.aaa((kbp)kwy2.bapz, (String)string.substring((int)0, (int)n5)).W;
            if (n6 + n2 <= n) {
                n3 = n5;
                continue;
            }
            n4 = n5 - 1;
        }
        return n3 <= 0 ? string2 : string.substring(0, n3) + string2;
    }

    public static boolean aab(SFGuiDarkfall sFGuiDarkfall, kwy kwy2, String string, int n) {
        return string != null && sFGuiDarkfall.aaa((kbp)kwy2.bapz, (String)string).W > n;
    }
}

