// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Timer;
import java.util.TimerTask;

public class jjj {
    public static final hhq augx = hhq.akxy;
    private kay augy;
    private Timer augz;
    private long auha = System.currentTimeMillis();
    private long auhb;
    private boolean auhc;

    public jjj(long l, boolean bl, kay kay2) {
        if (kay2 != null) {
            this.augy = kay2;
            this.auhb = l;
            this.auhc = bl;
            this.augz = new Timer();
            this.augz.schedule((TimerTask)new jjk(this), this.auhb, this.auhb);
        }
    }

    void nye() {
        this.auha = System.currentTimeMillis();
        if (this.augy instanceof jgg) {
            ((jgg)this.augy).nvm();
        }
        if (!this.auhc) {
            this.augz.cancel();
        }
    }

    public void nyf() {
        if (this.augz != null) {
            this.augz.cancel();
        }
    }

    public void nyg() {
        this.nyf();
        this.augz = null;
        this.augz = new Timer();
        this.augz.schedule((TimerTask)new jjl(this), this.auhb, this.auhb);
    }

    private float nyh() {
        if (this.augz != null) {
            long l = System.currentTimeMillis();
            long l2 = this.auha + this.auhb;
            float f = l / l2;
            return f;
        }
        return 0.0f;
    }
}

