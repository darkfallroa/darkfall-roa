// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFVector3;

public class lfz
extends hwv {
    private static final int lhW = 0;
    private static final int Iw = 1;
    private static final aan[] lhX = new aan[]{new aan("LSOResourceName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    private boolean Initialized;

    public lfz() {
        super(new ahr(lfz.class, hwv.iDE, "ChatProxyLocalStorageObject", eH, null));
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "lso_create", eab.eNT, lhX);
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
                int n3 = hsj.bvJ().getType(string2);
                if (n3 <= 0) {
                    dkh.c(5, "SFChatProxyForLocalStorageObject", "onChatCommand() Unknown resourcetype: " + string2);
                    return;
                }
                eyy eyy2 = (eyy)this.MessageDelegator.a(25857, this.getGUID(), bvd.cWR);
                eyy2.Position = new SFVector3(-10.0f, 0.5f, 9.0f);
                eyy2.Rotation = new jei();
                eyy2.ResourceType = n3;
                eyy2.dBa = false;
                this.MessageDelegator.w(eyy2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }
}

