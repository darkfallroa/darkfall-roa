// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFVector3;

public class bkc
extends bja {
    private static final int kfm = 0;
    private static final int kfn = 1;
    private static final int kfo = 2;
    private static final int kfp = 3;
    private static final int kfq = 4;
    private static final int kfr = 5;
    private static final int kfs = 6;
    private static final int kft = 7;
    private static final int kfu = 8;
    private static final int kfv = 9;
    private static final SFChatCommandParameter[] kfw = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamString", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kfx = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamInteger", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kfy = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamFloat", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kfz = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamBool", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final int kga = 0;
    private static final int kgb = 1;
    private static final dao[] kgc = new dao[]{new dau(SFPlayerAccessLevelType.ADMIN, 0, "phys_integer", false, new ngj(0), 0, 9999999, nfb.bqdp)};
    public static final bbf kgd = new bbf(bkc.class, bja.jtu, "ChatProxyPhysics", kgc, null);
    private boolean Initialized;

    public bkc() {
        super(kgd);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "p_set_network_time_steps_delay", nfb.bqdp, kfx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "p_set_gravity", nfb.bqdp, kfy);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "p_set_character_jump_height", nfb.bqdp, kfy);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "p_print_contacts", nfb.bqdp, jtv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "p_print_stream_controllers", nfb.bqdp, jtv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "p_enable_simulation_spam", nfb.bqdp, kfz);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "p_enable_contact_spam", nfb.bqdp, kfz);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 7, "p_enable_simulation", nfb.bqdp, kfz);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 8, "p_set_max_non_contact_speed", nfb.bqdp, kfy);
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
                assert (objectArray.length == 1);
                int n2 = ((ngj)objectArray[0]).sfm();
                mkr mkr2 = (mkr)this.MessageDelegator.aae(3331);
                mkr2.bltv = 4096;
                mkr2.blug = n2;
                mkr2.ahm(this.getGUID());
                mkr2.blu(this.getGUID());
                mkr2.avf(false);
                mkr2.bjk(false);
                this.aab(mkr2);
                return;
            }
            case 1: {
                assert (objectArray.length == 1);
                float f = ((nfu)objectArray[0]).sbe();
                mkr mkr3 = (mkr)this.MessageDelegator.aae(3331);
                mkr3.bltv = 1;
                mkr3.zxu = new SFVector3(0.0f, f, 0.0f);
                mkr3.ahm(this.getGUID());
                mkr3.blu(this.getGUID());
                mkr3.avf(false);
                mkr3.bjk(false);
                this.aab(mkr3);
                return;
            }
            case 2: {
                assert (objectArray.length == 1);
                float f = ((nfu)objectArray[0]).sbe();
                mkr mkr4 = (mkr)this.MessageDelegator.aae(3331);
                mkr4.bltv = 256;
                mkr4.bloi = f;
                mkr4.ahm(this.getGUID());
                mkr4.blu(this.getGUID());
                mkr4.avf(false);
                mkr4.bjk(false);
                this.aab(mkr4);
                return;
            }
            case 3: {
                moa moa2 = (moa)this.MessageDelegator.aae(3843);
                moa2.bmor = 1;
                moa2.blu(this.getGUID());
                moa2.avf(false);
                moa2.bjk(false);
                this.aab(moa2);
                return;
            }
            case 4: {
                moa moa3 = (moa)this.MessageDelegator.aae(3843);
                moa3.bmor = 2;
                moa3.blu(this.getGUID());
                moa3.avf(false);
                moa3.bjk(false);
                this.aab(moa3);
                return;
            }
            case 5: {
                assert (objectArray.length == 1);
                boolean bl = ((nek)objectArray[0]).rzh();
                mkr mkr5 = (mkr)this.MessageDelegator.aae(3331);
                mkr5.bltv = 512;
                mkr5.bltz = bl;
                mkr5.ahm(this.getGUID());
                mkr5.blu(this.getGUID());
                mkr5.avf(false);
                mkr5.bjk(false);
                this.aab(mkr5);
                return;
            }
            case 6: {
                assert (objectArray.length == 1);
                boolean bl = ((nek)objectArray[0]).rzh();
                mkr mkr6 = (mkr)this.MessageDelegator.aae(3331);
                mkr6.bltv = 1024;
                mkr6.blua = bl;
                mkr6.ahm(this.getGUID());
                mkr6.blu(this.getGUID());
                mkr6.avf(false);
                mkr6.bjk(false);
                this.aab(mkr6);
                return;
            }
            case 7: {
                assert (objectArray.length == 1);
                boolean bl = ((nek)objectArray[0]).rzh();
                mkr mkr7 = (mkr)this.MessageDelegator.aae(3331);
                mkr7.bltv = 16;
                mkr7.blub = bl;
                mkr7.ahm(this.getGUID());
                mkr7.blu(this.getGUID());
                mkr7.avf(false);
                mkr7.bjk(false);
                this.aab(mkr7);
                return;
            }
            case 8: {
                assert (objectArray.length == 1);
                float f = ((nfu)objectArray[0]).sbe();
                mkr mkr8 = (mkr)this.MessageDelegator.aae(3331);
                mkr8.bltv = 16384;
                mkr8.blui = f;
                mkr8.ahm(this.getGUID());
                mkr8.blu(this.getGUID());
                mkr8.avf(false);
                mkr8.bjk(false);
                this.aab(mkr8);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            case 0: {
                return;
            }
        }
        super.aab(n, object);
    }
}

