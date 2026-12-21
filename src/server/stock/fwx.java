// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFVector3;

public class fwx
extends hwv {
    private static final int gXv = 0;
    private static final int gXw = 1;
    private static final int gXx = 2;
    private static final int gXy = 3;
    private static final int gXz = 4;
    private static final int gXA = 5;
    private static final int gXB = 6;
    private static final int gXC = 7;
    private static final int gXD = 8;
    private static final int Iw = 9;
    private static final aan[] IL = new aan[]{new aan("ParamString", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final aan[] gXE = new aan[]{new aan("ParamInteger", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] gXF = new aan[]{new aan("ParamFloat", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] IJ = new aan[]{new aan("ParamBool", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final int gXG = 0;
    private static final int dwr = 1;
    private static final ezp[] eH = new ezp[]{new emd(SFPlayerAccessLevelType.ADMIN, 0, "phys_integer", false, new lth(0), 0, 9999999, eab.eNT)};
    public static final ahr gXH = new ahr(fwx.class, hwv.iDE, "ChatProxyPhysics", eH, null);
    private boolean Initialized;

    public fwx() {
        super(gXH);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "p_set_network_time_steps_delay", eab.eNT, gXE);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "p_set_gravity", eab.eNT, gXF);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "p_set_character_jump_height", eab.eNT, gXF);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "p_print_contacts", eab.eNT, iDF);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "p_print_stream_controllers", eab.eNT, iDF);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "p_enable_simulation_spam", eab.eNT, IJ);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "p_enable_contact_spam", eab.eNT, IJ);
        this.a(SFPlayerAccessLevelType.ADMIN, 7, "p_enable_simulation", eab.eNT, IJ);
        this.a(SFPlayerAccessLevelType.ADMIN, 8, "p_set_max_non_contact_speed", eab.eNT, gXF);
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
                assert (objectArray.length == 1);
                int n3 = ((lth)objectArray[0]).intValue();
                gfn gfn2 = (gfn)this.MessageDelegator.ef(3331);
                gfn2.hiu = 4096;
                gfn2.hiE = n3;
                gfn2.c(this.getGUID());
                gfn2.i(this.getGUID());
                gfn2.mP(false);
                gfn2.ey(false);
                this.a(gfn2);
                return;
            }
            case 1: {
                assert (objectArray.length == 1);
                float f2 = ((koz)objectArray[0]).floatValue();
                gfn gfn3 = (gfn)this.MessageDelegator.ef(3331);
                gfn3.hiu = 1;
                gfn3.cww = new SFVector3(0.0f, f2, 0.0f);
                gfn3.c(this.getGUID());
                gfn3.i(this.getGUID());
                gfn3.mP(false);
                gfn3.ey(false);
                this.a(gfn3);
                return;
            }
            case 2: {
                assert (objectArray.length == 1);
                float f3 = ((koz)objectArray[0]).floatValue();
                gfn gfn4 = (gfn)this.MessageDelegator.ef(3331);
                gfn4.hiu = 256;
                gfn4.elO = f3;
                gfn4.c(this.getGUID());
                gfn4.i(this.getGUID());
                gfn4.mP(false);
                gfn4.ey(false);
                this.a(gfn4);
                return;
            }
            case 3: {
                fzm fzm2 = (fzm)this.MessageDelegator.ef(3843);
                fzm2.haS = 1;
                fzm2.i(this.getGUID());
                fzm2.mP(false);
                fzm2.ey(false);
                this.a(fzm2);
                return;
            }
            case 4: {
                fzm fzm3 = (fzm)this.MessageDelegator.ef(3843);
                fzm3.haS = 2;
                fzm3.i(this.getGUID());
                fzm3.mP(false);
                fzm3.ey(false);
                this.a(fzm3);
                return;
            }
            case 5: {
                assert (objectArray.length == 1);
                boolean bl2 = ((hnz)objectArray[0]).booleanValue();
                gfn gfn5 = (gfn)this.MessageDelegator.ef(3331);
                gfn5.hiu = 512;
                gfn5.hiy = bl2;
                gfn5.c(this.getGUID());
                gfn5.i(this.getGUID());
                gfn5.mP(false);
                gfn5.ey(false);
                this.a(gfn5);
                return;
            }
            case 6: {
                assert (objectArray.length == 1);
                boolean bl3 = ((hnz)objectArray[0]).booleanValue();
                gfn gfn6 = (gfn)this.MessageDelegator.ef(3331);
                gfn6.hiu = 1024;
                gfn6.hiz = bl3;
                gfn6.c(this.getGUID());
                gfn6.i(this.getGUID());
                gfn6.mP(false);
                gfn6.ey(false);
                this.a(gfn6);
                return;
            }
            case 7: {
                assert (objectArray.length == 1);
                boolean bl4 = ((hnz)objectArray[0]).booleanValue();
                gfn gfn7 = (gfn)this.MessageDelegator.ef(3331);
                gfn7.hiu = 16;
                gfn7.hiA = bl4;
                gfn7.c(this.getGUID());
                gfn7.i(this.getGUID());
                gfn7.mP(false);
                gfn7.ey(false);
                this.a(gfn7);
                return;
            }
            case 8: {
                assert (objectArray.length == 1);
                float f4 = ((koz)objectArray[0]).floatValue();
                gfn gfn8 = (gfn)this.MessageDelegator.ef(3331);
                gfn8.hiu = 16384;
                gfn8.hiG = f4;
                gfn8.c(this.getGUID());
                gfn8.i(this.getGUID());
                gfn8.mP(false);
                gfn8.ey(false);
                this.a(gfn8);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            case 0: {
                return;
            }
        }
        super.b(n2, object);
    }
}

