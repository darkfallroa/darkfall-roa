// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Point;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.tree.TreePath;

public class dsl
extends JInternalFrame {
    private JTextField eCK;
    private JTextField eCL;
    private JTextField eCM;
    private JButton cHH;
    private JButton Ns;
    private JPanel eCN;
    private JPanel eCO;
    private JPanel Wz;
    private JList eCP;
    private cpx eCQ;
    private List eCR;
    private dkh Ua = dkh.aqz();

    public dsl(cpx cpx2) {
        this.eCQ = cpx2;
        this.eCN = new JPanel();
        this.setContentPane(this.eCN);
        this.eCN.setLayout(new BorderLayout());
        this.eCN.add((Component)this.aub(), "North");
        this.eCN.add((Component)this.auc(), "Center");
        this.pack();
        Point point = cpx2.getLocation();
        this.setLocation((int)point.getX() + 100, (int)point.getY() + 100);
        this.setVisible(true);
    }

    private void e(Point point) {
        int n2 = this.eCP.locationToIndex(point);
        if (n2 != -1) {
            this.eCQ.a((TreePath)this.eCP.getSelectedValue());
        }
    }

    private JPanel aub() {
        this.eCK = new JTextField(25);
        this.eCL = new JTextField(25);
        this.eCM = new JTextField(25);
        this.cHH = new JButton("Search");
        this.cHH.addActionListener(new itn(this));
        this.Ns = new JButton("Cancel");
        this.Ns.addActionListener(new isw(this));
        JPanel jPanel = new JPanel(new FlowLayout());
        jPanel.add(this.cHH);
        jPanel.add(this.Ns);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel2.add((Component)new JLabel("NodeName"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel2.add((Component)this.eCK, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)new JLabel("NodeType"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel2.add((Component)this.eCL, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)new JLabel("NodeValue"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel2.add((Component)this.eCM, gridBagConstraints);
        gridBagConstraints.anchor = 13;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)jPanel, gridBagConstraints);
        return jPanel2;
    }

    private JPanel auc() {
        JPanel jPanel = new JPanel();
        this.eCP = new JList();
        this.eCP.setSelectionMode(0);
        this.eCP.addMouseListener(new isy(this));
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.weightx = 100.0;
        gridBagConstraints.weighty = 100.0;
        gridBagConstraints.fill = 1;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel.add((Component)new JScrollPane(this.eCP), gridBagConstraints);
        return jPanel;
    }

    static /* synthetic */ JTextField a(dsl dsl2) {
        return dsl2.eCK;
    }

    static /* synthetic */ JTextField b(dsl dsl2) {
        return dsl2.eCL;
    }

    static /* synthetic */ List a(dsl dsl2, List list) {
        dsl2.eCR = list;
        return dsl2.eCR;
    }

    static /* synthetic */ cpx c(dsl dsl2) {
        return dsl2.eCQ;
    }

    static /* synthetic */ List d(dsl dsl2) {
        return dsl2.eCR;
    }

    static /* synthetic */ JList e(dsl dsl2) {
        return dsl2.eCP;
    }

    static /* synthetic */ void a(dsl dsl2, Point point) {
        dsl2.e(point);
    }
}

