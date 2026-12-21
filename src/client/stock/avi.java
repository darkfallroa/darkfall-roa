// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class avi
extends avf {
    public avi() {
        this.gyt = SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER;
    }

    public void aaa(cco cco2, int n) {
        if (cco2 == null) {
            return;
        }
        assert (cco2.getGUID() != null);
        auq auq2 = new auq(false);
        auq2.aly(this.cdb());
        auq2.abn(1, n);
        auq2.ail(cco2.getGUID());
        if (cco2 instanceof ccu) {
            auq2.alq(2);
        } else if (cco2 instanceof cex) {
            auq2.alq(5);
        } else if (cco2 instanceof cew) {
            auq2.alq(3);
        } else {
            return;
        }
        this.aaa(auq2);
        this.aaa(auq2.cba(), new Integer(n));
        this.ccr();
        avl avl2 = new avl();
        avl2.aaa(auq2);
        auq2.aab(avl2);
        this.aaa(avl2, this.cbg());
    }

    @Override
    public void aaa(hec hec2, int n) {
        assert (hec2 != null);
        assert (n >= 0);
        switch (hec2.kor()) {
            case 12037: {
                this.aaa((hdr)hec2, n);
                break;
            }
            case 12040: {
                this.aaa((hdz)hec2, n);
                break;
            }
            default: {
                super.aaa(hec2, n);
            }
        }
    }

    @Override
    public void initialize() {
        this.cbg().cbs().abn(256, this.cco());
        this.aaa(this.cbg().cbs());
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
        if (auw2 instanceof auq) {
            auq auq2 = (auq)auw2;
            this.aik(auq2.cbm());
        } else if (auw2 instanceof avg) {
            avg avg2 = (avg)auw2;
            this.aik(avg2.cbm());
        } else {
            return;
        }
    }

    private void aaa(hdr hdr2, int n) {
        avl avl2;
        assert (hdr2 != null);
        assert (hdr2.ili != null);
        if ((hdr2.goz & 1) > 0) {
            this.aan(hdr2.ili, n);
        }
        if ((hdr2.goz & 2) > 0) {
            avl2 = this.aii(hdr2.ili);
            if (avl2 == null) {
                return;
            }
            assert (avl2.cbs() != null);
            assert (avl2.cbs() instanceof auq);
            this.aaa((auq)avl2.cbs(), n);
        }
        if ((hdr2.goz & 4) > 0) {
            avl2 = this.aii(hdr2.ili);
            if (avl2 == null) {
                return;
            }
            assert (avl2.cbs() != null);
            assert (avl2.cbs() instanceof auq);
            this.aaa((auq)avl2.cbs(), hdr2, n);
        }
    }

    private void aaa(hdz hdz2, int n) {
        boolean bl = false;
        if ((hdz2.goz & 1) > 0) {
            this.aac(hdz2, n);
            bl = true;
        }
        if ((hdz2.goz & 2) > 0) {
            this.aad(hdz2, n);
            bl = true;
        }
        if ((hdz2.goz & 4) > 0) {
            this.aao(hdz2.ili, n);
            bl = true;
        }
        if (!bl) {
            // empty if block
        }
    }

    private void aan(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            return;
        }
        auq auq2 = new auq(false);
        auq2.aly(this.cdb());
        auq2.abn(1, n);
        auq2.ail(sFGUID);
        auq2.alq(1);
        this.aaa(auq2);
        this.aaa(auq2.cba(), new Integer(n));
        this.ccr();
        avl avl2 = new avl();
        avl2.aaa(auq2);
        auq2.aab(avl2);
        this.aaa(avl2, this.cbg());
    }

    private void aab(hdz hdz2, int n) {
        assert (hdz2 != null);
        avl avl2 = this.aii(hdz2.gpb);
        if (avl2 == null) {
            return;
        }
        assert (avl2.cbs() != null);
        avg avg2 = new avg();
        avg2.aly(this.cdb());
        avg2.abn(1, n);
        avg2.ail(hdz2.ili);
        avg2.aai(hdz2.ResourceType);
        avg2.ami(hdz2.gpd);
        avg2.akx(hdz2.gjm);
        avg2.abp(hdz2.god);
        avg2.amj(hdz2.gpe);
        avg2.amk(hdz2.gpg);
        this.aaa(avg2);
        this.aaa(avg2.cba(), (Integer)n);
        this.ccr();
        avl avl3 = new avl();
        avl3.aaa(avg2);
        avg2.aab(avl3);
        this.aaa(avl3, avl2);
    }

    private void aaa(hdz hdz2, avg avg2, int n) {
        assert (hdz2 != null);
        assert (avg2 != null);
        boolean bl = true;
        if (avg2.getResourceType() != hdz2.ResourceType) {
            bl = false;
        } else if (avg2.cbj() != hdz2.gpe) {
            bl = false;
        } else if (avg2.cbk() != hdz2.gpg) {
            bl = false;
        } else if (avg2.cbl() != hdz2.gph) {
            bl = false;
        }
        if (!bl) {
            return;
        }
        assert (avg2.cbp() != null);
        assert (hdz2.gpb != null);
        avg2.akx(hdz2.gjm);
        avg2.ami(hdz2.gpd);
        avg2.abn(2, n);
        this.aaa(avg2.cba(), (Integer)n);
        if (avg2.cbp().equals(hdz2.gpb)) {
            this.ccr();
        } else {
            this.aaa(avg2, hdz2.gpb, hdz2.gpc, n);
        }
        this.aaa(avg2.cbn());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void aac(hdz hdz2, int n) {
        if (this.aih(hdz2.ili)) {
            avl avl2 = this.aii(hdz2.ili);
            assert (avl2 != null);
            assert (avl2.cbs() != null);
            avk avk2 = avl2.cbs();
            if (!(avk2 instanceof avg)) {
                return;
            }
            avg avg2 = (avg)avk2;
            this.aaa(hdz2, avg2, n);
            if (!this.dfl.aah(this.cci(), avk2.caz())) return;
            this.dfl.aaa(this, avk2.caz());
            return;
        } else {
            this.aab(hdz2, n);
        }
    }

    private void aaa(avg avg2, SFGUID sFGUID, SFGUID sFGUID2, int n) {
        avl avl2;
        assert (avg2 != null);
        assert (sFGUID != null);
        if (avg2.cbp().equals(sFGUID)) {
            // empty if block
        }
        if ((avl2 = this.aii(avg2.cbm())) == null) {
            return;
        }
        avl avl3 = this.aii(sFGUID);
        if (avl3 == null) {
            return;
        }
        avl2.cbq().aaf(avl2);
        avl3.aad(avl2);
        avg2.aim(sFGUID2);
        avg2.abn(64, n);
        this.ccr();
    }

    private void aaa(auq auq2, int n) {
        assert (auq2 != null);
        assert (this.dfl != null);
        auq2.abn(4, n);
        this.aaa(auq2.cba(), (Integer)n);
        this.ccr();
        this.aij(auq2.GUID);
        this.dfl.aab(this, auq2.caz());
    }

    private void aaa(avg avg2, int n) {
        assert (avg2 != null);
        assert (this.dfl != null);
        avg2.abn(4, n);
        this.aaa(avg2.cba(), (Integer)n);
        this.ccr();
        this.aij(avg2.GUID);
        this.dfl.aab(this, avg2.caz());
    }

    private void aao(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        avl avl2 = this.aii(sFGUID);
        if (avl2 == null) {
            return;
        }
        assert (avl2.cbs() != null);
        if (avl2.cbs() instanceof avg) {
            this.aaa((avg)avl2.cbs(), n);
        }
    }

    private void aaa(auq auq2, hdr hdr2, int n) {
        assert (this.dfl != null);
        if ((hdr2.goz & 4) > 0) {
            if (hdr2.god < 0.0f) {
                return;
            }
            if (hdr2.god != auq2.cat()) {
                auq2.abn(256, n);
                auq2.abp(hdr2.god);
            }
        } else {
            return;
        }
        this.aaa(auq2.cba(), (Integer)n);
        this.ccr();
    }

    private void aaa(avg avg2, hdz hdz2, int n) {
        assert (this.dfl != null);
        if ((hdz2.goz & 8) > 0) {
            this.aaa(avg2, hdz2.gpb, hdz2.gpc, n);
        } else if ((hdz2.goz & 0x10) > 0) {
            avg2.abn(128, n);
            avg2.akx(hdz2.gjm);
        } else if ((hdz2.goz & 0x20) > 0) {
            if (hdz2.god < 0.0f) {
                return;
            }
            if (hdz2.god == avg2.cat()) {
                return;
            }
            avg2.abn(256, n);
            avg2.abp(hdz2.god);
        } else if ((hdz2.goz & 0x40) > 0) {
            avg2.abn(512, n);
            avg2.amj(hdz2.gpe);
        } else if ((hdz2.goz & 0x80) > 0) {
            avg2.abn(1024, n);
            avg2.amj(-1);
        } else if ((hdz2.goz & 0x100) > 0) {
            avg2.abn(2048, n);
            avg2.afc(hdz2.gph);
        } else if ((hdz2.goz & 0x200) > 0) {
            avg2.abn(4096, n);
            avg2.afc(hdz2.gph);
        } else if ((hdz2.goz & 0x400) > 0) {
            avg2.abn(8192, n);
            avg2.amk(hdz2.gpg);
        } else if ((hdz2.goz & 0x800) > 0) {
            avg2.abn(16384, n);
            avg2.amk(-1);
        } else if ((hdz2.goz & 0x1000) > 0) {
            avg2.abn(32768, n);
            avg2.amj(hdz2.gpe);
            avg2.amk(hdz2.gpg);
        } else {
            return;
        }
        this.aaa(avg2.cba(), new Integer(n));
        this.ccr();
    }

    private void aad(hdz hdz2, int n) {
        assert (hdz2 != null);
        avl avl2 = this.aii(hdz2.ili);
        if (avl2 == null) {
            return;
        }
        assert (avl2.cbs() != null);
        if (avl2.cbs() instanceof avg) {
            this.aaa((avg)avl2.cbs(), hdz2, n);
        }
    }
}

