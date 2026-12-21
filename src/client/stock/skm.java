// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class skm {
    private static final String cwms = "SFControllerJournalFactionWar";
    sko cwmt;
    private boolean cwmu = false;
    private int cncq = 1;
    private int cncr = -1;
    private boolean cems = false;
    private final ndq cwmv = new skn(this);

    public void aaa(sko sko2) {
        this.cwmt = sko2;
    }

    public void initialize() {
        this.bal(true);
    }

    public void abg() {
        this.bal(false);
    }

    public boolean ypf() {
        return this.cwmu;
    }

    public int ypg() {
        return this.cncq;
    }

    public int yph() {
        return this.cncr;
    }

    public void ypi() {
        this.cwmu = false;
        this.imx();
    }

    public void ypj() {
        this.cwmu = true;
        this.imx();
    }

    public void frf(int n) {
        if (!rjj.exq(n)) {
            return;
        }
        this.cncq = n;
        this.imx();
    }

    public void frg(int n) {
        this.cncr = n;
        this.imx();
    }

    public void imx() {
        this.eiq(0);
        qeq qeq2 = this.uwl();
        if (qeq2 != null) {
            qeq2.aaj(18, 0, this.ypl());
            qeq2.aaj(21, 0, this.ypl());
        }
    }

    public boolean eiq(int n) {
        qeq qeq2 = this.uwl();
        if (qeq2 == null) {
            nhv.aav(5, cwms, "requestPage() ManagerForJournalRecords not available.");
            return false;
        }
        return qeq2.aaj(this.ypk(), n, this.ypl());
    }

    int ypk() {
        return this.cwmu ? 17 : 16;
    }

    private String ypl() {
        return riz.anc(this.cncq, this.cncr);
    }

    static qdy aaj(qdy qdy2) {
        String[] stringArray = new String[qdy2.ceas.length];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = qdy2.ceas[i] == null || qdy2.ceas[i].length() == 0 ? "" : new nmc(qdy2.ceas[i]).fjh();
        }
        String[][] stringArray2 = qdy2.ceat;
        if (qdy2.cear == 16) {
            stringArray2 = new String[qdy2.ceat.length][];
            for (int i = 0; i < stringArray2.length; ++i) {
                String[] stringArray3 = stringArray2[i] = qdy2.ceat[i] == null ? new String[]{} : (String[])qdy2.ceat[i].clone();
                if (stringArray2[i].length <= 0) continue;
                stringArray2[i][0] = skm.crj(stringArray2[i][0]);
            }
        }
        return new qdy(qdy2.cear, stringArray, stringArray2, qdy2.ceau, qdy2.ceav, qdy2.ceaw);
    }

    private static String crj(String string) {
        try {
            SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(Integer.parseInt(string.trim()));
            if (sFRaceAlliance != null) {
                return sFRaceAlliance.getDisplayUtterance().fjh();
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return string;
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
        if (nfr2 == null) {
            return;
        }
        if (bl && !this.cems) {
            nfr2.aaa(true, this.cwmv);
            this.cems = true;
        } else if (!bl && this.cems) {
            nfr2.aaa(false, this.cwmv);
            this.cems = false;
        }
    }
}

