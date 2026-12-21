// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cyn
extends SFGunTank {
    private cqp qxp = null;
    private int nhn = -1;
    private List smt = ner.dwb(20);
    private List sqc = ner.dwb(5);
    private cyj sqd = null;
    private nig smw = new nig();
    private rgh coci = null;
    private int smy = 0;
    private int spk = 0;
    private double sou = 0.0;
    private SFVector3 snb = null;
    private nir snc = null;
    private boolean sqe = false;
    private double sqf = 0.0;
    private static final float sqg = -0.05f;
    private static final float sqh = -0.1f;
    private static final float sqi = -0.5f;
    private int pxf = 1;
    private double sqj = 0.0;
    private bsm qxq = null;

    public cyn() {
        super(true);
        this.hqd();
        this.qxq = new bsm(this);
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
        this.std = 43200.0;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        nip nip2;
        super.doTick(sFGameTime);
        if (this.coci != null) {
            if (this.coci.wpv()) {
                this.smw.clear();
            }
            this.coci.aek(sFGameTime.TotalTime);
        }
        if ((nip2 = this.smw.act(sFGameTime)) != null) {
            if (this.gdz() != null) {
                SFVector3 sFVector3 = nip2.shh();
                this.gdz().aak(sFVector3, nip2.shj());
                if (this.htl() == null) {
                    this.aac(this.gwd(), nip2);
                }
            }
            this.aaj(nip2);
        }
        this.hsj();
        this.qxq.abe(sFGameTime);
    }

    private void hsj() {
        if (this.pxf == 1) {
            return;
        }
        if (this.sqj + 1.0 > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        float f = 0.0f;
        switch (this.pxf) {
            case 2: {
                f = -0.05f;
                break;
            }
            case 3: {
                f = -0.1f;
                break;
            }
            case 4: {
                f = -0.5f;
                break;
            }
            default: {
                f = -0.5f;
            }
        }
        this.sqj = this.MessageDelegator.fcs().TotalTime;
        this.ajq(f);
    }

    public int hqo() {
        return this.nhn;
    }

    public void blt(int n) {
        this.nhn = n;
    }

    public void aab(cyj cyj2) {
        this.smt.add(cyj2);
    }

    public int hqn() {
        return this.smy;
    }

    public void bls(int n) {
        this.smy = n;
    }

    public boolean hsk() {
        if (this.smy != this.smt.size()) {
            return false;
        }
        return this.spk == this.sqc.size();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.coci != null && this.coci.aai(sFMessageBase)) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 11076: {
                gvt gvt2 = (gvt)this.MessageDelegator.aap(11077, this.getGUID(), sFMessageBase.aej());
                this.MessageDelegator.aab(sFMessageBase, gvt2);
                if (this.gdz() != null) {
                    gvt2.Position = this.gdz().gav();
                }
                this.MessageDelegator.abd(gvt2);
                break;
            }
            case 20482: {
                gch gch2 = (gch)sFMessageBase;
                if (gch2.pql == null) {
                    return;
                }
                if (this.coci != null && this.coci.wpu()) {
                    return;
                }
                this.smw.aam(gch2.pql);
                break;
            }
            case 1039: {
                assert (false) : "Shouldn't be used";
                break;
            }
            case 1040: {
                this.aaa((gdp)sFMessageBase);
                break;
            }
            case 8452: {
                fqn fqn2 = (fqn)sFMessageBase;
                this.aaa(fqn2);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdp gdp2) {
        this.pxf = gdp2.pxf;
    }

    void aaj(nip nip2) {
        for (cyj cyj2 : this.smt) {
            if (cyj2.gdz() == null) continue;
            boolean bl = this.sqd != null && this.sqd.getGUID().equals(cyj2.getGUID());
            cyj2.aaa(nip2, !bl);
        }
    }

    private void aaa(fqn fqn2) {
        if (this.sqd == null) {
            return;
        }
        this.sqd.receiveMessage(fqn2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        mrb mrb2;
        if (this.coci != null && this.coci.aaa(sFResponseBase)) {
            return;
        }
        if (sFResponseBase.roa() == 768 && (mrb2 = (mrb)sFResponseBase).qvs().equals(this.ssr)) {
            if (mrb2.kph() == 0) {
                this.ssq = mrb2.gau();
                if (this.sso != null) {
                    this.hsl();
                    this.axo(this.sso);
                    this.htu();
                    this.huq();
                } else {
                    this.aym(null);
                }
            } else {
                assert (false) : "Error in relation!";
                if (this.ssl != null) {
                    this.ayq(this.ssl);
                    this.aye(this.ssl);
                    return;
                }
            }
            this.ssr = null;
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    public SFVector3 hqq() {
        return this.snb;
    }

    public void aeu(SFVector3 sFVector3) {
        this.snb = sFVector3;
    }

    public nir hqr() {
        return this.snc;
    }

    public void aaw(nir nir2) {
        this.snc = nir2;
    }

    private void hsl() {
        this.sss = this.MessageDelegator.kbu();
        gni gni2 = (gni)this.MessageDelegator.aap(775, this.getGUID(), net.boyy);
        gni2.bim(this.gdz().getGUID());
        gni2.bin(this.sso);
        gni2.ayg(false);
        gni2.aex(true);
        gni2.amo(65);
        gni2.RelationType = 1282;
        gni2.afd(true);
        gni2.abu(this.hqq());
        gni2.aac(this.hqr());
        gni2.axs(this.sss);
        this.MessageDelegator.abd(gni2);
    }

    private void hsm() {
        if (this.sss == null) {
            return;
        }
        gnp gnp2 = (gnp)this.MessageDelegator.aap(770, this.getGUID(), net.boyy);
        gnp2.RelationType = 1282;
        gnp2.RelationGUID = this.sss;
        this.MessageDelegator.abd(gnp2);
        this.sss = null;
    }

    @Override
    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        assert (sFGUID != null);
        if (this.coci != null) {
            this.coci.stop();
        }
        this.aad(sFGUID, sFGUID3, sFGUID4, sFGUID2);
        this.smw.bmb();
        this.ste = net.bmt(sFGUID);
        this.hum();
    }

    @Override
    public void aye(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (sFGUID.equals(this.ssl));
        this.huq();
        this.hun();
        this.hsn();
        this.smw.stop();
        this.xbz();
    }

    private void xbz() {
        if (this.gdz() == null || this.MessageDelegator == null) {
            return;
        }
        if (this.coci == null) {
            this.coci = new rgh(this.MessageDelegator, this.getGUID(), new rmd(this));
        }
        this.coci.bmb();
    }

    @Override
    public void gwn() {
        if (this.coci != null) {
            this.coci.wps();
        }
        super.gwn();
    }

    private void aad(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.ssl = sFGUID;
        this.ssn = sFGUID4;
        this.sso = sFGUID2;
        this.ssp = sFGUID3;
        this.hso();
        assert (this.getGUID() != null);
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.getGUID(), sFGUID);
        fhs2.mfs = 8;
        fhs2.dhz = 5;
        fhs2.dhy = this.getGUID();
        fhs2.rks = this.gdz().getGUID();
        fhs2.dia = this.getResourceType();
        fhs2.rku = this.hsp() != null ? this.hsp().getResourceType() : 0;
        this.MessageDelegator.abd(fhs2);
        this.abz(this.gdz().getGUID(), sFGUID4);
        if (this.sqd != null) {
            this.sqd.ayn(this.ssl);
            this.sqd.ays(this.ssn);
            this.sqd.ayu(this.sso);
            this.sqd.ayt(this.ssp);
        }
        if (SFDarkfallConfig.sah()) {
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.drg(1);
            mkj2.blu(this.GUID);
            mkj2.ahm(this.gdz().gau());
            mkj2.afd(false);
            this.MessageDelegator.aaa(mkj2);
        }
    }

    private void hsn() {
        this.aby(this.gdz().getGUID(), this.ssn);
        this.ayp(this.sso);
        this.aym(this.ssp);
        assert (this.getGUID() != null);
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.getGUID(), this.ssl);
        fhs2.mfs = 9;
        fhs2.dhy = this.getGUID();
        this.MessageDelegator.abd(fhs2);
        if (this.sqd != null) {
            this.sqd.ayk(this.ssl);
            this.sqd.ayn(null);
            this.sqd.ays(null);
            this.sqd.ayu(null);
            this.sqd.ayt(null);
        }
        this.ssl = null;
        this.ssn = null;
        this.sso = null;
        this.ssp = null;
        this.ssq = null;
        if (SFDarkfallConfig.sah()) {
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.drg(1);
            mkj2.blu(this.GUID);
            mkj2.ahm(this.gdz().gau());
            mkj2.afd(true);
            this.MessageDelegator.aaa(mkj2);
        }
    }

    private void hso() {
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.DeltaPos = this.hqq();
        mlg2.DeltaRot = this.hqr();
        mlg2.qqb = this.gdz().gau();
        mlg2.qqc = this.ssp;
        mlg2.afs = this.getGUID();
        mlg2.njs = true;
        mlg2.ajnu = true;
        mlg2.gsw = true;
        mlg2.RelationGUID = this.gdz().gau();
        mlg2.blzl = 64;
        this.ssr = mlg2.getGUID();
        this.MessageDelegator.aaa(mlg2);
    }

    private void aym(SFGUID sFGUID) {
        if (this.ssq == null) {
            return;
        }
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.DeltaPos = this.hqq();
        mlh2.DeltaRot = this.hqr();
        mlh2.qqb = this.getGUID();
        mlh2.qqc = this.getGUID();
        mlh2.afs = this.getGUID();
        mlh2.njs = true;
        mlh2.ajnu = true;
        mlh2.RelationGUID = this.ssq;
        mlh2.blzl = 1;
        this.MessageDelegator.aaa(mlh2);
        this.ssq = null;
        this.hsm();
    }

    public cyj hsp() {
        return this.sqd;
    }

    public void aac(cyj cyj2) {
        this.sqd = cyj2;
    }

    @Override
    public void aaf(afu afu2) {
        if (afu2.getType() == 352) {
            if (this.sst) {
                return;
            }
            this.hqk();
        }
        super.aaf(afu2);
    }

    public void hqj() {
        this.sst = true;
        super.huh();
    }

    private void hqk() {
        this.sst = true;
        bsc bsc2 = (bsc)this.qxq.exz();
        if (bsc2 != null) {
            this.qxq.aaa(5, bsc2);
        }
        super.huh();
        assert (this.qxp != null);
        this.qxp.aad(this);
    }

    @Override
    public void aad(afu afu2, float f) {
        assert (this.qva);
        if (afu2.getType() == 352) {
            // empty if block
        }
        super.aad(afu2, f);
    }

    public void hql() {
    }

    public void hqm() {
        for (cys cys2 : this.smt) {
            cys2.hlc();
            ((cyl)cys2).app(true);
            this.MessageDelegator.aoi(cys2.getGUID());
        }
        this.smt.clear();
        for (cys cys2 : this.sqc) {
            cys2.hlc();
            this.MessageDelegator.aoi(cys2.getGUID());
        }
        this.sqc.clear();
    }

    public void hrd() {
        assert (this.hsc() != null);
        if (this.spc.clp() > 0) {
            this.aaq(this.spc.clp(), false);
        }
    }

    public void hre() {
        assert (this.hsc() != null);
        if (this.spc.clz() > 0) {
            this.aaq(this.spc.clz(), false);
        }
    }

    public List hqw() {
        return this.smt;
    }

    public void aaa(cqp cqp2) {
        this.qxp = cqp2;
    }

    public double hry() {
        return this.sou;
    }

    public void afa(double d) {
        this.sou = d;
    }

    public int hsq() {
        return this.spk;
    }

    public void blz(int n) {
        this.spk = n;
    }

    public void aag(cys cys2) {
        this.sqc.add(cys2);
    }
}

