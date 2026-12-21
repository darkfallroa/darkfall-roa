// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fql
extends fqo
implements ekp {
    private int ResourceType = 0;
    private int ahym = 1;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private int nhn = -1;
    private boolean ahyn = false;
    private boolean psh = false;
    private boolean afsg = false;
    private SFGUID afuh = null;
    private int ahyo = -1;
    private int ahyp = -1;
    public String ont = null;
    public float jhb = 0.0f;

    fql() {
        super(8449);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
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

    public int lcw() {
        return this.ahym;
    }

    public void coq(int n) {
        this.ahym = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public boolean gfr() {
        return this.psh;
    }

    public void and(boolean bl) {
        this.psh = bl;
    }

    public boolean lcx() {
        return this.ahyn;
    }

    public void axa(boolean bl) {
        this.ahyn = bl;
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

    public int lcy() {
        return this.ahyo;
    }

    public void cor(int n) {
        this.ahyo = n;
    }

    public int lcz() {
        return this.ahyp;
    }

    public void cos(int n) {
        this.ahyp = n;
    }
}

