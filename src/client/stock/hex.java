// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hex
extends hez
implements ekp {
    private int nhn = -1;
    private boolean afsg = false;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private String akmj = null;
    private boolean akmk = true;
    private SFGUID afuh = null;

    hex() {
        super(20225);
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

    public String lre() {
        return this.akmj;
    }

    public void aws(String string) {
        this.akmj = string;
    }

    public boolean lrf() {
        return this.akmk;
    }

    public void azk(boolean bl) {
        this.akmk = bl;
    }
}

