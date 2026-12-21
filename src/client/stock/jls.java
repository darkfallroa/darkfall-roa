// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jls {
    public SFGUID autk;
    public int auhk = 0;
    public int autl = 0;
    public int autm = 0;
    public String agoc = "Motto not set";
    public String amo = null;
    public int autn = 0;
    public String[] agrm = null;
    public int auto = 0;
    public int autp = 0;
    public int autq = 0;
    public int autr = 0;
    public int auts = 0;
    public int autt = 0;
    public int autu = 0;
    public int[] abam;
    public int[] aban;
    public int agod;
    public boolean ajnr;
    public boolean ciyr;
    final /* synthetic */ SFManagerForCharacter autv;

    public jls(SFManagerForCharacter sFManagerForCharacter) {
        this.autv = sFManagerForCharacter;
    }

    public SFGUID ehf() {
        return this.autk;
    }

    public int aqf() {
        return this.auhk;
    }

    public int oev() {
        return this.autl;
    }

    public int oew() {
        return this.autm;
    }

    public String oex() {
        return this.agoc;
    }

    public String getName() {
        return this.amo;
    }

    public int oey() {
        return this.autn;
    }

    public String[] kvv() {
        return this.agrm;
    }

    public int ava() {
        return this.auto;
    }

    public int oez() {
        return this.autp;
    }

    public int efk() {
        return this.autq;
    }

    public int kmb() {
        return this.autr;
    }

    public void dce(int n) {
        this.autr = n;
    }

    public int ofa() {
        return this.autt;
    }

    public void dcf(int n) {
        this.autt = n;
    }

    public int[] kwj() {
        return this.abam;
    }

    public void abv(int[] nArray) {
        this.abam = nArray;
    }

    public int[] kwk() {
        return this.aban;
    }

    public void abw(int[] nArray) {
        this.aban = nArray;
    }

    public int ofb() {
        return this.agod;
    }

    public void dcg(int n) {
        this.agod = n;
    }

    public SFRaceAlliance bbc() {
        if (this.agrm != null) {
            for (String string : this.agrm) {
                SFRaceAlliance sFRaceAlliance;
                if (string == null || (sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(SFDarkfallConstants.aaq(string))) == SFRaceAlliance.UNKNOWN) continue;
                return sFRaceAlliance;
            }
        }
        if (this.aban != null && this.aban.length > 0) {
            return SFRaceAlliance.getRaceAllianceFromRaceType(this.aban[0]);
        }
        return SFRaceAlliance.UNKNOWN;
    }

    public boolean isLawful() {
        if (this.ciyr) {
            return this.ajnr;
        }
        return this.auhk > 0;
    }

    public Set ofc() {
        SFRaceAlliance sFRaceAlliance = this.bbc();
        return sFRaceAlliance.getEligibleRaceTypesForClan(this.isLawful());
    }

    public jls ofd() {
        jls jls2 = new jls(this.autv);
        jls2.autk = this.autk;
        jls2.auhk = this.auhk;
        jls2.autl = this.autl;
        jls2.autm = this.autm;
        jls2.agoc = this.agoc;
        jls2.amo = this.amo;
        jls2.autn = this.autn;
        jls2.agrm = this.agrm;
        jls2.auto = this.auto;
        jls2.autp = this.autp;
        jls2.autq = this.autq;
        jls2.autr = this.autr;
        jls2.auts = this.auts;
        jls2.ajnr = this.ajnr;
        jls2.ciyr = this.ciyr;
        jls2.abam = this.abam;
        jls2.aban = this.aban;
        jls2.agod = this.agod;
        return jls2;
    }

    public boolean aab(jls jls2) {
        if (!jls2.autk.equals(this.autk)) {
            return false;
        }
        if (jls2.auhk != this.auhk) {
            return false;
        }
        if (jls2.autl != this.autl) {
            return false;
        }
        if (jls2.autm != this.autm) {
            return false;
        }
        if (!jls2.agoc.equals(this.agoc)) {
            return false;
        }
        if (!jls2.amo.equals(this.amo)) {
            return false;
        }
        if (jls2.autn != this.autn) {
            return false;
        }
        if (jls2.agrm != this.agrm) {
            return false;
        }
        if (jls2.auto != this.auto) {
            return false;
        }
        if (jls2.autp != this.autp) {
            return false;
        }
        if (jls2.autq != this.autq) {
            return false;
        }
        if (jls2.autr != this.autr) {
            return false;
        }
        if (jls2.auts != this.auts) {
            return false;
        }
        if (jls2.abam != this.abam) {
            return false;
        }
        if (jls2.aban != this.aban) {
            return false;
        }
        return jls2.agod == this.agod;
    }

    void reset() {
        this.autv.auqw.autk = SFGUID.DUMMY_GUID;
        this.autv.auqw.auhk = 200;
        this.autv.auqw.autl = 0;
        this.autv.auqw.autm = 0;
        this.autv.auqw.agoc = "";
        this.autv.auqw.amo = "";
        this.autv.auqw.autn = 0;
        this.autv.auqw.agrm = new String[0];
        this.autv.auqw.auto = -1;
        this.autv.auqw.autp = -1;
        this.autv.auqw.autq = -1;
        this.autv.auqw.autr = -1;
        this.autv.auqw.auts = -1;
        this.autv.auqw.abam = new int[0];
        this.autv.auqw.aban = new int[0];
        this.autv.auqw.agod = 0;
    }

    public boolean isValid() {
        return this.autk != null && !this.autk.equals(SFGUID.DUMMY_GUID);
    }
}

