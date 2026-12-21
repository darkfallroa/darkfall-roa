// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.util.SFVector3;

public class evg
extends eum {
    public int agbo = -1;
    public String agbq = null;
    public String agbr = null;
    public SFVector3 agbs = null;
    public String agbt = null;
    public int agbu = -1;

    evg() {
        super(2316);
    }

    public SFChatConstants$ChatMessageTarget ksn() {
        return SFChatConstants$ChatMessageTarget.getValue(this.agbo);
    }

    public boolean kso() {
        return SFChatConstants$ChatMessageTarget.isOrdinalValid(this.agbo);
    }
}

