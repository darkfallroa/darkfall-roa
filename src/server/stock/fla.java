// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class fla {
    dkh Ua = dkh.aqz();
    gzz bpG = null;
    gzz bpH = null;
    gzz ggy = null;
    JButton Nv = null;
    JButton Ns = null;
    n fGx = null;
    JDialog bpJ = null;

    private void it() {
    }

    public n a(Frame frame, String string, String string2) {
        if (this.fGx == null) {
            this.fGx = new n(3, 3, 3);
        }
        this.bpJ = new JDialog(frame);
        this.bpJ.setTitle(string);
        this.bpJ.setModal(true);
        this.bpJ.getContentPane().setLayout(new BorderLayout());
        JPanel jPanel = new JPanel(new FlowLayout());
        this.bpJ.getContentPane().add((Component)jPanel, "North");
        jPanel.add(new JLabel(string2));
        JPanel jPanel2 = new JPanel(new FlowLayout());
        this.bpJ.getContentPane().add((Component)jPanel2, "Center");
        this.bpG = new gzz("X", Integer.toString(this.fGx.X));
        jPanel2.add(this.bpG);
        this.bpH = new gzz("Y", Integer.toString(this.fGx.Y));
        jPanel2.add(this.bpH);
        this.ggy = new gzz("Z", Integer.toString(this.fGx.D));
        jPanel2.add(this.ggy);
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.bpJ.getContentPane().add((Component)jPanel3, "South");
        this.Nv = new JButton("OK");
        this.Nv.addActionListener(new fjt(this));
        jPanel3.add(this.Nv);
        this.Ns = new JButton("Cancel");
        this.Ns.addActionListener(new fjs(this));
        jPanel3.add(this.Ns);
        this.bpJ.setSize(new Dimension(250, 200));
        this.bpJ.setVisible(true);
        return this.fGx;
    }

    public void f(n n2) {
        this.fGx = n2;
        if (this.bpG != null && this.bpH != null && this.ggy != null) {
            this.bpG.k(Integer.toString(n2.X));
            this.bpH.k(Integer.toString(n2.Y));
            this.ggy.k(Integer.toString(n2.D));
        }
    }

    protected void e(ActionEvent actionEvent) {
        try {
            int n2 = Integer.parseInt(this.bpG.ait());
            int n3 = Integer.parseInt(this.bpH.ait());
            int n4 = Integer.parseInt(this.ggy.ait());
            this.fGx = new n(n2, n3, n4);
            this.bpJ.dispose();
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, this.getClass().getName(), "Wrong number format!");
        }
    }

    protected void g(ActionEvent actionEvent) {
        this.bpJ.dispose();
    }
}

