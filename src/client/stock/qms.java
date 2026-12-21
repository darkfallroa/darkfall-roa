// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;

public class qms {
    public SFGUID awgi;
    public String amo;
    public String cgad;
    public int cgae;
    public int cgaf;
    public int cftb;
    public String cgag;
    public boolean cgah;
    public double cgai;
    public int cgaj;
    public int cgak;

    boolean vcs() {
        SFCityType sFCityType = SFCityType.isValidOrdinal(this.cgae) ? SFCityType.getValueByOrdinal(this.cgae) : null;
        return sFCityType == SFCityType.Hamlet || sFCityType == SFCityType.ClanHamlet || sFCityType == SFCityType.FactionHamlet;
    }

    public String vct() {
        return this.vcs() ? "Hamlet" : "City";
    }
}

