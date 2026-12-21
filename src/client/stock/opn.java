// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class opn
implements Runnable {
    opn() {
    }

    @Override
    public void run() {
        opl opl2 = new opl((Frame)new JFrame(), true);
        opl2.addWindowListener(new opo(this));
        opl2.setVisible(true);
    }
}

