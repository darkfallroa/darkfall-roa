// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.jni.SFJNIUtils;

public class hsi
implements ndk {
    static final /* synthetic */ boolean aoiy;
    final /* synthetic */ SFGuiManagerDarkfall aoiz;

    public hsi(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoiz = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!aoiy && !SFGuiManagerDarkfall.aaa(this.aoiz)) {
            throw new AssertionError();
        }
        if (this.aoiz.aofn.mcq().sse()) {
            int n = (int)this.aoiz.aofn.mcs().ssl();
            SFJNIUtils.bvkt.sleep(n);
        }
        if (this.aoiz.aoiq) {
            this.aoiz.mll();
            this.aoiz.aoiq = false;
        }
        if (this.aoiz.aofu != null) {
            this.aoiz.aofu.aek(this.aoiz.bcal.ryj());
        }
        if (this.aoiz.crkk != null) {
            this.aoiz.crkk.bgf();
        }
    }

    static {
        aoiy = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

