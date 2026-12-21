// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cyl
extends cyj {
    private cys sor = null;
    private bsm qxq = null;
    private SFVector3 sos = null;
    private nir sot = null;
    private cqp qxp = null;
    private double sou = 0.0;
    private boolean sov = false;
    private boolean sow = false;
    private static int[] sox = null;
    private static int[] soy = null;
    private boolean soz = false;
    private Map spa = ner.rzk();

    public cyl() {
        super(true);
        this.hqd();
        this.qxq = new bsm(this);
        if (sox == null) {
            sox = new int[]{SFResourceConstants.ucl, SFResourceConstants.utx, SFResourceConstants.usa, SFResourceConstants.vaq};
        }
        if (soy == null) {
            soy = new int[]{SFResourceConstants.utr};
        }
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    @Override
    protected void hqd() {
        this.ssw = false;
        this.ssu = true;
        this.ssv = false;
        this.ssx = 0.0f;
        this.ssy = 0.01f;
        this.stb = 2.0;
        this.std = 10800.0;
    }

    @Override
    public void gwm() {
        super.gwm();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.qxq.abe(sFGameTime);
        this.fcd();
        if (!this.huu() && this.htp()) {
            this.htu();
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
        afk afk2 = (afk)map2.get("AttachPoint_Gun Shoot");
        assert (afk2 != null);
        this.sos = afk2.amy();
        this.sot = new nir(afk2.getRotation());
        this.sku = true;
    }

    private void aba(nir nir2) {
        if (this.gdz() == null) {
            return;
        }
        if (this.gdz().getGUID() == null) {
            return;
        }
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.qqb = this.hli();
        mlh2.qqc = this.gdz().gau();
        mlh2.afs = this.getGUID();
        mlh2.njs = false;
        mlh2.ajnu = false;
        mlh2.acom = false;
        mlh2.RelationGUID = this.hlj();
        mlh2.DeltaRot = nir2;
        mlh2.DeltaPos = this.hle();
        mlh2.afs = this.getGUID();
        mlh2.blzl = 256;
        this.MessageDelegator.aaa(mlh2);
        hel hel2 = (hel)this.MessageDelegator.aap(12047, this.getGUID(), net.boyy);
        hel2.RelationGUID = this.hll();
        hel2.DeltaRot = nir2;
        hel2.afnn = 5;
        hel2.gsv = 256;
        this.MessageDelegator.abd(hel2);
    }

    public void aaq(SFVector3 sFVector3, nir nir2) {
        if (this.snw == 0) {
            int n = this.snz.ggs();
            assert (n > 0);
            this.aaq(n, false);
            return;
        }
        if (this.snw > 0) {
            --this.snw;
        }
        if (this.snw == 0) {
            this.ssw = true;
            this.ssy *= 3.0f;
        }
        switch (this.snz.ggu()) {
            case 1: {
                this.aat(sFVector3, nir2);
                break;
            }
            case 2: {
                this.aas(sFVector3, nir2);
                break;
            }
            case 3: {
                this.aar(sFVector3, nir2);
                break;
            }
            case 4: {
                this.aat(sFVector3, nir2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void aar(SFVector3 sFVector3, nir nir2) {
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        SFVector3 sFVector33 = new SFVector3(this.sos);
        sFVector32.add(nir2.akc(sFVector33));
        SFVector3 sFVector34 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector35 = nir2.akc(sFVector34);
        sFVector35.normalize();
        sFVector35.normalize();
        fns fns2 = (fns)this.MessageDelegator.aap(9230, this.GUID, this.MessageDelegator.getGUID());
        fns2.xko = this.snz.ggy();
        fns2.SourcePosition = sFVector32;
        fns2.Position = sFVector32;
        fns2.Direction = sFVector35;
        fns2.etu = this.snz.ggz();
        fns2.SourceRotation = nir2;
        fns2.Radius = this.snz.gfy();
        fns2.hig = SFFunctionConstants.nif;
        fns2.SourceObjectGUID = this.GUID;
        fns2.TargetObjectGUID = this.GUID;
        fns2.ahux = this.gwd();
        if (this.htl() != null) {
            fns2.hjk = this.htl();
        } else {
            assert (this.ssm != null);
            fns2.hjk = this.ssm;
        }
        if (fns2.hjk != null) {
            SFGUID sFGUID = net.bmt(fns2.hjk);
            nhz nhz2 = (nhz)this.spa.get(sFGUID);
            if (nhz2 != null) {
                fns2.ahul = (int[])nhz2.bszv;
                fns2.ahum = (float[])nhz2.bszw;
            }
            fns2.drr = this.soz || aiq.aaa((cgf)this.MessageDelegator.aad(fns2.hjk));
        }
        fns2.hjl = this.getResourceType();
        fns2.hjm = SFSkillConstants.wgx;
        fns2.xsw = 1.0f;
        fns2.Magnitude = this.snz.eyh();
        fns2.Duration = -3.0;
        fns2.ahui = 1.0f;
        fns2.EffectDuration = 5.0;
        fns2.Duration = 6.0;
        fns2.hjo = 1;
        fns2.EffectType = this.snz.gfx();
        fns2.hji = 0;
        fns2.xku = 1;
        fns2.EffectDuration = -3.0;
        fns2.nkm = !this.hrz() ? sox : soy;
        fns2.ahuy = SFFunctionConstants.nia;
        this.MessageDelegator.abf(fns2);
    }

    private void aas(SFVector3 sFVector3, nir nir2) {
        Cloneable cloneable;
        Cloneable cloneable2;
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        nir nir3 = new nir(nir2);
        SFVector3 sFVector33 = new SFVector3(this.sos);
        sFVector32.add(nir3.akc(sFVector33));
        SFVector3 sFVector34 = new SFVector3(0.0f, 0.0f, 1.0f);
        sFVector34 = nir3.akc(sFVector34);
        sFVector34.normalize();
        SFVector3 sFVector35 = sFVector34;
        if (this.snz.ggy() > 0) {
            cloneable2 = this.gdz().getGUID();
            this.aaa(this.snz.ggy(), (SFGUID)cloneable2, sFVector32, (SFGUID)cloneable2, nir2, this.sos);
        }
        cloneable2 = (fnw)this.MessageDelegator.aap(9233, this.GUID, this.MessageDelegator.getGUID());
        ((fnw)cloneable2).etu = this.snz.gfy();
        ((fnw)cloneable2).hig = SFFunctionConstants.nig;
        ((fnw)cloneable2).SourceObjectGUID = this.GUID;
        ((fnw)cloneable2).TargetObjectGUID = this.GUID;
        if (this.htl() != null) {
            ((fnw)cloneable2).hjk = this.htl();
        } else {
            assert (this.ssm != null);
            ((fnw)cloneable2).hjk = this.ssm;
        }
        if (((fnw)cloneable2).hjk != null) {
            cloneable = net.bmt(((fnw)cloneable2).hjk);
            nhz nhz2 = (nhz)this.spa.get(cloneable);
            if (nhz2 != null) {
                ((fnw)cloneable2).ahul = (int[])nhz2.bszv;
                ((fnw)cloneable2).ahum = (float[])nhz2.bszw;
            }
            ((fnw)cloneable2).drr = this.soz || aiq.aaa((cgf)this.MessageDelegator.aad(((fnw)cloneable2).hjk));
        }
        ((fnw)cloneable2).hjl = this.getResourceType();
        ((fnw)cloneable2).hjm = SFSkillConstants.wgx;
        ((fnw)cloneable2).xsw = 1.0f;
        ((fnw)cloneable2).Magnitude = this.snz.eyh();
        ((fnw)cloneable2).Duration = -3.0;
        ((fnw)cloneable2).ahui = 1.0f;
        ((fnw)cloneable2).hjo = 1;
        ((fnw)cloneable2).EffectType = this.snz.gfx();
        ((fnw)cloneable2).hji = 0;
        ((fnw)cloneable2).xku = 1;
        ((fnw)cloneable2).EffectDuration = -3.0;
        ((fnw)cloneable2).SourcePosition = this.gdz().gav();
        ((fnw)cloneable2).Direction = sFVector35;
        ((fnw)cloneable2).Position = sFVector32;
        ((fnw)cloneable2).nkm = !this.hrz() ? sox : soy;
        ((fnw)cloneable2).xki = SFFunctionConstants.nia;
        this.MessageDelegator.abf((SFMessageBase)cloneable2);
        if (this.snz.ggh() > 0) {
            cloneable = (fnw)((SFMessageBase)cloneable2).clone();
            ((fnw)cloneable2).EffectType = this.snz.ggh();
            this.MessageDelegator.abf((SFMessageBase)cloneable);
        }
    }

    private void aat(SFVector3 sFVector3, nir nir2) {
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        SFVector3 sFVector33 = new SFVector3(this.sos);
        sFVector32.add(nir2.akc(sFVector33));
        SFVector3 sFVector34 = new SFVector3(0.0f, 0.0f, 1.0f);
        assert (this.snz != null);
        cku cku2 = (cku)SFGamelogicInfo.sci().get(this.snz.gga());
        assert (cku2 != null);
        cky cky2 = new cky();
        cky2.setGUID(this.MessageDelegator.azx(net.boxo));
        cky2.avl(this.GUID);
        cky2.bev(cku2.getType());
        cky2.aec(sFVector32);
        cky2.aaq(new nir(nir2));
        cky2.aei(this.MessageDelegator.fcs().TotalTime);
        cky2.aed(sFVector34);
        SFGUID[] sFGUIDArray = new SFGUID[]{this.gdz().gau(), this.hli()};
        cky2.aaj(sFGUIDArray);
        this.MessageDelegator.aaa(cky2);
    }

    @Override
    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        assert (sFGUID != null);
        this.aac(sFGUID, sFGUID3, sFGUID4, sFGUID2);
        this.hum();
    }

    @Override
    public void aye(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (sFGUID.equals(this.ssl));
        this.huq();
        this.hun();
        this.hrq();
    }

    private void aac(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.ssl = sFGUID;
        this.ssn = sFGUID4;
        this.sso = sFGUID2;
        this.ssp = sFGUID3;
        this.axo(sFGUID2);
        this.hrr();
        assert (this.getGUID() != null);
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.getGUID(), sFGUID);
        fhs2.mfs = 8;
        fhs2.dhz = 3;
        fhs2.dhy = this.getGUID();
        fhs2.rks = this.gdz().getGUID();
        fhs2.dia = this.getResourceType();
        fhs2.rku = this.getResourceType();
        this.MessageDelegator.abd(fhs2);
        assert (this.hll() != null);
        this.acc(this.hll(), sFGUID4);
    }

    private void hrq() {
        assert (this.hll() != null);
        this.acd(this.hll(), this.ssn);
        this.ayp(this.sso);
        this.hrs();
        assert (this.getGUID() != null);
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.getGUID(), this.ssl);
        fhs2.mfs = 9;
        fhs2.dhy = this.getGUID();
        this.MessageDelegator.abd(fhs2);
        this.ssm = this.ssl;
        this.ssl = null;
        this.ssn = null;
        this.sso = null;
        this.ssp = null;
        this.ssq = null;
        this.aba(this.hlf());
    }

    private void hrr() {
        assert (this.gdz().isReadyToRun());
        assert (this.hli() != null);
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.DeltaPos = this.hri();
        mlg2.DeltaRot = this.hrj();
        mlg2.qqb = this.hli();
        mlg2.qqc = this.ssp;
        mlg2.afs = this.getGUID();
        mlg2.njs = true;
        mlg2.ajnu = true;
        mlg2.RelationGUID = this.hli();
        mlg2.gsw = true;
        mlg2.blzl = 64;
        this.ssr = mlg2.getGUID();
        this.MessageDelegator.aaa(mlg2);
    }

    private void hrs() {
        if (this.ssq == null) {
            return;
        }
        assert (this.ssq != null);
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.DeltaPos = this.hri();
        mlh2.DeltaRot = this.hrj();
        mlh2.qqb = this.getGUID();
        mlh2.qqc = this.getGUID();
        mlh2.afs = this.getGUID();
        mlh2.njs = true;
        mlh2.ajnu = false;
        mlh2.acom = false;
        mlh2.RelationGUID = this.ssq;
        mlh2.blzl = 1;
        this.MessageDelegator.aaa(mlh2);
        this.hru();
        this.ssq = null;
    }

    private void hrt() {
        assert (this.hli() != null);
        assert (this.sso != null);
        assert (this.sss == null);
        this.sss = this.MessageDelegator.kbu();
        gni gni2 = (gni)this.MessageDelegator.aap(775, this.getGUID(), net.boyy);
        gni2.bim(this.hlh());
        gni2.bin(this.sso);
        gni2.ayg(false);
        gni2.aex(true);
        gni2.amo(65);
        gni2.afd(true);
        gni2.RelationType = 1282;
        gni2.abu(this.hri());
        gni2.aac(this.hrj());
        gni2.axs(this.sss);
        this.MessageDelegator.abd(gni2);
    }

    private void hru() {
        if (this.sss == null) {
            return;
        }
        gnp gnp2 = (gnp)this.MessageDelegator.aap(770, this.getGUID(), net.boyy);
        gnp2.RelationType = 1282;
        gnp2.RelationGUID = this.sss;
        this.MessageDelegator.abd(gnp2);
        this.sss = null;
        this.sss = null;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 768: {
                if (sFResponseBase.qvs().equals(this.ssr)) {
                    mrb mrb2 = (mrb)sFResponseBase;
                    if (mrb2.kph() != 0) {
                        assert (false) : "Error in relation!";
                        if (this.ssl != null) {
                            this.ayq(this.ssl);
                            this.aye(this.ssl);
                        }
                        return;
                    }
                    this.ssq = mrb2.gau();
                    if (this.sso == null) {
                        this.hrs();
                    } else {
                        this.hrt();
                        this.htu();
                    }
                    this.huq();
                    break;
                }
                super.receiveResponse(sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8452: {
                if (!(this.soa + this.snx - 0.15 < this.MessageDelegator.fcs().TotalTime)) break;
                this.soa = this.MessageDelegator.fcs().TotalTime;
                fqn fqn2 = (fqn)sFMessageBase;
                if (fqn2.agej != null && fqn2.ahul != null) {
                    this.spa.put(fqn2.agej, new nhz(fqn2.ahul, fqn2.ahum));
                }
                this.soz = fqn2.drr;
                this.aaq(fqn2.Position, fqn2.Rotation);
                break;
            }
            case 777: {
                if (!this.gwi() || !this.htp()) {
                    return;
                }
                gnr gnr2 = (gnr)sFMessageBase;
                if (gnr2.Rotation == null) {
                    return;
                }
                if (!gnr2.Rotation.shl()) {
                    return;
                }
                assert (gnr2.Rotation != null);
                this.aba(gnr2.Rotation);
                break;
            }
            case 14081: {
                gbc gbc2 = (gbc)sFMessageBase;
                this.aaa(gbc2);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gbc gbc2) {
        if (gbc2.agbd == 2) {
            int n = this.snz.ggp();
            if (n < 0) {
                return;
            }
            this.aad(n, gbc2.TargetPosition, null);
            this.aab(gbc2);
        }
    }

    private void aab(gbc gbc2) {
        Cloneable cloneable;
        fnj fnj2 = (fnj)this.MessageDelegator.aap(9224, this.GUID, this.MessageDelegator.getGUID());
        fnj2.hig = SFFunctionConstants.nid;
        fnj2.SourceObjectGUID = this.getGUID();
        fnj2.TargetObjectGUID = gbc2.nla;
        if (this.htl() != null) {
            fnj2.hjk = this.htl();
        } else {
            assert (this.ssm != null);
            fnj2.hjk = this.ssm;
        }
        if (fnj2.hjk != null) {
            cloneable = net.bmt(fnj2.hjk);
            nhz nhz2 = (nhz)this.spa.get(cloneable);
            if (nhz2 != null) {
                fnj2.ahul = (int[])nhz2.bszv;
                fnj2.ahum = (float[])nhz2.bszw;
            }
            fnj2.drr = this.soz || aiq.aaa((cgf)this.MessageDelegator.aad(fnj2.hjk));
        }
        fnj2.hjl = this.getResourceType();
        fnj2.hjm = SFSkillConstants.wgx;
        fnj2.xsw = 1.0f;
        fnj2.Magnitude = this.snz.eyh();
        fnj2.Duration = -3.0;
        fnj2.ahui = 1.0f;
        fnj2.hjo = 1;
        fnj2.EffectType = this.snz.gfx();
        fnj2.hji = 0;
        fnj2.xku = 1;
        fnj2.EffectDuration = -3.0;
        fnj2.SourcePosition = this.gdz().gav();
        fnj2.Radius = this.snz.gfy();
        fnj2.Position = gbc2.TargetPosition;
        fnj2.nkm = !this.hrz() ? sox : soy;
        fnj2.xki = SFFunctionConstants.nia;
        fnj2.nkn = true;
        fnj2.nkl = null;
        if (!fnj2.TargetObjectGUID.equals(net.bpgj)) {
            fnj2.njt = gbc2.dho;
            fnj2.TargetResourceType = gbc2.ResourceType;
        }
        this.MessageDelegator.abf(fnj2);
        if (this.snz.ggh() > 0) {
            cloneable = (fnj)fnj2.clone();
            ((fnj)cloneable).EffectType = this.snz.ggh();
            this.MessageDelegator.abg((SFMessageBase)cloneable);
        }
    }

    @Override
    public void aad(afu afu2, float f) {
        assert (this.qva);
        if (afu2.getType() != 352 || this.srz != null || !this.sst) {
            // empty if block
        }
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
        super.aad(afu2, f);
    }

    public void app(boolean bl) {
        if (!bl) {
            // empty if block
        }
    }

    public void hrv() {
        int n = this.snz.ggr();
        assert (n > 0);
        this.aaq(n, false);
    }

    public void hrw() {
        int n = this.snz.ghd();
        assert (n > 0);
        this.aaq(n, false);
    }

    @Override
    public void aaf(afu afu2) {
        if (afu2.getType() == 352) {
            if (this.sst) {
                return;
            }
            this.apq(false);
        }
        super.aaf(afu2);
    }

    public void apq(boolean bl) {
        this.sst = true;
        bsc bsc2 = (bsc)this.qxq.exz();
        if (bsc2 != null) {
            this.qxq.aaa(5, bsc2);
        }
        super.huh();
        assert (this.qxp != null);
        if (!bl) {
            this.qxp.aad(this);
        }
    }

    public cys hrx() {
        return this.sor;
    }

    public void aae(cys cys2) {
        this.sor = cys2;
    }

    @Override
    public SFGUID hrn() {
        return this.ssm;
    }

    @Override
    public void ayk(SFGUID sFGUID) {
        this.ssm = sFGUID;
    }

    public void aaa(cqp cqp2) {
        this.qxp = cqp2;
    }

    public void hrd() {
        assert (this.hrl() != null);
        if (this.hrl().ggt() > 0) {
            this.aaq(this.hrl().ggt(), false);
        }
    }

    public double hry() {
        return this.sou;
    }

    public void afa(double d) {
        this.sou = d;
    }

    public boolean hrz() {
        return SFGamelogicInfo.sby().adz(this.getResourceType(), SFResourceConstants.uua);
    }
}

