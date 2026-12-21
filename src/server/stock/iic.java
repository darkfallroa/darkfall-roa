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

public class iic
extends JFrame {
    private final hjq iSP;
    private JTextField eCK;
    private JButton cHH;
    private JButton Ns;
    private JPanel eCN;
    private JPanel eCO;
    private JPanel Wz;
    private JList eCP;
    private List eCR;

    public iic(hjq hjq2, Point point) {
        this.iSP = hjq2;
        this.eCN = new JPanel();
        this.setContentPane(this.eCN);
        this.eCN.setLayout(new BorderLayout());
        this.eCN.add((Component)this.aub(), "North");
        this.eCN.add((Component)this.auc(), "Center");
        this.eCK.addKeyListener(new llm(this));
        this.setSize(500, 300);
        this.setLocation((int)point.getX() + 100, (int)point.getY() + 100);
        this.setVisible(true);
    }

    private JPanel aub() {
        this.eCK = new JTextField(2);
        this.cHH = new JButton("Search");
        this.cHH.addActionListener(new llh(this));
        this.Ns = new JButton("Cancel");
        this.Ns.addActionListener(new lli(this));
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
        gridBagConstraints.anchor = 13;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel2.add((Component)jPanel, gridBagConstraints);
        return jPanel2;
    }

    private JPanel auc() {
        JPanel jPanel = new JPanel();
        this.eCP = new JList();
        this.eCP.setSelectionMode(0);
        this.eCP.addMouseListener(new llp(this));
        this.eCP.addKeyListener(new llq(this));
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

    private void bEP() {
        String string = this.eCK.getText();
        if (string != null && string.trim() == "") {
            string = null;
        }
        this.eCR = this.iSP.lO(string);
        DefaultListModel defaultListModel = new DefaultListModel();
        for (int i2 = 0; i2 < this.eCR.size(); ++i2) {
            defaultListModel.addElement(this.eCR.get(i2));
        }
        this.eCP.setModel(defaultListModel);
        if (this.eCR.size() <= 10) {
            this.eCP.setVisibleRowCount(this.eCR.size());
        } else {
            this.eCP.setVisibleRowCount(10);
        }
    }

    private void CJ(int n2) {
        if (n2 == -1) {
            dkh.c(0, "SFXMLSearchDialog", "showSelectedPath() List is empty.");
        } else {
            this.iSP.a((TreePath)this.eCP.getSelectedValue());
        }
    }

    static /* synthetic */ void a(iic iic2) {
        iic2.bEP();
    }

    static /* synthetic */ JList b(iic iic2) {
        return iic2.eCP;
    }

    static /* synthetic */ void a(iic iic2, int n2) {
        iic2.CJ(n2);
    }
}

