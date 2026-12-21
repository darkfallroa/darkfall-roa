// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qfz {
    private static final String cemq = "SFControllerJournalNotes";
    qfs cemr;
    private boolean cems = false;
    private boolean ceku = false;
    private final ndq cemt = new qga(this);
    private final ndq cemu = new qgb(this);

    public void aaa(qfs qfs2) {
        this.cemr = qfs2;
    }

    public void initialize() {
        this.bal(true);
        this.oix();
    }

    public void abg() {
        this.bal(false);
    }

    public void oix() {
        qeq qeq2 = this.uwl();
        if (qeq2 != null) {
            qeq2.aky(8, 0);
        }
    }

    public void eig(int n) {
        qeq qeq2 = this.uwl();
        if (qeq2 != null) {
            qeq2.aab(8, 0, n, null, null);
        }
    }

    public void aaz(int n, String string, String string2) {
        qeq qeq2 = this.uwl();
        if (qeq2 == null) {
            return;
        }
        if (n < 0) {
            qeq2.aab(8, 1, -1, string, string2);
        } else {
            qeq2.aab(8, 2, n, string, string2);
        }
    }

    public void eih(int n) {
        qeq qeq2 = this.uwl();
        if (qeq2 != null) {
            qeq2.aab(8, 3, n, null, null);
        }
    }

    private qeq uwl() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.mkz() == null || sFGuiManagerDarkfall.mkz().mfz() == null) {
            nhv.aav(5, cemq, "lookupManager() ManagerForJournalRecords not available.");
            return null;
        }
        return sFGuiManagerDarkfall.mkz().mfz().cedw;
    }

    private void bal(boolean bl) {
        nfr nfr2;
        qdz qdz2 = qdz.uue();
        if (qdz2 == null) {
            this.cems = false;
            this.ceku = false;
            return;
        }
        nfr nfr3 = qdz2.uuf();
        if (nfr3 != null) {
            if (bl && !this.cems) {
                nfr3.aaa(true, this.cemt);
                this.cems = true;
            } else if (!bl && this.cems) {
                nfr3.aaa(false, this.cemt);
                this.cems = false;
            }
        }
        if ((nfr2 = qdz2.uug()) != null) {
            if (bl && !this.ceku) {
                nfr2.aaa(true, this.cemu);
                this.ceku = true;
            } else if (!bl && this.ceku) {
                nfr2.aaa(false, this.cemu);
                this.ceku = false;
            }
        }
    }
}

