// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cyr
extends cyp {
    private boolean skt = false;
    private int nhn = -1;
    private SFVector3 srm = null;
    private nir srn = null;
    private SFVector3 sro = null;
    private SFVector3 srp = null;
    private String srq = null;
    private SFGUID rdd = null;
    private clk srr = null;
    private double srs = -1.0;
    private boolean srt = false;
    private static final int sru = 5;
    private int srv = 0;
    private int srw = 0;
    private rgh coci = null;
    private bsm qxq = null;

    public cyr() {
        super(true);
        this.hqd();
        this.qxq = new bsm(this);
    }

    @Override
    public bsh gwl() {
        return this.qxq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.qxq.abe(sFGameTime);
        if (this.srt) {
            this.hea();
        }
        if (this.coci != null) {
            this.coci.aek(sFGameTime.TotalTime);
        }
    }

    private void hea() {
        if (this.coci != null && this.coci.wpt()) {
            this.srt = false;
            return;
        }
        if (!this.gwi()) {
            this.srt = false;
            return;
        }
        if (this.gdz() == null) {
            this.srt = false;
            return;
        }
        int n = nsl.ajp(this.MessageDelegator.fcs().TotalTime);
        if (this.srv == n) {
            return;
        }
        nip nip2 = new nip(n, this.gdz().gav(), this.gdz().gax(), true);
        this.srv = n;
        this.aac(this.gwd(), nip2);
        --this.srw;
        if (this.srw <= 0) {
            this.srt = false;
        }
    }

    @Override
    protected void hqd() {
        this.ssw = false;
        this.ssu = false;
        this.ssv = false;
        this.ssx = 0.01f;
        this.ssy = 0.01f;
        this.stb = 10.0;
        this.std = 3600.0;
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
                if (this.gdz() == null) {
                    return;
                }
                if (this.coci != null && this.coci.wpu()) {
                    return;
                }
                this.gdz().aak(gch2.pql.shh(), gch2.pql.shj());
                break;
            }
            case 1039: {
                assert (false) : "Shouldn't be used";
                break;
            }
            case 11010: {
                this.aaa((gyf)sFMessageBase);
                break;
            }
            case 20481: {
                this.aaa((gcf)sFMessageBase);
                break;
            }
            case 6403: {
                this.aaa((gjo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gjo gjo2) {
        assert (this.qva);
        ddy ddy2 = (ddy)SFGamelogicInfo.seh().get(gjo2.qkm);
        if (ddy2 == null) {
            if (this.rdd != null) {
                this.gvz().abh(this.rdd);
                this.MessageDelegator.bel(this.rdd);
                this.rdd = null;
            }
        } else {
            if (this.sst) {
                return;
            }
            if (this.rdd != null) {
                this.gvz().abh(this.rdd);
                this.MessageDelegator.bel(this.rdd);
                this.rdd = null;
            }
            assert (this.rdd == null);
            azz azz2 = new azz();
            azz2.aiu(this.MessageDelegator.kbu());
            azz2.abc(-2.0);
            azz2.aou(1);
            azz2.aov(5);
            azz2.aow(1);
            azz2.aiv(net.boys);
            azz2.aox(gjo2.qkm);
            azz2.aoy(SFSkillConstants.wgt);
            azz2.aoz(ddy2.ual);
            azz2.apa(1);
            azz2.aot(352);
            azz2.acl(ddy2.uak);
            azz2.ack(0.0f);
            azz2.acm(0.0f);
            this.aaa(azz2, this.gdz().gav());
            this.rdd = azz2.cik();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (this.coci != null && this.coci.aaa(sFResponseBase)) {
            return;
        }
        if (sFResponseBase.roa() == 768) {
            mrb mrb2 = (mrb)sFResponseBase;
            if (mrb2.qvs().equals(this.ssr)) {
                if (mrb2.kph() == 0) {
                    this.ssq = mrb2.gau();
                    if (this.sso == null) {
                        this.hsz();
                    } else {
                        this.hta();
                        this.htu();
                        this.axo(this.sso);
                    }
                } else {
                    nhv.aav(5, "SFMount", "receiveResponse() ERROR IN RELATION!");
                    assert (false) : "Error in relation!";
                    if (this.ssl != null) {
                        this.ayq(this.ssl);
                        this.aye(this.ssl);
                        return;
                    }
                }
                this.huq();
                this.ssr = null;
                return;
            }
        } else if (sFResponseBase.roa() == 5380) {
            mse mse2 = (mse)sFResponseBase;
            if (this.htp()) {
                return;
            }
            mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
            mlg2.njs = true;
            mlg2.gsw = true;
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        SFGUID sFGUID5;
        assert (sFGUID != null);
        if (this.coci != null) {
            this.coci.stop();
        }
        this.srt = false;
        this.aae(sFGUID, sFGUID3, sFGUID4, sFGUID2);
        this.ste = sFGUID5 = net.bmt(sFGUID);
        if (sFGUID5.equals(this.hnn())) {
            this.uuj();
        }
        this.xca();
        this.hum();
    }

    @Override
    public void aye(SFGUID sFGUID) {
        cll cll2;
        assert (sFGUID != null);
        assert (sFGUID.equals(this.ssl));
        this.srt = true;
        this.srw = 5;
        this.srv = -1;
        this.huq();
        this.hun();
        this.hsx();
        this.xbz();
        SFGUID sFGUID2 = net.bmt(sFGUID);
        if (!this.huu() && sFGUID2.equals(this.hnn()) && (cll2 = this.xcb()) != null) {
            cll2.aaa(this, sFGUID2);
        }
    }

    @Override
    public void hno() {
        super.hno();
        this.xca();
    }

    private void xca() {
        cll cll2 = this.xcb();
        if (cll2 != null) {
            cll2.aab(this);
        }
    }

    private cll xcb() {
        if (this.srr instanceof cll) {
            return (cll)this.srr;
        }
        return null;
    }

    private void aae(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.ssl = sFGUID;
        this.ssn = sFGUID4;
        this.sso = sFGUID2;
        this.ssp = sFGUID3;
        this.hsy();
        assert (this.getGUID() != null);
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.getGUID(), sFGUID);
        fhs2.mfs = 8;
        fhs2.dhz = 4;
        fhs2.dhy = this.getGUID();
        fhs2.rks = this.gdz().getGUID();
        fhs2.rkt = this.gdz().gau();
        fhs2.dia = this.getResourceType();
        fhs2.rku = 0;
        this.MessageDelegator.abd(fhs2);
        this.abz(this.gdz().getGUID(), sFGUID4);
        this.aca(this.gdz().getGUID(), sFGUID4);
        if (SFDarkfallConfig.sah()) {
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.drg(1);
            mkj2.blu(this.GUID);
            mkj2.ahm(this.gdz().gau());
            mkj2.afd(false);
            this.MessageDelegator.aaa(mkj2);
        }
    }

    private void hsx() {
        cnw cnw2 = new cnw();
        cnw2.bfs(1);
        boolean[] blArray = new boolean[6];
        this.sqr.aad(blArray);
        this.sqr.gos().aaa(cnw2, true, false);
        this.sqy = cnw2.gnl() == 4;
        this.acb(this.gdz().getGUID(), this.ssn);
        this.aby(this.gdz().getGUID(), this.ssn);
        this.ayp(this.sso);
        this.hsz();
        assert (this.getGUID() != null);
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.getGUID(), this.ssl);
        fhs2.mfs = 9;
        fhs2.dhy = this.getGUID();
        this.MessageDelegator.abd(fhs2);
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
        this.sqy = false;
        this.sqr.gme().glb();
    }

    private void hsy() {
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.DeltaPos = this.hth();
        mlg2.DeltaRot = this.htg();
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

    private void hsz() {
        if (this.ssq == null) {
            return;
        }
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.DeltaPos = this.hth();
        mlh2.DeltaRot = this.htg();
        mlh2.qqb = this.getGUID();
        mlh2.qqc = this.getGUID();
        mlh2.afs = this.getGUID();
        mlh2.njs = true;
        mlh2.ajnu = true;
        mlh2.RelationGUID = this.ssq;
        mlh2.blzl = 1;
        this.MessageDelegator.aaa(mlh2);
        this.ssq = null;
        this.htb();
    }

    private void hta() {
        this.sss = this.MessageDelegator.kbu();
        gnh gnh2 = (gnh)this.MessageDelegator.aap(774, this.getGUID(), net.boyy);
        gnh2.bim(this.gdz().getGUID());
        gnh2.bin(this.sso);
        gnh2.ayg(false);
        gnh2.aex(true);
        gnh2.csq(1);
        gnh2.RelationType = 1281;
        gnh2.aev(false);
        gnh2.aby(this.htd());
        gnh2.abq(this.htf());
        gnh2.abr(this.hte());
        gnh2.axs(this.sss);
        this.MessageDelegator.abd(gnh2);
    }

    private void htb() {
        if (this.sss == null) {
            return;
        }
        gnp gnp2 = (gnp)this.MessageDelegator.aap(770, this.getGUID(), net.boyy);
        gnp2.RelationType = 1281;
        gnp2.RelationGUID = this.sss;
        this.MessageDelegator.abd(gnp2);
        this.sss = null;
    }

    @Override
    public void aaf(afu afu2) {
        if (afu2.getType() == 352 && !this.sst) {
            bsc bsc2;
            this.sst = true;
            this.xca();
            if (this.rdd != null) {
                this.MessageDelegator.bel(this.rdd);
                this.rdd = null;
            }
            if ((bsc2 = (bsc)this.qxq.exz()) != null) {
                this.qxq.aaa(5, bsc2);
            }
            super.huh();
            enh enh2 = (enh)this.MessageDelegator.aap(7425, this.getGUID(), this.gdz().getGUID());
            enh2.pou = 1442129;
            this.gdz().receiveMessage(enh2);
            assert (this.srr != null);
            this.sqr.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            this.srr.aaa(this);
        }
        super.aaf(afu2);
    }

    private void htc() {
        if (this.gdz() == null) {
            return;
        }
        if (this.gdz().gau() == null) {
            return;
        }
        mjv mjv2 = (mjv)this.MessageDelegator.aae(3345);
        mjv2.blu(this.getGUID());
        mjv2.bjk(true);
        mjv2.ahm(this.gdz().gau());
        mjv2.dra(1);
        mjv2.bmp(false);
        this.MessageDelegator.aaa(mjv2);
    }

    public int hqo() {
        return this.nhn;
    }

    public void blt(int n) {
        this.nhn = n;
    }

    public String htd() {
        return this.srq;
    }

    public void api(String string) {
        this.srq = string;
    }

    public SFVector3 hte() {
        return this.srp;
    }

    public void aey(SFVector3 sFVector3) {
        this.srp = sFVector3;
    }

    public SFVector3 htf() {
        return this.sro;
    }

    public void aez(SFVector3 sFVector3) {
        this.sro = sFVector3;
    }

    public nir htg() {
        return this.srn;
    }

    public void abb(nir nir2) {
        this.srn = nir2;
    }

    public SFVector3 hth() {
        return this.srm;
    }

    public void afa(SFVector3 sFVector3) {
        this.srm = sFVector3;
    }

    @Override
    public void gwm() {
        super.gwm();
        assert (this.gdz().gas());
    }

    @Override
    public void gwn() {
        if (this.coci != null) {
            this.coci.wps();
        }
        super.gwn();
    }

    public void xcc() {
        if (this.ssl != null) {
            return;
        }
        this.xbz();
    }

    private void xbz() {
        if (this.gdz() == null || this.MessageDelegator == null) {
            return;
        }
        if (this.coci == null) {
            this.coci = new rgh(this.MessageDelegator, this.getGUID(), new rme(this));
        }
        this.coci.bmb();
    }

    public clk hti() {
        return this.srr;
    }

    public void aaa(clk clk2) {
        this.srr = clk2;
    }

    public double htj() {
        return this.srs;
    }

    public void afb(double d) {
        this.srs = d;
    }

    private void aaa(gcf gcf2) {
        if (gcf2.glg <= 0) {
            return;
        }
        if (!this.sqr.goy().fnf()) {
            return;
        }
        enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.gdz().getGUID());
        enh2.pou = gcf2.glg;
        this.MessageDelegator.abf(enh2);
    }

    private void aaa(gyf gyf2) {
        cnw cnw2 = gyf2.qlu;
        if (cnw2 == null) {
            return;
        }
        if (gyf2.qjl == null) {
            return;
        }
        this.sqr.aad(gyf2.qjl);
        this.sqr.gos().aaa(cnw2, true, false);
        this.sqy = cnw2.gnl() == 4;
    }
}

