// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class git
extends ckm {
    private SFGUID GUID;
    private SFVector3 Position;
    private SFVector3 Rotation;
    private String dO;

    public git() {
        this.dHF = SFLevelObject$Types.INTERACTION;
    }

    public String bi() {
        return this.dO;
    }

    public void m(String string) {
        this.dO = string;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    @Override
    public String toString() {
        return this.dO;
    }
}

