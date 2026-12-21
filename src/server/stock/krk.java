// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class krk
extends esw
implements lct {
    private guj kIi = new guj();
    private SFGUID kIj = null;
    private fcr kIk = null;
    private Map kIl = kvs.cgz();
    private Map kIm = kvs.cgz();
    private Map kIn = kvs.cgz();
    private Map kIo = kvs.cgz();
    private Map kIp = kvs.cgz();
    private Map kIq = kvs.cgz();
    private Map kIr = kvs.cgz();
    private Map kIs = kvs.cgz();
    private Map kIt = kvs.cgz();
    private Map kIu = kvs.cgz();
    private Map kIv = kvs.cgz();
    private static final int kIw = 10;
    private static final int kIx = 20;
    private List kIy = kvs.Il(20);
    private List kIz = kvs.Il(20);
    private Set kIA = kvs.cgA();
    private Set kIB = kvs.cgA();
    private double ewJ = -1.0;
    private int kIC = 0;
    public boolean kID = false;
    public boolean kIE = false;
    public double kIF = 60.0;
    private boolean kIG = false;

    public krk() {
        this.kIk = new fcr();
        for (int i2 = 0; i2 < 20; ++i2) {
            Set set = kvs.cgA();
            this.kIy.add(set);
            abf abf2 = new abf(this);
            abf2.iX = -1.0;
            this.kIz.add(abf2);
        }
    }

    public void mi(SFGUID sFGUID) {
        this.kIA.add(sFGUID);
    }

    public void mj(SFGUID sFGUID) {
        this.kIA.remove(sFGUID);
    }

    public Map ceZ() {
        return this.kIl;
    }

    public Set cfa() {
        return this.kIA;
    }

    public Set cfb() {
        return this.kIB;
    }

    public SFGUID qS(String string) {
        return (SFGUID)this.kIm.get(string);
    }

    public SFGUID qT(String string) {
        return (SFGUID)this.kIn.get(string.toLowerCase());
    }

    public int mk(SFGUID sFGUID) {
        bmq bmq2 = (bmq)this.kIl.get(sFGUID);
        if (bmq2 == null) {
            return 0;
        }
        return bmq2.getNodeID();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.kIA.size() == 0) {
            return;
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cfc();
        this.kIk.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.kIk);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.JP();
    }

    private void HQ(int n2) {
        assert (this.kIz.get(n2) != null);
        if (((abf)this.kIz.get((int)n2)).iX > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        abf abf2 = (abf)this.kIz.get(n2);
        abf2.iX = this.MessageDelegator.yx().TotalTime + this.kIF + Math.random() * this.kIF;
        assert (this.kIy.get(n2) != null);
        if (((Set)this.kIy.get(n2)).isEmpty()) {
            return;
        }
        Set set = (Set)this.kIy.get(n2);
        for (SFGUID sFGUID : set) {
            this.ml(sFGUID);
        }
    }

    private void ml(SFGUID sFGUID) {
        Object object;
        if (this.kIG) {
            object = (bmq)this.kIl.get(sFGUID);
            assert (object != null);
            if (((bmq)object).SF()) {
                return;
            }
            ((bmq)object).dl(true);
        }
        object = (gdg)this.MessageDelegator.a(11076, this.getGUID(), sFGUID);
        ((gdg)object).jse = true;
        this.MessageDelegator.w((SFMessageBase)object);
    }

    private void a(alf alf2) {
        bmq bmq2 = (bmq)this.kIl.get(alf2.cC());
        if (bmq2 == null) {
            return;
        }
        bmq2.dl(false);
        if (alf2.Position != null && !alf2.Position.equals(bmq2.xf())) {
            bmq2.A(alf2.Position);
            this.c(bmq2);
        }
    }

    private void c(bmq bmq2) {
        Iterator iterator = this.kIA.iterator();
        while (iterator.hasNext()) {
            kof kof2 = this.MessageDelegator.br((SFGUID)iterator.next());
            if (kof2 == null || !(kof2 instanceof jnd)) continue;
            ((jnd)kof2).a(bmq2);
        }
    }

    private void d(bmq bmq2) {
        if (bmq2 == null) {
            return;
        }
        Iterator iterator = this.kIA.iterator();
        while (iterator.hasNext()) {
            kof kof2 = this.MessageDelegator.br((SFGUID)iterator.next());
            if (kof2 == null || !(kof2 instanceof jnd)) continue;
            ((jnd)kof2).b(bmq2);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.getMessageType() == 270) {
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    void l(lpv lpv2) {
        this.mm(lpv2.lqR);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11075: {
                this.a((bm)sFMessageBase);
                break;
            }
            case 11077: {
                this.a((alf)sFMessageBase);
                break;
            }
            case 11059: {
                this.b((ljo)sFMessageBase);
                break;
            }
            case 11034: {
                this.l((lpv)sFMessageBase);
                break;
            }
            case 12812: {
                this.d((aem)sFMessageBase);
                break;
            }
            case 6159: {
                this.a((dct)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void b(ljo ljo2) {
        if (ljo2.dMP) {
            this.kIB.add(ljo2.llP.NodeID);
        } else {
            Map.Entry entry2;
            this.kIB.remove(ljo2.llP.NodeID);
            Set set = kvs.cgA();
            for (Map.Entry entry2 : this.kIl.entrySet()) {
                SFGUID sFGUID = (SFGUID)entry2.getKey();
                if (sFGUID.getNodeID() != ljo2.llP.NodeID) continue;
                set.add(sFGUID);
            }
            entry2 = set.iterator();
            while (entry2.hasNext()) {
                this.mm((SFGUID)entry2.next());
            }
        }
    }

    private void cfc() {
        this.kIj = this.getGUID();
        wu wu2 = (wu)this.MessageDelegator.a(11074, this.getGUID(), bvd.cWf);
        wu2.Vz = true;
        wu2.ab = this.kIj;
        this.MessageDelegator.w(wu2);
    }

    private void JP() {
        if (this.kIj == null) {
            return;
        }
        wu wu2 = (wu)this.MessageDelegator.a(11074, this.getGUID(), bvd.cWf);
        wu2.Vz = false;
        wu2.ab = this.kIj;
        this.MessageDelegator.w(wu2);
        this.kIj = null;
    }

    private void e(bmq bmq2) {
        if (bmq2 == null) {
            return;
        }
        if (bmq2.getType() != 0) {
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), bmq2.SE());
        gmi2.mP(false);
        this.MessageDelegator.w(gmi2);
    }

    private void d(aem aem2) {
        bmq bmq2 = (bmq)this.kIl.get(aem2.cC());
        if (bmq2 == null) {
            return;
        }
        bmq2.setInfo(igs.Cq(aem2.uw()) + " " + igs.Cy(aem2.uy()));
        bmq2.setRace(aem2.uw());
        bmq2.ix(aem2.uy());
        bmq2.setNodeID(aem2.uD());
    }

    private void a(dct dct2) {
        if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kYe)) {
            if (dct2.ResourceType == lft.lem) {
                this.kIi.hGY = dct2.eoz ? ++this.kIi.hGY : --this.kIi.hGY;
            } else if (dct2.ResourceType == lft.lep) {
                this.kIi.hGW = dct2.eoz ? ++this.kIi.hGW : --this.kIi.hGW;
            } else if (dct2.ResourceType == lft.len) {
                this.kIi.hGU = dct2.eoz ? ++this.kIi.hGU : --this.kIi.hGU;
            } else if (dct2.ResourceType == lft.leo) {
                this.kIi.hGV = dct2.eoz ? ++this.kIi.hGV : --this.kIi.hGV;
            } else if (dct2.ResourceType == lft.leq) {
                this.kIi.hGX = dct2.eoz ? ++this.kIi.hGX : --this.kIi.hGX;
            } else {
                this.kIi.hGZ = dct2.eoz ? ++this.kIi.hGZ : --this.kIi.hGZ;
            }
            hra hra2 = (hra)this.kIt.get(dct2.cC().getNodeID());
            if (hra2 == null) {
                hra2 = new hra(this);
                this.kIt.put(dct2.cC().getNodeID(), hra2);
            }
            if (dct2.eoz) {
                ++hra2.ivj;
                ++hra2.ivi;
            } else {
                --hra2.ivj;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.ldc)) {
            if (dct2.ResourceType == lft.ldN) {
                this.kIi.hGP = dct2.eoz ? ++this.kIi.hGP : --this.kIi.hGP;
            } else if (dct2.ResourceType == lft.ldP) {
                this.kIi.hGQ = dct2.eoz ? ++this.kIi.hGQ : --this.kIi.hGQ;
            } else if (dct2.ResourceType == lft.ldR) {
                this.kIi.hGR = dct2.eoz ? ++this.kIi.hGR : --this.kIi.hGR;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lcX)) {
                this.kIi.hGS = dct2.eoz ? ++this.kIi.hGS : --this.kIi.hGS;
            } else {
                this.kIi.hGT = dct2.eoz ? ++this.kIi.hGT : --this.kIi.hGT;
            }
            hra hra3 = (hra)this.kIu.get(dct2.cC().getNodeID());
            if (hra3 == null) {
                hra3 = new hra(this);
                this.kIu.put(dct2.cC().getNodeID(), hra3);
            }
            if (dct2.eoz) {
                ++hra3.ivj;
                ++hra3.ivi;
            } else {
                --hra3.ivj;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lcY)) {
            if (dct2.ResourceType == lft.ldS) {
                this.kIi.hGK = dct2.eoz ? ++this.kIi.hGK : --this.kIi.hGK;
            } else if (dct2.ResourceType == lft.ldT) {
                this.kIi.hGL = dct2.eoz ? ++this.kIi.hGL : --this.kIi.hGL;
            } else if (dct2.ResourceType == lft.ldU) {
                this.kIi.hGM = dct2.eoz ? ++this.kIi.hGM : --this.kIi.hGM;
            } else if (dct2.ResourceType == lft.ldV) {
                this.kIi.hGN = dct2.eoz ? ++this.kIi.hGN : --this.kIi.hGN;
            } else {
                this.kIi.hGO = dct2.eoz ? ++this.kIi.hGO : --this.kIi.hGO;
            }
            hra hra4 = (hra)this.kIr.get(dct2.cC().getNodeID());
            if (hra4 == null) {
                hra4 = new hra(this);
                this.kIr.put(dct2.cC().getNodeID(), hra4);
            }
            if (dct2.eoz) {
                ++hra4.ivj;
                ++hra4.ivi;
            } else {
                --hra4.ivj;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.ldi)) {
            if (dct2.ResourceType == lft.ldW) {
                this.kIi.hGy = dct2.eoz ? ++this.kIi.hGy : --this.kIi.hGy;
            } else if (dct2.ResourceType == lft.ldX) {
                this.kIi.hGz = dct2.eoz ? ++this.kIi.hGz : --this.kIi.hGz;
            } else if (dct2.ResourceType == lft.ldY) {
                this.kIi.hGA = dct2.eoz ? ++this.kIi.hGA : --this.kIi.hGA;
            } else if (dct2.ResourceType == lft.ldZ) {
                this.kIi.lJx = dct2.eoz ? ++this.kIi.lJx : --this.kIi.lJx;
            } else if (dct2.ResourceType == lft.lea) {
                this.kIi.hGB = dct2.eoz ? ++this.kIi.hGB : --this.kIi.hGB;
            } else if (dct2.ResourceType == lft.leb) {
                this.kIi.hGC = dct2.eoz ? ++this.kIi.hGC : --this.kIi.hGC;
            } else if (dct2.ResourceType == lft.lec) {
                this.kIi.hGD = dct2.eoz ? ++this.kIi.hGD : --this.kIi.hGD;
            } else if (dct2.ResourceType == lft.led) {
                this.kIi.hGE = dct2.eoz ? ++this.kIi.hGE : --this.kIi.hGE;
            } else if (dct2.ResourceType == lft.lee) {
                this.kIi.hGF = dct2.eoz ? ++this.kIi.hGF : --this.kIi.hGF;
            } else if (dct2.ResourceType == lft.lef) {
                this.kIi.hGG = dct2.eoz ? ++this.kIi.hGG : --this.kIi.hGG;
            } else if (dct2.ResourceType == lft.leg) {
                this.kIi.hGH = dct2.eoz ? ++this.kIi.hGH : --this.kIi.hGH;
            } else if (dct2.ResourceType == lft.leh) {
                this.kIi.hGI = dct2.eoz ? ++this.kIi.hGI : --this.kIi.hGI;
            } else {
                this.kIi.hGJ = dct2.eoz ? ++this.kIi.hGJ : --this.kIi.hGJ;
            }
            hra hra5 = (hra)this.kIs.get(dct2.cC().getNodeID());
            if (hra5 == null) {
                hra5 = new hra(this);
                this.kIs.put(dct2.cC().getNodeID(), hra5);
            }
            if (dct2.eoz) {
                ++hra5.ivj;
                ++hra5.ivi;
            } else {
                --hra5.ivj;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kYX)) {
            if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kYY)) {
                this.kIi.hHa = dct2.eoz ? ++this.kIi.hHa : --this.kIi.hHa;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kYZ)) {
                this.kIi.hHb = dct2.eoz ? ++this.kIi.hHb : --this.kIi.hHb;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kZa)) {
                this.kIi.hHc = dct2.eoz ? ++this.kIi.hHc : --this.kIi.hHc;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kZb)) {
                this.kIi.hHd = dct2.eoz ? ++this.kIi.hHd : --this.kIi.hHd;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kZc)) {
                this.kIi.hHe = dct2.eoz ? ++this.kIi.hHe : --this.kIi.hHe;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.kZd)) {
                this.kIi.hHf = dct2.eoz ? ++this.kIi.hHf : --this.kIi.hHf;
            } else {
                this.kIi.hHg = dct2.eoz ? ++this.kIi.hHg : --this.kIi.hHg;
            }
            hra hra6 = (hra)this.kIv.get(dct2.cC().getNodeID());
            if (hra6 == null) {
                hra6 = new hra(this);
                this.kIv.put(dct2.cC().getNodeID(), hra6);
            }
            if (dct2.eoz) {
                ++hra6.ivj;
                ++hra6.ivi;
            } else {
                --hra6.ivj;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lfY)) {
            if (dct2.ResourceType == lft.lgf) {
                this.kIi.hHm = dct2.eoz ? ++this.kIi.hHm : --this.kIi.hHm;
            } else if (dct2.ResourceType == lft.lgg) {
                this.kIi.hHn = dct2.eoz ? ++this.kIi.hHn : --this.kIi.hHn;
            } else if (dct2.ResourceType == lft.lgh) {
                this.kIi.hHo = dct2.eoz ? ++this.kIi.hHo : --this.kIi.hHo;
            } else if (dct2.ResourceType == lft.lgi) {
                this.kIi.hHp = dct2.eoz ? ++this.kIi.hHp : --this.kIi.hHp;
            } else {
                this.kIi.hHq = dct2.eoz ? ++this.kIi.hHq : --this.kIi.hHq;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lfZ)) {
            if (dct2.ResourceType == lft.lgj) {
                this.kIi.hHh = dct2.eoz ? ++this.kIi.hHh : --this.kIi.hHh;
            } else if (dct2.ResourceType == lft.lgk) {
                this.kIi.hHi = dct2.eoz ? ++this.kIi.hHi : --this.kIi.hHi;
            } else if (dct2.ResourceType == lft.lgl) {
                this.kIi.hHj = dct2.eoz ? ++this.kIi.hHj : --this.kIi.hHj;
            } else if (dct2.ResourceType == lft.lgm) {
                this.kIi.hHk = dct2.eoz ? ++this.kIi.hHk : --this.kIi.hHk;
            } else {
                this.kIi.hHl = dct2.eoz ? ++this.kIi.hHl : --this.kIi.hHl;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lfB)) {
            if (dct2.ResourceType == lft.lgn) {
                this.kIi.hHr = dct2.eoz ? ++this.kIi.hHr : --this.kIi.hHr;
            } else {
                this.kIi.hHs = dct2.eoz ? ++this.kIi.hHs : --this.kIi.hHs;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lcA)) {
            if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lcG)) {
                this.kIi.hHu = dct2.eoz ? ++this.kIi.hHu : --this.kIi.hHu;
            } else if (dct2.ResourceType == lft.lcC) {
                this.kIi.hHt = dct2.eoz ? ++this.kIi.hHt : --this.kIi.hHt;
            } else if (dct2.ResourceType == lft.lcE) {
                this.kIi.hHv = dct2.eoz ? ++this.kIi.hHv : --this.kIi.hHv;
            } else if (dct2.ResourceType == lft.lcF) {
                this.kIi.hHw = dct2.eoz ? ++this.kIi.hHw : --this.kIi.hHw;
            } else {
                this.kIi.hHx = dct2.eoz ? ++this.kIi.hHx : --this.kIi.hHx;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lew)) {
            this.kIi.hHz = dct2.eoz ? ++this.kIi.hHz : --this.kIi.hHz;
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lgM)) {
            this.kIi.hHy = dct2.eoz ? ++this.kIi.hHy : --this.kIi.hHy;
        }
        if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lad)) {
            if (dct2.ResourceType == lft.lag) {
                this.kIi.hHB = dct2.eoz ? ++this.kIi.hHB : --this.kIi.hHB;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lga)) {
            if (dct2.ResourceType == lft.lfF) {
                this.kIi.hHC = dct2.eoz ? ++this.kIi.hHC : --this.kIi.hHC;
            }
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lfK)) {
            this.kIi.hHD = dct2.eoz ? ++this.kIi.hHD : --this.kIi.hHD;
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lfL)) {
            this.kIi.hHE = dct2.eoz ? ++this.kIi.hHE : --this.kIi.hHE;
        } else if (dct2.ResourceType == lft.lfW) {
            this.kIi.hHF = dct2.eoz ? ++this.kIi.hHF : --this.kIi.hHF;
        } else if (dct2.ResourceType == lft.lfX) {
            this.kIi.hHG = dct2.eoz ? ++this.kIi.hHG : --this.kIi.hHG;
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lgd)) {
            this.kIi.hHH = dct2.eoz ? ++this.kIi.hHH : --this.kIi.hHH;
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lgz)) {
            this.kIi.hHI = dct2.eoz ? ++this.kIi.hHI : --this.kIi.hHI;
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lgy)) {
            this.kIi.hHJ = dct2.eoz ? ++this.kIi.hHJ : --this.kIi.hHJ;
        } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.leB)) {
            if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.leA)) {
                this.kIi.hHL = dct2.eoz ? ++this.kIi.hHL : --this.kIi.hHL;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lex)) {
                this.kIi.hHK = dct2.eoz ? ++this.kIi.hHK : --this.kIi.hHK;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.leD)) {
                this.kIi.hHM = dct2.eoz ? ++this.kIi.hHM : --this.kIi.hHM;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.leE)) {
                this.kIi.hHN = dct2.eoz ? ++this.kIi.hHN : --this.kIi.hHN;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.leF)) {
                this.kIi.hHO = dct2.eoz ? ++this.kIi.hHO : --this.kIi.hHO;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lev)) {
                this.kIi.hHP = dct2.eoz ? ++this.kIi.hHP : --this.kIi.hHP;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.lez)) {
                this.kIi.hHQ = dct2.eoz ? ++this.kIi.hHQ : --this.kIi.hHQ;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.let)) {
                this.kIi.hHR = dct2.eoz ? ++this.kIi.hHR : --this.kIi.hHR;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.ldk)) {
                this.kIi.hHS = dct2.eoz ? ++this.kIi.hHS : --this.kIi.hHS;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.ldr)) {
                this.kIi.hHT = dct2.eoz ? ++this.kIi.hHT : --this.kIi.hHT;
            } else if (hsj.bvJ().isDescendant(dct2.ResourceType, lft.laV)) {
                if (dct2.ResourceType == lft.laW) {
                    this.kIi.hHU = dct2.eoz ? ++this.kIi.hHU : --this.kIi.hHU;
                } else if (dct2.ResourceType == lft.laX) {
                    this.kIi.hHV = dct2.eoz ? ++this.kIi.hHV : --this.kIi.hHV;
                } else if (dct2.ResourceType == lft.laY) {
                    this.kIi.hHW = dct2.eoz ? ++this.kIi.hHW : --this.kIi.hHW;
                } else if (dct2.ResourceType == lft.lbb) {
                    this.kIi.hHX = dct2.eoz ? ++this.kIi.hHX : --this.kIi.hHX;
                } else if (dct2.ResourceType == lft.lbc) {
                    this.kIi.hHY = dct2.eoz ? ++this.kIi.hHY : --this.kIi.hHY;
                } else if (dct2.ResourceType == lft.laZ) {
                    this.kIi.hHZ = dct2.eoz ? ++this.kIi.hHZ : --this.kIi.hHZ;
                }
            }
        } else {
            this.kIi.hIa = dct2.eoz ? ++this.kIi.hIa : --this.kIi.hIa;
        }
    }

    private bmq mm(SFGUID sFGUID) {
        bmq bmq2 = (bmq)this.kIl.remove(sFGUID);
        if (bmq2 == null) {
            return null;
        }
        if (bmq2.getType() == 0) {
            this.mq(bmq2.SE());
        } else if (bmq2.getType() == 1) {
            this.mr(bmq2.SE());
        } else if (bmq2.getType() == 2) {
            this.ms(bmq2.SE());
        }
        this.kIm.remove(bmq2.cF());
        if (bmq2.kQ() != null) {
            this.kIn.remove(bmq2.kQ().toLowerCase());
        }
        for (int i2 = 0; i2 < 20 && !((Set)this.kIy.get(i2)).remove(bmq2.SE()); ++i2) {
        }
        this.d(bmq2);
        return bmq2;
    }

    private void f(bmq bmq2) {
        if (bmq2 == null) {
            dkh.c(5, "SFPlayerInfoSensorManager", "addPlayer() Sensor = null");
            return;
        }
        this.kIl.put(bmq2.SE(), bmq2);
        this.kIm.put(bmq2.cF(), bmq2.SE());
        if (bmq2.kQ() != null) {
            this.kIn.put(bmq2.kQ().toLowerCase(), bmq2.SE());
        }
        this.e(bmq2);
        if (bmq2.getType() == 0) {
            this.mn(bmq2.SE());
        } else if (bmq2.getType() == 1) {
            this.mo(bmq2.SE());
        } else if (bmq2.getType() == 2) {
            this.mp(bmq2.SE());
        }
        int n2 = -1;
        if (bmq2.getType() == 0) {
            n2 = 0;
        }
        if (bmq2.getType() == 1) {
            n2 = 10;
        }
        if (n2 < 0) {
            return;
        }
        ((Set)this.kIy.get(n2 + this.kIC)).add(bmq2.SE());
        ++this.kIC;
        if (this.kIC == 10) {
            this.kIC = 0;
        }
    }

    private void mn(SFGUID sFGUID) {
        hra hra2 = (hra)this.kIo.get(sFGUID.getNodeID());
        if (hra2 == null) {
            hra2 = new hra(this);
            this.kIo.put(sFGUID.getNodeID(), hra2);
        }
        ++hra2.ivj;
        ++hra2.ivi;
    }

    private void mo(SFGUID sFGUID) {
        hra hra2 = (hra)this.kIp.get(sFGUID.getNodeID());
        if (hra2 == null) {
            hra2 = new hra(this);
            this.kIp.put(sFGUID.getNodeID(), hra2);
        }
        ++hra2.ivj;
        ++hra2.ivi;
    }

    private void mp(SFGUID sFGUID) {
        hra hra2 = (hra)this.kIq.get(sFGUID.getNodeID());
        if (hra2 == null) {
            hra2 = new hra(this);
            this.kIp.put(sFGUID.getNodeID(), hra2);
        }
        ++hra2.ivj;
        ++hra2.ivi;
    }

    private void mq(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerInfoSensorManager", "removePlayerFromNodeList() PSOGUID == null");
            return;
        }
        hra hra2 = (hra)this.kIo.get(sFGUID.getNodeID());
        if (hra2 == null) {
            dkh.c(5, "SFPlayerInfoSensorManager", "removePlayerFromNodeList() Can't find the node: " + sFGUID);
            return;
        }
        --hra2.ivj;
    }

    private void mr(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerInfoSensorManager", "removeAIFromNodeList() PSOGUID == null");
            return;
        }
        hra hra2 = (hra)this.kIp.get(sFGUID.getNodeID());
        if (hra2 == null) {
            dkh.c(5, "SFPlayerInfoSensorManager", "removeAIFromNodeList() Can't find the node: " + sFGUID);
            return;
        }
        --hra2.ivj;
    }

    private void ms(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerInfoSensorManager", "removeSpawnFromNodeList() PSOGUID == null");
            return;
        }
        hra hra2 = (hra)this.kIq.get(sFGUID.getNodeID());
        if (hra2 == null) {
            dkh.c(5, "SFPlayerInfoSensorManager", "removeSpawnFromNodeList() Can't find the node: " + sFGUID);
            return;
        }
        --hra2.ivj;
    }

    private void a(bm bm2) {
        if (bm2.cr) {
            assert (bm2.cu != null);
            assert (bm2.ct != null);
            assert (bm2.cs != null);
            assert (bm2.cu.length == bm2.ct.length);
            assert (bm2.cu.length == bm2.cs.length);
            for (int i2 = 0; i2 < bm2.ct.length; ++i2) {
                bmq bmq2 = new bmq();
                bmq2.s(bm2.cu[i2]);
                bmq2.al(bm2.ct[i2]);
                bmq2.setInfo(bm2.cv[i2]);
                bmq2.dt(bm2.cs[i2]);
                bmq2.A(new SFVector3());
                bmq2.setType(bm2.Type);
                this.f(bmq2);
                this.kIk.u(bm2.cu[i2], bm2.cs[i2].getObjectSpaceGUID());
            }
        } else {
            assert (bm2.cs != null);
            for (int i3 = 0; i3 < bm2.cs.length; ++i3) {
                bmq bmq3 = this.mm(bm2.cs[i3]);
                if (bmq3 != null) continue;
            }
        }
    }

    public final guj cfd() {
        return this.kIi;
    }

    public final Map cfe() {
        return this.kIo;
    }

    public final Map cff() {
        return this.kIp;
    }

    public final Map cfg() {
        return this.kIq;
    }

    public final Map cfh() {
        return this.kIr;
    }

    public final Map cfi() {
        return this.kIs;
    }

    public final Map cfj() {
        return this.kIt;
    }

    public final Map cfk() {
        return this.kIu;
    }

    public final Map cfl() {
        return this.kIv;
    }
}

