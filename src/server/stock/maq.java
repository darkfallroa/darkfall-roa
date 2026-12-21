// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class maq
extends ikz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ffp bab;

    public maq(ffp ffp2, int n2) {
        this.bab = ffp2;
        super(ffp2, n2, ffp.a((ffp)ffp2).am, ffp.a((ffp)ffp2).an);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    protected void a(int n2, SFRectangle sFRectangle) {
        if (sFRectangle.H != 80) {
            // empty if block
        }
        int n3 = 20;
        switch (n2) {
            case 0: {
                this.cDk.x(sFRectangle.getLocation());
                int n4 = this.cDk.getWidth() + n3;
                sFRectangle.X += n4;
                sFRectangle.Y += 10;
                sFRectangle.W = 300;
                this.cDi.j(sFRectangle);
                sFRectangle.Y += 14;
                sFRectangle.W = 356;
                this.cDj.j(sFRectangle);
                break;
            }
            case 1: {
                break;
            }
            default: {
                if (!s) {
                    throw new AssertionError(n2);
                }
                break;
            }
        }
    }

    static {
        s = !ffp.class.desiredAssertionStatus();
    }
}

