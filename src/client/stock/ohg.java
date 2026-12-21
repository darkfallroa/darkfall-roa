// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileFilter;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class ohg
extends nzd
implements nxt {
    private nvt bwdk = null;
    private SFObject bxdv = null;
    private Dimension bwry = new Dimension(600, 300);
    private afk qqd;
    private SFGUID AttachPointRelationGUID;
    private nym bxdw = new nym("GUID", "n/a");
    private SFGUID bxdx = null;
    private JButton bxdy = new JButton("Get GUID");
    private JButton bxdz = new JButton("Load");
    private JButton bxea = new JButton("AttachPoint Edit Mode");
    nyc bxeb;
    private nyf bxec = new nyf("FrameName", "n/a", false);
    private nyo bxed = null;
    private nyo bxee = null;
    private JButton bxef = new JButton("Change");
    private JButton bxeg = new JButton("Attach");
    private JButton bxeh = new JButton("Detach");

    public ohg(SFObject sFObject, afk afk2) {
        this.bxdv = sFObject;
        this.qqd = afk2;
        if (this.tkl()) {
            this.qqd.acp(0);
        }
        assert (this.bxdv != null) : "AnimationObject is null!";
        assert (this.qqd != null) : "AttachPoint is null!";
        this.setTitle("Properties for attachpoint: " + this.qqd.getName());
        this.setPreferredSize(this.bwry);
        this.setMinimumSize(this.bwry);
        this.setClosable(true);
        this.setResizable(true);
        this.setIconifiable(false);
        this.tge();
        this.pack();
    }

    public ohg(afk afk2) {
        this.qqd = afk2;
        if (this.tkl()) {
            this.qqd.acp(0);
        }
        assert (this.qqd != null) : "AttachPoint is null!";
        this.setTitle("Properties for attachpoint: " + this.qqd.getName());
        this.setPreferredSize(this.bwry);
        this.setMinimumSize(this.bwry);
        this.setClosable(true);
        this.setResizable(true);
        this.setIconifiable(false);
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        JPanel jPanel5 = new JPanel(new FlowLayout());
        jPanel5.setBorder(BorderFactory.createTitledBorder("Animated object attachpoint info"));
        this.bxeb = new nyc("Attach To Bone", true, false);
        jPanel5.add(this.bxeb);
        this.bxeb.aaa(new ohh(this));
        this.bxec.bvb(this.qqd.amx());
        jPanel5.add(this.bxec);
        this.bxef.addActionListener(new ohi(this));
        jPanel5.add(this.bxef);
        if (!this.tkl()) {
            this.bxef.setEnabled(false);
        }
        jPanel4.add(jPanel5);
        JPanel jPanel6 = new JPanel();
        jPanel6.setLayout(new BoxLayout(jPanel6, 1));
        this.bxee = new nyo("Rotation", this.qqd.getRotation(), false);
        jPanel6.add(this.bxee);
        this.bxed = new nyo("Translation", this.qqd.amy(), false);
        jPanel6.add(this.bxed);
        jPanel2.add(jPanel6);
        jPanel3.setBorder(BorderFactory.createTitledBorder("For AttachPoint Testing"));
        String string = null;
        string = this.bxdx != null ? this.bxdx.toOutString() : "n/a";
        this.bxdw.bvb(string);
        jPanel3.add(this.bxdw);
        this.bxdz.addActionListener(new ohj(this));
        jPanel3.add(this.bxdz);
        this.bxdy.addActionListener(new ohk(this));
        jPanel3.add(this.bxdy);
        this.bxeg.addActionListener(new ohl(this));
        jPanel3.add(this.bxeg);
        this.bxeh.addActionListener(new ohm(this));
        jPanel3.add(this.bxeh);
        this.bxea.addActionListener(new ohn(this));
        jPanel3.add(this.bxea);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.bwhv.add(jPanel);
    }

    protected void bqy(boolean bl) {
        if (this.tkl()) {
            this.bxef.setEnabled(bl);
            if (bl) {
                nhv.aav(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Anim2Mesh");
                this.qqd.acp(0);
            } else {
                this.qqd.acp(1);
                nhv.aav(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Mesh2Mesh");
            }
        } else {
            this.bxef.setEnabled(false);
            this.qqd.acp(1);
        }
    }

    void tkh() {
        if (!this.tkl()) {
            JOptionPane.showInternalMessageDialog(this, "The object is not an animatedObject!");
            return;
        }
        Object object = JOptionPane.showInputDialog(this, "Select Bone", "Choose new Bone", -1, null, ((SFAnimatedMeshObjectClient)this.bxdv).gcg(), this.qqd.amx());
        if (object != null) {
            this.qqd.aby((String)object);
            this.bxec.bvb((String)object);
        }
    }

    void acf(ActionEvent actionEvent) {
        this.bxdx = this.bwdk.tdv();
        if (this.bxdx != null) {
            this.bxdw.bvb(this.bxdx.toString());
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    void tki() {
        this.bxdx = this.bwdk.tdv();
        if (this.bxdx != null) {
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
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    void acg(ActionEvent actionEvent) {
        String string = SFDarkfallConfig.bprh + "xml/waw";
        FileFilter[] fileFilterArray = new FileFilter[1];
        pxa pxa2 = new pxa("xml", "XML Files");
        fileFilterArray[0] = pxa2;
        ooe ooe2 = new ooe(this.bwdk.tdt(), string, fileFilterArray, true);
        ooe2.aaa(this.bwdk);
        ooe2.aaa(this);
        this.bwdk.tdt().add(ooe2);
        ooe2.setVisible(true);
    }

    @Override
    public void aaa(nwx nwx2, lqo lqo2) {
        if (lqo2 == null) {
            nhv.aav(5, this.getClass().getName(), "loadFileChooserFile() : The SFFile is null!");
            return;
        }
        SFGUID sFGUID = this.bwdk.ted().azx(this.bxdv.getGUID());
        nhv.aav(0, this.getClass().getName(), "loadFileChooserFile() : Callback from Attachable Item FikleExplorer! NewGUID = " + String.valueOf(sFGUID));
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        hge2.cvj(1);
        hge2.setFileName(lqo2.getAbsolutePath());
        hge2.ahm(sFGUID);
        hge2.azp(false);
        this.bwdk.aaa(hge2);
        SFWorldbuilderGlobals.bvwo = sFGUID;
    }

    void tkj() {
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
            hfz hfz2 = (hfz)this.bwdk.aac(4112);
            if (this.qqd.amw() == 0) {
                hfz2.cvh(5);
            } else if (this.qqd.amw() == 1) {
                hfz2.cvh(64);
                hfz2.azm(true);
            } else assert (false);
            hfz2.bfa(this.bxdv.getGUID());
            hfz2.aal(net.bowf);
            hfz2.bjo(this.bxdv.getGUID());
            hfz2.bjn(this.bxdx);
            hfz2.setAttachPointName("");
            hfz2.aby(this.qqd.amx());
            hfz2.setRotation(this.qqd.getRotation());
            hfz2.aas(this.qqd.amy());
            hfz2.bjp(this.AttachPointRelationGUID);
            hfz2.acp(this.qqd.amw());
            this.bwdk.aaa(hfz2);
        } else {
            nhv.aav(4, this.getClass().getName(), "attachItemButton_ActionPerformed() : Could not Attach Item. ");
        }
    }

    void tkk() {
        if (this.AttachPointRelationGUID == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "detachItemButton_ActionPerformed() : Nothing attached!");
            JOptionPane.showMessageDialog(this, "Nothing attached!");
            return;
        }
        if (this.bxdx != null && !this.bxdx.equals(this.bxdv.getGUID())) {
            hfz hfz2 = (hfz)this.bwdk.aac(4112);
            if (this.qqd.amw() == 0) {
                hfz2.cvh(2);
            } else if (this.qqd.amw() == 1) {
                hfz2.cvh(1);
            } else assert (false);
            hfz2.bfa(this.bxdv.getGUID());
            hfz2.aal(net.bowf);
            hfz2.bjo(this.bxdv.getGUID());
            hfz2.bjn(this.bxdx);
            hfz2.setAttachPointName("");
            hfz2.aby(this.qqd.amx());
            hfz2.setRotation(new SFVector3());
            hfz2.aas(new SFVector3());
            hfz2.bjp(this.AttachPointRelationGUID);
            hfz2.acp(this.qqd.amw());
            this.bwdk.aaa(hfz2);
            this.AttachPointRelationGUID = null;
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private boolean tkl() {
        return this.bxdv instanceof SFAnimatedMeshObjectClient;
    }

    public final void aac(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

