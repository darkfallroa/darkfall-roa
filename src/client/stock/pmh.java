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

public class pmh
extends JInternalFrame {
    JTextField bojd;
    JTextField bzsv;
    private JTextField capz;
    private JButton boje;
    private JButton bojf;
    private JPanel bnsg;
    private JPanel bojg;
    private JPanel bnxx;
    JList bojh;
    plv caqa;
    List boji;
    private nhv ajf = nhv.sgx();

    public pmh(plv plv2) {
        this.caqa = plv2;
        this.bnsg = new JPanel();
        this.setContentPane(this.bnsg);
        this.bnsg.setLayout(new BorderLayout());
        this.bnsg.add((Component)this.rxo(), "North");
        this.bnsg.add((Component)this.rxp(), "Center");
        this.pack();
        Point point = plv2.getLocation();
        this.setLocation((int)point.getX() + 100, (int)point.getY() + 100);
        this.setVisible(true);
    }

    void aal(Point point) {
        int n = this.bojh.locationToIndex(point);
        if (n != -1) {
            this.caqa.aaa((TreePath)this.bojh.getSelectedValue());
        }
    }

    private JPanel rxo() {
        this.bojd = new JTextField(25);
        this.bzsv = new JTextField(25);
        this.capz = new JTextField(25);
        this.boje = new JButton("Search");
        this.boje.addActionListener(new pmi(this));
        this.bojf = new JButton("Cancel");
        this.bojf.addActionListener(new pmj(this));
        JPanel jPanel = new JPanel(new FlowLayout());
        jPanel.add(this.boje);
        jPanel.add(this.bojf);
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
        jPanel2.add((Component)this.bojd, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)new JLabel("NodeType"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel2.add((Component)this.bzsv, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)new JLabel("NodeValue"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel2.add((Component)this.capz, gridBagConstraints);
        gridBagConstraints.anchor = 13;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)jPanel, gridBagConstraints);
        return jPanel2;
    }

    private JPanel rxp() {
        JPanel jPanel = new JPanel();
        this.bojh = new JList();
        this.bojh.setSelectionMode(0);
        this.bojh.addMouseListener(new pmk(this));
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.weightx = 100.0;
        gridBagConstraints.weighty = 100.0;
        gridBagConstraints.fill = 1;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel.add((Component)new JScrollPane(this.bojh), gridBagConstraints);
        return jPanel;
    }
}

