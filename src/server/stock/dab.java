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
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.util.SFVector3;

class dab
extends JPanel {
    private SFVector3 blw;
    private JTextField ekg;
    private JTextField ekh;
    private JTextField eki;
    private List bhx;
    private boolean bhw;
    final /* synthetic */ jah dB;

    dab(jah jah2, SFVector3 sFVector3) {
        this.dB = jah2;
        super(new FlowLayout());
        this.blw = null;
        this.bhx = new ArrayList();
        this.bhw = false;
        this.ekg = new JTextField("100000");
        this.ekh = new JTextField("100000");
        this.eki = new JTextField("100000");
        this.ekg.setPreferredSize(new Dimension(40, 18));
        this.ekh.setPreferredSize(new Dimension(40, 18));
        this.eki.setPreferredSize(new Dimension(40, 18));
        this.add(new JLabel("X:"));
        this.add(this.ekg);
        this.add(new JLabel("Y:"));
        this.add(this.ekh);
        this.add(new JLabel("Z:"));
        this.add(this.eki);
        jxz jxz2 = new jxz(this, jah2);
        jxy jxy2 = new jxy(this, jah2);
        this.ekg.addActionListener(jxz2);
        this.ekg.addFocusListener(jxy2);
        this.ekh.addActionListener(jxz2);
        this.ekh.addFocusListener(jxy2);
        this.eki.addActionListener(jxz2);
        this.eki.addFocusListener(jxy2);
        this.ap(sFVector3);
    }

    private void amI() {
        float f2 = Float.valueOf(this.ekg.getText()).floatValue();
        float f3 = Float.valueOf(this.ekh.getText()).floatValue();
        float f4 = Float.valueOf(this.eki.getText()).floatValue();
        this.ap(new SFVector3(f2, f3, f4));
    }

    public void addActionListener(ActionListener actionListener) {
        this.bhx.add(actionListener);
    }

    void ap(SFVector3 sFVector3) {
        if (this.bhw) {
            return;
        }
        this.bhw = true;
        SFVector3 sFVector32 = this.blw;
        this.blw = sFVector3;
        this.ekg.setText(Float.valueOf(this.blw.x).toString());
        this.ekh.setText(Float.valueOf(this.blw.y).toString());
        this.eki.setText(Float.valueOf(this.blw.z).toString());
        this.bhw = false;
        if (sFVector32 == null || !sFVector32.equals(this.blw)) {
            for (ActionListener actionListener : this.bhx) {
                actionListener.actionPerformed(new ActionEvent(this, 0, ""));
            }
        }
    }

    SFVector3 amJ() {
        return this.blw;
    }

    static /* synthetic */ void a(dab dab2) {
        dab2.amI();
    }
}

