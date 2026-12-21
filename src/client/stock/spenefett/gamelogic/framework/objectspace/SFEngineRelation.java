// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.objectspace;

import spenefett.gamelogic.framework.objectspace.SFEngineRelation$States;
import spenefett.util.SFGUID;

public class SFEngineRelation {
    public SFEngineRelation$States aafb = SFEngineRelation$States.AWAITING_CREATION;
    public int RelationType = 0;
    public SFGUID GUID = null;
    public SFGUID aok = null;
    public SFGUID ssa = null;
    public boolean gqp = false;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEngineRelation: ");
        stringBuilder.append("State=");
        stringBuilder.append((Object)this.aafb);
        stringBuilder.append(" RelationType=");
        stringBuilder.append(this.RelationType);
        stringBuilder.append(" GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" FromGUID=");
        stringBuilder.append(this.aok);
        stringBuilder.append(" ToGUID=");
        stringBuilder.append(this.ssa);
        return stringBuilder.toString();
    }
}

