// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFVector3;

public class qko {
    public static final double ckmw = 90.0;
    private final qkp ckmz;
    private final double ckna;
    private final double ckpa;
    private SFRaceAlliance ckpb = SFRaceAlliance.UNKNOWN;
    private double ckri = 0.0;
    private double ckss = 0.0;
    private boolean cktr = false;

    public static boolean aao(double d, double d2) {
        return d2 - d >= 90.0;
    }

    public static boolean abb(boolean bl, boolean bl2) {
        return bl && !bl2;
    }

    public qko(qkp qkp2, double d, double d2) {
        this.ckmz = qkp2;
        this.ckna = d;
        this.ckpa = d2;
    }

    public static boolean aac(SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl, boolean bl2) {
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        boolean bl3 = sFRaceAlliance2 == sFRaceAlliance && bl && !bl2;
        return !bl3;
    }

    public void aaa(double d, SFRaceAlliance sFRaceAlliance, boolean bl, SFVector3 sFVector3) {
        boolean bl2;
        boolean bl3 = bl2 = sFRaceAlliance != null && sFRaceAlliance != SFRaceAlliance.UNKNOWN && bl;
        if (!bl2 || sFRaceAlliance != this.ckpb) {
            this.reset();
            if (!bl2) {
                return;
            }
            this.ckpb = sFRaceAlliance;
            this.ckri = d;
            return;
        }
        if (!this.cktr) {
            if (d - this.ckri < this.ckna) {
                return;
            }
            this.cktr = true;
            this.ckss = d;
            this.ckmz.aaa(this.ckpb, sFVector3);
            return;
        }
        if (d - this.ckss >= this.ckpa) {
            this.ckss = d;
            this.ckmz.aaa(this.ckpb, sFVector3);
        }
    }

    public void reset() {
        if (this.cktr) {
            this.ckmz.wlm();
        }
        this.cktr = false;
        this.ckpb = SFRaceAlliance.UNKNOWN;
        this.ckri = 0.0;
        this.ckss = 0.0;
    }

    public boolean wll() {
        return this.cktr;
    }
}

