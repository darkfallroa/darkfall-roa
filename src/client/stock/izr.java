// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class izr
extends izp {
    static final /* synthetic */ boolean asxa;

    public izr(izn izn2, int n) {
        super(izn2, n, izn2.aswj.asxe, izn2.aswj.asxf);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    protected void aaa(int n, SFRectangle sFRectangle) {
        if (sFRectangle.H != 80) {
            // empty if block
        }
        int n2 = 20;
        switch (n) {
            case 0: {
                this.aswu.abk(sFRectangle.getLocation());
                int n3 = this.aswu.ovt() + n2;
                sFRectangle.X += n3;
                SFRectangle sFRectangle2 = this.aswr.ovv();
                int n4 = sFRectangle2.X + sFRectangle2.W * 447 / 460;
                int n5 = Math.max(0, n4 - sFRectangle.X - 12);
                sFRectangle.Y += 10;
                sFRectangle.W = Math.min(300, n5);
                this.asws.aai(sFRectangle);
                sFRectangle.Y += 14;
                sFRectangle.W = Math.min(356, n5);
                this.aswt.aai(sFRectangle);
                break;
            }
            case 1: {
                break;
            }
            default: {
                if (!asxa) {
                    throw new AssertionError(n);
                }
                break;
            }
        }
    }

    static {
        asxa = !izn.class.desiredAssertionStatus();
    }
}

