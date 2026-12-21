// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mkz
extends mlk {
    public static final int blxi = 1;
    public static final int blxj = 2;
    public static final int blxk = 4;
    public static final int blxl = 8;
    public static final int blxm = 16;
    public static final int blxn = 32;
    public static final int blxo = 64;
    private int blxp = 0;
    private SFVector3 blxq = null;
    private nir blxr = null;
    private boolean Enabled = true;

    mkz() {
        this.clt(774);
    }

    public int rho() {
        return this.blxp;
    }

    public void drm(int n) {
        this.blxp = n;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl) {
        this.Enabled = bl;
    }

    public SFVector3 rhp() {
        return this.blxq;
    }

    public void aik(SFVector3 sFVector3) {
        this.blxq = sFVector3;
    }

    public nir rhq() {
        return this.blxr;
    }

    public void acj(nir nir2) {
        this.blxr = nir2;
    }
}

