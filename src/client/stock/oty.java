// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class oty
extends KeyAdapter {
    final /* synthetic */ otw bysi;

    oty(otw otw2) {
        this.bysi = otw2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 127) {
            Object[] objectArray = this.bysi.bwld.getSelectedValues();
            if (objectArray != null) {
                for (int i = 0; i < objectArray.length; ++i) {
                    this.bysi.bysf.remove(objectArray[i]);
                }
            }
            this.bysi.bwld.setListData(this.bysi.bysf);
            this.bysi.bwld.repaint();
        }
    }
}

