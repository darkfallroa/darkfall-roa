// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class hez
extends irq {
    public hez() {
        this.hdM = SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER;
    }

    public void a(cip cip2, int n2) {
        if (cip2 == null) {
            return;
        }
        assert (cip2.getGUID() != null);
        hkn hkn2 = new hkn(false);
        hkn2.th(this.bgn());
        hkn2.bd(1, n2);
        hkn2.setGUID(cip2.getGUID());
        if (cip2 instanceof lnh) {
            hkn2.zH(2);
        } else if (cip2 instanceof ewq) {
            hkn2.zH(3);
        } else {
            return;
        }
        this.a(hkn2);
        this.a(hkn2.aWz(), new Integer(n2));
        this.baU();
        gib gib2 = new gib();
        gib2.a(hkn2);
        hkn2.a(gib2);
        this.a(gib2, this.bIF());
    }

    @Override
    public void a(cps cps2, int n2) {
        assert (cps2 != null);
        assert (n2 >= 0);
        switch (cps2.caC()) {
            case 12037: {
                this.a((apf)cps2, n2);
                break;
            }
            case 12040: {
                this.a((czm)cps2, n2);
                break;
            }
            default: {
                super.a(cps2, n2);
            }
        }
    }

    @Override
    public void initialize() {
        this.bIF().beM().bd(256, this.baS());
        this.a(this.bIF().beM());
    }

    @Override
    public void nb(int n2) {
        Integer n3 = new Integer(n2);
        fui fui2 = this.wE(n2);
        if (fui2 == null) {
            return;
        }
        this.b(fui2);
        this.e(n3);
        if (fui2 instanceof hkn) {
            hkn hkn2 = (hkn)fui2;
            this.kk(hkn2.getGUID());
        } else if (fui2 instanceof hew) {
            hew hew2 = (hew)fui2;
            this.kk(hew2.getGUID());
        } else {
            return;
        }
    }

    private void a(apf apf2, int n2) {
        gib gib2;
        assert (apf2 != null);
        assert (apf2.Mb != null);
        if ((apf2.aGI & 1) > 0) {
            this.C(apf2.Mb, n2);
        }
        if ((apf2.aGI & 2) > 0) {
            gib2 = this.ki(apf2.Mb);
            if (gib2 == null) {
                return;
            }
            assert (gib2.beM() != null);
            assert (gib2.beM() instanceof hkn);
            this.a((hkn)gib2.beM(), n2);
        }
        if ((apf2.aGI & 4) > 0) {
            gib2 = this.ki(apf2.Mb);
            if (gib2 == null) {
                return;
            }
            assert (gib2.beM() != null);
            assert (gib2.beM() instanceof hkn);
            this.a((hkn)gib2.beM(), apf2, n2);
        }
    }

    private void a(czm czm2, int n2) {
        boolean bl2 = false;
        if ((czm2.aGI & 1) > 0) {
            this.c(czm2, n2);
            bl2 = true;
        }
        if ((czm2.aGI & 2) > 0) {
            this.d(czm2, n2);
            bl2 = true;
        }
        if ((czm2.aGI & 4) > 0) {
            this.D(czm2.Mb, n2);
            bl2 = true;
        }
        if (!bl2) {
            // empty if block
        }
    }

    private void C(SFGUID sFGUID, int n2) {
        if (sFGUID == null) {
            return;
        }
        hkn hkn2 = new hkn(false);
        hkn2.th(this.bgn());
        hkn2.bd(1, n2);
        hkn2.setGUID(sFGUID);
        hkn2.zH(1);
        this.a(hkn2);
        this.a(hkn2.aWz(), new Integer(n2));
        this.baU();
        gib gib2 = new gib();
        gib2.a(hkn2);
        hkn2.a(gib2);
        this.a(gib2, this.bIF());
    }

    private void b(czm czm2, int n2) {
        assert (czm2 != null);
        gib gib2 = this.ki(czm2.Mc);
        if (gib2 == null) {
            return;
        }
        assert (gib2.beM() != null);
        hew hew2 = new hew();
        hew2.th(this.bgn());
        hew2.bd(1, n2);
        hew2.setGUID(czm2.Mb);
        hew2.S(czm2.ResourceType);
        hew2.jo(czm2.ka);
        hew2.aa(czm2.jW);
        hew2.setWeight(czm2.oN);
        hew2.jq(czm2.cRt);
        hew2.jp(czm2.cRs);
        this.a(hew2);
        this.a(hew2.aWz(), (Integer)n2);
        this.baU();
        gib gib3 = new gib();
        gib3.a(hew2);
        hew2.a(gib3);
        this.a(gib3, gib2);
    }

    private void a(czm czm2, hew hew2, int n2) {
        assert (czm2 != null);
        assert (hew2 != null);
        boolean bl2 = true;
        if (hew2.br() != czm2.ResourceType) {
            bl2 = false;
        } else if (hew2.WS() != czm2.cRt) {
            bl2 = false;
        } else if (hew2.WR() != czm2.cRs) {
            bl2 = false;
        } else if (hew2.WU() != czm2.cRu) {
            bl2 = false;
        }
        if (!bl2) {
            return;
        }
        assert (hew2.rL() != null);
        assert (czm2.Mc != null);
        hew2.aa(czm2.jW);
        hew2.jo(czm2.ka);
        hew2.bd(2, n2);
        this.a(hew2.aWz(), (Integer)n2);
        if (hew2.rL().equals(czm2.Mc)) {
            this.baU();
        } else {
            this.a(hew2, czm2.Mc, czm2.dFL, n2);
        }
        this.f(hew2.aej());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c(czm czm2, int n2) {
        if (this.fn(czm2.Mb)) {
            gib gib2 = this.ki(czm2.Mb);
            assert (gib2 != null);
            assert (gib2.beM() != null);
            cii cii2 = gib2.beM();
            if (!(cii2 instanceof hew)) {
                return;
            }
            hew hew2 = (hew)cii2;
            this.a(czm2, hew2, n2);
            if (!this.aFA.O(this.getGUID(), cii2.aPj())) return;
            this.aFA.b(this, cii2.aPj());
            return;
        } else {
            this.b(czm2, n2);
        }
    }

    private void a(hew hew2, SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        gib gib2;
        assert (hew2 != null);
        assert (sFGUID != null);
        if (hew2.rL().equals(sFGUID)) {
            // empty if block
        }
        if ((gib2 = this.ki(hew2.getGUID())) == null) {
            return;
        }
        gib gib3 = this.ki(sFGUID);
        if (gib3 == null) {
            return;
        }
        gib2.beL().e(gib2);
        gib3.c(gib2);
        hew2.ez(sFGUID2);
        hew2.bd(64, n2);
        this.baU();
    }

    private void a(hkn hkn2, int n2) {
        assert (hkn2 != null);
        assert (this.aFA != null);
        hkn2.bd(4, n2);
        this.a(hkn2.aWz(), (Integer)n2);
        this.baU();
        this.kj(hkn2.GUID);
        this.aFA.c(this, hkn2.aPj());
    }

    private void a(hew hew2, int n2) {
        assert (hew2 != null);
        assert (this.aFA != null);
        hew2.bd(4, n2);
        this.a(hew2.aWz(), (Integer)n2);
        this.baU();
        this.kj(hew2.GUID);
        this.aFA.c(this, hew2.aPj());
    }

    private void D(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        gib gib2 = this.ki(sFGUID);
        if (gib2 == null) {
            return;
        }
        assert (gib2.beM() != null);
        if (gib2.beM() instanceof hew) {
            this.a((hew)gib2.beM(), n2);
        }
    }

    private void a(hkn hkn2, apf apf2, int n2) {
        assert (this.aFA != null);
        if ((apf2.aGI & 4) > 0) {
            if (apf2.oN < 0.0f) {
                return;
            }
            if (apf2.oN != hkn2.getWeight()) {
                hkn2.bd(256, n2);
                hkn2.setWeight(apf2.oN);
            }
        } else {
            return;
        }
        this.a(hkn2.aWz(), (Integer)n2);
        this.baU();
    }

    private void a(hew hew2, czm czm2, int n2) {
        assert (this.aFA != null);
        if ((czm2.aGI & 8) > 0) {
            this.a(hew2, czm2.Mc, czm2.dFL, n2);
        } else if ((czm2.aGI & 0x10) > 0) {
            hew2.bd(128, n2);
            hew2.aa(czm2.jW);
        } else if ((czm2.aGI & 0x20) > 0) {
            if (czm2.oN < 0.0f) {
                return;
            }
            if (czm2.oN == hew2.getWeight()) {
                return;
            }
            hew2.bd(256, n2);
            hew2.setWeight(czm2.oN);
        } else if ((czm2.aGI & 0x40) > 0) {
            hew2.bd(512, n2);
            hew2.jq(czm2.cRt);
        } else if ((czm2.aGI & 0x80) > 0) {
            hew2.bd(1024, n2);
            hew2.jq(-1);
        } else if ((czm2.aGI & 0x100) > 0) {
            hew2.bd(2048, n2);
            hew2.dG(czm2.cRu);
        } else if ((czm2.aGI & 0x200) > 0) {
            hew2.bd(4096, n2);
            hew2.dG(czm2.cRu);
        } else if ((czm2.aGI & 0x400) > 0) {
            hew2.bd(8192, n2);
            hew2.jp(czm2.cRs);
        } else if ((czm2.aGI & 0x800) > 0) {
            hew2.bd(16384, n2);
            hew2.jp(-1);
        } else if ((czm2.aGI & 0x1000) > 0) {
            hew2.bd(32768, n2);
            hew2.jq(czm2.cRt);
            hew2.jp(czm2.cRs);
        } else {
            return;
        }
        this.a(hew2.aWz(), new Integer(n2));
        this.baU();
    }

    private void d(czm czm2, int n2) {
        assert (czm2 != null);
        gib gib2 = this.ki(czm2.Mb);
        if (gib2 == null) {
            return;
        }
        assert (gib2.beM() != null);
        if (gib2.beM() instanceof hew) {
            this.a((hew)gib2.beM(), czm2, n2);
        }
    }
}

