// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class fgn
extends KeyAdapter {
    final /* synthetic */ kom gbY;

    fgn(kom kom2) {
        this.gbY = kom2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 127) {
            Object[] objectArray = this.gbY.jUG.getSelectedValues();
            if (objectArray != null) {
                for (int i2 = 0; i2 < objectArray.length; ++i2) {
                    kom.b(this.gbY).remove(objectArray[i2]);
                }
            }
            this.gbY.jUG.setListData(kom.b(this.gbY));
            this.gbY.jUG.repaint();
        }
    }
}

