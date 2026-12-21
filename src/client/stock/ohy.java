// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.LayoutStyle;
import javax.swing.event.InternalFrameEvent;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ohy
extends JInternalFrame {
    private JButton bxfp;
    private JButton bxfq;
    private JPanel bxfr;
    private JButton bxfs;
    private JButton bxft;
    private JButton bxfu;
    private JPanel bwcf;
    private JPanel bwcg;
    private JScrollPane hzy;
    private SFObject bxdv = null;
    private nvt bwdk;
    private List bxfv = ner.rzj();
    private Map bxfw = null;
    private Map bxfx = null;
    private static final String bxfy = "no frame";

    public ohy() {
        this.cpz();
        this.tes();
    }

    public ohy(nvt nvt2, SFObject sFObject) {
        this.cpz();
        this.bxdv = sFObject;
        this.bwdk = nvt2;
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bxfr = new JPanel();
        this.bwcg = new JPanel();
        this.bxft = new JButton();
        this.bxfu = new JButton();
        this.bxfs = new JButton();
        this.bxfq = new JButton();
        this.bxfp = new JButton();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Attachpoint Visualization");
        this.addInternalFrameListener(new ohz(this));
        this.bwcf.setLayout(new BorderLayout());
        this.bxfr.setLayout(new BoxLayout(this.bxfr, 1));
        this.hzy.setViewportView(this.bxfr);
        this.bwcf.add((Component)this.hzy, "Center");
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Controls"));
        this.bxft.setText("Select All");
        this.bxft.addActionListener(new oia(this));
        this.bxfu.setText("Select None");
        this.bxfu.addActionListener(new oib(this));
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(new oic(this));
        this.bxfq.setText("Delete Selected");
        this.bxfp.setText("Add New");
        GroupLayout groupLayout = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.bxft).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxfu).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxfq).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxfp).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 299, Short.MAX_VALUE).addComponent(this.bxfs)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bxft).addComponent(this.bxfu).addComponent(this.bxfs).addComponent(this.bxfq).addComponent(this.bxfp)).addContainerGap(77, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.bwcg, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.bwcf, GroupLayout.Alignment.LEADING, -1, 746, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, 452, Short.MAX_VALUE).addGap(18, 18, 18).addComponent(this.bwcg, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    void acl(ActionEvent actionEvent) {
        this.tkx();
    }

    void acm(ActionEvent actionEvent) {
        this.tky();
    }

    void acn(ActionEvent actionEvent) {
        this.tla();
    }

    void aab(InternalFrameEvent internalFrameEvent) {
        this.tkz();
    }

    private void tes() {
        if (this.bxdv == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "initDialog() : NO MESHOBJECT!");
            return;
        }
        String string = this.aau(this.bxdv);
        this.bxfw = afl.acb(string);
        if (this.bxfw == null || this.bxfw.isEmpty()) {
            nhv.aav(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Mesh [" + string + "] has no attachpoints!");
            return;
        }
        this.bxfq.addActionListener(new oid(this));
        this.bxfp.addActionListener(new oie(this));
        this.bxfx = this.tlc();
        this.tku();
    }

    private void tku() {
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(this.bxfw.values());
        Collections.sort(arrayList);
        boolean bl = false;
        for (afk afk2 : arrayList) {
            this.aaa(afk2);
        }
    }

    private void aaa(afk afk2) {
        lqo lqo2;
        String string = afk2.getName();
        String string2 = (String)this.bxfx.get(string);
        if (string2 == null) {
            string2 = "xml/other/attachpoint_marker.xml";
        }
        if (!(lqo2 = new lqo(SFDarkfallConfig.bprh + string2)).exists()) {
            nhv.aav(5, this.getClass().getSimpleName(), "initDialog() : Could not find marker file: " + lqo2.getAbsolutePath());
            return;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "initDialog() : Found Hardcoded Value for AP = " + afk2.getName() + ", AttachMarker = " + string2);
        ohp ohp2 = new ohp(this.bxdv, afk2, this.bwdk);
        ohp2.aaa(this.bwdk);
        ohp2.bwa(string2);
        this.bxfr.add(ohp2);
        this.bxfv.add(ohp2);
        this.bxfr.updateUI();
    }

    void tkv() {
        omf omf2 = new omf(null, true);
        omf2.setLocationRelativeTo(this);
        omf2.setVisible(true);
        String[] stringArray = omf2.tnj();
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                int n;
                String string = stringArray[i];
                if (this.bxfw.containsKey(string) && (n = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?")) != 0) continue;
                afk afk2 = new afk();
                afk2.setName(string);
                afk2.aby(bxfy);
                afk2.setRotation(new SFVector3());
                afk2.aas(new SFVector3());
                if (this.bxdv instanceof SFAnimatedMeshObjectClient) {
                    afk2.acp(0);
                } else {
                    afk2.acp(1);
                }
                this.bxfw.put(afk2.getName(), afk2);
                this.aaa(afk2);
            }
        }
    }

    void tkw() {
        ArrayList arrayList = ner.rzj();
        for (ohp ohp2 : this.bxfv) {
            if (!ohp2.ahe()) continue;
            arrayList.add(ohp2);
        }
        for (ohp ohp2 : arrayList) {
            ohp2.bqz(false);
            this.bxfw.remove(ohp2.tks().getName());
            this.bxfv.remove(ohp2);
            this.bxfr.remove(ohp2);
        }
        this.bxfr.updateUI();
    }

    private void tkx() {
        for (ohp ohp2 : this.bxfv) {
            ohp2.bqz(true);
        }
    }

    private void tky() {
        for (ohp ohp2 : this.bxfv) {
            ohp2.bqz(false);
        }
    }

    private void tkz() {
        for (ohp ohp2 : this.bxfv) {
            ohp2.tkq();
        }
    }

    private void tla() {
        if (!this.tlb()) {
            return;
        }
        lxq lxq2 = new lxq();
        lxq2.abe(SFGamelogicInfo.scq());
        JOptionPane.showMessageDialog(this, "AttachPoints file saved");
    }

    private boolean tlb() {
        String string = this.aau(this.bxdv);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            JOptionPane.showMessageDialog(this, "No attachpoints for Mesh = " + string);
            return false;
        }
        for (afk afk2 : map2.values()) {
            if (afk2.getName().contains("Target Back 01")) {
                nhv.aav(0, "SFAttachpointDialog", "checkAttachPoints() KKKv");
            }
            if (afk2.amw() != 0 || afk2.amx() != null && !afk2.amx().equals(bxfy)) continue;
            JOptionPane.showMessageDialog(this, "Cannot save Attachpoints. Attachpoint [" + afk2.getName() + "] is Anim2Mesh, but has no Anim bone = [" + afk2.amx() + "]", "Error Saving Attachpoints", 0);
            return false;
        }
        return true;
    }

    private String aau(SFObject sFObject) {
        String string = null;
        string = sFObject instanceof cjc ? ((cjc)this.bxdv).getFileName() : sFObject.getObjectDescriptionFilename();
        return string;
    }

    private Map tlc() {
        Map map2 = ner.rzk();
        map2.put("AttachPoint Player NonBlock SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoint Character Chest Center", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoint Character Eye Center", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoint Character Crouch Chest Center", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoint Character Crouch Eye Center", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoint_Pelvis Left", "xml/waw/racial_weapons/waw_sword_advanced_mirdain_01.xml");
        map2.put("AttachPoint_Pelvis Right", "xml/waw/racial_weapons/waw_dagger_advanced_mirdain_01.xml");
        map2.put("AttachPoint_Ribcage Back", "xml/waw/racial_weapons/waw_halberd_dwarf_01.xml");
        map2.put("AttachPoint_Ribcage Back Bow", "xml/waw/waw_bow_01.xml");
        map2.put("AttachPoint_Ribcage Back Staff", "xml/waw/racial_weapons/waw_staff_mahirim_02.xml");
        map2.put("AttachPoint_Shield", "xml/waw/racial_weapons/waw_shield_advanced_mirdain_01.xml");
        map2.put("AttachPoint_Weapon", "xml/waw/racial_weapons/waw_sword_advanced_mirdain_01.xml");
        map2.put("AttachPoint_Weapon Arrow", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Weapon Bow", "xml/waw/waw_bow_01.xml");
        map2.put("AttachPoint_Weapon Grenade", "xml/waw/waw_grenade_03.xml");
        map2.put("AttachPoint_Weapon Halberd", "xml/waw/racial_weapons/waw_halberd_dwarf_01.xml");
        map2.put("AttachPoint_Weapon Left", "xml/waw/racial_weapons/waw_dagger_intermediate_mirdain_01.xml");
        map2.put("AttachPoint_Weapon Staff", "xml/waw/racial_weapons/waw_staff_mahirim_02.xml");
        map2.put("AttachPoint_Weapon TwoHanded", "xml/waw/racial_weapons/waw_axe_2handed_advanced_alfar_02.xml");
        map2.put("AttachPoints_Char Left Palm SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoints_Char Right Palm SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoints_Char Club Tip SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoints_Char Halberd Tip SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoints_Char Left Dagger Tip SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoints_Char Right Dagger Tip SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoints_Char Sword 2Hand Tip SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoints_Char Sword Tip SFX", "xml/other/attachpoint_marker.xml");
        map2.put("AttachPoint_Target Back 01", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 02", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 03", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 04", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 05", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 06", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 07", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 08", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 09", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Back 10", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 01", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 02", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 03", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 04", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 05", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 06", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 07", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 08", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 09", "xml/waw/waw_arrow_01.xml");
        map2.put("AttachPoint_Target Front 10", "xml/waw/waw_arrow_01.xml");
        return map2;
    }
}

