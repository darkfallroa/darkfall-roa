// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jhm
extends hpd {
    private final ndk atxg = new jhn(this);
    private final ndk atxh = new jho(this);
    public jhi atxi;
    private hus amme;

    public jhm(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "MARKETLISTITEM", 276, null);
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = new SFSize(400, 300);
        SFPoint sFPoint = this.amlx.aae(new SFPoint(SFDarkfallConfig.bpja / 2 - sFSize.W / 2, SFDarkfallConfig.bpjb / 2 - sFSize.H / 2), sFSize);
        this.amme = new hus(this.amlx, null, sFPoint, sFSize, this.amlx.anoz, new kec(this.atxg), new ked(new SFSize(400, 300), new SFSize(800, 300)), new hvc(nfb.brme.aad(nfb.brlx)), new hvd(false));
        this.amme.ouz().aaa(true, this.atxh);
        this.atxi = new jhi(this.amlx, null, SFPoint.ZERO, sFSize, this.atxg);
        this.amme.aaz(this.atxi);
        return this.amme;
    }

    protected final SFGuiDarkfall nwp() {
        return this.amlx;
    }

    public void aab(String string, SFSize sFSize, int n) {
        this.mfn();
        this.mfl().aah(nfb.brme.aad(new nly(string)));
        this.atxi.aaa(n, null);
    }

    public void aab(String string, SFSize sFSize, int n, ipi ipi2) {
        this.mfn();
        this.mfl().aah(nfb.brme.aad(new nly(string)));
        this.atxi.aaa(n, ipi2);
    }

    public void aad(gap gap2) {
        if (gap2 == null) {
            return;
        }
        this.atxi.aae(gap2);
    }

    public void aab(ipi ipi2, SFIObserverForItemsMarket$Type sFIObserverForItemsMarket$Type) {
        this.mfn();
        String string = sFIObserverForItemsMarket$Type.equals((Object)SFIObserverForItemsMarket$Type.Sell) ? nfb.brly.fjh() : nfb.brlx.fjh();
        this.aab(string, SFSize.btwg, sFIObserverForItemsMarket$Type.ordinal(), ipi2);
    }

    void nwq() {
        this.atxi.aah(this.amme.ovl());
    }

    public void aai(SFSize sFSize) {
        this.amme.aak(sFSize);
    }

    public SFSize nwr() {
        return this.amme.ovl();
    }
}

