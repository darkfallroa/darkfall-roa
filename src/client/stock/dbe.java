// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dbe {
    private SFGUID cxi;
    private int AttributeType;
    private float AttributeValue;

    public dbe() {
    }

    public dbe(SFGUID sFGUID, int n, float f) {
        this.cxi = sFGUID;
        this.AttributeType = n;
        this.AttributeValue = f;
    }

    public SFGUID aoi() {
        return this.cxi;
    }

    public void abj(SFGUID sFGUID) {
        this.cxi = sFGUID;
    }

    public int cdo() {
        return this.AttributeType;
    }

    public void ani(int n) {
        this.AttributeType = n;
    }

    public float iae() {
        return this.AttributeValue;
    }

    public void ajt(float f) {
        this.AttributeValue = f;
    }
}

