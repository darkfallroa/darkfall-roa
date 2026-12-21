// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderLength;

class jhg
implements ndk {
    public final SFMarketConstants$OrderLength atww;
    final /* synthetic */ jhb atwx;

    public jhg(jhb jhb2, SFMarketConstants$OrderLength sFMarketConstants$OrderLength) {
        this.atwx = jhb2;
        this.atww = sFMarketConstants$OrderLength;
    }

    @Override
    public void observeEvent() {
        int n = this.atwx.atwh.bbks.pca();
        this.atwx.atwl = SFMarketConstants$OrderLength.VALUES[n];
        this.atwx.nwg();
    }
}

