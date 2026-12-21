// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class asg
extends ikz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ffp bab;

    public asg(ffp ffp2, int n2) {
        this.bab = ffp2;
        super(ffp2, n2, ffp.a((ffp)ffp2).ar, ffp.a((ffp)ffp2).ar);
    }

    @Override
    protected void a(SFRectangle sFRectangle) {
        if (sFRectangle.H != 37) {
            // empty if block
        }
        sFRectangle.Y += 5;
        sFRectangle.H -= 5;
    }

    @Override
    protected void a(int n2, SFRectangle sFRectangle) {
        if (sFRectangle.H != 32) {
            // empty if block
        }
        int n3 = 0;
        sFRectangle.Y += n3;
        sFRectangle.H -= n3 * 2;
        sFRectangle.X += n3;
        sFRectangle.W -= n3;
        switch (n2) {
            case 0: {
                this.cDk.x(sFRectangle.getLocation());
                this.cDk.e(this.iVq.kS().ang);
                sFRectangle.W = 360;
                sFRectangle.Y += 4;
                sFRectangle.X -= 100;
                this.cDi.j(sFRectangle);
                break;
            }
            case 1: {
                this.cDl.j(sFRectangle);
                this.cDl.D(lns.loC.h());
                break;
            }
            default: {
                if (!s) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    static {
        s = !ffp.class.desiredAssertionStatus();
    }
}

