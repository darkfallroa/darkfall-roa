// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class hxw
extends hwv {
    private static final int iFw = 0;
    private static final int Iw = 1;
    private static final aan[] iFx = new aan[]{new aan("CreateVillage", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    public static final ahr iFy = new ahr(hxw.class, hwv.iDE, "ChatProxyPlayerVillage", eH, null);
    private boolean Initialized;

    public hxw() {
        super(iFy);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "village_create", eab.eNT, iFx);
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
                iwz iwz2 = (iwz)this.MessageDelegator.a(24321, this.getGUID(), bvd.cWL);
                iwz2.ezq = string2 + ".xml";
                this.MessageDelegator.w(iwz2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }
}

