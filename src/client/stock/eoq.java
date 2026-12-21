// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eoq
extends epb
implements ekp {
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position = null;
    public nir Rotation = null;
    public String gao = null;
    private SFGUID pdx = null;
    private int nhn = -1;

    eoq() {
        super(17411);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public boolean kqg() {
        return this.afsg;
    }

    public void avn(boolean bl) {
        this.afsg = bl;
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

    public SFGUID kqh() {
        return this.pdx;
    }

    public void bgf(SFGUID sFGUID) {
        this.pdx = sFGUID;
    }

    public String bvv() {
        return this.gao;
    }

    public void aeo(String string) {
        this.gao = string;
    }
}

