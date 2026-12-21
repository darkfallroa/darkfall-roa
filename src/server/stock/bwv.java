// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class bwv
extends bll {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gto cDo;

    public bwv(gto gto2, int n2) {
        this.cDo = gto2;
        super(gto2, n2, gto.a((gto)gto2).al, gto.a((gto)gto2).an);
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
        int n3 = 4;
        sFRectangle.Y += n3;
        sFRectangle.H -= n3 * 2;
        sFRectangle.X += n3;
        sFRectangle.W -= n3;
        switch (n2) {
            case 0: {
                this.cDk.x(sFRectangle.getLocation());
                this.cDk.e(this.cDm.kS().ang);
                int n4 = this.cDk.getWidth() + gto.a((gto)this.cDo).ak;
                sFRectangle.W -= n4;
                sFRectangle.Y += 4;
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
        s = !gto.class.desiredAssertionStatus();
    }
}

