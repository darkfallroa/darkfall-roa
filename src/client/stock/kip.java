// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class kip {
    private static final String ayov = "SFControllerJournalMeditation";
    khy ayow;
    private boolean ayox = false;
    private boolean ayoy = false;
    private final ndk ayoz = new kiq(this);
    private final ndq aypa = new kir(this);

    public void aaa(khy khy2) {
        this.ayow = khy2;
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
        if (this.ayow == null) {
            return;
        }
        cin cin2 = cin.fzf();
        if (cin2 == null) {
            this.ayow.aaa((cim)null);
            return;
        }
        this.ayow.aaa(cin2.fzi());
    }

    public boolean pgc() {
        jrl jrl2 = this.pge();
        if (jrl2 == null) {
            nhv.aav(5, ayov, "requestInfoFromServer() ManagerForMeditation not available.");
            return false;
        }
        return jrl2.oqx();
    }

    public boolean aad(int n, boolean bl, boolean bl2) {
        jrl jrl2 = this.pge();
        if (jrl2 == null) {
            return false;
        }
        return jrl2.aac(n, bl, bl2);
    }

    public boolean pgd() {
        jrl jrl2 = this.pge();
        if (jrl2 == null) {
            return false;
        }
        return jrl2.oqy();
    }

    public boolean dfg(int n) {
        jrl jrl2 = this.pge();
        if (jrl2 == null) {
            return false;
        }
        return jrl2.ddq(n);
    }

    private jrl pge() {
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
        return sFGuiManagerDarkfall.mkz().mfz().aoge;
    }

    private void bal(boolean bl) {
        nfr nfr2;
        cin cin2 = cin.fzf();
        if (cin2 == null) {
            this.ayox = false;
            this.ayoy = false;
            return;
        }
        nfo nfo2 = cin2.fzg();
        if (nfo2 != null) {
            if (bl && !this.ayox) {
                nfo2.aaa(true, this.ayoz);
                this.ayox = true;
            } else if (!bl && this.ayox) {
                nfo2.aaa(false, this.ayoz);
                this.ayox = false;
            }
        }
        if ((nfr2 = cin2.fzh()) != null) {
            if (bl && !this.ayoy) {
                nfr2.aaa(true, this.aypa);
                this.ayoy = true;
            } else if (!bl && this.ayoy) {
                nfr2.aaa(false, this.aypa);
                this.ayoy = false;
            }
        }
    }
}

