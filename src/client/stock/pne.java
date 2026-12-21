// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class pne
implements Runnable {
    pne() {
    }

    @Override
    public void run() {
        pnd pnd2 = new pnd((Frame)new JFrame(), true);
        pnd2.addWindowListener(new pnf(this));
        pnd2.setVisible(true);
    }
}

