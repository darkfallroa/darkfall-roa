// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gwz
extends gxv {
    public static final int akaj = 0;
    public static final int akak = 1;
    public SFGUID pjv;
    public SFVector3 Position;
    public int ResourceType;
    public String DisplayName;
    public String dnm;
    private int afsf = 0;
    public int ajwp = 0;

    gwz() {
        super(11119);
    }

    public gwz loq() {
        gwz gwz2 = new gwz();
        gwz2.pjv = this.pjv;
        gwz2.Position = this.Position;
        gwz2.ResourceType = this.ResourceType;
        gwz2.DisplayName = this.DisplayName;
        gwz2.dnm = this.dnm;
        gwz2.ajwp = this.ajwp;
        gwz2.aad(this.eae());
        return gwz2;
    }

    public boolean eaf() {
        return this.eae() != null && this.eae() != SFRaceAlliance.UNKNOWN;
    }

    public SFRaceAlliance eae() {
        return SFRaceAlliance.getRaceAllianceFromOrdinal(this.afsf);
    }

    public void aad(SFRaceAlliance sFRaceAlliance) {
        this.afsf = sFRaceAlliance.ordinal();
    }
}

