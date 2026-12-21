// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qfd {
    private static final String cehv = "SFControllerJournalAchievements";
    qez cehw;
    private boolean ayox = false;
    private boolean ayoy = false;
    private final ndk cehx = new qfe(this);
    private final ndq cehy = new qff(this);

    public void aaa(qez qez2) {
        this.cehw = qez2;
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
        if (this.cehw == null) {
            return;
        }
        qdt qdt2 = qdt.uts();
        if (qdt2 == null) {
            this.cehw.aaa((qds)null);
            return;
        }
        this.cehw.aaa(qdt2.utt());
    }

    public boolean pgc() {
        qeo qeo2 = this.uwe();
        if (qeo2 == null) {
            nhv.aav(5, cehv, "requestInfoFromServer() ManagerForAchievements not available.");
            return false;
        }
        return qeo2.oqx();
    }

    public boolean ehx(int n) {
        qeo qeo2 = this.uwe();
        if (qeo2 == null) {
            return false;
        }
        return qeo2.ehq(n);
    }

    public boolean uwd() {
        qeo qeo2 = this.uwe();
        if (qeo2 == null) {
            return false;
        }
        return qeo2.uvr();
    }

    private qeo uwe() {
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
        return sFGuiManagerDarkfall.mkz().mfz().cedu;
    }

    private void bal(boolean bl) {
        nfr nfr2;
        qdt qdt2 = qdt.uts();
        if (qdt2 == null) {
            this.ayox = false;
            this.ayoy = false;
            return;
        }
        nfo nfo2 = qdt2.fzg();
        if (nfo2 != null) {
            if (bl && !this.ayox) {
                nfo2.aaa(true, this.cehx);
                this.ayox = true;
            } else if (!bl && this.ayox) {
                nfo2.aaa(false, this.cehx);
                this.ayox = false;
            }
        }
        if ((nfr2 = qdt2.fzh()) != null) {
            if (bl && !this.ayoy) {
                nfr2.aaa(true, this.cehy);
                this.ayoy = true;
            } else if (!bl && this.ayoy) {
                nfr2.aaa(false, this.cehy);
                this.ayoy = false;
            }
        }
    }
}

