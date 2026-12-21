// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class gjm
extends hwv {
    private static final int hpS = 0;
    private static final int hpT = 1;
    private static final int Iw = 2;
    private static final aan[] hpU = new aan[]{new aan("Enable", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final aan[] hpV = new aan[]{new aan("Enable", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final int dGh = 0;
    private static final int dwr = 0;
    private static final ezp[] eH = new ezp[0];
    private boolean Initialized;
    public static final ahr hpW = new ahr(fwx.class, hwv.iDE, "ChatProxyRenderReport", eH, null);

    public gjm() {
        super(hpW);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "render_report_enable", eab.eNT, hpU);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "level_report_enable", eab.eNT, hpV);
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
                boolean bl2 = ((hnz)objectArray[0]).booleanValue();
                assert (bxl.YA() != null);
                bxl.YA().dP(bl2);
                return;
            }
            case 1: {
                boolean bl3 = ((hnz)objectArray[0]).booleanValue();
                assert (bxl.YA() != null);
                bxl.YA().dQ(bl3);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            default: 
        }
        super.b(n2, object);
    }
}

