// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hta
implements ndf {
    static final /* synthetic */ boolean aokc;
    final /* synthetic */ SFGuiManagerDarkfall aokd;

    public hta(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aokd = sFGuiManagerDarkfall;
    }

    public void aaa(fpn fpn2) {
        if (!aokc && !SFGuiManagerDarkfall.aas(this.aokd)) {
            throw new AssertionError();
        }
        this.aokd.acl(fpn2.ili, fpn2.gpb);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fpn)object);
    }

    static {
        aokc = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

