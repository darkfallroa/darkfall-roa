// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class cbh
extends hwv {
    private static final int dwh = 0;
    private static final int Iw = 0;
    private static final aan[] dwi = new aan[0];
    private static final int dwj = 0;
    private static final int dwk = 1;
    private static final int dwl = 2;
    private static final int dwm = 3;
    private static final int dwn = 4;
    private static final int dwo = 5;
    private static final int dwp = 6;
    private static final int dwq = 7;
    private static final int dwr = 8;
    private static final ezp[] eH = new ezp[]{new hyv(SFPlayerAccessLevelType.ADMIN, 0, "levels_use_amortizer", false, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 1, "levels_use_objects_per_frame", false, new hnz(false), eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 2, "levels_num_objects_per_frame", false, new lth(10), 1, Integer.MAX_VALUE, eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 3, "levels_num_objects_per_second", false, new lth(10), 1, Integer.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 4, "levels_loadsphere_multiply", false, new koz(1.1f), 0.1f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 5, "levels_interest_percent_fp", false, new koz(1.5f), 0.1f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 6, "levels_load_percent_fp", false, new koz(2.0f), 0.1f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 7, "levels_recalibration_percent_load", false, new koz(0.1f), 0.1f, Float.MAX_VALUE, eab.eNT)};
    private boolean Initialized;
    public static final ahr dws = new ahr(cbh.class, hwv.iDE, "ChatProxyLevels", eH, null);

    public cbh() {
        super(dws);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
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
            default: 
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            case 0: {
                hnz hnz2 = (hnz)this.C(0);
                eqo eqo2 = this.abd();
                eqo2.fwp = hnz2.booleanValue();
                eqo2.fwo = 1;
                this.MessageDelegator.a(eqo2);
                break;
            }
            case 1: {
                hnz hnz3 = (hnz)this.C(1);
                eqo eqo3 = this.abd();
                eqo3.fwq = hnz3.booleanValue();
                eqo3.fwo = 2;
                this.MessageDelegator.a(eqo3);
                break;
            }
            case 2: {
                lth lth2 = (lth)this.C(2);
                eqo eqo4 = this.abd();
                eqo4.bwA = lth2.intValue();
                eqo4.fwo = 4;
                this.MessageDelegator.a(eqo4);
                break;
            }
            case 3: {
                lth lth3 = (lth)this.C(3);
                eqo eqo5 = this.abd();
                eqo5.bwB = lth3.intValue();
                eqo5.fwo = 8;
                this.MessageDelegator.a(eqo5);
                break;
            }
            case 4: {
                koz koz2 = (koz)this.C(4);
                eqo eqo6 = this.abd();
                eqo6.bwC = koz2.floatValue();
                eqo6.fwo = 16;
                this.MessageDelegator.a(eqo6);
                break;
            }
            case 5: {
                koz koz3 = (koz)this.C(5);
                cxg cxg2 = this.abe();
                cxg2.cu(koz3.floatValue());
                cxg2.mL(32);
                this.MessageDelegator.a(cxg2);
                break;
            }
            case 6: {
                koz koz4 = (koz)this.C(6);
                cxg cxg3 = this.abe();
                cxg3.cv(koz4.floatValue());
                cxg3.mL(64);
                this.MessageDelegator.a(cxg3);
                break;
            }
            case 7: {
                koz koz5 = (koz)this.C(7);
                cxg cxg4 = this.abe();
                cxg4.cw(koz5.floatValue());
                cxg4.mL(128);
                this.MessageDelegator.a(cxg4);
                break;
            }
            default: {
                super.b(n2, object);
            }
        }
    }

    private eqo abd() {
        eqo eqo2 = (eqo)this.MessageDelegator.ef(3846);
        eqo2.jse = false;
        eqo2.awP = false;
        eqo2.ada = this.getGUID();
        return eqo2;
    }

    private cxg abe() {
        cxg cxg2 = (cxg)this.MessageDelegator.ef(2054);
        cxg2.jse = false;
        cxg2.awP = false;
        cxg2.ada = this.getGUID();
        cxg2.anu = bvd.cyr;
        return cxg2;
    }
}

