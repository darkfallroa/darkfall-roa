// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class kpd
extends mh {
    public kpd(dzx dzx2) {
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
        this.Dv().a(String.valueOf(this.Du()), SFWebGateRequestOwner.CLAN.Value, this.Dw(), this.Dx(), this.bMN().eNN.amk());
        boolean bl2 = this.bMO().bxV();
        if ((this.bMN().eKK == null || this.bMN().eKK.equals(this.L) || this.L == null) && !bl2) {
            this.Dv().bh("/../static/gamebrowser/xsl/clan_start_page");
        }
        this.Dv().b(String.valueOf(SFWebGateClanRequest.BannerHarvester.ordinal()), "GetBanner", true);
        this.Dv().b(String.valueOf(SFWebGateClanRequest.MenuHarvester.ordinal()), "GetMenu", true);
        this.Dv().b(String.valueOf(SFWebGateClanRequest.OverviewHarvester.ordinal()), "GetOverview", true);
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

