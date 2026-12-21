// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class cio
extends hwv {
    private static final int dFU = 0;
    private static final int dFV = 1;
    private static final int dFW = 2;
    private static final int dFX = 3;
    private static final int dFY = 4;
    private static final int dFZ = 5;
    private static final int dGa = 6;
    private static final int Iw = 7;
    private static final aan[] dGb = new aan[0];
    private static final aan[] dGc = new aan[]{new aan("MeshSubString", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("SetName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("DeltaAdvancePrUnit", SFChatCommandParameter$TYPE.DOUBLE, false, eab.eNT)};
    private static final aan[] dGd = new aan[]{new aan("Time", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] dGe = new aan[]{new aan("Show Debug", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final aan[] dGf = new aan[]{new aan("Disable Distancetimers", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final aan[] dGg = new aan[]{new aan("SFX NAME", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final int dGh = 0;
    private static final int dwr = 0;
    private static final ezp[] eH = new ezp[0];
    private boolean Initialized;
    public static final ahr dGi = new ahr(cio.class, hwv.iDE, "ChatProxyAnimations", eH, null);

    public cio() {
        super(dGi);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "anim_print_distancetimers", eab.eNT, dGb);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "anim_modify_distancetimer", eab.eNT, dGc);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "anim_modify_blending_primary", eab.eNT, dGd);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "anim_modify_blending_other", eab.eNT, dGd);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "anim_debug_show", eab.eNT, dGe);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "anim_disable_distancetimers", eab.eNT, dGf);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "specialeffect_client_start_main", eab.eNT, dGg);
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
                kn.gV().gW();
                return;
            }
            case 1: {
                assert (objectArray.length == 3) : objectArray.length;
                String string2 = (String)objectArray[0];
                String string3 = (String)objectArray[1];
                double d2 = ((hkv)objectArray[2]).doubleValue();
                boolean bl2 = kn.gV().a(string2, string3, d2);
                fsj fsj2 = new fsj("DistanceTimerSuccess: " + bl2);
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, fsj2);
                return;
            }
            case 2: {
                if (objectArray.length != 1) {
                    return;
                }
                float f2 = ((koz)objectArray[0]).floatValue();
                if (f2 > 100.0f || f2 < 0.0f) {
                    return;
                }
                igg.iPO = f2 /= 100.0f;
                return;
            }
            case 3: {
                if (objectArray.length != 1) {
                    return;
                }
                float f3 = ((koz)objectArray[0]).floatValue();
                if (f3 > 100.0f || f3 < 0.0f) {
                    return;
                }
                igg.iPP = f3 /= 100.0f;
                return;
            }
            case 4: {
                if (objectArray.length != 1) {
                    return;
                }
                boolean bl3 = ((hnz)objectArray[0]).booleanValue();
                igg.lT(bl3);
                return;
            }
            case 5: {
                if (objectArray.length != 1) {
                    return;
                }
                boolean bl4 = ((hnz)objectArray[0]).booleanValue();
                igg.lU(!bl4);
                return;
            }
            case 6: {
                String string4 = (String)objectArray[0];
                int n3 = lut.Q(string4);
                if (n3 <= 0) {
                    this.m(new fsj("Not a valid SpecialEffectName : " + string4));
                    return;
                }
                if (hsj.ixU.hRJ == null) {
                    return;
                }
                if (hsj.ixU.hRJ.bu() == null) {
                    return;
                }
                gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
                gmp2.setSpecialEffectType(n3);
                gmp2.setStartTime(0.0);
                gmp2.setPower(0.0f);
                gmp2.setTargetPosition(hsj.ixU.hRJ.bu().getPosition());
                gmp2.kt(true);
                this.MessageDelegator.w(gmp2);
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

