// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kyr
extends kyv {
    public kyr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, double d) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, kwy2, kyr.ahr(d), new String[0], null);
    }

    public kyr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, double d, String string2, kdv kdv2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, kwy2, kyr.ahr(d), string2, kdv2);
    }

    public void ahq(double d) {
        this.bdx(kyr.ahr(d));
    }

    private static String ahr(double d) {
        int n = (int)d;
        int n2 = 0;
        if (n >= 60) {
            n2 = n / 60;
            n %= 60;
        }
        int n3 = 0;
        if (n2 >= 60) {
            n3 = n2 / 60;
            n2 %= 60;
        }
        String string = (n3 < 10 ? "0" : "") + Integer.toString(n3);
        String string2 = (n2 < 10 ? "0" : "") + Integer.toString(n2);
        String string3 = (n < 10 ? "0" : "") + Integer.toString(n);
        String string4 = string + ":" + string2 + ":" + string3;
        return string4;
    }
}

