// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class dux {
    private SFColorRGBA quz = SFColorRGBA.BRIGHT_WHITE;
    private float Power = 0.0f;
    private float zmy = 1.0f;

    public dux() {
    }

    public dux(dux dux2) {
        if (dux2 != null) {
            this.zmy = dux2.zmy;
            this.Power = dux2.Power;
            this.quz = new SFColorRGBA(dux2.quz);
        } else {
            nhv.aav(4, this.getClass().getName(), "getMultiplyer() : Value was null!");
            assert (false);
        }
    }

    public SFColorRGBA gvs() {
        return this.quz;
    }

    public void aak(SFColorRGBA sFColorRGBA) {
        this.quz = sFColorRGBA;
    }

    public float ghz() {
        return this.Power;
    }

    public void abu(float f) {
        this.Power = f;
    }

    public float jsq() {
        return this.zmy;
    }

    public void aph(float f) {
        this.zmy = f;
    }

    public String toString() {
        return "[Power = " + this.Power + ", Color = " + String.valueOf(this.quz) + ", Multiplyer = " + this.zmy + "]";
    }
}

