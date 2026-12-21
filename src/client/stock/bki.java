// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bki
extends bja {
    private static final int kpv = 0;
    private static final int kpw = 1;
    private static final SFChatCommandParameter[] kpx = new SFChatCommandParameter[]{new SFChatCommandParameter("CreateSlotMachine", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final dao[] kpy = new dao[0];
    public static final bbf kpz = new bbf(bki.class, bja.jtu, "ChatProxySlotMachine", kpy, null);
    private boolean Initialized;

    public bki() {
        super(kpz);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "slotmachine_create", nfb.bqdp, kpx);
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
                int n2 = SFGamelogicInfo.sby().arm(string2);
                if (n2 <= 0) {
                    nhv.aav(5, "SFChatProxyForSlotMachines", "onChatCommand() Unknown resourcetype: " + string2);
                    return;
                }
                grt grt2 = (grt)this.MessageDelegator.aap(26113, this.getGUID(), net.bpbc);
                grt2.Position = new SFVector3(-10.0f, 0.5f, 9.0f);
                grt2.Rotation = new nir();
                grt2.ResourceType = n2;
                grt2.afsg = false;
                this.MessageDelegator.abd(grt2);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }
}

