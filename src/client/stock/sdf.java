// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sdf
extends kay {
    public static final int cupz = 2;
    public static final int cuqa = 3;
    private final List cuqb = ner.rzj();
    private final int cuqc;
    private final int cuqd;
    private final int cuqe;
    boolean Active;
    final ndk cuqf = new sdg(this);

    public sdf(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this(kbr2, string, sFPoint, sFSize, 2, 3);
    }

    public sdf(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, int n, int n2) {
        this(kbr2, string, sFPoint, sFSize, n, n2, 0);
    }

    public sdf(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, int n, int n2, int n3) {
        super(kbr2, string, new SFPoint(sFPoint.X - n2 - n, sFPoint.Y - n2 - n), new SFSize(sFSize.W + 2 * (n2 + n), sFSize.H + 2 * (n2 + n)));
        this.cuqc = n;
        this.cuqd = Math.max(0, n3);
        this.cuqe = n2 + n;
        this.yii();
        this.bew(true);
    }

    public final void bzt(boolean bl) {
        if (this.Active == bl) {
            return;
        }
        this.Active = bl;
        this.bew(!bl);
        if (!bl) {
            return;
        }
        this.yij();
        this.axfv.axkj.aag(this.cuqf);
    }

    @Override
    public void cne() {
        this.Active = false;
        super.cne();
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }

    public final boolean yih() {
        return this.Active;
    }

    public final void acx(SFPoint sFPoint) {
        this.abk(new SFPoint(sFPoint.X - this.cuqe, sFPoint.Y - this.cuqe));
    }

    private void yii() {
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = this.cuqc;
        int n4 = this.cuqd;
        int n5 = Math.max(n3, n4);
        this.aab("Top", n4, 0, n - 2 * n4, n3);
        this.aab("Bottom", n4, n2 - n3, n - 2 * n4, n3);
        this.aab("Left", 0, n5, n3, n2 - 2 * n5);
        this.aab("Right", n - n3, n5, n3, n2 - 2 * n5);
        for (int i = 1; i < n4; ++i) {
            int n6 = n3 + 1;
            int n7 = n4 - i;
            int n8 = n - n4 + i - n6;
            this.aab("Top Left", n7, i, n6, 1);
            this.aab("Top Right", n8, i, n6, 1);
            this.aab("Bottom Left", n7, n2 - 1 - i, n6, 1);
            this.aab("Bottom Right", n8, n2 - 1 - i, n6, 1);
        }
    }

    private void aab(String string, int n, int n2, int n3, int n4) {
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), new nkh(4, 4, "gui/border/white_border.dds", false, false));
        this.cuqb.add(kvo2);
        this.aal(kvo2);
    }

    void yij() {
        SFColorRGBA sFColorRGBA = sfh.aac(this.axfv.axkj);
        for (kvo kvo2 : this.cuqb) {
            kvo2.abw(sFColorRGBA);
        }
    }
}

