// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class mik
extends min {
    public static int ainy = 1;
    public static int ainz = 2;
    public static int aioa = 4;
    public static int aiob = 8;
    public static int aioc = 16;
    public static int aiod = 32;
    public static int aioe = 64;
    public static int aiof = 128;
    public static int aiog = 256;
    public static int aioh = 512;
    private int aioi = 0;
    private SFColorRGBA zvj = null;
    private SFColorRGBA zvk = null;
    private SFColorRGBA zvl = null;
    private SFColorRGBA zvm = null;
    private SFColorRGBA zvn = null;
    private float LerpFrequency = 0.0f;
    private SFColorRGBA zvo = null;
    private SFColorRGBA zvp = null;
    private SFColorRGBA zvq = null;
    private SFColorRGBA zvr = null;
    private boolean njs = false;

    mik() {
        this.clt(1540);
    }

    public int lfz() {
        return this.aioi;
    }

    public void cpr(int n) {
        this.aioi = n;
    }

    public SFColorRGBA jvz() {
        return this.zvj;
    }

    public void aap(SFColorRGBA sFColorRGBA) {
        this.zvj = sFColorRGBA;
    }

    public SFColorRGBA jwa() {
        return this.zvk;
    }

    public void aaq(SFColorRGBA sFColorRGBA) {
        this.zvk = sFColorRGBA;
    }

    public SFColorRGBA jwb() {
        return this.zvl;
    }

    public void aar(SFColorRGBA sFColorRGBA) {
        this.zvl = sFColorRGBA;
    }

    public SFColorRGBA jwc() {
        return this.zvm;
    }

    public void aas(SFColorRGBA sFColorRGBA) {
        this.zvm = sFColorRGBA;
    }

    public SFColorRGBA jwd() {
        return this.zvn;
    }

    public void aat(SFColorRGBA sFColorRGBA) {
        this.zvn = sFColorRGBA;
    }

    public float getLerpFrequency() {
        return this.LerpFrequency;
    }

    public void setLerpFrequency(float f) {
        this.LerpFrequency = f;
    }

    public SFColorRGBA jwe() {
        return this.zvo;
    }

    public void aau(SFColorRGBA sFColorRGBA) {
        this.zvo = sFColorRGBA;
    }

    public SFColorRGBA jwf() {
        return this.zvp;
    }

    public void aav(SFColorRGBA sFColorRGBA) {
        this.zvp = sFColorRGBA;
    }

    public SFColorRGBA jwg() {
        return this.zvq;
    }

    public void aaw(SFColorRGBA sFColorRGBA) {
        this.zvq = sFColorRGBA;
    }

    public SFColorRGBA jwh() {
        return this.zvr;
    }

    public void aax(SFColorRGBA sFColorRGBA) {
        this.zvr = sFColorRGBA;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }
}

