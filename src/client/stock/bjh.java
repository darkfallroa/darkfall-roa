// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;

public class bjh
extends bja {
    private static final int jwp = 0;
    private static final int jwq = 1;
    private static final int jwr = 2;
    private static final int jws = 0;
    private static final int jwt = 0;
    private static final dao[] jwu = new dao[0];
    private boolean Initialized;

    public bjh() {
        super(new bbf(bkc.class, bja.jtu, "ChatProxyCharacter", jwu, null));
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.TRAINEE, 0, "char_enable_sprint_hack", nfb.bqdp, new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.TRAINEE, 1, "char_disable_sprint_hack", nfb.bqdp, new SFChatCommandParameter[0]);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                cnx.qjo = true;
                break;
            }
            case 1: {
                cnx.qjo = false;
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }
}

