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
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class jnt
extends JInternalFrame {
    private JCheckBox jLq;
    private JTextField jLr;
    private JTextField jLs;
    private JButton jLt;
    private jzu jLu;
    private jzu jLv;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private frh fx = null;
    private kof dxE = null;
    private dqc amx;
    private SFGUID AttachPointRelationGUID = null;
    private boolean cKZ = true;
    private String dxF = "none";

    public jnt(kof kof2, dqc dqc2, SFGUID sFGUID, String string, frh frh2) {
        this.dxE = kof2;
        this.amx = dqc2;
        this.AttachPointRelationGUID = sFGUID;
        this.dxF = string;
        this.fx = frh2;
        this.hf();
        this.it();
    }

    public jnt() {
        this(null, null, null, null, null);
    }

    private void hf() {
        this.tV = new JPanel();
        this.jLq = new JCheckBox();
        this.dv = new JLabel();
        this.jLs = new JTextField();
        this.jLt = new JButton();
        this.tW = new JPanel();
        this.jLv = new jzu();
        this.jLu = new jzu();
        this.tX = new JPanel();
        this.Nx = new JLabel();
        this.jLr = new JTextField();
        this.setClosable(true);
        this.setTitle("Modify Attachpoint:");
        this.addInternalFrameListener(new czt(this));
        this.tV.setBorder(BorderFactory.createTitledBorder("Properties for animation attachpoint"));
        this.jLq.setText("Attach To Bone");
        this.jLq.addActionListener(new czs(this));
        this.dv.setText("Bone:");
        this.jLs.setEditable(false);
        this.jLt.setText("Change..");
        this.jLt.addActionListener(new czq(this));
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jLq).addGroup(groupLayout.createSequentialGroup().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.jLs, -1, 330, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.jLt))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.jLq).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.jLt).addComponent(this.jLs, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.jLu, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.jLv, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)).addContainerGap(198, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.jLv, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.jLu, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.Nx.setText("Attached Object:");
        this.jLr.setEditable(false);
        GroupLayout groupLayout3 = new GroupLayout(this.tX);
        this.tX.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.jLr, -2, 155, -2).addContainerGap(233, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.jLr, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.tX, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.tV, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.tW, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.tV, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.tX, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.tW, -2, -1, -2).addContainerGap(18, Short.MAX_VALUE)));
        this.pack();
    }

    private void cL(ActionEvent actionEvent) {
        this.bSH();
    }

    private void cM(ActionEvent actionEvent) {
        dkh.c(0, "SFAttachpointModifyDialog", "jCheckBox1ActionPerformed() action!");
        this.nj(this.jLq.isSelected());
    }

    private void c(InternalFrameEvent internalFrameEvent) {
        dkh.c(0, "SFAttachpointModifyDialog", "onInternframeClosing() closing..");
        this.cKZ = false;
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    }

    private void it() {
        this.jLu.setTitle("Rotation");
        this.jLv.setTitle("Translation");
        if (this.amx != null) {
            this.jLv.ad(this.amx.kD());
            this.jLu.ad(this.amx.getRotation());
            if (this.dxE != null) {
                this.jLq.setSelected(this.amx.ou() == 0);
            }
            if (!this.aiI() || this.amx.ou() == 1) {
                this.jLt.setEnabled(false);
            }
            this.jLs.setText(this.amx.oo());
            this.bSI();
        }
        Object var1_1 = null;
        this.jLr.setText(this.dxF);
        czp czp2 = new czp(this);
        czp2.start();
        dkh.c(0, "SFAttachpointModifyDialog", "initDialog() Done The Run");
    }

    private boolean aiI() {
        return this.dxE instanceof igg;
    }

    private void nj(boolean bl2) {
        if (this.aiI()) {
            this.jLt.setEnabled(bl2);
            if (bl2) {
                dkh.c(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Anim2Mesh");
                this.amx.cj(0);
            } else {
                this.amx.cj(1);
                dkh.c(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Mesh2Mesh");
            }
        } else {
            this.jLt.setEnabled(false);
            this.amx.cj(1);
        }
    }

    private void bSH() {
        if (!this.aiI()) {
            JOptionPane.showInternalMessageDialog(this, "The object is not an animatedObject!");
            return;
        }
        Object object = JOptionPane.showInputDialog(this, "Select Bone", "Choose new Bone", -1, null, ((igg)this.dxE).aiK(), this.amx.oo());
        if (object != null) {
            this.amx.bd((String)object);
            this.jLs.setText((String)object);
        }
    }

    private void bSI() {
        if (this.dxE == null) {
            dkh.c(5, "SFAttachpointModifyDialog", "setAttachPointEditMode() MeshObject == null");
            return;
        }
        if (this.dxE != null && this.fx != null) {
            this.fx.dD(this.dxE.getGUID());
        }
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT;
        act.aha = this.amx;
        if (this.dxE instanceof bdf) {
            act.ahc = ((bdf)this.dxE).getPosition();
        } else if (this.dxE instanceof izh) {
            act.ahc = ((izh)this.dxE).getPosition();
        } else {
            dkh.c(5, "SFAttachPointEditDialog", "setAttachPointEditModeButton_ActionPerformed() Invalid objecttype provided: " + this.dxE.getClass().getName());
        }
        act.ahb = this.AttachPointRelationGUID;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(jnt jnt2, InternalFrameEvent internalFrameEvent) {
        jnt2.c(internalFrameEvent);
    }

    static /* synthetic */ void a(jnt jnt2, ActionEvent actionEvent) {
        jnt2.cM(actionEvent);
    }

    static /* synthetic */ void b(jnt jnt2, ActionEvent actionEvent) {
        jnt2.cL(actionEvent);
    }

    static /* synthetic */ boolean a(jnt jnt2) {
        return jnt2.cKZ;
    }

    static /* synthetic */ kof b(jnt jnt2) {
        return jnt2.dxE;
    }

    static /* synthetic */ dqc c(jnt jnt2) {
        return jnt2.amx;
    }

    static /* synthetic */ jzu d(jnt jnt2) {
        return jnt2.jLv;
    }

    static /* synthetic */ jzu e(jnt jnt2) {
        return jnt2.jLu;
    }
}

