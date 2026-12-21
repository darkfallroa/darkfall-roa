// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class bfh
implements ChangeListener {
    final /* synthetic */ adr aJb;

    bfh(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n2 = adr.h(this.aJb).getValue();
        float f2 = (float)n2 / 10.0f;
        adr.i(this.aJb).setText(String.valueOf(f2));
    }
}

