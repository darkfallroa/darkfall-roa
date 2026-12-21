// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class lvf
extends SFObjectSpaceManager {
    private final boolean lzl;
    private final int NodeID;
    private lvf lzm = null;
    private lvf[] lzn = null;
    private SFGUID HV = null;

    public lvf(boolean bl2, int n2) {
        assert (n2 > 0);
        this.lzl = bl2;
        this.NodeID = n2;
        if (!this.lzl) {
            if (hip.bqA()) {
                this.HV = bvd.i(bvd.cUM, this.NodeID);
            } else {
                assert (bvd.cUM.getNodeID() == this.NodeID) : "NodeID PROBLEM!";
                this.HV = bvd.cUM;
            }
        }
    }

    public int getNodeID() {
        return this.NodeID;
    }

    public lvf crj() {
        return this.lzm;
    }

    public void a(lvf lvf2) {
        this.lzm = lvf2;
    }

    public lvf[] crk() {
        return this.lzn;
    }

    public void a(lvf[] lvfArray) {
        this.lzn = lvfArray;
    }

    public SFGUID kP() {
        return this.HV;
    }

    @Override
    public void a(kof kof2) {
        assert (kof2 != null);
        if (kof2.getGUID() == null) assert (false);
        if (this.lzl) {
            int n2 = kof2.getGUID().getNodeID();
            if (hip.zl(n2)) {
                super.a(kof2);
            } else {
                assert (this.lzn != null);
                int n3 = this.lzn.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    if (this.lzn[i2].getNodeID() != n2) continue;
                    this.lzn[i2].a(kof2);
                    return;
                }
            }
        } else {
            super.a(kof2);
        }
    }

    @Override
    public void a(guv guv2) {
        assert (guv2 != null) : "OS = " + guv2;
        assert (guv2.getGUID() != null) : "ObjectSpace.getguid() = " + guv2.getGUID();
        if (this.lzl) {
            int n2 = guv2.getGUID().getNodeID();
            if (hip.zl(n2)) {
                super.a(guv2);
            } else {
                assert (this.lzn != null);
                int n3 = this.lzn.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    if (this.lzn[i2].getNodeID() != n2) continue;
                    this.lzn[i2].a(guv2);
                    return;
                }
            }
        } else {
            super.a(guv2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.aFB = sFGameTime;
        this.yv();
        this.yE();
        if (this.lzl) {
            int n2 = this.aFw.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                guv guv2 = (guv)this.aFw.get(i2);
                if (!guv2.isActive()) continue;
                guv2.doTick(sFGameTime);
            }
            if (hip.bqy() || hip.bqA()) {
                this.yC();
            }
        } else {
            guv guv3 = null;
            if (!hip.bqD() && (guv3 = (guv)this.aFv.get(this.HV)) != null) {
                guv3.doTick(sFGameTime);
            }
            int n3 = this.aFw.size();
            for (int i3 = 0; i3 < n3; ++i3) {
                guv3 = (guv)this.aFw.get(i3);
                if (!guv3.isActive() || guv3 instanceof kjn) continue;
                guv3.doTick(sFGameTime);
            }
        }
        if (hip.bqz() || hip.bqD() || hip.bqA() && this.lzl) {
            this.yB();
        }
        this.yu();
    }

    @Override
    public void b(SFAIResponseBase sFAIResponseBase) {
        assert (sFAIResponseBase != null);
        SFGUID sFGUID = sFAIResponseBase.ada;
        if (sFGUID == null) {
            return;
        }
        if (this.lzl) {
            int n2 = sFGUID.getNodeID();
            if (hip.zl(n2)) {
                super.b(sFAIResponseBase);
            } else {
                assert (this.lzn != null);
                int n3 = this.lzn.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    if (this.lzn[i2].getNodeID() != n2) continue;
                    this.lzn[i2].b(sFAIResponseBase);
                    return;
                }
            }
        } else {
            super.b(sFAIResponseBase);
        }
    }

    @Override
    public void b(SFRenderResponseBase sFRenderResponseBase) {
        assert (sFRenderResponseBase != null);
        SFGUID sFGUID = sFRenderResponseBase.GC();
        if (sFGUID == null) {
            return;
        }
        if (this.lzl) {
            int n2 = sFGUID.getNodeID();
            if (hip.zl(n2)) {
                super.b(sFRenderResponseBase);
            } else {
                assert (this.lzn != null);
                int n3 = this.lzn.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    if (this.lzn[i2].getNodeID() != n2) continue;
                    this.lzn[i2].b(sFRenderResponseBase);
                    return;
                }
            }
        } else {
            super.b(sFRenderResponseBase);
        }
    }

    @Override
    public void b(SFResourceResponseBase sFResourceResponseBase) {
        assert (sFResourceResponseBase != null);
        SFGUID sFGUID = sFResourceResponseBase.GC();
        if (sFGUID == null) {
            return;
        }
        if (this.lzl) {
            int n2 = sFGUID.getNodeID();
            if (hip.zl(n2)) {
                super.b(sFResourceResponseBase);
            } else {
                assert (this.lzn != null);
                int n3 = this.lzn.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    if (this.lzn[i2].getNodeID() != n2) continue;
                    this.lzn[i2].b(sFResourceResponseBase);
                    return;
                }
            }
        } else {
            super.b(sFResourceResponseBase);
        }
    }

    @Override
    public void b(SFResponseBase sFResponseBase) {
        assert (sFResponseBase != null);
        SFGUID sFGUID = sFResponseBase.GC();
        if (sFGUID == null) {
            return;
        }
        if (this.lzl) {
            int n2 = sFGUID.getNodeID();
            if (hip.zl(n2)) {
                super.b(sFResponseBase);
            } else {
                assert (this.lzn != null);
                int n3 = this.lzn.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    if (this.lzn[i2].getNodeID() != n2) continue;
                    this.lzn[i2].b(sFResponseBase);
                    return;
                }
                if (!hip.bqA() && !hip.bqE()) assert (false);
            }
        } else {
            super.b(sFResponseBase);
        }
    }

    @Override
    public void a(fue fue2) {
        if (this.lzl) {
            super.a(fue2);
        } else {
            this.lzm.a(fue2);
        }
    }

    @Override
    public final void a(ayp ayp2) {
        if (this.lzl) {
            super.a(ayp2);
        } else {
            this.lzm.a(ayp2);
        }
    }

    @Override
    public void a(jad jad2) {
        if (this.lzl) {
            cze cze2;
            if (hip.ien && !(cze2 = cze.ams()).tryConvert(0, jad2)) {
                cze2.tryConvert(2, jad2);
                if (!hip.ieo) {
                    assert (false);
                    return;
                }
            }
            super.a(jad2);
        } else {
            this.lzm.a(jad2);
        }
    }

    @Override
    public void a(egv egv2) {
        if (this.lzl) {
            super.a(egv2);
        } else {
            this.lzm.a(egv2);
        }
    }

    public String toString() {
        return "SFSpecialObjectSpaceManager: ServerOSM=" + this.lzm;
    }

    @Override
    protected void yE() {
        if (this.lzl) {
            this.yS();
            this.yN();
            this.yT();
        }
        this.yK();
        this.yL();
        this.yM();
        this.yI();
        if (this.lzl) {
            this.yJ();
            this.yP();
            this.yF();
        }
    }

    @Override
    protected void e(SFMessageBase sFMessageBase) {
        if (this.lzl) {
            if (sFMessageBase.alC().equalsObjectSpace(bvd.cUQ)) {
                this.a((jjp)sFMessageBase);
            } else if (sFMessageBase.alC().getNodeID() == 1024) {
                this.j(sFMessageBase);
            } else if (sFMessageBase.alC().getNodeID() == 7000) {
                this.k(sFMessageBase);
            } else if (sFMessageBase.alC().getNodeID() == 65529) {
                this.aFY.ac(sFMessageBase);
            } else if (sFMessageBase.bMX()) {
                this.a(1, sFMessageBase);
            }
        } else if (sFMessageBase.alC().equalsObjectSpace(bvd.cXH)) {
            if (hip.bqA()) {
                if (this.NodeID == 7000) {
                    SFMessageBase sFMessageBase2 = this.Q(sFMessageBase);
                    if (sFMessageBase2 != null) {
                        assert (this.lzm != null);
                        this.lzm.e(sFMessageBase2);
                    }
                } else {
                    this.g(sFMessageBase);
                }
            } else {
                this.g(sFMessageBase);
            }
        } else if (sFMessageBase.alC().equalsObjectSpace(bvd.cUQ)) {
            this.lzm.e(sFMessageBase);
        } else if (sFMessageBase.alC().equals(bvd.cVS)) {
            this.h(sFMessageBase);
        } else if (!hip.zl(sFMessageBase.alC().getNodeID())) {
            SFMessageBase sFMessageBase3 = this.Q(sFMessageBase);
            if (sFMessageBase3 != null) {
                assert (this.lzm != null);
                this.lzm.e(sFMessageBase3);
            }
        } else if (sFMessageBase.cC().getNodeID() == 1024) {
            this.j(sFMessageBase);
        } else if (sFMessageBase.cC().getNodeID() == 7000) {
            this.k(sFMessageBase);
        }
    }

    private SFGUID X(SFGUID sFGUID, int n2) {
        return bvd.i(sFGUID, n2);
    }

    private SFMessageBase Q(SFMessageBase sFMessageBase) {
        if (!hip.ieg || !hip.ieh) {
            return null;
        }
        if (this.NodeID == 7000) {
            if (sFMessageBase.alC().equals(bvd.cUM)) {
                sFMessageBase.hD(this.X(sFMessageBase.alC(), 7000));
                return sFMessageBase;
            }
            if (sFMessageBase.alC().getNodeID() != this.NodeID) {
                sFMessageBase.hD(this.X(sFMessageBase.alC(), 1024));
                return sFMessageBase;
            }
            return sFMessageBase;
        }
        if (this.NodeID == 1024) {
            if (sFMessageBase.alC().getNodeID() == this.NodeID) {
                sFMessageBase.hD(this.X(sFMessageBase.alC(), 7000));
                return sFMessageBase;
            }
            return sFMessageBase;
        }
        return null;
    }

    private void a(int n2, SFMessageBase sFMessageBase) {
        lpv lpv2 = (lpv)this.a(11034, bvd.cVR, sFMessageBase.cC());
        lpv2.xH(n2);
        lpv2.LB(sFMessageBase.caC());
        if (sFMessageBase instanceof hbm) {
            lpv2.LC(((hbm)((Object)sFMessageBase)).ac());
        }
        lpv2.mU(sFMessageBase.cC());
        lpv2.mV(sFMessageBase.alC());
        this.d(lpv2);
    }
}

