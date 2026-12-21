// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.physicalobject.sfx.SFDespawnVanishEffect;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cym
extends SFGunTank
implements cyy {
    private bqo spp = null;
    private boolean skt = false;
    private boolean sku = false;
    private cyk spq = null;
    private SFGUID spr = null;
    private SFGUID sps = null;
    private SFVector3 sky = null;
    private nir skz = null;
    private cws spt = null;
    private css spu = null;
    private SFGUID spv = null;
    private cki qvw = null;
    private cyw spw = null;
    private Map spx = ner.rzk();
    private final Map coch = ner.rzk();
    private static final double spy = (double)0.01f;
    private coe rfx = new coe(this.spe);
    private static final float spz = 0.2f;
    private boolean sqa = false;

    public cym() {
        super(false);
        if (!SFDarkfallConfig.saf() || SFDarkfallConfig.sah() || SFDarkfallConfig.sag()) {
            this.qvw = new cki(false);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void apr(boolean bl) {
        this.sqa = bl;
    }

    @Override
    public SFCameraControllerTypes hpo() {
        return SFCameraControllerTypes.CAMERA_POS_ROT_RELATION;
    }

    public boolean hrp() {
        if (this.spq == null) {
            return false;
        }
        return this.spq.hrp();
    }

    public void hrm() {
        if (this.spq != null) {
            this.spq.hrm();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8452: {
                if (this.spq == null) {
                    return;
                }
                this.spq.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        bbd bbd2 = (bbd)SFGamelogicInfo.sdt().get(new Integer(this.getResourceType()));
        if (bbd2 == null) {
            assert (false) : "No landvehicleinfo for this: " + this.gwa();
            return;
        }
        this.aaa(bbd2);
        if (this.gwe()) {
            assert (this.gdz().gau() != null);
            this.spw = new cyw(this, this.gdz().gau());
            this.spw.setGUID(this.MessageDelegator.kbu());
            this.spw.bmc(SFResourceConstants.vft);
            this.MessageDelegator.aaa(this.spw);
        }
        if (this.qvw != null) {
            this.qvw.setMessageDelegator(this.MessageDelegator);
            this.qvw.aad(this.gdz());
            this.qvw.amu(true);
            this.qvw.aaf("AttachPoint_Vehicle Damage 01", 25, this.spc.clm());
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            if (afu2 != null) {
                this.qvw.aab(afu2, f);
            }
        }
    }

    @Override
    public void aad(afu afu2, float f) {
        if (afu2.getType() == 352) {
            this.aag(afu2);
        }
        super.aad(afu2, f);
    }

    private void aag(afu afu2) {
        float f = this.gvx().adc(352);
        if (this.qvw != null) {
            this.qvw.aab(afu2, f);
        }
        this.hpp();
    }

    @Override
    public float dmi() {
        if (this.gvx() != null && this.gvx().acw(352)) {
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            float f2 = 0.0f;
            if (afu2.aom() > 0.0f) {
                f2 = afu2.aom() / f;
            }
            f2 = nhd.aax(f2, 0.2f, 1.0f);
            float f3 = this.spc.cmm() * f2;
            return f3;
        }
        return 0.0f;
    }

    private void hpp() {
        if (this.spp != null && this.gvx() != null && this.gvx().acw(352)) {
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            float f2 = 0.0f;
            if (afu2.aom() > 0.0f) {
                f2 = afu2.aom() / f;
            }
            f2 = nhd.aax(f2, 0.2f, 1.0f);
            float f3 = this.spc.cmm() * f2;
            this.agb(f3);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.skt) {
            if (this.gdz() == null) {
                return;
            }
            if (!this.gdz().isReadyToRun()) {
                return;
            }
            if (this.spp == null) {
                this.hse();
            }
            if (this.spt == null && (!SFDarkfallConfig.saf() || SFDarkfallConfig.sah())) {
                this.hsf();
            }
            this.skt = true;
        }
        this.fcd();
        this.spp.doTick(sFGameTime);
        ((cos)this.spe).doTick(sFGameTime);
        this.hsh();
        this.rfx.abj(sFGameTime);
    }

    @Override
    public void cleanUp() {
        SFDespawnVanishEffect.aaa(this, this.spu != null, this.coch);
        this.coch.clear();
        super.cleanUp();
        if (this.spt != null) {
            this.MessageDelegator.aoi(this.spt.getGUID());
            this.spt = null;
        }
        if (this.qvw != null) {
            this.qvw.cleanUp();
        }
        if (this.spw != null) {
            this.MessageDelegator.aoi(this.spw.getGUID());
            this.spw = null;
        }
        if (this.spq != null) {
            this.spq.xbs();
        }
    }

    private void hse() {
        assert (this.spc != null);
        this.spp = new bqo(this);
        this.spp.age(this.spc.cmn());
        this.spp.agd((float)Math.PI);
        this.spp.agf(this.spc.cmo());
        this.spp.agg(this.spc.cmp());
        this.spp.agh(this.spc.cmq());
        this.spp.agi(this.spc.cmr());
        this.spp.agk(this.spc.cmt());
        this.spp.agj(this.spc.cms());
        this.spp.agl(this.spc.cmu());
        this.spp.agm(this.spc.cmv());
        this.spp.agn(this.spc.cmw());
        this.spp.adt(this.spc.cmx());
        this.spp.ago(this.spc.cmy());
        this.spp.agp(this.spc.cmz());
        this.spp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.spp);
    }

    private void hsf() {
        assert (this.spc != null);
        this.spt = new cws();
        if (this.spc.cmb() != "") {
            this.spt.aga(this.spc.cmb());
        }
        if (this.spc.cma() != "") {
            this.spt.afz(this.spc.cma());
        }
        if (this.spc.cmd() != "") {
            this.spt.agc(this.spc.cmd());
        }
        if (this.spc.cmf() != "") {
            this.spt.age(this.spc.cmf());
        }
        if (this.spc.cme() != "") {
            this.spt.agd(this.spc.cme());
        }
        if (this.spc.cmg() != "") {
            this.spt.agf(this.spc.cmg());
        }
        if (this.spc.cmc() != "") {
            this.spt.agb(this.spc.cmc());
        }
        this.spt.aaa((cjm)this.gdz());
        this.spt.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.spt);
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
        afk afk2 = (afk)map2.get("AttachPoint Vehicle Camera");
        assert (afk2 != null);
        this.ssi = afk2.amy();
        this.ssk = new nir(afk2.getRotation());
        afk2 = (afk)map2.get("AttachPoint Vehicle Camera Distance");
        if (afk2 != null) {
            SFVector3 sFVector3 = new SFVector3(afk2.amy());
            sFVector3.subtract(this.ssi);
            this.ssj = sFVector3.length();
        } else {
            this.ssj = 0.0f;
        }
        afk2 = (afk)map2.get("AttachPoint_Vehicle Steering Wheel Player");
        if (afk2 != null) {
            this.sky = afk2.amy();
            this.skz = new nir(afk2.getRotation());
        } else {
            this.sky = null;
            this.skz = null;
        }
        this.sku = true;
    }

    @Override
    public void hpu() {
        assert (this.spp != null);
        assert (!this.gvu());
        cjm cjm2 = (cjm)this.gdz();
        cjm2.wxe();
        cjm2.gdc().gdt();
        this.xce();
        this.spp.setActive(true);
        this.hts();
        if (this.spq != null) {
            this.spq.bwy(true);
            this.spq.hpu();
        }
        cjm2.gdb().ges();
    }

    @Override
    public void hpv() {
        assert (this.spp != null);
        assert (!this.gvu());
        cjm cjm2 = (cjm)this.gdz();
        if (cjm2.gdc() != null) {
            cjm2.gdc().gdr();
        }
        cjm2.aat(this.xcd());
        this.spp.setActive(false);
        if (this.spq != null) {
            this.spq.hpv();
        }
        if (cjm2.gdb() != null) {
            cjm2.gdb().get();
        }
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (this.spp == null) {
            return;
        }
        if (this.spp.isActive()) {
            this.spp.acx(sFVector3);
        }
    }

    @Override
    public void aab(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (this.spp == null) {
            return;
        }
        if (this.spp.isActive() && this.spq != null) {
            this.spq.aab(sFVector3, sFVector32, sFVector33);
        }
    }

    public void bly(int n) {
        if (!SFDarkfallConfig.saf()) {
            gdp gdp2 = (gdp)this.MessageDelegator.aap(1040, this.GUID, this.sps);
            gdp2.pxf = n;
            this.MessageDelegator.abd(gdp2);
        }
    }

    @Override
    public void aae(nip nip2) {
        super.aae(nip2);
    }

    @Override
    public void aap(SFVector3 sFVector3, nir nir2) {
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }

    public cyk hsg() {
        return this.spq;
    }

    public void aaa(cyk cyk2) {
        this.spq = cyk2;
    }

    @Override
    public void amh(int n) {
        super.amh(n);
        if (!SFDarkfallConfig.saf()) {
            this.sps = net.acu(this.getGUID(), this.adp);
        }
    }

    @Override
    public void aar(int n, SFGUID sFGUID) {
        assert (this.gwe());
        if (!this.gwe()) {
            return;
        }
        if (this.spu == null) {
            return;
        }
        if (!this.spu.hal()) {
            return;
        }
        Double d = (Double)this.spx.get(sFGUID);
        if (d != null && d + (double)0.01f > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.spx.put(sFGUID, this.MessageDelegator.fcs().TotalTime);
        hbv hbv2 = (hbv)this.MessageDelegator.aap(27140, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(hbv2);
    }

    @Override
    public void aaf(cys cys2) {
        SFDespawnVanishEffect.aaa(this.coch, cys2);
        if (!(cys2 instanceof cyk)) {
            return;
        }
        cyk cyk2 = (cyk)cys2;
        if (!cyk2.ggw()) {
            return;
        }
        this.spq = cyk2;
        assert (this.adp >= 0);
        if (!SFDarkfallConfig.saf()) {
            this.spr = net.acu(this.spq.getGUID(), this.adp);
        }
    }

    @Override
    public void aaa(css css2, SFVector3 sFVector3, nir nir2) {
        if (this.sky == null) {
            return;
        }
        assert (css2 != null);
        if (sFVector3.equals(this.sky)) {
            this.spu = css2;
            this.spv = css2.getGUID();
            if (this.spt != null) {
                this.spt.hmm();
            }
            if (this.spq != null && css2.hal()) {
                this.spq.ayl(this.gwd());
            }
        }
        this.hpp();
        if (css2.hal() && this.gwe() && this.spw != null) {
            this.spw.cqz();
        }
    }

    @Override
    public void aaf(css css2) {
        assert (css2 != null);
        if (css2 == this.spu) {
            this.hsi();
            if (this.spq != null) {
                this.spq.hro();
            }
        }
        this.spx.clear();
        if (css2.hal() && this.gwe() && this.spw != null) {
            this.spw.cqy();
        }
    }

    private void hsh() {
        if (this.spv == null) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().aad(this.spv) == null) {
            this.hsi();
        }
    }

    private void hsi() {
        this.spu = null;
        this.spv = null;
        if (this.spt != null) {
            this.spt.hmn();
        }
    }

    @Override
    public void agb(float f) {
        if (this.spp == null) {
            return;
        }
        if (this.spp.isActive()) {
            this.spp.agb(f);
        }
    }

    @Override
    public void etv() {
    }

    @Override
    public void ads(SFVector3 sFVector3) {
        ((cos)this.spe).ajb(sFVector3.length());
    }

    @Override
    public final void aaa(cod cod2) {
        this.rfx.aaa(cod2);
    }
}

