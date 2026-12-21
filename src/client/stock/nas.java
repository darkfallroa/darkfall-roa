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
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.tree.TreePath;

public class nas
extends JFrame {
    private final nbu bojc;
    private JTextField bojd;
    private JButton boje;
    private JButton bojf;
    private JPanel bnsg;
    private JPanel bojg;
    private JPanel bnxx;
    JList bojh;
    private List boji;

    public nas(nbu nbu2, Point point) {
        this.bojc = nbu2;
        this.bnsg = new JPanel();
        this.setContentPane(this.bnsg);
        this.bnsg.setLayout(new BorderLayout());
        this.bnsg.add((Component)this.rxo(), "North");
        this.bnsg.add((Component)this.rxp(), "Center");
        this.bojd.addKeyListener(new nat(this));
        this.setSize(500, 300);
        this.setLocation((int)point.getX() + 100, (int)point.getY() + 100);
        this.setVisible(true);
    }

    private JPanel rxo() {
        this.bojd = new JTextField(2);
        this.boje = new JButton("Search");
        this.boje.addActionListener(new nau(this));
        this.bojf = new JButton("Cancel");
        this.bojf.addActionListener(new nav(this));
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
        gridBagConstraints.anchor = 13;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)jPanel, gridBagConstraints);
        return jPanel2;
    }

    private JPanel rxp() {
        JPanel jPanel = new JPanel();
        this.bojh = new JList();
        this.bojh.setSelectionMode(0);
        this.bojh.addMouseListener(new naw(this));
        this.bojh.addKeyListener(new nax(this));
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

    void rxq() {
        String string = this.bojd.getText();
        if (string != null && string.trim() == "") {
            string = null;
        }
        this.boji = this.bojc.bpx(string);
        DefaultListModel defaultListModel = new DefaultListModel();
        for (int i = 0; i < this.boji.size(); ++i) {
            defaultListModel.addElement(this.boji.get(i));
        }
        this.bojh.setModel(defaultListModel);
        if (this.boji.size() <= 10) {
            this.bojh.setVisibleRowCount(this.boji.size());
        } else {
            this.bojh.setVisibleRowCount(10);
        }
    }

    void dvv(int n) {
        if (n == -1) {
            nhv.aav(0, "SFXMLSearchDialog", "showSelectedPath() List is empty.");
        } else {
            this.bojc.aaa((TreePath)this.bojh.getSelectedValue());
        }
    }
}

