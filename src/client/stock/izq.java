// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class izq
extends izp {
    static final /* synthetic */ boolean aswz;

    public izq(izn izn2, int n) {
        super(izn2, n, izn2.aswj.asxj, izn2.aswj.asxj);
    }

    @Override
    protected void aae(SFRectangle sFRectangle) {
        if (sFRectangle.H != 37) {
            // empty if block
        }
        sFRectangle.Y += 5;
        sFRectangle.H -= 5;
    }

    @Override
    protected void aaa(int n, SFRectangle sFRectangle) {
        if (sFRectangle.H != 32) {
            // empty if block
        }
        int n2 = 0;
        sFRectangle.Y += n2;
        sFRectangle.H -= n2 * 2;
        sFRectangle.X += n2;
        sFRectangle.W -= n2;
        switch (n) {
            case 0: {
                this.aswu.abk(sFRectangle.getLocation());
                this.aswu.aak(this.asww.fja().btxx);
                sFRectangle.W = 360;
                sFRectangle.Y += 4;
                sFRectangle.X -= 100;
                this.asws.aai(sFRectangle);
                break;
            }
            case 1: {
                this.aswv.aai(sFRectangle);
                this.aswv.bdx(nly.bube.fjh());
                break;
            }
            default: {
                if (!aswz) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    static {
        aswz = !izn.class.desiredAssertionStatus();
    }
}

