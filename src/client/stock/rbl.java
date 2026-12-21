// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class rbl
implements kku {
    private SFRectangle axtw;
    static final /* synthetic */ boolean ckvt;
    final /* synthetic */ kef ckvu;

    protected rbl(kef kef2) {
        this.ckvu = kef2;
    }

    @Override
    public void pdc() {
        this.ckvu.pda();
    }

    @Override
    public boolean aaa(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (!ckvt && !nfe.ahn(new Object[]{sFComponentBorder$DirectionEnum})) {
            throw new AssertionError();
        }
        this.axtw = this.ckvu.ovv();
        return true;
    }

    @Override
    public void aab(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (this.axtw == null) {
            return;
        }
        boolean bl = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.N);
        boolean bl2 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.S);
        boolean bl3 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.E);
        boolean bl4 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.W);
        SFRectangle sFRectangle = kef.aab(this.axtw, this.ckvu.axfv.pai(), this.ckvu.ovj().ovl(), bl, bl2, bl3, bl4);
        SFSize sFSize = sFRectangle.getSize();
        if (this.ckvu.ckvp != null) {
            sFSize = new SFSize(Math.max(sFSize.W, this.ckvu.ckvp.W), Math.max(sFSize.H, this.ckvu.ckvp.H));
        }
        if (this.ckvu.ckvq != null) {
            sFSize = new SFSize(Math.min(sFSize.W, this.ckvu.ckvq.W), Math.min(sFSize.H, this.ckvu.ckvq.H));
        }
        sFRectangle = kef.aab(sFRectangle, sFSize, bl, bl2, bl3, bl4);
        this.ckvu.aai(sFRectangle);
    }

    @Override
    public void pdd() {
        this.axtw = null;
    }

    @Override
    public boolean pct() {
        return this.axtw != null;
    }

    @Override
    public void pde() {
    }

    static {
        ckvt = !kef.class.desiredAssertionStatus();
    }
}

