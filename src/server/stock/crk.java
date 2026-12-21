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

public class crk
extends JInternalFrame {
    private JTextField dWq;
    private JButton dWr;
    private JTextField dWs;
    private JComboBox dWt;
    private JTextField dWu;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JPanel tV;
    private jvn cwX = new jvn();

    public crk() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.ajJ = new JLabel();
        this.dWs = new JTextField();
        this.dWq = new JTextField();
        this.dWu = new JTextField();
        this.dWr = new JButton();
        this.dWt = new JComboBox();
        this.setClosable(true);
        this.setTitle("Random Name Generator");
        this.dv.setText("Male firstname:");
        this.Nx.setText("Female firstname:");
        this.ajJ.setText("Sirname:");
        this.dWr.setText("Generate name");
        this.dWr.addActionListener(new ivc(this));
        this.dWt.setModel(new DefaultComboBoxModel<String>(new String[]{"Select race.."}));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.dv).add(2, (Component)this.Nx).add(2, (Component)this.ajJ)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dWs, -1, 223, Short.MAX_VALUE).add((Component)this.dWq, -1, 223, Short.MAX_VALUE).add((Component)this.dWu, -1, 223, Short.MAX_VALUE))).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dWr).addPreferredGap(0).add((Component)this.dWt, 0, 210, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.dWs, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.dWq, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.dWu, -2, -1, -2)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dWr).add((Component)this.dWt, -2, -1, -2)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    private void bd(ActionEvent actionEvent) {
        if (this.dWt.getSelectedIndex() < 1) {
            return;
        }
        String string = this.cwX.aa((String)this.dWt.getSelectedItem(), "Female");
        String string2 = this.cwX.aa((String)this.dWt.getSelectedItem(), "Male");
        String string3 = this.cwX.aa((String)this.dWt.getSelectedItem(), "Surname");
        this.dWq.setText(string);
        this.dWs.setText(string2);
        this.dWu.setText(string3);
    }

    private void it() {
        String[] stringArray = new String[]{"Choose race..", "Human", "Dwarf", "Mirdain", "Alfar", "Ork", "Mahirim"};
        this.dWt.setModel(new DefaultComboBoxModel<String>(stringArray));
    }

    static /* synthetic */ void a(crk crk2, ActionEvent actionEvent) {
        crk2.bd(actionEvent);
    }
}

