// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lnk
extends kjj
implements hbm {
    private int bu = -1;
    private boolean dBa = false;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private String loo = null;
    private boolean lop = true;
    private SFGUID dBb = null;

    lnk() {
        super(20225);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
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

    public String cnG() {
        return this.loo;
    }

    public void rR(String string) {
        this.loo = string;
    }

    public boolean cnH() {
        return this.lop;
    }

    public void pa(boolean bl2) {
        this.lop = bl2;
    }
}

