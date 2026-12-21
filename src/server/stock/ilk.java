// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFRectangle;

class ilk
extends fds {
    static final /* synthetic */ boolean s;
    final /* synthetic */ elp NR;

    public ilk(elp elp2, int n2) {
        this.NR = elp2;
        super(elp2, n2, elp.a((elp)elp2).am, elp.a((elp)elp2).an);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    protected void a(int n2, SFRectangle sFRectangle) {
        if (sFRectangle.H != this.NR.cM().byg.khC) {
            // empty if block
        }
        int n3 = (sFRectangle.H - this.drs.getHeight()) / 2;
        sFRectangle.Y += n3;
        sFRectangle.H -= n3 * 2;
        sFRectangle.X += n3;
        sFRectangle.W -= n3;
        block0 : switch (n2) {
            case 0: {
                Object object;
                this.drs.x(sFRectangle.getLocation());
                this.drs.e(this.fXR.kS().ang);
                int n4 = this.drs.getWidth() + n3;
                sFRectangle.X += n4;
                sFRectangle.Y -= 4;
                sFRectangle.W -= n4;
                this.cDi.j(sFRectangle);
                sFRectangle.Y += 14;
                sFRectangle.W = 316;
                this.cDj.j(sFRectangle);
                sFRectangle.Y -= 14;
                sFRectangle.X += 308;
                sFRectangle.W = 24;
                this.drq.j(sFRectangle);
                Object object2 = null;
                Map map2 = this.NR.cN().aHN.chU();
                if (map2 != null) {
                    object2 = object = (efc)map2.get(this.fXR.Type);
                }
                if (object2 != null) {
                    object = object2.fil;
                    if (((SFSkillExtension$ExtensionType[])object).length == 1) {
                        lzk lzk2 = elp.a(this.NR, object[0]);
                        this.drq.b(lzk2);
                        break;
                    }
                    dkh.c(5, this.getClass().getSimpleName(), "onRenderColumn() : Nr of skillextensions [" + ((SFSkillExtension$ExtensionType[])object).length + "] is invalid:  " + object2);
                    this.drq.b(lzk.lEn);
                    if (!s) {
                        throw new AssertionError();
                    }
                    break;
                }
                this.drq.b(lzk.lEn);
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
                    throw new AssertionError(n2);
                }
                break;
            }
        }
    }

    static {
        s = !elp.class.desiredAssertionStatus();
    }
}

