// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFCameraControllerTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cys
extends SFPhysicalObject
implements cgj {
    private SFGUID saj = null;
    private SFGUID sak = null;
    private SFGUID sal = null;
    private SFVector3 sry = null;
    private boolean dvk = false;
    private SFGUID jih = null;
    private SFVector3 sah = null;
    private nir sai = null;
    private SFGUID RelationGUID = null;
    private SFGUID san = null;
    private SFGUID sao = null;
    protected cys srz = null;
    private SFGUID aok = null;
    private SFGUID ssa = null;
    private double ssb = 30.0;
    private boolean ssc = false;
    private double ssd = 0.0;
    private SFGUID sse = null;
    protected SFVector3 ssf = null;
    protected nir ssg = null;
    protected boolean ssh = false;
    protected int adp = -1;
    protected SFVector3 ssi = null;
    protected float ssj = -1.0f;
    protected nir ssk = null;
    protected SFGUID ssl = null;
    protected SFGUID ssm = null;
    protected SFGUID ssn = null;
    protected SFGUID sso = null;
    protected SFGUID ssp = null;
    protected SFGUID ssq = null;
    protected SFGUID ssr = null;
    protected SFGUID sss = null;
    protected boolean sst = false;
    protected boolean ssu = false;
    protected boolean ssv = false;
    protected boolean ssw = false;
    protected float ssx = 0.01f;
    protected float ssy = 0.01f;
    protected double ssz = 0.0;
    protected double sta = 0.0;
    protected double stb = 1.0;
    protected double stc = 0.0;
    protected double std = -1.0;
    private boolean aih = true;
    protected SFGUID ste = null;
    protected String stf = null;
    private List stg = null;
    private nip coco = null;
    protected ckg qvx = null;
    private gdl qvy = null;
    protected bbl qvu = null;
    private boolean siq = false;
    protected String sac = null;
    private Set sth = ner.rzl();
    private cyb sti = null;
    private double stj = 0.0;
    private double stk = 0.0;
    private double stl = 30.0;
    private int stm = 400;

    public cys(boolean bl) {
        super(bl);
        this.ObjectType = 92;
    }

    @Override
    public bsh gwl() {
        if (this.srz != null) {
            return this.srz.gwl();
        }
        return super.gwl();
    }

    public void htk() {
        this.ssw = false;
        this.ssu = false;
        this.ssv = false;
        this.ssx = 0.0f;
        this.ssy = 0.0f;
        this.stb = 1.0E12f;
        this.std = 5.000000357472515E24;
    }

    protected void hqd() {
        this.htk();
    }

    public SFCameraControllerTypes hpo() {
        return SFCameraControllerTypes.NO_CAMERA_CONTROLLER;
    }

    public final int vjv() {
        return this.adp;
    }

    public void amh(int n) {
        this.adp = n;
    }

    public final SFGUID htl() {
        return this.ssl;
    }

    public void ayn(SFGUID sFGUID) {
        this.ssl = sFGUID;
    }

    public boolean ayo(SFGUID sFGUID) {
        if (this.srz != null) {
            return this.srz.ayo(sFGUID);
        }
        return sFGUID.equals(this.ssl);
    }

    public cnx hah() {
        return null;
    }

    public final void htm() {
        this.siq = true;
    }

    public final boolean htn() {
        if (this.siq) {
            return false;
        }
        if (this.srz != null) {
            return this.srz.htn();
        }
        if (this.sst) {
            return false;
        }
        if (this.htp()) {
            return false;
        }
        cnx cnx2 = this.hah();
        if (cnx2 == null || cnx2.goy().gnl() != 1) {
            // empty if block
        }
        return true;
    }

    public final boolean hto() {
        if (this.siq) {
            return false;
        }
        return !this.sst;
    }

    public final boolean htp() {
        return this.ssl != null;
    }

    @Override
    public void aap(SFVector3 sFVector3, nir nir2) {
        this.ssf = sFVector3;
        this.ssg = nir2;
        this.ssh = true;
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }

    @Override
    public void aae(nip nip2) {
        this.stg.add(nip2);
        this.coco = nip2;
    }

    public final nip xcd() {
        return this.coco;
    }

    public final void xce() {
        this.coco = null;
    }

    public final boolean htq() {
        return !this.stg.isEmpty();
    }

    public int htr() {
        return this.stg.size();
    }

    public void hts() {
        this.stg.clear();
    }

    public nip bmb(int n) {
        assert (n < this.stg.size());
        return (nip)this.stg.get(n);
    }

    public boolean htt() {
        return false;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.gvu()) {
            if (this.qvx != null) {
                this.qvx.doTick(sFGameTime);
            }
            return;
        }
        if (this.aih) {
            this.stc = sFGameTime.TotalTime;
            this.aih = false;
        }
        this.hui();
        if (this.ssq != null && (int)sFGameTime.TotalTime % 2 == 0) {
            this.htv();
        }
        if (this.sse != null && this.dvk) {
            if (this.gwo().equals(this.sac) && this.stf != null && !this.stf.equals("")) {
                this.aoh(this.sac + " (" + this.stf + ")");
            }
            if (sFGameTime.TotalTime > this.stj) {
                this.stj = sFGameTime.TotalTime + 1.0;
                SFVector3 sFVector3 = this.gdz().gaw();
                if (sFVector3.distanceLength(this.sry) > (float)this.stm) {
                    double d;
                    if (this.stk <= 0.0) {
                        this.stk = sFGameTime.TotalTime;
                    }
                    if ((int)(d = this.stk + this.stl - sFGameTime.TotalTime) % 10 == 0 || d < 11.0) {
                        String string = SFGameTime.getFormattedTimeRemainingFromSeconds(d);
                        this.adc(string);
                    }
                    if (d <= 0.0) {
                        this.hno();
                    }
                } else {
                    this.stk = 0.0;
                }
            }
        }
    }

    protected void htu() {
        if (this.ssq != null && (int)this.MessageDelegator.fcs().TotalTime % 2 == 0) {
            this.htv();
        }
    }

    protected void htv() {
        if (!this.gvu()) {
            return;
        }
        if (this.ssq == null) {
            return;
        }
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.njs = false;
        mlh2.ajnu = false;
        mlh2.acom = false;
        mlh2.afs = this.getGUID();
        mlh2.RelationGUID = this.ssq;
        mlh2.qqb = this.ssq;
        mlh2.qqc = this.ssq;
        mlh2.blzl = 512;
        this.MessageDelegator.aaa(mlh2);
    }

    public final SFGUID htw() {
        assert (this.Initialized);
        assert (this.adp > 0);
        return net.acu(this.GUID, this.adp);
    }

    @Override
    public void initialize() {
        if (!this.gvu()) {
            this.stg = ner.dwb(20);
        } else {
            afm afm2 = this.gvx().acx(1328);
            if (afm2 != null && afm2 instanceof agi) {
                agi agi2 = (agi)afm2;
                this.sac = agi2.aqc();
            }
        }
        super.initialize();
    }

    protected void htx() {
        if (this.sac == null) {
            return;
        }
        afm afm2 = this.gvx().acx(1328);
        if (afm2 != null && afm2 instanceof agi) {
            agi agi2 = (agi)afm2;
            agi2.ach(this.sac);
        }
    }

    private void aaf(erz erz2) {
        this.ssc = false;
        if (erz2.aek() == null) {
            return;
        }
        if (erz2.avw() == null || erz2.avy() == null) {
            return;
        }
        this.ssd = this.MessageDelegator.fcs().TotalTime;
        this.apj(erz2.avw() + " " + erz2.avy());
        this.huw();
    }

    private void aaa(erz erz2) {
        if (this.sac == null) {
            return;
        }
        if (this.ssl == null) {
            return;
        }
        if (erz2.aek() == null) {
            return;
        }
        if (erz2.avw() == null || erz2.avy() == null) {
            return;
        }
        if (!this.ssl.equals(erz2.aek())) {
            return;
        }
        String string = this.sac + " (" + erz2.avw() + " " + erz2.avy() + ")";
        this.aoh(string);
    }

    protected void hty() {
        assert (this.ssl != null);
        if (this.ssl == null) {
            return;
        }
        SFGUID sFGUID = net.bmt(this.ssl);
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(ery2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
    }

    public void aaf(cqp cqp2) {
        assert (!this.sth.contains(cqp2));
        this.sth.add(cqp2);
    }

    public void aag(cqp cqp2) {
        assert (this.sth.contains(cqp2));
        this.sth.remove(cqp2);
    }

    public SFGUID hlg() {
        return this.saj;
    }

    public void axp(SFGUID sFGUID) {
        this.saj = sFGUID;
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        if (this.srz == null) {
            return;
        }
        this.srz.aaa(sFGUID, sFGUID2, sFGUID3, sFGUID4);
    }

    public void aye(SFGUID sFGUID) {
        if (this.srz == null) {
            return;
        }
        this.srz.aye(sFGUID);
    }

    public final void aaf(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        if (this.srz == null) {
            return;
        }
        this.srz.aaf(sFGUID, sFGUID2, sFGUID3, sFGUID4);
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, nir nir2, cjc cjc2) {
        this.RelationGUID = sFGUID;
        this.aok = sFGUID2;
        this.ssa = sFGUID3;
        this.sah = sFVector3;
        this.sai = nir2;
        if (this.getResourceType() == SFResourceConstants.utu && cjc2.gbc() instanceof cyb) {
            this.sti = (cyb)cjc2.gbc();
        }
    }

    public SFGUID hli() {
        return this.sal;
    }

    public void axr(SFGUID sFGUID) {
        this.sal = sFGUID;
    }

    public void axs(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public SFVector3 hle() {
        return this.sah;
    }

    public void aer(SFVector3 sFVector3) {
        this.sah = sFVector3;
    }

    public nir hlf() {
        return this.sai;
    }

    public void aat(nir nir2) {
        this.sai = nir2;
    }

    public void hkz() {
        assert (this.gdz().isReadyToRun());
        assert (this.hli() != null);
        assert (this.gdz().gau() != null);
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.DeltaPos = this.hle();
        mlg2.DeltaRot = this.hlf();
        mlg2.qqb = this.hli();
        mlg2.qqc = this.gdz().gau();
        mlg2.afs = this.getGUID();
        mlg2.njs = true;
        mlg2.ajnu = true;
        mlg2.RelationGUID = this.hli();
        mlg2.blzl = 64;
        this.san = mlg2.getGUID();
        this.MessageDelegator.aaa(mlg2);
        nip nip2 = new nip(-1, this.gdz().gav(), this.gdz().gax(), true);
        this.aaa(nip2, true);
    }

    public void aaa(nip nip2, boolean bl) {
        nir nir2 = nip2.shj();
        SFVector3 sFVector3 = nir2.akc(this.hle());
        sFVector3.add(nip2.shh());
        nir nir3 = new nir(this.hlf());
        nir3.aco(nir2);
        this.gdz().adp(sFVector3);
        this.gdz().aah(nir3);
        if (bl) {
            nip nip3 = new nip(nip2.btmc, sFVector3, nir3, nip2.btmd);
            this.aak(nip3);
        }
    }

    protected void aak(nip nip2) {
        if (this.htl() == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        gcg gcg2 = (gcg)this.MessageDelegator.aap(20484, this.getGUID(), this.htl());
        gcg2.pql = nip2;
        this.MessageDelegator.abc(gcg2);
    }

    public void hlc() {
        if (!this.gdz().isReadyToRun()) {
            return;
        }
        if (this.hlj() == null) {
            return;
        }
        assert (this.gdz().isReadyToRun());
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.DeltaPos = this.hle();
        mlh2.DeltaRot = this.hlf();
        mlh2.qqb = this.hli();
        mlh2.qqc = this.gdz().gau();
        mlh2.afs = this.getGUID();
        mlh2.njs = false;
        mlh2.ajnu = false;
        mlh2.acom = false;
        mlh2.RelationGUID = this.hlj();
        mlh2.blzl = 1;
        this.MessageDelegator.aaa(mlh2);
        this.hld();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 16897: {
                this.aaa((fmg)sFMessageBase);
                break;
            }
            case 1039: {
                if (this.srz == null) break;
                this.srz.receiveMessage(sFMessageBase);
                break;
            }
            case 5640: {
                this.aaa((gea)sFMessageBase);
                break;
            }
            case 1038: {
                this.aaa((gdl)sFMessageBase);
                break;
            }
            case 12813: {
                if (this.ssc) {
                    this.aaf((erz)sFMessageBase);
                    break;
                }
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 27649: {
                this.aaa((gjm)sFMessageBase);
                break;
            }
            case 16901: {
                this.aaa((fml)sFMessageBase);
                break;
            }
            case 8195: {
                this.aab((hfq)sFMessageBase);
                break;
            }
            case 8196: {
                this.aab((hfr)sFMessageBase);
                break;
            }
            case 8197: {
                this.aaa((hfw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 768: {
                if (sFResponseBase.qvs().equals(this.san)) {
                    mrb mrb2 = (mrb)sFResponseBase;
                    assert (mrb2.kph() == 0);
                    this.RelationGUID = mrb2.gau();
                    this.hla();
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

    private void aab(hfq hfq2) {
        if (!this.dvk || this.jih == null) {
            return;
        }
        if (hfq2.goz <= 0) {
            return;
        }
        if (hfq2.gqd == null) {
            return;
        }
        if (!this.jih.equals(hfq2.aej())) {
            return;
        }
        this.aac(hfq2.goz, hfq2.gqd);
    }

    private void aab(hfr hfr2) {
        afm[] afmArray;
        if (hfr2.caq == null) {
            return;
        }
        if (!this.jih.equals(hfr2.aej())) {
            return;
        }
        this.dvk = true;
        for (afm afm2 : afmArray = hfr2.caq) {
            this.aac(1, afm2);
        }
    }

    private void aaa(hfw hfw2) {
        if (hfw2.akmy == 1) {
            // empty if block
        }
    }

    private void aac(int n, afm afm2) {
        if (n < 0) {
            return;
        }
        if (afm2 == null) {
            return;
        }
        block0 : switch (n) {
            case 1: {
                switch (afm2.getType()) {
                    case 1488: {
                        if (afm2.anl() == null) break block0;
                        this.sry = new SFVector3(((age)afm2.anl()).Position);
                        this.sry.y += 1.2f;
                        break block0;
                    }
                }
                break;
            }
            case 2: {
                switch (afm2.getType()) {
                    case 1488: {
                        if (this.sry == null) {
                            this.sry = new SFVector3(((age)afm2.anl()).Position);
                        } else {
                            this.sry.copyFrom(((age)afm2.anl()).Position);
                        }
                        this.sry.y += 1.2f;
                        break block0;
                    }
                }
                break;
            }
        }
    }

    private void hla() {
        assert (this.sao == null);
        this.axu(this.MessageDelegator.kbu());
        gni gni2 = (gni)this.MessageDelegator.aap(775, this.getGUID(), net.boyy);
        gni2.bim(this.hlh());
        gni2.bin(this.gdz().getGUID());
        gni2.ayg(false);
        gni2.aex(true);
        gni2.amo(65);
        gni2.afd(true);
        gni2.RelationType = 1282;
        gni2.abu(this.hle());
        gni2.aac(this.hlf());
        gni2.axs(this.hll());
        this.MessageDelegator.abd(gni2);
    }

    private void hld() {
        gnp gnp2 = (gnp)this.MessageDelegator.aap(770, this.getGUID(), net.boyy);
        gnp2.RelationType = 1282;
        gnp2.RelationGUID = this.hll();
        this.MessageDelegator.abd(gnp2);
        this.axu(null);
    }

    public cys htz() {
        return this.srz;
    }

    public void aah(cys cys2) {
        this.srz = cys2;
    }

    public void hlb() {
        this.axo(this.gdz().getGUID());
    }

    public void hua() {
        this.ayp(this.gdz().getGUID());
    }

    public void axo(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = net.acu(net.boyy, sFGUID.getNodeID());
        gsp gsp2 = (gsp)this.MessageDelegator.aap(21249, this.getGUID(), sFGUID2);
        gsp2.afnn = 2;
        gsp2.eer = sFGUID;
        int[] nArray = new int[]{2, 3, 5};
        gsp2.ajtr = nArray;
        this.MessageDelegator.abd(gsp2);
    }

    public void ayp(SFGUID sFGUID) {
        SFGUID sFGUID2 = net.acu(net.boyy, sFGUID.getNodeID());
        gsp gsp2 = (gsp)this.MessageDelegator.aap(21249, this.getGUID(), sFGUID2);
        gsp2.afnn = 3;
        gsp2.eer = sFGUID;
        int[] nArray = new int[]{2, 3, 5};
        gsp2.ajtr = nArray;
        this.MessageDelegator.abd(gsp2);
    }

    private final SFGUID adq(int n, int n2) {
        return net.aal(net.bowd, n, n2);
    }

    public void aby(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.adq(sFGUID2.getNodeID(), this.ssl.getObjectSpaceGUID());
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.getGUID(), net.boyz);
        gvi2.afnn = 2;
        gvi2.eer = sFGUID;
        gvi2.eeq = sFGUID3;
        int[] nArray = new int[]{2, 3, 5};
        gvi2.ajyk = nArray;
        this.MessageDelegator.abd(gvi2);
    }

    public void abz(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.adq(sFGUID2.getNodeID(), this.ssl.getObjectSpaceGUID());
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.getGUID(), net.boyz);
        gvi2.afnn = 1;
        gvi2.eer = sFGUID;
        gvi2.eeq = sFGUID3;
        int[] nArray = new int[]{2, 3, 5};
        gvi2.ajyk = nArray;
        this.MessageDelegator.abd(gvi2);
    }

    public void aca(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.adq(sFGUID2.getNodeID(), this.ssl.getObjectSpaceGUID());
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.getGUID(), net.boyz);
        gvi2.afnn = 1;
        gvi2.eer = sFGUID;
        gvi2.eeq = sFGUID3;
        int[] nArray = new int[]{7};
        gvi2.ajyk = nArray;
        this.MessageDelegator.abd(gvi2);
    }

    public void acb(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.adq(sFGUID2.getNodeID(), this.ssl.getObjectSpaceGUID());
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.getGUID(), net.boyz);
        gvi2.afnn = 2;
        gvi2.eer = sFGUID;
        gvi2.eeq = sFGUID3;
        int[] nArray = new int[]{7};
        gvi2.ajyk = nArray;
        this.MessageDelegator.abd(gvi2);
    }

    public void acc(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.adq(sFGUID2.getNodeID(), this.ssl.getObjectSpaceGUID());
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.getGUID(), net.boyz);
        gvi2.afnn = 1;
        gvi2.eer = sFGUID;
        gvi2.eeq = sFGUID3;
        int[] nArray = new int[]{7, 8, 5};
        gvi2.ajyk = nArray;
        this.MessageDelegator.abd(gvi2);
    }

    public void acd(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.adq(sFGUID2.getNodeID(), this.ssl.getObjectSpaceGUID());
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.getGUID(), net.boyz);
        gvi2.afnn = 2;
        gvi2.eer = sFGUID;
        gvi2.eeq = sFGUID3;
        int[] nArray = new int[]{7, 8, 5};
        gvi2.ajyk = nArray;
        this.MessageDelegator.abd(gvi2);
    }

    public void hpu() {
    }

    public void hpv() {
    }

    public void acx(SFVector3 sFVector3) {
    }

    public void aab(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
    }

    public void acw(SFVector3 sFVector3) {
    }

    public void etv() {
    }

    public void agb(float f) {
    }

    public SFGUID hlj() {
        return this.RelationGUID;
    }

    public SFVector3 hub() {
        return this.ssf;
    }

    public void afb(SFVector3 sFVector3) {
        this.ssf = sFVector3;
    }

    public nir huc() {
        return this.ssg;
    }

    public void abc(nir nir2) {
        this.ssg = nir2;
    }

    public boolean hud() {
        return this.ssh;
    }

    public void aps(boolean bl) {
        this.ssh = bl;
    }

    public SFVector3 hue() {
        return this.ssi;
    }

    public void afc(SFVector3 sFVector3) {
        this.ssi = sFVector3;
    }

    public float huf() {
        return this.ssj;
    }

    public void ajp(float f) {
        this.ssj = f;
    }

    public nir hug() {
        return this.ssk;
    }

    public void abd(nir nir2) {
        this.ssk = nir2;
    }

    @Override
    public void aaf(afu afu2) {
        assert (this.qva);
        if (afu2.getType() == 352) {
            if (this.srz != null) {
                this.srz.aaf(afu2);
            } else {
                super.aaf(afu2);
            }
            if (!this.sth.isEmpty()) {
                for (cqp cqp2 : this.sth) {
                    cqp2.aad(this);
                }
            }
        } else {
            super.aaf(afu2);
        }
    }

    @Override
    public void aad(afu afu2, float f) {
        if (this.qva && afu2.getType() == 352) {
            if (this.srz != null) {
                this.srz.gvx().aac(afu2.getType(), afu2.aom());
            }
            if (!this.sth.isEmpty()) {
                for (cqp cqp2 : this.sth) {
                    cqp2.aaa(this, afu2);
                }
            }
        }
        super.aad(afu2, f);
    }

    @Override
    public void gwm() {
        super.gwm();
        bbl bbl2 = (bbl)SFGamelogicInfo.sdp().get(this.getResourceType());
        if (bbl2 == null) {
            // empty if block
        }
        this.aaa(bbl2);
        if (this.qvy != null) {
            this.aab(this.qvy);
            this.qvy = null;
        }
    }

    public void gxe() {
        this.gwm();
    }

    @Override
    public void aaa(int n, boolean bl, gdw gdw2) {
        if ((n & 0x100) > 0) {
            gdw2.aiwt = this.htl();
        }
        super.aaa(n, bl, gdw2);
    }

    private void aaa(fmg fmg2) {
        boolean bl = false;
        if (fmg2.xkh) {
            if (fmg2.dhp == null) {
                return;
            }
            if (fmg2.jvy == null) {
                return;
            }
            if (fmg2.jva == null) {
                return;
            }
            if (fmg2.dho == null) {
                return;
            }
            if (this.ssl == null && !this.sst) {
                if (this.siq) {
                    bl = false;
                } else {
                    this.aaa(fmg2.jva, fmg2.jvy, fmg2.dho, fmg2.dhp);
                    bl = true;
                }
            } else {
                bl = false;
            }
        } else {
            if (fmg2.jva == null) {
                return;
            }
            if (this.ssl != null && this.ssl.equals(fmg2.jva)) {
                this.aye(fmg2.jva);
                bl = true;
            } else {
                bl = false;
            }
        }
        this.aaa(fmg2.aej(), fmg2.xkh, bl);
    }

    protected void huh() {
        if (this.ssl == null) {
            return;
        }
        this.ayq(this.ssl);
        this.aye(this.ssl);
    }

    private void aaa(SFGUID sFGUID, boolean bl, boolean bl2) {
        assert (sFGUID != null);
        fmh fmh2 = (fmh)this.MessageDelegator.aap(16898, this.GUID, sFGUID);
        fmh2.xkh = bl;
        fmh2.agf = bl2;
        this.MessageDelegator.abd(fmh2);
    }

    protected void ayq(SFGUID sFGUID) {
        assert (sFGUID != null);
        fmi fmi2 = (fmi)this.MessageDelegator.aap(16899, this.GUID, sFGUID);
        this.MessageDelegator.abd(fmi2);
    }

    protected void ajq(float f) {
        if (!this.gvx().acw(352)) {
            return;
        }
        float f2 = f * this.gvx().adc(352);
        this.gvx().aaa(352, f2);
    }

    protected void hui() {
        if (this.sst) {
            return;
        }
        if (this.gvx().acw(352)) {
            this.huj();
            this.huk();
            this.hul();
        }
    }

    private void huj() {
        if (!this.ssu || this.ssw) {
            return;
        }
        if (this.ssx == 0.0f) {
            return;
        }
        if (this.ssz + this.stb > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.ssz = this.MessageDelegator.fcs().TotalTime;
        if (this.gvx().adb(352).aom() >= this.gvx().adc(352)) {
            return;
        }
        this.ajq(this.ssx);
    }

    private void huk() {
        if (!this.ssw) {
            if (!this.ssv) {
                return;
            }
            if (this.ssy == 0.0f) {
                return;
            }
        }
        if (this.sta + this.stb > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.sta = this.MessageDelegator.fcs().TotalTime;
        this.ajq(-this.ssy);
    }

    private void hul() {
        if (this.ssw) {
            return;
        }
        if (this.htp()) {
            return;
        }
        if (this.ssv) {
            return;
        }
        if (this.std < 0.0) {
            return;
        }
        if (this.stc + this.std < this.MessageDelegator.fcs().TotalTime) {
            if (this.ssu) {
                this.ssu = false;
            }
            this.ssv = true;
        }
    }

    protected final void aac(SFGUID sFGUID, nip nip2) {
        assert (sFGUID != null);
        assert (nip2 != null);
        SFGUID sFGUID2 = net.boyy;
        if (sFGUID.getNodeID() != this.GUID.getNodeID()) {
            sFGUID2 = net.acu(net.boyy, sFGUID.getNodeID());
        }
        heb heb2 = (heb)this.MessageDelegator.aap(12041, sFGUID, sFGUID2);
        heb2.afnn = 4;
        heb2.pql = nip2;
        this.MessageDelegator.abd(heb2);
    }

    protected void hum() {
        if (this.ssw) {
            return;
        }
        if (this.ssv) {
            this.ssv = false;
        }
        this.hty();
    }

    protected void hun() {
        this.stc = this.MessageDelegator.fcs().TotalTime;
        if (this.sse != null && this.stf != null && !this.stf.equals("")) {
            this.ssd = this.MessageDelegator.fcs().TotalTime;
        } else {
            this.htx();
        }
    }

    public void aaq(int n, boolean bl) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(null);
        gsk2.setTargetObjectGUID(null);
        gsk2.setSourceRotation(this.gdz().gax());
        gsk2.adm(this.gdz().gav());
        gsk2.ctm(4);
        this.MessageDelegator.abd(gsk2);
    }

    public void aaa(int n, SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, nir nir2, SFVector3 sFVector32) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(sFGUID2);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.adm(sFVector3);
        gsk2.adl(sFVector32);
        gsk2.setSourceRotation(nir2);
        gsk2.ctm(6);
        this.MessageDelegator.abd(gsk2);
    }

    public void aad(int n, SFVector3 sFVector3, nir nir2) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(null);
        gsk2.setTargetObjectGUID(null);
        gsk2.setSourceRotation(nir2);
        if (nir2 != null) {
            gsk2.ctm(4);
        }
        gsk2.adm(sFVector3);
        this.MessageDelegator.abd(gsk2);
    }

    public void aaa(css css2, SFVector3 sFVector3, SFVector3 sFVector32) {
    }

    public void aaf(cys cys2) {
    }

    public void aai(cys cys2) {
    }

    public void aaj(cys cys2) {
    }

    public void aak(cys cys2) {
    }

    public void aaa(css css2, SFVector3 sFVector3, nir nir2) {
    }

    public void aaf(css css2) {
    }

    public SFGUID hlh() {
        return this.sak;
    }

    public void axq(SFGUID sFGUID) {
        this.sak = sFGUID;
    }

    public SFGUID hll() {
        return this.sao;
    }

    public void axu(SFGUID sFGUID) {
        this.sao = sFGUID;
    }

    public SFGUID huo() {
        return this.sss;
    }

    public void ayr(SFGUID sFGUID) {
        this.sss = sFGUID;
    }

    public final SFGUID hup() {
        return this.ssn;
    }

    public void ays(SFGUID sFGUID) {
        this.ssn = sFGUID;
    }

    protected final void huq() {
        assert (this.ssl != null);
        SFGUID sFGUID = net.bmt(this.ssl);
        gzp gzp2 = (gzp)this.MessageDelegator.aap(11050, this.GUID, sFGUID);
        if (this.sst) {
            gzp2.akei = true;
        }
        this.MessageDelegator.abd(gzp2);
    }

    public SFGUID hur() {
        return this.ssp;
    }

    public void ayt(SFGUID sFGUID) {
        this.ssp = sFGUID;
    }

    public SFGUID hus() {
        return this.sso;
    }

    public void ayu(SFGUID sFGUID) {
        this.sso = sFGUID;
    }

    protected void aav(SFGUID sFGUID, String string) {
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        assert (mpd2 != null);
        mpd2.dtz(1);
        if (this.qva) {
            mpd2.dua(8);
        } else {
            mpd2.dua(2);
        }
        mpd2.ahm(sFGUID);
        mpd2.bnr(true);
        mpd2.bmk(string);
        mpd2.amu(-1);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.blu(this.GUID);
        mpd2.setPosition(this.gdz().gav());
        assert (this.gdz().gax().shl());
        mpd2.setRotation(this.gdz().gax());
        this.MessageDelegator.aaa(mpd2);
    }

    protected void aaa(SFGUID sFGUID, SFVector3 sFVector3, nir nir2) {
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.ajnu = true;
        mlg2.acom = false;
        mlg2.qqb = this.gvu() ? this.gdz().gau() : this.gdz().getGUID();
        mlg2.qqc = sFGUID;
        if (this.gvu()) {
            mlg2.njs = true;
            mlg2.RelationGUID = this.gdz().gau();
        } else {
            mlg2.njs = false;
            mlg2.RelationGUID = this.MessageDelegator.kbu();
        }
        mlg2.blzl = 64;
        mlg2.DeltaPos = sFVector3;
        mlg2.DeltaRot = nir2;
        mlg2.afs = this.GUID;
        this.MessageDelegator.aaa(mlg2);
    }

    protected void ayv(SFGUID sFGUID) {
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.avf(false);
        mjc2.bjk(false);
        mjc2.blu(this.GUID);
        mjc2.ahm(sFGUID);
        mjc2.cqn(mjc.aiuy);
        this.MessageDelegator.aaa(mjc2);
    }

    protected void ayw(SFGUID sFGUID) {
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.afs = this.GUID;
        mlh2.qqb = SFGUID.DUMMY_GUID;
        mlh2.qqc = SFGUID.DUMMY_GUID;
        mlh2.njs = false;
        mlh2.ajnu = false;
        mlh2.acom = false;
        mlh2.RelationGUID = sFGUID;
        mlh2.blzl = 1;
        this.MessageDelegator.aaa(mlh2);
    }

    protected void abc(SFGUID sFGUID, boolean bl) {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.blu(this.GUID);
        mkj2.ahm(sFGUID);
        mkj2.drg(1);
        mkj2.afd(bl);
        this.MessageDelegator.aaa(mkj2);
    }

    public final boolean hut() {
        return this.htn();
    }

    private void aaa(gdl gdl2) {
        if (this.gdz() == null) {
            this.qvy = gdl2;
            return;
        }
        this.aab(gdl2);
    }

    private void aab(gdl gdl2) {
        if (this.qvu == null) {
            // empty if block
        }
        assert (this.gdz() != null);
        assert (this.qvu != null);
        int n = -1;
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        if (gdl2.EndPosition.y > gdl2.StartPosition.y) {
            n = this.qvu.coq();
            n2 = this.qvu.cot();
            n3 = this.qvu.coo();
            n4 = this.qvu.cou();
        } else {
            n = this.qvu.cop();
            n2 = this.qvu.cos();
            n3 = this.qvu.cox();
            n4 = this.qvu.cov();
        }
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = new ckg();
        this.qvx.ams(false);
        this.qvx.amt(false);
        this.qvx.aad(this.gdz());
        this.qvx.setMessageDelegator(this.MessageDelegator);
        this.qvx.aeh(gdl2.Duration);
        this.qvx.adw(gdl2.StartPosition);
        this.qvx.aan(gdl2.aivs);
        this.qvx.ady(gdl2.EndPosition);
        this.qvx.aao(gdl2.aivt);
        this.qvx.setStartTime(gdl2.StartTime);
        this.qvx.aac(n, n2, n3, n4);
        this.qvx.aaa("AttachPoint_Structure Spawn 01", 20, "AttachPoint_Structure Big Spawn 01", 10);
        this.qvx.initialize();
    }

    private void aaa(gea gea2) {
        geb geb2 = (geb)this.MessageDelegator.aap(5641, this.getGUID(), gea2.aej());
        this.MessageDelegator.aab(gea2, geb2);
        if (gea2.aiwu && this.ssl == null) {
            geb2.aru(this.ssm);
        } else {
            geb2.aru(this.ssl);
        }
        this.MessageDelegator.abd(geb2);
    }

    public bbl gwy() {
        return this.qvu;
    }

    public void aaa(bbl bbl2) {
        this.qvu = bbl2;
    }

    public final boolean huu() {
        return this.sst;
    }

    public SFGUID huv() {
        return this.ste;
    }

    public void ayx(SFGUID sFGUID) {
        this.ste = sFGUID;
    }

    public void axy(SFGUID sFGUID) {
        this.sse = sFGUID;
        afw afw2 = this.gvx().adk(2512);
        if (afw2 == null) {
            afw2 = new afw();
            afw2.setType(2512);
            this.gvx().aab(afw2);
        }
        afw2.abk(sFGUID);
        this.ayy(sFGUID);
    }

    public SFGUID hnn() {
        return this.sse;
    }

    public void hno() {
        afw afw2 = this.gvx().adk(2512);
        if (afw2 != null) {
            afw2.abk(null);
        }
        this.sse = null;
        this.htx();
        this.dqe();
    }

    private void huw() {
        if (this.sse == null) {
            return;
        }
        int[] nArray = new int[]{1488};
        this.jih = this.MessageDelegator.kbu();
        dun dun2 = new dun();
        dun2.setGUID(this.jih);
        dun2.bdd(this.GUID);
        dun2.abi(nArray);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, this.sse);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd(hfo2);
    }

    protected void uuj() {
        this.dqe();
        this.sry = null;
        this.stk = 0.0;
        if (this.sse != null) {
            this.huw();
        }
    }

    private void dqe() {
        if (this.dvk) {
            hfs hfs2 = (hfs)this.MessageDelegator.aap(8194, this.GUID, this.sse);
            hfs2.jih = this.jih;
            this.MessageDelegator.abd(hfs2);
            this.dvk = false;
            this.MessageDelegator.bel(this.jih);
            this.jih = null;
        }
    }

    public double hux() {
        return this.ssb;
    }

    public void afc(double d) {
        this.ssb = d + 30.0;
    }

    public String huy() {
        return this.stf;
    }

    public void apj(String string) {
        this.stf = string;
    }

    public void ayy(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.ssc = true;
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(gjm gjm2) {
        gjn gjn2 = (gjn)this.MessageDelegator.aap(27650, this.GUID, gjm2.aej());
        if (this.srz != null) {
            gjn2.cri(this.srz.getResourceType());
            gjn2.bif(this.srz.getGUID());
            gjn2.big(this.srz.gwd());
        } else if (this.sti != null) {
            gjn2.bif(this.sti.getGUID());
            gjn2.big(this.sti.gwd());
            gjn2.cri(this.sti.getResourceType());
        } else {
            gjn2.cri(this.getResourceType());
            gjn2.bif(this.getGUID());
            gjn2.big(this.gwd());
        }
        this.MessageDelegator.abd(gjn2);
    }

    private void aaa(fml fml2) {
        fmm fmm2 = (fmm)this.MessageDelegator.aap(16902, this.GUID, fml2.aej());
        fmm2.sse = this.sse;
        this.MessageDelegator.abd(fmm2);
    }

    private void adc(String string) {
        String string2 = "Mount out of range, losing ownership in " + string + " seconds!";
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.sse);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string2)};
        this.MessageDelegator.abd(euj2);
    }
}

