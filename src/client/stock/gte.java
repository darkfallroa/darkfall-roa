// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters_Newest;
import spenefett.util.SFGUID;

public class gte
extends gtp {
    public static final int ajuq = 0;
    public static final int ajur = 1;
    public static final int ajus = 2;
    public static final int ajut = 3;
    public static final int ajuu = 4;
    public static final int ajuv = 5;
    public static final int ajuw = 6;
    private int afnn = -1;
    private SFGUID lof = null;
    private String log = null;
    private int lnq = -1;
    private SFGUID lpz = null;
    private String lqa = null;
    private int abra = -1;
    private gtc ajux = null;
    private gtd ajuy = null;
    private bsu[] ajuz = null;
    private bst[] ajva = null;

    public int ktg() {
        return this.afnn;
    }

    public void ckf(int n) {
        this.afnn = n;
    }

    public SFGUID eip() {
        return this.lof;
    }

    public void amk(SFGUID sFGUID) {
        this.lof = sFGUID;
    }

    public String eiq() {
        return this.log;
    }

    public void ajr(String string) {
        this.log = string;
    }

    public int kyo() {
        return this.lnq;
    }

    public void avj(int n) {
        this.lnq = n;
    }

    public SFGUID kxp() {
        return this.lpz;
    }

    public void bgz(SFGUID sFGUID) {
        this.lpz = sFGUID;
    }

    public String lnx() {
        return this.lqa;
    }

    public void awj(String string) {
        this.lqa = string;
    }

    public Filters$ChallengeStatusFilters_Newest lny() {
        return Filters$ChallengeStatusFilters_Newest.getValueByOrdinal(this.abra);
    }

    public void aab(Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest) {
        this.abra = filters$ChallengeStatusFilters_Newest.ordinal();
    }

    public gtc lnz() {
        return this.ajux;
    }

    public void aaa(gtc gtc2) {
        this.ajux = gtc2;
    }

    public gtd loa() {
        return this.ajuy;
    }

    public void aaa(gtd gtd2) {
        this.ajuy = gtd2;
    }

    public bsu[] lob() {
        return this.ajuz;
    }

    public void aab(bsu[] bsuArray) {
        this.ajuz = bsuArray;
    }

    public bst[] loc() {
        return this.ajva;
    }

    public void aac(bst[] bstArray) {
        this.ajva = bstArray;
    }

    gte() {
        super(3605);
    }
}

