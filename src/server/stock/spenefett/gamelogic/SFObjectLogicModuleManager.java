// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic;

import java.util.ArrayList;
import java.util.List;
import spenefett.executioncontrol.SFExecutionStub;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFObjectLogicModuleManager
extends iex {
    protected bod iok = null;
    protected int kPQ = -1;
    protected SFObjectSpaceManager gcl = null;
    protected SFObjectSpaceManager kPR = null;
    protected SFObjectSpaceManager kPS = null;
    private isd kPT;
    protected SFGameTime StartTime;
    protected kml gWY = null;
    private boolean vJ = true;
    private int kPU = 0;
    private final int kPV = 300;
    private double kPW = 0.0;
    private boolean kPX = true;
    private final int kPY = 20;
    private int kPZ = 0;

    public SFObjectLogicModuleManager(isd isd2) {
        this.kPT = isd2;
    }

    public SFObjectLogicModuleManager() {
    }

    @Override
    public void a(List list, int n2) {
        assert (this.StartTime != null) : "StartTime must have been set!";
        if (n2 == 1) {
            this.H(list);
        }
    }

    @Override
    public void cleanUp() {
        if (hip.iet && this.gWY != null) {
            this.gWY.stopListening();
        }
        if (this.gcl != null) {
            this.gcl.yy();
        }
        if (this.kPR != null) {
            this.kPR.yy();
        }
        if (this.kPS != null) {
            this.kPS.yy();
        }
    }

    @Override
    public int c(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        if (this.gcl != null) {
            this.gcl.b(sFModuleBase$ModuleStates);
        }
        if (this.kPR != null) {
            this.kPR.b(sFModuleBase$ModuleStates);
        }
        if (this.kPS != null) {
            this.kPS.b(sFModuleBase$ModuleStates);
        }
        return super.c(sFModuleBase$ModuleStates);
    }

    @Override
    public boolean a(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        boolean bl2 = true;
        if (this.gcl != null && !this.gcl.a(sFModuleBase$ModuleStates)) {
            bl2 = false;
        }
        if (this.kPR != null && !this.kPR.a(sFModuleBase$ModuleStates)) {
            bl2 = false;
        }
        if (this.kPS != null && !this.kPS.a(sFModuleBase$ModuleStates)) {
            bl2 = false;
        }
        if (!bl2 && sFModuleBase$ModuleStates == SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) {
            ++this.kPZ;
            if (this.kPZ >= 20) {
                return true;
            }
        }
        if (bl2) {
            this.kPW = 0.0;
        } else if (this.gcl.yx().TotalTime - this.kPW > 5.0) {
            this.kPW = this.gcl.yx().TotalTime;
        }
        return bl2;
    }

    @Override
    public void n(SFGameTime sFGameTime) {
        if (SFExecutionStub.getNativeControllerState() < 4) {
            return;
        }
        if (this.kPX) {
            this.a(this.kPT);
            this.kPX = false;
        }
        this.gcl.doTick(sFGameTime);
        if (this.vJ) {
            ++this.kPU;
            if (this.kPU > 300) {
                if (hip.ied) {
                    dur dur2 = new dur();
                    dur2.oX(1);
                    dur2.oY(hip.idk);
                    dur2.oZ(hip.idl);
                    dur2.y(SFGUID.DUMMY_GUID);
                    dur2.i(SFGUID.DUMMY_GUID);
                }
                this.vJ = false;
            }
        }
        if (hip.bqA() && hip.ief) {
            if (hip.ieh) {
                this.kPR.doTick(sFGameTime);
            }
            if (hip.ieg) {
                this.kPS.doTick(sFGameTime);
            }
        }
        if (hip.iet && this.gWY != null) {
            this.gWY.ccM();
        }
    }

    @Override
    protected void Me() {
        this.iNC = new jcb();
        this.iNC.setVersion(0, 1);
        this.iNC.setName(this.getClass().getName());
        this.iNC.EM(5);
        this.iNC.setLevel(0);
        bzy bzy2 = new bzy();
        bzy2.kA(3);
        bzy2.kB(1);
        bzy2.eW(jtq.jQt);
        hhc hhc2 = new hhc(0, 1);
        bzy2.a(hhc2);
        bzy2.setDirection(2);
        this.iNC.a(1, bzy2);
        if ((hip.bqz() || hip.bqA() || hip.ieO == 3) && hip.ikb) {
            bzy2 = new bzy();
            bzy2.kA(3);
            bzy2.kB(1);
            bzy2.eW(jtq.jQx);
            hhc2 = new hhc(0, 1);
            bzy2.a(hhc2);
            bzy2.setDirection(2);
            this.iNC.a(1, bzy2);
        }
        this.alk();
    }

    protected void alk() {
        this.iNC.bK(1, 14);
        this.iNC.bK(1, 7);
        this.iNC.bK(1, 12);
        this.iNC.bK(1, 21);
        this.iNC.bK(1, 34);
        this.iNC.bK(1, 22);
        this.iNC.bK(1, 27);
        this.iNC.bK(1, 30);
        this.iNC.bK(1, 117);
        this.iNC.bK(1, 118);
        this.iNC.bK(1, 217);
        this.iNC.bK(1, 219);
        this.iNC.bK(1, 38);
        this.iNC.bK(1, 39);
        this.iNC.bK(1, 50);
        this.iNC.bK(1, 51);
        this.iNC.bK(1, 129);
        this.iNC.bK(1, 224);
        this.iNC.bK(1, 225);
        this.iNC.bK(1, 116);
        this.iNC.bK(1, 216);
        this.iNC.bK(1, 123);
        this.iNC.bK(1, 218);
        this.iNC.bK(1, 125);
        this.iNC.bK(1, 220);
    }

    protected void H(List list) {
        this.iND.addAll(list);
        this.iNC.setLevel(1);
        this.iNB = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
        if (hip.bqA() && hip.ief) {
            lvf lvf2;
            lvf lvf3 = new lvf(true, 3);
            jej.gcl = lvf3;
            lvf3.a(this);
            lvf3.k(this.StartTime);
            lvf3.ej(0);
            this.gcl = lvf3;
            ArrayList arrayList = kvs.Il(2);
            if (hip.ieh) {
                lvf2 = new lvf(false, 1024);
                jej.gcl = lvf2;
                lvf2.a(lvf3);
                lvf2.a(this);
                lvf2.k(this.StartTime);
                lvf2.ej(1);
                this.kPR = lvf2;
                arrayList.add(lvf2);
            }
            if (hip.ieg) {
                lvf2 = new lvf(false, 7000);
                lvf2.a(lvf3);
                lvf2.a(this);
                lvf2.k(this.StartTime);
                lvf2.ej(1);
                this.kPS = lvf2;
                arrayList.add(lvf2);
                if (!hip.ieh) {
                    this.kPR = this.kPS;
                }
            }
            lvf3.a(arrayList.toArray(new lvf[arrayList.size()]));
            if (hip.iet) {
                int n2 = 1;
                this.gWY = new kml(31000, n2, this.gcl);
                this.gWY.start();
            }
        } else {
            jej.gcl = this.gcl = new SFObjectSpaceManager();
            this.gcl.a(this);
            this.gcl.k(this.StartTime);
            this.gcl.ej(0);
            this.kPR = this.gcl;
            if (hip.bqA() && hip.iet) {
                int n3 = 1;
                this.gWY = new kml(31000, n3, this.gcl);
                this.gWY.start();
            }
        }
    }

    private void a(isd isd2) {
        esw esw2;
        if (hip.bqA() && hip.ief) {
            this.b(this.gcl);
            if (hip.ieh) {
                this.b(this.kPR, isd2);
            }
            if (hip.ieg) {
                this.a(this.kPS, isd2);
            }
        } else if (hip.bqy()) {
            this.a(this.kPR, isd2);
        } else if (hip.bqz()) {
            this.b(this.kPR, isd2);
        } else if (hip.bqD()) {
            this.b(this.gcl);
        } else if (hip.bqA()) {
            this.b(this.kPR, isd2);
            this.b(this.gcl);
        }
        if (bvd.cUY != null && bvd.cUY.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cUY);
            esw2 = new jio();
            esw2.setGUID(bvd.cZm);
            this.gcl.a(esw2);
        }
        if (bvd.cVe != null && bvd.cVe.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVe);
            esw2 = new izz();
            esw2.setGUID(bvd.cWn);
            this.gcl.a(esw2);
            cjm cjm2 = new cjm();
            cjm2.setGUID(bvd.cWo);
            this.gcl.a(cjm2);
            hwj hwj2 = new hwj();
            hwj2.setGUID(bvd.cWp);
            this.gcl.a(hwj2);
        }
        if (bvd.cVf != null && bvd.cVf.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVf);
            esw2 = new bmb();
            esw2.setGUID(bvd.cWq);
            this.gcl.a(esw2);
        }
        if (bvd.cVg != null && bvd.cVg.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVg);
            esw2 = new itf();
            esw2.setGUID(bvd.cWr);
            this.gcl.a(esw2);
        }
        if (bvd.cVb != null && bvd.cVb.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVb);
            esw2 = new fin();
            esw2.setGUID(bvd.cZp);
            this.gcl.a(esw2);
        }
        if (bvd.cUZ != null && bvd.cUZ.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cUZ);
            esw2 = new gew();
            esw2.setGUID(bvd.cZn);
            this.gcl.a(esw2);
        }
        if (bvd.cVl != null && bvd.cVl.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVl);
            esw2 = new cyz();
            esw2.setGUID(bvd.cZr);
            this.gcl.a(esw2);
        }
        if (bvd.cVM != null && bvd.cVM.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVM);
            esw2 = new gyc();
            esw2.setGUID(bvd.cZt);
            this.gcl.a(esw2);
        }
        if (bvd.cVN != null && bvd.cVN.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVN);
            esw2 = new jdh();
            esw2.setGUID(bvd.cZu);
            this.gcl.a(esw2);
        }
        if (bvd.cVP != null && bvd.cVP.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVP);
            esw2 = new grl();
            esw2.setGUID(bvd.cWU);
            this.gcl.a(esw2);
        }
        if (bvd.cVx != null && bvd.cVx.getNodeID() == lp.hR().getNodeID()) {
            this.gcl.bs(bvd.cVx);
            esw2 = new jrx();
            esw2.setGUID(bvd.cZs);
            this.gcl.a(esw2);
        }
    }

    private SFGUID w(int n2, SFGUID sFGUID) {
        if (hip.bqA()) {
            return bvd.i(sFGUID, n2);
        }
        return sFGUID;
    }

    private void a(SFObjectSpaceManager sFObjectSpaceManager, isd isd2) {
        kof kof2;
        kof kof3;
        sFObjectSpaceManager.bs(bvd.cVt);
        int n2 = 1;
        sFObjectSpaceManager.ej(n2);
        int n3 = lp.hR().getNodeID();
        if (hip.bqA()) {
            n3 = 7000;
        }
        bvd.cUN = this.w(n3, bvd.cUM);
        ipe ipe2 = new ipe(isd2);
        ipe2.setGUID(this.w(n3, bvd.cUN));
        ipe2.setActive(true);
        sFObjectSpaceManager.a(ipe2);
        hko hko2 = new hko();
        hko2.setGUID(this.w(n3, bvd.cXd));
        ipe2.a((kof)hko2);
        ipe2.a(hko2);
        if (!hip.ieh) {
            kof3 = new jhk();
            kof3.setGUID(bvd.cWW);
            ipe2.a(kof3);
            ipe2.a((jhk)kof3);
        }
        sFObjectSpaceManager.bs(this.w(n3, bvd.cUV));
        kof3 = new guv();
        kof3.setGUID(this.w(n3, bvd.cUT));
        ((guv)kof3).xF(7);
        sFObjectSpaceManager.a((guv)kof3);
        dpb dpb2 = new dpb();
        dpb2.setGUID(this.w(n3, bvd.cZb));
        sFObjectSpaceManager.a(dpb2);
        der der2 = new der();
        der2.setGUID(this.w(n3, bvd.cXz));
        sFObjectSpaceManager.a(der2);
        cgq cgq2 = new cgq();
        cgq2.setGUID(((guv)kof3).DT());
        sFObjectSpaceManager.a(cgq2);
        if (hip.idX) {
            kof2 = new guv();
            kof2.setGUID(this.w(n3, bvd.cVa));
            ((guv)kof2).xF(2);
            sFObjectSpaceManager.a((guv)kof2);
        }
        kof2 = new ajt();
        kof2.setGUID(bvd.aDx);
        ((ajt)kof2).xU();
        sFObjectSpaceManager.a(kof2);
    }

    private void b(SFObjectSpaceManager sFObjectSpaceManager, isd isd2) {
        esw esw2;
        esw esw3;
        Object object;
        int n2 = 1;
        sFObjectSpaceManager.ej(n2);
        cgk cgk2 = new cgk(isd2);
        cgk2.setGUID(bvd.cUM);
        cgk2.setActive(true);
        sFObjectSpaceManager.a(cgk2);
        sFObjectSpaceManager.bs(bvd.cVt);
        sFObjectSpaceManager.bs(bvd.cVB);
        jhk jhk2 = new jhk();
        jhk2.setGUID(bvd.cWW);
        cgk2.a((kof)jhk2);
        evj evj2 = new evj();
        evj2.setGUID(bvd.cXa);
        cgk2.a(evj2);
        gri gri2 = new gri();
        gri2.setGUID(bvd.cXe);
        cgk2.a((kof)gri2);
        jkf jkf2 = new jkf();
        jkf2.setGUID(bvd.cXf);
        sFObjectSpaceManager.a(jkf2);
        lle lle2 = new lle();
        lle2.setGUID(bvd.cXg);
        sFObjectSpaceManager.a(lle2);
        hko hko2 = new hko();
        hko2.setGUID(bvd.cXd);
        cgk2.a((kof)hko2);
        hiv hiv2 = new hiv(jhk2);
        hiv2.setGUID(bvd.cWV);
        cgk2.a(hiv2);
        jje jje2 = new jje();
        jje2.setGUID(bvd.aDx);
        cgk2.a(jje2);
        jsz jsz2 = new jsz();
        jsz2.setGUID(bvd.cXh);
        cgk2.a((kof)jsz2);
        axf axf2 = new axf();
        axf2.setGUID(bvd.cXi);
        cgk2.a((kof)axf2);
        fsh fsh2 = new fsh();
        fsh2.setGUID(bvd.cXj);
        cgk2.a((kof)fsh2);
        kxd kxd2 = new kxd();
        kxd2.setGUID(bvd.cXq);
        cgk2.a(kxd2);
        hw hw2 = new hw(null);
        hw2.setGUID(cgk2.DT());
        cgk2.a(hw2);
        fud fud2 = new fud();
        fud2.setGUID(bvd.cXk);
        cgk2.a((kof)fud2);
        bxl bxl2 = new bxl();
        bxl2.setGUID(bvd.cXn);
        cgk2.a(bxl2);
        fxx fxx2 = new fxx();
        fxx2.setGUID(bvd.cXo);
        cgk2.a(fxx2);
        ibg ibg2 = new ibg();
        ibg2.setGUID(bvd.cXp);
        cgk2.a(ibg2);
        ak ak2 = new ak();
        ak2.setGUID(bvd.cXr);
        cgk2.a(ak2);
        cgk2.a(jhk2);
        cgk2.a(jsz2);
        cgk2.a(axf2);
        cgk2.a(gri2);
        cgk2.a(lle2);
        cgk2.a(hko2);
        cgk2.a(fsh2);
        jhk2.a(hiv2);
        jje2.a(hiv2);
        lle2.a(jkf2);
        lle2.a(hko2);
        lle2.a(kxd2);
        hko2.a(lle2);
        hko2.a(hiv2);
        hko2.a(jkf2);
        if (hip.bqz()) {
            object = bvd.i(bvd.cUL, bvd.cXH.getNodeID());
            sFObjectSpaceManager.bs((SFGUID)object);
            esw3 = new jii();
            esw3.setGUID(bvd.cXv);
            sFObjectSpaceManager.a(esw3);
            esw2 = new gtp();
            esw2.setGUID(bvd.cXb);
            cgk2.a(esw2);
        }
        sFObjectSpaceManager.bs(bvd.cVy);
        object = new jhz();
        ((kof)object).setGUID(bvd.cYz);
        sFObjectSpaceManager.a((kof)object);
        esw3 = new bsw();
        esw3.setGUID(bvd.cYA);
        sFObjectSpaceManager.a(esw3);
        esw2 = new boz();
        esw2.setGUID(bvd.cYB);
        sFObjectSpaceManager.a(esw2);
        glh glh2 = new glh();
        glh2.setGUID(bvd.cYD);
        sFObjectSpaceManager.a(glh2);
        kqh kqh2 = new kqh();
        kqh2.setGUID(bvd.cYE);
        sFObjectSpaceManager.a(kqh2);
        idl idl2 = new idl();
        idl2.setGUID(bvd.cYF);
        sFObjectSpaceManager.a(idl2);
        dtn dtn2 = new dtn();
        dtn2.setGUID(bvd.cYG);
        sFObjectSpaceManager.a(dtn2);
        hkx hkx2 = new hkx();
        hkx2.setGUID(bvd.cYH);
        sFObjectSpaceManager.a(hkx2);
        sFObjectSpaceManager.bs(bvd.cVQ);
        ul ul2 = new ul();
        ul2.setGUID(bvd.cYC);
        sFObjectSpaceManager.a(ul2);
        sFObjectSpaceManager.bs(bvd.cUV);
        kof kof2 = new jmd();
        kof2.setGUID(bvd.cXN);
        sFObjectSpaceManager.a(kof2);
        kof2 = new ddz();
        kof2.setGUID(bvd.cXO);
        sFObjectSpaceManager.a(kof2);
        kof2 = new iwg();
        kof2.setGUID(bvd.cXP);
        sFObjectSpaceManager.a(kof2);
        kof2 = new kgk();
        kof2.setGUID(bvd.cXQ);
        sFObjectSpaceManager.a(kof2);
        kof2 = new kzq();
        kof2.setGUID(bvd.cXR);
        sFObjectSpaceManager.a(kof2);
        kof2 = new akg();
        kof2.setGUID(bvd.cXS);
        sFObjectSpaceManager.a(kof2);
        kof2 = new gpu();
        kof2.setGUID(bvd.cXU);
        sFObjectSpaceManager.a(kof2);
        if (!hip.bqA()) {
            if (hip.bqz()) {
                // empty if block
            }
        } else {
            kof2 = new kjp();
            kof2.setGUID(bvd.cYt);
            sFObjectSpaceManager.a(kof2);
        }
        kof2 = new ccd();
        kof2.setGUID(bvd.cXT);
        sFObjectSpaceManager.a(kof2);
        kof2 = new eqy();
        kof2.setGUID(bvd.cXX);
        sFObjectSpaceManager.a(kof2);
        kof2 = new kla();
        kof2.setGUID(bvd.cXY);
        sFObjectSpaceManager.a(kof2);
        kof2 = new lod();
        kof2.setGUID(bvd.cXZ);
        sFObjectSpaceManager.a(kof2);
        kof2 = new jhl();
        kof2.setGUID(bvd.cYa);
        sFObjectSpaceManager.a(kof2);
        kof2 = new lka();
        kof2.setGUID(bvd.cYb);
        sFObjectSpaceManager.a(kof2);
        kof2 = new hxw();
        kof2.setGUID(bvd.cYu);
        sFObjectSpaceManager.a(kof2);
        kof2 = new fwx();
        kof2.setGUID(bvd.cYc);
        sFObjectSpaceManager.a(kof2);
        kof2 = new jdd();
        kof2.setGUID(bvd.cYd);
        sFObjectSpaceManager.a(kof2);
        kof2 = new oa();
        kof2.setGUID(bvd.cYe);
        sFObjectSpaceManager.a(kof2);
        kof2 = new cio();
        kof2.setGUID(bvd.cYf);
        sFObjectSpaceManager.a(kof2);
        kof2 = new fxm();
        kof2.setGUID(bvd.cYg);
        sFObjectSpaceManager.a(kof2);
        kof2 = new czl();
        kof2.setGUID(bvd.cYh);
        sFObjectSpaceManager.a(kof2);
        kof2 = new knf();
        kof2.setGUID(bvd.cYi);
        sFObjectSpaceManager.a(kof2);
        kof2 = new gjm();
        kof2.setGUID(bvd.cYj);
        sFObjectSpaceManager.a(kof2);
        kof2 = new feh();
        kof2.setGUID(bvd.cYk);
        sFObjectSpaceManager.a(kof2);
        kof2 = new kq();
        kof2.setGUID(bvd.cYl);
        sFObjectSpaceManager.a(kof2);
        kof2 = new cnr();
        kof2.setGUID(bvd.cYm);
        sFObjectSpaceManager.a(kof2);
        kof2 = new hba();
        kof2.setGUID(bvd.cYn);
        sFObjectSpaceManager.a(kof2);
        kof2 = new dra();
        kof2.setGUID(bvd.cYo);
        sFObjectSpaceManager.a(kof2);
        kof2 = new hlg();
        kof2.setGUID(bvd.cYp);
        sFObjectSpaceManager.a(kof2);
        kof2 = new dhh();
        kof2.setGUID(bvd.cYq);
        sFObjectSpaceManager.a(kof2);
        kof2 = new cbh();
        kof2.setGUID(bvd.cYr);
        sFObjectSpaceManager.a(kof2);
        kof2 = new qc();
        kof2.setGUID(bvd.cYs);
        sFObjectSpaceManager.a(kof2);
        kof2 = new fnk();
        kof2.setGUID(bvd.cYv);
        sFObjectSpaceManager.a(kof2);
        kof2 = new cpc();
        kof2.setGUID(bvd.cYw);
        sFObjectSpaceManager.a(kof2);
        kof2 = new lfz();
        kof2.setGUID(bvd.cYx);
        sFObjectSpaceManager.a(kof2);
        kof2 = new edz();
        kof2.setGUID(bvd.cYy);
        sFObjectSpaceManager.a(kof2);
        kof2 = new guv();
        ((guv)kof2).xF(7);
        kof2.setGUID(bvd.cUT);
        sFObjectSpaceManager.a((guv)kof2);
        dpb dpb2 = new dpb();
        dpb2.setGUID(bvd.cZb);
        sFObjectSpaceManager.a(dpb2);
        cgq cgq2 = new cgq();
        cgq2.setGUID(((guv)kof2).DT());
        sFObjectSpaceManager.a(cgq2);
        der der2 = new der();
        der2.setGUID(bvd.cXz);
        sFObjectSpaceManager.a(der2);
        guv guv2 = new guv();
        guv2.setObjectType(2);
        guv2.setGUID(bvd.cUR);
        sFObjectSpaceManager.a(guv2);
        kof kof3 = new inf();
        kof3.setGUID(bvd.cYI);
        sFObjectSpaceManager.a(kof3);
        if (hip.idX) {
            guv2 = new guv();
            guv2.setGUID(bvd.cVa);
            guv2.xF(2);
            sFObjectSpaceManager.a(guv2);
        }
        if (hip.fHv) {
            guv2 = new guv();
            guv2.setGUID(bvd.cVc);
            guv2.xF(2);
            sFObjectSpaceManager.a(guv2);
            kof3 = new ewh();
            kof3.setGUID(bvd.cZq);
            sFObjectSpaceManager.a(kof3);
        }
        guv2 = new guv();
        guv2.setGUID(bvd.j(bvd.cVh, bvd.cUM.getNodeID()));
        guv2.xF(10);
        sFObjectSpaceManager.a(guv2);
        kof3 = new guv();
        kof3.setGUID(bvd.j(bvd.cVi, bvd.cUM.getNodeID()));
        ((guv)kof3).xF(11);
        sFObjectSpaceManager.a((guv)kof3);
        ltl ltl2 = new ltl();
        cgk2.a(ltl2);
        if (hip.ika) {
            guv guv3 = new guv();
            guv3.setGUID(bvd.cXD);
            sFObjectSpaceManager.a(guv3);
            gzu gzu2 = new gzu();
            gzu2.setGUID(bvd.cXE);
            guv3.a(gzu2);
        }
    }

    private void b(SFObjectSpaceManager sFObjectSpaceManager) {
        kof kof2;
        esw esw2;
        esw esw3;
        Object object;
        esw esw4;
        esw esw5;
        kof kof3;
        esw esw6;
        esw esw7;
        esw esw8;
        sFObjectSpaceManager.bs(bvd.cUK);
        if (hip.ieq) {
            esw8 = new fdn();
            esw8.setGUID(bvd.cWk);
            this.gcl.a(esw8);
            esw7 = new ewj();
            esw7.setGUID(bvd.cWf);
            sFObjectSpaceManager.a(esw7);
            esw6 = new fpl();
            esw6.setGUID(bvd.cWd);
            sFObjectSpaceManager.a(esw6);
            kof3 = new clp();
            kof3.setGUID(bvd.cWh);
            sFObjectSpaceManager.a(kof3);
            esw5 = new ccs();
            esw5.setGUID(bvd.cWb);
            sFObjectSpaceManager.a(esw5);
            sFObjectSpaceManager.bs(bvd.cVw);
            esw4 = new hot();
            esw4.setGUID(bvd.cXA);
            sFObjectSpaceManager.a(esw4);
            object = new cnl();
            ((kof)object).setGUID(bvd.cZv);
            this.gcl.a((kof)object);
        } else if (hip.bqB() || hip.bqA()) {
            esw8 = new euz();
            esw8.setGUID(bvd.cVV);
            esw7 = new fgv();
            esw7.setGUID(bvd.cVX);
            ((fgv)esw7).a((euz)esw8);
            ((fgv)esw7).a(sFObjectSpaceManager);
            esw6 = new kez();
            esw6.setGUID(bvd.cVY);
            kof3 = new jnw();
            kof3.setGUID(bvd.cVZ);
            esw5 = new brg();
            esw5.setGUID(bvd.cWg);
            esw4 = new beq();
            esw4.setGUID(bvd.cWe);
            ((euz)esw8).a((fgv)esw7);
            ((euz)esw8).a((jnw)kof3);
            ((kez)esw6).a((jnw)kof3);
            ((jnw)kof3).a((kez)esw6);
            object = new gzb();
            esw3 = new ird();
            esw3.setGUID(bvd.cWj);
            int n2 = 7;
            sFObjectSpaceManager.ej(n2);
            sFObjectSpaceManager.a((gzb)object);
            sFObjectSpaceManager.a((kez)esw6);
            sFObjectSpaceManager.a(esw8);
            sFObjectSpaceManager.a(esw6);
            sFObjectSpaceManager.a(esw7);
            sFObjectSpaceManager.a(kof3);
            sFObjectSpaceManager.a(esw5);
            sFObjectSpaceManager.a(esw4);
            sFObjectSpaceManager.a(esw3);
            esw2 = new jwk();
            esw2.setGUID(bvd.cEh);
            sFObjectSpaceManager.a(esw2);
        }
        if (hip.bqA()) {
            esw8 = new ccs();
            esw8.setGUID(bvd.cWb);
            sFObjectSpaceManager.a(esw8);
        }
        sFObjectSpaceManager.bs(bvd.cUL);
        esw8 = new jii();
        esw8.setGUID(bvd.cXv);
        sFObjectSpaceManager.a(esw8);
        esw7 = new gwa();
        esw7.setGUID(bvd.cXx);
        sFObjectSpaceManager.a(esw7);
        sFObjectSpaceManager.bs(bvd.cUW);
        esw6 = new cxa();
        esw6.setGUID(bvd.cZk);
        sFObjectSpaceManager.a(esw6);
        kof3 = new guv();
        ((guv)kof3).xF(7);
        kof3.setGUID(bvd.cUU);
        sFObjectSpaceManager.a((guv)kof3);
        esw5 = new ddd();
        esw5.setGUID(bvd.cZc);
        sFObjectSpaceManager.a(esw5);
        esw4 = new htx();
        esw4.setGUID(bvd.cXy);
        sFObjectSpaceManager.a(esw4);
        object = new guv();
        ((guv)object).xF(6);
        ((kof)object).setGUID(bvd.cUH);
        sFObjectSpaceManager.a((guv)object);
        esw3 = new ifa();
        esw3.setGUID(bvd.cZd);
        sFObjectSpaceManager.a(esw3);
        guv guv2 = new guv();
        guv2.xF(17);
        guv2.setGUID(bvd.cUI);
        sFObjectSpaceManager.a(guv2);
        esw2 = new for();
        esw2.setGUID(bvd.cZe);
        sFObjectSpaceManager.a(esw2);
        guv guv3 = new guv();
        guv3.setObjectType(2);
        guv3.setGUID(bvd.cUS);
        sFObjectSpaceManager.a(guv3);
        if (hip.bqA()) {
            kof2 = new izk();
            ((izk)kof2).b(null);
            sFObjectSpaceManager.a(kof2);
        }
        if (hip.bqB() || hip.bqA()) {
            kof2 = new ebn();
            kof2.setGUID(bvd.cYJ);
            sFObjectSpaceManager.a(kof2);
        }
        if (hip.idX) {
            kof2 = new guv();
            if (hip.bqA()) {
                kof2.setGUID(bvd.i(bvd.cVa, 3));
            } else {
                kof2.setGUID(bvd.cVa);
            }
            ((guv)kof2).xF(2);
            sFObjectSpaceManager.a((guv)kof2);
        }
        kof2 = new guv();
        kof2.setGUID(bvd.cUX);
        ((guv)kof2).xF(0);
        sFObjectSpaceManager.a((guv)kof2);
        gcu gcu2 = new gcu(true);
        gcu2.setGUID(bvd.cZl);
        gcu2.S(lft.laB);
        sFObjectSpaceManager.a(gcu2);
        guv guv4 = new guv();
        guv4.setGUID(bvd.cVh);
        guv4.xF(10);
        sFObjectSpaceManager.a(guv4);
        dog dog2 = new dog();
        dog2.setGUID(bvd.cWt);
        sFObjectSpaceManager.a(dog2);
        guv guv5 = new guv();
        guv5.setGUID(bvd.cVi);
        guv5.xF(11);
        sFObjectSpaceManager.a(guv5);
        iek iek2 = new iek();
        iek2.setGUID(bvd.cWv);
        sFObjectSpaceManager.a(iek2);
        guv guv6 = new guv();
        guv6.setGUID(bvd.cVj);
        guv6.xF(12);
        sFObjectSpaceManager.a(guv6);
        vw vw2 = new vw();
        vw2.setGUID(bvd.cWy);
        sFObjectSpaceManager.a(vw2);
        guv guv7 = new guv();
        guv7.setGUID(bvd.cVm);
        guv7.xF(16);
        sFObjectSpaceManager.a(guv7);
        igb igb2 = new igb();
        igb2.setGUID(bvd.cWx);
        sFObjectSpaceManager.a(igb2);
        guv guv8 = new guv();
        guv8.setGUID(bvd.cVn);
        guv8.xF(18);
        sFObjectSpaceManager.a(guv8);
        bi bi2 = new bi();
        bi2.setGUID(bvd.cWz);
        sFObjectSpaceManager.a(bi2);
        guv guv9 = new guv();
        guv9.setGUID(bvd.cVo);
        guv9.xF(19);
        sFObjectSpaceManager.a(guv9);
        lpo lpo2 = new lpo();
        lpo2.setGUID(bvd.cWB);
        sFObjectSpaceManager.a(lpo2);
        guv guv10 = new guv();
        guv10.setGUID(bvd.cVp);
        guv10.xF(20);
        sFObjectSpaceManager.a(guv10);
        esw esw9 = new gxp();
        esw9.setGUID(bvd.cWD);
        sFObjectSpaceManager.a(esw9);
        guv10 = new guv();
        guv10.setGUID(bvd.cVq);
        guv10.xF(21);
        sFObjectSpaceManager.a(guv10);
        esw9 = new ifj();
        esw9.setGUID(bvd.cXs);
        sFObjectSpaceManager.a(esw9);
        guv guv11 = new guv();
        guv11.setGUID(bvd.cVr);
        guv11.xF(22);
        sFObjectSpaceManager.a(guv11);
        jwe jwe2 = new jwe();
        jwe2.setGUID(bvd.cWF);
        sFObjectSpaceManager.a(jwe2);
        guv guv12 = new guv();
        guv12.setGUID(bvd.cVs);
        guv12.xF(23);
        sFObjectSpaceManager.a(guv12);
        guv guv13 = new guv();
        guv13.setGUID(bvd.cVu);
        guv13.xF(25);
        sFObjectSpaceManager.a(guv13);
        jrs jrs2 = new jrs();
        jrs2.setGUID(bvd.cWH);
        sFObjectSpaceManager.a(jrs2);
        guv guv14 = new guv();
        guv14.setGUID(bvd.cVC);
        guv14.xF(28);
        sFObjectSpaceManager.a(guv14);
        ist ist2 = new ist();
        ist2.setGUID(bvd.cWJ);
        sFObjectSpaceManager.a(ist2);
        guv guv15 = new guv();
        guv15.setGUID(bvd.cVD);
        guv15.xF(29);
        sFObjectSpaceManager.a(guv15);
        hzj hzj2 = new hzj();
        hzj2.setGUID(bvd.cWK);
        sFObjectSpaceManager.a(hzj2);
        guv guv16 = new guv();
        guv16.setGUID(bvd.cVE);
        guv16.xF(30);
        sFObjectSpaceManager.a(guv16);
        fmx fmx2 = new fmx();
        fmx2.setGUID(bvd.cWL);
        sFObjectSpaceManager.a(fmx2);
        guv guv17 = new guv();
        guv17.setGUID(bvd.cVF);
        guv17.xF(31);
        sFObjectSpaceManager.a(guv17);
        m m2 = new m();
        m2.setGUID(bvd.cWM);
        sFObjectSpaceManager.a(m2);
        guv guv18 = new guv();
        guv18.setGUID(bvd.cVG);
        guv18.xF(32);
        sFObjectSpaceManager.a(guv18);
        jqg jqg2 = new jqg();
        jqg2.setGUID(bvd.cWN);
        sFObjectSpaceManager.a(jqg2);
        guv guv19 = new guv();
        guv19.setGUID(bvd.cVH);
        guv19.xF(33);
        sFObjectSpaceManager.a(guv19);
        dlv dlv2 = new dlv();
        dlv2.setGUID(bvd.cWO);
        sFObjectSpaceManager.a(dlv2);
        guv guv20 = new guv();
        guv20.setGUID(bvd.cVI);
        guv20.xF(34);
        sFObjectSpaceManager.a(guv20);
        eup eup2 = new eup();
        eup2.setGUID(bvd.cWP);
        sFObjectSpaceManager.a(eup2);
        guv guv21 = new guv();
        guv21.setGUID(bvd.cVJ);
        guv21.xF(35);
        sFObjectSpaceManager.a(guv21);
        flg flg2 = new flg();
        flg2.setGUID(bvd.cWQ);
        sFObjectSpaceManager.a(flg2);
        guv guv22 = new guv();
        guv22.setGUID(bvd.cVK);
        guv22.xF(36);
        sFObjectSpaceManager.a(guv22);
        brd brd2 = new brd();
        brd2.setGUID(bvd.cWR);
        sFObjectSpaceManager.a(brd2);
        guv guv23 = new guv();
        guv23.setGUID(bvd.cVL);
        guv23.xF(37);
        sFObjectSpaceManager.a(guv23);
        dge dge2 = new dge();
        dge2.setGUID(bvd.cWS);
        sFObjectSpaceManager.a(dge2);
        guv guv24 = new guv();
        guv24.setGUID(bvd.cVO);
        guv24.xF(38);
        sFObjectSpaceManager.a(guv24);
        icp icp2 = new icp();
        icp2.setGUID(bvd.cWT);
        sFObjectSpaceManager.a(icp2);
        guv guv25 = new guv();
        guv25.setGUID(bvd.cVv);
        guv25.xF(26);
        sFObjectSpaceManager.a(guv25);
        guv guv26 = new guv();
        guv26.setGUID(bvd.cVz);
        guv26.xF(27);
        sFObjectSpaceManager.a(guv26);
        fiy fiy2 = new fiy();
        fiy2.setGUID(bvd.cXB);
        sFObjectSpaceManager.a(fiy2);
        guv guv27 = new guv();
        guv27.setGUID(bvd.cVA);
        guv27.xF(28);
        sFObjectSpaceManager.a(guv27);
        cfo cfo2 = new cfo();
        cfo2.setGUID(bvd.cXC);
        sFObjectSpaceManager.a(cfo2);
    }

    private void c(SFObjectSpaceManager sFObjectSpaceManager, isd isd2) {
        sFObjectSpaceManager.ej(0);
        fbo fbo2 = new fbo(isd2);
        fbo2.setGUID(bvd.cUM);
        fbo2.setActive(true);
        sFObjectSpaceManager.a(fbo2);
        sFObjectSpaceManager.bs(bvd.cUV);
        kof kof2 = new jmd();
        kof2.setGUID(bvd.cXN);
        sFObjectSpaceManager.a(kof2);
        kof2 = new ddz();
        kof2.setGUID(bvd.cXO);
        sFObjectSpaceManager.a(kof2);
        kof2 = new iwg();
        kof2.setGUID(bvd.cXP);
        sFObjectSpaceManager.a(kof2);
        kof2 = new kgk();
        kof2.setGUID(bvd.cXQ);
        sFObjectSpaceManager.a(kof2);
        kof2 = new gpu();
        kof2.setGUID(bvd.cXU);
        sFObjectSpaceManager.a(kof2);
        kof2 = new kla();
        kof2.setGUID(bvd.cXY);
        sFObjectSpaceManager.a(kof2);
        if (hip.fHv) {
            kof2 = new guv();
            kof2.setGUID(bvd.cVc);
            ((guv)kof2).xF(2);
            sFObjectSpaceManager.a((guv)kof2);
            ewh ewh2 = new ewh();
            ewh2.setGUID(bvd.cZq);
            sFObjectSpaceManager.a(ewh2);
        }
    }

    @Override
    public void a(kot kot2, int n2) {
        if (kot2.fa() == 21 && kot2.cdG().equals(jtq.jQu) && kot2.cdH().equals(jtq.jQs)) {
            assert (hip.ikb);
            this.kPR.b(kot2);
        } else if (kot2.fa() == 34 && kot2.cdG().equals(jtq.jQs) && kot2.cdH().equals(jtq.jQu)) {
            assert (hip.ikb);
            this.kPR.c(kot2);
        } else if (kot2.fa() == 116 && kot2.cdG().equals(jtq.jQs)) {
            this.gcl.c(kot2);
        } else if (kot2.fa() == 50 && kot2.cdG().equals(jtq.jQs)) {
            assert (hip.ief);
            assert (hip.ieh);
            this.gcl.c(kot2);
            this.kPR.b(kot2);
        } else if (kot2.fa() == 50 && kot2.cdH().equals(jtq.jQs)) {
            assert (hip.ief);
            assert (hip.ieh);
            this.kPR.c(kot2);
            this.gcl.b(kot2);
        } else if (kot2.fa() == 51 && kot2.cdG().equals(jtq.jQs)) {
            assert (hip.ief);
            assert (hip.ieg);
            this.gcl.c(kot2);
            this.kPS.b(kot2);
        } else if (kot2.fa() == 51 && kot2.cdH().equals(jtq.jQs)) {
            assert (hip.ief);
            assert (hip.ieg);
            this.kPS.c(kot2);
            this.gcl.b(kot2);
        } else if (kot2.fa() == 22 && kot2.cdH().equals(jtq.jQs)) {
            this.kPR.b(kot2);
        } else if (kot2.fa() == 22 && kot2.cdG().equals(jtq.jQs)) {
            this.kPR.c(kot2);
        } else if (kot2.fa() == 12 && kot2.cdG().equals(jtq.jQs) && kot2.cdH().equals(jtq.jQu)) {
            this.kPR.c(kot2);
        } else if (kot2.fa() == 12 && kot2.cdG().equals(jtq.jQu) && kot2.cdH().equals(jtq.jQs)) {
            assert (hip.ikb);
            this.kPR.b(kot2);
        }
        if (kot2.fa() == 216 && kot2.cdH().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 12 && kot2.cdG().equals(jtq.jQt) && kot2.cdH().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 217 && !kot2.cdG().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 219 && !kot2.cdG().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 117 && kot2.cdG().equals(jtq.jQs)) {
            this.gcl.c(kot2);
        } else if (kot2.fa() == 118 && kot2.cdG().equals(jtq.jQs)) {
            this.gcl.c(kot2);
        } else if (kot2.fa() == 30 && kot2.cdG().equals(jtq.jQs)) {
            this.iok = (bod)kot2;
            this.gcl.c(kot2);
        } else if (kot2.fa() == 7 && !kot2.cdG().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 27 && !kot2.cdG().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 2) {
            this.iND.add(kot2);
        } else if (kot2.fa() == 123 && kot2.cdG().equals(jtq.jQs)) {
            this.gcl.c(kot2);
        } else if (kot2.fa() == 218 && !kot2.cdG().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 125 && kot2.cdG().equals(jtq.jQs)) {
            this.gcl.c(kot2);
        } else if (kot2.fa() == 220 && !kot2.cdG().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 38 && kot2.cdG().equals(jtq.jQu) && kot2.cdH().equals(jtq.jQs)) {
            assert (hip.ikb);
            this.gcl.b(kot2);
        } else if (kot2.fa() == 39 && kot2.cdG().equals(jtq.jQs) && kot2.cdH().equals(jtq.jQu)) {
            assert (hip.ikb);
            this.gcl.c(kot2);
        } else if (kot2.fa() == 129 && kot2.cdG().equals(jtq.jQs)) {
            this.gcl.c(kot2);
        } else if (kot2.fa() == 224 && kot2.cdH().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        } else if (kot2.fa() == 225 && !kot2.cdG().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        }
        this.iNx.put(kot2.cdF(), kot2);
    }

    public jad ef(int n2) {
        return this.gcl.ef(n2);
    }

    public SFMessageBase g(int n2) {
        return this.gcl.a(n2, null, null);
    }

    public SFMiddlewareMessage Iz(int n2) {
        return this.gcl.b(n2, null, null);
    }

    public void M(SFMessageBase sFMessageBase) {
        this.gcl.f(sFMessageBase);
    }

    public void c(gky gky2) {
    }

    public void setStartTime(SFGameTime sFGameTime) {
        if (this.StartTime == null) {
            this.StartTime = sFGameTime;
        } else {
            System.out.println("ERROR:  SFObjectLogicModuleManager: setStartTime() Can't set StartTime more than once.");
            assert (false);
        }
    }
}

