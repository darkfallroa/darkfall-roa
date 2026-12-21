// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kmo
extends kay {
    private final SFComponentText azed;
    private final SFComponentText azee;
    private final lfp azef;
    SFGUID azeg;
    final /* synthetic */ kmk azeh;

    kmo(kmk kmk2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.azeh = kmk2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, "row border", new SFPoint(0, sFSize.H - 1), new SFSize(sFSize.W, 1), sFGuiDarkfall.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(sjj.cwbu);
        this.azed = new SFComponentText(sFGuiDarkfall, null, new SFPoint(14, 0), new SFSize(200, sFSize.H), kmk2.azdv, "");
        this.aal(this.azed);
        this.azee = new SFComponentText(sFGuiDarkfall, null, new SFPoint(230, 0), new SFSize(200, sFSize.H), kmk2.azdv, "");
        this.aal(this.azee);
        this.azef = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(446, sFSize.H / 2 - 11), new SFSize(80, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bseu.fjh());
        this.aal(this.azef);
        this.azef.bew(!kmk2.azdu);
        this.azef.pti().aaa(true, new kmp(this, kmk2));
    }

    void aaj(SFGUID sFGUID, String string, String string2) {
        this.azeg = sFGUID;
        this.azed.bdx(string.length() == 0 && string2.length() == 0 ? "(unknown)" : string);
        this.azee.bdx(string2);
    }
}

