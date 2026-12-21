// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;

public class bjy
extends bja {
    private static final int kei = 0;
    private static final int kej = 0;
    private static final SFChatCommandParameter[] kek = new SFChatCommandParameter[0];
    private static final int kel = 0;
    private static final int kem = 1;
    private static final int ken = 2;
    private static final int keo = 3;
    private static final int kep = 4;
    private static final int keq = 5;
    private static final int ker = 6;
    private static final int kes = 7;
    private static final int ket = 8;
    private static final dao[] keu = new dao[]{new dap(SFPlayerAccessLevelType.ADMIN, 0, "levels_use_amortizer", false, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 1, "levels_use_objects_per_frame", false, new nek(false), nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 2, "levels_num_objects_per_frame", false, new ngj(10), 1, Integer.MAX_VALUE, nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 3, "levels_num_objects_per_second", false, new ngj(10), 1, Integer.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 4, "levels_loadsphere_multiply", false, new nfu(1.1f), 0.1f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 5, "levels_interest_percent_fp", false, new nfu(1.5f), 0.1f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 6, "levels_load_percent_fp", false, new nfu(2.0f), 0.1f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 7, "levels_recalibration_percent_load", false, new nfu(0.1f), 0.1f, Float.MAX_VALUE, nfb.bqdp)};
    private boolean Initialized;
    public static final bbf kev = new bbf(bjy.class, bja.jtu, "ChatProxyLevels", keu, null);

    public bjy() {
        super(kev);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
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
            default: 
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            case 0: {
                nek nek2 = (nek)this.aqk(0);
                mny mny2 = this.dut();
                mny2.bmon = nek2.rzh();
                mny2.bmom = 1;
                this.MessageDelegator.aaa(mny2);
                break;
            }
            case 1: {
                nek nek3 = (nek)this.aqk(1);
                mny mny3 = this.dut();
                mny3.bmoo = nek3.rzh();
                mny3.bmom = 2;
                this.MessageDelegator.aaa(mny3);
                break;
            }
            case 2: {
                ngj ngj2 = (ngj)this.aqk(2);
                mny mny4 = this.dut();
                mny4.tlv = ngj2.sfm();
                mny4.bmom = 4;
                this.MessageDelegator.aaa(mny4);
                break;
            }
            case 3: {
                ngj ngj3 = (ngj)this.aqk(3);
                mny mny5 = this.dut();
                mny5.tlw = ngj3.sfm();
                mny5.bmom = 8;
                this.MessageDelegator.aaa(mny5);
                break;
            }
            case 4: {
                nfu nfu2 = (nfu)this.aqk(4);
                mny mny6 = this.dut();
                mny6.tlx = nfu2.sbe();
                mny6.bmom = 16;
                this.MessageDelegator.aaa(mny6);
                break;
            }
            case 5: {
                nfu nfu3 = (nfu)this.aqk(5);
                mha mha2 = this.duu();
                mha2.aog(nfu3.sbe());
                mha2.dpg(32);
                this.MessageDelegator.aaa(mha2);
                break;
            }
            case 6: {
                nfu nfu4 = (nfu)this.aqk(6);
                mha mha3 = this.duu();
                mha3.aoh(nfu4.sbe());
                mha3.dpg(64);
                this.MessageDelegator.aaa(mha3);
                break;
            }
            case 7: {
                nfu nfu5 = (nfu)this.aqk(7);
                mha mha4 = this.duu();
                mha4.aoi(nfu5.sbe());
                mha4.dpg(128);
                this.MessageDelegator.aaa(mha4);
                break;
            }
            default: {
                super.aab(n, object);
            }
        }
    }

    private mny dut() {
        mny mny2 = (mny)this.MessageDelegator.aae(3846);
        mny2.acom = false;
        mny2.ajnu = false;
        mny2.afs = this.getGUID();
        return mny2;
    }

    private mha duu() {
        mha mha2 = (mha)this.MessageDelegator.aae(2054);
        mha2.acom = false;
        mha2.ajnu = false;
        mha2.afs = this.getGUID();
        mha2.ayg = net.bbr;
        return mha2;
    }
}

