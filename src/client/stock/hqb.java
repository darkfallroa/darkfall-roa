// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqb
implements lmh {
    static final /* synthetic */ boolean anxg;
    final /* synthetic */ SFGuiDarkfall anxh;

    public hqb(SFGuiDarkfall sFGuiDarkfall) {
        this.anxh = sFGuiDarkfall;
    }

    @Override
    public void aaa(lml lml2, boolean bl) {
        if (!anxg && !this.anxh.amkw) {
            throw new AssertionError();
        }
        if (!anxg && lml2 != lll.bdez) {
            throw new AssertionError(lml2);
        }
        if (bl) {
            npu npu2 = this.anxh.anuj.qgb();
            boolean bl2 = npu2.sse();
            bl2 = !bl2;
            npu2.bqe(bl2);
        }
    }

    static {
        anxg = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

