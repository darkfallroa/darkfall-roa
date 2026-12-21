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

public class nwr {
    nhv ajf = nhv.sgx();
    nym bwcx = null;
    nym bwcy = null;
    JButton bwcz = null;
    JButton bojf = null;
    ngk bwda = null;
    JDialog bwdb = null;

    private void tes() {
    }

    public ngk aaa(Frame frame, String string, String string2, String string3, String string4) {
        if (this.bwda == null) {
            this.bwda = new ngk(0, 0);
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
        this.bwcx = new nym(string3, Integer.toString(this.bwda.qdc()));
        jPanel2.add(this.bwcx);
        this.bwcy = new nym(string4, Integer.toString(this.bwda.qdd()));
        jPanel2.add(this.bwcy);
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.bwdb.getContentPane().add((Component)jPanel3, "South");
        this.bwcz = new JButton("OK");
        this.bwcz.addActionListener(new nws(this));
        jPanel3.add(this.bwcz);
        this.bojf = new JButton("Cancel");
        this.bojf.addActionListener(new nwt(this));
        jPanel3.add(this.bojf);
        this.bwdb.setSize(new Dimension(250, 200));
        this.bwdb.setVisible(true);
        return this.bwda;
    }

    public void aak(ngk ngk2) {
        this.bwda = ngk2;
        if (this.bwcx != null && this.bwcy != null) {
            this.bwcx.bvb(Integer.toString(ngk2.qdc()));
            this.bwcy.bvb(Integer.toString(ngk2.qdd()));
        }
    }

    protected void aaj(ActionEvent actionEvent) {
        try {
            int n = Integer.parseInt(this.bwcx.ter());
            int n2 = Integer.parseInt(this.bwcy.ter());
            this.bwda = new ngk(n, n2);
            this.bwdb.dispose();
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, this.getClass().getName(), "Wrong number format!");
        }
    }

    protected void aak(ActionEvent actionEvent) {
        this.bwda = null;
        this.bwdb.dispose();
    }
}

