// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.chat;

import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class SFChatCommandParameter
implements Cloneable {
    public String Name;
    public SFChatCommandParameter$TYPE kfe;
    public boolean jqs;
    public nlg arz;

    public SFChatCommandParameter(String string, SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE, boolean bl, nlg nlg2) {
        assert (string != null);
        assert (sFChatCommandParameter$TYPE != null);
        assert (nlg2 != null);
        this.Name = string;
        this.kfe = sFChatCommandParameter$TYPE;
        this.jqs = bl;
        this.arz = nlg2;
    }

    public String toString() {
        return null;
    }
}

