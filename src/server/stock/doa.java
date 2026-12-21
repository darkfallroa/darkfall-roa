// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.spenefett.SFDeviceobject$TYPE;

public abstract class doa {
    protected static final hlf gJ = hlf.ioy;
    public final fsu exr;
    public final SFDeviceobject$TYPE exs;
    public final String Name;
    public final hbe bkL;
    public final int dG;
    public final aps baI;

    public doa(fsu fsu2, SFDeviceobject$TYPE sFDeviceobject$TYPE, String string, hbe hbe2, int n2, aps aps2) {
        this.exr = fsu2;
        this.exs = sFDeviceobject$TYPE;
        this.Name = string;
        this.bkL = hbe2;
        this.dG = n2;
        this.baI = aps2;
    }

    public final void at(int n2, int n3) {
        this.m(n2, n3);
    }

    public final lgq[] arE() {
        return this.ls();
    }

    protected abstract lgq[] ls();

    protected abstract void m(int var1, int var2);
}

