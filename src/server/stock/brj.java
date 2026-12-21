// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;

class brj
extends JPanel {
    private JTextField cNq;
    private JSlider cNr;
    private Double cFk;
    private Double cFl;
    private Double cNs;
    private Object JJ;
    private boolean bhw;
    private List bhx;
    final /* synthetic */ jah dB;

    public brj(jah jah2, Object object, Double d2, Double d3) {
        this.dB = jah2;
        super(new FlowLayout());
        this.cNq = null;
        this.cNr = null;
        this.cFk = -10.0;
        this.cFl = 15.0;
        this.cNs = 0.1;
        this.JJ = null;
        this.bhw = false;
        this.bhx = new ArrayList();
        this.cFk = d2;
        this.cFl = d3;
        this.cNq = new JTextField();
        this.cNq.setPreferredSize(new Dimension(100, 15));
        this.cNq.addActionListener(new isi(this, jah2));
        this.cNq.addFocusListener(new isk(this, jah2));
        this.add(this.cNq);
        this.JJ = object;
        this.cNr = new JSlider();
        this.cNr.setSize(new Dimension(100, 15));
        this.Vy();
        this.cNr.addChangeListener(new ism(this, jah2));
        this.add(new JLabel(this.cFk.toString()));
        this.add(this.cNr);
        this.add(new JLabel(this.cFl.toString()));
        this.setValue(object);
    }

    private void Vx() {
        String string = this.cNq.getText();
        try {
            if (this.JJ instanceof Integer) {
                this.setValue(Integer.valueOf(string));
            } else if (this.JJ instanceof Float) {
                this.setValue(Float.valueOf(string));
            } else if (this.JJ instanceof Double) {
                this.setValue(Double.valueOf(string));
            } else if (this.JJ instanceof Long) {
                this.setValue(Long.valueOf(string));
            } else {
                dkh.c(5, this.getClass().getName(), "handleTextValueChanged() : unhandled value type");
            }
        }
        catch (Exception exception) {
            JOptionPane.showMessageDialog(this, "Invalid Input '" + string + "'");
            this.setValue(this.JJ);
        }
    }

    public void addActionListener(ActionListener actionListener) {
        this.bhx.add(actionListener);
    }

    public Object getValue() {
        return this.JJ;
    }

    private void setValue(Object object) {
        Double d2;
        if (this.bhw) {
            return;
        }
        this.bhw = true;
        Object object2 = this.JJ;
        this.JJ = object;
        if (this.JJ instanceof Double) {
            d2 = (Double)this.JJ;
            this.cNq.setText(Float.valueOf(d2.floatValue()).toString());
        } else {
            this.cNq.setText(object.toString());
        }
        d2 = 0.0;
        if (this.JJ instanceof Double) {
            d2 = (Double)this.JJ;
        } else if (this.JJ instanceof Float) {
            d2 = ((Float)this.JJ).doubleValue();
        } else if (this.JJ instanceof Integer) {
            d2 = ((Integer)this.JJ).doubleValue();
        } else if (this.JJ instanceof Long) {
            d2 = ((Long)this.JJ).doubleValue();
        } else {
            dkh.c(5, this.getClass().getName(), "setValue() : unhandled value type");
            return;
        }
        int n2 = (int)((d2 - this.cFk) / this.cNs);
        this.cNr.setValue(n2);
        this.bhw = false;
        if (this.JJ != object2) {
            for (ActionListener actionListener : this.bhx) {
                actionListener.actionPerformed(new ActionEvent(this, 0, ""));
            }
        }
    }

    private void Vy() {
        int n2 = (int)((this.cFl - this.cFk) / this.cNs);
        this.cNr.setMinimum(0);
        this.cNr.setMaximum(n2);
    }

    static /* synthetic */ void a(brj brj2) {
        brj2.Vx();
    }

    static /* synthetic */ Double b(brj brj2) {
        return brj2.cFk;
    }

    static /* synthetic */ JSlider c(brj brj2) {
        return brj2.cNr;
    }

    static /* synthetic */ Double d(brj brj2) {
        return brj2.cNs;
    }

    static /* synthetic */ Object e(brj brj2) {
        return brj2.JJ;
    }

    static /* synthetic */ void a(brj brj2, Object object) {
        brj2.setValue(object);
    }
}

