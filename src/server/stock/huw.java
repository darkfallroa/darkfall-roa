// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class huw
extends ggb {
    private final att iAI;
    private final bny iAJ;
    private final eys iAK = new eys();
    private final List Wc;
    private final hcz iAL = new kwt(this);
    private final djq iAM = new kwr(this);
    private boolean Initialized;
    private kgn iAN;
    private int iAO;

    public huw(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bny bny2, List list) {
        super(hnf2, string, sFPoint, sFSize, bny2.cHZ);
        this.iAJ = bny2;
        this.Wc = list;
        this.iAI = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.iAJ.cId);
        this.c(this.iAI);
        this.oY();
    }

    public final djq XF() {
        return this.iAM;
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
    protected void nh() {
        this.oY();
        super.nh();
    }

    @Override
    protected void G() {
        super.G();
        kgn kgn2 = (kgn)this.a(this.aFW(), kgn.class);
        if (kgn2 != null) {
            this.a(kgn2);
        } else {
            this.a((kgn)null);
        }
    }

    @Override
    protected int b(SFDimension sFDimension, int n2) {
        assert (kax.bz(new Object[]{sFDimension}));
        assert (kax.Gm(n2));
        return 0;
    }

    @Override
    protected int b(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                return 0;
            }
            case VERTICAL: {
                return 20;
            }
        }
        return 0;
    }

    private void a(kgn kgn2) {
        assert (kgn2 == null || this.yk().contains(kgn2));
        if (kgn2 == this.iAN) {
            return;
        }
        this.iAN = kgn2;
        this.iAK.aKM();
        this.refresh();
    }

    private kgn a(edp edp2) {
        for (kgn kgn2 : eoq.a(this.yk(), kgn.class)) {
            if (!((Object)kgn.b(kgn2)).equals(edp2)) continue;
            return kgn2;
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void oY() {
        if (this.iAO > 0) {
            return;
        }
        ++this.iAO;
        try {
            ArrayList<kgn> arrayList = new ArrayList<kgn>();
            for (kgn object : eoq.a(this.yk(), kgn.class)) {
                if (this.Wc.contains(kgn.b(object))) continue;
                assert (!arrayList.contains(object));
                arrayList.add(object);
            }
            for (kgn kgn2 : arrayList) {
                if (this.iAN == kgn2) {
                    this.a((kgn)null);
                }
                kgn2.remove();
            }
            for (edp edp2 : this.Wc) {
                kgn kgn3 = this.a(edp2);
                if (kgn3 == null) {
                    kgn3 = new kgn(this, this.fvt, (String)null, edp2);
                    this.c(kgn3);
                    continue;
                }
                kgn3.b(edp2);
            }
            Collection collection = eoq.a(this.yk(), kgn.class);
            int n2 = this.getWidth();
            int n3 = 0;
            Iterator iterator = collection.iterator();
            while (iterator.hasNext()) {
                kgn kgn4 = (kgn)iterator.next();
                n3 = Math.max(n3, kgn4.getWidth());
            }
            int n4 = Math.max(n2, this.iAJ.cIa.W + n3);
            int n5 = this.iAJ.cIa.W;
            int n6 = this.iAJ.cIa.H;
            int n7 = 0;
            Object object = collection.iterator();
            while (object.hasNext()) {
                kgn kgn5 = (kgn)object.next();
                if (n5 > this.iAJ.cIa.W && n5 + kgn5.getWidth() >= n4) {
                    n5 = this.iAJ.cIa.W;
                    n6 += n7 + this.iAJ.cIb.H;
                    n7 = 0;
                }
                kgn5.aI(n5, n6);
                n5 += kgn5.getWidth() + this.iAJ.cIb.W;
                n7 = Math.max(n7, kgn5.getHeight());
            }
            if (collection.size() > 0) {
                n6 -= this.iAJ.cIb.H;
            }
            this.aJ(n4, n6 += n7 + this.iAJ.cIa.H);
            object = this.iAN == null ? new SFRectangle() : this.iAN.aGe();
            this.iAI.j((SFRectangle)object);
        }
        finally {
            --this.iAO;
        }
    }

    private void d(boolean bl2) {
        this.aFV().aFQ().a(bl2, this.iAL);
    }

    static /* synthetic */ bny a(huw huw2) {
        return huw2.iAJ;
    }

    static /* synthetic */ eys b(huw huw2) {
        return huw2.iAK;
    }

    static /* synthetic */ kgn c(huw huw2) {
        return huw2.iAN;
    }
}

