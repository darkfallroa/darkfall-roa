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

public class fjw
extends JPanel {
    private static boolean gfJ;
    private final jak gfK;
    private boolean Enabled;
    private float gfL;
    private int gfM;
    private JLabel gfN;
    JCheckBox gfO;
    JFormattedTextField gfP;
    JButton akA;
    JSlider cNr;

    public static void iL(boolean bl2) {
        gfJ = bl2;
    }

    public fjw(jak jak2) {
        this.gfK = jak2;
        this.hf();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof fjw)) {
            return false;
        }
        fjw fjw2 = (fjw)object;
        return !(this.gfN.getText() == null ? fjw2.gfN.getText() != null : !this.gfN.getText().equals(fjw2.gfN.getText()));
    }

    public float aQv() {
        Float f2 = (Float)this.gfP.getValue();
        if (f2 == null) {
            return 0.0f;
        }
        return f2.floatValue();
    }

    public String aQw() {
        return this.gfN.getText();
    }

    public int aQx() {
        return this.cNr.getValue();
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.gfN.getText() == null ? 0 : this.gfN.getText().hashCode());
        return n3;
    }

    @Override
    public boolean isEnabled() {
        return this.Enabled;
    }

    public boolean aQy() {
        return this.gfO.isSelected();
    }

    @Override
    public void setEnabled(boolean bl2) {
        this.gfO.setEnabled(bl2);
        this.cNr.setEnabled(bl2);
        this.gfP.setEnabled(bl2);
        this.Enabled = bl2;
    }

    public void gh(float f2) {
        if (f2 > 1.0f) {
            f2 /= 100.0f;
        }
        this.gfL = f2;
        this.gfP.setValue(Float.valueOf(f2));
    }

    public void jf(String string) {
        this.gfN.setText(string);
    }

    public void tD(int n2) {
        this.gfM = n2;
        this.cNr.setValue(n2);
    }

    private void hf() {
        this.gfN = new JLabel();
        this.cNr = new JSlider();
        this.gfP = new JFormattedTextField();
        this.akA = new JButton();
        this.gfO = new JCheckBox();
        this.setMaximumSize(new Dimension(420, 40));
        this.setMinimumSize(new Dimension(420, 40));
        this.setPreferredSize(new Dimension(420, 40));
        dfo dfo2 = new dfo(this);
        this.gfN.setText("");
        this.gfO.setText("");
        this.gfO.setToolTipText("Select it to hold the value.");
        this.gfO.addActionListener(dfo2);
        this.gfO.setFocusable(false);
        this.cNr.setMajorTickSpacing(10);
        this.cNr.setMinorTickSpacing(5);
        this.cNr.setMinimum(0);
        this.cNr.setMaximum(100);
        this.cNr.setPaintTrack(true);
        this.cNr.setSnapToTicks(true);
        this.cNr.addChangeListener(dfo2);
        this.cNr.setFocusable(false);
        this.gfP.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getPercentInstance())));
        this.gfP.setHorizontalAlignment(11);
        this.gfP.addFocusListener(dfo2);
        this.akA.setText("Remove");
        this.akA.setFocusable(false);
        this.akA.addActionListener(dfo2);
        GroupLayout groupLayout = new GroupLayout(this);
        this.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.gfN, -2, 144, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.gfO).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cNr, -2, 108, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.gfP, -2, 44, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.akA).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cNr, -1, -1, Short.MAX_VALUE).addComponent(this.gfO).addComponent(this.gfN, -2, 23, -2).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.gfP, -2, 23, -2).addComponent(this.akA, -1, -1, Short.MAX_VALUE))).addContainerGap()));
    }

    void bO(ActionEvent actionEvent) {
        this.gfP.setEnabled(!this.gfO.isSelected());
        this.cNr.setEnabled(!this.gfO.isSelected());
    }

    void b(FocusEvent focusEvent) {
        float f2;
        if (gfJ) {
            return;
        }
        String string = this.gfP.getText();
        if (string == null) {
            f2 = 0.0f;
        } else {
            string = string.replace("%", "");
            try {
                f2 = Float.parseFloat(string);
            }
            catch (NumberFormatException numberFormatException) {
                f2 = 0.0f;
            }
            float f3 = f2 % 5.0f;
            int n2 = Math.round(f3 / 5.0f) * 5;
            f2 = f2 - f3 + (float)n2;
            if (f2 > 1.0f) {
                f2 /= 100.0f;
            }
        }
        if (this.gfL == f2) {
            return;
        }
        this.gfP.setValue(Float.valueOf(f2));
        this.gfL = f2;
        gfJ = true;
        this.gfK.a(this, true);
        gfJ = false;
    }

    void bP(ActionEvent actionEvent) {
        this.gfK.a(this);
    }

    void i(ChangeEvent changeEvent) {
        if (gfJ) {
            return;
        }
        if (this.gfM == this.cNr.getValue()) {
            return;
        }
        this.gfM = this.cNr.getValue();
        gfJ = true;
        this.gfK.a(this, false);
        gfJ = false;
    }
}

