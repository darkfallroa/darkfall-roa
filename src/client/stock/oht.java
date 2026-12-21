// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.event.InternalFrameEvent;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class oht
extends JInternalFrame {
    private JCheckBox bxfe;
    private JTextField bxff;
    private JTextField bxfg;
    private JButton bxfh;
    nyo bxfi;
    nyo bxfj;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private nvt bwdk = null;
    SFObject bxdv = null;
    afk qqd;
    private SFGUID AttachPointRelationGUID = null;
    boolean bxfk = true;
    private String bxey = "none";

    public oht(SFObject sFObject, afk afk2, SFGUID sFGUID, String string, nvt nvt2) {
        this.bxdv = sFObject;
        this.qqd = afk2;
        this.AttachPointRelationGUID = sFGUID;
        this.bxey = string;
        this.bwdk = nvt2;
        this.cpz();
        this.tes();
    }

    public oht() {
        this(null, null, null, null, null);
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bxfe = new JCheckBox();
        this.icj = new JLabel();
        this.bxfg = new JTextField();
        this.bxfh = new JButton();
        this.bwcg = new JPanel();
        this.bxfj = new nyo();
        this.bxfi = new nyo();
        this.bwih = new JPanel();
        this.ick = new JLabel();
        this.bxff = new JTextField();
        this.setClosable(true);
        this.setTitle("Modify Attachpoint:");
        this.addInternalFrameListener(new ohu(this));
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Properties for animation attachpoint"));
        this.bxfe.setText("Attach To Bone");
        this.bxfe.addActionListener(new ohv(this));
        this.icj.setText("Bone:");
        this.bxfg.setEditable(false);
        this.bxfh.setText("Change..");
        this.bxfh.addActionListener(new ohw(this));
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bxfe).addGroup(groupLayout.createSequentialGroup().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxfg, -1, 330, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxfh))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.bxfe).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bxfh).addComponent(this.bxfg, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.bxfi, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.bxfj, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)).addContainerGap(198, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bxfj, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxfi, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.ick.setText("Attached Object:");
        this.bxff.setEditable(false);
        GroupLayout groupLayout3 = new GroupLayout(this.bwih);
        this.bwih.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxff, -2, 155, -2).addContainerGap(233, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bxff, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwih, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.bwcf, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.bwcg, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwih, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwcg, -2, -1, -2).addContainerGap(18, Short.MAX_VALUE)));
        this.pack();
    }

    void acj(ActionEvent actionEvent) {
        this.tkh();
    }

    void ack(ActionEvent actionEvent) {
        nhv.aav(0, "SFAttachpointModifyDialog", "jCheckBox1ActionPerformed() action!");
        this.bqy(this.bxfe.isSelected());
    }

    void aaa(InternalFrameEvent internalFrameEvent) {
        nhv.aav(0, "SFAttachpointModifyDialog", "onInternframeClosing() closing..");
        this.bxfk = false;
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    }

    private void tes() {
        this.bxfi.setTitle("Rotation");
        this.bxfj.setTitle("Translation");
        if (this.qqd != null) {
            this.bxfj.ahg(this.qqd.amy());
            this.bxfi.ahg(this.qqd.getRotation());
            if (this.bxdv != null) {
                this.bxfe.setSelected(this.qqd.amw() == 0);
            }
            if (!this.tkl() || this.qqd.amw() == 1) {
                this.bxfh.setEnabled(false);
            }
            this.bxfg.setText(this.qqd.amx());
            this.tkt();
        }
        Object var1_1 = null;
        this.bxff.setText(this.bxey);
        ohx ohx2 = new ohx(this);
        ohx2.start();
        nhv.aav(0, "SFAttachpointModifyDialog", "initDialog() Done The Run");
    }

    private boolean tkl() {
        return this.bxdv instanceof SFAnimatedMeshObjectClient;
    }

    private void bqy(boolean bl) {
        if (this.tkl()) {
            this.bxfh.setEnabled(bl);
            if (bl) {
                nhv.aav(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Anim2Mesh");
                this.qqd.acp(0);
            } else {
                this.qqd.acp(1);
                nhv.aav(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Mesh2Mesh");
            }
        } else {
            this.bxfh.setEnabled(false);
            this.qqd.acp(1);
        }
    }

    private void tkh() {
        if (!this.tkl()) {
            JOptionPane.showInternalMessageDialog(this, "The object is not an animatedObject!");
            return;
        }
        Object object = JOptionPane.showInputDialog(this, "Select Bone", "Choose new Bone", -1, null, ((SFAnimatedMeshObjectClient)this.bxdv).gcg(), this.qqd.amx());
        if (object != null) {
            this.qqd.aby((String)object);
            this.bxfg.setText((String)object);
        }
    }

    private void tkt() {
        if (this.bxdv == null) {
            nhv.aav(5, "SFAttachpointModifyDialog", "setAttachPointEditMode() MeshObject == null");
            return;
        }
        if (this.bxdv != null && this.bwdk != null) {
            this.bwdk.bdu(this.bxdv.getGUID());
        }
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT;
        SFWorldbuilderGlobals.bvxt = this.qqd;
        if (this.bxdv instanceof cjc) {
            SFWorldbuilderGlobals.bvxv = ((cjc)this.bxdv).gav();
        } else if (this.bxdv instanceof duw) {
            SFWorldbuilderGlobals.bvxv = ((duw)this.bxdv).getPosition();
        } else {
            nhv.aav(5, "SFAttachPointEditDialog", "setAttachPointEditModeButton_ActionPerformed() Invalid objecttype provided: " + this.bxdv.getClass().getName());
        }
        SFWorldbuilderGlobals.bvxu = this.AttachPointRelationGUID;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

