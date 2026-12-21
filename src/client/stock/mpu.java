// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mpu {
    protected int bmvd;
    protected SFGUID afs = null;

    mpu() {
    }

    public int rne() {
        return this.bmvd;
    }

    public SFGUID qvt() {
        return this.afs;
    }

    public void blu(SFGUID sFGUID) {
        this.afs = sFGUID;
    }
}

