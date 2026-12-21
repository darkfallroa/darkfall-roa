// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class cpc
extends hwv {
    private static final int dSo = 0;
    private static final int Iw = 1;
    private static final aan[] dSp = new aan[]{new aan("Create Trade Route System", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    public static final ahr dSq = new ahr(cpc.class, hwv.iDE, "ChatProxyTradeRouteSystem", eH, null);
    private boolean Initialized;

    public cpc() {
        super(dSq);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "traderoute_system_create", eab.eNT, dSp);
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
                fdf fdf2 = (fdf)this.MessageDelegator.a(25601, this.getGUID(), bvd.cWQ);
                fdf2.eHW = string2 + ".xml";
                this.MessageDelegator.w(fdf2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25602: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

