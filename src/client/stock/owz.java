// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class owz
implements Runnable {
    owz() {
    }

    @Override
    public void run() {
        new owv((Frame)new JFrame(), true).setVisible(true);
    }
}

