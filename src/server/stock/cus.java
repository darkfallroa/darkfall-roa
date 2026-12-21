// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class cus
extends mh {
    public cus(dzx dzx2) {
        super(dzx2);
        this.bbc = this.bbd;
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.L = this.bMN().eKK;
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().a(String.valueOf(SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()), SFWebGateRequestOwner.CLAN.Value, this.Dw(), this.Dx(), this.bMN().eNN.amk());
        boolean bl2 = this.bMO().bxV();
        if ((this.bMN().eKK == null || this.bMN().eKK.equals(this.L) || this.L == null) && !bl2) {
            this.Dv().bh("/../static/gamebrowser/xsl/political_start_page");
        }
        this.Dv().b(String.valueOf(SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()), "Relations", true);
        if (this.L != null) {
            this.Dv().b(this.L, true);
        }
    }

    @Override
    protected void e() {
        this.L = null;
        fin.iV(this.bMO().bpk());
        this.MessageDelegator.bv(this.getGUID());
    }
}

