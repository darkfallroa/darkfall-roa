// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class fxm
extends hwv {
    private static final int gYx = 0;
    private static final int Iw = 0;
    private static final aan[] gYy = new aan[]{new aan("TULLBALL!", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final int gYz = 0;
    private static final int gYA = 1;
    private static final int gYB = 2;
    private static final int gYC = 3;
    private static final int gYD = 4;
    private static final int gYE = 5;
    private static final int gYF = 6;
    private static final int dwr = 7;
    private static final ezp[] eH = new ezp[]{new jez(SFPlayerAccessLevelType.ADMIN, 0, "audio_dopplerfactor", false, new koz(0.0f), 0.0f, 1000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 1, "audio_rollofffactor", false, new koz(1.0f), 0.0f, 1000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 2, "audio_distancefactor", false, new koz(1.0f), 0.0f, 1000.0f, eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 3, "audio_max_number_of_sounds", false, new lth(256), 0, 9999999, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 4, "audio_listen_radius", false, new koz(350.0f), 1.0f, 2000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 5, "audio_min_deltapos_change", false, new koz(1.0f), 0.0f, 2000.0f, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 6, "audio_use_audio_cache", false, new hnz(true), eab.eNT)};
    private boolean Initialized;
    public static final ahr gYG = new ahr(fwx.class, hwv.iDE, "ChatProxyAudio", eH, null);

    public fxm() {
        super(gYG);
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
                ixq ixq2 = this.aYj();
                ixq2.Eq(1);
                float f2 = ((koz)this.C(0)).floatValue();
                ixq2.fS(f2);
                this.MessageDelegator.a(ixq2);
                return;
            }
            case 1: {
                ixq ixq3 = this.aYj();
                ixq3.Eq(2);
                float f3 = ((koz)this.C(1)).floatValue();
                ixq3.fT(f3);
                this.MessageDelegator.a(ixq3);
                return;
            }
            case 2: {
                ixq ixq4 = this.aYj();
                ixq4.Eq(4);
                float f4 = ((koz)this.C(2)).floatValue();
                ixq4.fU(f4);
                this.MessageDelegator.a(ixq4);
                return;
            }
            case 3: {
                ixq ixq5 = this.aYj();
                ixq5.Eq(128);
                int n3 = ((lth)this.C(3)).intValue();
                ixq5.Er(n3);
                this.MessageDelegator.a(ixq5);
                return;
            }
            case 4: {
                ixq ixq6 = this.aYj();
                ixq6.Eq(512);
                float f5 = ((koz)this.C(4)).floatValue();
                ixq6.it(f5);
                this.MessageDelegator.a(ixq6);
                return;
            }
            case 5: {
                ixq ixq7 = this.aYj();
                ixq7.Eq(256);
                float f6 = ((koz)this.C(5)).floatValue();
                ixq7.is(f6);
                this.MessageDelegator.a(ixq7);
                return;
            }
            case 6: {
                acp acp2 = (acp)this.MessageDelegator.eh(12);
                acp2.i(this.getGUID());
                acp2.db(65536);
                boolean bl2 = ((hnz)this.C(6)).booleanValue();
                acp2.aE(bl2);
                this.MessageDelegator.a(acp2);
                return;
            }
        }
        super.b(n2, object);
    }

    private ixq aYj() {
        ixq ixq2 = (ixq)this.MessageDelegator.ef(1284);
        ixq2.i(this.GUID);
        ixq2.ey(false);
        ixq2.mP(false);
        ixq2.gH(bvd.cWZ);
        return ixq2;
    }
}

