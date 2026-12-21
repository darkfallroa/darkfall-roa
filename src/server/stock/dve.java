// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;

public class dve
extends JPanel {
    private JButton eHz;
    private JTextField ajH;
    private JLabel dv;
    private JPanel tV;
    private igg eHA;
    private frh fx;
    private int eHB = -1;

    public dve() {
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.eHz = new JButton();
        this.dv = new JLabel();
        this.ajH = new JTextField();
        this.eHz.setText("Dress Character");
        this.eHz.addActionListener(new kyc(this));
        this.dv.setText("ResourceType:");
        this.ajH.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.eHz).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dv).addPreferredGap(0).add((Component)this.ajH, -1, 259, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.ajH, -2, -1, -2)).addPreferredGap(0, 27, Short.MAX_VALUE).add((Component)this.eHz).add(45, 45, 45)));
        GroupLayout groupLayout2 = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.tV, -2, -1, -2).addContainerGap(403, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.tV, -2, -1, -2).addContainerGap(282, Short.MAX_VALUE)));
    }

    private void bt(ActionEvent actionEvent) {
        this.awi();
    }

    private void awi() {
        if (this.eHB < 0) {
            return;
        }
        cs cs2 = new cs();
        cs2.a(this.eHA);
        cs2.setGUID(this.eHA.getMessageDelegator().DT());
        this.eHA.getMessageDelegator().a(cs2);
    }

    public void e(igg igg2) {
        this.eHA = igg2;
        this.eHB = lft.rz(this.eHA.dX());
        if (this.eHB < 0) {
            this.ajH.setText("no a dressable object!");
            return;
        }
        String string = hsj.bvJ().getName(this.eHB);
        this.ajH.setText(string);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(dve dve2, ActionEvent actionEvent) {
        dve2.bt(actionEvent);
    }
}

