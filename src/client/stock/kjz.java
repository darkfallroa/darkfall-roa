// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kjz
implements kag {
    final /* synthetic */ kjr ayut;

    kjz(kjr kjr2) {
        this.ayut = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brzf.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new SFComponentVaultStatisticsTab(this.ayut.anzq, "vault tab", sFSize);
    }
}

