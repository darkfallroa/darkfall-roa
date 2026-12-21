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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ohp
extends JPanel {
    JCheckBox bxev;
    private JButton bxew;
    private JTextField bwre;
    private JLabel icj;
    private afk bxex = null;
    private nvt bwdk;
    private SFObject bxdv;
    private String bxey = "xml/other/attachpoint_marker.xml";
    private SFGUID bxdx = null;
    private SFGUID AttachPointRelationGUID = null;
    private boolean ksw = true;

    public ohp() {
        this.cpz();
    }

    public ohp(SFObject sFObject, afk afk2, nvt nvt2) {
        this.bwdk = nvt2;
        this.bxdv = sFObject;
        this.bxex = afk2;
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.icj = new JLabel();
        this.bwre = new JTextField();
        this.bxew = new JButton();
        this.bxev = new JCheckBox();
        this.setBorder(BorderFactory.createEtchedBorder());
        this.icj.setText("Name:");
        this.bwre.setEditable(false);
        this.bxew.setText("Edit..");
        this.bxew.addActionListener(new ohq(this));
        this.bxev.setText("AttachObject");
        this.bxev.addActionListener(new ohr(this));
        GroupLayout groupLayout = new GroupLayout(this);
        this.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.icj).addGap(10, 10, 10).addComponent(this.bwre, -1, 468, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxev).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxew).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bxew).addComponent(this.bxev).addComponent(this.bwre, -2, -1, -2)));
    }

    void ach(ActionEvent actionEvent) {
        if (this.bxev.isSelected()) {
            this.tkj();
        } else {
            this.tkq();
        }
    }

    void aci(ActionEvent actionEvent) {
        if (this.bxex != null) {
            oht oht2 = new oht(this.bxdv, this.bxex, this.AttachPointRelationGUID, this.bxey, this.bwdk);
            this.bwdk.tdt().add(oht2);
            oht2.setVisible(true);
        }
    }

    private void tes() {
        this.bwre.setText(this.bxex.getName());
        if (this.bxdv instanceof SFAnimatedMeshObjectClient) {
            String[] stringArray = ((SFAnimatedMeshObjectClient)this.bxdv).gcg();
            boolean bl = false;
            int n = stringArray.length;
            for (int i = 0; i < n; ++i) {
                if (!stringArray[i].equals(this.bxex.amx())) continue;
                bl = true;
                break;
            }
            this.bwre.setBackground(Color.WHITE);
            if (!bl && this.bxex.amw() == 0) {
                this.bxev.setEnabled(false);
                this.bwre.setBackground(Color.RED);
                String string = "Invalid AttachPoint. Needs valid FrameName, or change Type. Name = " + this.bxex.getName() + ", FrameName = " + this.bxex.amx();
                nhv.aav(5, this.getClass().getSimpleName(), "initDialog() : " + string);
                this.ksw = false;
                hhc hhc2 = (hhc)this.bwdk.aac(4098);
                hhc2.ayd(string);
                hhc2.ctw(2);
                hhc2.bak(false);
                this.bwdk.aab(hhc2);
            }
        }
    }

    public void bqz(boolean bl) {
        if (!this.ksw) {
            nhv.aav(0, this.getClass().getSimpleName(), "setSelected() : Cannot attach witt Attachpoint [" + this.bxex.getName() + "]. Not Valid!");
            return;
        }
        SwingUtilities.invokeLater(new ohs(this, bl));
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void tkj() {
        this.bxdx = this.bwdk.kbu();
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        hge2.cvj(1);
        hge2.setFileName(this.bxey);
        hge2.ahm(this.bxdx);
        hge2.azp(false);
        hge2.akpy = false;
        this.bwdk.aaa(hge2);
        try {
            Thread.sleep(50L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
            return;
        }
        if (this.bxdx == null) {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
            return;
        }
        if (this.AttachPointRelationGUID != null) {
            JOptionPane.showInternalMessageDialog(this, "Item already attached to this Attachpoint!", "Error: Could not Attach Item", 0);
            return;
        }
        if (!this.bxdx.equals(this.bxdv.getGUID())) {
            this.AttachPointRelationGUID = this.bwdk.kbu();
            hge2 = (hfz)this.bwdk.aac(4112);
            if (this.bxex.amw() == 0) {
                ((hfz)hge2).cvh(5);
            } else if (this.bxex.amw() == 1) {
                ((hfz)hge2).cvh(64);
                ((hfz)hge2).azm(true);
            } else assert (false) : "Invalid AttachpointType = " + this.bxex.amw();
            hge2.bfa(this.bxdv.getGUID());
            hge2.aal(net.bowf);
            ((hfz)hge2).bjo(this.bxdv.getGUID());
            ((hfz)hge2).bjn(this.bxdx);
            ((hfz)hge2).setAttachPointName("");
            ((hfz)hge2).aby(this.bxex.amx());
            hge2.setRotation(this.bxex.getRotation());
            ((hfz)hge2).aas(this.bxex.amy());
            ((hfz)hge2).bjp(this.AttachPointRelationGUID);
            ((hfz)hge2).acp(this.bxex.amw());
            this.bwdk.aaa(hge2);
        } else {
            nhv.aav(4, this.getClass().getName(), "attachItemButton_ActionPerformed() : Could not Attach Item. ");
        }
    }

    public void tkq() {
        if (this.AttachPointRelationGUID == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "detachItemButton_ActionPerformed() : Nothing attached!");
            return;
        }
        if (this.bxdx != null && !this.bxdx.equals(this.bxdv.getGUID())) {
            hfz hfz2 = (hfz)this.bwdk.aac(4112);
            if (this.bxex.amw() == 0) {
                hfz2.cvh(2);
            } else if (this.bxex.amw() == 1) {
                hfz2.cvh(1);
            } else assert (false);
            hfz2.bfa(this.bxdv.getGUID());
            hfz2.aal(net.bowf);
            hfz2.bjo(this.bxdv.getGUID());
            hfz2.bjn(this.bxdx);
            hfz2.setAttachPointName("");
            hfz2.aby(this.bxex.amx());
            hfz2.setRotation(new SFVector3());
            hfz2.aas(new SFVector3());
            hfz2.bjp(this.AttachPointRelationGUID);
            hfz2.acp(this.bxex.amw());
            this.bwdk.aaa(hfz2);
            this.AttachPointRelationGUID = null;
            try {
                Thread.sleep(20L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                return;
            }
            hgi hgi2 = (hgi)this.bwdk.aac(4101);
            hgi2.cvn(2);
            hgi2.ahm(this.bxdx);
            this.bwdk.aaa(hgi2);
            this.bxdx = null;
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    @Override
    public boolean isValid() {
        return this.ksw;
    }

    public void bra(boolean bl) {
        this.ksw = bl;
    }

    public String tkr() {
        return this.bxey;
    }

    public void bwa(String string) {
        this.bxey = string;
    }

    public boolean ahe() {
        return this.bxev.isSelected();
    }

    afk tks() {
        return this.bxex;
    }
}

