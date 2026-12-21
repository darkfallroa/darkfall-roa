// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bih
extends lxm {
    public SFGUID[] cue = null;
    public SFGUID[] cuf = null;

    bih() {
        super(18710);
    }

    public SFGUID[] Ny() {
        return this.cue;
    }

    public void d(SFGUID[] sFGUIDArray) {
        this.cue = sFGUIDArray;
    }

    public SFGUID[] Nz() {
        return this.cuf;
    }

    public void e(SFGUID[] sFGUIDArray) {
        this.cuf = sFGUIDArray;
    }
}

