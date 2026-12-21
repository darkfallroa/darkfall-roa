// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public class ezt
extends fbh
implements ekp {
    int nhn = -1;
    public String agnd = null;
    public int agne = SFRaceAlliance.UNKNOWN.ordinal();
    public boolean agnf = false;

    ezt() {
        super(13963);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }
}

