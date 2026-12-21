// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class lsm
implements Runnable {
    lsm() {
    }

    @Override
    public void run() {
        jtn jtn2 = new jtn((Frame)new JFrame(), true);
        jtn2.addWindowListener(new gmz(this));
        jtn2.setVisible(true);
    }
}

