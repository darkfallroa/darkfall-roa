// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jdj {
    public static kvp aaa(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, String string, String[] stringArray) {
        return new kvp(sFGuiDarkfall, null, sFPoint == null ? SFPoint.ZERO : sFPoint, new SFSize(16, 16), new nkh(32, 32, "gui/resources/question_mark.dds", true, true), string, sFGuiDarkfall.axbg, stringArray, sFGuiDarkfall.axbb);
    }

    public static kvp aaa(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, String string, String[] stringArray) {
        return new kvp(sFGuiDarkfall, null, sFPoint == null ? SFPoint.ZERO : sFPoint, sFSize, new nkh(32, 32, "gui/resources/question_mark.dds", true, true), string, sFGuiDarkfall.axbg, stringArray, sFGuiDarkfall.axbb);
    }
}

