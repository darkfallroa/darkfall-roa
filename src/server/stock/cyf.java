// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class cyf
extends bll {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gto cDo;

    public cyf(gto gto2, int n2) {
        this.cDo = gto2;
        super(gto2, n2, gto.a((gto)gto2).am, gto.a((gto)gto2).an);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    protected void a(int n2, SFRectangle sFRectangle) {
        if (sFRectangle.H != 56) {
            // empty if block
        }
        int n3 = (sFRectangle.H - this.cDk.getHeight()) / 2;
        sFRectangle.Y += n3;
        sFRectangle.H -= n3 * 2 + 4;
        sFRectangle.X += n3;
        sFRectangle.W -= n3;
        block0 : switch (n2) {
            case 0: {
                SFSize sFSize = new SFSize(32, 32);
                sFRectangle.Y += 4;
                sFRectangle.X += 4;
                this.cDk.x(sFRectangle.getLocation());
                this.cDk.e(sFSize);
                sFRectangle.Y -= 4;
                sFRectangle.X -= 4;
                int n4 = this.cDk.getWidth() + n3;
                sFRectangle.X += n4;
                sFRectangle.W -= n4;
                this.cDi.j(sFRectangle);
                sFRectangle.Y += 14;
                sFRectangle.W = 316;
                this.cDj.j(sFRectangle);
                break;
            }
            case 1: {
                sFRectangle.Y += 7;
                sFRectangle.X += 70;
                this.cDl.j(sFRectangle);
                if (this.KN == null) {
                    Collection collection;
                    eis eis2 = this.cDo.cN().aHM.axh();
                    if (eis2 == null || (collection = eis2.arS()) == null) break;
                    for (lqj lqj2 : collection) {
                        if (!(lqj2 instanceof clk) || !lqj2.hWb.d(this.cDm)) continue;
                        float f2 = lqj2.mV();
                        String string = new kep(f2).h();
                        this.cDl.D(string);
                        break block0;
                    }
                } else {
                    Collection collection;
                    if (lft.Kg(this.KN.hWb.Type)) {
                        jzy jzy2 = (jzy)lft.lhu.get(this.KN.hWb.Type);
                        if (jzy2 == null) break;
                        float f3 = jzy2.mV();
                        String string = new kep(f3).h();
                        this.cDl.D(string);
                        break;
                    }
                    eis eis3 = this.cDo.cN().aHM.axh();
                    if (eis3 == null || (collection = eis3.arS()) == null) break;
                    for (lqj lqj3 : collection) {
                        if (!(lqj3 instanceof clk) || !lqj3.hWb.d(this.cDm)) continue;
                        float f4 = lqj3.mV();
                        String string = new kep(f4).h();
                        this.cDl.D(string);
                        break block0;
                    }
                }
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
        s = !gto.class.desiredAssertionStatus();
    }
}

