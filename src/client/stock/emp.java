// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class emp
extends emh
implements ekp {
    private int nhn = -1;
    private int afoz = 0;
    private int pti = 0;
    private int dak = 0;
    private boolean afpa = false;

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFPlayerAccessLevelType kpd() {
        return SFPlayerAccessLevelType.getAccessLevelType(this.afoz);
    }

    public void aae(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.afoz = sFPlayerAccessLevelType.ordinal();
    }

    public int kpe() {
        return this.pti;
    }

    public void cia(int n) {
        this.pti = n;
    }

    public int aqf() {
        return this.dak;
    }

    public void afb(int n) {
        this.dak = n;
    }

    public boolean kpg() {
        return this.afpa;
    }

    public void avh(boolean bl) {
        this.afpa = bl;
    }

    emp() {
        super(23305);
    }
}

