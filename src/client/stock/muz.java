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
import spenefett.tools.logviewer.SFLogViewFilter;

public class muz
extends JFrame {
    mvq bnoo = null;
    Vector bnop = new Vector();
    JComboBox bnoq;
    JComboBox bnor;
    JComboBox bnos;
    JTextField bnot;
    JCheckBox bnou;
    JList bnov;
    DefaultListModel bnow;

    public muz(mvq mvq2, SFLogViewFilter[] sFLogViewFilterArray) {
        this.bnoo = mvq2;
        if (sFLogViewFilterArray != null) {
            for (int i = 0; i < sFLogViewFilterArray.length; ++i) {
                this.bnop.add(sFLogViewFilterArray[i].rri());
            }
        }
        this.ack();
    }

    private void ack() {
        JLabel jLabel = new JLabel("FilterType");
        this.bnoq = new JComboBox<String>(SFLogViewFilter.rrk());
        this.bnoq.setEditable(false);
        JLabel jLabel2 = new JLabel("CheckType");
        this.bnor = new JComboBox<String>(SFLogViewFilter.rrj());
        this.bnor.setEditable(false);
        JLabel jLabel3 = new JLabel("Minimum LogLevel");
        this.bnos = new JComboBox<String>(SFLogViewFilter.rrl());
        this.bnos.setEditable(false);
        JLabel jLabel4 = new JLabel("Expression");
        this.bnot = new JTextField(25);
        this.bnot.setEditable(true);
        this.bnou = new JCheckBox("Enabled", true);
        JButton jButton = new JButton("Add Filter");
        jButton.addActionListener(new mva(this));
        JButton jButton2 = new JButton("Change Filter");
        jButton2.addActionListener(new mvb(this));
        JButton jButton3 = new JButton("Remove Filter");
        jButton3.addActionListener(new mvc(this));
        JButton jButton4 = new JButton("Save Filters");
        jButton4.addActionListener(new mvd(this));
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout());
        jPanel.add(jButton);
        jPanel.add(jButton2);
        jPanel.add(jButton3);
        jPanel.add(jButton4);
        this.bnov = new JList();
        this.bnov.setSelectionMode(0);
        this.bnov.setLayoutOrientation(0);
        this.bnov.setMinimumSize(new Dimension(100, 50));
        this.bnov.addListSelectionListener(new mve(this));
        this.bnow = new DefaultListModel();
        if (!this.bnop.isEmpty()) {
            for (int i = 0; i < this.bnop.size(); ++i) {
                this.bnow.addElement(this.bnop.get(i));
            }
        }
        this.bnov.setModel(this.bnow);
        JScrollPane jScrollPane = new JScrollPane(this.bnov);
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
        jPanel3.add((Component)this.bnoq, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel3.add((Component)this.bnor, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel3.add((Component)this.bnos, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 2;
        jPanel3.add((Component)this.bnot, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 0.0;
        jPanel3.add((Component)this.bnou, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 1;
        jPanel3.add((Component)jPanel2, gridBagConstraints);
        this.setSize(500, 500);
    }
}

