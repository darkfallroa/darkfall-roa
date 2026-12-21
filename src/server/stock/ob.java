// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public class ob
extends aur {
    private static final lns IQ;
    public static ob IR;
    static final /* synthetic */ boolean s;

    private ob() {
        super(-1, true);
    }

    @Override
    public lzk kS() {
        return null;
    }

    @Override
    public boolean kT() {
        return false;
    }

    @Override
    public kyi kU() {
        return null;
    }

    @Override
    public SFRectangle kV() {
        return null;
    }

    @Override
    public SFRectangle kW() {
        return null;
    }

    @Override
    public boolean l(int n2, int n3) {
        if (!s && !kax.Gm(n2 + n3)) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public lqj a(dow dow2, SFGUID sFGUID) {
        return new bbx(dow2, sFGUID);
    }

    @Override
    public inm by(int n2) {
        if (!s && !kax.Gm(n2)) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected dux kX() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected hbe kY() {
        return IQ;
    }

    static {
        s = !bbx.class.desiredAssertionStatus();
        IQ = new lns("Unknown");
        IR = new ob();
    }
}

