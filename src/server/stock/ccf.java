// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.SwingUtilities;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ccf
extends JPanel {
    private JCheckBox dxA;
    private JButton dxB;
    private JTextField dxC;
    private JLabel dv;
    private dqc dxD = null;
    private frh fx;
    private kof dxE;
    private String dxF = "xml/other/attachpoint_marker.xml";
    private SFGUID dxG = null;
    private SFGUID AttachPointRelationGUID = null;
    private boolean ajB = true;

    public ccf() {
        this.hf();
    }

    public ccf(kof kof2, dqc dqc2, frh frh2) {
        this.fx = frh2;
        this.dxE = kof2;
        this.dxD = dqc2;
        this.hf();
        this.it();
    }

    private void hf() {
        this.dv = new JLabel();
        this.dxC = new JTextField();
        this.dxB = new JButton();
        this.dxA = new JCheckBox();
        this.setBorder(BorderFactory.createEtchedBorder());
        this.dv.setText("Name:");
        this.dxC.setEditable(false);
        this.dxB.setText("Edit..");
        this.dxB.addActionListener(new csq(this));
        this.dxA.setText("AttachObject");
        this.dxA.addActionListener(new csr(this));
        GroupLayout groupLayout = new GroupLayout(this);
        this.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.dv).addGap(10, 10, 10).addComponent(this.dxC, -1, 468, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.dxA).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.dxB).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.dxB).addComponent(this.dxA).addComponent(this.dxC, -2, -1, -2)));
    }

    private void av(ActionEvent actionEvent) {
        if (this.dxA.isSelected()) {
            this.abA();
        } else {
            this.abB();
        }
    }

    private void aw(ActionEvent actionEvent) {
        if (this.dxD != null) {
            jnt jnt2 = new jnt(this.dxE, this.dxD, this.AttachPointRelationGUID, this.dxF, this.fx);
            this.fx.aVC().add(jnt2);
            jnt2.setVisible(true);
        }
    }

    private void it() {
        this.dxC.setText(this.dxD.getName());
        if (this.dxE instanceof igg) {
            String[] stringArray = ((igg)this.dxE).aiK();
            boolean bl2 = false;
            int n2 = stringArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!stringArray[i2].equals(this.dxD.oo())) continue;
                bl2 = true;
                break;
            }
            this.dxC.setBackground(Color.WHITE);
            if (!bl2 && this.dxD.ou() == 0) {
                this.dxA.setEnabled(false);
                this.dxC.setBackground(Color.RED);
                String string = "Invalid AttachPoint. Needs valid FrameName, or change Type. Name = " + this.dxD.getName() + ", FrameName = " + this.dxD.oo();
                dkh.c(5, this.getClass().getSimpleName(), "initDialog() : " + string);
                this.ajB = false;
                bim bim2 = (bim)this.fx.g(4098);
                bim2.dQ(string);
                bim2.setMessageType(2);
                bim2.cL(false);
                this.fx.a(bim2);
            }
        }
    }

    public void eg(boolean bl2) {
        if (!this.ajB) {
            dkh.c(0, this.getClass().getSimpleName(), "setSelected() : Cannot attach witt Attachpoint [" + this.dxD.getName() + "]. Not Valid!");
            return;
        }
        SwingUtilities.invokeLater(new csp(this, bl2));
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void abA() {
        this.dxG = this.fx.DT();
        gky gky2 = (gky)this.fx.g(4097);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        gky2.wu(1);
        gky2.setFileName(this.dxF);
        gky2.c(this.dxG);
        gky2.kr(false);
        gky2.hrO = false;
        this.fx.a(gky2);
        try {
            Thread.sleep(50L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
            return;
        }
        if (this.dxG == null) {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
            return;
        }
        if (this.AttachPointRelationGUID != null) {
            JOptionPane.showInternalMessageDialog(this, "Item already attached to this Attachpoint!", "Error: Could not Attach Item", 0);
            return;
        }
        if (!this.dxG.equals(this.dxE.getGUID())) {
            this.AttachPointRelationGUID = this.fx.DT();
            gky2 = (vi)this.fx.g(4112);
            if (this.dxD.ou() == 0) {
                ((vi)gky2).ci(5);
            } else if (this.dxD.ou() == 1) {
                ((vi)gky2).ci(64);
                ((vi)gky2).ad(true);
            } else assert (false) : "Invalid AttachpointType = " + this.dxD.ou();
            gky2.hD(this.dxE.getGUID());
            gky2.l(bvd.cUO);
            ((vi)gky2).aq(this.dxE.getGUID());
            ((vi)gky2).ap(this.dxG);
            ((vi)gky2).setAttachPointName("");
            ((vi)gky2).bd(this.dxD.oo());
            gky2.setRotation(this.dxD.getRotation());
            ((vi)gky2).s(this.dxD.kD());
            ((vi)gky2).G(this.AttachPointRelationGUID);
            ((vi)gky2).cj(this.dxD.ou());
            this.fx.a(gky2);
        } else {
            dkh.c(4, this.getClass().getName(), "attachItemButton_ActionPerformed() : Could not Attach Item. ");
        }
    }

    public void abB() {
        if (this.AttachPointRelationGUID == null) {
            dkh.c(4, this.getClass().getSimpleName(), "detachItemButton_ActionPerformed() : Nothing attached!");
            return;
        }
        if (this.dxG != null && !this.dxG.equals(this.dxE.getGUID())) {
            vi vi2 = (vi)this.fx.g(4112);
            if (this.dxD.ou() == 0) {
                vi2.ci(2);
            } else if (this.dxD.ou() == 1) {
                vi2.ci(1);
            } else assert (false);
            vi2.hD(this.dxE.getGUID());
            vi2.l(bvd.cUO);
            vi2.aq(this.dxE.getGUID());
            vi2.ap(this.dxG);
            vi2.setAttachPointName("");
            vi2.bd(this.dxD.oo());
            vi2.setRotation(new SFVector3());
            vi2.s(new SFVector3());
            vi2.G(this.AttachPointRelationGUID);
            vi2.cj(this.dxD.ou());
            this.fx.a(vi2);
            this.AttachPointRelationGUID = null;
            try {
                Thread.sleep(20L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                return;
            }
            lzc lzc2 = (lzc)this.fx.g(4101);
            lzc2.Me(2);
            lzc2.c(this.dxG);
            this.fx.a(lzc2);
            this.dxG = null;
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    @Override
    public boolean isValid() {
        return this.ajB;
    }

    public void eh(boolean bl2) {
        this.ajB = bl2;
    }

    public String abC() {
        return this.dxF;
    }

    public void eX(String string) {
        this.dxF = string;
    }

    public boolean isSelected() {
        return this.dxA.isSelected();
    }

    dqc abD() {
        return this.dxD;
    }

    static /* synthetic */ void a(ccf ccf2, ActionEvent actionEvent) {
        ccf2.aw(actionEvent);
    }

    static /* synthetic */ void b(ccf ccf2, ActionEvent actionEvent) {
        ccf2.av(actionEvent);
    }

    static /* synthetic */ JCheckBox a(ccf ccf2) {
        return ccf2.dxA;
    }
}

