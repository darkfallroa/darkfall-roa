// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.util.SFRectangle;

class abu
extends fds {
    static final /* synthetic */ boolean s;
    final /* synthetic */ elp NR;

    public abu(elp elp2, int n2) {
        this.NR = elp2;
        super(elp2, n2, elp.a((elp)elp2).al, elp.a((elp)elp2).an);
    }

    @Override
    protected void a(SFRectangle sFRectangle) {
        int n2 = sFRectangle.H;
        this.NR.cM().byg.getClass();
        this.NR.cM().byg.getClass();
        if (n2 != 40 + 10) {
            // empty if block
        }
        int n3 = sFRectangle.Y;
        this.NR.cM().byg.getClass();
        sFRectangle.Y = n3 + 10;
        int n4 = sFRectangle.H;
        this.NR.cM().byg.getClass();
        sFRectangle.H = n4 - 10;
    }

    @Override
    protected void a(int n2, SFRectangle sFRectangle) {
        int n3 = sFRectangle.H;
        this.NR.cM().byg.getClass();
        if (n3 != 40) {
            // empty if block
        }
        this.NR.cM().byg.getClass();
        int n4 = (40 - this.NR.cM().byg.khB) / 2;
        sFRectangle.Y += n4;
        sFRectangle.H = Math.max(0, sFRectangle.H - n4 * 2);
        sFRectangle.X += n4;
        sFRectangle.W -= n4;
        block0 : switch (n2) {
            case 0: {
                this.drs.x(sFRectangle.getLocation());
                this.drs.e(this.fXR.kS().ang);
                int n5 = this.drs.getWidth() + elp.a((elp)this.NR).ak;
                sFRectangle.X += n5;
                sFRectangle.W -= n5;
                this.cDi.j(sFRectangle);
                break;
            }
            case 1: {
                if (this.fXS == null && elp.b(this.NR)) {
                    Collection collection;
                    eis eis2 = this.NR.cN().aHM.axh();
                    if (eis2 == null || (collection = eis2.arS()) == null) break;
                    for (lqj lqj2 : collection) {
                        if (!(lqj2 instanceof gft) || !lqj2.hWb.d(this.fXR)) continue;
                        float f2 = lqj2.mV();
                        String string = new kep(f2).h();
                        this.drr.j(sFRectangle);
                        this.drr.D(string);
                        break block0;
                    }
                    break;
                }
                this.drr.j(sFRectangle);
                float f3 = this.fXS == null ? 0.0f : this.fXS.getLevel();
                hbe hbe2 = f3 == 0.0f ? lns.loC : new jhx(f3);
                this.drr.D(hbe2.h());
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
        s = !elp.class.desiredAssertionStatus();
    }
}

