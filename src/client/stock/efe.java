// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class efe
extends ecb {
    public efe(ecf ecf2) {
        super(ecf2);
        this.abky = this.abkz;
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.esz = this.klx().abny;
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aaa(String.valueOf(SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()), SFWebGateRequestOwner.CLAN.Value, this.kkb(), this.kkc(), this.klx().abob.klf());
        boolean bl = this.kly().kkx();
        if ((this.klx().abny == null || this.klx().abny.equals(this.esz) || this.esz == null) && !bl) {
            this.kka().aua("/../static/gamebrowser/xsl/political_start_page");
        }
        this.kka().aac(String.valueOf(SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()), "Relations", true);
        if (this.esz != null) {
            this.kka().abj(this.esz, true);
        }
    }

    @Override
    protected void kiy() {
        this.esz = null;
        ebs.atq(this.kly().kkz());
        this.MessageDelegator.aoi(this.getGUID());
    }
}

