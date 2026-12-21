// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentClanNewsTab;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kjx
implements kag {
    final /* synthetic */ kjr ayur;

    kjx(kjr kjr2) {
        this.ayur = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brzc.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new SFComponentClanNewsTab(this.ayur.anzq, "News Tab", sFSize);
    }
}

