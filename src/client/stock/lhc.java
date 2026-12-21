// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;

public class lhc
implements ndk {
    final /* synthetic */ SFApplicationWindow bbyh;

    public lhc(SFApplicationWindow sFApplicationWindow) {
        this.bbyh = sFApplicationWindow;
    }

    @Override
    public final void observeEvent() {
        if (this.bbyh.bbxw == 0) {
            return;
        }
        nug nug2 = nug.aap(this.bbyh.bbwu.btqa);
        nug2.ebk(this.bbyh.bbxw);
        if ((this.bbyh.bbxw & 1) != 0) {
            nug2.bql(this.bbyh.bbxt);
        }
        if ((this.bbyh.bbxw & 4) != 0) {
            nug2.setCursorType(this.bbyh.bbxu);
        }
        if ((this.bbyh.bbxw & 2) != 0) {
            nug2.setCursorVisible(this.bbyh.bbxv);
        }
        this.bbyh.bbwu.btqb.aah(nug2);
        this.bbyh.bbxw = 0;
    }
}

