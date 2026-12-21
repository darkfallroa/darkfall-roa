// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.gui.SFMessageGuiPersist$DIRECTION;

public class kgk
extends hwv {
    private static final int kqS = 0;
    private static final int kqT = 1;
    private static final int kqU = 2;
    protected static final int Iw = 3;
    private static final int kqV = 0;
    private static final int kqW = 1;
    protected static final int dwr = 2;
    private static final ezp[] eH = new ezp[]{new hyv(SFPlayerAccessLevelType.TRAINEE, 0, "yield", false, new hnz(false), new lns("whether yielding should be enabled or disabled")), new emd(SFPlayerAccessLevelType.TRAINEE, 1, "yield_millisecs", false, new lth(20), 0, 2000, new lns("number of milliseconds to yield by on each tick"))};
    public static final ahr kqX = new ahr(kgk.class, hwv.iDE, "ChatProxyForGui", eH, null);
    private boolean Initialized;
    private final double kqY = 60.0;
    private double wU = 0.0;

    public kgk() {
        super(kqX);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.aD(true);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.aD(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 0: {
                double d2 = this.MessageDelegator.yx().TotalTime;
                if (d2 > this.wU + 60.0) {
                    this.wU = d2;
                    this.a(SFMessageGuiPersist$DIRECTION.SAVE);
                } else {
                    lns lns2 = new lns(String.valueOf(60.0));
                    heu heu2 = (heu)this.fq.kyT.bR(2305);
                    heu2.hD(bvd.cXO);
                    heu2.aKO = new hbe[]{lns2};
                    heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_WAIT_PERSIST_SAVE_LOAD);
                    heu2.bmb = string;
                    this.fq.kyU.l(heu2);
                }
                return;
            }
            case 1: {
                double d3 = this.MessageDelegator.yx().TotalTime;
                if (d3 > this.wU + 60.0) {
                    this.wU = d3;
                    this.a(SFMessageGuiPersist$DIRECTION.LOAD);
                } else {
                    lns lns3 = new lns(String.valueOf(60.0));
                    heu heu3 = (heu)this.fq.kyT.bR(2305);
                    heu3.hD(bvd.cXO);
                    heu3.aKO = new hbe[]{lns3};
                    heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_WAIT_PERSIST_SAVE_LOAD);
                    heu3.bmb = string;
                    this.fq.kyU.l(heu3);
                }
                return;
            }
            case 2: {
                this.cay();
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            case 0: {
                this.cax();
                return;
            }
            case 1: {
                this.cax();
                return;
            }
        }
        super.b(n2, object);
    }

    private void cax() {
        boolean bl2 = ((hnz)this.C(0)).booleanValue();
        int n2 = ((lth)this.C(1)).intValue();
        this.fq.kyU.l(ant.a(this.fq.kyT, this.GUID, bvd.cXH, bl2, n2));
    }

    private void a(SFMessageGuiPersist$DIRECTION sFMessageGuiPersist$DIRECTION) {
        this.fq.kyU.l(ekr.a(this.fq.kyT, this.GUID, bvd.cXH, sFMessageGuiPersist$DIRECTION));
    }

    private void cay() {
        this.fq.kyU.l(cmb.a(this.fq.kyT, this.GUID, bvd.cXH));
    }

    private void aD(boolean bl2) {
        if (bl2) {
            this.a(SFPlayerAccessLevelType.PLAYER, 0, "gui_persist_save", eab.ePt, iDF);
            this.a(SFPlayerAccessLevelType.PLAYER, 1, "gui_persist_load", eab.ePu, iDF);
            this.a(SFPlayerAccessLevelType.PLAYER, 2, "gui_clear_chat_history", eab.ePw, iDF);
        } else {
            this.byv();
        }
    }
}

