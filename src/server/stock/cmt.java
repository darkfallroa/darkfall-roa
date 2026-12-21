// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.util.SFVector3;

public class cmt
extends ewr {
    public int dNi = -1;
    public String dNj = null;
    public String dNk = null;
    public SFVector3 dNl = null;
    public String dNm = null;
    public int dNn = -1;

    cmt() {
        super(2316);
    }

    public SFChatConstants$ChatMessageTarget ahz() {
        return SFChatConstants$ChatMessageTarget.getValue(this.dNi);
    }

    public boolean ahA() {
        return SFChatConstants$ChatMessageTarget.isOrdinalValid(this.dNi);
    }
}

