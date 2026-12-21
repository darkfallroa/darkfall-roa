// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class fnk
extends hwv {
    private static final int gjj = 0;
    private static final int Iw = 1;
    private static final aan[] gjk = new aan[]{new aan("Create Sea Fortress", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    public static final ahr gjl = new ahr(fnk.class, hwv.iDE, "ChatProxyFortressSystem", eH, null);
    private boolean Initialized;

    public fnk() {
        super(gjl);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "fortress_sea_create", eab.eNT, gjk);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 0: {
                assert (objectArray.length == 1) : objectArray.length;
                String string2 = (String)objectArray[0];
                hss hss2 = (hss)this.MessageDelegator.a(24833, this.getGUID(), bvd.cWN);
                hss2.iyy = string2 + ".xml";
                this.MessageDelegator.w(hss2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24834: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

