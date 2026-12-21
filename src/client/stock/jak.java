// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class jak
extends jah {
    static final /* synthetic */ boolean aszv;
    final /* synthetic */ jaf aszw;

    public jak(jaf jaf2, int n) {
        this.aszw = jaf2;
        super(jaf2, n, jaf2.aszd.ataa, jaf2.aszd.atab);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    protected void aaa(int n, SFRectangle sFRectangle) {
        if (sFRectangle.H != 56) {
            // empty if block
        }
        int n2 = (sFRectangle.H - this.aswu.ovu()) / 2;
        sFRectangle.Y += n2;
        sFRectangle.H -= n2 * 2 + 4;
        sFRectangle.X += n2;
        sFRectangle.W -= n2;
        block0 : switch (n) {
            case 0: {
                SFSize sFSize = new SFSize(32, 32);
                sFRectangle.Y += 4;
                sFRectangle.X += 4;
                this.aswu.abk(sFRectangle.getLocation());
                this.aswu.aak(sFSize);
                sFRectangle.Y -= 4;
                sFRectangle.X -= 4;
                int n3 = this.aswu.ovt() + n2;
                sFRectangle.X += n3;
                sFRectangle.W -= n3;
                this.aszl.aai(sFRectangle);
                sFRectangle.Y += 14;
                sFRectangle.W = 316;
                this.aszm.aai(sFRectangle);
                break;
            }
            case 1: {
                sFRectangle.Y += 7;
                sFRectangle.X -= 35;
                this.aszn.aai(sFRectangle);
                this.cuxe.bew(true);
                if (this.aoly == null) {
                    Collection collection;
                    htr htr2 = this.aszw.nrj().aofx.okf();
                    if (htr2 == null || (collection = htr2.mmo()) == null) break;
                    for (hrv hrv2 : collection) {
                        if (!(hrv2 instanceof hsc) || !ijx.aaa(this.apyr, hrv2)) continue;
                        this.aaa(hrv2, sFRectangle);
                        String string = this.aszn.pqo();
                        break block0;
                    }
                } else {
                    Collection collection;
                    if (SFResourceConstants.buf(this.aoly.aobs.Type)) {
                        cen cen2 = (cen)SFResourceConstants.vib.get(this.aoly.aobs.Type);
                        if (cen2 == null) break;
                        float f = cen2.cbu();
                        String string = new nlv(f).fjh();
                        this.aszn.bdx(string);
                        break;
                    }
                    htr htr3 = this.aszw.nrj().aofx.okf();
                    if (htr3 == null || (collection = htr3.mmo()) == null) break;
                    for (hrv hrv3 : collection) {
                        if (!(hrv3 instanceof hsc) || !ijx.aaa(this.apyr, hrv3)) continue;
                        this.aaa(hrv3, sFRectangle);
                        String string = this.aszn.pqo();
                        break block0;
                    }
                }
                break;
            }
            default: {
                if (!aszv) {
                    throw new AssertionError(n);
                }
                break;
            }
        }
    }

    static {
        aszv = !jaf.class.desiredAssertionStatus();
    }
}

