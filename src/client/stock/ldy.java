// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ldy
extends ldp {
    private final ldz bbpe;
    private boolean Initialized;

    public ldy(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldz ldz2, SFColorRGBA sFColorRGBA, ndk ndk2) {
        super(kbr2, string, sFPoint, sFSize, ldz2.bbpg, 0.0, ldz2.bbph.size() - 1, false, ldy.aaa(ldz2.bbph, sFColorRGBA), 0.01f, ndk2);
        this.bbpe = ldz2;
    }

    public final SFColorRGBA pvg() {
        return this.ahv(this.puv());
    }

    public final void acb(SFColorRGBA sFColorRGBA) {
        this.aht(ldy.aaa(this.bbpe.bbph, sFColorRGBA));
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private SFColorRGBA ahv(double d) {
        int n = (int)d;
        return (SFColorRGBA)this.bbpe.bbph.get(n);
    }

    private static float aaa(List list, SFColorRGBA sFColorRGBA) {
        int n = -1;
        float f = Float.MAX_VALUE;
        for (int i = 0; i < list.size(); ++i) {
            float f2 = ((SFColorRGBA)list.get(i)).distance(sFColorRGBA);
            if (!(f2 < f)) continue;
            f = f2;
            n = i;
        }
        return n;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

