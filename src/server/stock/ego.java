// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFEngineRelation$States;
import spenefett.util.SFGUID;

public class ego {
    public SFEngineRelation$States flu = SFEngineRelation$States.AWAITING_CREATION;
    public int RelationType = 0;
    public SFGUID GUID = null;
    public SFGUID gO = null;
    public SFGUID vj = null;
    public boolean qH = false;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEngineRelation: ");
        stringBuilder.append("State=");
        stringBuilder.append((Object)this.flu);
        stringBuilder.append(" RelationType=");
        stringBuilder.append(this.RelationType);
        stringBuilder.append(" GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" FromGUID=");
        stringBuilder.append(this.gO);
        stringBuilder.append(" ToGUID=");
        stringBuilder.append(this.vj);
        return stringBuilder.toString();
    }
}

