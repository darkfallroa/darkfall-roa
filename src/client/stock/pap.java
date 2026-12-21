// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;

class pap
implements ActionListener {
    final /* synthetic */ JList bzhr;
    final /* synthetic */ ozk bzhs;

    pap(ozk ozk2, JList jList) {
        this.bzhs = ozk2;
        this.bzhr = jList;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JDialog jDialog = new JDialog((Frame)this.bzhs.bwdk, true);
        jDialog.setTitle("Please specify field name and range.");
        jDialog.setSize(new Dimension(300, 200));
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("Field Name:"));
        JTextField jTextField = new JTextField();
        jPanel2.add(jTextField);
        jTextField.setPreferredSize(new Dimension(150, 18));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel3.add(new JLabel("MinValue:"));
        JTextField jTextField2 = new JTextField("-15.00");
        jPanel3.add(jTextField2);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        jPanel4.add(new JLabel("MaxValue:"));
        JTextField jTextField3 = new JTextField("15.00");
        jPanel4.add(jTextField3);
        JPanel jPanel5 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new paq(this, jTextField2, jTextField3, jTextField, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new par(this, jDialog));
        jPanel5.add(jButton);
        jPanel5.add(jButton2);
        jPanel.add(jPanel2);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        jPanel.add(jPanel5);
        jDialog.add(jPanel);
        jDialog.setVisible(true);
    }
}

