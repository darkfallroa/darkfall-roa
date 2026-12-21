// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bjz
extends bja {
    private static final int kex = 0;
    private static final int key = 1;
    private static final SFChatCommandParameter[] kez = new SFChatCommandParameter[]{new SFChatCommandParameter("LSOResourceName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final dao[] kfa = new dao[0];
    private boolean Initialized;

    public bjz() {
        super(new bbf(bjz.class, bja.jtu, "ChatProxyLocalStorageObject", kfa, null));
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "lso_create", nfb.bqdp, kez);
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
                    nhv.aav(5, "SFChatProxyForLocalStorageObject", "onChatCommand() Unknown resourcetype: " + string2);
                    return;
                }
                gaa gaa2 = (gaa)this.MessageDelegator.aap(25857, this.getGUID(), net.bpbb);
                gaa2.Position = new SFVector3(-10.0f, 0.5f, 9.0f);
                gaa2.Rotation = new nir();
                gaa2.ResourceType = n2;
                gaa2.afsg = false;
                this.MessageDelegator.abd(gaa2);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }
}

