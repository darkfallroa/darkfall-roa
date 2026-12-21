// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class frw
extends hfa {
    private List gQw = kvs.cgD();
    private dij[] aIO;

    public frw(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, tu tu2) {
        super(hnf2, string, sFPoint, sFSize, tu2);
    }

    @Override
    public void A() {
        super.A();
        this.a(this.aIO);
    }

    void a(dij[] dijArray) {
        Object object2;
        this.aIO = dijArray;
        if (!this.isInitialized()) {
            return;
        }
        for (Object object2 : this.gQw) {
            ((eqi)object2).remove();
        }
        this.gQw.clear();
        if (dijArray == null) {
            return;
        }
        int n2 = 5;
        object2 = (bcs)this.fvt;
        for (dij dij2 : dijArray) {
            dck dck2 = new dck(this.fvt, null, new SFPoint(5, n2), new SFSize(this.getSize().W - 10, 14), ((bcs)object2).kDk, this.a(dij2));
            this.c(dck2);
            this.gQw.add(dck2);
            n2 += 15;
        }
        this.aJ(this.getSize().W - 20, n2);
    }

    private String a(dij dij2) {
        cex cex2 = (cex)hsj.bvJ().pi(dij2.ResourceType);
        if (cex2 == null) {
            return "null";
        }
        return "" + dij2.jW + " " + cex2.KQ().h() + " (" + cex2.getName() + ")";
    }
}

