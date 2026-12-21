// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pen
implements ChangeListener {
    final /* synthetic */ ped bzul;

    pen(ped ped2) {
        this.bzul = ped2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzul.bztg.getValue();
        this.bzul.bzth.setText(String.valueOf(n));
    }
}

