// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;

public class dfw
extends JDialog {
    private JButton Ns;
    private JCheckBox eqc;
    private JButton Nv;
    private JCheckBox eqd;
    private JCheckBox eqe;
    private JCheckBox eqf;
    private JComboBox cAy;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JTextField eqg;
    private boolean eqh = false;

    public dfw(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.cAy = new JComboBox();
        this.eqf = new JCheckBox();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.Nx = new JLabel();
        this.eqg = new JTextField();
        this.eqc = new JCheckBox();
        this.eqd = new JCheckBox();
        this.eqe = new JCheckBox();
        this.setDefaultCloseOperation(2);
        this.setTitle("Preprocessing Options");
        this.setModal(true);
        this.setResizable(false);
        this.dv.setText("Choose Object Type:");
        this.cAy.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.cAy.addActionListener(new dkr(this));
        this.eqf.setSelected(true);
        this.eqf.setText("Use old file location if found.");
        this.eqf.setToolTipText("If selected, will look for existing file and modify this. If not found, new file will be generated from template. Default is selected.");
        this.eqf.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new dkq(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new dkp(this));
        this.Nx.setText("Scale:");
        this.eqg.setText("1.0");
        this.eqc.setSelected(true);
        this.eqc.setText("Copy processed files to dump area");
        this.eqc.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
        this.eqd.setText("Reset to default collision schemes");
        this.eqd.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
        this.eqe.setText("Remove old files from dump area");
        this.eqe.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
        this.eqe.addActionListener(new dko(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.dv).add(2, (Component)this.Nx)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.eqg).add((Component)this.cAy, -2, 223, -2).add((Component)this.eqf).add((Component)this.eqc).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.eqd).addContainerGap()).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.eqe).addContainerGap()))).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0, 229, Short.MAX_VALUE).add((Component)this.Ns)))));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.cAy, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.eqg, -2, -1, -2)).addPreferredGap(1).add((Component)this.eqf).addPreferredGap(0).add((Component)this.eqc).addPreferredGap(0).add((Component)this.eqe).addPreferredGap(0).add((Component)this.eqd).addPreferredGap(0, 59, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Ns).add((Component)this.Nv)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE)));
        this.pack();
    }

    private void P(ActionEvent actionEvent) {
    }

    private void c(ActionEvent actionEvent) {
        this.eqh = true;
        this.dispose();
    }

    private void d(ActionEvent actionEvent) {
        this.dispose();
    }

    private void bf(ActionEvent actionEvent) {
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new dkn());
    }

    private void it() {
        this.cAy.setModel(new DefaultComboBoxModel<boa>(act.ahm));
        this.cAy.setSelectedIndex(0);
    }

    public int apr() {
        return this.cAy.getSelectedIndex();
    }

    public boolean aps() {
        return this.eqf.isSelected();
    }

    public boolean apt() {
        return this.eqc.isSelected();
    }

    public boolean apu() {
        return this.eqd.isSelected();
    }

    public boolean apv() {
        return this.eqe.isSelected();
    }

    public boolean apw() {
        return this.eqh;
    }

    public float getScale() {
        float f2 = 1.0f;
        try {
            f2 = Float.parseFloat(this.eqg.getText());
        }
        catch (NumberFormatException numberFormatException) {
            numberFormatException.printStackTrace();
        }
        return f2;
    }

    static /* synthetic */ void a(dfw dfw2, ActionEvent actionEvent) {
        dfw2.P(actionEvent);
    }

    static /* synthetic */ void b(dfw dfw2, ActionEvent actionEvent) {
        dfw2.c(actionEvent);
    }

    static /* synthetic */ void c(dfw dfw2, ActionEvent actionEvent) {
        dfw2.d(actionEvent);
    }

    static /* synthetic */ void d(dfw dfw2, ActionEvent actionEvent) {
        dfw2.bf(actionEvent);
    }
}

