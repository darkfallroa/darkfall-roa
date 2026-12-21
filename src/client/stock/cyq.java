// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.physicalobject.sfx.SFDespawnVanishEffect;
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cyq
extends cyp
implements cyh {
    private boolean src = false;
    private boolean skt = false;
    private bqj srd = null;
    private bql sre = null;
    private boolean sku = false;
    private cwo srf = null;
    private css srg = null;
    private final rkw cock = new rkw(1.25f, 10.0);
    private boolean cocl = false;
    private boolean cocm = false;
    private final SFVector3 srh = new SFVector3(0.0f, 2.0f, 0.0f);
    private final nir sri = new nir();
    private SFGUID srj = null;
    private boolean srk = false;
    private coe rfx = new coe(this.sqr);

    public cyq() {
        super(false);
    }

    @Override
    public SFCameraControllerTypes hpo() {
        return SFCameraControllerTypes.CAMERA_SPHERE_CONTROLLER;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.srd = new bqj(this);
            this.srd.setActive(false);
            this.srd.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.srd);
            this.sre = new bql(this);
            this.sre.setActive(false);
            this.sre.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.sre);
            this.srj = this.MessageDelegator.kbu();
        }
    }

    @Override
    public void cleanUp() {
        SFDespawnVanishEffect.aaa(this, this.srg != null);
        if (this.srf != null) {
            this.MessageDelegator.aoi(this.srf.getGUID());
            this.srf = null;
        }
        if (this.srd != null) {
            this.MessageDelegator.aoi(this.srd.getGUID());
            this.srd = null;
        }
        if (this.sre != null) {
            this.MessageDelegator.aoi(this.sre.getGUID());
            this.sre = null;
        }
        this.bwz(false);
        super.cleanUp();
        this.hsw();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.adp(sFGameTime);
        if (!this.skt) {
            if (this.gdz() == null) {
                return;
            }
            if (!this.gdz().isReadyToRun()) {
                return;
            }
            this.skt = true;
        }
        this.rfx.abj(sFGameTime);
        this.srd.doTick(sFGameTime);
        this.sre.doTick(sFGameTime);
        this.fcd();
        if (this.srf != null) {
            this.srf.doTick(sFGameTime);
        }
    }

    private void adp(SFGameTime sFGameTime) {
        if (!this.src || this.srd == null) {
            return;
        }
        if (this.gvx() == null || this.gvx().acx(352) == null) {
            return;
        }
        float f = this.gvx().adf(352);
        if (this.cock.aaf(f, sFGameTime.TotalTime)) {
            this.srd.bfi(this.cock.wxi());
        }
    }

    public void bwz(boolean bl) {
        if (!this.src && bl) {
            return;
        }
        if (bl == this.cocm) {
            return;
        }
        this.cocm = bl;
        rsm rsm2 = (rsm)this.MessageDelegator.aap(14595, this.GUID, net.bpct);
        rsm2.Active = bl;
        rsm2.aisq = this.GUID;
        this.MessageDelegator.abd(rsm2);
    }

    public void bil(int n) {
        if (!this.src) {
            return;
        }
        switch (n) {
            case 2: {
                if (this.srd.isActive()) break;
                if (this.sre.isActive()) {
                    this.sre.setActive(false);
                }
                this.srd.setActive(true);
                break;
            }
            case 10: {
                if (this.sre.isActive()) break;
                if (this.srd.isActive()) {
                    this.srd.setActive(false);
                }
                this.sre.setActive(true);
                break;
            }
        }
    }

    @Override
    public void aaa(css css2, SFVector3 sFVector3, SFVector3 sFVector32) {
        super.aaa(css2, sFVector3, sFVector32);
        if (css2 == null) {
            assert (false);
            return;
        }
        this.srg = css2;
        if (!css2.hal()) {
            this.hsv();
        }
    }

    @Override
    public void aaf(css css2) {
        super.aaf(css2);
        this.hsw();
        if (this.srg == null) {
            return;
        }
        this.srg = null;
    }

    private void hsv() {
        if (this.srk) {
            this.hsw();
        }
        assert (this.srg != null);
        assert (this.srg.gdz() != null);
        assert (this.srg.gdz().gau() != null);
        assert (this.gdz() != null);
        assert (this.gdz().gau() != null);
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.acom = false;
        mlg2.ajnu = false;
        mlg2.njs = false;
        mlg2.blzl = 64;
        mlg2.qqb = this.gdz().gau();
        mlg2.qqc = this.srg.gdz().gau();
        mlg2.RelationGUID = this.srj;
        mlg2.DeltaPos = this.srh;
        mlg2.DeltaRot = this.sri;
        mlg2.afs = this.getGUID();
        mlg2.gsw = true;
        this.MessageDelegator.aaa(mlg2);
        this.srk = true;
    }

    private void hsw() {
        if (!this.srk) {
            return;
        }
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.blzl = 1;
        mlh2.acom = false;
        mlh2.ajnu = false;
        mlh2.njs = false;
        mlh2.RelationGUID = this.srj;
        mlh2.afs = this.getGUID();
        mlh2.qqb = this.getGUID();
        mlh2.qqc = this.getGUID();
        this.MessageDelegator.aaa(mlh2);
        this.srk = false;
    }

    @Override
    public void aab(cnw cnw2, boolean bl) {
        assert (this.ssn != null);
        if (bl) {
            esa esa2 = (esa)this.MessageDelegator.aap(12815, this.GUID, this.ssn);
            esa2.gqz = cnw2.gnp();
            this.MessageDelegator.abd(esa2);
            gyf gyf2 = (gyf)this.MessageDelegator.aap(11010, this.GUID, net.acu(this.GUID, this.adp));
            gyf2.qlu = cnw2;
            gyf2.qjl = this.sqr.gou();
            this.MessageDelegator.abd(gyf2);
        }
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (this.srd == null || this.sre == null) {
            return;
        }
        if (this.srd.isActive()) {
            this.srd.acx(sFVector3);
        } else if (this.sre.isActive()) {
            this.sre.acx(sFVector3);
        }
    }

    @Override
    public void agb(float f) {
        if (this.srd == null || this.sre == null) {
            return;
        }
        if (this.srd.isActive()) {
            this.srd.agb(f);
        } else if (this.sre.isActive()) {
            this.sre.agb(f);
        }
    }

    @Override
    public void etv() {
        if (this.srd == null || this.sre == null) {
            return;
        }
        if (this.srd.isActive()) {
            this.srd.etv();
        } else if (this.sre.isActive()) {
            this.sre.etv();
        }
    }

    private void fcd() {
        if (this.sku) {
            return;
        }
        if (this.gdz() == null) {
            return;
        }
        Map map2 = afl.acb(this.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint Mount Camera");
        assert (afk2 != null);
        this.ssi = afk2.amy();
        afk2 = (afk)map2.get("AttachPoint Mount Camera Distance");
        assert (afk2 != null);
        SFVector3 sFVector3 = new SFVector3(afk2.amy());
        sFVector3.subtract(this.ssi);
        this.ssj = afk2.amy().length();
        this.sku = true;
    }

    @Override
    public void hpu() {
        if (this.isCleanedUp()) {
            return;
        }
        assert (this.srd != null);
        assert (!this.gvu());
        cji cji2 = (cji)this.gdz();
        cji2.wxa();
        cji2.gda().gdt();
        this.xce();
        ((cnr)this.sqr).gnc();
        if (this.sqr.goy().goc()) {
            this.sre.setActive(true);
        } else {
            this.srd.setActive(true);
        }
        this.src = true;
        this.cock.reset();
        this.srd.bfi(this.cock.wxi());
        cji2.gbp().ges();
    }

    @Override
    public void hpv() {
        if (this.isCleanedUp()) {
            return;
        }
        assert (this.srd != null);
        assert (!this.gvu());
        cji cji2 = (cji)this.gdz();
        cji2.gda().gdr();
        cji2.aas(this.xcd());
        this.srd.setActive(false);
        this.sre.setActive(false);
        this.src = false;
        this.cock.reset();
        this.bwz(false);
        cji2.gbp().get();
    }

    @Override
    public void ads(SFVector3 sFVector3) {
        ((cnr)this.sqr).ajb(sFVector3.length());
    }

    @Override
    public final void aaa(cod cod2) {
        this.rfx.aaa(cod2);
    }

    @Override
    public void aae(nip nip2) {
        super.aae(nip2);
    }

    @Override
    public void aal(SFVector3 sFVector3, nir nir2) {
        this.gdz().adp(sFVector3);
        this.gdz().aah(nir2);
    }

    @Override
    public void gwm() {
        super.gwm();
        this.srf = new cwo();
        this.srf.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.srf);
        this.srf.aab(this);
    }

    @Override
    public void gwn() {
        super.gwn();
        if (this.srf != null) {
            this.MessageDelegator.aoi(this.srf.getGUID());
            this.srf = null;
        }
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                asf asf2 = (asf)asq2;
                if (!asf2.cxf) break;
                this.hsu();
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }
}

