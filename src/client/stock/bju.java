// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.gui.SFMessageGuiPersist;
import spenefett.gamelogic.message.gui.SFMessageGuiPersist$DIRECTION;

public class bju
extends bja {
    private static final int kdk = 0;
    private static final int kdl = 1;
    private static final int kdm = 2;
    protected static final int kdn = 3;
    private static final int kdo = 0;
    private static final int kdp = 1;
    protected static final int kdq = 2;
    private static final dao[] kdr = new dao[]{new dap(SFPlayerAccessLevelType.TRAINEE, 0, "yield", false, new nek(false), new nly("whether yielding should be enabled or disabled")), new dau(SFPlayerAccessLevelType.TRAINEE, 1, "yield_millisecs", false, new ngj(20), 0, 2000, new nly("number of milliseconds to yield by on each tick"))};
    public static final bbf kds = new bbf(bju.class, bja.jtu, "ChatProxyForGui", kdr, null);
    private boolean Initialized;
    private final double kdt = 60.0;
    private double auw = 0.0;

    public bju() {
        super(kds);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                double d = this.MessageDelegator.fcs().TotalTime;
                if (d > this.auw + 60.0) {
                    this.auw = d;
                    this.aaa(SFMessageGuiPersist$DIRECTION.SAVE);
                } else {
                    nly nly2 = new nly(String.valueOf(60.0));
                    euj euj2 = (euj)this.jua.btqa.atl(2305);
                    euj2.bfa(net.bpdb);
                    euj2.agbe = new nlg[]{nly2};
                    euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_WAIT_PERSIST_SAVE_LOAD);
                    euj2.jtj = string;
                    this.jua.btqb.aah(euj2);
                }
                return;
            }
            case 1: {
                double d = this.MessageDelegator.fcs().TotalTime;
                if (d > this.auw + 60.0) {
                    this.auw = d;
                    this.aaa(SFMessageGuiPersist$DIRECTION.LOAD);
                } else {
                    nly nly3 = new nly(String.valueOf(60.0));
                    euj euj3 = (euj)this.jua.btqa.atl(2305);
                    euj3.bfa(net.bpdb);
                    euj3.agbe = new nlg[]{nly3};
                    euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_WAIT_PERSIST_SAVE_LOAD);
                    euj3.jtj = string;
                    this.jua.btqb.aah(euj3);
                }
                return;
            }
            case 2: {
                this.duk();
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            case 0: {
                this.duj();
                return;
            }
            case 1: {
                this.duj();
                return;
            }
        }
        super.aab(n, object);
    }

    private void duj() {
        boolean bl = ((nek)this.aqk(0)).rzh();
        int n = ((ngj)this.aqk(1)).sfm();
        this.jua.btqb.aah(fqk.aaa(this.jua.btqa, this.GUID, net.bpct, bl, n));
    }

    private void aaa(SFMessageGuiPersist$DIRECTION sFMessageGuiPersist$DIRECTION) {
        this.jua.btqb.aah(SFMessageGuiPersist.aaa(this.jua.btqa, this.GUID, net.bpct, sFMessageGuiPersist$DIRECTION));
    }

    private void duk() {
        this.jua.btqb.aah(fqf.aac(this.jua.btqa, this.GUID, net.bpct));
    }

    private void ahp(boolean bl) {
        if (bl) {
            this.aaa(SFPlayerAccessLevelType.PLAYER, 0, "gui_persist_save", nfb.bqhe, jtv);
            this.aaa(SFPlayerAccessLevelType.PLAYER, 1, "gui_persist_load", nfb.bqhf, jtv);
            this.aaa(SFPlayerAccessLevelType.PLAYER, 2, "gui_clear_chat_history", nfb.bqhh, jtv);
        } else {
            this.dta();
        }
    }
}

