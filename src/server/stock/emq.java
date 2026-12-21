// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class emq
extends ads {
    public static final int fsd = 0;
    public static final int fse = 1;
    public static final int fsf = 2;
    public static final int fsg = 3;
    private boolean Initialized;
    private int fsh;

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void ui() {
        int n2;
        int n3;
        int n4 = this.yk().size();
        SFSize sFSize = this.getSize();
        SFRectangle[] sFRectangleArray = new SFRectangle[n4];
        for (n3 = 0; n3 < n4; ++n3) {
            eqi eqi2 = (eqi)this.yk().get(n3);
            SFPoint sFPoint = eqi2.aFX();
            SFSize sFSize2 = eqi2.aGo();
            sFRectangleArray[n3] = new SFRectangle(sFPoint, sFSize2);
        }
        n3 = 0;
        for (int i2 = 0; i2 < n4; i2 += n2) {
            int n5;
            int n6 = 0;
            n2 = 0;
            int n7 = 0;
            for (n5 = i2; n5 < n4; ++n5) {
                if (sFRectangleArray[n5].H > n6) {
                    n6 = sFRectangleArray[n5].H;
                }
                if (n7 + sFRectangleArray[n5].W > sFSize.W && n2 > 0) break;
                sFRectangleArray[n5].X = n7;
                sFRectangleArray[n5].Y = n3;
                n7 += sFRectangleArray[n5].W;
                ++n2;
            }
            switch (this.fsh) {
                case 0: {
                    break;
                }
                case 2: {
                    int n8;
                    n5 = sFSize.W - n7;
                    assert (n5 >= 0);
                    for (n8 = i2; n8 < i2 + n2; ++n8) {
                        sFRectangleArray[n8].X += n5;
                    }
                    break;
                }
                case 1: {
                    int n8;
                    n5 = sFSize.W - n7;
                    assert (n5 >= 0);
                    n5 /= 2;
                    for (n8 = i2; n8 < i2 + n2; ++n8) {
                        sFRectangleArray[n8].X += n5;
                    }
                    break;
                }
                case 3: {
                    n5 = sFSize.W - n7;
                    assert (n5 >= 0);
                    int n8 = n5 / (n2 - 1);
                    int n9 = 0;
                    for (int i3 = i2; i3 < i2 + n2; ++i3) {
                        sFRectangleArray[i3].X += n9;
                        n9 += n8;
                    }
                    break;
                }
                default: {
                    assert (false) : this.fsh;
                    break;
                }
            }
            if ((n3 += n6) >= sFSize.H) break;
            n6 = 0;
        }
        for (int i4 = 0; i4 < n4; ++i4) {
            eqi eqi3 = (eqi)this.yk().get(i4);
            eqi3.j(sFRectangleArray[i4]);
        }
    }

    protected emq(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(hnf2, string, sFPoint, sFSize);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

