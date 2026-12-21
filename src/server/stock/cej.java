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

public class cej
extends JInternalFrame {
    private JButton dAF;
    private JButton dAG;
    private JButton dAH;
    private JButton dAI;
    private JButton dAJ;
    private JButton dAK;
    private JButton alM;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JTable dAL;
    private JTable dAM;
    frh fx;

    public cej() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.dAL = new JTable();
        this.dAG = new JButton();
        this.dAI = new JButton();
        this.dAK = new JButton();
        this.tW = new JPanel();
        this.dAF = new JButton();
        this.dAH = new JButton();
        this.dAJ = new JButton();
        this.ua = new JScrollPane();
        this.dAM = new JTable();
        this.tX = new JPanel();
        this.alM = new JButton();
        this.setClosable(true);
        this.setTitle("Skill Training Rule Editor");
        this.dAL.setModel(new foj(this, new Object[][]{{null, null, null}, {null, null, null}, {null, null, null}, {null, null, null}}, new String[]{"Skill", "Cost", "Nr.Of Requirements"}));
        this.tZ.setViewportView(this.dAL);
        this.dAG.setText("Add Rule");
        this.dAG.addActionListener(new fok(this));
        this.dAI.setText("Edit Rule");
        this.dAI.addActionListener(new fom(this));
        this.dAK.setText("Remove Rule");
        this.dAK.addActionListener(new foo(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 680, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dAG).addPreferredGap(0).add((Component)this.dAI).addPreferredGap(0).add((Component)this.dAK))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.tZ, -2, 151, -2).addPreferredGap(0, 22, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dAG).add((Component)this.dAI).add((Component)this.dAK)).addContainerGap()));
        this.tW.setBorder(BorderFactory.createTitledBorder("Requirement details"));
        this.dAF.setText("Add Req.");
        this.dAF.addActionListener(new foq(this));
        this.dAH.setText("Edit Req.");
        this.dAH.addActionListener(new fod(this));
        this.dAJ.setText("Remove Req.");
        this.dAJ.addActionListener(new foc(this));
        this.dAM.setModel(new foa(this, new Object[][]{{null, null, null}, {null, null, null}, {null, null, null}, {null, null, null}}, new String[]{"Type", "TypeName", "Level"}));
        this.ua.setViewportView(this.dAM);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.dAF).addPreferredGap(0).add((Component)this.dAH).addPreferredGap(0).add((Component)this.dAJ)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(10, 10, 10).add((Component)this.ua, -1, 644, Short.MAX_VALUE))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.ua, -1, 164, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.dAF).add((Component)this.dAH).add((Component)this.dAJ))));
        this.alM.setText("Save Rules");
        this.alM.addActionListener(new fnz(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap(605, Short.MAX_VALUE).add((Component)this.alM)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.alM).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tX, -1, -1, Short.MAX_VALUE).addContainerGap()).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tW, -1, -1, Short.MAX_VALUE).addContainerGap()).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addPreferredGap(0).add((Component)this.tX, -2, -1, -2)));
        this.pack();
    }

    private void p(ActionEvent actionEvent) {
        ehv ehv2 = new ehv();
        ehv2.aCV();
    }

    private void ax(ActionEvent actionEvent) {
        this.acr();
    }

    private void ay(ActionEvent actionEvent) {
        this.acs();
    }

    private void az(ActionEvent actionEvent) {
        this.acq();
    }

    private void aA(ActionEvent actionEvent) {
        this.acu();
    }

    private void aB(ActionEvent actionEvent) {
        this.acv();
    }

    private void aC(ActionEvent actionEvent) {
        this.act();
    }

    private void it() {
        this.acp();
    }

    private void acp() {
        Object object2;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Skill");
        vector2.add("Cost");
        vector2.add("Requirements");
        ArrayList arrayList = new ArrayList(lji.cmF().values());
        Collections.sort(arrayList);
        for (Object object2 : arrayList) {
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(((SFTrainingRule)object2).getSkillName());
            vector3.add(new Float(((SFTrainingRule)object2).TrainingCost));
            vector3.add(((SFTrainingRule)object2).Requirements.length);
            vector.add(vector3);
        }
        ((DefaultTableModel)this.dAL.getModel()).setDataVector(vector, vector2);
        this.dAL.setSelectionMode(0);
        jrf jrf2 = new jrf(this);
        object2 = this.dAL.getSelectionModel();
        object2.addListSelectionListener(jrf2);
    }

    private void fb(String string) {
        int n2 = this.dAL.getRowHeight();
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = (String)this.dAL.getModel().getValueAt(i2, 0);
            if (!string2.equals(string)) continue;
            this.dAL.setRowSelectionInterval(i2, i2);
            dkh.c(0, this.getClass().getSimpleName(), "setRuleSelected() : Got it (row = " + i2 + ") SkillName = " + string);
            break;
        }
    }

    private void ld(int n2) {
        if (n2 == -1) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.dAL.getModel()).getDataVector().get(n2);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n3 = hsj.bvK().getType(string);
        assert (n3 > 0);
        SFTrainingRule sFTrainingRule = lji.Lk(n3);
        assert (sFTrainingRule != null);
        Vector vector2 = new Vector();
        Vector<String> vector3 = new Vector<String>();
        vector3.add("Type");
        vector3.add("TypeName");
        vector3.add("Level");
        kjq[] kjqArray = sFTrainingRule.Requirements;
        for (int i2 = 0; i2 < kjqArray.length; ++i2) {
            kjq kjq2;
            Vector<Object> vector4 = new Vector<Object>();
            kjq kjq3 = kjqArray[i2];
            if (kjq3 instanceof SFRequirementForSkill) {
                kjq2 = (SFRequirementForSkill)kjq3;
                vector4.add("Skill");
                vector4.add(((SFRequirementForSkill)kjq2).getSkillName());
                vector4.add(new Float(((SFRequirementForSkill)kjq2).SkillLevel));
            } else if (kjq3 instanceof SFRequirementForAttribute) {
                kjq2 = (SFRequirementForAttribute)kjq3;
                vector4.add("Attribute");
                vector4.add(((SFRequirementForAttribute)kjq2).getAttributeName());
                vector4.add(new Float(((SFRequirementForAttribute)kjq2).AttributeValue));
            } else if (kjq3 instanceof SFRequirementComposite) {
                kjq2 = (SFRequirementComposite)kjq3;
                vector4.add("Composite");
                vector4.add("Edit to see details");
                vector4.add("Parts = " + ((SFRequirementComposite)kjq2).Requirements.length);
            }
            vector2.add(vector4);
        }
        ((DefaultTableModel)this.dAM.getModel()).setDataVector(vector2, vector3);
        this.dAM.setSelectionMode(0);
        this.repaint();
    }

    private void acq() {
        ry ry2 = new ry((Frame)this.fx, true);
        ry2.a(this.fx);
        ry2.setLocationRelativeTo(this);
        ry2.setVisible(true);
        if (ry2.getSkillName() == null) {
            return;
        }
        SFTrainingRule sFTrainingRule = new SFTrainingRule();
        sFTrainingRule.SkillType = hsj.bvK().getType(ry2.getSkillName());
        assert (sFTrainingRule.SkillType > 0);
        sFTrainingRule.TrainingCost = ry2.mV();
        sFTrainingRule.Requirements = new kjq[0];
        if (lji.Lj(sFTrainingRule.SkillType)) {
            JOptionPane.showMessageDialog(this, "Training rule for skill " + ry2.getSkillName() + " already exists. Not Adding!");
            return;
        }
        lji.a(sFTrainingRule);
        this.acp();
        this.fb(sFTrainingRule.getSkillName());
    }

    private void acr() {
        int n2 = this.dAL.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.dAL.getModel()).getDataVector().get(n2);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n3 = hsj.bvK().getType(string);
        assert (n3 > 0);
        lji.Ll(n3);
        this.acp();
    }

    private void acs() {
        int n2 = this.dAL.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.dAL.getModel()).getDataVector().get(n2);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n3 = hsj.bvK().getType(string);
        assert (n3 > 0);
        SFTrainingRule sFTrainingRule = lji.Lk(n3);
        assert (sFTrainingRule != null);
        ry ry2 = new ry(null, true);
        ry2.a(this.fx);
        ry2.setLocationRelativeTo(this);
        ry2.aU(sFTrainingRule.getSkillName());
        ry2.al(sFTrainingRule.TrainingCost);
        ry2.setVisible(true);
        if (ry2.getSkillName() == null) {
            return;
        }
        String string2 = ry2.getSkillName();
        int n4 = hsj.bvK().getType(string2);
        if (n4 != sFTrainingRule.SkillType) {
            if (lji.Lj(n4)) {
                JOptionPane.showMessageDialog(this, "Training rule for skill " + ry2.getSkillName() + " already exists. Not changing!");
                return;
            }
            lji.Ll(n3);
            dkh.c(0, this.getClass().getSimpleName(), "editRule() : New skillType. Removing from map and re-adding with new type.");
            sFTrainingRule.SkillType = n4;
            lji.a(sFTrainingRule);
        }
        sFTrainingRule.TrainingCost = ry2.mV();
        this.acp();
    }

    private void act() {
        int n2 = this.dAL.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        cmh cmh2 = new cmh((Frame)this.fx, true);
        cmh2.setLocationRelativeTo(this);
        cmh2.setVisible(true);
        kjq kjq2 = cmh2.ahd();
        if (kjq2 == null) {
            return;
        }
        Vector vector = (Vector)((DefaultTableModel)this.dAL.getModel()).getDataVector().get(n2);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n3 = hsj.bvK().getType(string);
        assert (n3 > 0);
        SFTrainingRule sFTrainingRule = lji.Lk(n3);
        assert (sFTrainingRule != null);
        kjq[] kjqArray = sFTrainingRule.Requirements;
        ArrayList<kjq> arrayList = new ArrayList<kjq>(Arrays.asList(kjqArray));
        arrayList.add(kjq2);
        sFTrainingRule.Requirements = arrayList.toArray(new kjq[arrayList.size()]);
        this.acp();
        this.ld(n2);
        this.fb(sFTrainingRule.getSkillName());
        this.repaint();
    }

    private void acu() {
        int n2 = this.dAL.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        int n3 = this.dAM.getSelectedRow();
        if (n3 == -1) {
            return;
        }
        cmh cmh2 = new cmh((Frame)this.fx, true);
        cmh2.setLocationRelativeTo(this);
        Vector vector = (Vector)((DefaultTableModel)this.dAL.getModel()).getDataVector().get(n2);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n4 = hsj.bvK().getType(string);
        assert (n4 > 0);
        SFTrainingRule sFTrainingRule = lji.Lk(n4);
        assert (sFTrainingRule != null);
        kjq kjq2 = sFTrainingRule.Requirements[n3];
        int n5 = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove Requirement [" + kjq2 + "]?", "Remove Requirement", 0);
        if (n5 == 1) {
            return;
        }
        kjq[] kjqArray = sFTrainingRule.Requirements;
        ArrayList<kjq> arrayList = new ArrayList<kjq>(Arrays.asList(kjqArray));
        arrayList.remove(kjq2);
        sFTrainingRule.Requirements = arrayList.toArray(new kjq[arrayList.size()]);
        this.acp();
        this.ld(n2);
        this.fb(sFTrainingRule.getSkillName());
        this.repaint();
    }

    private void acv() {
        int n2 = this.dAL.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        int n3 = this.dAM.getSelectedRow();
        if (n3 == -1) {
            return;
        }
        cmh cmh2 = new cmh((Frame)this.fx, true);
        cmh2.setLocationRelativeTo(this);
        Vector vector = (Vector)((DefaultTableModel)this.dAL.getModel()).getDataVector().get(n2);
        assert (vector != null);
        String string = (String)vector.get(0);
        int n4 = hsj.bvK().getType(string);
        assert (n4 > 0);
        SFTrainingRule sFTrainingRule = lji.Lk(n4);
        assert (sFTrainingRule != null);
        kjq kjq2 = sFTrainingRule.Requirements[n3];
        cmh2.a(kjq2);
        cmh2.setVisible(true);
        kjq kjq3 = cmh2.ahd();
        if (kjq3 == null) {
            return;
        }
        if (kjq3 != kjq2) {
            sFTrainingRule.Requirements[n3] = kjq3;
        }
        this.acp();
        this.ld(n2);
        this.fb(sFTrainingRule.getSkillName());
        this.dAM.setRowSelectionInterval(n3, n3);
        this.repaint();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(cej cej2, ActionEvent actionEvent) {
        cej2.az(actionEvent);
    }

    static /* synthetic */ void b(cej cej2, ActionEvent actionEvent) {
        cej2.ay(actionEvent);
    }

    static /* synthetic */ void c(cej cej2, ActionEvent actionEvent) {
        cej2.ax(actionEvent);
    }

    static /* synthetic */ void d(cej cej2, ActionEvent actionEvent) {
        cej2.aC(actionEvent);
    }

    static /* synthetic */ void e(cej cej2, ActionEvent actionEvent) {
        cej2.aB(actionEvent);
    }

    static /* synthetic */ void f(cej cej2, ActionEvent actionEvent) {
        cej2.aA(actionEvent);
    }

    static /* synthetic */ void g(cej cej2, ActionEvent actionEvent) {
        cej2.p(actionEvent);
    }

    static /* synthetic */ void a(cej cej2, int n2) {
        cej2.ld(n2);
    }
}

