// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class lii
implements Runnable {
    lii() {
    }

    @Override
    public void run() {
        new cmh((Frame)new JFrame(), true).setVisible(true);
    }
}

