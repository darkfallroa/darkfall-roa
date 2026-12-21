// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dhi
extends ckm {
    private String erm;
    private SFGUID GUID;
    private SFVector3 Position;
    private String dO;

    public dhi() {
        this.dHF = SFLevelObject$Types.SPAWN_POINT;
    }

    public String apO() {
        return this.erm;
    }

    public void gz(String string) {
        this.erm = string;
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

    @Override
    public String toString() {
        return this.dO;
    }
}

