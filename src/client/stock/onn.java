// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

class onn
implements PropertyChangeListener {
    final /* synthetic */ onl bxsn;

    onn(onl onl2) {
        this.bxsn = onl2;
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        String string = propertyChangeEvent.getPropertyName();
        if (string.equals("SelectedFileChangedProperty")) {
            this.bxsn.aaa(propertyChangeEvent);
        } else if (string.equals("SelectedFilesChangedProperty")) {
            this.bxsn.aab(propertyChangeEvent);
        } else if (string.equals("directoryChanged")) {
            this.bxsn.aac(propertyChangeEvent);
        } else if (string.equals("fileFilterChanged")) {
            this.bxsn.aad(propertyChangeEvent);
        } else if (string.equals("fileSelectionChanged")) {
            this.bxsn.aae(propertyChangeEvent);
        } else if (string == "FileChooser.useShellFolder") {
            this.bxsn.tns();
            this.bxsn.aac(propertyChangeEvent);
        }
    }
}

