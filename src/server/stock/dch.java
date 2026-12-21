// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

class dch
implements PropertyChangeListener {
    final /* synthetic */ bil enY;

    dch(bil bil2) {
        this.enY = bil2;
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        String string = propertyChangeEvent.getPropertyName();
        if (string.equals("SelectedFileChangedProperty")) {
            bil.a(this.enY, propertyChangeEvent);
        } else if (string.equals("SelectedFilesChangedProperty")) {
            bil.b(this.enY, propertyChangeEvent);
        } else if (string.equals("directoryChanged")) {
            bil.c(this.enY, propertyChangeEvent);
        } else if (string.equals("fileFilterChanged")) {
            bil.d(this.enY, propertyChangeEvent);
        } else if (string.equals("fileSelectionChanged")) {
            bil.e(this.enY, propertyChangeEvent);
        } else if (string == "FileChooser.useShellFolder") {
            bil.f(this.enY);
            bil.c(this.enY, propertyChangeEvent);
        }
    }
}

