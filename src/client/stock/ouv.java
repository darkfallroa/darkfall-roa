// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ouv
implements ChangeListener {
    final /* synthetic */ ouh byua;

    ouv(ouh ouh2) {
        this.byua = ouh2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.byua.tse();
    }
}

