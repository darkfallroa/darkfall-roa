// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

public class jec
extends JPanel {
    private gmu cJg;
    private JSplitPane jwY;
    private JPanel jwZ;
    private JPanel jxa;
    private dyx jxb = null;
    private dyx jxc = null;

    public jec(gmu gmu2) {
        this.cJg = gmu2;
        this.init();
    }

    public void mS(boolean bl2) {
        if (bl2) {
            this.jwY.setOrientation(1);
        } else {
            this.jwY.setOrientation(0);
        }
    }

    public void a(dyx dyx2) {
        this.jxb = dyx2;
        if (this.jxb == null) {
            this.jwY.setTopComponent(this.jwZ);
        } else {
            this.jwY.setTopComponent(this.jxb);
        }
    }

    public void b(dyx dyx2) {
        this.jxc = dyx2;
        if (this.jxc == null) {
            this.jwY.setBottomComponent(this.jxa);
        } else {
            this.jwY.setBottomComponent(this.jxc);
        }
    }

    private void init() {
        this.setBackground(this.cJg.bfV().iAv);
        this.jwY = new JSplitPane(0);
        this.jwZ = new JPanel();
        this.jwZ.setBackground(Color.BLUE);
        this.jxa = new JPanel();
        this.jxa.setBackground(Color.RED);
        this.a(null);
        this.b(null);
        this.jwY.setContinuousLayout(true);
        this.jwY.setDividerLocation(0.5);
        this.jwY.setResizeWeight(0.5);
        this.setLayout(new BorderLayout());
        this.add((Component)this.jwY, "Center");
        this.setMinimumSize(new Dimension(50, 50));
    }
}

