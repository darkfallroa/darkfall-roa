// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class aqx
implements ChangeListener {
    final /* synthetic */ adr aJb;

    aqx(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n2 = adr.l(this.aJb).getValue();
        adr.m(this.aJb).setText(String.valueOf(n2));
    }
}

