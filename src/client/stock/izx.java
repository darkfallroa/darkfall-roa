// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class izx
extends izv {
    static final /* synthetic */ boolean asyb;
    final /* synthetic */ izt asyc;

    public izx(izt izt2, int n) {
        this.asyc = izt2;
        super(izt2, n, izt2.asxl.asyg, izt2.asxl.asyh);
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
        switch (n) {
            case 0: {
                SFSize sFSize = new SFSize(26, 26);
                sFRectangle.Y += 6;
                sFRectangle.X += 7;
                this.aswu.abk(sFRectangle.getLocation());
                this.aswu.aak(sFSize);
                sFRectangle.Y -= 6;
                sFRectangle.X -= 7;
                int n3 = this.aswu.ovt() + n2;
                sFRectangle.X += n3 + 10;
                sFRectangle.Y += 2;
                sFRectangle.W -= n3;
                this.asxt.aai(sFRectangle);
                this.aax(sFRectangle);
                break;
            }
            case 1: {
                sFRectangle.Y = this.asxt.ovo() + (this.cuwo != null ? 19 : 14);
                sFRectangle.X = this.asxt.ovn();
                sFRectangle.W = 100;
                this.asxv.aai(sFRectangle);
                int n4 = this.apyr.mjm();
                int n5 = this.apyr.mjn();
                kxa kxa2 = new kxa(this.asyc.nrb().awtk.awin, n5 < n4 ? jze.awle : jze.awlk, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
                boolean bl = SFGamelogicInfo.sby().adz(this.apyr.Type, SFResourceConstants.urk);
                if (!bl) {
                    n4 *= this.asyc.agbm;
                }
                this.asxv.aab(kxa2);
                this.asxv.bdx(n5 + " / " + n4);
                break;
            }
            default: {
                if (!asyb) {
                    throw new AssertionError(n);
                }
                break;
            }
        }
    }

    static {
        asyb = !izt.class.desiredAssertionStatus();
    }
}

