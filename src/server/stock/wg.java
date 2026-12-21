// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class wg {
    public final bsp Vh;
    public final evp Vi;
    public final aky Vj;
    public final int Vk;
    static final /* synthetic */ boolean s;

    public wg(bsp bsp2, evp evp2, aky aky2, int n2) {
        if (!s && bsp2 == null) {
            throw new AssertionError();
        }
        if (!s && evp2 == null) {
            throw new AssertionError();
        }
        if (!s && aky2 == null) {
            throw new AssertionError();
        }
        if (!s && n2 <= 0) {
            throw new AssertionError();
        }
        this.Vh = bsp2;
        this.Vi = evp2;
        this.Vj = aky2;
        this.Vk = n2;
    }

    static {
        s = !fav.class.desiredAssertionStatus();
    }
}

