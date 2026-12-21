// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFClutterizerAnimating$INTERSECTION_TYPE;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class htu
extends ivp {
    private final hnf fvt;
    private boolean izq;
    private SFPoint izr;
    private SFPoint izs;

    public htu(hnf hnf2, bnf bnf2, an an2) {
        super(hnf2.JP, bnf2, an2);
        this.fvt = hnf2;
        this.izr = this.jjc.aFX();
        this.izs = htu.a(this.fvt.iqK.getSize(), this.jjc.aGe());
    }

    @Override
    protected void a(double d2, an an2) {
        an2.aI(this.a(d2, SFDimension.HORIZONTAL), this.a(d2, SFDimension.VERTICAL));
    }

    @Override
    protected void ai() {
        super.ai();
        boolean bl2 = this.isInTransition();
        if (bl2 == this.izq) {
            return;
        }
        this.izq = bl2;
        if (this.izq) {
            switch (this.ae()) {
                case FROM_ALPHA_TO_BETA: {
                    this.izr = this.jjc.aFX();
                    this.izs = htu.a(this.fvt.iqK.getSize(), this.jjc.aGe());
                    break;
                }
                case FROM_BETA_TO_ALPHA: {
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
        }
    }

    private int a(double d2, SFDimension sFDimension) {
        int n2 = this.izr.getCoordinate(sFDimension);
        int n3 = this.izs.getCoordinate(sFDimension);
        int n4 = (int)((double)(n2 - n3) * d2);
        int n5 = n3 + n4;
        return n5;
    }

    private static SFPoint a(SFSize sFSize, SFRectangle sFRectangle) {
        SFPoint sFPoint = sFRectangle.getCenterPoint();
        SFPoint sFPoint2 = new SFPoint(sFSize.W / 2, sFSize.H / 2);
        int n2 = sFPoint.X - sFPoint2.X;
        int n3 = sFPoint.Y - sFPoint2.Y;
        if (n2 == 0 && n3 == 0) {
            n3 = -1;
        }
        double d2 = Math.sqrt(n2 * n2 + n3 * n3);
        double d3 = Math.sqrt(sFRectangle.W * sFRectangle.W + sFRectangle.H * sFRectangle.H);
        double d4 = ((double)sFPoint2.length() + d3) / d2;
        n2 = (int)((double)n2 * d4);
        n3 = (int)((double)n3 * d4);
        int n4 = sFPoint.X + n2;
        int n5 = sFPoint.Y + n3;
        SFRectangle sFRectangle2 = new SFRectangle(0 - sFRectangle.W / 2, 0 - sFRectangle.H / 2, sFSize.W + sFRectangle.W, sFSize.H + sFRectangle.H);
        SFPoint[] sFPointArray = new SFPoint[2];
        int n6 = htu.a(sFPoint, new SFPoint(n4, n5), sFRectangle2, sFPointArray);
        assert (n6 == 1);
        return new SFPoint(sFPointArray[0].X - sFRectangle.W / 2, sFPointArray[0].Y - sFRectangle.H / 2);
    }

    private static SFClutterizerAnimating$INTERSECTION_TYPE a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, SFPoint[] sFPointArray, int n10) {
        double d2 = (n8 - n6) * (n3 - n7) - (n9 - n7) * (n2 - n6);
        double d3 = (n4 - n2) * (n3 - n7) - (n5 - n3) * (n2 - n6);
        double d4 = (n9 - n7) * (n4 - n2) - (n8 - n6) * (n5 - n3);
        if (d4 == 0.0) {
            if (d2 == 0.0 || d3 == 0.0) {
                return SFClutterizerAnimating$INTERSECTION_TYPE.COINCIDENT;
            }
            return SFClutterizerAnimating$INTERSECTION_TYPE.PARALLEL;
        }
        double d5 = d2 / d4;
        double d6 = d3 / d4;
        if (0.0 <= d5 && d5 <= 1.0 && 0.0 <= d6 && d6 <= 1.0) {
            sFPointArray[n10] = new SFPoint((int)((double)n2 + d5 * (double)(n4 - n2)), (int)((double)n3 + d5 * (double)(n5 - n3)));
            return SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION;
        }
        return SFClutterizerAnimating$INTERSECTION_TYPE.NO_INTERSECTION;
    }

    private static int a(SFPoint sFPoint, SFPoint sFPoint2, SFRectangle sFRectangle, SFPoint[] sFPointArray) {
        int n2 = 0;
        if (htu.a(sFRectangle.X, sFRectangle.Y, sFRectangle.X + sFRectangle.W, sFRectangle.Y, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n2) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n2;
        }
        if (htu.a(sFRectangle.X + sFRectangle.W, sFRectangle.Y, sFRectangle.X + sFRectangle.W, sFRectangle.Y + sFRectangle.H, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n2) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n2;
        }
        if (n2 == 2) {
            return n2;
        }
        if (htu.a(sFRectangle.X + sFRectangle.W, sFRectangle.Y + sFRectangle.H, sFRectangle.X, sFRectangle.Y + sFRectangle.H, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n2) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n2;
        }
        if (n2 == 2) {
            return n2;
        }
        if (htu.a(sFRectangle.X, sFRectangle.Y + sFRectangle.H, sFRectangle.X, sFRectangle.Y, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n2) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n2;
        }
        return n2;
    }
}

