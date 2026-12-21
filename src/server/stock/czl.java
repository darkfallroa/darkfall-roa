// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class czl
extends hwv {
    private static final int eiw = 0;
    private static final int eix = 1;
    private static final int Iw = 2;
    private static final int dGh = 0;
    private static final int dwr = 0;
    private static final ezp[] eH = new ezp[0];
    private boolean Initialized;

    public czl() {
        super(new ahr(fwx.class, hwv.iDE, "ChatProxyCharacter", eH, null));
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.TRAINEE, 0, "char_enable_sprint_hack", eab.eNT, new aan[0]);
        this.a(SFPlayerAccessLevelType.TRAINEE, 1, "char_disable_sprint_hack", eab.eNT, new aan[0]);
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
                bga.cpu = true;
                break;
            }
            case 1: {
                bga.cpu = false;
                break;
            }
            default: {
                super.a(n2, objectArray, string);
            }
        }
    }
}

