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
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

public class nyi
extends JPanel
implements ActionListener {
    private Color bwfx = null;
    private JButton bwfy = null;
    private nzd bwfz = null;
    private nym bwga = null;
    private nym bwgb = null;
    private nym bwgc = null;
    private nym bwgd = null;
    protected nwe bwge;

    public nyi(nzd nzd2, nwe nwe2, String string, Color color) {
        this(nzd2, nwe2, string, color, true);
    }

    public nyi(nzd nzd2, nwe nwe2, String string, Color color, boolean bl) {
        this.bwfz = nzd2;
        this.bwfx = color;
        this.setLayout(new FlowLayout());
        if (bl) {
            this.setBorder(new EtchedBorder());
        }
        this.bwge = nwe2;
        float f = (float)this.bwfx.getAlpha() / 255.0f;
        float f2 = (float)this.bwfx.getRed() / 255.0f;
        float f3 = (float)this.bwfx.getGreen() / 255.0f;
        float f4 = (float)this.bwfx.getBlue() / 255.0f;
        JLabel jLabel = new JLabel(string);
        this.add(jLabel);
        this.bwfy = new JButton();
        Dimension dimension = new Dimension(40, 20);
        this.bwfy.setSize(dimension);
        this.bwfy.setPreferredSize(dimension);
        this.bwfy.setBackground(this.bwfx);
        this.bwfy.addActionListener(this);
        this.add(this.bwfy);
        this.bwga = new nym("A", Float.toString(f));
        this.bwga.ebu(4);
        this.add(this.bwga);
        this.bwgb = new nym("R", Float.toString(f2));
        this.bwgb.ebu(4);
        this.add(this.bwgb);
        this.bwgc = new nym("G", Float.toString(f3));
        this.bwgc.ebu(4);
        this.add(this.bwgc);
        this.bwgd = new nym("B", Float.toString(f4));
        this.bwgd.ebu(4);
        this.add(this.bwgd);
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
            this.bwfz.getDesktopPane().add(this.bwge);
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
        float f = Float.parseFloat(this.bwga.ter());
        float f2 = Float.parseFloat(this.bwgb.ter());
        float f3 = Float.parseFloat(this.bwgc.ter());
        float f4 = Float.parseFloat(this.bwgd.ter());
        this.bwfx = new Color(f2, f3, f4, f);
        return this.bwfx;
    }

    public void aab(Color color) {
        this.bwfx = color;
        float f = (float)this.bwfx.getAlpha() / 255.0f;
        float f2 = (float)this.bwfx.getRed() / 255.0f;
        float f3 = (float)this.bwfx.getGreen() / 255.0f;
        float f4 = (float)this.bwfx.getBlue() / 255.0f;
        this.bwga.bvb(Float.toString(f));
        this.bwgb.bvb(Float.toString(f2));
        this.bwgc.bvb(Float.toString(f3));
        this.bwgd.bvb(Float.toString(f4));
        this.bwfy.setBackground(this.bwfx);
    }

    public boolean nbh() {
        return this.bwga.nbh() || this.bwgb.nbh() || this.bwgc.nbh() || this.bwgd.nbh();
    }
}

