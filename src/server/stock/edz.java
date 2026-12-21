// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFVector3;

public class edz
extends hwv {
    private static final int fgg = 0;
    private static final int Iw = 1;
    private static final aan[] fgh = new aan[]{new aan("CreateSlotMachine", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    public static final ahr fgi = new ahr(edz.class, hwv.iDE, "ChatProxySlotMachine", eH, null);
    private boolean Initialized;

    public edz() {
        super(fgi);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "slotmachine_create", eab.eNT, fgh);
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
                    dkh.c(5, "SFChatProxyForSlotMachines", "onChatCommand() Unknown resourcetype: " + string2);
                    return;
                }
                dkw dkw2 = (dkw)this.MessageDelegator.a(26113, this.getGUID(), bvd.cWS);
                dkw2.Position = new SFVector3(-10.0f, 0.5f, 9.0f);
                dkw2.Rotation = new jei();
                dkw2.ResourceType = n3;
                dkw2.dBa = false;
                this.MessageDelegator.w(dkw2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }
}

