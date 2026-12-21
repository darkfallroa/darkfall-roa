// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class khv
extends ckl
implements hbm {
    private int ResourceType = 0;
    private int krU = 1;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private int bu = -1;
    private boolean krV = false;
    private boolean fhF = false;
    private boolean dBa = false;
    private SFGUID dBb = null;
    private int krW = -1;
    private int jMk = -1;
    public String Lf = null;
    public float Ld = 0.0f;

    khv() {
        super(8449);
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public int cbe() {
        return this.krU;
    }

    public void Hk(int n2) {
        this.krU = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public boolean aBr() {
        return this.fhF;
    }

    public void gM(boolean bl2) {
        this.fhF = bl2;
    }

    public boolean cbf() {
        return this.krV;
    }

    public void nH(boolean bl2) {
        this.krV = bl2;
    }

    public boolean acP() {
        return this.dBa;
    }

    public void ep(boolean bl2) {
        this.dBa = bl2;
    }

    public SFGUID acQ() {
        return this.dBb;
    }

    public void eu(SFGUID sFGUID) {
        this.dBb = sFGUID;
    }

    public int cbg() {
        return this.krW;
    }

    public void Hl(int n2) {
        this.krW = n2;
    }

    public int bSN() {
        return this.jMk;
    }

    public void FC(int n2) {
        this.jMk = n2;
    }
}

