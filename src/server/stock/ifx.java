// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ifx
extends kca {
    private final img iOu;
    private final boolean axG;
    private boolean Initialized;

    public ifx(kns kns2, String string, SFPoint sFPoint, SFSize sFSize, img img2, yh ... yhArray) {
        this(kns2, string, sFPoint, sFSize, img2, true, new ArrayList<yh>(Arrays.asList(yhArray)));
    }

    private ifx(kns kns2, String string, SFPoint sFPoint, SFSize sFSize, img img2, boolean bl2, List list) {
        this(kns2, string, sFPoint, sFSize, img2, list);
        assert (kax.nt(bl2));
        assert (list.size() == 0);
    }

    public ifx(kns kns2, String string, SFPoint sFPoint, SFSize sFSize, img img2, List list) {
        super((hnf)kns2, string, sFPoint, sFSize, img2.iWk, list);
        boolean bl2 = false;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            yh yh2 = (yh)iterator.next();
            if (!(yh2 instanceof ahq)) continue;
            bl2 = ((ahq)yh2).axG;
            iterator.remove();
        }
        this.iOu = img2;
        this.axG = bl2;
    }

    public final img bCM() {
        return this.iOu;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected SFColorRGBA J() {
        float f2;
        SFColorRGBA sFColorRGBA = super.J();
        if (!this.axG && !this.isFocusOwner()) {
            sFColorRGBA = this.zB().kCZ.arp;
        }
        if (!koz.E(f2 = this.aCc(), 1.0f)) {
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a * f2);
        }
        return sFColorRGBA;
    }

    protected float aCc() {
        return 1.0f;
    }

    protected boolean bCN() {
        return this.axG || this.isFocusOwner();
    }

    protected kns zB() {
        return (kns)this.fvt;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

