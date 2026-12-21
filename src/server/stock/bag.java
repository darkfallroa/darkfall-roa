// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class bag
implements ChangeListener {
    final /* synthetic */ hdw bsg;

    bag(hdw hdw2) {
        this.bsg = hdw2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        hdw.a(this.bsg, changeEvent);
    }
}

