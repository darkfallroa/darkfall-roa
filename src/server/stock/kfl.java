// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class kfl
implements Runnable {
    kfl() {
    }

    @Override
    public void run() {
        euo euo2 = new euo((Frame)new JFrame(), true);
        euo2.addWindowListener(new eyx(this));
        euo2.setLocationRelativeTo(null);
        euo2.setVisible(true);
    }
}

