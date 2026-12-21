// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewslit$TypeOfBackgroundEnum;

public class hpj {
    public final SFComponentViewslit$TypeOfBackgroundEnum iuv;
    public final bsp iuw;
    public final bjl Tm;
    public final eig iux;
    public final eig iuy;
    static final /* synthetic */ boolean s;

    public hpj(SFComponentViewslit$TypeOfBackgroundEnum sFComponentViewslit$TypeOfBackgroundEnum, bsp bsp2, bjl bjl2, eig eig2, eig eig3) {
        if (!s && sFComponentViewslit$TypeOfBackgroundEnum == null) {
            throw new AssertionError();
        }
        if (!s && sFComponentViewslit$TypeOfBackgroundEnum != SFComponentViewslit$TypeOfBackgroundEnum.None && bsp2 == null) {
            throw new AssertionError();
        }
        if (!s && eig2 == null) {
            throw new AssertionError();
        }
        if (!s && eig3 == null) {
            throw new AssertionError();
        }
        this.iuv = sFComponentViewslit$TypeOfBackgroundEnum;
        this.iuw = bsp2;
        this.Tm = bjl2;
        this.iux = eig2;
        this.iuy = eig3;
    }

    static {
        s = !kcd.class.desiredAssertionStatus();
    }
}

