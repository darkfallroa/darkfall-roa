// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatProxyForMiddleware;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class bka {
    public String Name;
    public SFChatCommandParameter$TYPE kfe;
    public String kff;
    public boolean jqs;

    bka(SFChatProxyForMiddleware sFChatProxyForMiddleware, String string, SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE, String string2, boolean bl) {
        this.Name = string;
        this.kfe = sFChatCommandParameter$TYPE;
        this.kff = string2;
        this.jqs = bl;
    }

    public bka(SFChatProxyForMiddleware sFChatProxyForMiddleware, String string, SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE, String string2) {
        this.Name = string;
        this.kfe = sFChatCommandParameter$TYPE;
        this.kff = string2;
        this.jqs = false;
    }
}

