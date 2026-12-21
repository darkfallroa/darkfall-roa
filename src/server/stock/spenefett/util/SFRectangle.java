// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Random;
import spenefett.util.SFDimension;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class SFRectangle
implements djv {
    public int X;
    public int Y;
    public int W;
    public int H;

    public SFRectangle() {
    }

    public SFRectangle(int n2, int n3, int n4, int n5) {
        this.X = n2;
        this.Y = n3;
        this.W = n4;
        this.H = n5;
    }

    public SFRectangle(int n2, int n3, SFSize sFSize) {
        this.X = n2;
        this.Y = n3;
        this.W = sFSize.W;
        this.H = sFSize.H;
    }

    public SFRectangle(SFPoint sFPoint, int n2, int n3) {
        this.X = sFPoint.X;
        this.Y = sFPoint.Y;
        this.W = n2;
        this.H = n3;
    }

    public SFRectangle(SFDimension sFDimension, int n2, int n3, int n4, int n5) {
        this.setCoordinate(sFDimension, n2);
        this.setCoordinate(sFDimension.other(), n4);
        this.setExtent(sFDimension, n3);
        this.setExtent(sFDimension.other(), n5);
    }

    public SFRectangle(SFRectangle sFRectangle) {
        this.X = sFRectangle.X;
        this.Y = sFRectangle.Y;
        this.W = sFRectangle.W;
        this.H = sFRectangle.H;
    }

    public SFRectangle(SFPoint sFPoint, SFSize sFSize) {
        this.X = sFPoint.X;
        this.Y = sFPoint.Y;
        this.W = sFSize.W;
        this.H = sFSize.H;
    }

    public final SFPoint getPointToCenter(SFSize sFSize) {
        return new SFPoint(this.X + (this.W - sFSize.W) / 2, this.Y + (this.H - sFSize.H) / 2);
    }

    public final int getX2() {
        return this.X + this.W;
    }

    public final int getY2() {
        return this.Y + this.H;
    }

    public final void set(int n2, int n3, int n4, int n5) {
        this.X = n2;
        this.Y = n3;
        this.W = n4;
        this.H = n5;
    }

    public final void set(SFRectangle sFRectangle) {
        this.X = sFRectangle.X;
        this.Y = sFRectangle.Y;
        this.W = sFRectangle.W;
        this.H = sFRectangle.H;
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

    public final void setCoordinate(SFDimension sFDimension, int n2) {
        switch (sFDimension) {
            case HORIZONTAL: {
                this.X = n2;
                break;
            }
            case VERTICAL: {
                this.Y = n2;
                break;
            }
            default: {
                assert (false) : sFDimension;
                break;
            }
        }
    }

    public final int getExtent(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                return this.W;
            }
            case VERTICAL: {
                return this.H;
            }
        }
        assert (false) : sFDimension;
        return 0;
    }

    public final void setExtent(SFDimension sFDimension, int n2) {
        switch (sFDimension) {
            case HORIZONTAL: {
                this.W = n2;
                break;
            }
            case VERTICAL: {
                this.H = n2;
                break;
            }
            default: {
                assert (false) : sFDimension;
                break;
            }
        }
    }

    public final SFPoint getLocation() {
        return new SFPoint(this.X, this.Y);
    }

    public final void setLocation(SFPoint sFPoint) {
        this.X = sFPoint.X;
        this.Y = sFPoint.Y;
    }

    public final SFSize getSize() {
        return new SFSize(this.W, this.H);
    }

    public final void setSize(SFSize sFSize) {
        this.W = sFSize.W;
        this.H = sFSize.H;
    }

    public final SFPoint getBottomRight() {
        return new SFPoint(this.X + this.W, this.Y + this.H);
    }

    public final boolean sizeEquals(SFSize sFSize) {
        return this.W == sFSize.W && this.H == sFSize.H;
    }

    public void copyFrom(SFRectangle sFRectangle) {
        this.X = sFRectangle.X;
        this.Y = sFRectangle.Y;
        this.W = sFRectangle.W;
        this.H = sFRectangle.H;
    }

    public final int getCenterX() {
        return this.X + this.W / 2;
    }

    public final int getCenterY() {
        return this.Y + this.H / 2;
    }

    public final SFPoint getCenterPoint() {
        return new SFPoint(this.getCenterX(), this.getCenterY());
    }

    public final boolean contains(int n2, int n3, int n4, int n5) {
        int n6 = this.W;
        int n7 = this.H;
        if ((n6 | n7 | n4 | n5) < 0) {
            assert (false);
            return false;
        }
        int n8 = this.X;
        int n9 = this.Y;
        if (n2 < n8 || n3 < n9) {
            return false;
        }
        n6 += n8;
        if ((n4 += n2) <= n2 ? n6 >= n8 || n4 > n6 : n6 >= n8 && n4 > n6) {
            return false;
        }
        n7 += n9;
        return !((n5 += n3) <= n3 ? n7 >= n9 || n5 > n7 : n7 >= n9 && n5 > n7);
    }

    public final boolean contains(SFRectangle sFRectangle) {
        return this.contains(sFRectangle.X, sFRectangle.Y, sFRectangle.W, sFRectangle.H);
    }

    public final boolean contains(SFPoint sFPoint) {
        return sFPoint.X >= this.X && sFPoint.Y >= this.Y && sFPoint.X < this.X + this.W && sFPoint.Y < this.Y + this.H;
    }

    public final boolean contains(int n2, int n3) {
        return n2 >= this.X && n3 >= this.Y && n2 < this.X + this.W && n3 < this.Y + this.H;
    }

    public final boolean equals(SFRectangle sFRectangle) {
        return this.X == sFRectangle.X && this.Y == sFRectangle.Y && this.W == sFRectangle.W && this.H == sFRectangle.H;
    }

    public final boolean equals(Object object) {
        if (!(object instanceof SFRectangle)) {
            return false;
        }
        return this.equals((SFRectangle)object);
    }

    public int hashCode() {
        long l2 = this.X;
        l2 += (long)(this.Y * 37);
        l2 += (long)(this.W * 43);
        return (int)(l2 += (long)(this.H * 47)) ^ (int)(l2 >> 32);
    }

    public final SFRectangle newIntersection(SFRectangle sFRectangle) {
        int n2 = Math.max(this.X, sFRectangle.X);
        int n3 = Math.max(this.Y, sFRectangle.Y);
        int n4 = Math.min(this.X + this.W, sFRectangle.X + sFRectangle.W);
        int n5 = Math.min(this.Y + this.H, sFRectangle.Y + sFRectangle.H);
        int n6 = Math.max(0, n4 - n2);
        int n7 = Math.max(0, n5 - n3);
        return new SFRectangle(n2, n3, n6, n7);
    }

    public final boolean isEmpty() {
        return this.W <= 0 || this.H <= 0;
    }

    public final boolean intersects(SFRectangle sFRectangle) {
        return this.intersects(sFRectangle.X, sFRectangle.Y, sFRectangle.W, sFRectangle.H);
    }

    public final boolean intersects(int n2, int n3, int n4, int n5) {
        int n6 = this.W;
        int n7 = this.H;
        int n8 = n4;
        int n9 = n5;
        if (n8 <= 0 || n9 <= 0 || n6 <= 0 || n7 <= 0) {
            return false;
        }
        int n10 = this.X;
        int n11 = this.Y;
        int n12 = n2;
        int n13 = n3;
        n9 += n13;
        n6 += n10;
        n7 += n11;
        return !((n8 += n12) >= n12 && n8 <= n10 || n9 >= n13 && n9 <= n11 || n6 >= n10 && n6 <= n12 || n7 >= n11 && n7 <= n13);
    }

    public final SFRectangle newTranslated(SFSize sFSize) {
        return new SFRectangle(this.X + sFSize.W, this.Y + sFSize.H, this.W, this.H);
    }

    public final SFRectangle newTranslated(SFPoint sFPoint) {
        return new SFRectangle(this.X + sFPoint.X, this.Y + sFPoint.Y, this.W, this.H);
    }

    public final void translate(SFPoint sFPoint) {
        this.X += sFPoint.X;
        this.Y += sFPoint.Y;
    }

    public final SFRectangle newExpanded(SFSize sFSize) {
        return new SFRectangle(this.X - sFSize.W, this.Y - sFSize.H, this.W + sFSize.W * 2, this.H + sFSize.H * 2);
    }

    public final SFRectangle newExpanded(int n2, int n3) {
        return new SFRectangle(this.X - n2, this.Y - n3, this.W + n2 * 2, this.H + n3 * 2);
    }

    public final SFPoint newRandomPoint(Random random) {
        return new SFPoint(this.X + random.nextInt(this.W), this.Y + random.nextInt(this.H));
    }

    public String toString() {
        return null;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.X = sFPersistence.persist("X", this.X);
        this.Y = sFPersistence.persist("Y", this.Y);
        this.W = sFPersistence.persist("W", this.W);
        this.H = sFPersistence.persist("H", this.H);
        return sFPersistence.isReading();
    }

    public final SFSize calculateOffsetToFit(SFRectangle sFRectangle) {
        int n2;
        int n3 = 0;
        int n4 = 0;
        int n5 = sFRectangle.X + sFRectangle.W - (this.X + this.W);
        if (n5 > 0) {
            n3 = n5;
        }
        if ((n5 = sFRectangle.X - n3 - this.X) < 0) {
            n3 += n5;
        }
        if ((n2 = sFRectangle.Y + sFRectangle.H - (this.Y + this.H)) > 0) {
            n4 = n2;
        }
        if ((n2 = sFRectangle.Y - n4 - this.Y) < 0) {
            n4 += n2;
        }
        return new SFSize(-n3, -n4);
    }
}

