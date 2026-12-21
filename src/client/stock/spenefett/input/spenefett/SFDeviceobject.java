// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.spenefett;

import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.input.spenefett.SFDeviceobject$TYPE;

public abstract class SFDeviceobject {
    protected static final llk beeq = llk.bdbh;
    public final SFDeviceDirectInput beer;
    public final SFDeviceobject$TYPE bees;
    public final String beet;
    public final nlg beeu;
    public final int beev;
    public final ndf beew;

    public SFDeviceobject(SFDeviceDirectInput sFDeviceDirectInput, SFDeviceobject$TYPE sFDeviceobject$TYPE, String string, nlg nlg2, int n, ndf ndf2) {
        this.beer = sFDeviceDirectInput;
        this.bees = sFDeviceobject$TYPE;
        this.beet = string;
        this.beeu = nlg2;
        this.beev = n;
        this.beew = ndf2;
    }

    public final void aje(int n, int n2) {
        this.ajf(n, n2);
    }

    public final lmz[] qkg() {
        return this.qkh();
    }

    protected abstract lmz[] qkh();

    public abstract void ajf(int var1, int var2);
}

