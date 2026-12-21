// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class jbc
extends irq {
    public jbc() {
        this.hdM = SFStateObjectConstants$StateObjectTypes.INVENTORY_VENDOR;
    }

    @Override
    public void a(cps cps2, int n2) {
        assert (cps2 != null);
        assert (n2 >= 0);
        if (cps2.caC() != 12050) {
            return;
        }
        boolean bl2 = false;
        bgh bgh2 = (bgh)cps2;
        if ((bgh2.aGI & 1) > 0) {
            this.a(bgh2, n2);
            bl2 = true;
        }
        if ((bgh2.aGI & 2) > 0) {
            this.d(bgh2, n2);
            bl2 = true;
        }
        if ((bgh2.aGI & 4) > 0) {
            this.J(bgh2.Mb, n2);
            bl2 = true;
        }
        if (!bl2) {
            // empty if block
        }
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
        if (fui2 instanceof ezd) {
            ezd ezd2 = (ezd)fui2;
            this.kk(ezd2.getGUID());
        } else if (fui2 instanceof bir) {
            bir bir2 = (bir)fui2;
            this.kk(bir2.getGUID());
        } else {
            return;
        }
    }

    private void a(bgh bgh2, int n2) {
        if (this.fn(bgh2.Mb)) {
            gib gib2 = this.ki(bgh2.Mb);
            assert (gib2 != null);
            assert (gib2.beM() != null);
            cii cii2 = gib2.beM();
            int n3 = 0;
            if (cii2 instanceof ezd) {
                ezd ezd2 = (ezd)cii2;
                n3 = ezd2.aPj();
            } else if (cii2 instanceof bir) {
                bir bir2 = (bir)cii2;
                n3 = bir2.aPj();
            } else {
                return;
            }
            if (this.aFA.O(this.getGUID(), n3)) {
                this.aFA.b(this, n3);
            } else {
                return;
            }
        }
        switch (bgh2.cpU) {
            case 1: {
                this.b(bgh2, n2);
                break;
            }
            case 2: {
                this.c(bgh2, n2);
                break;
            }
        }
    }

    private void b(bgh bgh2, int n2) {
        assert (bgh2 != null);
        ezd ezd2 = new ezd();
        ezd2.th(this.bgn());
        ezd2.bd(1, n2);
        ezd2.setGUID(bgh2.Mb);
        ezd2.S(bgh2.ResourceType);
        ezd2.aa(bgh2.jW);
        ezd2.al(bgh2.oM);
        ezd2.setWeight(bgh2.oN);
        this.a(ezd2);
        this.a(ezd2.aWz(), new Integer(n2));
        this.baU();
        gib gib2 = new gib();
        gib2.a(ezd2);
        this.a(gib2, this.bIF());
    }

    private void c(bgh bgh2, int n2) {
        assert (bgh2 != null);
        bir bir2 = new bir();
        bir2.th(this.bgn());
        bir2.bd(1, n2);
        bir2.setGUID(bgh2.Mb);
        bir2.au(bgh2.SkillType);
        bir2.cq(bgh2.SkillLevel);
        bir2.al(bgh2.oM);
        this.a(bir2);
        this.a(bir2.aWz(), new Integer(n2));
        this.baU();
        gib gib2 = new gib();
        gib2.a(bir2);
        this.a(gib2, this.bIF());
    }

    private void d(bgh bgh2, int n2) {
        assert (bgh2 != null);
        gib gib2 = this.ki(bgh2.Mb);
        if (gib2 == null) {
            return;
        }
        assert (gib2.beM() != null);
        if (gib2.beM() instanceof ezd) {
            this.a((ezd)gib2.beM(), bgh2, n2);
        } else if (gib2.beM() instanceof bir) {
            this.a((bir)gib2.beM(), bgh2, n2);
        }
    }

    private void a(ezd ezd2, bgh bgh2, int n2) {
        assert (this.aFA != null);
        boolean bl2 = false;
        if ((bgh2.aGI & 8) > 0 && ezd2.mV() != bgh2.oM) {
            ezd2.al(bgh2.oM);
            ezd2.bd(16, n2);
            bl2 = true;
        }
        if ((bgh2.aGI & 0x10) > 0 && ezd2.eo() != bgh2.jW) {
            ezd2.aa(bgh2.jW);
            ezd2.bd(128, n2);
            bl2 = true;
        }
        if (bl2) {
            this.a(ezd2.aWz(), new Integer(n2));
            this.baU();
        }
    }

    private void a(bir bir2, bgh bgh2, int n2) {
        assert (this.aFA != null);
        boolean bl2 = false;
        if (bir2.mV() != bgh2.oM) {
            bir2.al(bgh2.oM);
            bir2.bd(8, n2);
            bl2 = true;
        }
        if (bir2.NM() != bgh2.SkillLevel) {
            bir2.cq(bgh2.SkillLevel);
            bir2.bd(8, n2);
            bl2 = true;
        }
        if (bl2) {
            this.a(bir2.aWz(), new Integer(n2));
            this.baU();
        }
    }

    private void J(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        gib gib2 = this.ki(sFGUID);
        if (gib2 == null) {
            return;
        }
        assert (gib2.beM() != null);
        if (gib2.beM() instanceof ezd) {
            this.a((ezd)gib2.beM(), n2);
        } else if (gib2.beM() instanceof bir) {
            this.a((bir)gib2.beM(), n2);
        }
    }

    private void a(ezd ezd2, int n2) {
        assert (ezd2 != null);
        assert (this.aFA != null);
        ezd2.bd(4, n2);
        this.a(ezd2.aWz(), new Integer(n2));
        this.baU();
        this.aFA.c(this, ezd2.aPj());
    }

    private void a(bir bir2, int n2) {
        assert (bir2 != null);
        assert (this.aFA != null);
        bir2.bd(4, n2);
        this.a(bir2.aWz(), new Integer(n2));
        this.baU();
        this.aFA.c(this, bir2.aPj());
    }
}

