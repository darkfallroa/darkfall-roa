// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class sgb {
    private static final kuw cvjx = new kuw(nfb.bqlc);
    private final SFGuiManagerDarkfall cvjy;
    private final njj cvjz;
    private sgf cvka;
    private boolean auut = false;
    private long cvkb = 0L;
    private final ndk cvkc = new sgc(this);
    private final ndf cvkd = new sgd(this);

    public sgb(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.cvjy = sFGuiManagerDarkfall;
        this.cvjz = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    public void bxw(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.cvkb > 0L && System.currentTimeMillis() - this.cvkb < 60000L) {
            return;
        }
        siu siu2 = this.cvjy.mkz().crib;
        siu2.bay(false);
        siu2.bye(sFGUID);
        siu2.bay(true);
    }

    public void aaa(sgf sgf2) {
        this.cvka = sgf2;
    }

    public void aab(sgf sgf2) {
        if (this.cvka == sgf2) {
            this.cvka = null;
        }
    }

    public void cqt(String string) {
        this.abs(string, false);
    }

    public void cqu(String string) {
        this.cvkb = System.currentTimeMillis();
        this.abs(string, true);
    }

    private void abs(String string, boolean bl) {
        SFGUID sFGUID = this.cvjy.mkz().crib.ore();
        if (sFGUID == null) {
            return;
        }
        this.cvjz.btqb.aah(rsz.aaa(this.cvjy.bcar.btqa, net.dgh, sFGUID, string, bl));
    }

    void aab(rta rta2) {
        if (rta2.cqyr) {
            this.cvkb = 0L;
        }
        if (rta2.cqyr && rta2.agn == 2) {
            this.cvjy.mkz().crib.bay(false);
            this.bay(nfb.cyiu.aad(new nly(rta2.aai)).fjh());
            return;
        }
        if (this.cvka != null) {
            this.cvka.aac(rta2);
            return;
        }
        if (rta2.cqyr) {
            this.bay(sgb.fqc(rta2.agn));
        }
    }

    public static String fqc(int n) {
        switch (n) {
            case 3: {
                return nfb.cyiv.fjh();
            }
            case 4: {
                return nfb.cyiw.fjh();
            }
            case 5: {
                return nfb.cyix.fjh();
            }
        }
        return nfb.cyiy.fjh();
    }

    private void bay(String string) {
        this.cvjy.mkz().aaa(string, null, new kuw[]{cvjx}, null, cvjx, cvjx, null);
    }

    void ofo() {
        if (this.auut) {
            return;
        }
        if (!this.cvjy.mkz().crib.mfm()) {
            return;
        }
        this.auut = true;
        this.cvjy.bcal.aag(new sge(this));
    }

    void ofp() {
        this.auut = false;
        siu siu2 = this.cvjy.mkz().crib;
        if (!siu2.mfm()) {
            return;
        }
        SFGUID sFGUID = siu2.ore();
        for (hrv hrv2 : this.cvjy.aofz.aumq.mmo()) {
            if (!hrv2.aobr.equals(sFGUID)) continue;
            return;
        }
        siu2.bay(false);
    }

    private void bal(boolean bl) {
        this.cvjz.btpz.aab(bl, rta.class, this.cvkd);
        this.cvjy.aofz.aumq.mma().aaa(bl, this.cvkc);
    }
}

