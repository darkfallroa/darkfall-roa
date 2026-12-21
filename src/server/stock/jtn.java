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

public class jtn
extends JDialog {
    private JTextField jQp;
    private JTextField egm;
    private JButton tU;
    private JLabel dv;
    private JLabel Nx;

    public jtn(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
    }

    private void hf() {
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.jQp = new JTextField();
        this.egm = new JTextField();
        this.tU = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Convert  Long or GUID");
        this.dv.setText("Insert long or GUID:");
        this.Nx.setText("Result:");
        this.egm.setEditable(false);
        this.tU.setText("Convert");
        this.tU.addActionListener(new lso(this));
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.Nx).addComponent(this.dv)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.egm, -1, 278, Short.MAX_VALUE).addComponent(this.jQp, -1, 278, Short.MAX_VALUE))).addComponent(this.tU, GroupLayout.Alignment.TRAILING)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.jQp, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.egm, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addComponent(this.tU).addContainerGap()));
        this.pack();
    }

    private void a(ActionEvent actionEvent) {
        this.bUv();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new lsm());
    }

    private void bUv() {
        this.egm.setText("invalid");
        String string = this.jQp.getText();
        if (string == null || string.isEmpty()) {
            return;
        }
        try {
            long l2 = Long.parseLong(string);
            SFGUID sFGUID = new SFGUID(l2);
            this.egm.setText("GUID = " + sFGUID.toString());
            return;
        }
        catch (NumberFormatException numberFormatException) {
            SFGUID sFGUID = SFGUID.fromString(string);
            if (sFGUID == null) {
                return;
            }
            this.egm.setText("Long = " + sFGUID.getGUID());
            return;
        }
    }

    private void pS(String string) {
    }

    static /* synthetic */ void a(jtn jtn2, ActionEvent actionEvent) {
        jtn2.a(actionEvent);
    }
}

