// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNStub;

public class dxx
extends SFSystemObjectSpace {
    public static final int aalu = 1;
    private static boolean aih = true;
    private boolean aalv = false;
    private boolean aalw = false;
    private boolean aalx = false;
    private boolean aaly = false;
    private boolean aalz = false;
    private static volatile boolean clce = false;
    private boolean aama = true;
    private int nub = 5;
    private boolean cjgt = false;
    private boolean cjgu = false;
    private nhg ntz = new nhg();
    private boolean aamb;
    private SFVector3 aamc;
    private int aamd = 0;
    private final int aame = 500;
    private static final SFVector3 aamf = new SFVector3();
    private boolean egs = false;
    private dxt aamg = null;
    private int cqnl = 0;

    public dxx(abh abh2) {
        super(abh2);
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.aat) {
            this.aama = false;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        switch (this.aaku) {
            case STATE_SYNCHRONIZING: 
            case STATE_LOGGED_IN: 
            case STATE_PLAYING: {
                break;
            }
            case STATE_IDLE: {
                if (aih && SFDarkfallConfig.aat) {
                    this.adf(aamf);
                    aih = false;
                }
                if (this.aama) {
                    return;
                }
                this.kdr();
                this.aama = true;
                break;
            }
            case STATE_LOGGED_OUT: {
                if (this.cjgt) break;
                if (this.nub == 0) {
                    this.aakw.abb();
                    this.nub = -1;
                    break;
                }
                if (this.nub <= 0) break;
                --this.nub;
            }
        }
        if (this.aamb) {
            ++this.aamd;
            if (this.aamd == 500) {
                this.kds();
            }
        }
    }

    private void kdr() {
        assert (SFDarkfallConfig.sah()) : "Not standalone";
        agw agw2 = new agw(SFPlayerAccessLevelType.ADMIN);
        agw2.NodeID = 1024;
        agw2.aol = 666;
        agw2.dfe = 666;
        agw2.aoo = SFClientStateInfo.kaj().azv();
        agw2.dfh = "";
        gwe gwe2 = (gwe)this.aic.aar(11059, this.GUID, net.dlr);
        gwe2.ajzi = true;
        gwe2.ajzh = agw2;
        this.aic.abc(gwe2);
    }

    public void hgy() {
        assert (this.jto != null);
        assert (this.jto.dgi != null);
        gxq gxq2 = (gxq)this.aap(11042, this.GUID, this.jto.dgi);
        this.abd(gxq2);
    }

    public void cfz(int n) {
        assert (this.jto != null);
        assert (this.jto.dgi != null);
        assert (this.jto.dgh != null);
        frl frl2 = (frl)this.aap(23849, this.GUID, this.jto.dgh);
        frl2.agy(n);
        this.abd(frl2);
    }

    private void auw(boolean bl) {
        gxt gxt2 = (gxt)this.aic.aar(11023, this.GUID, net.dlr);
        gxt2.bjb(this.GUID);
        gxt2.ayy(bl);
        this.aic.abc(gxt2);
    }

    private void kds() {
        assert (this.aamb && this.aamc != null);
        this.ass(SFDarkfallConfig.bpks);
        this.aamb = false;
        this.aamc = null;
        this.aamd = 0;
    }

    @Override
    public void aaa(geq geq2) {
        block0 : switch (geq2.kor()) {
            case 12289: {
                geo geo2 = (geo)geq2;
                switch (geo2.aiph) {
                    case 1: {
                        if (geo2.pnz <= 0) {
                            return;
                        }
                        if (geo2.aiph <= 0) {
                            return;
                        }
                        if (this.ntz.bnh(geo2.aej())) {
                            return;
                        }
                        nhe nhe2 = new nhe();
                        nhe2.ahsc = geo2.aej();
                        nhe2.pnz = geo2.pnz;
                        this.ntz.aaa(nhe2);
                        break block0;
                    }
                }
                return;
            }
            case 12290: {
                geu geu2 = (geu)geq2;
                switch (geu2.aiph) {
                    case 1: {
                        if (geu2.aiph <= 0) {
                            return;
                        }
                        if (!this.ntz.bnh(geu2.aej())) {
                            return;
                        }
                        this.ntz.bni(geu2.aej());
                        break block0;
                    }
                }
                return;
            }
            default: {
                super.aaa(geq2);
            }
        }
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 16384: {
                this.aaa((fzb)sFMessageBase);
                return;
            }
            case 26624: {
                sFMessageBase.bfa(net.bpca);
                this.abd(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            case 11040: {
                assert (false);
                break;
            }
            case 11011: {
                this.aaa((gwg)sFMessageBase);
                break;
            }
            case 3843: {
                this.aab((fyp)sFMessageBase);
                break;
            }
            case 11017: {
                this.aaa((gxc)sFMessageBase);
                break;
            }
            case 11019: {
                assert (false) : "No longer handled";
                break;
            }
            case 11035: {
                this.aaa((gxr)sFMessageBase);
                break;
            }
            case 11057: {
                this.aaa((gyn)sFMessageBase);
                break;
            }
            case 11024: {
                this.aaa((gxu)sFMessageBase);
                break;
            }
            case 11530: {
                this.aab((fxw)sFMessageBase);
                break;
            }
            case 11023: {
                this.auw(((gxt)sFMessageBase).lon());
                break;
            }
            case 11041: {
                this.aaa((gxl)sFMessageBase);
                break;
            }
            case 11037: {
                this.aaa((gwl)sFMessageBase);
                break;
            }
            case 11126: {
                this.aaa((qwb)sFMessageBase);
                break;
            }
            case 11027: {
                this.aaa((gvo)sFMessageBase);
                break;
            }
            case 5890: {
                this.aaa((flv)sFMessageBase);
                break;
            }
            case 2566: {
                this.kdt();
                break;
            }
            case 17946: {
                this.aaa((ggn)sFMessageBase);
                break;
            }
            case 23850: {
                this.aaa((frm)sFMessageBase);
                break;
            }
            case 33285: {
                this.aaa((fku)sFMessageBase);
                break;
            }
            case 33287: {
                this.aaa((fkx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gxc gxc2) {
        dxa dxa2;
        if (gxc2.airk) {
            assert (gxc2.dgi != null);
            assert (gxc2.dny != null);
            dxa2 = this.abg(gxc2.dny, true);
            if (dxa2 != null) {
                nhv.aav(5, "SFSystemObjectSpaceClient", "handleCreateSessionResponse() Characterobjectinfo with NotifyObjectGUID=" + String.valueOf(gxc2.dny) + " already exists.");
                return;
            }
        } else {
            return;
        }
        this.aamg = new dxt();
        this.aamg.dgi = this.jto.dgi;
        this.aamg.dgh = this.jto.dgh;
        this.aamg.dgk = this.jto.dgk;
        this.aamg.eiy = this.jto.aadx;
        this.aamg.dho = this.jto.aady;
        this.aamg.aadg = this.jto.aadz;
        this.aamg.odg = this.jto.aaea;
        this.aamg.aadh = this.jto.aadh;
        dxa2 = new dxa();
        dxa2.dgi = gxc2.dgi;
        dxa2.dny = gxc2.dny;
        dxa2.dpj = this.bev(dxa2.dgi.getOSGUID());
        this.aab(dxa2);
        gwx gwx2 = (gwx)this.aap(11015, this.GUID, dxa2.dgi);
        gwx2.akag = false;
        gwx2.dny = this.GUID;
        gwx2.aai = "PlayerMonster";
        gwx2.drp = SFGamelogicInfo.sby().arm("r_Goblin Fighter");
        gwx2.ajra = new SFVector3();
        gwx2.akah = new nir(0.0f, 0.0f, 0.0f);
        gwx2.egc = 1.0f;
        gwx2.afno = 0.0f;
        this.abd(gwx2);
        this.egs = true;
        this.aalz = false;
    }

    private void aaa(fzb fzb2) {
        block0 : switch (fzb2.kor()) {
            case 16385: {
                fza fza2 = (fza)fzb2;
                switch (fza2.aiph) {
                    case 1: {
                        if (fza2.aiph <= 0) {
                            return;
                        }
                        if (this.ntz.bnh(fza2.aej())) {
                            return;
                        }
                        nhe nhe2 = new nhe();
                        nhe2.ahsc = fza2.aej();
                        this.ntz.aaa(nhe2);
                        break block0;
                    }
                }
                return;
            }
            case 16386: {
                fzd fzd2 = (fzd)fzb2;
                switch (fzd2.aiph) {
                    case 1: {
                        if (fzd2.aiph <= 0) {
                            return;
                        }
                        if (!this.ntz.bnh(fzd2.aej())) {
                            return;
                        }
                        this.ntz.bni(fzd2.aej());
                        break block0;
                    }
                }
                return;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(gwg gwg2) {
        this.aba(gwg2.hqo(), gwg2.aej());
    }

    private void azm(int n) {
        if (n == 1) {
            List list = this.ntz.sgs();
            int n2 = list.size();
            for (int i = 0; i < n2; ++i) {
                nhe nhe2 = (nhe)list.get(i);
                this.aba(-1, nhe2.ahsc);
                nhe2.bthu = this.fcs().TickCount;
            }
        }
    }

    private void aaa(gxr gxr2) {
        Object object;
        SFClientStateInfo.kaj().cns(gxr2.cqmy);
        if (gxr2.dbz != null) {
            net.byf(gxr2.dbz);
        }
        if (gxr2.dfe > 0 && gxr2.dfe != this.cqnl) {
            this.cqnl = gxr2.dfe;
            nhv.aav(4, "SFSystemObjectSpaceClient", "Logged in as character ID: " + gxr2.dfe);
        }
        if (gxr2.akbx && this.jto == null) {
            this.aaku = SFSystemObjectSpace$States.STATE_LOGGED_IN;
            this.jto = new dxb();
            this.jto.dfe = gxr2.dfe;
            this.jto.dvo = gxr2.dvo;
            this.jto.dgh = gxr2.dbz;
            this.jto.dgi = gxr2.dgi;
            this.jto.dgk = this.bev(this.jto.dgi.getOSGUID());
            SFDarkfallConfig.dfh = gxr2.dfh;
            SFDarkfallConfig.bpyq = gxr2.akby;
            SFDarkfallConfig.bpyr = gxr2.akbz;
            SFDarkfallConfig.bpys = gxr2.akca;
            SFClientStateInfo.kaj().asr(gxr2.duf);
            SFClientStateInfo.kaj().akn(gxr2.dqb);
            if (this.cjgt) {
                this.cjgt = false;
                this.cjgu = true;
                this.cfe("after transfer arrival");
                this.eow(this.jto.dgi.getNodeID());
            }
            try {
                SFJNStub.notifyServerTransferInWorld();
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleLoadZoneRequest() SFMiddleWare.dll predates notifyServerTransferInWorld - jar/DLL skew; transfers will hang on the loading screen.");
            }
            object = new dxa();
            ((dxa)object).dgi = this.jto.dgi;
            ((dxa)object).dpj = this.jto.dgk;
            ((dxa)object).dny = ((dxa)object).dgi;
            this.aab((dxa)object);
        } else if (this.egs) {
            this.jto.dgh = null;
            this.jto.dgi = gxr2.dgi;
            this.jto.dgk = this.bev(this.jto.dgi.getOSGUID());
        } else {
            this.jto.dgh = gxr2.dbz;
            this.jto.dgi = gxr2.dgi;
            this.jto.dgk = this.bev(this.jto.dgi.getOSGUID());
        }
        assert (this.jto != null);
        assert (this.jto.dgi != null);
        if (gxr2.ouz == null || gxr2.ouz.trim().equals("")) {
            return;
        }
        if (gxr2.mvz == null) {
            return;
        }
        if (!this.aalx) {
            this.adf(gxr2.mvz);
        }
        if (SFDarkfallConfig.bpks != null && !SFDarkfallConfig.bpks.equalsIgnoreCase(gxr2.ouz)) {
            assert (!this.aamb);
            assert (this.aamc == null);
            this.aamb = true;
            this.aamc = gxr2.mvz;
            this.aamd = 0;
        }
        SFDarkfallConfig.bpks = gxr2.ouz;
        this.xrc();
        if (!SFDarkfallConfig.bpkq) {
            object = (fyp)this.aap(3843, this.GUID, this.GUID);
            ((fyp)object).axk(true);
            this.receiveMessage((SFMessageBase)object);
            return;
        }
        object = SFGamelogicInfo.ajt(gxr2.mvz);
        String string = ((nkl)object).getDisplayName();
        String string2 = ((nkl)object).skg().toLowerCase();
        boolean bl = false;
        if (gxr2.mvz.y <= -1000.0f) {
            bl = true;
        }
        this.aaa(gxr2.ouz, string2, string, bl);
        equ equ2 = (equ)this.aic.aar(2049, this.GUID, net.bbr);
        equ2.cjg(268);
        equ2.setPosition(gxr2.mvz);
        equ2.setRotation(new nir());
        this.abg(equ2);
    }

    private void aaa(gyn gyn2) {
        gyo gyo2 = (gyo)this.aap(11058, this.GUID, gyn2.aej());
        this.abd(gyo2);
    }

    private void aab(fyp fyp2) {
        assert (this.jto != null);
        assert (this.jto.dgi != null);
        if (!fyp2.hvo()) {
            this.aakw.abb();
            return;
        }
        this.bez(this.jto.dgi);
    }

    private void aaa(gvo gvo2) {
        assert (this.jto != null);
        switch (gvo2.aftq) {
            case 1: {
                this.aab(gvo2);
                break;
            }
            case 2: {
                this.aac(gvo2);
                break;
            }
            case 4: {
                this.aakw.abb();
                return;
            }
            default: {
                return;
            }
        }
        this.bex(gvo2.aej());
    }

    private void kdt() {
        gqr gqr2 = (gqr)this.aap(4623, this.GUID, net.bpcl);
        gqr2.aom = this.jto.aadx;
        gqr2.ajqx = new SFVector3(0.0f, -1.0f, 0.0f);
        this.kdu();
        this.kdv();
    }

    private void kdu() {
        mfh mfh2 = new mfh();
        mfh2.blt(this.getGUID());
        mfh2.blu(this.getGUID());
        mfh2.dnt(8);
        this.aab(mfh2);
    }

    private void aaa(ggn ggn2) {
        assert (net.bpgc == null);
        net.bpgc = ggn2.aej();
        boolean bl = false;
        switch (this.jto.aadv) {
            case 1: 
            case 3: {
                bl = true;
            }
        }
        ggo ggo2 = (ggo)this.aap(17947, this.GUID, ggn2.aej());
        ggo2.qsi = bl;
        this.abd(ggo2);
    }

    private void aaa(flv flv2) {
        this.aakw.abb();
    }

    private void aab(gvo gvo2) {
        assert (!this.aalz);
        assert (gvo2 != null);
        assert (gvo2.eft > 0);
        assert (gvo2.ajyq != null);
        assert (gvo2.gft != null);
        assert (gvo2.ajyr != null);
        assert (gvo2.ajys != null);
        assert (gvo2.aadh > 0);
        if (!this.egs) assert (gvo2.ajyt != null);
        if (this.jto.aadw != null && gvo2.ajyq != null && this.jto.aadw.equals(gvo2.ajyq)) {
            nhv.aav(3, "SFSystemObjectSpaceClient", "handlePlayerObjectCreated() [#478] duplicate CHARACTER_CREATED for " + String.valueOf(gvo2.ajyq) + " (re-sent after a reconnect; character " + (this.aaly ? "already assembled" : "still assembling") + ") - ignored, re-sending the response.");
            return;
        }
        dxa dxa2 = this.abg(gvo2.aej(), false);
        if (dxa2 == null) {
            this.aakw.abb();
            return;
        }
        dxa2.ejf = this.bev(gvo2.ajyq);
        dxa2.dho = this.bev(gvo2.gft);
        dxa2.aadg = this.bev(gvo2.ajyr);
        dxa2.odg = this.bev(gvo2.ajys);
        dxa2.aadh = gvo2.aadh;
        dxa2.aadi = false;
        dxa2.aadj = false;
        dxa2.aadk = false;
        dxa2.aadl = false;
        dxa2.aadm = false;
        dxa2.aadn = false;
        dxa2.aado = false;
        dxa2.aadp = false;
        dxa2.aadq = 0;
        this.jto.drp = gvo2.eft;
        this.jto.aadw = gvo2.ajyq;
        this.jto.gft = gvo2.gft;
        this.jto.aadx = dxa2.ejf;
        this.jto.aady = dxa2.dho;
        this.jto.aadz = dxa2.aadg;
        this.jto.aaea = dxa2.odg;
        this.jto.aadh = dxa2.aadh;
        if (!this.egs) {
            this.jto.aaeb = this.bev(gvo2.ajyt);
            this.jto.aaec = this.bev(gvo2.ajyu);
        }
        this.aalv = true;
        this.aaly = false;
        clce = false;
        this.aalw = false;
        lsm lsm2 = new lsm();
        lsm2.dlt(gvo2.eft);
    }

    private void aac(gvo gvo2) {
        boolean bl;
        Object object;
        assert (this.aalz);
        assert (this.aalw);
        assert (this.jto != null);
        assert (this.jto.dgi != null);
        assert (gvo2 != null);
        assert (gvo2.gft != null);
        if (this.jto.gft != null && this.jto.gft.equals(gvo2.gft)) {
            boolean bl2;
            object = this.bev(gvo2.gft);
            bl = this.bet((SFGUID)object) != null;
            boolean bl3 = bl2 = this.aic.aad((SFGUID)object) != null;
            if (bl || bl2) {
                nhv.aav(3, "SFSystemObjectSpaceClient", "handlePlayerObjectRecreated() [#478] duplicate CHARACTER_RECREATED for mesh " + String.valueOf(gvo2.gft) + " (re-sent after a reconnect; " + (bl ? "reassembly in progress" : "mesh already held") + ") - ignored, re-sending the response.");
                return;
            }
        }
        object = new dxa();
        ((dxa)object).dgi = this.jto.dgi;
        ((dxa)object).dpj = this.jto.dgk;
        ((dxa)object).dny = ((dxa)object).dgi;
        ((dxa)object).ejf = this.jto.aadx;
        ((dxa)object).dho = this.bev(gvo2.gft);
        ((dxa)object).aadg = this.jto.aadz;
        ((dxa)object).odg = this.jto.aaea;
        ((dxa)object).aadh = gvo2.aadh;
        ((dxa)object).aadi = false;
        ((dxa)object).aadj = false;
        ((dxa)object).aadk = false;
        ((dxa)object).aadn = false;
        ((dxa)object).aadq = 0;
        if (this.aic.aad(((dxa)object).aadg) != null) {
            this.aic.aoi(((dxa)object).aadg);
        }
        if (this.aic.aad(((dxa)object).odg) != null) {
            this.aic.aoi(((dxa)object).odg);
        }
        ((dxa)object).aadl = false;
        ((dxa)object).aadm = false;
        ((dxa)object).aado = false;
        ((dxa)object).aadp = false;
        ((dxa)object).aadi = bl = this.aic.aad(((dxa)object).ejf) != null;
        this.aab((dxa)object);
        this.jto.gft = gvo2.gft;
        this.jto.aady = ((dxa)object).dho;
        this.jto.aadw = gvo2.ajyq;
        this.aalv = true;
        this.aaly = false;
        clce = false;
    }

    private void aaa(qwb qwb2) {
        if (qwb2 == null) {
            nhv.aav(5, "SFSystemObjectSpaceClient", "handleClientTransferMessage() null message");
            return;
        }
        boolean bl = qwb2.cjjp != null && qwb2.cjjp.length() > 0;
        boolean bl2 = qwb2.cjjq != null && qwb2.cjjq.length() > 0;
        nhv.aav(3, "SFSystemObjectSpaceClient", "handleClientTransferMessage() server redirected this client: character " + qwb2.dfe + " -> " + qwb2.cjjp + " (reason " + qwb2.agoz + ", token " + (bl2 ? "present" : "MISSING") + ")");
        if (!bl || !bl2) {
            nhv.aav(5, "SFSystemObjectSpaceClient", "handleClientTransferMessage() redirect is unusable (" + (bl ? "" : "no address ") + (bl2 ? "" : "no token") + ") - falling back to the launcher-assisted path.");
            return;
        }
        SFJNStub.beginServerTransfer(qwb2.cjjp, qwb2.cjjq, qwb2.dfe);
        this.cjgt = true;
        this.vsw();
    }

    private void vsw() {
        if (this.jto != null) {
            this.jto.aadv = 2;
            this.azm(1);
        }
        if (this.aaky != null) {
            this.aaky.wwr();
        }
        this.jto = null;
        this.aaly = false;
        clce = false;
        this.aalv = false;
        this.aaku = SFSystemObjectSpace$States.STATE_IDLE;
        this.aalz = false;
        this.aalw = false;
        nhv.aav(3, "SFSystemObjectSpaceClient", "prepareForServerTransfer() cleared this cluster's client session state; the target's login will be treated as an initial login.");
        this.cfe("before transfer");
        this.vsx();
    }

    private void vsx() {
        Map map2 = this.kbs().aby();
        if (map2 == null) {
            return;
        }
        int n = net.bowd != null ? net.bowd.getObjectSpaceGUID() : -1;
        ArrayList arrayList = new ArrayList(map2.keySet());
        ArrayList<SFGUID> arrayList2 = new ArrayList<SFGUID>();
        for (int i = 0; i < arrayList.size(); ++i) {
            boolean bl;
            int n2;
            SFGUID sFGUID = (SFGUID)arrayList.get(i);
            if (sFGUID == null || (n2 = sFGUID.getObjectSpaceGUID()) == n || net.bmq(sFGUID)) continue;
            boolean bl2 = bl = n2 >= 15000 && n2 <= 49999;
            if (!bl) continue;
            try {
                if (!this.kbs().bep(sFGUID)) continue;
                arrayList2.add(sFGUID);
                continue;
            }
            catch (Exception exception) {
                nhv.aav(5, "SFSystemObjectSpaceClient", "tearDownTransferredWorld() failed to remove objectspace " + String.valueOf(sFGUID) + " - " + String.valueOf(exception));
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < arrayList2.size(); ++i) {
            if (i > 0) {
                stringBuffer.append(" ");
            }
            stringBuffer.append(arrayList2.get(i));
        }
        nhv.aav(3, "SFSystemObjectSpaceClient", "tearDownTransferredWorld() dropped " + arrayList2.size() + " of " + arrayList.size() + " objectspaces the sending cluster populated; kept SYSTEM, the client-hosted special-effect spaces and the client-local ones. Removed: " + stringBuffer.toString());
        this.vsy();
    }

    private void vsy() {
        Map map2 = this.kbs().aby();
        if (map2 == null) {
            return;
        }
        int n = 0;
        ArrayList arrayList = new ArrayList(map2.keySet());
        for (int i = 0; i < arrayList.size(); ++i) {
            dxg dxg2;
            int n2;
            SFGUID sFGUID = (SFGUID)arrayList.get(i);
            if (sFGUID == null || (n2 = sFGUID.getObjectSpaceGUID()) < 50000 || n2 >= 0x100000 || (dxg2 = (dxg)map2.get(sFGUID)) == null || dxg2.kbr() == null) continue;
            ArrayList arrayList2 = new ArrayList(dxg2.kbr());
            for (int j = 0; j < arrayList2.size(); ++j) {
                SFObject sFObject = (SFObject)arrayList2.get(j);
                if (sFObject == null || sFObject.getGUID() == null || sFObject.getGUID().getObjectGUID() >= 1000000) continue;
                try {
                    dxg2.aoi(sFObject.getGUID());
                    ++n;
                    continue;
                }
                catch (Exception exception) {
                    nhv.aav(5, "SFSystemObjectSpaceClient", "dropCarriedCharacterObjects() failed to remove " + String.valueOf(sFObject.getGUID()) + " - " + String.valueOf(exception));
                }
            }
        }
        nhv.aav(3, "SFSystemObjectSpaceClient", "dropCarriedCharacterObjects() dropped " + n + " server-allocated character object(s) so the target recreates them at the position it chooses.");
    }

    private void eow(int n) {
        Map map2 = this.kbs().aby();
        if (map2 == null) {
            return;
        }
        int n2 = 0;
        ArrayList arrayList = new ArrayList(map2.keySet());
        for (int i = 0; i < arrayList.size(); ++i) {
            dxg dxg2 = (dxg)map2.get(arrayList.get(i));
            if (dxg2 == null || dxg2.kbr() == null) continue;
            ArrayList arrayList2 = new ArrayList(dxg2.kbr());
            for (int j = 0; j < arrayList2.size(); ++j) {
                SFGUID sFGUID;
                djd djd2;
                css css2;
                if (!(arrayList2.get(j) instanceof css) || !(css2 = (css)arrayList2.get(j)).hal() || (djd2 = css2.hbf()) == null || (sFGUID = djd2.itt()) == null || sFGUID.getNodeID() == n) continue;
                SFGUID sFGUID2 = net.acu(css2.getGUID(), n);
                djd2.bbd(sFGUID2);
                ++n2;
                nhv.aav(3, "SFSystemObjectSpaceClient", "rebaseServerTargetsOnArrival() " + String.valueOf(css2.getGUID()) + " server target " + String.valueOf(sFGUID) + " -> " + String.valueOf(sFGUID2));
            }
        }
        nhv.aav(3, "SFSystemObjectSpaceClient", "rebaseServerTargetsOnArrival() re-pointed " + n2 + " locally-controlled creature(s) at gamelogic node " + n + ".");
    }

    private void cfe(String string) {
        try {
            int n = ngb.sbn().sbr();
            Map map2 = this.kbs().aby();
            if (map2 == null) {
                nhv.aav(3, "SFSystemObjectSpaceClient", "[transfer-census] " + string + ": clientNodeID=" + n + " (no objectspaces)");
                return;
            }
            int n2 = 0;
            StringBuffer stringBuffer = new StringBuffer();
            for (Map.Entry entry : map2.entrySet()) {
                int n3 = entry.getValue() != null && ((dxg)entry.getValue()).kbr() != null ? ((dxg)entry.getValue()).kbr().size() : 0;
                n2 += n3;
                stringBuffer.append(" ").append(entry.getKey()).append("=").append(n3);
            }
            nhv.aav(3, "SFSystemObjectSpaceClient", "[transfer-census] " + string + ": clientNodeID=" + n + " objectspaces=" + map2.size() + " objects=" + n2 + " ->" + stringBuffer.toString());
        }
        catch (Exception exception) {
            nhv.aav(4, "SFSystemObjectSpaceClient", "[transfer-census] " + string + " failed: " + String.valueOf(exception));
        }
    }

    private void aaa(gwl gwl2) {
        assert (this.jto != null);
        assert (this.jto.dgi != null);
        this.jto.aadv = 2;
        this.azm(1);
        if (this.aaky != null) {
            this.aaky.wwr();
        }
        switch (gwl2.ajzs) {
            case 1: {
                this.aakv.qiu();
                break;
            }
            case 2: {
                if (this.egs) {
                    this.jto.dgi = this.aamg.dgi;
                    this.jto.dgh = this.aamg.dgh;
                    this.jto.dgk = this.aamg.dgk;
                    this.jto.aadx = this.aamg.eiy;
                    this.jto.aady = this.aamg.dho;
                    this.jto.aadz = this.aamg.aadg;
                    this.jto.aaea = this.aamg.odg;
                    this.jto.aadh = this.aamg.aadh;
                    this.egs = false;
                    this.aamg = null;
                }
                this.aakv.qiv();
                break;
            }
            case 3: {
                this.aakv.qiv();
                break;
            }
            default: {
                return;
            }
        }
        if (net.bpge != null) {
            this.abh(net.bpge, false);
        }
        if (net.bpgc != null) {
            this.abh(net.bpgc, false);
        }
        if (SFDarkfallConfig.bpyd) {
            this.abh(net.bpcs, false);
        }
        if (net.bpgd != null) {
            this.abh(net.bpgd, false);
        }
        this.kdk();
    }

    private void aaa(gxl gxl2) {
        assert (this.jto != null);
        assert (this.jto.dgi != null);
        if (gxl2.akbn <= 0.0) {
            return;
        }
        if (gxl2.akbo <= 0.0) {
            return;
        }
        this.aakv.aab(gxl2.akbn, gxl2.akbo, gxl2.akbp);
    }

    private void aaa(gxu gxu2) {
        this.aaku = gxu2.loy() ? SFSystemObjectSpace$States.STATE_LOGGED_OUT : SFSystemObjectSpace$States.STATE_LOGGED_IN;
        this.nub = 5;
    }

    private void adf(SFVector3 sFVector3) {
        assert (!this.aalx);
        assert (sFVector3 != null);
        dpv dpv2 = this.kdh();
        dpv2.setGUID(net.bbr);
        dpv2.setPosition(new SFVector3(sFVector3));
        dpv2.setRotation(new nir());
        this.aaa(dpv2);
        dpw dpw2 = this.kdi();
        dpw2.setGUID(net.bpbj);
        dpw2.setPosition(new SFVector3(sFVector3));
        dpw2.setRotation(dpv2.getRotation());
        this.aaa(dpw2);
        this.aalx = true;
    }

    @Override
    public void aaa(dxa dxa2) {
        assert (dxa2 != null);
        if (!dxa2.dpj.equals(this.jto.dgk)) {
            nhv.aav(5, "SFSystemObjectSpaceClient", "notifyCharacterAssembled() FIXME FOR TESTING. Notify Lars Erik...");
            assert (false);
            return;
        }
        assert (this.aalv);
        assert (!this.aaly);
        cdc cdc2 = (cdc)this.aic.aad(this.jto.aaea);
        assert (cdc2 != null);
        this.jto.aaed = cdc2.fmi().frc().getGUID();
        assert (this.jto.aaed != null);
        this.jto.aaee = cdc2.fmi().fre().getGUID();
        this.jto.aaef = cdc2.fmi().frg().getGUID();
        assert (this.jto.aaef != null);
        dxg dxg2 = this.aic.beq(dxa2.dpj);
        cuv cuv2 = (cuv)dxg2.aad(dxa2.ejf);
        assert (cuv2 != null);
        this.aakx.aaa(cuv2);
        SFGamelogicInfo.btdh.ktd = cuv2;
        if (!this.aalz) {
            float f;
            assert (!this.aalw);
            if (cuv2.hal() && cuv2.gdz().gat() != SFMeshObjectConstants$MeshTypes.MESH_FOR_LOCAL_CREATURE) {
                nhv.aav(5, "SFSystemObjectSpaceClient", "notifyCharacterAssembled() MeshObject has wrong meshtype: " + String.valueOf((Object)cuv2.gdz().gat()));
                nhv.aav(5, "SFSystemObjectSpaceClient", "notifyCharacterAssembled() " + String.valueOf(cuv2.gdz()));
                assert (false);
            }
            dxg2.aaa((dxe)((Object)this.aad(net.bpbk)));
            if (!this.egs) {
                f = cuv2.had().itb();
                assert (f > 0.0f);
                this.yqf.agt(new SFVector3(0.0f, f, 0.0f));
            }
            f = cuv2.had().itc();
            assert (f > 0.0f);
            this.yqf.agu(new SFVector3(0.0f, f, 0.0f));
            this.yqf.ags(new SFVector3(0.0f, f, 0.0f));
            this.yqf.amm(new SFVector3(0.0f, cuv2.had().whf(), 0.0f));
            if (this.egs) {
                this.aakv.aan(cuv2);
            } else {
                this.aakv.qht();
                this.aakv.aam(cuv2);
            }
            this.jto.aadv = 1;
            this.yqf.agj(this.jto.drp);
            this.azm(1);
            cho cho2 = (cho)this.aad(net.bpbf);
            assert (cho2 != null);
            if (this.egs) {
                cho2.aut(this.jto.aadx);
                cho2.auy(this.jto.aady);
            } else {
                cho2.aip(this.jto.aadx);
                cho2.abu(this.yqf.kar());
                cho2.auz(this.jto.aady);
            }
            this.aalz = true;
            this.aalw = true;
            if (this.cjgu) {
                this.cjgu = false;
                nhv.aav(3, "SFSystemObjectSpaceClient", "notifyCharacterAssembled() cluster transfer complete - lowering the loading screen.");
                this.kdv();
            }
        } else {
            assert (this.aalw);
            float f = cuv2.had().itc();
            assert (f > 0.0f);
            this.yqf.agu(new SFVector3(0.0f, f, 0.0f));
            this.yqf.ags(new SFVector3(0.0f, f, 0.0f));
            this.yqf.amm(new SFVector3(0.0f, cuv2.had().whf(), 0.0f));
            this.aakv.aan(cuv2);
            this.jto.aadv = 3;
            this.azm(1);
            cho cho3 = (cho)this.bek(net.bpbf);
            cho3.aut(this.jto.aadx);
            cho3.auy(this.jto.aady);
        }
        this.kdw();
        this.aalv = false;
        this.aaly = true;
        clce = true;
        this.pbv.auo(dxa2.ejf);
        if (net.bpge != null) {
            this.abh(net.bpge, true);
        }
        if (net.bpgc != null) {
            this.abh(net.bpgc, true);
        }
        if (SFDarkfallConfig.bpyd) {
            this.abh(net.bpcq, true);
        }
        if (net.bpgd != null) {
            this.abh(net.bpgd, true);
        }
    }

    public static boolean weg() {
        return clce;
    }

    private void kdv() {
        gya gya2 = (gya)this.aap(11072, this.GUID, net.boyw);
        gya2.akcn = false;
        this.abd(gya2);
    }

    private void bey(SFGUID sFGUID) {
        ett ett2 = (ett)this.aap(2321, this.GUID, sFGUID);
        ett2.dgh = this.jto.dgh;
        ett2.eiy = this.jto.aadx;
        ett2.jva = this.jto.aadw;
        this.abd(ett2);
    }

    private void kdw() {
        this.bey(net.bpdy);
        this.bey(net.bpdz);
        this.bey(net.bpdk);
        this.bey(net.bpea);
        this.bey(net.bpeb);
        this.bey(net.bpdm);
        this.bey(net.bpdf);
        this.bey(net.bpec);
        this.bey(net.bped);
        this.bey(net.bpdg);
        this.bey(net.bpdr);
        this.bey(net.bpdn);
        this.bey(net.bpeo);
        this.bey(net.bpep);
        this.bey(net.bpeq);
        this.bey(net.bpek);
        this.bey(net.bpeg);
        this.bey(net.cxhy);
    }

    private void aba(int n, SFGUID sFGUID) {
        if (sFGUID.equals(net.bpct) && (this.jto == null || this.jto.aadv == 0)) {
            return;
        }
        gwh gwh2 = (gwh)this.aap(11012, this.GUID, sFGUID);
        gwh2.nhn = n;
        gwh2.jto = this.jto;
        this.abc(gwh2);
    }

    private void abh(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        fpz fpz2 = (fpz)this.aap(2574, this.GUID, sFGUID);
        fpz2.qsi = bl;
        this.abd(fpz2);
    }

    private void ass(String string) {
        String string2 = "000";
        String string3 = "Agon";
        this.aaa(string, string2, string3, false);
    }

    private void aaa(String string, String string2, String string3, boolean bl) {
        fyu fyu2 = (fyu)this.aap(3842, this.GUID, net.bpgm);
        fyu2.cpq(1);
        fyu2.amg(string);
        fyu2.avr(string2);
        fyu2.avs(string3);
        fyu2.axm(bl);
        fyu2.axl(true);
        this.abd(fyu2);
    }

    private void bez(SFGUID sFGUID) {
        gxs gxs2 = (gxs)this.aap(11036, this.GUID, sFGUID);
        this.abd(gxs2);
    }

    public void auy(boolean bl) {
        assert (SFDarkfallConfig.sah()) : "Only allowed on standalone.";
        this.aama = bl;
    }

    private void aaa(frm frm2) {
        if (frm2.ldm()) {
            // empty if block
        }
    }

    private void aaa(fku fku2) {
        net.bpgd = fku2.aej();
        boolean bl = false;
        switch (this.jto.aadv) {
            case 1: 
            case 3: {
                bl = true;
            }
        }
        fkv fkv2 = (fkv)this.aap(33286, this.GUID, fku2.aej());
        fkv2.mip = bl;
        this.abd(fkv2);
    }

    private void aaa(fkx fkx2) {
        if (fkx2.aej() != net.bpgd) {
            return;
        }
        net.bpgd = null;
    }
}

