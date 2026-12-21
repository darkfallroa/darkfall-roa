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

class pbl
extends JPanel {
    private SFVector3 czi;
    private JTextField bzji;
    private JTextField bzjj;
    private JTextField bzjk;
    private List bzil;
    private boolean yug;
    final /* synthetic */ ozk bzjl;

    pbl(ozk ozk2, SFVector3 sFVector3) {
        this.bzjl = ozk2;
        super(new FlowLayout());
        this.czi = null;
        this.bzil = new ArrayList();
        this.yug = false;
        this.bzji = new JTextField("100000");
        this.bzjj = new JTextField("100000");
        this.bzjk = new JTextField("100000");
        this.bzji.setPreferredSize(new Dimension(40, 18));
        this.bzjj.setPreferredSize(new Dimension(40, 18));
        this.bzjk.setPreferredSize(new Dimension(40, 18));
        this.add(new JLabel("X:"));
        this.add(this.bzji);
        this.add(new JLabel("Y:"));
        this.add(this.bzjj);
        this.add(new JLabel("Z:"));
        this.add(this.bzjk);
        pbm pbm2 = new pbm(this, ozk2);
        pbn pbn2 = new pbn(this, ozk2);
        this.bzji.addActionListener(pbm2);
        this.bzji.addFocusListener(pbn2);
        this.bzjj.addActionListener(pbm2);
        this.bzjj.addFocusListener(pbn2);
        this.bzjk.addActionListener(pbm2);
        this.bzjk.addFocusListener(pbn2);
        this.acz(sFVector3);
    }

    void twa() {
        float f = Float.valueOf(this.bzji.getText()).floatValue();
        float f2 = Float.valueOf(this.bzjj.getText()).floatValue();
        float f3 = Float.valueOf(this.bzjk.getText()).floatValue();
        this.acz(new SFVector3(f, f2, f3));
    }

    public void aah(ActionListener actionListener) {
        this.bzil.add(actionListener);
    }

    void acz(SFVector3 sFVector3) {
        if (this.yug) {
            return;
        }
        this.yug = true;
        SFVector3 sFVector32 = this.czi;
        this.czi = sFVector3;
        this.bzji.setText(Float.valueOf(this.czi.x).toString());
        this.bzjj.setText(Float.valueOf(this.czi.y).toString());
        this.bzjk.setText(Float.valueOf(this.czi.z).toString());
        this.yug = false;
        if (sFVector32 == null || !sFVector32.equals(this.czi)) {
            for (ActionListener actionListener : this.bzil) {
                actionListener.actionPerformed(new ActionEvent(this, 0, ""));
            }
        }
    }

    SFVector3 jel() {
        return this.czi;
    }
}

