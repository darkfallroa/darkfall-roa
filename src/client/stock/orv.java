// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;

public class orv
extends JInternalFrame {
    private JTextField bynv;
    private JButton bynw;
    private JTextField bynx;
    private JComboBox bxrj;
    private JTextField byny;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JPanel bwcf;
    private niv dcm = new niv();

    public orv() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bwce = new JLabel();
        this.bynx = new JTextField();
        this.bynv = new JTextField();
        this.byny = new JTextField();
        this.bynw = new JButton();
        this.bxrj = new JComboBox();
        this.setClosable(true);
        this.setTitle("Random Name Generator");
        this.icj.setText("Male firstname:");
        this.ick.setText("Female firstname:");
        this.bwce.setText("Sirname:");
        this.bynw.setText("Generate name");
        this.bynw.addActionListener(new orw(this));
        this.bxrj.setModel(new DefaultComboBoxModel<String>(new String[]{"Select race.."}));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.icj).add(2, (Component)this.ick).add(2, (Component)this.bwce)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bynx, -1, 223, Short.MAX_VALUE).add((Component)this.bynv, -1, 223, Short.MAX_VALUE).add((Component)this.byny, -1, 223, Short.MAX_VALUE))).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bynw).addPreferredGap(0).add((Component)this.bxrj, 0, 210, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bynx, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.bynv, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwce).add((Component)this.byny, -2, -1, -2)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bynw).add((Component)this.bxrj, -2, -1, -2)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    void aef(ActionEvent actionEvent) {
        if (this.bxrj.getSelectedIndex() < 1) {
            return;
        }
        String string = this.dcm.adb((String)this.bxrj.getSelectedItem(), "Female");
        String string2 = this.dcm.adb((String)this.bxrj.getSelectedItem(), "Male");
        String string3 = this.dcm.adb((String)this.bxrj.getSelectedItem(), "Surname");
        this.bynv.setText(string);
        this.bynx.setText(string2);
        this.byny.setText(string3);
    }

    private void tes() {
        String[] stringArray = new String[]{"Choose race..", "Human", "Dwarf", "Mirdain", "Alfar", "Ork", "Mahirim"};
        this.bxrj.setModel(new DefaultComboBoxModel<String>(stringArray));
    }
}

