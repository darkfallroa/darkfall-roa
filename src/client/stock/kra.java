// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kra
extends kqw {
    public static final int azsk = 0;
    public static final int azsl = 1;
    public static final int azsm = 2;
    public static final int azsn = 3;
    private boolean Initialized;
    private int azso;
    private int azsp = 0;

    public int pls() {
        return this.azso;
    }

    public void dgf(int n) {
        this.azso = n;
    }

    public int plt() {
        return this.azsp;
    }

    public void dgg(int n) {
        this.azsp = n;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void plq() {
        this.mag();
    }

    public void mag() {
        int n;
        int n2;
        int n3 = this.oxp().size();
        SFSize sFSize = this.ovl();
        SFRectangle[] sFRectangleArray = new SFRectangle[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            SFComponent sFComponent = (SFComponent)this.oxp().get(n2);
            SFPoint sFPoint = sFComponent.ovm();
            SFSize sFSize2 = sFComponent.owl();
            sFRectangleArray[n2] = new SFRectangle(sFPoint, sFSize2);
        }
        n2 = 0;
        for (int i = 0; i < n3; i += n) {
            int n4;
            int n5 = 0;
            n = 0;
            int n6 = 0;
            for (n4 = i; n4 < n3 && (n6 + sFRectangleArray[n4].W <= sFSize.W || n <= 0); ++n, ++n4) {
                if (sFRectangleArray[n4].H > n5) {
                    n5 = sFRectangleArray[n4].H;
                }
                sFRectangleArray[n4].X = n6;
                sFRectangleArray[n4].Y = n2;
                n6 += sFRectangleArray[n4].W;
            }
            switch (this.azso) {
                case 0: {
                    break;
                }
                case 2: {
                    int n7;
                    n4 = sFSize.W - n6;
                    assert (n4 >= 0);
                    for (n7 = i; n7 < i + n; ++n7) {
                        sFRectangleArray[n7].X += n4;
                    }
                    break;
                }
                case 1: {
                    int n7;
                    n4 = sFSize.W - n6;
                    assert (n4 >= 0);
                    n4 /= 2;
                    for (n7 = i; n7 < i + n; ++n7) {
                        sFRectangleArray[n7].X += n4;
                    }
                    break;
                }
                case 3: {
                    n4 = sFSize.W - n6;
                    if (n4 <= 0) break;
                    int n7 = n4 / (n - 1);
                    int n8 = 0;
                    for (int j = i; j < i + n; ++j) {
                        sFRectangleArray[j].X += n8;
                        n8 += n7;
                    }
                    break;
                }
                default: {
                    assert (false) : this.azso;
                    break;
                }
            }
            if ((n2 += n5 + this.azsp) >= sFSize.H) break;
            n5 = 0;
        }
        for (int i = 0; i < n3; ++i) {
            SFComponent sFComponent = (SFComponent)this.oxp().get(i);
            sFComponent.aai(sFRectangleArray[i]);
        }
    }

    protected kra(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this(kbr2, string, sFPoint, sFSize, 0);
    }

    protected kra(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, int n) {
        super(kbr2, string, sFPoint, sFSize);
        this.azso = n;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

