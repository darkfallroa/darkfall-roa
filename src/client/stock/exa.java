// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public class exa
extends ewy
implements ekp {
    private int nhn = -1;
    private int afmq = -1;

    exa() {
        super(18755);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int ktn() {
        return this.afmq;
    }

    public void ckj(int n) {
        this.afmq = n;
    }

    public void kto() {
        this.afmq = SFRaceAlliance.UNKNOWN.ordinal();
    }

    public boolean isValid() {
        return SFRaceAlliance.getRaceAllianceFromOrdinal(this.afmq) != null;
    }

    public boolean ktp() {
        return this.afmq == SFRaceAlliance.UNKNOWN.ordinal();
    }
}

