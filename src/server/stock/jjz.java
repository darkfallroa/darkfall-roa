// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class jjz
extends fcj {
    private final am jHj;
    static final /* synthetic */ boolean s;

    public jjz(am am2) {
        super(am2);
        this.jHj = am2;
    }

    @Override
    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        super.a(n2, n3, n4, n5, n6, n7, n8, n9);
        Object object = this.jHj.aJK.Hd(n4) ? am.a((am)this.jHj).hsg : lzk.lEn;
        ((kdb)this.lum).aEX.b((lzk)object);
        object = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.jHj.Ah() == this.lul) {
            object = ((SFColorRGBA)object).newShiftedBy(am.a((am)this.jHj).hsh);
        }
        ((kdb)this.lum).aEX.b((SFColorRGBA)object);
    }

    @Override
    public void b(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        super.b(n2, n3, n4, n5, n6, n7, n8, n9);
        ((dck)this.cLe).D(this.kKR == null ? "null" : (String)this.kKR);
        SFColorRGBA sFColorRGBA = this.a(this.lul, (String)this.kKR, n4, n5, SFColorRGBA.COLORSHIFT_NEUTRAL);
        ((dck)this.cLe).b(sFColorRGBA);
    }

    protected SFColorRGBA a(Object object, String string, int n2, int n3, SFColorRGBA sFColorRGBA) {
        if (!s && !kax.bz(object, string, new Integer(n2 + n3))) {
            throw new AssertionError();
        }
        return sFColorRGBA;
    }

    static {
        s = !am.class.desiredAssertionStatus();
    }
}

