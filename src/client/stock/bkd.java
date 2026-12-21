// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class bkd
extends bja {
    private static final int kgf = 0;
    private static final int kgg = 1;
    private static final SFChatCommandParameter[] kgh = new SFChatCommandParameter[]{new SFChatCommandParameter("CreateVillage", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final dao[] kgi = new dao[0];
    public static final bbf kgj = new bbf(bkd.class, bja.jtu, "ChatProxyPlayerVillage", kgi, null);
    private boolean Initialized;

    public bkd() {
        super(kgj);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "village_create", nfb.bqdp, kgh);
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
                gkw gkw2 = (gkw)this.MessageDelegator.aap(24321, this.getGUID(), net.bpar);
                gkw2.szn = string2 + ".xml";
                this.MessageDelegator.abd(gkw2);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }
}

