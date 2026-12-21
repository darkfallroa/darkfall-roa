// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import spenefett.gui.framework.SFClutterizerAnimating$INTERSECTION_TYPE;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class SFClutterizerAnimating
extends kap {
    private final kbr axfa;
    private boolean axfb;
    private SFPoint axfc;
    private SFPoint axfd;

    public SFClutterizerAnimating(kbr kbr2, nqc nqc2, lay lay2) {
        super(kbr2.axkj, nqc2, lay2);
        this.axfa = kbr2;
        this.axfc = this.axey.ovm();
        this.axfd = SFClutterizerAnimating.aaa(this.axfa.axln.ovl(), this.axey.ovv());
    }

    @Override
    public void aaa(double d, lay lay2) {
        lay2.ahl(this.aaa(d, SFDimension.HORIZONTAL), this.aaa(d, SFDimension.VERTICAL));
    }

    @Override
    protected void oun() {
        super.oun();
        boolean bl = this.pcj();
        if (bl == this.axfb) {
            return;
        }
        this.axfb = bl;
        if (this.axfb) {
            switch (this.pci()) {
                case FROM_ALPHA_TO_BETA: {
                    this.axfc = this.axey.ovm();
                    this.axfd = SFClutterizerAnimating.aaa(this.axfa.axln.ovl(), this.axey.ovv());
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

    private int aaa(double d, SFDimension sFDimension) {
        int n = this.axfc.getCoordinate(sFDimension);
        int n2 = this.axfd.getCoordinate(sFDimension);
        int n3 = (int)((double)(n - n2) * d);
        int n4 = n2 + n3;
        return n4;
    }

    private static SFPoint aaa(SFSize sFSize, SFRectangle sFRectangle) {
        SFPoint sFPoint = sFRectangle.getCenterPoint();
        SFPoint sFPoint2 = new SFPoint(sFSize.W / 2, sFSize.H / 2);
        int n = sFPoint.X - sFPoint2.X;
        int n2 = sFPoint.Y - sFPoint2.Y;
        if (n == 0 && n2 == 0) {
            n2 = -1;
        }
        double d = Math.sqrt(n * n + n2 * n2);
        double d2 = Math.sqrt(sFRectangle.W * sFRectangle.W + sFRectangle.H * sFRectangle.H);
        double d3 = ((double)sFPoint2.length() + d2) / d;
        n = (int)((double)n * d3);
        n2 = (int)((double)n2 * d3);
        int n3 = sFPoint.X + n;
        int n4 = sFPoint.Y + n2;
        SFRectangle sFRectangle2 = new SFRectangle(0 - sFRectangle.W / 2, 0 - sFRectangle.H / 2, sFSize.W + sFRectangle.W, sFSize.H + sFRectangle.H);
        SFPoint[] sFPointArray = new SFPoint[2];
        int n5 = SFClutterizerAnimating.aaa(sFPoint, new SFPoint(n3, n4), sFRectangle2, sFPointArray);
        assert (n5 == 1);
        return new SFPoint(sFPointArray[0].X - sFRectangle.W / 2, sFPointArray[0].Y - sFRectangle.H / 2);
    }

    private static SFClutterizerAnimating$INTERSECTION_TYPE aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, SFPoint[] sFPointArray, int n9) {
        double d = (n7 - n5) * (n2 - n6) - (n8 - n6) * (n - n5);
        double d2 = (n3 - n) * (n2 - n6) - (n4 - n2) * (n - n5);
        double d3 = (n8 - n6) * (n3 - n) - (n7 - n5) * (n4 - n2);
        if (d3 == 0.0) {
            if (d == 0.0 || d2 == 0.0) {
                return SFClutterizerAnimating$INTERSECTION_TYPE.COINCIDENT;
            }
            return SFClutterizerAnimating$INTERSECTION_TYPE.PARALLEL;
        }
        double d4 = d / d3;
        double d5 = d2 / d3;
        if (0.0 <= d4 && d4 <= 1.0 && 0.0 <= d5 && d5 <= 1.0) {
            sFPointArray[n9] = new SFPoint((int)((double)n + d4 * (double)(n3 - n)), (int)((double)n2 + d4 * (double)(n4 - n2)));
            return SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION;
        }
        return SFClutterizerAnimating$INTERSECTION_TYPE.NO_INTERSECTION;
    }

    private static int aaa(SFPoint sFPoint, SFPoint sFPoint2, SFRectangle sFRectangle, SFPoint[] sFPointArray) {
        int n = 0;
        if (SFClutterizerAnimating.aaa(sFRectangle.X, sFRectangle.Y, sFRectangle.X + sFRectangle.W, sFRectangle.Y, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n;
        }
        if (SFClutterizerAnimating.aaa(sFRectangle.X + sFRectangle.W, sFRectangle.Y, sFRectangle.X + sFRectangle.W, sFRectangle.Y + sFRectangle.H, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n;
        }
        if (n == 2) {
            return n;
        }
        if (SFClutterizerAnimating.aaa(sFRectangle.X + sFRectangle.W, sFRectangle.Y + sFRectangle.H, sFRectangle.X, sFRectangle.Y + sFRectangle.H, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n;
        }
        if (n == 2) {
            return n;
        }
        if (SFClutterizerAnimating.aaa(sFRectangle.X, sFRectangle.Y + sFRectangle.H, sFRectangle.X, sFRectangle.Y, sFPoint.X, sFPoint.Y, sFPoint2.X, sFPoint2.Y, sFPointArray, n) == SFClutterizerAnimating$INTERSECTION_TYPE.INTERSECTION) {
            ++n;
        }
        return n;
    }
}

