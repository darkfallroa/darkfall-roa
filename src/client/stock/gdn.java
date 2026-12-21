// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class gdn
extends gcy {
    public static final int aivv = 1;
    public static final int aivw = 2;
    public static final int aivx = 4;
    public static final int aivy = 8;
    private int aivz;
    private SFColorRGBA quz;
    private float Power;
    private float hlv;

    gdn() {
        super(1032);
    }

    public float lhz() {
        return this.hlv;
    }

    public void arz(float f) {
        this.hlv = f;
    }

    public float ghz() {
        return this.Power;
    }

    public void abu(float f) {
        this.Power = f;
    }

    public SFColorRGBA gvs() {
        return this.quz;
    }

    public void aak(SFColorRGBA sFColorRGBA) {
        this.quz = sFColorRGBA;
    }

    public int lia() {
        return this.aivz;
    }

    public void cqq(int n) {
        this.aivz = n;
    }
}

