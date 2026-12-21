// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ojx
implements ChangeListener {
    final /* synthetic */ ojv bxju;

    ojx(ojv ojv2) {
        this.bxju = ojv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxju.bxjq.aac(this.bxju.bxjr.getColor());
        this.bxju.bxjk.aab(this.bxju.bxjr.getColor());
        this.bxju.bxjn.setBackground(this.bxju.bxjr.getColor());
    }
}

