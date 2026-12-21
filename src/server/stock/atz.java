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

class atz
extends JPanel {
    lvo bhu;
    JSlider bhv;
    SFColorRGBA TY;
    boolean bhw;
    List bhx;
    final /* synthetic */ jah dB;

    public void addActionListener(ActionListener actionListener) {
        this.bhx.add(actionListener);
    }

    public atz(jah jah2, SFColorRGBA sFColorRGBA) {
        this.dB = jah2;
        super(new FlowLayout());
        this.bhu = null;
        this.bhv = null;
        this.TY = null;
        this.bhw = false;
        this.bhx = new ArrayList();
        this.bhu = new lvo(jah2);
        this.bhu.setPreferredSize(new Dimension(20, 20));
        atz atz2 = this;
        this.bhu.addActionListener(new elr(this, jah2, atz2));
        this.add(this.bhu);
        this.add(new JLabel("A:"));
        this.bhv = new JSlider();
        this.bhv.setMinimum(0);
        this.bhv.setMaximum(255);
        this.bhv.setPreferredSize(new Dimension(100, 20));
        this.bhv.addChangeListener(new elq(this, jah2));
        this.add(this.bhv);
        this.h(sFColorRGBA);
    }

    private void h(SFColorRGBA sFColorRGBA) {
        if (this.bhw) {
            return;
        }
        this.bhw = true;
        SFColorRGBA sFColorRGBA2 = this.TY;
        this.TY = sFColorRGBA;
        Color color = sFColorRGBA.getColor();
        Color color2 = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
        this.bhu.setBackground(color2);
        this.bhu.setColor(color2);
        this.bhu.updateUI();
        this.bhv.setValue((int)(sFColorRGBA.a * 255.0f));
        this.bhw = false;
        if (sFColorRGBA2 == null || !this.TY.equals(sFColorRGBA2)) {
            for (ActionListener actionListener : this.bhx) {
                actionListener.actionPerformed(new ActionEvent(this, 0, ""));
            }
        }
    }

    public SFColorRGBA Ej() {
        return this.TY;
    }

    static /* synthetic */ void a(atz atz2, SFColorRGBA sFColorRGBA) {
        atz2.h(sFColorRGBA);
    }
}

