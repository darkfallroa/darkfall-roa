// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

class onm
implements PropertyChangeListener {
    final /* synthetic */ onl bxsm;

    onm(onl onl2) {
        this.bxsm = onl2;
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if ("viewType".equals(propertyChangeEvent.getPropertyName())) {
            int n = this.bxsm.bxrv.getViewType();
            switch (n) {
                case 0: {
                    this.bxsm.bxrw.setSelected(true);
                    break;
                }
                case 1: {
                    this.bxsm.bxrx.setSelected(true);
                }
            }
        }
    }
}

