// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;
import javax.swing.event.ChangeListener;

public class lke
extends JPanel {
    private boolean awK = false;
    private JSlider cNr = null;
    private JLabel lms = new JLabel("title");
    private JTextField dMG = new JTextField(6);
    private float akd = 10.0f;
    private float erV = 0.0f;
    private float lmt = 1.0f;
    private float lmu = 0.0f;
    private float lmv = 2.0f;
    private boolean dy = false;
    private long lmw = 0L;
    private boolean lmx = false;
    private ahe aMO;

    public lke() {
        this.SC();
    }

    public lke(String string, float f2, float f3, float f4, int n2) {
        this.dy = true;
        this.lmv = n2;
        this.akd = f3;
        this.erV = f2;
        this.lmu = f4;
        this.lms.setText(string);
        this.SC();
    }

    public lke(String string, float f2, float f3, float f4, int n2, boolean bl2) {
        this.lmv = n2;
        this.dy = bl2;
        this.akd = f3;
        this.erV = f2;
        this.lmu = f4;
        this.lms.setText(string);
        this.SC();
    }

    private void SC() {
        this.lmt = (float)Math.pow(10.0, this.lmv);
        int n2 = (int)(this.erV * this.lmt);
        int n3 = (int)(this.akd * this.lmt);
        if (this.lmu > this.akd) {
            dkh.c(4, "spenefett.worldbuilder.gui.component.SFSliderPanel", "SFSliderPanel() : CurrentValue [" + this.lmu + "] is bigger than MaxValue [" + this.akd + "]. Setting CurrentValue to Max!");
            this.lmu = this.akd;
        }
        this.setLayout(new FlowLayout(2, 4, 4));
        this.cNr = new JSlider(n2, n3);
        this.cNr.setValue((int)(this.lmu * this.lmt));
        this.cNr.setBorder(new EtchedBorder());
        this.dMG.setText(Float.toString(this.lmu));
        this.dMG.setBackground(Color.WHITE);
        this.dMG.setOpaque(true);
        this.add(this.lms);
        this.add(this.cNr);
        this.add(this.dMG);
        this.cNr.addChangeListener(new juk(this));
        this.dMG.addKeyListener(new juj(this));
        if (this.dy) {
            this.setBorder(new EtchedBorder());
        }
    }

    public void a(ChangeListener changeListener) {
        this.cNr.addChangeListener(changeListener);
    }

    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.cNr) {
            this.awK = true;
        }
    }

    public boolean hasChanged() {
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }

    public float getValue() {
        return (float)this.cNr.getValue() / this.lmt;
    }

    public void jZ(float f2) {
        this.cNr.setValue((int)(f2 * this.lmt));
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.cNr.setEnabled(bl2);
        this.dMG.setEnabled(bl2);
    }

    public void h(KeyEvent keyEvent) {
        if (!this.lmx) {
            this.lmw = System.currentTimeMillis();
            this.aMO = new jue(this);
            this.aMO.start();
        } else {
            this.lmw = System.currentTimeMillis();
        }
    }

    private void cmK() {
        this.lmx = true;
        while (System.currentTimeMillis() < this.lmw + 500L) {
            try {
                Thread.sleep(50L);
            }
            catch (Exception exception) {}
        }
        float f2 = 0.0f;
        try {
            f2 = Float.parseFloat(this.dMG.getText());
        }
        catch (NumberFormatException numberFormatException) {
            f2 = (float)((double)this.cNr.getMinimum() / (double)this.lmt);
            dkh.c(0, "spenefett.worldbuilder.gui.component.SFSliderPanel", "applyLabelChange() : Not a valid number: " + this.dMG.getText());
            Toolkit.getDefaultToolkit().beep();
        }
        int n2 = (int)(f2 * this.lmt);
        this.cNr.setValue(n2);
        this.awK = true;
        System.out.println("Changed value to " + f2);
        this.lmx = false;
    }

    public void eQ(float f2) {
        this.akd = f2;
        int n2 = (int)(f2 * this.lmt);
        this.cNr.setMaximum(n2);
    }

    public void eR(float f2) {
        this.erV = f2;
        int n2 = (int)(f2 * this.lmt);
        this.cNr.setMinimum(n2);
    }

    public void ka(float f2) {
        this.lmu = f2;
        if (this.lmu > this.akd) {
            dkh.c(4, "spenefett.worldbuilder.gui.component.SFSliderPanel", "SFSliderPanel() : CurrentValue [" + this.lmu + "] is bigger than MaxValue [" + this.akd + "]. Setting CurrentValue to Max!");
            this.lmu = this.akd;
        }
        this.cNr.setValue((int)(this.lmu * this.lmt));
    }

    public void rN(String string) {
        this.lms.setText(string);
    }

    public boolean getValueIsAdjusting() {
        return this.cNr.getValueIsAdjusting();
    }

    public void oU(boolean bl2) {
        this.cNr.setPaintTicks(bl2);
        if (bl2) {
            this.cNr.setMajorTickSpacing((int)((double)(this.lmt * this.akd) / 4.0));
            this.cNr.setMinorTickSpacing((int)((double)(this.lmt * this.erV) / 10.0));
        }
    }

    static /* synthetic */ JSlider a(lke lke2) {
        return lke2.cNr;
    }

    static /* synthetic */ float b(lke lke2) {
        return lke2.lmt;
    }

    static /* synthetic */ JTextField c(lke lke2) {
        return lke2.dMG;
    }

    static /* synthetic */ void d(lke lke2) {
        lke2.cmK();
    }
}

