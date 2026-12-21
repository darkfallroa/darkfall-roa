// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class epw
extends eqe {
    public int ResourceType = 0;
    public int nfb = 0;
    public SFVector3 Position = null;
    public nir Rotation = null;
    public String ont = null;
    public float jhb = 0.0f;
    public SFGUID ste;
    public boolean aftc = false;
    public ghb aftd = null;
    private int puc = 0;
    private int afte = 0;

    epw() {
        super(3073);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int ggu() {
        return this.puc;
    }

    public void cja(int n) {
        this.puc = n;
    }

    public int kqx() {
        return this.afte;
    }

    public void cjb(int n) {
        this.afte = n;
    }

    public int kqy() {
        return this.nfb;
    }

    public void cjc(int n) {
        this.nfb = n;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }
}

