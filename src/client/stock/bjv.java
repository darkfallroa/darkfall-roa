// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gamelogic.message.input.SFMessageInputBindResponse;

public class bjv
extends bja {
    private static final int kdv = 0;
    protected static final int kdw = 1;
    protected static final int kdx = 0;
    private static final dao[] kdy = new dao[0];
    public static final bbf kdz = new bbf(bjv.class, bja.jtu, "ChatProxyForInput", kdy, null);
    private static final SFChatCommandParameter[] kea = new SFChatCommandParameter[]{new SFChatCommandParameter("key", SFChatCommandParameter$TYPE.STRING, false, nfb.bqib), new SFChatCommandParameter("command", SFChatCommandParameter$TYPE.STRING, true, nfb.bqic)};
    private final ndf keb = new bjw(this);
    private boolean Initialized;

    public bjv() {
        super(kdz);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                String string2 = (String)objectArray[0];
                String string3 = objectArray.length > 1 ? (String)objectArray[1] : null;
                this.jua.btqb.aah(fst.aaa(this.jua.btqa, string2, string3));
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        super.aab(n, object);
    }

    private void ahp(boolean bl) {
        this.jua.btpz.aab(bl, SFMessageInputBindResponse.class, this.keb);
        if (bl) {
            this.aaa(SFPlayerAccessLevelType.PLAYER, 0, "bind", nfb.bqia, kea);
        } else {
            this.dta();
        }
    }
}

