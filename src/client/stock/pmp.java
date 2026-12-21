// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.FocusEvent;
import java.text.NumberFormat;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.LayoutStyle;
import javax.swing.event.ChangeEvent;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;

public class pmp
extends JPanel {
    private static boolean caqu;
    private final pmr caqv;
    private boolean Enabled;
    private float caqw;
    private int caqx;
    private JLabel caqy;
    JCheckBox caqz;
    JFormattedTextField cara;
    JButton bwhm;
    JSlider bwja;

    public static void bsc(boolean bl) {
        caqu = bl;
    }

    public pmp(pmr pmr2) {
        this.caqv = pmr2;
        this.cpz();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof pmp)) {
            return false;
        }
        pmp pmp2 = (pmp)object;
        return !(this.caqy.getText() == null ? pmp2.caqy.getText() != null : !this.caqy.getText().equals(pmp2.caqy.getText()));
    }

    public float uai() {
        Float f = (Float)this.cara.getValue();
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public String uaj() {
        return this.caqy.getText();
    }

    public int uak() {
        return this.bwja.getValue();
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.caqy.getText() == null ? 0 : this.caqy.getText().hashCode());
        return n2;
    }

    @Override
    public boolean isEnabled() {
        return this.Enabled;
    }

    public boolean ual() {
        return this.caqz.isSelected();
    }

    @Override
    public void setEnabled(boolean bl) {
        this.caqz.setEnabled(bl);
        this.bwja.setEnabled(bl);
        this.cara.setEnabled(bl);
        this.Enabled = bl;
    }

    public void bal(float f) {
        if (f > 1.0f) {
            f /= 100.0f;
        }
        this.caqw = f;
        this.cara.setValue(Float.valueOf(f));
    }

    public void bxi(String string) {
        this.caqy.setText(string);
    }

    public void edr(int n) {
        this.caqx = n;
        this.bwja.setValue(n);
    }

    private void cpz() {
        this.caqy = new JLabel();
        this.bwja = new JSlider();
        this.cara = new JFormattedTextField();
        this.bwhm = new JButton();
        this.caqz = new JCheckBox();
        this.setMaximumSize(new Dimension(420, 40));
        this.setMinimumSize(new Dimension(420, 40));
        this.setPreferredSize(new Dimension(420, 40));
        pmq pmq2 = new pmq(this);
        this.caqy.setText("");
        this.caqz.setText("");
        this.caqz.setToolTipText("Select it to hold the value.");
        this.caqz.addActionListener(pmq2);
        this.caqz.setFocusable(false);
        this.bwja.setMajorTickSpacing(10);
        this.bwja.setMinorTickSpacing(5);
        this.bwja.setMinimum(0);
        this.bwja.setMaximum(100);
        this.bwja.setPaintTrack(true);
        this.bwja.setSnapToTicks(true);
        this.bwja.addChangeListener(pmq2);
        this.bwja.setFocusable(false);
        this.cara.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getPercentInstance())));
        this.cara.setHorizontalAlignment(11);
        this.cara.addFocusListener(pmq2);
        this.bwhm.setText("Remove");
        this.bwhm.setFocusable(false);
        this.bwhm.addActionListener(pmq2);
        GroupLayout groupLayout = new GroupLayout(this);
        this.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.caqy, -2, 144, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.caqz).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwja, -2, 108, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cara, -2, 44, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwhm).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwja, -1, -1, Short.MAX_VALUE).addComponent(this.caqz).addComponent(this.caqy, -2, 23, -2).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cara, -2, 23, -2).addComponent(this.bwhm, -1, -1, Short.MAX_VALUE))).addContainerGap()));
    }

    void agq(ActionEvent actionEvent) {
        this.cara.setEnabled(!this.caqz.isSelected());
        this.bwja.setEnabled(!this.caqz.isSelected());
    }

    void aab(FocusEvent focusEvent) {
        float f;
        if (caqu) {
            return;
        }
        String string = this.cara.getText();
        if (string == null) {
            f = 0.0f;
        } else {
            string = string.replace("%", "");
            try {
                f = Float.parseFloat(string);
            }
            catch (NumberFormatException numberFormatException) {
                f = 0.0f;
            }
            float f2 = f % 5.0f;
            int n = Math.round(f2 / 5.0f) * 5;
            f = f - f2 + (float)n;
            if (f > 1.0f) {
                f /= 100.0f;
            }
        }
        if (this.caqw == f) {
            return;
        }
        this.cara.setValue(Float.valueOf(f));
        this.caqw = f;
        caqu = true;
        this.caqv.aaa(this, true);
        caqu = false;
    }

    void agr(ActionEvent actionEvent) {
        this.caqv.aaa(this);
    }

    void aaj(ChangeEvent changeEvent) {
        if (caqu) {
            return;
        }
        if (this.caqx == this.bwja.getValue()) {
            return;
        }
        this.caqx = this.bwja.getValue();
        caqu = true;
        this.caqv.aaa(this, false);
        caqu = false;
    }
}

