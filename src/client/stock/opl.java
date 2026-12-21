// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.util.SFGUID;

public class opl
extends JDialog {
    private JTextField bxxu;
    private JTextField bwca;
    private JButton bwcd;
    private JLabel icj;
    private JLabel ick;

    public opl(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
    }

    private void cpz() {
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bxxu = new JTextField();
        this.bwca = new JTextField();
        this.bwcd = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Convert  Long or GUID");
        this.icj.setText("Insert long or GUID:");
        this.ick.setText("Result:");
        this.bwca.setEditable(false);
        this.bwcd.setText("Convert");
        this.bwcd.addActionListener(new opm(this));
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.ick).addComponent(this.icj)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwca, -1, 278, Short.MAX_VALUE).addComponent(this.bxxu, -1, 278, Short.MAX_VALUE))).addComponent(this.bwcd, GroupLayout.Alignment.TRAILING)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bxxu, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bwca, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addComponent(this.bwcd).addContainerGap()));
        this.pack();
    }

    void aah(ActionEvent actionEvent) {
        this.tpe();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new opn());
    }

    private void tpe() {
        this.bwca.setText("invalid");
        String string = this.bxxu.getText();
        if (string == null || string.isEmpty()) {
            return;
        }
        try {
            long l = Long.parseLong(string);
            SFGUID sFGUID = new SFGUID(l);
            this.bwca.setText("GUID = " + sFGUID.toString());
            return;
        }
        catch (NumberFormatException numberFormatException) {
            SFGUID sFGUID = SFGUID.fromString(string);
            if (sFGUID == null) {
                return;
            }
            this.bwca.setText("Long = " + sFGUID.getGUID());
            return;
        }
    }

    private void bwi(String string) {
    }
}

