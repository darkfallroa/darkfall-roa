// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

class dci
implements PropertyChangeListener {
    final /* synthetic */ bil enY;

    dci(bil bil2) {
        this.enY = bil2;
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if ("viewType".equals(propertyChangeEvent.getPropertyName())) {
            int n2 = bil.c(this.enY).getViewType();
            switch (n2) {
                case 0: {
                    bil.d(this.enY).setSelected(true);
                    break;
                }
                case 1: {
                    bil.e(this.enY).setSelected(true);
                }
            }
        }
    }
}

