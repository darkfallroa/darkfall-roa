// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;

public class kkt
implements kku {
    public static final kkt ayxv;
    static final /* synthetic */ boolean ayxw;

    @Override
    public void pdc() {
    }

    @Override
    public boolean aaa(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (!ayxw && !nfe.ahn(new Object[]{sFComponentBorder$DirectionEnum})) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public void aab(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (!ayxw && !nfe.ahn(new Object[]{sFComponentBorder$DirectionEnum})) {
            throw new AssertionError();
        }
    }

    @Override
    public void pdd() {
    }

    @Override
    public boolean pct() {
        return false;
    }

    @Override
    public void pde() {
    }

    private kkt() {
    }

    static {
        ayxw = !SFComponentBorder.class.desiredAssertionStatus();
        ayxv = new kkt();
    }
}

