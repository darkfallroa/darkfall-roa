// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ikr
extends lfd {
    public int ResourceType;
    final /* synthetic */ ikk aqro;

    public ikr(ikk ikk2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lfe lfe2, nkh nkh2) {
        this.aqro = ikk2;
        super(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lfe2, nkh2);
    }

    @Override
    public void lzu() {
        if (this.aqro.aqqu == null || this.aqro.aqqu.isEmpty()) {
            return;
        }
        for (hsc hsc2 : this.aqro.aqqu) {
            if (hsc2.aobs.Type != this.ResourceType) continue;
            this.aqro.aal(hsc2);
            break;
        }
        super.lzu();
    }
}

