// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class orq
implements Runnable {
    orq() {
    }

    @Override
    public void run() {
        new orl((Frame)new JFrame(), true).setVisible(true);
    }
}

