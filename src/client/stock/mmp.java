// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mmp
extends mnf {
    private float bmhe = 0.1f;
    private SFGUID bmhf = null;
    private float bmhg = 5.0f;

    public mmp() {
        this.clt(548);
    }

    public float rjo() {
        return this.bmhe;
    }

    public void axg(float f) {
        this.bmhe = f;
    }

    public float rjp() {
        return this.bmhg;
    }

    public void axh(float f) {
        this.bmhg = f;
    }

    public SFGUID rjq() {
        return this.bmhf;
    }

    public void bmj(SFGUID sFGUID) {
        this.bmhf = sFGUID;
    }
}

