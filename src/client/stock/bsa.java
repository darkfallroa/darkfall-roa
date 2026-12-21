// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bsa {
    private final SFGUID mpb;
    private final int mpc;
    private float iwz = 0.0f;
    private float mpd = 0.0f;
    private double mpe = 0.0;

    public bsa(SFGUID sFGUID, int n) {
        this.mpb = sFGUID;
        this.mpc = n;
    }

    public void aab(float f, double d) {
        if (f == 0.0f) {
            return;
        }
        if (this.ado(d)) {
            this.iwz = 0.0f;
            this.mpd = 0.0f;
        }
        if (f < 0.0f) {
            this.iwz += f;
        } else if (f > 0.0f) {
            this.mpd += f;
        }
        this.mpe = d;
    }

    public float exn() {
        return this.iwz + this.mpd;
    }

    public boolean ado(double d) {
        return d > this.mpe + 60.0;
    }

    public SFGUID exo() {
        return this.mpb;
    }

    public int exp() {
        return this.mpc;
    }
}

