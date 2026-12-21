// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFContextSession$States;
import spenefett.util.SFGUID;

public class llr {
    public SFContextSession$States lns = SFContextSession$States.IDLE;
    public SFGUID bp = null;
    public SFGUID aau = null;
    public int ResourceType = 0;
    public int bu = -1;
    public int[] jTQ = null;
    public boolean lnt = false;
    public boolean lnu = false;
    public boolean lnv = false;
    public hhj aPF = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFContextSession: MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" PhysicalObjectGUID=");
        stringBuilder.append(this.aau);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("'");
        if (this.jTQ != null) {
            stringBuilder.append(" Commands=[");
            int n2 = this.jTQ.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (i2 > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append((Object)SFContextConstants$ContextCommandTypes.getContextCommandType(this.jTQ[i2]));
            }
            stringBuilder.append("]");
        }
        return stringBuilder.toString();
    }
}

