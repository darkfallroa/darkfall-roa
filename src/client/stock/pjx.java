// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.util.SFGamelogicInfo;

public class pjx
extends JInternalFrame {
    private JButton cajc;
    private JButton cajd;
    private JButton caje;
    private JButton cajf;
    private JButton cajg;
    private JButton cajh;
    private JButton bxfs;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JTable bymp;
    private JTable caji;
    nvt bwdk;

    public pjx() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bymp = new JTable();
        this.cajd = new JButton();
        this.cajf = new JButton();
        this.cajh = new JButton();
        this.bwcg = new JPanel();
        this.cajc = new JButton();
        this.caje = new JButton();
        this.cajg = new JButton();
        this.hzz = new JScrollPane();
        this.caji = new JTable();
        this.bwih = new JPanel();
        this.bxfs = new JButton();
        this.setClosable(true);
        this.setTitle("Skill Training Rule Editor");
        this.bymp.setModel(new pjy(this, new Object[][]{{null, null, null}, {null, null, null}, {null, null, null}, {null, null, null}}, new String[]{"Skill", "Cost", "Nr.Of Requirements"}));
        this.hzy.setViewportView(this.bymp);
        this.cajd.setText("Add Rule");
        this.cajd.addActionListener(new pka(this));
        this.cajf.setText("Edit Rule");
        this.cajf.addActionListener(new pkb(this));
        this.cajh.setText("Remove Rule");
        this.cajh.addActionListener(new pkc(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 680, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.cajd).addPreferredGap(0).add((Component)this.cajf).addPreferredGap(0).add((Component)this.cajh))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hzy, -2, 151, -2).addPreferredGap(0, 22, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cajd).add((Component)this.cajf).add((Component)this.cajh)).addContainerGap()));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Requirement details"));
        this.cajc.setText("Add Req.");
        this.cajc.addActionListener(new pkd(this));
        this.caje.setText("Edit Req.");
        this.caje.addActionListener(new pke(this));
        this.cajg.setText("Remove Req.");
        this.cajg.addActionListener(new pkf(this));
        this.caji.setModel(new pkg(this, new Object[][]{{null, null, null}, {null, null, null}, {null, null, null}, {null, null, null}}, new String[]{"Type", "TypeName", "Level"}));
        this.hzz.setViewportView(this.caji);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.cajc).addPreferredGap(0).add((Component)this.caje).addPreferredGap(0).add((Component)this.cajg)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(10, 10, 10).add((Component)this.hzz, -1, 644, Short.MAX_VALUE))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.hzz, -1, 164, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.cajc).add((Component)this.caje).add((Component)this.cajg))));
        this.bxfs.setText("Save Rules");
        this.bxfs.addActionListener(new pkh(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap(605, Short.MAX_VALUE).add((Component)this.bxfs)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bxfs).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwih, -1, -1, Short.MAX_VALUE).addContainerGap()).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).addContainerGap()).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwcg, -2, -1, -2).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2)));
        this.pack();
    }

    void acn(ActionEvent actionEvent) {
        lth lth2 = new lth();
        lth2.qnx();
    }

    void afz(ActionEvent actionEvent) {
        this.tzg();
    }

    void aga(ActionEvent actionEvent) {
        this.tzh();
    }

    void agb(ActionEvent actionEvent) {
        this.tzf();
    }

    void agc(ActionEvent actionEvent) {
        this.tzj();
    }

    void agd(ActionEvent actionEvent) {
        this.tzk();
    }

    void age(ActionEvent actionEvent) {
        this.tzi();
    }

    private void tes() {
        this.tze();
    }

    private void tze() {
        Object object2;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Skill");
        vector2.add("Cost");
        vector2.add("Requirements");
        ArrayList arrayList = new ArrayList(dho.iqq().values());
        Collections.sort(arrayList);
        for (Object object2 : arrayList) {
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(((SFTrainingRule)object2).getSkillName());
            vector3.add(new Float(((SFTrainingRule)object2).TrainingCost));
            vector3.add(((SFTrainingRule)object2).Requirements.length);
            vector.add(vector3);
        }
        ((DefaultTableModel)this.bymp.getModel()).setDataVector(vector, vector2);
        this.bymp.setSelectionMode(0);
        pjz pjz2 = new pjz(this);
        object2 = this.bymp.getSelectionModel();
        object2.addListSelectionListener(pjz2);
    }

    private void bxd(String string) {
        int n = this.bymp.getRowHeight();
        for (int i = 0; i < n; ++i) {
            String string2 = (String)this.bymp.getModel().getValueAt(i, 0);
            if (!string2.equals(string)) continue;
            this.bymp.setRowSelectionInterval(i, i);
            nhv.aav(0, this.getClass().getSimpleName(), "setRuleSelected() : Got it (row = " + i + ") SkillName = " + string);
            break;
        }
    }

    void edp(int n) {
        if (n == -1) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.bymp.getModel()).getDataVector().get(n);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n2 = SFGamelogicInfo.sbz().arm(string);
        assert (n2 > 0);
        SFTrainingRule sFTrainingRule = dho.byx(n2);
        assert (sFTrainingRule != null);
        Vector vector2 = new Vector();
        Vector<String> vector3 = new Vector<String>();
        vector3.add("Type");
        vector3.add("TypeName");
        vector3.add("Level");
        del[] delArray = sFTrainingRule.Requirements;
        for (int i = 0; i < delArray.length; ++i) {
            Vector<Object> vector4 = new Vector<Object>();
            del del2 = delArray[i];
            if (del2 instanceof SFRequirementForSkill) {
                var12_12 = (SFRequirementForSkill)del2;
                vector4.add("Skill");
                vector4.add(((SFRequirementForSkill)var12_12).getSkillName());
                vector4.add(new Float(((SFRequirementForSkill)var12_12).SkillLevel));
            } else if (del2 instanceof SFRequirementForAttribute) {
                var12_12 = (SFRequirementForAttribute)del2;
                vector4.add("Attribute");
                vector4.add(((SFRequirementForAttribute)var12_12).getAttributeName());
                vector4.add(new Float(((SFRequirementForAttribute)var12_12).AttributeValue));
            } else if (del2 instanceof SFRequirementComposite) {
                var12_12 = (SFRequirementComposite)del2;
                vector4.add("Composite");
                vector4.add("Edit to see details");
                vector4.add("Parts = " + ((SFRequirementComposite)var12_12).Requirements.length);
            }
            vector2.add(vector4);
        }
        ((DefaultTableModel)this.caji.getModel()).setDataVector(vector2, vector3);
        this.caji.setSelectionMode(0);
        this.repaint();
    }

    private void tzf() {
        pio pio2 = new pio((Frame)this.bwdk, true);
        pio2.aaa(this.bwdk);
        pio2.setLocationRelativeTo(this);
        pio2.setVisible(true);
        if (pio2.getSkillName() == null) {
            return;
        }
        SFTrainingRule sFTrainingRule = new SFTrainingRule();
        sFTrainingRule.SkillType = SFGamelogicInfo.sbz().arm(pio2.getSkillName());
        assert (sFTrainingRule.SkillType > 0);
        sFTrainingRule.TrainingCost = pio2.cbu();
        sFTrainingRule.Requirements = new del[0];
        if (dho.byw(sFTrainingRule.SkillType)) {
            JOptionPane.showMessageDialog(this, "Training rule for skill " + pio2.getSkillName() + " already exists. Not Adding!");
            return;
        }
        dho.aaa(sFTrainingRule);
        this.tze();
        this.bxd(sFTrainingRule.getSkillName());
    }

    private void tzg() {
        int n = this.bymp.getSelectedRow();
        if (n == -1) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.bymp.getModel()).getDataVector().get(n);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n2 = SFGamelogicInfo.sbz().arm(string);
        assert (n2 > 0);
        dho.byy(n2);
        this.tze();
    }

    private void tzh() {
        int n = this.bymp.getSelectedRow();
        if (n == -1) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.bymp.getModel()).getDataVector().get(n);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n2 = SFGamelogicInfo.sbz().arm(string);
        assert (n2 > 0);
        SFTrainingRule sFTrainingRule = dho.byx(n2);
        assert (sFTrainingRule != null);
        pio pio2 = new pio(null, true);
        pio2.aaa(this.bwdk);
        pio2.setLocationRelativeTo(this);
        pio2.bwp(sFTrainingRule.getSkillName());
        pio2.abs(sFTrainingRule.TrainingCost);
        pio2.setVisible(true);
        if (pio2.getSkillName() == null) {
            return;
        }
        String string2 = pio2.getSkillName();
        int n3 = SFGamelogicInfo.sbz().arm(string2);
        if (n3 != sFTrainingRule.SkillType) {
            if (dho.byw(n3)) {
                JOptionPane.showMessageDialog(this, "Training rule for skill " + pio2.getSkillName() + " already exists. Not changing!");
                return;
            }
            dho.byy(n2);
            nhv.aav(0, this.getClass().getSimpleName(), "editRule() : New skillType. Removing from map and re-adding with new type.");
            sFTrainingRule.SkillType = n3;
            dho.aaa(sFTrainingRule);
        }
        sFTrainingRule.TrainingCost = pio2.cbu();
        this.tze();
    }

    private void tzi() {
        int n = this.bymp.getSelectedRow();
        if (n == -1) {
            return;
        }
        pif pif2 = new pif((Frame)this.bwdk, true);
        pif2.setLocationRelativeTo(this);
        pif2.setVisible(true);
        del del2 = pif2.tyw();
        if (del2 == null) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.bymp.getModel()).getDataVector().get(n);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n2 = SFGamelogicInfo.sbz().arm(string);
        assert (n2 > 0);
        SFTrainingRule sFTrainingRule = dho.byx(n2);
        assert (sFTrainingRule != null);
        del[] delArray = sFTrainingRule.Requirements;
        ArrayList<del> arrayList = new ArrayList<del>(Arrays.asList(delArray));
        arrayList.add(del2);
        sFTrainingRule.Requirements = arrayList.toArray(new del[arrayList.size()]);
        this.tze();
        this.edp(n);
        this.bxd(sFTrainingRule.getSkillName());
        this.repaint();
    }

    private void tzj() {
        int n = this.bymp.getSelectedRow();
        if (n == -1) {
            return;
        }
        int n2 = this.caji.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        pif pif2 = new pif((Frame)this.bwdk, true);
        pif2.setLocationRelativeTo(this);
        Vector vector = (Vector)((DefaultTableModel)this.bymp.getModel()).getDataVector().get(n);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n3 = SFGamelogicInfo.sbz().arm(string);
        assert (n3 > 0);
        SFTrainingRule sFTrainingRule = dho.byx(n3);
        assert (sFTrainingRule != null);
        del del2 = sFTrainingRule.Requirements[n2];
        int n4 = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove Requirement [" + String.valueOf(del2) + "]?", "Remove Requirement", 0);
        if (n4 == 1) {
            return;
        }
        del[] delArray = sFTrainingRule.Requirements;
        ArrayList<del> arrayList = new ArrayList<del>(Arrays.asList(delArray));
        arrayList.remove(del2);
        sFTrainingRule.Requirements = arrayList.toArray(new del[arrayList.size()]);
        this.tze();
        this.edp(n);
        this.bxd(sFTrainingRule.getSkillName());
        this.repaint();
    }

    private void tzk() {
        int n = this.bymp.getSelectedRow();
        if (n == -1) {
            return;
        }
        int n2 = this.caji.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        pif pif2 = new pif((Frame)this.bwdk, true);
        pif2.setLocationRelativeTo(this);
        Vector vector = (Vector)((DefaultTableModel)this.bymp.getModel()).getDataVector().get(n);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n3 = SFGamelogicInfo.sbz().arm(string);
        assert (n3 > 0);
        SFTrainingRule sFTrainingRule = dho.byx(n3);
        assert (sFTrainingRule != null);
        del del2 = sFTrainingRule.Requirements[n2];
        pif2.aac(del2);
        pif2.setVisible(true);
        del del3 = pif2.tyw();
        if (del3 == null) {
            return;
        }
        if (del3 != del2) {
            sFTrainingRule.Requirements[n2] = del3;
        }
        this.tze();
        this.edp(n);
        this.bxd(sFTrainingRule.getSkillName());
        this.caji.setRowSelectionInterval(n2, n2);
        this.repaint();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

