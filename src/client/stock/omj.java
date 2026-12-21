// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class omj
implements Runnable {
    omj() {
    }

    @Override
    public void run() {
        new omf((Frame)new JFrame(), true).setVisible(true);
    }
}

