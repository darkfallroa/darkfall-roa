// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jjb
extends jac
implements hbm {
    public int ResourceType = 0;
    public boolean dBa = false;
    public SFVector3 Position = null;
    public jei Rotation = null;
    public String qo = null;
    private SFGUID cKV = null;
    private int bu = -1;

    jjb() {
        super(17411);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public boolean acP() {
        return this.dBa;
    }

    public void ep(boolean bl2) {
        this.dBa = bl2;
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

    public SFGUID getOSGUID() {
        return this.cKV;
    }

    public void kZ(SFGUID sFGUID) {
        this.cKV = sFGUID;
    }

    public String wC() {
        return this.qo;
    }

    public void ca(String string) {
        this.qo = string;
    }
}

