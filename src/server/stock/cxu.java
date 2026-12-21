// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.util.SFVector3;

public class cxu
extends JInternalFrame {
    private JTextField egk;
    private JTextField egl;
    private JTextField egm;
    private JTextField egn;
    private JTextField ego;
    private JButton tU;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JLabel cGA;
    private JPanel tV;
    private JPanel tW;

    public cxu() {
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.egn = new JTextField();
        this.egk = new JTextField();
        this.ajJ = new JLabel();
        this.egm = new JTextField();
        this.ego = new JTextField();
        this.ajK = new JLabel();
        this.cGA = new JLabel();
        this.egl = new JTextField();
        this.tW = new JPanel();
        this.tU = new JButton();
        this.setClosable(true);
        this.setTitle("Coords Converter");
        this.dv.setText("South:");
        this.Nx.setText("East:");
        this.ajJ.setText("World Coords:");
        this.egm.setEditable(false);
        this.ego.addActionListener(new fcs(this));
        this.ajK.setText("'");
        this.cGA.setText("'");
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.ajJ).addComponent(this.Nx).addComponent(this.dv)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.egm, -1, 311, Short.MAX_VALUE).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.egk, GroupLayout.Alignment.LEADING).addComponent(this.egn, GroupLayout.Alignment.LEADING, -1, 60, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout.createSequentialGroup().addComponent(this.ajK).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.ego, -2, 74, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.cGA).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.egl))))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.egn, -2, -1, -2).addComponent(this.ajK).addComponent(this.ego, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.egk, -2, -1, -2).addComponent(this.cGA).addComponent(this.egl, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajJ).addComponent(this.egm, -2, -1, -2)).addContainerGap(19, Short.MAX_VALUE)));
        this.tU.setText("Convert");
        this.tU.addActionListener(new fcq(this));
        GroupLayout groupLayout2 = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(329, Short.MAX_VALUE).addComponent(this.tU).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.tU).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.tV, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.tW, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.tW, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void a(ActionEvent actionEvent) {
        this.alB();
    }

    private void be(ActionEvent actionEvent) {
    }

    private void alB() {
        int n2 = 0;
        try {
            n2 = Integer.parseInt(this.egn.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.egm.setText("incorrect format for south field");
            return;
        }
        int n3 = 0;
        try {
            n3 = Integer.parseInt(this.ego.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.egm.setText("incorrect format for SouthMinutes field");
            return;
        }
        int n4 = 0;
        try {
            n4 = Integer.parseInt(this.egk.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.egm.setText("incorrect format for East field");
            return;
        }
        int n5 = 0;
        try {
            n5 = Integer.parseInt(this.egl.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.egm.setText("incorrect format for EastMinutes field");
            return;
        }
        int n6 = n4 * 60 + n5 % 60;
        int n7 = n2 * 60 + n3 % 60;
        SFVector3 sFVector3 = hip.h(new o(n6, n7));
        String string = hip.bY(sFVector3);
        String string2 = sFVector3.toString() + " (" + string + ")";
        this.egm.setText(string2);
    }

    static /* synthetic */ void a(cxu cxu2, ActionEvent actionEvent) {
        cxu2.be(actionEvent);
    }

    static /* synthetic */ void b(cxu cxu2, ActionEvent actionEvent) {
        cxu2.a(actionEvent);
    }
}

