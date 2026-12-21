// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqg
implements Comparator {
    public hqg(SFGuiDarkfall sFGuiDarkfall) {
    }

    public int aaa(rtw rtw2, rtw rtw3) {
        return String.CASE_INSENSITIVE_ORDER.compare(rtw2.crjz, rtw3.crjz);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((rtw)object, (rtw)object2);
    }
}

