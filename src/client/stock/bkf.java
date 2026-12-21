// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class bkf
extends bja {
    private static final int khg = 0;
    private static final int khh = 1;
    private static final int khi = 2;
    private static final SFChatCommandParameter[] khj = new SFChatCommandParameter[]{new SFChatCommandParameter("Enable", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] khk = new SFChatCommandParameter[]{new SFChatCommandParameter("Enable", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final int khl = 0;
    private static final int khm = 0;
    private static final dao[] khn = new dao[0];
    private boolean Initialized;
    public static final bbf kho = new bbf(bkc.class, bja.jtu, "ChatProxyRenderReport", khn, null);

    public bkf() {
        super(kho);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "render_report_enable", nfb.bqdp, khj);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "level_report_enable", nfb.bqdp, khk);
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
                boolean bl = ((nek)objectArray[0]).rzh();
                assert (dbn.ibu() != null);
                dbn.ibu().aqa(bl);
                return;
            }
            case 1: {
                boolean bl = ((nek)objectArray[0]).rzh();
                assert (dbn.ibu() != null);
                dbn.ibu().aqb(bl);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            default: 
        }
        super.aab(n, object);
    }
}

