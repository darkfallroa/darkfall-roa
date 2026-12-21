// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector2;

class sjv
implements ndk {
    final /* synthetic */ String cwkr;
    final /* synthetic */ SFVector2 cwks;
    final /* synthetic */ sjs cwkt;

    sjv(sjs sjs2, String string, SFVector2 sFVector2) {
        this.cwkt = sjs2;
        this.cwkr = string;
        this.cwks = sFVector2;
    }

    @Override
    public void observeEvent() {
        if (this.cwkt.cwjf.ante != null) {
            this.cwkt.cwjf.ante.aab(this.cwkr, this.cwks);
        }
    }
}

