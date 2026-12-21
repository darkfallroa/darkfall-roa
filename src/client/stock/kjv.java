// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.charactereffects.SFComponentClanOverview;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kjv
implements kag {
    final /* synthetic */ kjr ayup;

    kjv(kjr kjr2) {
        this.ayup = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brza.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new SFComponentClanOverview(this.ayup.anzq, null, sFSize);
    }
}

