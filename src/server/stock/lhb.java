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

public class lhb
extends JPanel
implements ActionListener {
    private Color cph = null;
    private JButton cpi = null;
    private dqj fGy = null;
    private gzz liN = null;
    private gzz cpk = null;
    private gzz cpl = null;
    private gzz cpm = null;
    protected lza cpo;

    public lhb(dqj dqj2, lza lza2, String string, Color color) {
        this(dqj2, lza2, string, color, true);
    }

    public lhb(dqj dqj2, lza lza2, String string, Color color, boolean bl2) {
        this.fGy = dqj2;
        this.cph = color;
        this.setLayout(new FlowLayout());
        if (bl2) {
            this.setBorder(new EtchedBorder());
        }
        this.cpo = lza2;
        float f2 = (float)this.cph.getAlpha() / 255.0f;
        float f3 = (float)this.cph.getRed() / 255.0f;
        float f4 = (float)this.cph.getGreen() / 255.0f;
        float f5 = (float)this.cph.getBlue() / 255.0f;
        JLabel jLabel = new JLabel(string);
        this.add(jLabel);
        this.cpi = new JButton();
        Dimension dimension = new Dimension(40, 20);
        this.cpi.setSize(dimension);
        this.cpi.setPreferredSize(dimension);
        this.cpi.setBackground(this.cph);
        this.cpi.addActionListener(this);
        this.add(this.cpi);
        this.liN = new gzz("A", Float.toString(f2));
        this.liN.md(4);
        this.add(this.liN);
        this.cpk = new gzz("R", Float.toString(f3));
        this.cpk.md(4);
        this.add(this.cpk);
        this.cpl = new gzz("G", Float.toString(f4));
        this.cpl.md(4);
        this.add(this.cpl);
        this.cpm = new gzz("B", Float.toString(f5));
        this.cpm.md(4);
        this.add(this.cpm);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.cpi) {
            this.J(actionEvent);
        }
    }

    private void J(ActionEvent actionEvent) {
        if (this.cpo.getDesktopPane() == null) {
            this.fGy.getDesktopPane().add(this.cpo);
        }
        if (!this.cpo.isVisible()) {
            this.cpo.setVisible(true);
        }
        if (this.cpo.isIcon()) {
            try {
                this.cpo.setIcon(false);
            }
            catch (PropertyVetoException propertyVetoException) {
                System.out.println("SFLabelAndTextColorPanel Exception: " + propertyVetoException);
                propertyVetoException.printStackTrace();
            }
        }
    }

    public Color getColor() {
        float f2 = Float.parseFloat(this.liN.ait());
        float f3 = Float.parseFloat(this.cpk.ait());
        float f4 = Float.parseFloat(this.cpl.ait());
        float f5 = Float.parseFloat(this.cpm.ait());
        this.cph = new Color(f3, f4, f5, f2);
        return this.cph;
    }

    public void setColor(Color color) {
        this.cph = color;
        float f2 = (float)this.cph.getAlpha() / 255.0f;
        float f3 = (float)this.cph.getRed() / 255.0f;
        float f4 = (float)this.cph.getGreen() / 255.0f;
        float f5 = (float)this.cph.getBlue() / 255.0f;
        this.liN.k(Float.toString(f2));
        this.cpk.k(Float.toString(f3));
        this.cpl.k(Float.toString(f4));
        this.cpm.k(Float.toString(f5));
        this.cpi.setBackground(this.cph);
    }

    public boolean hasChanged() {
        return this.liN.hasChanged() || this.cpk.hasChanged() || this.cpl.hasChanged() || this.cpm.hasChanged();
    }
}

