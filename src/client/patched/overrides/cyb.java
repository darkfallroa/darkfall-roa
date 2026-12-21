// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.sfx.SFDespawnVanishEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cyb
extends cya {
    private bqf sks = null;
    private boolean skt = false;
    private SFGUID chyz = null;
    private int chza = Integer.MIN_VALUE;
    private SFVector3 chzb = null;
    private nir chzc = null;
    private boolean sku = false;
    private cki qvw = null;
    private coe rfx = null;
    private cwt skv = null;
    private css skw = null;
    private SFGUID skx = null;
    private SFVector3 sky = null;
    private nir skz = null;
    private final Map cobs = ner.rzk();
    private static final float sla = 0.1f;
    private boolean clne = true;
    private boolean clnf = false;
    private boolean clng = false;
    private static final double clnh = 3.0;
    private double clni = -1.0;
    private double chug = 0.0;

    public cyb() {
        super(false);
        this.rfx = new coe((cnx)this.skr);
        if (!SFDarkfallConfig.saf() || SFDarkfallConfig.sah()) {
            this.qvw = new cki(false);
        }
    }

    public void cleanUp() {
        SFDespawnVanishEffect.aaa((cys)this, (this.skw != null ? 1 : 0) != 0, (Map)this.cobs);
        this.cobs.clear();
        super.cleanUp();
        if (this.qvw != null) {
            this.qvw.cleanUp();
        }
        if (this.skv != null) {
            this.MessageDelegator.aoi(this.skv.getGUID());
            this.skv = null;
        }
        if (this.sks != null) {
            nhv.aav((int)0, (String)"SFBoatClient", (String)("cleanUp() boat streamed OUT, boat GUID=" + String.valueOf(this.getGUID())));
            this.sks.ete();
            this.MessageDelegator.aoi(this.sks.getGUID());
            this.sks = null;
        }
    }

    public SFCameraControllerTypes hpo() {
        return SFCameraControllerTypes.CAMERA_SPHERE_CONTROLLER;
    }

    public void gwm() {
        super.gwm();
        bbm bbm2 = (bbm)SFGamelogicInfo.sdu().get(new Integer(this.getResourceType()));
        if (bbm2 == null) {
            assert (false);
            return;
        }
        this.aaa(bbm2);
        if (this.qvw != null) {
            this.qvw.setMessageDelegator(this.MessageDelegator);
            this.qvw.aad(this.gdz());
            this.qvw.aaf("AttachPoint_Vehicle Damage 01", 25, bbm2.clm());
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            if (afu2 != null) {
                this.qvw.aab(afu2, f);
            }
        }
    }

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

    private void hpp() {
        if (this.sks != null && this.gvx() != null && this.gvx().acw(352)) {
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            float f2 = 0.0f;
            if (afu2.aom() > 0.0f) {
                f2 = afu2.aom() / f;
            }
            f2 = nhd.aax((float)f2, (float)0.1f, (float)1.0f);
            float f3 = this.sec.getMaxVelocity() * f2;
            float f4 = this.sec.cpu() * f2;
            this.sks.setMaxVelocity(f3);
            this.sks.aea(f4);
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        int n;
        super.doTick(sFGameTime);
        this.chug = sFGameTime.TotalTime;
        if (this.chyz != null && this.gdz() != null && (n = nsl.ajp((double)this.MessageDelegator.fcs().TotalTime)) != this.chza) {
            this.chza = n;
            SFVector3 sFVector3 = this.gdz().gav();
            nir nir2 = this.gdz().gax();
            if (sFVector3 != null && nir2 != null && this.abe(sFVector3, nir2)) {
                this.chzb = sFVector3;
                this.chzc = nir2;
                qtm.aad((SFGUID)this.chyz, (nip)new nip(n, new nmm(sFVector3), nir2, false));
            }
        }
        if (!this.skt) {
            if (this.gdz() == null) {
                return;
            }
            if (!this.gdz().isReadyToRun()) {
                return;
            }
            if (this.vjv() > 0) {
                this.chyz = this.htw();
                qtm.aaf((SFGUID)this.gdz().getGUID(), (SFGUID)this.htw(), (SFGUID)this.gdz().gau());
            }
            if (this.sks == null) {
                this.hpt();
            }
            if (this.skv == null && (!SFDarkfallConfig.saf() || SFDarkfallConfig.sah())) {
                this.hpq();
            }
            this.bvl(this.skx == null);
            this.skt = true;
        }
        this.wgo();
        this.fcd();
        this.sks.doTick(sFGameTime);
        this.hpr();
        this.rfx.abj(sFGameTime);
    }

    private void hpq() {
        assert (this.sec != null);
        if (this.sec == null) {
            return;
        }
        this.skv = new cwt(this.hpn());
        if (!this.sec.cmb().equals("")) {
            this.skv.aga(this.sec.cmb());
        }
        if (!this.sec.cma().equals("")) {
            this.skv.afz(this.sec.cma());
        }
        if (!this.sec.cmd().equals("")) {
            this.skv.agc(this.sec.cmd());
        }
        if (!this.sec.cmf().equals("")) {
            this.skv.age(this.sec.cmf());
        }
        if (!this.sec.cme().equals("")) {
            this.skv.agd(this.sec.cme());
        }
        if (!this.sec.cmg().equals("")) {
            this.skv.agf(this.sec.cmg());
        }
        if (!this.sec.cmc().equals("")) {
            this.skv.agb(this.sec.cmc());
        }
        if (!this.sec.cpf().equals("")) {
            this.skv.agr(this.sec.cpf());
        }
        if (!this.sec.cpg().equals("")) {
            this.skv.ags(this.sec.cpg());
        }
        this.skv.aaa((cjm)this.gdz());
        this.skv.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.skv);
    }

    public void aaf(cys cys2) {
        super.aaf(cys2);
        SFDespawnVanishEffect.aaa((Map)this.cobs, (cys)cys2);
    }

    public void aaa(css css2, SFVector3 sFVector3, nir nir2) {
        if (this.sky == null) {
            return;
        }
        assert (css2 != null);
        this.hpp();
        if (sFVector3.equals((Object)this.sky)) {
            this.skw = css2;
            this.skx = css2.getGUID();
            this.bvl(false);
            if (this.skv != null) {
                this.skv.hmm();
            }
        }
    }

    public void aaf(css css2) {
        assert (css2 != null);
        if (css2 == this.skw) {
            this.hps();
        }
    }

    private void hpr() {
        if (this.skx == null) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().aad(this.skx) == null) {
            this.hps();
        }
    }

    private void hps() {
        this.skw = null;
        this.skx = null;
        this.bvl(true);
        if (this.skv != null) {
            this.skv.hmn();
        }
    }

    private void hpt() {
        assert (this.sec != null);
        this.sks = new bqf((SFPhysicalObject)this);
        this.sks.setGUID(this.MessageDelegator.kbu());
        this.sks.adr(this.sec.cph());
        this.sks.ads(this.sec.cpi());
        this.sks.setMaxVelocity(this.sec.getMaxVelocity());
        this.sks.aea(this.sec.cpu());
        this.sks.adt(this.sec.cpj());
        this.sks.adu(this.sec.cpk());
        this.sks.adv(this.sec.cpl());
        this.MessageDelegator.aaa((SFObject)this.sks);
        nhv.aav((int)0, (String)"SFBoatClient", (String)("createBoatController() boat streamed IN, boat GUID=" + String.valueOf(this.getGUID())));
    }

    private void fcd() {
        if (this.sku) {
            return;
        }
        if (this.gdz() == null) {
            return;
        }
        Map map = afl.acb((String)this.gdz().getFileName());
        assert (map != null);
        afk afk2 = (afk)map.get("AttachPoint Vehicle Camera");
        assert (afk2 != null);
        this.ssi = afk2.amy();
        afk2 = (afk)map.get("AttachPoint Vehicle Camera Distance");
        assert (afk2 != null);
        SFVector3 sFVector3 = new SFVector3(afk2.amy());
        sFVector3.subtract(this.ssi);
        this.ssj = sFVector3.length();
        afk2 = (afk)map.get("AttachPoint_Vehicle Steering Wheel Player");
        if (afk2 != null) {
            this.sky = afk2.amy();
            this.skz = new nir(afk2.getRotation());
        } else {
            this.sky = null;
            this.skz = null;
        }
        this.sku = true;
    }

    public void hpu() {
        assert (this.sks != null);
        assert (!this.gvu());
        cjm cjm2 = (cjm)this.gdz();
        cjm2.gdc().gdt();
        ((cmq)this.skr).gmo();
        this.sks.setActive(true);
        this.hts();
        cjm2.gdb().ges();
    }

    public void hpv() {
        assert (this.sks != null);
        assert (!this.gvu());
        this.sks.setActive(false);
        cjm cjm2 = (cjm)this.gdz();
        if (cjm2 == null) {
            return;
        }
        cjm2.gdc().gdr();
        if (cjm2.gdb() != null) {
            cjm2.gdb().get();
        }
    }

    public void acx(SFVector3 sFVector3) {
        if (this.sks == null) {
            return;
        }
        if (this.sks.isActive()) {
            this.sks.acx(sFVector3);
        }
    }

    public void aab(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
    }

    public void aae(nip nip2) {
        super.aae(nip2);
    }

    public void aap(SFVector3 sFVector3, nir nir2) {
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }

    public void aab(cnw cnw2, boolean bl) {
        assert (this.ssn != null);
        if (bl) {
            esa esa2 = (esa)this.MessageDelegator.aap(12815, this.GUID, this.ssn);
            esa2.gqz = cnw2.gnp();
            this.MessageDelegator.abd((SFMessageBase)esa2);
        }
    }

    public final void aaa(cod cod2) {
        this.rfx.aaa(cod2);
    }

    private void bvl(boolean bl) {
        if (bl != this.clne) {
            this.clni = -1.0;
        }
        this.clne = bl;
        this.wgo();
    }

    private void wgo() {
        if (this.clng && this.clnf == this.clne) {
            return;
        }
        if (SFDarkfallConfig.saf() && !SFDarkfallConfig.sah()) {
            return;
        }
        if (this.clne) {
            if (this.chug <= 0.0) {
                return;
            }
            if (this.clni < 0.0) {
                this.clni = this.chug;
                return;
            }
            if (this.chug - this.clni < 3.0) {
                return;
            }
        }
        if (this.gdz() == null || this.gdz().gau() == null) {
            return;
        }
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.bjk(false);
        mkj2.avf(false);
        mkj2.drg(16384);
        mkj2.blu(this.getGUID());
        mkj2.ahm(this.gdz().gau());
        mkj2.bmh(this.clne ? this.gdz().gau() : SFGUID.RESERVED_GUID);
        this.MessageDelegator.aaa((mfr)mkj2);
        this.clnf = this.clne;
        this.clng = true;
    }

    private boolean abe(SFVector3 sFVector3, nir nir2) {
        if (this.chzb == null || this.chzc == null) {
            return true;
        }
        if (sFVector3.x != this.chzb.x || sFVector3.y != this.chzb.y || sFVector3.z != this.chzb.z) {
            return true;
        }
        return nir2.x != this.chzc.x || nir2.y != this.chzc.y || nir2.z != this.chzc.z || nir2.btms != this.chzc.btms;
    }
}

