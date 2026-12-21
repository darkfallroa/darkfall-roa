// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

public class nyj
extends JPanel
implements ActionListener {
    private boolean bwbu = false;
    private Color bwfx = null;
    private JButton bwfy = null;
    private JInternalFrame bwgf = null;
    private nym bwgb = null;
    private nym bwgc = null;
    private nym bwgd = null;
    private Dimension bwfv = new Dimension(300, 40);
    private boolean bwbx = true;
    protected nwe bwge;

    public nyj() {
        this(null, null, "Color", new Color(1, 1, 1), false);
    }

    public nyj(nzd nzd2, nwe nwe2, String string, Color color) {
        this(nzd2, nwe2, string, color, true);
    }

    public nyj(nzd nzd2, nwe nwe2, String string, Color color, boolean bl) {
        this.bwbx = bl;
        this.bwgf = nzd2;
        this.bwge = nwe2;
        this.bwfx = color;
        this.setLayout(new FlowLayout(2));
        float f = (float)this.bwfx.getAlpha() / 255.0f;
        float f2 = (float)this.bwfx.getRed() / 255.0f;
        float f3 = (float)this.bwfx.getGreen() / 255.0f;
        float f4 = (float)this.bwfx.getBlue() / 255.0f;
        JLabel jLabel = new JLabel(string);
        this.add(jLabel);
        this.bwgb = new nym("R", Float.toString(f2), false);
        this.bwgb.ebu(4);
        this.add(this.bwgb);
        this.bwgc = new nym("G", Float.toString(f3), false);
        this.bwgc.ebu(4);
        this.add(this.bwgc);
        this.bwgd = new nym("B", Float.toString(f4), false);
        this.bwgd.ebu(4);
        this.add(this.bwgd);
        this.bwfy = new JButton();
        Dimension dimension = new Dimension(40, 20);
        this.bwfy.setPreferredSize(dimension);
        this.bwfy.setBackground(this.bwfx);
        this.bwfy.addActionListener(this);
        this.add(this.bwfy);
        this.setPreferredSize(this.bwfv);
        if (this.bwbx) {
            this.setBorder(new EtchedBorder());
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.bwfy) {
            this.aal(actionEvent);
        }
    }

    private void aal(ActionEvent actionEvent) {
        if (this.bwge.getDesktopPane() == null) {
            this.bwgf.getDesktopPane().add(this.bwge);
        }
        if (!this.bwge.isVisible()) {
            this.bwge.setVisible(true);
        }
        if (this.bwge.isIcon()) {
            try {
                this.bwge.setIcon(false);
            }
            catch (PropertyVetoException propertyVetoException) {
                System.out.println("SFLabelAndTextColorPanel Exception: " + String.valueOf(propertyVetoException));
                propertyVetoException.printStackTrace();
            }
        }
    }

    public Color getColor() {
        return this.bwfx;
    }

    public void aab(Color color) {
        this.bwfx = color;
        float f = (float)this.bwfx.getRed() / 255.0f;
        float f2 = (float)this.bwfx.getGreen() / 255.0f;
        float f3 = (float)this.bwfx.getBlue() / 255.0f;
        this.bwgb.bvb(Float.toString(f));
        this.bwgc.bvb(Float.toString(f2));
        this.bwgd.bvb(Float.toString(f3));
        this.bwfy.setBackground(this.bwfx);
        this.bwfy.setForeground(this.bwfx);
    }

    public boolean nbh() {
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }

    public void aac(JInternalFrame jInternalFrame) {
        this.bwgf = jInternalFrame;
    }

    public void aaa(nwe nwe2) {
        this.bwge = nwe2;
    }
}

