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

public class nzt
extends JPanel {
    private boolean bwbu = false;
    JSlider bwja = null;
    private JLabel bwjb = new JLabel("title");
    JTextField bwjc = new JTextField(6);
    private float gnw = 10.0f;
    private float hbl = 0.0f;
    float bwjd = 1.0f;
    private float bwje = 0.0f;
    private float bwjf = 2.0f;
    private boolean bwbx = false;
    private long bwjg = 0L;
    private boolean bwjh = false;
    private nvb bwji;

    public nzt() {
        this.tfq();
    }

    public nzt(String string, float f, float f2, float f3, int n) {
        this.bwbx = true;
        this.bwjf = n;
        this.gnw = f2;
        this.hbl = f;
        this.bwje = f3;
        this.bwjb.setText(string);
        this.tfq();
    }

    public nzt(String string, float f, float f2, float f3, int n, boolean bl) {
        this.bwjf = n;
        this.bwbx = bl;
        this.gnw = f2;
        this.hbl = f;
        this.bwje = f3;
        this.bwjb.setText(string);
        this.tfq();
    }

    private void tfq() {
        this.bwjd = (float)Math.pow(10.0, this.bwjf);
        int n = (int)(this.hbl * this.bwjd);
        int n2 = (int)(this.gnw * this.bwjd);
        if (this.bwje > this.gnw) {
            nhv.aav(4, "spenefett.worldbuilder.gui.component.SFSliderPanel", "SFSliderPanel() : CurrentValue [" + this.bwje + "] is bigger than MaxValue [" + this.gnw + "]. Setting CurrentValue to Max!");
            this.bwje = this.gnw;
        }
        this.setLayout(new FlowLayout(2, 4, 4));
        this.bwja = new JSlider(n, n2);
        this.bwja.setValue((int)(this.bwje * this.bwjd));
        this.bwja.setBorder(new EtchedBorder());
        this.bwjc.setText(Float.toString(this.bwje));
        this.bwjc.setBackground(Color.WHITE);
        this.bwjc.setOpaque(true);
        this.add(this.bwjb);
        this.add(this.bwja);
        this.add(this.bwjc);
        this.bwja.addChangeListener(new nzu(this));
        this.bwjc.addKeyListener(new nzv(this));
        if (this.bwbx) {
            this.setBorder(new EtchedBorder());
        }
    }

    public void aab(ChangeListener changeListener) {
        this.bwja.addChangeListener(changeListener);
    }

    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.bwja) {
            this.bwbu = true;
        }
    }

    public boolean nbh() {
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }

    public float cod() {
        return (float)this.bwja.getValue() / this.bwjd;
    }

    public void azw(float f) {
        this.bwja.setValue((int)(f * this.bwjd));
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.bwja.setEnabled(bl);
        this.bwjc.setEnabled(bl);
    }

    public void aad(KeyEvent keyEvent) {
        if (!this.bwjh) {
            this.bwjg = System.currentTimeMillis();
            this.bwji = new nzw(this);
            this.bwji.bmb();
        } else {
            this.bwjg = System.currentTimeMillis();
        }
    }

    void tgj() {
        this.bwjh = true;
        while (System.currentTimeMillis() < this.bwjg + 500L) {
            try {
                Thread.sleep(50L);
            }
            catch (Exception exception) {}
        }
        float f = 0.0f;
        try {
            f = Float.parseFloat(this.bwjc.getText());
        }
        catch (NumberFormatException numberFormatException) {
            f = (float)((double)this.bwja.getMinimum() / (double)this.bwjd);
            nhv.aav(0, "spenefett.worldbuilder.gui.component.SFSliderPanel", "applyLabelChange() : Not a valid number: " + this.bwjc.getText());
            Toolkit.getDefaultToolkit().beep();
        }
        int n = (int)(f * this.bwjd);
        this.bwja.setValue(n);
        this.bwbu = true;
        System.out.println("Changed value to " + f);
        this.bwjh = false;
    }

    public void aby(float f) {
        this.gnw = f;
        int n = (int)(f * this.bwjd);
        this.bwja.setMaximum(n);
    }

    public void abz(float f) {
        this.hbl = f;
        int n = (int)(f * this.bwjd);
        this.bwja.setMinimum(n);
    }

    public void abe(float f) {
        this.bwje = f;
        if (this.bwje > this.gnw) {
            nhv.aav(4, "spenefett.worldbuilder.gui.component.SFSliderPanel", "SFSliderPanel() : CurrentValue [" + this.bwje + "] is bigger than MaxValue [" + this.gnw + "]. Setting CurrentValue to Max!");
            this.bwje = this.gnw;
        }
        this.bwja.setValue((int)(this.bwje * this.bwjd));
    }

    public void bvn(String string) {
        this.bwjb.setText(string);
    }

    public boolean tgk() {
        return this.bwja.getValueIsAdjusting();
    }

    public void bqv(boolean bl) {
        this.bwja.setPaintTicks(bl);
        if (bl) {
            this.bwja.setMajorTickSpacing((int)((double)(this.bwjd * this.gnw) / 4.0));
            this.bwja.setMinorTickSpacing((int)((double)(this.bwjd * this.hbl) / 10.0));
        }
    }
}

