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

public class bfz
extends JPanel
implements ActionListener {
    private boolean awK = false;
    private Color cph = null;
    private JButton cpi = null;
    private JInternalFrame cpj = null;
    private gzz cpk = null;
    private gzz cpl = null;
    private gzz cpm = null;
    private Dimension cpn = new Dimension(300, 40);
    private boolean dy = true;
    protected lza cpo;

    public bfz() {
        this(null, null, "Color", new Color(1, 1, 1), false);
    }

    public bfz(dqj dqj2, lza lza2, String string, Color color) {
        this(dqj2, lza2, string, color, true);
    }

    public bfz(dqj dqj2, lza lza2, String string, Color color, boolean bl2) {
        this.dy = bl2;
        this.cpj = dqj2;
        this.cpo = lza2;
        this.cph = color;
        this.setLayout(new FlowLayout(2));
        float f2 = (float)this.cph.getAlpha() / 255.0f;
        float f3 = (float)this.cph.getRed() / 255.0f;
        float f4 = (float)this.cph.getGreen() / 255.0f;
        float f5 = (float)this.cph.getBlue() / 255.0f;
        JLabel jLabel = new JLabel(string);
        this.add(jLabel);
        this.cpk = new gzz("R", Float.toString(f3), false);
        this.cpk.md(4);
        this.add(this.cpk);
        this.cpl = new gzz("G", Float.toString(f4), false);
        this.cpl.md(4);
        this.add(this.cpl);
        this.cpm = new gzz("B", Float.toString(f5), false);
        this.cpm.md(4);
        this.add(this.cpm);
        this.cpi = new JButton();
        Dimension dimension = new Dimension(40, 20);
        this.cpi.setPreferredSize(dimension);
        this.cpi.setBackground(this.cph);
        this.cpi.addActionListener(this);
        this.add(this.cpi);
        this.setPreferredSize(this.cpn);
        if (this.dy) {
            this.setBorder(new EtchedBorder());
        }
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
            this.cpj.getDesktopPane().add(this.cpo);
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
        return this.cph;
    }

    public void setColor(Color color) {
        this.cph = color;
        float f2 = (float)this.cph.getRed() / 255.0f;
        float f3 = (float)this.cph.getGreen() / 255.0f;
        float f4 = (float)this.cph.getBlue() / 255.0f;
        this.cpk.k(Float.toString(f2));
        this.cpl.k(Float.toString(f3));
        this.cpm.k(Float.toString(f4));
        this.cpi.setBackground(this.cph);
        this.cpi.setForeground(this.cph);
    }

    public boolean hasChanged() {
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }

    public void b(JInternalFrame jInternalFrame) {
        this.cpj = jInternalFrame;
    }

    public void a(lza lza2) {
        this.cpo = lza2;
    }
}

