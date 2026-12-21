// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qgt {
    private static final String ceqz = "SFControllerJournalRecords";
    qgd cera;
    int cerb = -1;
    private String cerc = null;
    private boolean cems = false;
    private final ndq cerd = new qgu(this);

    public void aaa(qgd qgd2) {
        this.cera = qgd2;
    }

    public void initialize() {
        this.bal(true);
    }

    public void abg() {
        this.bal(false);
    }

    public void eip(int n) {
        this.aci(n, null);
    }

    public void aci(int n, String string) {
        qdy qdy2;
        qdz qdz2;
        this.cerb = n;
        this.cerc = string;
        if (string == null && (qdz2 = qdz.uue()) != null && (qdy2 = qdz2.ehm(n)) != null && this.cera != null) {
            this.cera.aac(qdy2);
        }
        this.eiq(0);
    }

    public boolean eiq(int n) {
        if (this.cerb < 0) {
            return false;
        }
        qeq qeq2 = this.uwl();
        if (qeq2 == null) {
            nhv.aav(5, ceqz, "requestPage() ManagerForJournalRecords not available.");
            return false;
        }
        return qeq2.aaj(this.cerb, n, this.cerc);
    }

    public void uwx() {
        qdy qdy2;
        qeq qeq2 = this.uwl();
        if (qeq2 == null) {
            return;
        }
        qdz qdz2 = qdz.uue();
        if (qdz2 != null && this.cera instanceof qgm && (qdy2 = qdz2.ehm(15)) != null) {
            ((qgm)this.cera).aad(qdy2);
        }
        qeq2.aky(15, 0);
    }

    private qeq uwl() {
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
        return sFGuiManagerDarkfall.mkz().mfz().cedw;
    }

    private void bal(boolean bl) {
        qdz qdz2 = qdz.uue();
        if (qdz2 == null) {
            this.cems = false;
            return;
        }
        nfr nfr2 = qdz2.uuf();
        if (nfr2 != null) {
            if (bl && !this.cems) {
                nfr2.aaa(true, this.cerd);
                this.cems = true;
            } else if (!bl && this.cems) {
                nfr2.aaa(false, this.cerd);
                this.cems = false;
            }
        }
    }
}

