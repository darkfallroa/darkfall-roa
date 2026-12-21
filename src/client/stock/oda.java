// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oda
implements ActionListener {
    oda(ocs ocs2) {
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lww lww2 = new lww();
        try {
            lww2.qoa();
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "createStatesTab() : error reloading attach  point file" + String.valueOf(exception));
        }
    }
}

