// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewslit;
import spenefett.gui.framework.components.SFComponentViewslit$TypeOfBackgroundEnum;

public class lau {
    public final SFComponentViewslit$TypeOfBackgroundEnum bbcg;
    public final lbb bbch;
    public final lcp bbci;
    public final nki bbcj;
    public final nki bbck;
    static final /* synthetic */ boolean bbcl;

    public lau(SFComponentViewslit$TypeOfBackgroundEnum sFComponentViewslit$TypeOfBackgroundEnum, lbb lbb2, lcp lcp2, nki nki2, nki nki3) {
        if (!bbcl && sFComponentViewslit$TypeOfBackgroundEnum == null) {
            throw new AssertionError();
        }
        if (!bbcl && sFComponentViewslit$TypeOfBackgroundEnum != SFComponentViewslit$TypeOfBackgroundEnum.None && lbb2 == null) {
            throw new AssertionError();
        }
        if (!bbcl && nki2 == null) {
            throw new AssertionError();
        }
        if (!bbcl && nki3 == null) {
            throw new AssertionError();
        }
        this.bbcg = sFComponentViewslit$TypeOfBackgroundEnum;
        this.bbch = lbb2;
        this.bbci = lcp2;
        this.bbcj = nki2;
        this.bbck = nki3;
    }

    static {
        bbcl = !SFComponentViewslit.class.desiredAssertionStatus();
    }
}

