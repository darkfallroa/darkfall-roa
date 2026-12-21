// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFGUID;

public class SFChatCommand {
    public final SFPlayerAccessLevelType jqi;
    public final int jqj;
    public final String jqk;
    public final nlg jql;
    public final SFGUID jqm;
    public final bii[] jqn;

    public SFChatCommand(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, nlg nlg2, SFGUID sFGUID, bii ... biiArray) {
        this.jqi = sFPlayerAccessLevelType;
        this.jqj = n;
        this.jqk = string.toLowerCase();
        this.jql = nlg2;
        this.jqm = sFGUID;
        this.jqn = biiArray == null ? new bii[0] : biiArray;
        boolean bl = false;
        for (int i = 0; i < this.jqn.length; ++i) {
            if (!bl && this.jqn[i].jqs) {
                bl = true;
                continue;
            }
            if (bl && !this.jqn[i].jqs) assert (false) : "Optional parameters cannot be followed by nonoptional";
        }
    }

    public SFChatCommand(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, nlg nlg2, SFGUID sFGUID) {
        this.jqi = sFPlayerAccessLevelType;
        this.jqj = n;
        this.jqk = string.toLowerCase();
        this.jql = nlg2;
        this.jqm = sFGUID;
        this.jqn = new bii[0];
    }
}

