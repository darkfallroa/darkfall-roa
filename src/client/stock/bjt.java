// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class bjt
extends bja {
    private static final int kda = 0;
    private static final int kdb = 1;
    private static final SFChatCommandParameter[] kdc = new SFChatCommandParameter[]{new SFChatCommandParameter("Create Sea Fortress", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final dao[] kdd = new dao[0];
    public static final bbf kde = new bbf(bjt.class, bja.jtu, "ChatProxyFortressSystem", kdd, null);
    private boolean Initialized;

    public bjt() {
        super(kde);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "fortress_sea_create", nfb.bqdp, kdc);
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
                assert (objectArray.length == 1) : objectArray.length;
                String string2 = (String)objectArray[0];
                fmx fmx2 = (fmx)this.MessageDelegator.aap(24833, this.getGUID(), net.bpat);
                fmx2.ahnk = string2 + ".xml";
                this.MessageDelegator.abd(fmx2);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24834: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

