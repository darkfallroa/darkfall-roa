// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Vector;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class cvi
extends JFrame {
    private gmu cJg = null;
    private Vector ebp = new Vector();
    private JComboBox ebq;
    private JComboBox ebr;
    private JComboBox ebs;
    private JTextField ebt;
    private JCheckBox ebu;
    private JList ebv;
    private DefaultListModel ebw;

    public cvi(gmu gmu2, eoe[] eoeArray) {
        this.cJg = gmu2;
        if (eoeArray != null) {
            for (int i2 = 0; i2 < eoeArray.length; ++i2) {
                this.ebp.add(eoeArray[i2].aFj());
            }
        }
        this.init();
    }

    private void init() {
        JLabel jLabel = new JLabel("FilterType");
        this.ebq = new JComboBox<String>(eoe.aFl());
        this.ebq.setEditable(false);
        JLabel jLabel2 = new JLabel("CheckType");
        this.ebr = new JComboBox<String>(eoe.aFk());
        this.ebr.setEditable(false);
        JLabel jLabel3 = new JLabel("Minimum LogLevel");
        this.ebs = new JComboBox<String>(eoe.aFm());
        this.ebs.setEditable(false);
        JLabel jLabel4 = new JLabel("Expression");
        this.ebt = new JTextField(25);
        this.ebt.setEditable(true);
        this.ebu = new JCheckBox("Enabled", true);
        JButton jButton = new JButton("Add Filter");
        jButton.addActionListener(new dmk(this));
        JButton jButton2 = new JButton("Change Filter");
        jButton2.addActionListener(new dmq(this));
        JButton jButton3 = new JButton("Remove Filter");
        jButton3.addActionListener(new dmo(this));
        JButton jButton4 = new JButton("Save Filters");
        jButton4.addActionListener(new dlz(this));
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout());
        jPanel.add(jButton);
        jPanel.add(jButton2);
        jPanel.add(jButton3);
        jPanel.add(jButton4);
        this.ebv = new JList();
        this.ebv.setSelectionMode(0);
        this.ebv.setLayoutOrientation(0);
        this.ebv.setMinimumSize(new Dimension(100, 50));
        this.ebv.addListSelectionListener(new dlw(this));
        this.ebw = new DefaultListModel();
        if (!this.ebp.isEmpty()) {
            for (int i2 = 0; i2 < this.ebp.size(); ++i2) {
                this.ebw.addElement(this.ebp.get(i2));
            }
        }
        this.ebv.setModel(this.ebw);
        JScrollPane jScrollPane = new JScrollPane(this.ebv);
        jScrollPane.setMinimumSize(new Dimension(300, 150));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new BorderLayout());
        jPanel2.add("North", jPanel);
        jPanel2.add("Center", jScrollPane);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        JPanel jPanel3 = (JPanel)this.getContentPane();
        jPanel3.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel3.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel3.add((Component)this.ebq, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel3.add((Component)this.ebr, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel3.add((Component)this.ebs, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 2;
        jPanel3.add((Component)this.ebt, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)this.ebu, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 1;
        jPanel3.add((Component)jPanel2, gridBagConstraints);
        this.setSize(500, 500);
    }

    static /* synthetic */ JComboBox a(cvi cvi2) {
        return cvi2.ebq;
    }

    static /* synthetic */ JComboBox b(cvi cvi2) {
        return cvi2.ebr;
    }

    static /* synthetic */ JComboBox c(cvi cvi2) {
        return cvi2.ebs;
    }

    static /* synthetic */ JTextField d(cvi cvi2) {
        return cvi2.ebt;
    }

    static /* synthetic */ JCheckBox e(cvi cvi2) {
        return cvi2.ebu;
    }

    static /* synthetic */ Vector f(cvi cvi2) {
        return cvi2.ebp;
    }

    static /* synthetic */ DefaultListModel g(cvi cvi2) {
        return cvi2.ebw;
    }

    static /* synthetic */ JList h(cvi cvi2) {
        return cvi2.ebv;
    }

    static /* synthetic */ gmu i(cvi cvi2) {
        return cvi2.cJg;
    }
}

