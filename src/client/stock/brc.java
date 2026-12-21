// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;

public class brc {
    private final int mjd;
    private final int mje;
    private final String mjf;
    private final String mjg;
    private int gof;
    private SFDuelMemberStatus dxl;

    public brc(int n, int n2, String string, String string2, int n3, SFDuelMemberStatus sFDuelMemberStatus) {
        this.mjd = n;
        this.mje = n2;
        this.mjf = string;
        this.mjg = string2;
        this.gof = n3;
        this.dxl = sFDuelMemberStatus;
    }

    public int cau() {
        return this.mjd;
    }

    public int getResourceType() {
        return this.mje;
    }

    public String euy() {
        return this.mjf + " " + this.mjg;
    }

    public int cav() {
        return this.gof;
    }

    public SFDuelMemberStatus euz() {
        return this.dxl;
    }

    public void alt(int n) {
        this.gof = n;
    }

    public void aaa(SFDuelMemberStatus sFDuelMemberStatus) {
        this.dxl = sFDuelMemberStatus;
    }
}

