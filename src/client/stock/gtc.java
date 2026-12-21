// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters_Newest;
import spenefett.util.SFGUID;

public class gtc {
    private SFGUID aasf = null;
    private String aasg = null;
    private int lup = -1;
    private SFGUID loc = null;
    private String aasj = null;
    private int lpa = 0;
    private int loa = 0;
    private int ajum = -1;
    private int aasn = 0;

    public SFGUID kfp() {
        return this.aasf;
    }

    public void bgu(SFGUID sFGUID) {
        this.aasf = sFGUID;
    }

    public String kfq() {
        return this.aasg;
    }

    public void awe(String string) {
        this.aasg = string;
    }

    public int eox() {
        return this.lup;
    }

    public void cmo(int n) {
        this.lup = n;
    }

    public SFGUID eim() {
        return this.loc;
    }

    public void biw(SFGUID sFGUID) {
        this.loc = sFGUID;
    }

    public String kft() {
        return this.aasj;
    }

    public void awf(String string) {
        this.aasj = string;
    }

    public int eja() {
        return this.lpa;
    }

    public void avr(int n) {
        this.lpa = n;
    }

    public int eil() {
        return this.loa;
    }

    public void avk(int n) {
        this.loa = n;
    }

    public Filters$ChallengeStatusFilters_Newest lnt() {
        return Filters$ChallengeStatusFilters_Newest.getValueByOrdinal(this.ajum);
    }

    public void aaa(Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest) {
        this.ajum = filters$ChallengeStatusFilters_Newest.ordinal();
    }

    public int kfx() {
        return this.aasn;
    }

    public void cmi(int n) {
        this.aasn = n;
    }
}

