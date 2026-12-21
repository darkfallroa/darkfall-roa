// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cyg
extends cya {
    private List smt = ner.dwb(50);
    private List smu = ner.dwb(6);
    private cys smv = null;
    private nig smw = new nig();
    private List smx = ner.dwb(2);
    private cqp qxp = null;
    private int nhn = -1;
    private int smy = 0;
    private int smz = 0;
    private int sna = 0;
    private SFVector3 snb = null;
    private nir snc = null;
    private double snd = 0.0;
    private float sne = 0.0f;
    private float snf = 0.0f;
    private nir sng = null;
    private SFVector3 snh = null;
    private nir sni = null;
    private SFVector3 snj = null;
    private int hal = 0;
    private bsm qxq = null;
    private cyt snk = null;
    private final List snl = ner.rzj();
    private cyd snm;
    private cyf snn;
    private final Map sno = ner.dwc(4);
    private int hzi = 1;
    private static final long snp = 10000L;
    private final qxo chzd = new qxo();
    private static final double cdwh = 2.0;
    private static final double cdwi = 2.0;
    private static final double cdwk = 2.0;
    private static final double clnj = 2.0;
    private static final double clnk = 20.0;
    private static final float clnl = 3.0f;
    private boolean cdwn = false;
    private SFVector3 cdwo = null;
    private nir cdwp = null;
    private double cdwq = 0.0;
    private double cdwr = -1000.0;
    private float cdws = 0.0f;
    private int cdwv = -1;
    private double cdww = -1.0;
    private double clnm = -1.0;
    private boolean clmn = false;
    private float clmo = 0.0f;
    private double clnn = 0.0;
    private float clno = 0.0f;
    private boolean clnp = false;

    public cyg() {
        super(true);
        this.hqd();
        this.qxq = new bsm(this);
    }

    public cwh hpy() {
        if (this.snm == null) {
            return null;
        }
        return this.snm.hpy();
    }

    public cwh hpz() {
        if (this.snm == null) {
            return null;
        }
        return this.snm.hpz();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (!SFResourceConstants.brc(this.getResourceType())) {
            return;
        }
        this.snm = new cyd(this);
        this.snm.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.snm);
        if (SFResourceConstants.ads(this.getResourceType(), SFResourceConstants.umq)) {
            this.snn = new cyf(this, this.MessageDelegator.fcs());
            this.snn.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.snn);
        }
        if (SFResourceConstants.ads(this.getResourceType(), SFResourceConstants.umu)) {
            this.hqc();
        }
    }

    private void hqc() {
        if (this.gdz() == null) {
            assert (false) : "MeshObject is NULL.";
            return;
        }
        Map map2 = afl.acb(this.gdz().getFileName());
        if (map2 == null) {
            return;
        }
        String[] stringArray = afl.and();
        if (stringArray == null) {
            assert (false);
            return;
        }
        int n = afl.aca("AttachPoint_Depth Charge 01");
        if (n <= 0) {
            return;
        }
        for (int i = 0; i < 20; ++i) {
            afk afk2 = (afk)map2.get(stringArray[n + i]);
            if (afk2 == null) continue;
            this.snl.add(afk2);
        }
        if (!this.snl.isEmpty()) {
            this.snk = new cyt(this);
            this.snk.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.snk);
        }
    }

    private void aaa(eqd eqd2) {
        if (!this.hto()) {
            this.aaa(false, eqd2.aej(), 0);
            return;
        }
        if (this.gdz() == null) {
            this.aaa(false, eqd2.aej(), 0);
            return;
        }
        if (this.snm == null) {
            this.aaa(false, eqd2.aej(), 0);
            return;
        }
        if (!this.snm.hpx()) {
            this.aaa(false, eqd2.aej(), 1);
            return;
        }
        if (this.snl.isEmpty()) {
            this.aaa(false, eqd2.aej(), 0);
            return;
        }
        if (this.snk == null) {
            nhv.aav(5, "SFBoatServer", "handleBoatFireDepthChargesMessage() Target harvester is invalid.");
            this.aaa(false, eqd2.aej(), 0);
            return;
        }
        this.snk.ace(eqd2.dbz, eqd2.aej());
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    @Override
    protected void hqd() {
        this.ssw = false;
        this.ssu = false;
        this.ssv = false;
        this.ssx = 0.0f;
        this.ssy = 0.01f;
        this.stb = 10.0;
        this.std = 43200.0;
    }

    public boolean hqe() {
        if (this.smz != this.smu.size()) {
            return false;
        }
        if (this.smy != this.smt.size()) {
            return false;
        }
        if (this.sna != this.smx.size()) {
            return false;
        }
        return this.smv != null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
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
                this.smw.aam(gch2.pql);
                break;
            }
            case 3075: 
            case 3077: {
                if (this.snm == null) break;
                this.snm.receiveMessage(sFMessageBase);
                break;
            }
            case 3080: {
                this.aaa((eqd)sFMessageBase);
                break;
            }
            case 3082: {
                this.aaa((eqh)sFMessageBase);
                break;
            }
            case 1039: {
                assert (false) : "Shouldn't be used";
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaj(nip nip2) {
        this.chzd.aam(nip2);
        if (this.smv != null && this.smv.gdz() != null) {
            this.smv.aaa(nip2, false);
        }
        if (this.snm != null) {
            this.snm.aai(nip2);
        }
        for (cyj cyj2 : this.smt) {
            if (cyj2.gdz() == null) continue;
            cyj2.aaa(nip2, true);
        }
    }

    public nip ekv(int n) {
        return this.chzd.ekx(n);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 768) {
            mrb mrb2 = (mrb)sFResponseBase;
            if (mrb2.qvs().equals(this.ssr)) {
                if (mrb2.kph() == 0) {
                    this.ssq = mrb2.gau();
                    if (this.sso == null) {
                        this.hqg();
                    } else {
                        this.hqf();
                        this.axo(this.sso);
                        this.htv();
                    }
                } else {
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
            super.receiveResponse(sFResponseBase);
        }
        super.receiveResponse(sFResponseBase);
    }

    private void hqf() {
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

    private void hqg() {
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
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        nip nip2 = this.smw.act(sFGameTime);
        if (nip2 != null) {
            float f;
            this.cdwq = sFGameTime.TotalTime;
            this.clmn = true;
            this.adi(sFGameTime);
            this.clmo = this.cdws;
            if (this.cdws > 0.001f) {
                this.clnn = sFGameTime.TotalTime;
            } else if (sFGameTime.TotalTime - this.clnn >= 20.0 && Math.abs((f = nip2.shh().y) - 214.0f) <= 3.0f) {
                this.clno = f;
                this.clnp = true;
            }
            if (this.cdwn) {
                this.cdwn = false;
                this.cdwo = null;
                this.cdwp = null;
                this.cdwv = -1;
                this.cdww = -1.0;
                this.clnm = -1.0;
            }
            if (this.gdz() != null) {
                SFVector3 sFVector3 = nip2.shh();
                this.gdz().aak(sFVector3, nip2.shj());
                if (this.htl() == null) {
                    this.aac(this.gwd(), nip2);
                }
            }
            this.aaj(nip2);
        }
        if (nip2 == null) {
            this.adb(sFGameTime);
        }
        if (this.snm != null) {
            this.snm.doTick(sFGameTime);
        }
        this.qxq.abe(sFGameTime);
    }

    private void adb(SFGameTime sFGameTime) {
        if (this.gdz() == null) {
            return;
        }
        if (!this.gdz().gas()) {
            return;
        }
        if (sFGameTime.TotalTime - this.cdwq < 2.0) {
            return;
        }
        this.adi(sFGameTime);
        int n = nsl.ajp(sFGameTime.TotalTime);
        if (this.cdws <= 0.001f) {
            if (this.cdwn) {
                if (this.cdww < 0.0) {
                    this.cdww = sFGameTime.TotalTime + 2.0;
                }
                int n2 = Math.max(n, this.cdwv + 1);
                this.aac(this.cdwo, new nir(this.cdwp), n2 + 2);
                this.cdwv = n2;
                if (sFGameTime.TotalTime >= this.cdww) {
                    nhv.aav(3, "SFBoatServer", "waveAnim SETTLE guid=" + String.valueOf(this.getGUID()) + " rest=" + String.valueOf(this.cdwo));
                    this.cdwn = false;
                    this.cdwo = null;
                    this.cdwp = null;
                    this.cdwv = -1;
                    this.cdww = -1.0;
                    this.clnm = -1.0;
                    this.clmn = false;
                }
            }
            return;
        }
        if (!this.cdwn) {
            boolean bl;
            SFVector3 sFVector3 = new SFVector3(this.gdz().gaw());
            nir nir2 = new nir(this.gdz().gay());
            float f = 0.0f;
            float f2 = sFVector3.y;
            boolean bl2 = this.clmn && this.clmo > 0.001f;
            boolean bl3 = bl = bl2 && this.clnp;
            if (bl) {
                f2 = this.clno;
            } else if (bl2) {
                f = qdj.aab(sFVector3.x, sFVector3.z, this.cdwq, this.clmo);
                f2 = sFVector3.y - f;
            }
            this.cdwo = new SFVector3(sFVector3.x, qdj.bek(f2), sFVector3.z);
            this.cdwp = cyg.acv(nir2);
            this.clmn = false;
            this.cdwn = true;
            this.cdwv = n - 1;
            this.cdww = -1.0;
            this.clnm = -1.0;
            nhv.aav(3, "SFBoatServer", "waveAnim ENGAGE guid=" + String.valueOf(this.getGUID()) + " pos=" + String.valueOf(sFVector3) + " deswell=" + f + " driven=" + bl2 + " calmY=" + (this.clnp ? Float.toString(this.clno) : "n/a") + (bl ? " (used)" : "") + " restY=" + this.cdwo.y + (String)(bl2 ? " drivenT=" + this.cdwq + " drivenIntensity=" + this.clmo : "") + " intensity=" + this.cdws);
        }
        if (sFGameTime.TotalTime >= this.clnm) {
            this.clnm = sFGameTime.TotalTime + 2.0;
            int n3 = Math.max(n, this.cdwv + 1);
            this.aac(this.cdwo, new nir(this.cdwp), n3 + 2);
            this.cdwv = n3;
        }
    }

    private void adi(SFGameTime sFGameTime) {
        if (this.gdz() == null) {
            return;
        }
        if (sFGameTime.TotalTime - this.cdwr < 2.0) {
            return;
        }
        this.cdwr = sFGameTime.TotalTime;
        this.cdws = 0.0f;
        SFVector3 sFVector3 = this.cdwn && this.cdwo != null ? this.cdwo : this.gdz().gaw();
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpfe);
        if (sFObject instanceof brn) {
            int n = SFDarkfallConfig.ajp(sFVector3);
            this.cdws = ((brn)sFObject).ehf(n);
        }
    }

    public SFVector3 uuh() {
        if (this.cdwn && this.cdwo != null) {
            return new SFVector3(this.cdwo);
        }
        return this.gdz() != null ? this.gdz().gav() : null;
    }

    public nir uui() {
        if (this.cdwn && this.cdwp != null) {
            return new nir(this.cdwp);
        }
        return this.gdz() != null ? this.gdz().gax() : null;
    }

    private void aac(SFVector3 sFVector3, nir nir2, int n) {
        if (sFVector3 == null || nir2 == null || this.gdz() == null) {
            return;
        }
        this.gdz().aak(sFVector3, nir2);
        nip nip2 = new nip(n, new nmm(sFVector3), nir2, true);
        if (this.htl() == null) {
            this.aac(this.gwd(), nip2);
        }
        this.aaj(nip2);
    }

    private static nir acv(nir nir2) {
        SFVector3 sFVector3 = cyg.abc(new SFVector3(0.0f, 0.0f, -1.0f), nir2);
        sFVector3.y = 0.0f;
        float f = (float)Math.sqrt(sFVector3.x * sFVector3.x + sFVector3.z * sFVector3.z);
        if (f < 1.0E-4f) {
            return nir2;
        }
        sFVector3.x /= f;
        sFVector3.z /= f;
        float f2 = (float)Math.atan2(-sFVector3.x, -sFVector3.z);
        nir nir3 = new nir(new SFVector3(0.0f, 1.0f, 0.0f), f2);
        SFVector3 sFVector32 = cyg.abc(new SFVector3(0.0f, 0.0f, -1.0f), nir3);
        if (sFVector32.x * sFVector3.x + sFVector32.z * sFVector3.z < 0.999f) {
            nir3 = new nir(new SFVector3(0.0f, 1.0f, 0.0f), -f2);
        }
        return nir3;
    }

    private static SFVector3 abc(SFVector3 sFVector3, nir nir2) {
        float f = 2.0f * (nir2.y * sFVector3.z - nir2.z * sFVector3.y);
        float f2 = 2.0f * (nir2.z * sFVector3.x - nir2.x * sFVector3.z);
        float f3 = 2.0f * (nir2.x * sFVector3.y - nir2.y * sFVector3.x);
        return new SFVector3(sFVector3.x + nir2.btms * f + (nir2.y * f3 - nir2.z * f2), sFVector3.y + nir2.btms * f2 + (nir2.z * f - nir2.x * f3), sFVector3.z + nir2.btms * f3 + (nir2.x * f2 - nir2.y * f));
    }

    @Override
    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        assert (sFGUID != null);
        this.aab(sFGUID, sFGUID3, sFGUID4, sFGUID2);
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
        this.hqh();
        this.smw.stop();
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.ssl = sFGUID;
        this.ssn = sFGUID4;
        this.sso = sFGUID2;
        this.ssp = sFGUID3;
        this.hqi();
        assert (this.getGUID() != null);
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.getGUID(), sFGUID);
        fhs2.mfs = 8;
        fhs2.dhz = 1;
        fhs2.dhy = this.getGUID();
        fhs2.rks = this.gdz().getGUID();
        fhs2.dia = this.getResourceType();
        fhs2.rku = 0;
        this.MessageDelegator.abd(fhs2);
        this.abz(this.gdz().getGUID(), sFGUID4);
        if (SFDarkfallConfig.sah()) {
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.drg(1);
            mkj2.blu(this.GUID);
            mkj2.ahm(this.gdz().gau());
            mkj2.afd(false);
            this.MessageDelegator.aaa(mkj2);
        }
    }

    private void hqh() {
        this.aby(this.gdz().getGUID(), this.ssn);
        this.ayp(this.sso);
        this.ayf(this.ssp);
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
    }

    private void hqi() {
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

    private void ayf(SFGUID sFGUID) {
        if (this.ssq == null) {
            return;
        }
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.DeltaPos = this.hqq();
        mlh2.DeltaRot = this.hqr();
        mlh2.qqb = this.gdz().gau();
        mlh2.qqc = sFGUID;
        mlh2.afs = this.getGUID();
        mlh2.njs = true;
        mlh2.ajnu = true;
        mlh2.RelationGUID = this.ssq;
        mlh2.blzl = 1;
        this.MessageDelegator.aaa(mlh2);
        this.ssq = null;
        this.hqg();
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
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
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
        if (this.smv != null) {
            this.smv.hlc();
            this.MessageDelegator.aoi(this.smv.getGUID());
        }
        for (cys cys2 : this.smu) {
            cys2.hlc();
            this.MessageDelegator.aoi(cys2.getGUID());
        }
        this.smu.clear();
        for (cys cys2 : this.smx) {
            cys2.hlc();
            this.MessageDelegator.aoi(cys2.getGUID());
        }
        this.smx.clear();
        if (this.snm != null) {
            this.snm.removeAll();
            this.MessageDelegator.aoi(this.snm.getGUID());
        }
        if (this.snn != null) {
            this.MessageDelegator.aoi(this.snn.getGUID());
        }
        if (this.snk != null) {
            this.snk.reset();
            this.MessageDelegator.aoi(this.snk.getGUID());
        }
        this.smv = null;
    }

    public void aaa(boolean bl, SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        eqc eqc2 = (eqc)this.MessageDelegator.aap(3081, this.getGUID(), sFGUID);
        eqc2.agf = bl;
        eqc2.ago = n;
        this.MessageDelegator.abd(eqc2);
    }

    public void aab(cyj cyj2) {
        this.smt.add(cyj2);
    }

    public void aab(cys cys2) {
        this.smu.add(cys2);
    }

    public void aac(cys cys2) {
        this.smx.add(cys2);
    }

    public int hqn() {
        return this.smy;
    }

    public void bls(int n) {
        this.smy = n;
    }

    public int hqo() {
        return this.nhn;
    }

    public void blt(int n) {
        this.nhn = n;
    }

    public cys hqp() {
        return this.smv;
    }

    public void aad(cys cys2) {
        this.smv = cys2;
    }

    public SFVector3 hqq() {
        return this.snb;
    }

    public void aeu(SFVector3 sFVector3) {
        this.snb = new SFVector3(sFVector3);
    }

    public nir hqr() {
        return this.snc;
    }

    public void aaw(nir nir2) {
        this.snc = nir2;
    }

    public double hqs() {
        return this.snd;
    }

    public void aez(double d) {
        this.snd = d;
    }

    @Override
    public void aaa(bbm bbm2) {
        super.aaa(bbm2);
        if (bbm2 != null) {
            this.hzi = bbm2.cpx();
            this.hqt();
        }
    }

    private void hqt() {
        if (this.gvx() == null) {
            return;
        }
        afu afu2 = this.gvx().adb(9600);
        if (afu2 == null) {
            afu2 = new afu();
            afu2.setType(9600);
            this.gvx().aab(afu2);
        }
        afu2.aak(this.hzi);
        afu afu3 = this.gvx().adb(9584);
        if (afu3 == null) {
            afu3 = new afu();
            afu3.setType(9584);
            this.gvx().aab(afu3);
        }
        afu3.aak(this.sno.size());
    }

    private void hqu() {
        if (this.sno.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        Iterator iterator = this.sno.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (l - (Long)entry.getValue() <= 10000L) continue;
            iterator.remove();
        }
    }

    private boolean ayg(SFGUID sFGUID) {
        this.hqu();
        if (this.sno.containsKey(sFGUID)) {
            return true;
        }
        return this.sno.size() < this.hzi;
    }

    private void ayh(SFGUID sFGUID) {
        boolean bl;
        boolean bl2 = bl = this.sno.put(sFGUID, System.currentTimeMillis()) == null;
        if (bl) {
            this.hqv();
        }
    }

    public void ayi(SFGUID sFGUID) {
        if (this.sno.remove(sFGUID) != null) {
            this.hqv();
        }
    }

    private void hqv() {
        if (this.gvx() == null) {
            return;
        }
        afu afu2 = this.gvx().adb(9584);
        if (afu2 == null) {
            afu2 = new afu();
            afu2.setType(9584);
            this.gvx().aab(afu2);
        }
        afu2.aak(this.sno.size());
        this.gvx().aaa(2, (afm)afu2);
    }

    private void aaa(eqh eqh2) {
        if (eqh2.afud) {
            this.ayi(eqh2.afub);
            return;
        }
        boolean bl = this.ayg(eqh2.afub);
        if (bl) {
            this.ayh(eqh2.afub);
        }
        eqi eqi2 = (eqi)this.MessageDelegator.aap(3083, this.getGUID(), eqh2.aej());
        eqi2.afue = bl;
        eqi2.afuf = this.sno.size();
        eqi2.afug = this.hzi;
        eqi2.nhn = eqh2.nhn;
        this.MessageDelegator.abd(eqi2);
    }

    public List hqw() {
        return this.smt;
    }

    public float hqx() {
        return this.snf;
    }

    public void ajm(float f) {
        this.snf = f;
    }

    public float hqy() {
        return this.sne;
    }

    public void ajn(float f) {
        this.sne = f;
    }

    public nir hqz() {
        return this.sng;
    }

    public void aax(nir nir2) {
        this.sng = nir2;
    }

    public SFVector3 hra() {
        return this.snh;
    }

    public void aev(SFVector3 sFVector3) {
        this.snh = sFVector3;
    }

    public SFVector3 hrb() {
        return this.snj;
    }

    public void aew(SFVector3 sFVector3) {
        this.snj = sFVector3;
    }

    public nir hrc() {
        return this.sni;
    }

    public void aay(nir nir2) {
        this.sni = nir2;
    }

    public int gdy() {
        return this.hal;
    }

    public void beh(int n) {
        this.hal = n;
    }

    public void aaa(cqp cqp2) {
        this.qxp = cqp2;
    }

    public void hrd() {
        assert (this.hpn() != null);
        if (this.hpn().clp() > 0) {
            this.aaq(this.hpn().clp(), true);
        }
    }

    public void hre() {
        assert (this.hpn() != null);
        if (this.hpn().cpe() > 0) {
            this.aaq(this.hpn().cpe(), true);
        }
    }

    public int hrf() {
        return this.smz;
    }

    public void blu(int n) {
        this.smz = n;
    }

    public int hrg() {
        return this.sna;
    }

    public void blv(int n) {
        this.sna = n;
    }

    public final List hrh() {
        return this.snl;
    }
}

