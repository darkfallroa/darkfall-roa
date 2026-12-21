// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class bbv
implements Runnable {
    bbv() {
    }

    @Override
    public void run() {
        bbs bbs2 = new bbs((Frame)new JFrame(), true);
        bbs2.addWindowListener(new bbw(this));
        bbs2.setLocationRelativeTo(null);
        bbs2.setVisible(true);
    }
}

