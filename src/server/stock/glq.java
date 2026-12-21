// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class glq
extends fbv
implements hbm {
    private int ResourceType = 0;
    private boolean dBa = false;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private SFGUID dBb = null;
    private int bu = -1;

    glq() {
        super(19201);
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

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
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
}

