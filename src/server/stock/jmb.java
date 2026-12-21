// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jmb
extends dri {
    private final aps jKr;

    public jmb(asp asp2, SFGUID sFGUID, aps aps2) {
        super(asp2, sFGUID);
        assert (aps2 != null);
        this.jKr = aps2;
    }

    public final void jd(boolean bl2) {
        this.eBb.a(this.abu, bl2, new int[0]);
    }

    public final void aWg() {
        this.eBb.bV(this.abu);
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        assert (kax.Gm(n7));
        ami ami2 = new ami(n2, n3, n4, n5, n6);
        this.jKr.l(ami2);
    }

    @Override
    protected String BT() {
        return "Winmsg";
    }
}

