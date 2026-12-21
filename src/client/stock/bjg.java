// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class bjg
extends bja {
    private static final int jwb = 0;
    private static final int jwc = 0;
    private static final SFChatCommandParameter[] jwd = new SFChatCommandParameter[]{new SFChatCommandParameter("TULLBALL!", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final int jwe = 0;
    private static final int jwf = 1;
    private static final int jwg = 2;
    private static final int jwh = 3;
    private static final int jwi = 4;
    private static final int jwj = 5;
    private static final int jwk = 6;
    private static final int jwl = 7;
    private static final dao[] jwm = new dao[]{new dat(SFPlayerAccessLevelType.ADMIN, 0, "audio_dopplerfactor", false, new nfu(0.0f), 0.0f, 1000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 1, "audio_rollofffactor", false, new nfu(1.0f), 0.0f, 1000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 2, "audio_distancefactor", false, new nfu(1.0f), 0.0f, 1000.0f, nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 3, "audio_max_number_of_sounds", false, new ngj(256), 0, 9999999, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 4, "audio_listen_radius", false, new nfu(350.0f), 1.0f, 2000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 5, "audio_min_deltapos_change", false, new nfu(1.0f), 0.0f, 2000.0f, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 6, "audio_use_audio_cache", false, new nek(true), nfb.bqdp)};
    private boolean Initialized;
    public static final bbf jwn = new bbf(bkc.class, bja.jtu, "ChatProxyAudio", jwm, null);

    public bjg() {
        super(jwn);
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
                mgu mgu2 = this.drp();
                mgu2.doz(1);
                float f = ((nfu)this.aqk(0)).sbe();
                mgu2.aoj(f);
                this.MessageDelegator.aaa(mgu2);
                return;
            }
            case 1: {
                mgu mgu3 = this.drp();
                mgu3.doz(2);
                float f = ((nfu)this.aqk(1)).sbe();
                mgu3.aok(f);
                this.MessageDelegator.aaa(mgu3);
                return;
            }
            case 2: {
                mgu mgu4 = this.drp();
                mgu4.doz(4);
                float f = ((nfu)this.aqk(2)).sbe();
                mgu4.aol(f);
                this.MessageDelegator.aaa(mgu4);
                return;
            }
            case 3: {
                mgu mgu5 = this.drp();
                mgu5.doz(128);
                int n2 = ((ngj)this.aqk(3)).sfm();
                mgu5.doy(n2);
                this.MessageDelegator.aaa(mgu5);
                return;
            }
            case 4: {
                mgu mgu6 = this.drp();
                mgu6.doz(512);
                float f = ((nfu)this.aqk(4)).sbe();
                mgu6.awa(f);
                this.MessageDelegator.aaa(mgu6);
                return;
            }
            case 5: {
                mgu mgu7 = this.drp();
                mgu7.doz(256);
                float f = ((nfu)this.aqk(5)).sbe();
                mgu7.awb(f);
                this.MessageDelegator.aaa(mgu7);
                return;
            }
            case 6: {
                mps mps2 = (mps)this.MessageDelegator.aag(12);
                mps2.blu(this.getGUID());
                mps2.cwc(65536);
                boolean bl = ((nek)this.aqk(6)).rzh();
                mps2.azr(bl);
                this.MessageDelegator.aaa(mps2);
                return;
            }
        }
        super.aab(n, object);
    }

    private mgu drp() {
        mgu mgu2 = (mgu)this.MessageDelegator.aae(1284);
        mgu2.blu(this.GUID);
        mgu2.bjk(false);
        mgu2.avf(false);
        mgu2.bme(net.bpbj);
        return mgu2;
    }
}

