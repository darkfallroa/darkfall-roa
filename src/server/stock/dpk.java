// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public class dpk
extends had {
    public final ecy del;
    private SFChatHighlightLevel eyR = SFChatHighlightLevel.LEVEL_NONE;
    private boolean eyS = false;
    private float eyT = 1.0f;
    private boolean eyU;
    private double eyV = 0.0;
    private static final float eyW = 0.25f;
    private static final float eyX = 0.99f;
    private static final float eyY = 1.5f;
    private final hcz hz = new rj(this);

    public dpk(ecy ecy2, fll fll2) {
        super(ecy2.ffv.aK, (String)null, (evu)ecy2, fll2, ecy2.ffx, true);
        this.del = ecy2;
    }

    @Override
    protected void asj() {
        this.del.aAQ();
    }

    @Override
    protected void ask() {
        this.del.aAR();
    }

    private void cY() {
        if (!this.eyS) {
            return;
        }
        if (this.del.ffv.aK.JP.auk() - this.eyV > 0.75) {
            this.eyT = this.eyU ? 0.99f : 0.25f;
        } else {
            double d2 = (this.del.ffv.aK.JP.auk() - this.eyV) / 0.75;
            double d3 = d2 * (double)0.74f;
            if (d3 < 0.0) {
                dkh.c(5, "SFButtonTabChat", "tick(): Val=" + d3 + " Frac=" + d2);
                d3 = 0.0;
            }
            if (this.eyU) {
                this.eyT = (float)((double)this.eyT + d3);
                if (this.eyT > 0.99f) {
                    this.eyU = false;
                    this.eyT = 0.99f;
                }
            } else {
                this.eyT = (float)((double)this.eyT - d3);
                if (this.eyT < 0.25f) {
                    this.eyU = true;
                    this.eyT = 0.25f;
                }
            }
        }
        this.eyT = Math.min(0.99f, Math.max(0.25f, this.eyT));
        this.eyV = this.del.ffv.aK.JP.auk();
        this.s(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.eyT));
    }

    public void a(SFChatHighlightLevel sFChatHighlightLevel) {
        if (this.eyR == sFChatHighlightLevel) {
            return;
        }
        this.eyR = sFChatHighlightLevel;
        if (this.eyS && this.eyR == SFChatHighlightLevel.LEVEL_NONE) {
            this.del.ffv.aK.JP.aun().a(false, this.hz);
            this.eyS = false;
            this.b(this.hgx.aLH.eqb);
            this.s(SFColorRGBA.COLORSHIFT_NEUTRAL);
        } else if (!this.eyS && this.eyR != SFChatHighlightLevel.LEVEL_NONE) {
            this.eyS = true;
            this.del.ffv.aK.JP.aun().a(true, this.hz);
            this.eyT = 1.0f;
            this.eyU = false;
            this.eyV = this.del.ffv.aK.JP.auk();
            this.b(new ilv(this.hgx.aLH.eqb.axJ, this.del.ffv.hj.b(this.eyR), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.BOTTOM));
        }
    }

    @Override
    public boolean a(alc alc2, boolean bl2) {
        if (alc2 instanceof irw) {
            irw irw2 = (irw)alc2;
            boolean bl3 = irw2.fcd.ffw.equalsIgnoreCase(this.del.aAM());
            if (!this.del.ffy && !bl3) {
                return false;
            }
            if (bl2) {
                return true;
            }
            int n2 = irw2.F(irw2.aFW());
            irw2.fcd.b(this.del, n2);
            return false;
        }
        if (alc2 instanceof hoh) {
            if (!this.del.ffy) {
                return false;
            }
            if (bl2) {
                return true;
            }
            this.del.t(this.del.ffv.aK.aFW());
            return false;
        }
        return false;
    }

    static /* synthetic */ void a(dpk dpk2) {
        dpk2.cY();
    }
}

