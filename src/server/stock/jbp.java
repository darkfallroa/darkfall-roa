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
import spenefett.util.SFVector3;

public class jbp
extends JInternalFrame {
    private JButton jus;
    private JButton jut;
    private JPanel fee;
    private JButton alM;
    private JButton hde;
    private JButton iYM;
    private JPanel tV;
    private JPanel tW;
    private JScrollPane tZ;
    private kof dxE = null;
    private frh fx;
    private List juu = kvs.cgy();
    private Map juv = null;
    private Map juw = null;
    private static final String eIk = "no frame";

    public jbp() {
        this.hf();
        this.it();
    }

    public jbp(frh frh2, kof kof2) {
        this.hf();
        this.dxE = kof2;
        this.fx = frh2;
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.fee = new JPanel();
        this.tW = new JPanel();
        this.hde = new JButton();
        this.iYM = new JButton();
        this.alM = new JButton();
        this.jut = new JButton();
        this.jus = new JButton();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Attachpoint Visualization");
        this.addInternalFrameListener(new lkb(this));
        this.tV.setLayout(new BorderLayout());
        this.fee.setLayout(new BoxLayout(this.fee, 1));
        this.tZ.setViewportView(this.fee);
        this.tV.add((Component)this.tZ, "Center");
        this.tW.setBorder(BorderFactory.createTitledBorder("Controls"));
        this.hde.setText("Select All");
        this.hde.addActionListener(new ljy(this));
        this.iYM.setText("Select None");
        this.iYM.addActionListener(new ljz(this));
        this.alM.setText("Save");
        this.alM.addActionListener(new ljt(this));
        this.jut.setText("Delete Selected");
        this.jus.setText("Add New");
        GroupLayout groupLayout = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.hde).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.iYM).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jut).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jus).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 299, Short.MAX_VALUE).addComponent(this.alM)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.hde).addComponent(this.iYM).addComponent(this.alM).addComponent(this.jut).addComponent(this.jus)).addContainerGap(77, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.tW, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.tV, GroupLayout.Alignment.LEADING, -1, 746, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, 452, Short.MAX_VALUE).addGap(18, 18, 18).addComponent(this.tW, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void bX(ActionEvent actionEvent) {
        this.bOf();
    }

    private void cy(ActionEvent actionEvent) {
        this.bOg();
    }

    private void p(ActionEvent actionEvent) {
        this.bOi();
    }

    private void b(InternalFrameEvent internalFrameEvent) {
        this.bOh();
    }

    private void it() {
        if (this.dxE == null) {
            dkh.c(5, this.getClass().getSimpleName(), "initDialog() : NO MESHOBJECT!");
            return;
        }
        String string = this.v(this.dxE);
        this.juv = ezk.iG(string);
        if (this.juv == null || this.juv.isEmpty()) {
            dkh.c(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Mesh [" + string + "] has no attachpoints!");
            return;
        }
        this.jut.addActionListener(new ljv(this));
        this.jus.addActionListener(new ljr(this));
        this.juw = this.bOj();
        this.bOc();
    }

    private void bOc() {
        ArrayList arrayList = kvs.cgy();
        arrayList.addAll(this.juv.values());
        Collections.sort(arrayList);
        boolean bl2 = false;
        for (dqc dqc2 : arrayList) {
            this.b(dqc2);
        }
    }

    private void b(dqc dqc2) {
        jtz jtz2;
        String string = dqc2.getName();
        String string2 = (String)this.juw.get(string);
        if (string2 == null) {
            string2 = "xml/other/attachpoint_marker.xml";
        }
        if (!(jtz2 = new jtz(hip.igT + string2)).exists()) {
            dkh.c(5, this.getClass().getSimpleName(), "initDialog() : Could not find marker file: " + jtz2.getAbsolutePath());
            return;
        }
        dkh.c(0, this.getClass().getSimpleName(), "initDialog() : Found Hardcoded Value for AP = " + dqc2.getName() + ", AttachMarker = " + string2);
        ccf ccf2 = new ccf(this.dxE, dqc2, this.fx);
        ccf2.a(this.fx);
        ccf2.eX(string2);
        this.fee.add(ccf2);
        this.juu.add(ccf2);
        this.fee.updateUI();
    }

    private void bOd() {
        dzh dzh2 = new dzh(null, true);
        dzh2.setLocationRelativeTo(this);
        dzh2.setVisible(true);
        String[] stringArray = dzh2.ayb();
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                int n2;
                String string = stringArray[i2];
                if (this.juv.containsKey(string) && (n2 = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?")) != 0) continue;
                dqc dqc2 = new dqc();
                dqc2.setName(string);
                dqc2.bd(eIk);
                dqc2.setRotation(new SFVector3());
                dqc2.s(new SFVector3());
                if (this.dxE instanceof igg) {
                    dqc2.cj(0);
                } else {
                    dqc2.cj(1);
                }
                this.juv.put(dqc2.getName(), dqc2);
                this.b(dqc2);
            }
        }
    }

    private void bOe() {
        ArrayList arrayList = kvs.cgy();
        for (ccf ccf2 : this.juu) {
            if (!ccf2.isSelected()) continue;
            arrayList.add(ccf2);
        }
        for (ccf ccf2 : arrayList) {
            ccf2.eg(false);
            this.juv.remove(ccf2.abD().getName());
            this.juu.remove(ccf2);
            this.fee.remove(ccf2);
        }
        this.fee.updateUI();
    }

    private void bOf() {
        for (ccf ccf2 : this.juu) {
            ccf2.eg(true);
        }
    }

    private void bOg() {
        for (ccf ccf2 : this.juu) {
            ccf2.eg(false);
        }
    }

    private void bOh() {
        for (ccf ccf2 : this.juu) {
            ccf2.abB();
        }
    }

    private void bOi() {
        if (!this.awH()) {
            return;
        }
        cym cym2 = new cym();
        cym2.i(hsj.bwc());
        JOptionPane.showMessageDialog(this, "AttachPoints file saved");
    }

    private boolean awH() {
        String string = this.v(this.dxE);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            JOptionPane.showMessageDialog(this, "No attachpoints for Mesh = " + string);
            return false;
        }
        for (dqc dqc2 : map2.values()) {
            if (dqc2.getName().contains("Target Back 01")) {
                dkh.c(0, "SFAttachpointDialog", "checkAttachPoints() KKKv");
            }
            if (dqc2.ou() != 0 || dqc2.oo() != null && !dqc2.oo().equals(eIk)) continue;
            JOptionPane.showMessageDialog(this, "Cannot save Attachpoints. Attachpoint [" + dqc2.getName() + "] is Anim2Mesh, but has no Anim bone = [" + dqc2.oo() + "]", "Error Saving Attachpoints", 0);
            return false;
        }
        return true;
    }

    private String v(kof kof2) {
        String string = null;
        string = kof2 instanceof bdf ? ((bdf)this.dxE).getFileName() : kof2.getObjectDescriptionFilename();
        return string;
    }

    private Map bOj() {
        Map map2 = kvs.cgz();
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

    static /* synthetic */ void a(jbp jbp2, InternalFrameEvent internalFrameEvent) {
        jbp2.b(internalFrameEvent);
    }

    static /* synthetic */ void a(jbp jbp2, ActionEvent actionEvent) {
        jbp2.bX(actionEvent);
    }

    static /* synthetic */ void b(jbp jbp2, ActionEvent actionEvent) {
        jbp2.cy(actionEvent);
    }

    static /* synthetic */ void c(jbp jbp2, ActionEvent actionEvent) {
        jbp2.p(actionEvent);
    }

    static /* synthetic */ void a(jbp jbp2) {
        jbp2.bOe();
    }

    static /* synthetic */ void b(jbp jbp2) {
        jbp2.bOd();
    }
}

