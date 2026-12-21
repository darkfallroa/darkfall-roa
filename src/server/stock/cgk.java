// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cgk
extends kjn {
    public static final int dDl = 1;
    private static boolean vJ = true;
    private boolean dDm = false;
    private boolean dDn = false;
    private boolean dDo = false;
    private boolean dDp = false;
    private boolean dDq = false;
    private boolean dDr = true;
    private int dDs = 5;
    private cnk dDt = new cnk();
    private boolean dDu;
    private SFVector3 dDv;
    private int dDw = 0;
    private final int dDx = 500;
    private static final SFVector3 dDy = new SFVector3();
    private boolean dDz = false;
    private kza dDA = null;

    public cgk(isd isd2) {
        super(isd2);
        if (hip.bqA() && !hip.fHv) {
            this.dDr = false;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        switch (this.kxp) {
            case STATE_SYNCHRONIZING: 
            case STATE_LOGGED_IN: 
            case STATE_PLAYING: {
                break;
            }
            case STATE_IDLE: {
                if (vJ && hip.fHv) {
                    this.ah(dDy);
                    vJ = false;
                }
                if (this.dDr) {
                    return;
                }
                this.adH();
                this.dDr = true;
                break;
            }
            case STATE_LOGGED_OUT: {
                if (this.dDs == 0) {
                    this.kxr.aLX();
                    this.dDs = -1;
                    break;
                }
                if (this.dDs <= 0) break;
                --this.dDs;
            }
        }
        if (this.dDu) {
            ++this.dDw;
            if (this.dDw == 500) {
                this.adJ();
            }
        }
    }

    private void adH() {
        assert (hip.bqA()) : "Not standalone";
        cyr cyr2 = new cyr(SFPlayerAccessLevelType.ADMIN);
        cyr2.NodeID = 1024;
        cyr2.gP = 666;
        cyr2.M = 666;
        cyr2.gS = ltp.cqN().getUserName();
        cyr2.OO = "";
        ljo ljo2 = (ljo)this.gcl.a(11059, this.GUID, bvd.cVV);
        ljo2.dMP = true;
        ljo2.llP = cyr2;
        this.gcl.d(ljo2);
    }

    public void KI() {
        assert (this.bmf != null);
        assert (this.bmf.acH != null);
        ary ary2 = (ary)this.a(11042, this.GUID, this.bmf.acH);
        this.w(ary2);
    }

    private void adI() {
        this.bmf.lid = 4;
        this.ls(1);
        jep jep2 = (jep)this.gcl.a(11023, this.GUID, bvd.cVV);
        jep2.kH(this.GUID);
        this.gcl.d(jep2);
    }

    private void adJ() {
        assert (this.dDu && this.dDv != null);
        this.fj(hip.idZ);
        this.dDu = false;
        this.dDv = null;
        this.dDw = 0;
    }

    @Override
    protected void a(cwg cwg2) {
        block0 : switch (cwg2.caC()) {
            case 12289: {
                baj baj2 = (baj)cwg2;
                switch (baj2.bsq) {
                    case 1: {
                        if (baj2.iW <= 0) {
                            return;
                        }
                        if (baj2.bsq <= 0) {
                            return;
                        }
                        if (this.dDt.eG(baj2.cC())) {
                            return;
                        }
                        dsi dsi2 = new dsi();
                        dsi2.NP = baj2.cC();
                        dsi2.iW = baj2.iW;
                        this.dDt.a(dsi2);
                        break block0;
                    }
                }
                return;
            }
            case 12290: {
                csd csd2 = (csd)cwg2;
                switch (csd2.bsq) {
                    case 1: {
                        if (csd2.bsq <= 0) {
                            return;
                        }
                        if (!this.dDt.eG(csd2.cC())) {
                            return;
                        }
                        this.dDt.eH(csd2.cC());
                        break block0;
                    }
                }
                return;
            }
            default: {
                super.a(cwg2);
            }
        }
    }

    @Override
    protected final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 16384: {
                this.a((jax)sFMessageBase);
                return;
            }
            case 26624: {
                sFMessageBase.hD(bvd.cXr);
                this.w(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 11040: {
                assert (false);
                break;
            }
            case 11011: {
                this.a((jdo)sFMessageBase);
                break;
            }
            case 3843: {
                this.a((lgw)sFMessageBase);
                break;
            }
            case 11017: {
                this.a((fwh)sFMessageBase);
                break;
            }
            case 11019: {
                assert (false) : "No longer handled";
                break;
            }
            case 11035: {
                this.a((ibs)sFMessageBase);
                break;
            }
            case 11057: {
                this.a((hny)sFMessageBase);
                break;
            }
            case 11024: {
                this.a((wr)sFMessageBase);
                break;
            }
            case 11530: {
                this.a((hfj)sFMessageBase);
                break;
            }
            case 11023: {
                this.adI();
                break;
            }
            case 11041: {
                this.a((gmw)sFMessageBase);
                break;
            }
            case 11037: {
                this.a((eac)sFMessageBase);
                break;
            }
            case 11027: {
                this.a((dfu)sFMessageBase);
                break;
            }
            case 5890: {
                this.a((gvm)sFMessageBase);
                break;
            }
            case 2566: {
                this.adK();
                break;
            }
            case 17946: {
                this.a((has)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fwh fwh2) {
        gry gry2;
        if (fwh2.aEY) {
            assert (fwh2.acH != null);
            assert (fwh2.dD != null);
            gry2 = this.D(fwh2.dD, true);
            if (gry2 != null) {
                dkh.c(5, "SFSystemObjectSpaceClient", "handleCreateSessionResponse() Characterobjectinfo with NotifyObjectGUID=" + fwh2.dD + " already exists.");
                return;
            }
        } else {
            return;
        }
        this.dDA = new kza();
        this.dDA.acH = this.bmf.acH;
        this.dDA.my = this.bmf.my;
        this.dDA.acJ = this.bmf.acJ;
        this.dDA.OB = this.bmf.lif;
        this.dDA.bp = this.bmf.lig;
        this.dDA.hCs = this.bmf.lih;
        this.dDA.aNO = this.bmf.faW;
        this.dDA.eqa = this.bmf.eqa;
        gry2 = new gry();
        gry2.acH = fwh2.acH;
        gry2.dD = fwh2.dD;
        gry2.UG = this.jh(gry2.acH.getOSGUID());
        this.b(gry2);
        cvq cvq2 = (cvq)this.a(11015, this.GUID, gry2.acH);
        cvq2.ecV = false;
        cvq2.dD = this.GUID;
        cvq2.rH = "PlayerMonster";
        cvq2.ecW = hsj.bvJ().getType("r_Goblin Fighter");
        cvq2.ecX = new SFVector3();
        cvq2.ecY = new jei(0.0f, 0.0f, 0.0f);
        cvq2.ecZ = 1.0f;
        cvq2.aKZ = 0.0f;
        this.w(cvq2);
        this.dDz = true;
        this.dDq = false;
    }

    private void a(jax jax2) {
        block0 : switch (jax2.caC()) {
            case 16385: {
                ive ive2 = (ive)jax2;
                switch (ive2.bsq) {
                    case 1: {
                        if (ive2.bsq <= 0) {
                            return;
                        }
                        if (this.dDt.eG(ive2.cC())) {
                            return;
                        }
                        dsi dsi2 = new dsi();
                        dsi2.NP = ive2.cC();
                        this.dDt.a(dsi2);
                        break block0;
                    }
                }
                return;
            }
            case 16386: {
                cyp cyp2 = (cyp)jax2;
                switch (cyp2.bsq) {
                    case 1: {
                        if (cyp2.bsq <= 0) {
                            return;
                        }
                        if (!this.dDt.eG(cyp2.cC())) {
                            return;
                        }
                        this.dDt.eH(cyp2.cC());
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

    private void a(jdo jdo2) {
        this.e(jdo2.ac(), jdo2.cC());
    }

    private void ls(int n2) {
        if (n2 == 1) {
            List list = this.dDt.ahU();
            int n3 = list.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                dsi dsi2 = (dsi)list.get(i2);
                this.e(-1, dsi2.NP);
                dsi2.eCG = this.yx().TickCount;
            }
        }
    }

    private void a(ibs ibs2) {
        Object object;
        if (ibs2.iIT && this.bmf == null) {
            this.kxp = SFSystemObjectSpace$States.STATE_LOGGED_IN;
            this.bmf = new lgb();
            this.bmf.M = ibs2.M;
            this.bmf.my = ibs2.kT;
            this.bmf.acH = ibs2.acH;
            this.bmf.acJ = this.jh(this.bmf.acH.getOSGUID());
            hip.OO = ibs2.OO;
            hip.ikn = ibs2.iIU;
            hip.iko = ibs2.iIV;
            hip.ikp = ibs2.iIW;
            ltp.cqN().oT(ibs2.ehR);
            ltp.cqN().al(ibs2.cV);
            object = new gry();
            ((gry)object).acH = this.bmf.acH;
            ((gry)object).UG = this.bmf.acJ;
            ((gry)object).dD = ((gry)object).acH;
            this.b((gry)object);
        } else if (this.dDz) {
            this.bmf.my = null;
            this.bmf.acH = ibs2.acH;
            this.bmf.acJ = this.jh(this.bmf.acH.getOSGUID());
        } else {
            this.bmf.my = ibs2.kT;
            this.bmf.acH = ibs2.acH;
            this.bmf.acJ = this.jh(this.bmf.acH.getOSGUID());
        }
        assert (this.bmf != null);
        assert (this.bmf.acH != null);
        if (ibs2.hbt == null || ibs2.hbt.trim().equals("")) {
            return;
        }
        if (ibs2.aCl == null) {
            return;
        }
        if (!this.dDo) {
            this.ah(ibs2.aCl);
        }
        if (hip.idZ != null && !hip.idZ.equalsIgnoreCase(ibs2.hbt)) {
            assert (!this.dDu);
            assert (this.dDv == null);
            this.dDu = true;
            this.dDv = ibs2.aCl;
            this.dDw = 0;
        }
        hip.idZ = ibs2.hbt;
        if (!hip.idX) {
            object = (lgw)this.a(3843, this.GUID, this.GUID);
            ((lgw)object).ni(true);
            this.receiveMessage((SFMessageBase)object);
            return;
        }
        this.fj(ibs2.hbt);
        object = (aka)this.gcl.a(2049, this.GUID, bvd.cyr);
        ((aka)object).dZ(268);
        ((aka)object).setPosition(ibs2.aCl);
        ((aka)object).setRotation(new jei());
        this.y((SFMessageBase)object);
    }

    private void a(hny hny2) {
        imv imv2 = (imv)this.a(11058, this.GUID, hny2.cC());
        this.w(imv2);
    }

    private void a(lgw lgw2) {
        assert (this.bmf != null);
        assert (this.bmf.acH != null);
        if (!lgw2.bSv()) {
            this.kxr.aLX();
            return;
        }
        this.ew(this.bmf.acH);
    }

    private void a(dfu dfu2) {
        assert (this.bmf != null);
        switch (dfu2.iE) {
            case 1: {
                this.b(dfu2);
                break;
            }
            case 2: {
                this.c(dfu2);
                break;
            }
            case 4: {
                this.kxr.aLX();
                return;
            }
            default: {
                return;
            }
        }
        this.lM(dfu2.cC());
    }

    private void adK() {
        kzk kzk2 = (kzk)this.a(4623, this.GUID, bvd.cXz);
        kzk2.gQ = this.bmf.lif;
        kzk2.kQW = new SFVector3(0.0f, -1.0f, 0.0f);
        this.adL();
        this.adM();
    }

    private void adL() {
        hvj hvj2 = new hvj();
        hvj2.y(this.getGUID());
        hvj2.i(this.getGUID());
        hvj2.Bb(8);
        this.a(hvj2);
    }

    private void a(has has2) {
        assert (bvd.cZf == null);
        bvd.cZf = has2.cC();
        boolean bl2 = false;
        switch (this.bmf.lid) {
            case 1: 
            case 3: {
                bl2 = true;
            }
        }
        kri kri2 = (kri)this.a(17947, this.GUID, has2.cC());
        kri2.dCw = bl2;
        this.w(kri2);
    }

    private void a(gvm gvm2) {
        this.kxr.aLX();
    }

    private void b(dfu dfu2) {
        assert (!this.dDq);
        assert (dfu2 != null);
        assert (dfu2.aZj > 0);
        assert (dfu2.epV != null);
        assert (dfu2.epW != null);
        assert (dfu2.epX != null);
        assert (dfu2.epY != null);
        assert (dfu2.eqa > 0);
        if (!this.dDz) assert (dfu2.epZ != null);
        gry gry2 = this.D(dfu2.cC(), false);
        if (gry2 == null) {
            this.kxr.aLX();
            return;
        }
        gry2.egU = this.jh(dfu2.epV);
        gry2.bp = this.jh(dfu2.epW);
        gry2.hCs = this.jh(dfu2.epX);
        gry2.aNO = this.jh(dfu2.epY);
        gry2.eqa = dfu2.eqa;
        gry2.hCt = false;
        gry2.hCu = false;
        gry2.eai = false;
        gry2.hCv = false;
        gry2.hCw = false;
        gry2.hCx = false;
        gry2.hCy = false;
        gry2.hCz = false;
        gry2.hCA = 0;
        this.bmf.ecW = dfu2.aZj;
        this.bmf.lie = dfu2.epV;
        this.bmf.epW = dfu2.epW;
        this.bmf.lif = gry2.egU;
        this.bmf.lig = gry2.bp;
        this.bmf.lih = gry2.hCs;
        this.bmf.faW = gry2.aNO;
        this.bmf.eqa = gry2.eqa;
        if (!this.dDz) {
            this.bmf.lii = this.jh(dfu2.epZ);
        }
        this.dDm = true;
        this.dDp = false;
        this.dDn = false;
        gwt gwt2 = new gwt();
        gwt2.xU(dfu2.aZj);
    }

    private void c(dfu dfu2) {
        assert (this.dDq);
        assert (this.dDn);
        assert (this.bmf != null);
        assert (this.bmf.acH != null);
        assert (dfu2 != null);
        assert (dfu2.epW != null);
        gry gry2 = new gry();
        gry2.acH = this.bmf.acH;
        gry2.UG = this.bmf.acJ;
        gry2.dD = gry2.acH;
        gry2.egU = this.bmf.lif;
        gry2.bp = this.jh(dfu2.epW);
        gry2.hCs = this.bmf.lih;
        gry2.aNO = this.bmf.faW;
        gry2.eqa = dfu2.eqa;
        gry2.hCt = false;
        gry2.hCu = false;
        gry2.eai = false;
        gry2.hCv = false;
        gry2.hCw = false;
        gry2.hCx = false;
        gry2.hCz = false;
        gry2.hCA = 0;
        this.b(gry2);
        this.bmf.epW = dfu2.epW;
        this.bmf.lig = gry2.bp;
        this.bmf.lie = dfu2.epV;
        this.dDm = true;
        this.dDp = false;
    }

    private void a(eac eac2) {
        assert (this.bmf != null);
        assert (this.bmf.acH != null);
        this.bmf.lid = 2;
        this.ls(1);
        switch (eac2.faw) {
            case 1: {
                this.dCK.bPZ();
                break;
            }
            case 2: {
                if (this.dDz) {
                    this.bmf.acH = this.dDA.acH;
                    this.bmf.my = this.dDA.my;
                    this.bmf.acJ = this.dDA.acJ;
                    this.bmf.lif = this.dDA.OB;
                    this.bmf.lig = this.dDA.bp;
                    this.bmf.lih = this.dDA.hCs;
                    this.bmf.faW = this.dDA.aNO;
                    this.bmf.eqa = this.dDA.eqa;
                    this.dDz = false;
                    this.dDA = null;
                }
                this.dCK.bQa();
                break;
            }
            case 3: {
                this.dCK.bQa();
                break;
            }
            default: {
                return;
            }
        }
        if (bvd.cZg != null) {
            this.j(bvd.cZg, false);
        }
        if (bvd.cZf != null) {
            this.j(bvd.cZf, false);
        }
        if (hip.ika) {
            this.j(bvd.cXG, false);
        }
        this.cbY();
    }

    private void a(gmw gmw2) {
        assert (this.bmf != null);
        assert (this.bmf.acH != null);
        if (gmw2.huh <= 0.0) {
            return;
        }
        if (gmw2.hui <= 0.0) {
            return;
        }
        this.dCK.h(gmw2.huh, gmw2.hui);
    }

    private void a(wr wr2) {
        this.kxp = wr2.oO() ? SFSystemObjectSpace$States.STATE_LOGGED_OUT : SFSystemObjectSpace$States.STATE_LOGGED_IN;
        this.dDs = 5;
    }

    private void ah(SFVector3 sFVector3) {
        assert (!this.dDo);
        assert (sFVector3 != null);
        gqz gqz2 = this.alm();
        gqz2.setGUID(bvd.cyr);
        gqz2.setPosition(new SFVector3(sFVector3));
        gqz2.setRotation(new jei());
        this.a(gqz2);
        ezy ezy2 = this.cbW();
        ezy2.setGUID(bvd.cWZ);
        ezy2.setPosition(new SFVector3(sFVector3));
        ezy2.setRotation(gqz2.getRotation());
        this.a(ezy2);
        this.dDo = true;
    }

    @Override
    protected void a(gry gry2) {
        assert (gry2 != null);
        if (!gry2.UG.equals(this.bmf.acJ)) {
            dkh.c(5, "SFSystemObjectSpaceClient", "notifyCharacterAssembled() FIXME FOR TESTING. Notify Lars Erik...");
            assert (false);
            return;
        }
        assert (this.dDm);
        assert (!this.dDp);
        fxn fxn2 = (fxn)this.gcl.br(this.bmf.faW);
        assert (fxn2 != null);
        this.bmf.faY = fxn2.ccW().ape().getGUID();
        assert (this.bmf.faY != null);
        this.bmf.faX = fxn2.ccW().apg().getGUID();
        assert (this.bmf.faX != null);
        guv guv2 = this.gcl.bx(gry2.UG);
        dll dll2 = (dll)guv2.br(gry2.egU);
        assert (dll2 != null);
        this.kxs.a(dll2);
        hsj.ixU.hRJ = dll2;
        if (!this.dDq) {
            float f2;
            assert (!this.dDn);
            if (dll2.eS() && dll2.bu().Jq() != SFMeshObjectConstants$MeshTypes.MESH_FOR_LOCAL_CREATURE) {
                dkh.c(5, "SFSystemObjectSpaceClient", "notifyCharacterAssembled() MeshObject has wrong meshtype: " + (Object)((Object)dll2.bu().Jq()));
                dkh.c(5, "SFSystemObjectSpaceClient", "notifyCharacterAssembled() " + dll2.bu());
                assert (false);
            }
            guv2.a((arh)((Object)this.br(bvd.cXa)));
            if (!this.dDz) {
                f2 = dll2.aty().bWL();
                assert (f2 > 0.0f);
                this.hBz.dd(new SFVector3(0.0f, f2, 0.0f));
            }
            f2 = dll2.aty().bWM();
            assert (f2 > 0.0f);
            this.hBz.de(new SFVector3(0.0f, f2, 0.0f));
            this.hBz.dc(new SFVector3(0.0f, f2, 0.0f));
            if (this.dDz) {
                this.dCK.c(dll2);
            } else {
                this.dCK.bPY();
                this.dCK.b(dll2);
            }
            this.bmf.lid = 1;
            this.hBz.Fm(this.bmf.ecW);
            this.ls(1);
            hiv hiv2 = (hiv)this.br(bvd.cWV);
            assert (hiv2 != null);
            if (this.dDz) {
                hiv2.iV(this.bmf.lif);
                hiv2.iZ(this.bmf.lig);
            } else {
                hiv2.ar(this.bmf.lif);
                hiv2.setDeltaPos(this.hBz.cqS());
                hiv2.v(this.bmf.lig);
            }
            this.dDq = true;
            this.dDn = true;
        } else {
            assert (this.dDn);
            float f3 = dll2.aty().bWM();
            assert (f3 > 0.0f);
            this.hBz.de(new SFVector3(0.0f, f3, 0.0f));
            this.hBz.dc(new SFVector3(0.0f, f3, 0.0f));
            this.dCK.c(dll2);
            this.bmf.lid = 3;
            this.ls(1);
            hiv hiv3 = (hiv)this.io(bvd.cWV);
            hiv3.iZ(this.bmf.lig);
        }
        this.adN();
        this.dDm = false;
        this.dDp = true;
        this.hBR.id(gry2.egU);
        if (bvd.cZg != null) {
            this.j(bvd.cZg, true);
        }
        if (bvd.cZf != null) {
            this.j(bvd.cZf, true);
        }
        if (hip.ika) {
            this.j(bvd.cXE, true);
        }
    }

    private void adM() {
        ebo ebo2 = (ebo)this.a(11072, this.GUID, bvd.cVW);
        ebo2.fdC = false;
        this.w(ebo2);
    }

    private void ev(SFGUID sFGUID) {
        lzl lzl2 = (lzl)this.a(2321, this.GUID, sFGUID);
        lzl2.my = this.bmf.my;
        lzl2.OB = this.bmf.lif;
        lzl2.Ix = this.bmf.lie;
        this.w(lzl2);
    }

    private void adN() {
        this.ev(bvd.cYl);
        this.ev(bvd.cYm);
        this.ev(bvd.cXX);
        this.ev(bvd.cYn);
        this.ev(bvd.cYo);
        this.ev(bvd.cXZ);
        this.ev(bvd.cXS);
        this.ev(bvd.cYp);
        this.ev(bvd.cYq);
        this.ev(bvd.cXT);
        this.ev(bvd.cYe);
        this.ev(bvd.cYa);
    }

    private void e(int n2, SFGUID sFGUID) {
        if (sFGUID.equals(bvd.cXH) && (this.bmf == null || this.bmf.lid == 0)) {
            return;
        }
        bqw bqw2 = (bqw)this.a(11012, this.GUID, sFGUID);
        bqw2.bu = n2;
        bqw2.bmf = this.bmf;
        this.d(bqw2);
    }

    private void j(SFGUID sFGUID, boolean bl2) {
        assert (sFGUID != null);
        cxh cxh2 = (cxh)this.a(2574, this.GUID, sFGUID);
        cxh2.dCw = bl2;
        this.w(cxh2);
    }

    private void fj(String string) {
        hao hao2 = (hao)this.a(3842, this.GUID, bvd.cZo);
        hao2.yz(1);
        hao2.kd(string);
        hao2.W(true);
        this.w(hao2);
    }

    private void ew(SFGUID sFGUID) {
        fxc fxc2 = (fxc)this.a(11036, this.GUID, sFGUID);
        this.w(fxc2);
    }

    public void et(boolean bl2) {
        assert (hip.bqA()) : "Only allowed on standalone.";
        this.dDr = bl2;
    }
}

