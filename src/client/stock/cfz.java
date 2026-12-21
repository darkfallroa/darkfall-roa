// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cfz
extends SFLevelObject {
    private String ouw;
    private SFGUID GUID;
    private SFVector3 Position;
    private String oum;

    public cfz() {
        this.ouk = SFLevelObject$Types.SPAWN_POINT;
    }

    public String fut() {
        return this.ouw;
    }

    public void amf(String string) {
        this.ouw = string;
    }

    public String fum() {
        return this.oum;
    }

    public void amd(String string) {
        this.oum = string;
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

    @Override
    public String toString() {
        return this.oum;
    }
}

