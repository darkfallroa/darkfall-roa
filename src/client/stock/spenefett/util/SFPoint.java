// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFDimension;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public final class SFPoint
implements IPersistable {
    public static final SFPoint ZERO = new SFPoint(0, 0);
    public static final IPersistor Persistor = new nil();
    public final int X;
    public final int Y;

    public SFPoint(int n, int n2) {
        this.X = n;
        this.Y = n2;
    }

    public SFPoint(SFDimension sFDimension, int n, int n2) {
        switch (sFDimension) {
            case HORIZONTAL: {
                this.X = n;
                this.Y = n2;
                break;
            }
            case VERTICAL: {
                this.X = n2;
                this.Y = n;
                break;
            }
            default: {
                assert (false);
                this.X = 0;
                this.Y = 0;
            }
        }
    }

    public final int getCoordinate(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                return this.X;
            }
            case VERTICAL: {
                return this.Y;
            }
        }
        assert (false) : sFDimension;
        return 0;
    }

    public final SFPoint newWithCoordinate(SFDimension sFDimension, int n) {
        int n2 = this.X;
        int n3 = this.Y;
        switch (sFDimension) {
            case HORIZONTAL: {
                n2 = n;
                break;
            }
            case VERTICAL: {
                n3 = n;
                break;
            }
            default: {
                assert (false) : sFDimension;
                break;
            }
        }
        return new SFPoint(n2, n3);
    }

    public final SFPoint newAdded(SFPoint sFPoint) {
        return new SFPoint(this.X + sFPoint.X, this.Y + sFPoint.Y);
    }

    public final SFPoint newSubtracted(SFPoint sFPoint) {
        return new SFPoint(this.X - sFPoint.X, this.Y - sFPoint.Y);
    }

    public final SFPoint newAdded(SFSize sFSize) {
        return new SFPoint(this.X + sFSize.W, this.Y + sFSize.H);
    }

    public final SFPoint newSubtracted(SFSize sFSize) {
        return new SFPoint(this.X - sFSize.W, this.Y - sFSize.H);
    }

    public final SFPoint newAdded(int n, int n2) {
        return new SFPoint(this.X + n, this.Y + n2);
    }

    public final boolean equals(SFPoint sFPoint) {
        return this.X == sFPoint.X && this.Y == sFPoint.Y;
    }

    public final boolean equals(int n, int n2) {
        return this.X == n && this.Y == n2;
    }

    public final int distanceSq(SFPoint sFPoint) {
        int n = sFPoint.X - this.X;
        int n2 = sFPoint.Y - this.Y;
        return n * n + n2 * n2;
    }

    public final SFPoint newTranslated(int n, int n2) {
        return new SFPoint(this.X + n, this.Y + n2);
    }

    public final SFPoint newTranslated(SFSize sFSize) {
        return new SFPoint(this.X + sFSize.W, this.Y + sFSize.H);
    }

    public final SFPoint newConfined(SFRectangle sFRectangle) {
        return new SFPoint(this.X < sFRectangle.X ? sFRectangle.X : (this.X >= sFRectangle.getX2() ? sFRectangle.getX2() - 1 : this.X), this.Y < sFRectangle.Y ? sFRectangle.Y : (this.Y >= sFRectangle.getY2() ? sFRectangle.getY2() - 1 : this.Y));
    }

    public final int length() {
        double d = (double)this.X * (double)this.X + (double)this.Y * (double)this.Y;
        return (int)Math.sqrt(d);
    }

    public final float lengthSquared() {
        return this.X * this.X + this.Y * this.Y;
    }

    public final SFPoint newDistance(SFPoint sFPoint) {
        return new SFPoint(this.X - sFPoint.X, this.Y - sFPoint.Y);
    }

    public final SFPoint newDistance(int n, int n2) {
        return new SFPoint(this.X - n, this.Y - n2);
    }

    public final int distanceLength(SFPoint sFPoint) {
        int n = this.X - sFPoint.X;
        int n2 = this.Y - sFPoint.Y;
        double d = (double)n * (double)n + (double)n2 * (double)n2;
        return (int)Math.sqrt(d);
    }

    public final int distanceLengthSquared(SFPoint sFPoint) {
        return this.distanceLengthSquared(sFPoint.X, sFPoint.Y);
    }

    public final int distanceLengthSquared(int n, int n2) {
        int n3 = this.X - n;
        int n4 = this.Y - n2;
        return n3 * n3 + n4 * n4;
    }

    public SFPoint lerp(SFPoint sFPoint, double d) {
        return new SFPoint((int)((double)this.X * (1.0 - d) + (double)sFPoint.X * d), (int)((double)this.Y * (1.0 - d) + (double)sFPoint.Y * d));
    }

    public boolean equals(Object object) {
        if (object instanceof SFPoint) {
            return this.equals((SFPoint)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        int n = this.X + this.Y;
        return n * (n + this.Y) / 2 + this.X;
    }

    public String toString() {
        return null;
    }

    private SFPoint() {
        this.Y = 0;
        this.X = 0;
    }
}

