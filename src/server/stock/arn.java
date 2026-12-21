// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class arn
implements ChangeListener {
    final /* synthetic */ adr aJb;

    arn(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n2 = adr.r(this.aJb).getValue();
        float f2 = (float)n2 / 10.0f;
        adr.s(this.aJb).setText(String.valueOf(f2));
    }
}

