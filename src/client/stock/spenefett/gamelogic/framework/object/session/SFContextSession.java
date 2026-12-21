// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFContextSession$States;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class SFContextSession {
    public SFContextSession$States vqi = SFContextSession$States.IDLE;
    public SFGUID dho = null;
    public SFGUID nla = null;
    public int ResourceType = 0;
    public int nhn = -1;
    public int[] vqj = null;
    public boolean vqk = false;
    public boolean vql = false;
    public boolean vqm = false;
    public gkj vqn = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFContextSession: MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" PhysicalObjectGUID=");
        stringBuilder.append(this.nla);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("'");
        if (this.vqj != null) {
            stringBuilder.append(" Commands=[");
            int n = this.vqj.length;
            for (int i = 0; i < n; ++i) {
                if (i > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append((Object)SFContextConstants$ContextCommandTypes.getContextCommandType(this.vqj[i]));
            }
            stringBuilder.append("]");
        }
        return stringBuilder.toString();
    }
}

