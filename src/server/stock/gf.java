// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class gf
extends dox {
    public boolean kx;
    public int M;
    public goj[] ky;
    public dsy[] jZ;
    public ajb kz;
    public lwx kA;
    public lwx kB;
    public int kC = 1;
    public SFColorRGBA kD = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    public SFColorRGBA kE = new SFColorRGBA(1.0f, 1.0f, 1.0f);

    public String toString() {
        String string = "CharacterID = " + this.M;
        if (this.kz != null) {
            string = string + ", Skills [" + this.kz.aCq.length + "]";
        }
        if (this.jZ != null) {
            string = string + ", Attribs [" + this.jZ.length + "]";
        }
        if (this.kA != null && this.kA.lAa != null) {
            string = string + ", InvItems [" + this.kA.lAa.length + "]";
        }
        if (this.ky != null) {
            string = string + ", Features [" + this.ky.length + "].";
        }
        return string;
    }

    public goj[] ex() {
        return this.ky;
    }

    public void a(goj[] gojArray) {
        this.ky = gojArray;
    }

    public dsy[] ey() {
        return this.jZ;
    }

    public void a(dsy[] dsyArray) {
        this.jZ = dsyArray;
    }

    public ajb ez() {
        return this.kz;
    }

    public void a(ajb ajb2) {
        this.kz = ajb2;
    }

    public lwx eA() {
        return this.kA;
    }

    public void a(lwx lwx2) {
        this.kA = lwx2;
    }
}

