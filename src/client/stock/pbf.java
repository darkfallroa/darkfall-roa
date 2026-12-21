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

class pbf
extends JPanel {
    private JTextField bziu;
    JSlider bwja;
    Double bziv;
    private Double bziw;
    Double bzix;
    Object bodp;
    private boolean yug;
    private List bzil;
    final /* synthetic */ ozk bziy;

    public pbf(ozk ozk2, Object object, Double d, Double d2) {
        this.bziy = ozk2;
        super(new FlowLayout());
        this.bziu = null;
        this.bwja = null;
        this.bziv = -10.0;
        this.bziw = 15.0;
        this.bzix = 0.1;
        this.bodp = null;
        this.yug = false;
        this.bzil = new ArrayList();
        this.bziv = d;
        this.bziw = d2;
        this.bziu = new JTextField();
        this.bziu.setPreferredSize(new Dimension(100, 15));
        this.bziu.addActionListener(new pbg(this, ozk2));
        this.bziu.addFocusListener(new pbh(this, ozk2));
        this.add(this.bziu);
        this.bodp = object;
        this.bwja = new JSlider();
        this.bwja.setSize(new Dimension(100, 15));
        this.tvx();
        this.bwja.addChangeListener(new pbi(this, ozk2));
        this.add(new JLabel(this.bziv.toString()));
        this.add(this.bwja);
        this.add(new JLabel(this.bziw.toString()));
        this.aae(object);
    }

    void tvw() {
        String string = this.bziu.getText();
        try {
            if (this.bodp instanceof Integer) {
                this.aae(Integer.valueOf(string));
            } else if (this.bodp instanceof Float) {
                this.aae(Float.valueOf(string));
            } else if (this.bodp instanceof Double) {
                this.aae(Double.valueOf(string));
            } else if (this.bodp instanceof Long) {
                this.aae(Long.valueOf(string));
            } else {
                nhv.aav(5, this.getClass().getName(), "handleTextValueChanged() : unhandled value type");
            }
        }
        catch (Exception exception) {
            JOptionPane.showMessageDialog(this, "Invalid Input '" + string + "'");
            this.aae(this.bodp);
        }
    }

    public void aah(ActionListener actionListener) {
        this.bzil.add(actionListener);
    }

    public Object anl() {
        return this.bodp;
    }

    void aae(Object object) {
        Double d;
        if (this.yug) {
            return;
        }
        this.yug = true;
        Object object2 = this.bodp;
        this.bodp = object;
        if (this.bodp instanceof Double) {
            d = (Double)this.bodp;
            this.bziu.setText(Float.valueOf(d.floatValue()).toString());
        } else {
            this.bziu.setText(object.toString());
        }
        d = 0.0;
        if (this.bodp instanceof Double) {
            d = (Double)this.bodp;
        } else if (this.bodp instanceof Float) {
            d = ((Float)this.bodp).doubleValue();
        } else if (this.bodp instanceof Integer) {
            d = ((Integer)this.bodp).doubleValue();
        } else if (this.bodp instanceof Long) {
            d = ((Long)this.bodp).doubleValue();
        } else {
            nhv.aav(5, this.getClass().getName(), "setValue() : unhandled value type");
            return;
        }
        int n = (int)((d - this.bziv) / this.bzix);
        this.bwja.setValue(n);
        this.yug = false;
        if (this.bodp != object2) {
            for (ActionListener actionListener : this.bzil) {
                actionListener.actionPerformed(new ActionEvent(this, 0, ""));
            }
        }
    }

    private void tvx() {
        int n = (int)((this.bziw - this.bziv) / this.bzix);
        this.bwja.setMinimum(0);
        this.bwja.setMaximum(n);
    }
}

