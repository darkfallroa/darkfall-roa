// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dxu
extends SFObjectSpaceManager {
    private final boolean aakp;
    private final int aakq;
    private dxu aakr = null;
    private dxu[] aaks = null;
    private SFGUID del = null;

    public dxu(boolean bl, int n) {
        assert (n > 0);
        this.aakp = bl;
        this.aakq = n;
        if (!this.aakp) {
            if (SFDarkfallConfig.sah()) {
                this.del = net.acu(net.bowd, this.aakq);
            } else {
                assert (net.bowd.getNodeID() == this.aakq) : "NodeID PROBLEM!";
                this.del = net.bowd;
            }
        }
    }

    public int getNodeID() {
        return this.aakq;
    }

    public dxu kdf() {
        return this.aakr;
    }

    public void aaa(dxu dxu2) {
        this.aakr = dxu2;
    }

    public dxu[] kdg() {
        return this.aaks;
    }

    public void aaa(dxu[] dxuArray) {
        this.aaks = dxuArray;
    }

    public SFGUID asi() {
        return this.del;
    }

    @Override
    public void aaa(SFObject sFObject) {
        assert (sFObject != null);
        if (sFObject.getGUID() == null) assert (false);
        if (this.aakp) {
            int n = sFObject.getGUID().getNodeID();
            if (SFDarkfallConfig.dwp(n)) {
                super.aaa(sFObject);
            } else {
                assert (this.aaks != null);
                int n2 = this.aaks.length;
                for (int i = 0; i < n2; ++i) {
                    if (this.aaks[i].getNodeID() != n) continue;
                    this.aaks[i].aaa(sFObject);
                    return;
                }
            }
        } else {
            super.aaa(sFObject);
        }
    }

    @Override
    public void aac(dxg dxg2) {
        assert (dxg2 != null) : "OS = " + String.valueOf(dxg2);
        assert (dxg2.getGUID() != null) : "ObjectSpace.getguid() = " + String.valueOf(dxg2.getGUID());
        if (this.aakp) {
            int n = dxg2.getGUID().getNodeID();
            if (SFDarkfallConfig.dwp(n)) {
                super.aac(dxg2);
            } else {
                assert (this.aaks != null);
                int n2 = this.aaks.length;
                for (int i = 0; i < n2; ++i) {
                    if (this.aaks[i].getNodeID() != n) continue;
                    this.aaks[i].aac(dxg2);
                    return;
                }
            }
        } else {
            super.aac(dxg2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.aahg = sFGameTime;
        this.kci();
        this.abk();
        if (this.aakp) {
            int n = this.aahc.size();
            for (int i = 0; i < n; ++i) {
                dxg dxg2 = (dxg)this.aahc.get(i);
                if (!dxg2.isActive()) continue;
                dxg2.doTick(sFGameTime);
            }
            if (SFDarkfallConfig.saf() || SFDarkfallConfig.sah()) {
                this.kcn();
            }
        } else {
            dxg dxg3 = null;
            if (!SFDarkfallConfig.sal() && (dxg3 = (dxg)this.aahb.get(this.del)) != null) {
                dxg3.doTick(sFGameTime);
            }
            int n = this.aahc.size();
            for (int i = 0; i < n; ++i) {
                dxg3 = (dxg)this.aahc.get(i);
                if (!dxg3.isActive() || dxg3 instanceof SFSystemObjectSpace) continue;
                dxg3.doTick(sFGameTime);
            }
        }
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sal() || SFDarkfallConfig.sah() && this.aakp) {
            this.kcm();
        }
        this.kch();
    }

    @Override
    public void aab(SFAIResponseBase sFAIResponseBase) {
        assert (sFAIResponseBase != null);
        SFGUID sFGUID = sFAIResponseBase.afs;
        if (sFGUID == null) {
            return;
        }
        if (this.aakp) {
            int n = sFGUID.getNodeID();
            if (SFDarkfallConfig.dwp(n)) {
                super.aab(sFAIResponseBase);
            } else {
                assert (this.aaks != null);
                int n2 = this.aaks.length;
                for (int i = 0; i < n2; ++i) {
                    if (this.aaks[i].getNodeID() != n) continue;
                    this.aaks[i].aab(sFAIResponseBase);
                    return;
                }
            }
        } else {
            super.aab(sFAIResponseBase);
        }
    }

    @Override
    public void aab(SFRenderResponseBase sFRenderResponseBase) {
        assert (sFRenderResponseBase != null);
        SFGUID sFGUID = sFRenderResponseBase.qzi();
        if (sFGUID == null) {
            return;
        }
        if (this.aakp) {
            int n = sFGUID.getNodeID();
            if (SFDarkfallConfig.dwp(n)) {
                super.aab(sFRenderResponseBase);
            } else {
                assert (this.aaks != null);
                int n2 = this.aaks.length;
                for (int i = 0; i < n2; ++i) {
                    if (this.aaks[i].getNodeID() != n) continue;
                    this.aaks[i].aab(sFRenderResponseBase);
                    return;
                }
            }
        } else {
            super.aab(sFRenderResponseBase);
        }
    }

    @Override
    public void aab(SFResourceResponseBase sFResourceResponseBase) {
        assert (sFResourceResponseBase != null);
        SFGUID sFGUID = sFResourceResponseBase.qvt();
        if (sFGUID == null) {
            return;
        }
        if (this.aakp) {
            int n = sFGUID.getNodeID();
            if (SFDarkfallConfig.dwp(n)) {
                super.aab(sFResourceResponseBase);
            } else {
                assert (this.aaks != null);
                int n2 = this.aaks.length;
                for (int i = 0; i < n2; ++i) {
                    if (this.aaks[i].getNodeID() != n) continue;
                    this.aaks[i].aab(sFResourceResponseBase);
                    return;
                }
            }
        } else {
            super.aab(sFResourceResponseBase);
        }
    }

    @Override
    public void aab(SFResponseBase sFResponseBase) {
        assert (sFResponseBase != null);
        SFGUID sFGUID = sFResponseBase.qvt();
        if (sFGUID == null) {
            return;
        }
        if (this.aakp) {
            int n = sFGUID.getNodeID();
            if (SFDarkfallConfig.dwp(n)) {
                super.aab(sFResponseBase);
            } else {
                assert (this.aaks != null);
                int n2 = this.aaks.length;
                for (int i = 0; i < n2; ++i) {
                    if (this.aaks[i].getNodeID() != n) continue;
                    this.aaks[i].aab(sFResponseBase);
                    return;
                }
                if (!SFDarkfallConfig.sah() && !SFDarkfallConfig.sam()) assert (false);
            }
        } else {
            super.aab(sFResponseBase);
        }
    }

    @Override
    public void aaa(abr abr2) {
        if (this.aakp) {
            super.aaa(abr2);
        } else {
            this.aakr.aaa(abr2);
        }
    }

    @Override
    public final void aab(mez mez2) {
        if (this.aakp) {
            super.aab(mez2);
        } else {
            this.aakr.aab(mez2);
        }
    }

    @Override
    public void aaa(mfr mfr2) {
        if (this.aakp) {
            nsf nsf2;
            if (SFDarkfallConfig.bplg && !(nsf2 = nsf.sum()).tryConvert(0, mfr2)) {
                nsf2.tryConvert(2, mfr2);
                if (!SFDarkfallConfig.bplh) {
                    assert (false);
                    return;
                }
            }
            super.aaa(mfr2);
        } else {
            this.aakr.aaa(mfr2);
        }
    }

    @Override
    public void aaa(mpu mpu2) {
        if (this.aakp) {
            super.aaa(mpu2);
        } else {
            this.aakr.aaa(mpu2);
        }
    }

    public String toString() {
        return "SFSpecialObjectSpaceManager: ServerOSM=" + String.valueOf(this.aakr);
    }

    @Override
    public void abk() {
        if (this.aakp) {
            this.kdb();
            this.kcw();
            this.kdc();
        }
        this.kct();
        this.kcu();
        this.kcv();
        this.kcr();
        if (this.aakp) {
            this.kcs();
            this.kcy();
            this.kco();
        }
    }

    @Override
    public void abn(SFMessageBase sFMessageBase) {
        if (this.aakp) {
            if (sFMessageBase.ess().equalsObjectSpace(net.bowh)) {
                this.aab((fya)sFMessageBase);
            } else if (sFMessageBase.ess().getNodeID() == 1024) {
                this.abs(sFMessageBase);
            } else if (sFMessageBase.ess().getNodeID() == 7000) {
                this.abt(sFMessageBase);
            } else if (sFMessageBase.ess().getNodeID() == 65529) {
                this.aaid.aak(sFMessageBase);
            } else if (sFMessageBase.kos()) {
                this.aaa(1, sFMessageBase);
            }
        } else if (sFMessageBase.ess().equalsObjectSpace(net.bpct)) {
            if (SFDarkfallConfig.sah()) {
                if (this.aakq == 7000) {
                    SFMessageBase sFMessageBase2 = this.abu(sFMessageBase);
                    if (sFMessageBase2 != null) {
                        assert (this.aakr != null);
                        this.aakr.abn(sFMessageBase2);
                    }
                } else {
                    this.abp(sFMessageBase);
                }
            } else {
                this.abp(sFMessageBase);
            }
        } else if (sFMessageBase.ess().equalsObjectSpace(net.bowh)) {
            this.aakr.abn(sFMessageBase);
        } else if (sFMessageBase.ess().equals(net.boyt)) {
            this.abq(sFMessageBase);
        } else if (!SFDarkfallConfig.dwp(sFMessageBase.ess().getNodeID())) {
            SFMessageBase sFMessageBase3 = this.abu(sFMessageBase);
            if (sFMessageBase3 != null) {
                assert (this.aakr != null);
                this.aakr.abn(sFMessageBase3);
            }
        } else if (sFMessageBase.aej().getNodeID() == 1024) {
            this.abs(sFMessageBase);
        } else if (sFMessageBase.aej().getNodeID() == 7000) {
            this.abt(sFMessageBase);
        }
    }

    private SFGUID acp(SFGUID sFGUID, int n) {
        return net.acu(sFGUID, n);
    }

    private SFMessageBase abu(SFMessageBase sFMessageBase) {
        if (!SFDarkfallConfig.bpkz || !SFDarkfallConfig.bpla) {
            return null;
        }
        if (this.aakq == 7000) {
            if (sFMessageBase.ess().equals(net.bowd)) {
                sFMessageBase.bfa(this.acp(sFMessageBase.ess(), 7000));
                return sFMessageBase;
            }
            if (sFMessageBase.ess().getNodeID() != this.aakq) {
                sFMessageBase.bfa(this.acp(sFMessageBase.ess(), 1024));
                return sFMessageBase;
            }
            return sFMessageBase;
        }
        if (this.aakq == 1024) {
            if (sFMessageBase.ess().getNodeID() == this.aakq) {
                sFMessageBase.bfa(this.acp(sFMessageBase.ess(), 7000));
                return sFMessageBase;
            }
            return sFMessageBase;
        }
        return null;
    }

    private void aaa(int n, SFMessageBase sFMessageBase) {
        gxy gxy2 = (gxy)this.aar(11034, net.boys, sFMessageBase.aej());
        gxy2.cuc(n);
        gxy2.cud(sFMessageBase.kor());
        if (sFMessageBase instanceof ekp) {
            gxy2.cue(((ekp)((Object)sFMessageBase)).hqo());
        }
        gxy2.bjc(sFMessageBase.aej());
        gxy2.bjd(sFMessageBase.ess());
        this.abc(gxy2);
    }
}

