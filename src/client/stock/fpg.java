// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fpg
extends fpi
implements ekp {
    private int ResourceType = 0;
    private boolean afsg = false;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private SFGUID afuh = null;
    private int nhn = -1;

    fpg() {
        super(19201);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public boolean kqg() {
        return this.afsg;
    }

    public void avn(boolean bl) {
        this.afsg = bl;
    }

    public SFGUID kqz() {
        return this.afuh;
    }

    public void bgj(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

