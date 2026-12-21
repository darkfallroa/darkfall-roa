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
import spenefett.worldbuilder.SFObjectConvertType;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class orl
extends JDialog {
    private JButton bojf;
    private JCheckBox bynd;
    private JButton bwcz;
    private JCheckBox byne;
    private JCheckBox bynf;
    private JCheckBox byng;
    private JComboBox bwip;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private JTextField bynh;
    private boolean byni = false;

    public orl(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.bwip = new JComboBox();
        this.byng = new JCheckBox();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.ick = new JLabel();
        this.bynh = new JTextField();
        this.bynd = new JCheckBox();
        this.byne = new JCheckBox();
        this.bynf = new JCheckBox();
        this.setDefaultCloseOperation(2);
        this.setTitle("Preprocessing Options");
        this.setModal(true);
        this.setResizable(false);
        this.icj.setText("Choose Object Type:");
        this.bwip.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.bwip.addActionListener(new orm(this));
        this.byng.setSelected(true);
        this.byng.setText("Use old file location if found.");
        this.byng.setToolTipText("If selected, will look for existing file and modify this. If not found, new file will be generated from template. Default is selected.");
        this.byng.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new orn(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new oro(this));
        this.ick.setText("Scale:");
        this.bynh.setText("1.0");
        this.bynd.setSelected(true);
        this.bynd.setText("Copy processed files to dump area");
        this.bynd.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
        this.byne.setText("Reset to default collision schemes");
        this.byne.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
        this.bynf.setText("Remove old files from dump area");
        this.bynf.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
        this.bynf.addActionListener(new orp(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.icj).add(2, (Component)this.ick)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.bynh).add((Component)this.bwip, -2, 223, -2).add((Component)this.byng).add((Component)this.bynd).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.byne).addContainerGap()).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bynf).addContainerGap()))).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0, 229, Short.MAX_VALUE).add((Component)this.bojf)))));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bwip, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.bynh, -2, -1, -2)).addPreferredGap(1).add((Component)this.byng).addPreferredGap(0).add((Component)this.bynd).addPreferredGap(0).add((Component)this.bynf).addPreferredGap(0).add((Component)this.byne).addPreferredGap(0, 59, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bojf).add((Component)this.bwcz)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE)));
        this.pack();
    }

    void aap(ActionEvent actionEvent) {
    }

    void aas(ActionEvent actionEvent) {
        this.byni = true;
        this.dispose();
    }

    void aar(ActionEvent actionEvent) {
        this.dispose();
    }

    void aeb(ActionEvent actionEvent) {
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new orq());
    }

    private void tes() {
        this.bwip.setModel(new DefaultComboBoxModel<SFObjectConvertType>(SFWorldbuilderGlobals.bvyf));
        this.bwip.setSelectedIndex(0);
    }

    public int tqn() {
        return this.bwip.getSelectedIndex();
    }

    public boolean tqo() {
        return this.byng.isSelected();
    }

    public boolean tqp() {
        return this.bynd.isSelected();
    }

    public boolean tqq() {
        return this.byne.isSelected();
    }

    public boolean tqr() {
        return this.bynf.isSelected();
    }

    public boolean tqs() {
        return this.byni;
    }

    public float getScale() {
        float f = 1.0f;
        try {
            f = Float.parseFloat(this.bynh.getText());
        }
        catch (NumberFormatException numberFormatException) {
            numberFormatException.printStackTrace();
        }
        return f;
    }
}

