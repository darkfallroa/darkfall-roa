// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class avj
extends avf {
    public avj() {
        this.gyt = SFStateObjectConstants$StateObjectTypes.INVENTORY_VENDOR;
    }

    @Override
    public void aaa(hec hec2, int n) {
        assert (hec2 != null);
        assert (n >= 0);
        if (hec2.kor() != 12050) {
            return;
        }
        boolean bl = false;
        hep hep2 = (hep)hec2;
        if ((hep2.goz & 1) > 0) {
            this.aaa(hep2, n);
            bl = true;
        }
        if ((hep2.goz & 2) > 0) {
            this.aad(hep2, n);
            bl = true;
        }
        if ((hep2.goz & 4) > 0) {
            this.aap(hep2.ili, n);
            bl = true;
        }
        if (!bl) {
            // empty if block
        }
    }

    @Override
    public void alg(int n) {
        Integer n2 = new Integer(n);
        auw auw2 = this.ane(n);
        if (auw2 == null) {
            return;
        }
        this.aab(auw2);
        this.aaj(n2);
        if (auw2 instanceof avm) {
            avm avm2 = (avm)auw2;
            this.aik(avm2.cbm());
        } else if (auw2 instanceof awh) {
            awh awh2 = (awh)auw2;
            this.aik(awh2.cbm());
        } else {
            return;
        }
    }

    private void aaa(hep hep2, int n) {
        if (this.aih(hep2.ili)) {
            avl avl2 = this.aii(hep2.ili);
            assert (avl2 != null);
            assert (avl2.cbs() != null);
            avk avk2 = avl2.cbs();
            int n2 = 0;
            if (avk2 instanceof avm) {
                avm avm2 = (avm)avk2;
                n2 = avm2.caz();
            } else if (avk2 instanceof awh) {
                awh awh2 = (awh)avk2;
                n2 = awh2.caz();
            } else {
                return;
            }
            if (this.dfl.aah(this.cci(), n2)) {
                this.dfl.aaa(this, n2);
            } else {
                return;
            }
        }
        switch (hep2.akmg) {
            case 1: {
                this.aab(hep2, n);
                break;
            }
            case 2: {
                this.aac(hep2, n);
                break;
            }
        }
    }

    private void aab(hep hep2, int n) {
        assert (hep2 != null);
        avm avm2 = new avm();
        avm2.aly(this.cdb());
        avm2.abn(1, n);
        avm2.ail(hep2.ili);
        avm2.aai(hep2.ResourceType);
        avm2.akx(hep2.gjm);
        avm2.abs(hep2.gpi);
        avm2.abp(hep2.god);
        avm2.cii(hep2.Skin);
        this.aaa(avm2);
        this.aaa(avm2.cba(), new Integer(n));
        this.ccr();
        avl avl2 = new avl();
        avl2.aaa(avm2);
        this.aaa(avl2, this.cbg());
    }

    private void aac(hep hep2, int n) {
        assert (hep2 != null);
        awh awh2 = new awh();
        awh2.aly(this.cdb());
        awh2.abn(1, n);
        awh2.ail(hep2.ili);
        awh2.aep(hep2.SkillType);
        awh2.abx(hep2.SkillLevel);
        awh2.abs(hep2.gpi);
        this.aaa(awh2);
        this.aaa(awh2.cba(), new Integer(n));
        this.ccr();
        avl avl2 = new avl();
        avl2.aaa(awh2);
        this.aaa(avl2, this.cbg());
    }

    private void aad(hep hep2, int n) {
        assert (hep2 != null);
        avl avl2 = this.aii(hep2.ili);
        if (avl2 == null) {
            return;
        }
        assert (avl2.cbs() != null);
        if (avl2.cbs() instanceof avm) {
            this.aaa((avm)avl2.cbs(), hep2, n);
        } else if (avl2.cbs() instanceof awh) {
            this.aaa((awh)avl2.cbs(), hep2, n);
        }
    }

    private void aaa(avm avm2, hep hep2, int n) {
        assert (this.dfl != null);
        boolean bl = false;
        if ((hep2.goz & 8) > 0 && avm2.cbu() != hep2.gpi) {
            avm2.abs(hep2.gpi);
            avm2.abn(16, n);
            bl = true;
        }
        if ((hep2.goz & 0x10) > 0 && avm2.byd() != hep2.gjm) {
            avm2.akx(hep2.gjm);
            avm2.abn(128, n);
            bl = true;
        }
        if (bl) {
            this.aaa(avm2.cba(), new Integer(n));
            this.ccr();
        }
    }

    private void aaa(awh awh2, hep hep2, int n) {
        assert (this.dfl != null);
        boolean bl = false;
        if (awh2.cbu() != hep2.gpi) {
            awh2.abs(hep2.gpi);
            awh2.abn(8, n);
            bl = true;
        }
        if (awh2.cce() != hep2.SkillLevel) {
            awh2.abx(hep2.SkillLevel);
            awh2.abn(8, n);
            bl = true;
        }
        if (bl) {
            this.aaa(awh2.cba(), new Integer(n));
            this.ccr();
        }
    }

    private void aap(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        avl avl2 = this.aii(sFGUID);
        if (avl2 == null) {
            return;
        }
        assert (avl2.cbs() != null);
        if (avl2.cbs() instanceof avm) {
            this.aaa((avm)avl2.cbs(), n);
        } else if (avl2.cbs() instanceof awh) {
            this.aaa((awh)avl2.cbs(), n);
        }
    }

    private void aaa(avm avm2, int n) {
        assert (avm2 != null);
        assert (this.dfl != null);
        avm2.abn(4, n);
        this.aaa(avm2.cba(), new Integer(n));
        this.ccr();
        this.dfl.aab(this, avm2.caz());
    }

    private void aaa(awh awh2, int n) {
        assert (awh2 != null);
        assert (this.dfl != null);
        awh2.abn(4, n);
        this.aaa(awh2.cba(), new Integer(n));
        this.ccr();
        this.dfl.aab(this, awh2.caz());
    }
}

