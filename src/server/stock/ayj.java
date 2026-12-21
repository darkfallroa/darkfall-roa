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

public class ayj {
    dkh Ua = dkh.aqz();
    gzz bpG = null;
    gzz bpH = null;
    JButton Nv = null;
    JButton Ns = null;
    o bpI = null;
    JDialog bpJ = null;

    private void it() {
    }

    public o a(Frame frame, String string, String string2, String string3, String string4) {
        if (this.bpI == null) {
            this.bpI = new o(0, 0);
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
        this.bpG = new gzz(string3, Integer.toString(this.bpI.getX()));
        jPanel2.add(this.bpG);
        this.bpH = new gzz(string4, Integer.toString(this.bpI.getY()));
        jPanel2.add(this.bpH);
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.bpJ.getContentPane().add((Component)jPanel3, "South");
        this.Nv = new JButton("OK");
        this.Nv.addActionListener(new err(this));
        jPanel3.add(this.Nv);
        this.Ns = new JButton("Cancel");
        this.Ns.addActionListener(new ero(this));
        jPanel3.add(this.Ns);
        this.bpJ.setSize(new Dimension(250, 200));
        this.bpJ.setVisible(true);
        return this.bpI;
    }

    public void b(o o2) {
        this.bpI = o2;
        if (this.bpG != null && this.bpH != null) {
            this.bpG.k(Integer.toString(o2.getX()));
            this.bpH.k(Integer.toString(o2.getY()));
        }
    }

    protected void e(ActionEvent actionEvent) {
        try {
            int n2 = Integer.parseInt(this.bpG.ait());
            int n3 = Integer.parseInt(this.bpH.ait());
            this.bpI = new o(n2, n3);
            this.bpJ.dispose();
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, this.getClass().getName(), "Wrong number format!");
        }
    }

    protected void g(ActionEvent actionEvent) {
        this.bpI = null;
        this.bpJ.dispose();
    }
}

