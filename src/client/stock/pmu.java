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
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class pmu
extends JPanel {
    private JButton casl;
    private JTextField bxpj;
    private JLabel icj;
    private JPanel bwcf;
    private SFAnimatedMeshObjectClient casm;
    private nvt bwdk;
    private int casn = -1;

    public pmu() {
        this.cpz();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.casl = new JButton();
        this.icj = new JLabel();
        this.bxpj = new JTextField();
        this.casl.setText("Dress Character");
        this.casl.addActionListener(new pmv(this));
        this.icj.setText("ResourceType:");
        this.bxpj.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.casl).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.icj).addPreferredGap(0).add((Component)this.bxpj, -1, 259, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxpj, -2, -1, -2)).addPreferredGap(0, 27, Short.MAX_VALUE).add((Component)this.casl).add(45, 45, 45)));
        GroupLayout groupLayout2 = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwcf, -2, -1, -2).addContainerGap(403, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwcf, -2, -1, -2).addContainerGap(282, Short.MAX_VALUE)));
    }

    void agu(ActionEvent actionEvent) {
        this.uax();
    }

    private void uax() {
        if (this.casn < 0) {
            return;
        }
        cow cow2 = new cow();
        cow2.aab(this.casm);
        cow2.setGUID(this.casm.getMessageDelegator().kbu());
        this.casm.getMessageDelegator().aaa(cow2);
    }

    public void aaf(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        this.casm = sFAnimatedMeshObjectClient;
        this.casn = SFResourceConstants.aqe(this.casm.gar());
        if (this.casn < 0) {
            this.bxpj.setText("no a dressable object!");
            return;
        }
        String string = SFGamelogicInfo.sby().dww(this.casn);
        this.bxpj.setText(string);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

