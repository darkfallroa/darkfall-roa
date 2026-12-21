// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;

public class brj {
    private int mlt;
    private SFEnvironmentObjectTypes mlu;
    private int mlv;
    private int mlw;
    private boolean mlx = true;
    private Object mly;
    private Object mlz;
    private Object mma;

    public final int ewo() {
        return this.mlw;
    }

    public final void axt(int n) {
        this.mlw = n;
    }

    public final Object ewp() {
        return this.mlz;
    }

    public final void aal(Object object) {
        this.mlz = object;
    }

    public final int ewq() {
        return this.mlt;
    }

    public final void axu(int n) {
        this.mlt = n;
    }

    public final int ewr() {
        return this.mlv;
    }

    public final void axv(int n) {
        this.mlv = n;
    }

    public final Object ews() {
        return this.mly;
    }

    public final void aam(Object object) {
        this.mly = object;
    }

    public SFEnvironmentObjectTypes ewt() {
        return this.mlu;
    }

    public int ewu() {
        return this.mlu.ordinal() << 16 | this.mlt;
    }

    public void aab(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        this.mlu = sFEnvironmentObjectTypes;
    }

    public String toString() {
        return "Env = " + String.valueOf((Object)this.mlu) + ", Property = " + this.mlt + ", StartTime = " + this.mlv + ", StartValue = " + String.valueOf(this.mly) + ", EndValue = " + String.valueOf(this.mlz);
    }

    public boolean ewv() {
        return this.mlx;
    }

    public void aji(boolean bl) {
        this.mlx = bl;
    }

    public Object eww() {
        return this.mma;
    }

    public void aan(Object object) {
        this.mma = object;
    }
}

