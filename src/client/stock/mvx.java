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

public class mvx
extends JPanel {
    private mvq bnoo;
    private JSplitPane bntt;
    private JPanel bntu;
    private JPanel bntv;
    private mvy bntw = null;
    private mvy bntx = null;

    public mvx(mvq mvq2) {
        this.bnoo = mvq2;
        this.ack();
    }

    public void bol(boolean bl) {
        if (bl) {
            this.bntt.setOrientation(1);
        } else {
            this.bntt.setOrientation(0);
        }
    }

    public void aaa(mvy mvy2) {
        this.bntw = mvy2;
        if (this.bntw == null) {
            this.bntt.setTopComponent(this.bntu);
        } else {
            this.bntt.setTopComponent(this.bntw);
        }
    }

    public void aab(mvy mvy2) {
        this.bntx = mvy2;
        if (this.bntx == null) {
            this.bntt.setBottomComponent(this.bntv);
        } else {
            this.bntt.setBottomComponent(this.bntx);
        }
    }

    private void ack() {
        this.setBackground(this.bnoo.rry().bnlt);
        this.bntt = new JSplitPane(0);
        this.bntu = new JPanel();
        this.bntu.setBackground(Color.BLUE);
        this.bntv = new JPanel();
        this.bntv.setBackground(Color.RED);
        this.aaa(null);
        this.aab(null);
        this.bntt.setContinuousLayout(true);
        this.bntt.setDividerLocation(0.5);
        this.bntt.setResizeWeight(0.5);
        this.setLayout(new BorderLayout());
        this.add((Component)this.bntt, "Center");
        this.setMinimumSize(new Dimension(50, 50));
    }
}

