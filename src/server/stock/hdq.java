// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;

public class hdq
extends JDialog {
    private JButton Ns;
    private JButton dMD;
    private JCheckBox hoQ;
    private JTextField dxC;
    private JButton Nv;
    private JComboBox cHK;
    private JCheckBox aMJ;
    private JLabel dv;
    private JLabel ajJ;
    private JPanel tV;

    public hdq(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.ajJ = new JLabel();
        this.dv = new JLabel();
        this.hoQ = new JCheckBox();
        this.dxC = new JTextField();
        this.cHK = new JComboBox();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.aMJ = new JCheckBox();
        this.dMD = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Add Audio Effect");
        this.ajJ.setText("Effect type:");
        this.dv.setText("Effect Name:");
        this.hoQ.setText("Loop");
        this.hoQ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hoQ.setMargin(new Insets(0, 0, 0, 0));
        this.dxC.setEditable(false);
        this.cHK.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new jwy(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new jxa(this));
        this.aMJ.setText("New");
        this.aMJ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.aMJ.setMargin(new Insets(0, 0, 0, 0));
        this.aMJ.addActionListener(new jxb(this));
        this.dMD.setText("Choose existing..");
        this.dMD.addActionListener(new jxc(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dv).add((Component)this.ajJ)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.dxC, -1, 252, Short.MAX_VALUE).add(2, (Component)this.cHK, 0, 252, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hoQ).add((Component)this.aMJ)).add(8, 8, 8)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0).add((Component)this.Ns).addPreferredGap(0, 151, Short.MAX_VALUE).add((Component)this.dMD))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.hoQ).add((Component)this.cHK, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.dxC, -2, -1, -2).add((Component)this.aMJ)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns).add((Component)this.dMD))));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    private void bc(ActionEvent actionEvent) {
        this.boW();
    }

    private void cn(ActionEvent actionEvent) {
        this.dxC.setEditable(this.aMJ.isSelected());
        this.dMD.setEnabled(!this.aMJ.isSelected());
    }

    private void d(ActionEvent actionEvent) {
        this.dxC.setText("");
        this.dispose();
    }

    private void c(ActionEvent actionEvent) {
        this.zX();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new jwt());
    }

    private void it() {
        this.cHK.setModel(new DefaultComboBoxModel<SFSpecialEffectConstants$AudioEffectTypes>(SFSpecialEffectConstants$AudioEffectTypes.values()));
        this.cHK.setSelectedIndex(0);
    }

    private void zX() {
        File file;
        if (!this.aMJ.isSelected() && !(file = new File(this.dxC.getText())).exists()) {
            JOptionPane.showMessageDialog(this, "New Effect not selected, but file [" + this.dxC.getText() + "] does not exist!", "Error", 0);
            return;
        }
        this.dispose();
    }

    public void lA(String string) {
        this.dxC.setText(string);
    }

    public String getEffectName() {
        return this.dxC.getText();
    }

    public boolean isLooping() {
        return this.hoQ.isSelected();
    }

    public boolean isNew() {
        return this.aMJ.isSelected();
    }

    private void boW() {
        String string = hip.igT + "xml/" + "audio/";
        krn krn2 = new krn(string);
        krn2.setDragEnabled(false);
        krn2.setFileSelectionMode(2);
        int n2 = krn2.showDialog(this, "Choose Audio XML");
        if (n2 != 0) {
            return;
        }
        jtz jtz2 = krn2.lR();
        if (!jtz2.isFile()) {
            return;
        }
        this.dxC.setText(jtz2.getAbsolutePath());
    }

    public SFSpecialEffectConstants$AudioEffectTypes boX() {
        return (SFSpecialEffectConstants$AudioEffectTypes)((Object)this.cHK.getSelectedItem());
    }

    static /* synthetic */ void a(hdq hdq2, ActionEvent actionEvent) {
        hdq2.c(actionEvent);
    }

    static /* synthetic */ void b(hdq hdq2, ActionEvent actionEvent) {
        hdq2.d(actionEvent);
    }

    static /* synthetic */ void c(hdq hdq2, ActionEvent actionEvent) {
        hdq2.cn(actionEvent);
    }

    static /* synthetic */ void d(hdq hdq2, ActionEvent actionEvent) {
        hdq2.bc(actionEvent);
    }
}

