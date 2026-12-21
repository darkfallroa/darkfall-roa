// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.util.SFGUID;

class biu
implements Comparable {
    public SFGUID jru;
    public int jrv;
    public String Name;
    public nlg arz;
    public SFChatCommandParameter[] jrw;
    static final /* synthetic */ boolean jrx;

    public biu(SFGUID sFGUID, int n, String string, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        if (!jrx && sFGUID == null) {
            throw new AssertionError();
        }
        if (!jrx && string == null) {
            throw new AssertionError();
        }
        if (!jrx && nlg2 == null) {
            throw new AssertionError();
        }
        if (!jrx && sFChatCommandParameterArray == null) {
            throw new AssertionError();
        }
        if (!jrx && !bim.aaa(sFChatCommandParameterArray)) {
            throw new AssertionError();
        }
        this.jru = sFGUID;
        this.jrv = n;
        this.Name = string;
        this.arz = nlg2;
        this.jrw = sFChatCommandParameterArray;
    }

    public int aaa(biu biu2) {
        return this.Name.compareTo(biu2.Name);
    }

    public String toString() {
        return null;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((biu)object);
    }

    static {
        jrx = !bim.class.desiredAssertionStatus();
    }
}

