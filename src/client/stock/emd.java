// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class emd
extends emh
implements ekp {
    public SFGUID esz = null;
    public boolean fxx = false;
    public int drp = -1;
    public SFGUID jik = null;
    public int afol = SFGamelogicInfo$TileRating.LAWLESS.ordinal();
    public int dcl = 0;
    public int dak = -1;
    public boolean izm = false;
    public String dqz = "Unknown";
    public String dra = "Unknown";
    public azk afom = null;
    private int nhn = -1;

    emd() {
        super(23300);
    }

    public String iad() {
        return String.format("%s %s", this.dqz, this.dra);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFRaceAlliance bbc() {
        return SFRaceAlliance.getRaceAllianceFromRaceType(SFDarkfallConstants.aar(this.drp));
    }
}

