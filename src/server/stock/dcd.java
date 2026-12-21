// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcd
extends chz {
    public static final dcd eni;
    static final /* synthetic */ boolean s;

    private dcd() {
        super(chz.dFy);
    }

    protected dcd(chz chz2) {
        super(chz2);
    }

    @Override
    protected final iya Ro() {
        return this.ack();
    }

    protected fcz ack() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String BT() {
        return "String";
    }

    static {
        s = !fcz.class.desiredAssertionStatus();
        eni = new dcd();
    }
}

