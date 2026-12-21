// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import spenefett.util.SFColorRGBA;

class pba
extends JPanel {
    paz bzij;
    JSlider bzik;
    SFColorRGBA glo;
    boolean yug;
    List bzil;
    final /* synthetic */ ozk bzim;

    public void aah(ActionListener actionListener) {
        this.bzil.add(actionListener);
    }

    public pba(ozk ozk2, SFColorRGBA sFColorRGBA) {
        this.bzim = ozk2;
        super(new FlowLayout());
        this.bzij = null;
        this.bzik = null;
        this.glo = null;
        this.yug = false;
        this.bzil = new ArrayList();
        this.bzij = new paz(ozk2);
        this.bzij.setPreferredSize(new Dimension(20, 20));
        pba pba2 = this;
        this.bzij.addActionListener(new pbb(this, ozk2, pba2));
        this.add(this.bzij);
        this.add(new JLabel("A:"));
        this.bzik = new JSlider();
        this.bzik.setMinimum(0);
        this.bzik.setMaximum(255);
        this.bzik.setPreferredSize(new Dimension(100, 20));
        this.bzik.addChangeListener(new pbc(this, ozk2));
        this.add(this.bzik);
        this.aah(sFColorRGBA);
    }

    void aah(SFColorRGBA sFColorRGBA) {
        if (this.yug) {
            return;
        }
        this.yug = true;
        SFColorRGBA sFColorRGBA2 = this.glo;
        this.glo = sFColorRGBA;
        Color color = sFColorRGBA.getColor();
        Color color2 = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
        this.bzij.setBackground(color2);
        this.bzij.aab(color2);
        this.bzij.updateUI();
        this.bzik.setValue((int)(sFColorRGBA.a * 255.0f));
        this.yug = false;
        if (sFColorRGBA2 == null || !this.glo.equals(sFColorRGBA2)) {
            for (ActionListener actionListener : this.bzil) {
                actionListener.actionPerformed(new ActionEvent(this, 0, ""));
            }
        }
    }

    public SFColorRGBA tvu() {
        return this.glo;
    }
}

