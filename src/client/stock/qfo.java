// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class qfo {
    private static final String cekq = "SFControllerJournalHousing";
    qfl cekr;
    private boolean ceks = false;
    private boolean cekt = false;
    private boolean ceku = false;
    private final ndk cekv = new qfp(this);
    private final ndk cekw = new qfq(this);
    private final ndq cekx = new qfr(this);

    public void aaa(qfl qfl2) {
        this.cekr = qfl2;
    }

    public void initialize() {
        this.bal(true);
        this.imx();
        this.pgc();
    }

    public void abg() {
        this.bal(false);
    }

    public void imx() {
        if (this.cekr == null) {
            return;
        }
        qdw qdw2 = qdw.utv();
        this.cekr.aaa(qdw2 == null ? null : qdw2.uub());
    }

    public boolean pgc() {
        qep qep2 = this.uwh();
        if (qep2 == null) {
            nhv.aav(5, cekq, "requestInfoFromServer() ManagerForHousing not available.");
            return false;
        }
        return qep2.uvs();
    }

    public boolean adc(SFGUID sFGUID, SFGUID sFGUID2) {
        qep qep2 = this.uwh();
        return qep2 != null && qep2.adb(sFGUID, sFGUID2);
    }

    public boolean aad(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        qep qep2 = this.uwh();
        return qep2 != null && qep2.aac(sFGUID, sFGUIDArray);
    }

    public boolean uwg() {
        qep qep2 = this.uwh();
        return qep2 != null && qep2.uvt();
    }

    qep uwh() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall == null) {
            return null;
        }
        if (sFGuiManagerDarkfall.mkz() == null) {
            return null;
        }
        if (sFGuiManagerDarkfall.mkz().mfz() == null) {
            return null;
        }
        return sFGuiManagerDarkfall.mkz().mfz().cedv;
    }

    private void bal(boolean bl) {
        nfr nfr2;
        nfo nfo2;
        qdw qdw2 = qdw.utv();
        if (qdw2 == null) {
            this.ceku = false;
            this.cekt = false;
            this.ceks = false;
            return;
        }
        nfo nfo3 = qdw2.utw();
        if (nfo3 != null) {
            if (bl && !this.ceks) {
                nfo3.aaa(true, this.cekv);
                this.ceks = true;
            } else if (!bl && this.ceks) {
                nfo3.aaa(false, this.cekv);
                this.ceks = false;
            }
        }
        if ((nfo2 = qdw2.utx()) != null) {
            if (bl && !this.cekt) {
                nfo2.aaa(true, this.cekw);
                this.cekt = true;
            } else if (!bl && this.cekt) {
                nfo2.aaa(false, this.cekw);
                this.cekt = false;
            }
        }
        if ((nfr2 = qdw2.uty()) != null) {
            if (bl && !this.ceku) {
                nfr2.aaa(true, this.cekx);
                this.ceku = true;
            } else if (!bl && this.ceku) {
                nfr2.aaa(false, this.cekx);
                this.ceku = false;
            }
        }
    }
}

