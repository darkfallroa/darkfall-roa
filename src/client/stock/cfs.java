// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class cfs
extends SFLevelObject {
    private SFVector3 Position;
    private SFVector3 Rotation;
    private String ResourceName;
    private String Name;

    public cfs() {
        this.ouk = SFLevelObject$Types.BINDSTONE;
    }

    public String getResourceName() {
        return this.ResourceName;
    }

    public void setResourceName(String string) {
        this.ResourceName = string;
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

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    @Override
    public String toString() {
        return this.Name;
    }
}

