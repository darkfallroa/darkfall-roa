// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

class iam
implements ndk {
    static final /* synthetic */ boolean apjd;
    final /* synthetic */ iak apje;

    iam(iak iak2) {
        this.apje = iak2;
    }

    @Override
    public void observeEvent() {
        if (!apjd && !this.apje.lyt().anuw.otu()) {
            throw new AssertionError();
        }
        SFComponent sFComponent = this.apje.lyt().anuw.otn();
        if (!apjd && !(sFComponent instanceof ipi)) {
            throw new AssertionError();
        }
        if (((ipi)sFComponent).ngk()) {
            this.apje.bbs(((ipi)sFComponent).ngl());
        } else {
            this.apje.mui();
        }
    }

    static {
        apjd = !iak.class.desiredAssertionStatus();
    }
}

