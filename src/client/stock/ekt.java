// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public class ekt
extends ekv
implements ekp {
    private int nhn = -1;
    public int afmq = SFRaceAlliance.UNKNOWN.ordinal();

    ekt() {
        super(32769);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public boolean kox() {
        return true;
    }
}

