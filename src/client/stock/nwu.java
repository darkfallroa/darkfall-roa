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

public class nwu {
    nhv ajf = nhv.sgx();
    nym bwcx = null;
    nym bwcy = null;
    nym bwde = null;
    JButton bwcz = null;
    JButton bojf = null;
    ngl bwdf = null;
    JDialog bwdb = null;

    private void tes() {
    }

    public ngl aaa(Frame frame, String string, String string2) {
        if (this.bwdf == null) {
            this.bwdf = new ngl(3, 3, 3);
        }
        this.bwdb = new JDialog(frame);
        this.bwdb.setTitle(string);
        this.bwdb.setModal(true);
        this.bwdb.getContentPane().setLayout(new BorderLayout());
        JPanel jPanel = new JPanel(new FlowLayout());
        this.bwdb.getContentPane().add((Component)jPanel, "North");
        jPanel.add(new JLabel(string2));
        JPanel jPanel2 = new JPanel(new FlowLayout());
        this.bwdb.getContentPane().add((Component)jPanel2, "Center");
        this.bwcx = new nym("X", Integer.toString(this.bwdf.X));
        jPanel2.add(this.bwcx);
        this.bwcy = new nym("Y", Integer.toString(this.bwdf.Y));
        jPanel2.add(this.bwcy);
        this.bwde = new nym("Z", Integer.toString(this.bwdf.btfs));
        jPanel2.add(this.bwde);
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.bwdb.getContentPane().add((Component)jPanel3, "South");
        this.bwcz = new JButton("OK");
        this.bwcz.addActionListener(new nwv(this));
        jPanel3.add(this.bwcz);
        this.bojf = new JButton("Cancel");
        this.bojf.addActionListener(new nww(this));
        jPanel3.add(this.bojf);
        this.bwdb.setSize(new Dimension(250, 200));
        this.bwdb.setVisible(true);
        return this.bwdf;
    }

    public void aam(ngl ngl2) {
        this.bwdf = ngl2;
        if (this.bwcx != null && this.bwcy != null && this.bwde != null) {
            this.bwcx.bvb(Integer.toString(ngl2.X));
            this.bwcy.bvb(Integer.toString(ngl2.Y));
            this.bwde.bvb(Integer.toString(ngl2.btfs));
        }
    }

    protected void aaj(ActionEvent actionEvent) {
        try {
            int n = Integer.parseInt(this.bwcx.ter());
            int n2 = Integer.parseInt(this.bwcy.ter());
            int n3 = Integer.parseInt(this.bwde.ter());
            this.bwdf = new ngl(n, n2, n3);
            this.bwdb.dispose();
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, this.getClass().getName(), "Wrong number format!");
        }
    }

    protected void aak(ActionEvent actionEvent) {
        this.bwdb.dispose();
    }
}

