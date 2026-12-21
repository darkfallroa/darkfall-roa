// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kdz
implements kku {
    private SFRectangle axtw;
    static final /* synthetic */ boolean axtx;
    final /* synthetic */ kdw axty;

    public kdz(kdw kdw2) {
        this.axty = kdw2;
    }

    @Override
    public void pdc() {
        this.axty.pda();
    }

    @Override
    public boolean aaa(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (!axtx && !nfe.ahn(new Object[]{sFComponentBorder$DirectionEnum})) {
            throw new AssertionError();
        }
        if (!axtx && this.axtw != null) {
            throw new AssertionError();
        }
        this.axtw = this.axty.ovv();
        this.axty.axtm.say();
        return true;
    }

    @Override
    public void aab(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (!axtx && this.axtw == null) {
            throw new AssertionError();
        }
        boolean bl = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.N);
        boolean bl2 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.S);
        boolean bl3 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.E);
        boolean bl4 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.W);
        SFRectangle sFRectangle = kdw.aaa(this.axtw, this.axty.axfv.pai(), this.axty.ovj().ovl(), bl, bl2, bl3, bl4);
        SFSize sFSize = sFRectangle.getSize();
        sFSize = this.axty.aad(sFSize);
        sFRectangle = kdw.aaa(sFRectangle, sFSize, bl, bl2, bl3, bl4);
        this.axty.aai(sFRectangle);
    }

    @Override
    public void pdd() {
        if (!axtx && this.axtw == null) {
            throw new AssertionError();
        }
        this.axtw = null;
        this.axty.axtm.say();
    }

    @Override
    public boolean pct() {
        return this.axtw != null;
    }

    @Override
    public void pde() {
        this.axty.mpj();
    }

    static {
        axtx = !kdw.class.desiredAssertionStatus();
    }
}

