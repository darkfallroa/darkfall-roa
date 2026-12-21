// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.util.SFGamelogicInfo;

public class pif
extends JDialog
implements otk {
    private JButton cage;
    private JButton bojf;
    private JButton bwrc;
    private JButton cagf;
    private JTextField bwre;
    private JButton bwcz;
    private JButton cagg;
    private JComboBox bwrf;
    private JTextField bwjc;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JList bwhn;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JScrollPane hzy;
    private del cagh;
    private nvt bwdk;

    public pif(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.bwcg = new JPanel();
        this.bwce = new JLabel();
        this.ick = new JLabel();
        this.bwre = new JTextField();
        this.bwrc = new JButton();
        this.icj = new JLabel();
        this.bwrf = new JComboBox();
        this.bwjc = new JTextField();
        this.bwih = new JPanel();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.cage = new JButton();
        this.cagf = new JButton();
        this.cagg = new JButton();
        this.setDefaultCloseOperation(2);
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new pig(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new pih(this));
        this.bwce.setText("Value:");
        this.ick.setText("Name:");
        this.bwre.setToolTipText("If you know the name of the typel, you can write it here, or use the skill schooser instead");
        this.bwrc.setText("Choose..");
        this.bwrc.addActionListener(new pii(this));
        this.icj.setText("Type:");
        this.bwrf.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.bwrf.addActionListener(new pij(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwce).addPreferredGap(0).add((Component)this.bwjc)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.ick).addPreferredGap(0).add((Component)this.bwre)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.icj).add(7, 7, 7).add((Component)this.bwrf, -2, 129, -2))).addPreferredGap(0).add((Component)this.bwrc).addContainerGap(87, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bwrf, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.bwre, -2, -1, -2).add((Component)this.bwrc)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwce).add((Component)this.bwjc, -2, -1, -2)).addContainerGap(44, Short.MAX_VALUE)));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Composite Details"));
        this.hzy.setViewportView(this.bwhn);
        this.cage.setText("Add");
        this.cage.setEnabled(false);
        this.cage.addActionListener(new pik(this));
        this.cagf.setText("Edit");
        this.cagf.setEnabled(false);
        this.cagf.addActionListener(new pil(this));
        this.cagg.setText("Remove");
        this.cagg.setEnabled(false);
        this.cagg.addActionListener(new pim(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.cage).addPreferredGap(0).add((Component)this.cagf).addPreferredGap(0).add((Component)this.cagg)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(10, 10, 10).add((Component)this.hzy, -1, 308, Short.MAX_VALUE))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.hzy, -1, 150, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.cage).add((Component)this.cagf).add((Component)this.cagg))));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bwcz).addPreferredGap(0, 214, Short.MAX_VALUE).add((Component)this.bojf).addContainerGap()).add(2, (Component)this.bwcg, -1, -1, Short.MAX_VALUE).add((Component)this.bwih, -1, -1, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bwcg, -2, -1, -2).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2).addPreferredGap(0, 20, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aft(ActionEvent actionEvent) {
    }

    void afu(ActionEvent actionEvent) {
    }

    void afv(ActionEvent actionEvent) {
    }

    void afw(ActionEvent actionEvent) {
        this.tyv();
    }

    void abb(ActionEvent actionEvent) {
        this.tyu();
    }

    void aar(ActionEvent actionEvent) {
        this.tms();
    }

    void aas(ActionEvent actionEvent) {
        this.tmr();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new pin());
    }

    private void tes() {
        this.tyx();
    }

    private void tyu() {
        if (this.cagh != null && this.cagh instanceof SFRequirementForSkill) {
            otl otl2 = new otl((Frame)this.bwdk, true, this);
            otl2.setLocationRelativeTo(this);
            otl2.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Choose only implemented for Skill Requirements.");
        }
    }

    private void tmr() {
        String string = this.bwre.getText();
        if (this.cagh instanceof SFRequirementForSkill) {
            SFRequirementForSkill sFRequirementForSkill = (SFRequirementForSkill)this.cagh;
            int n = SFGamelogicInfo.sbz().arm(string);
            if (n <= 0) {
                JOptionPane.showMessageDialog(this, "Skill '" + string + "' is invalid!", "Error adding Requirement", 0);
                return;
            }
            if (n != sFRequirementForSkill.SkillType) {
                sFRequirementForSkill.SkillType = n;
            }
            try {
                sFRequirementForSkill.SkillLevel = Float.parseFloat(this.bwjc.getText());
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showMessageDialog(this, "Must be a valid Float value!", "Error adding Requirement", 0);
                return;
            }
        } else if (this.cagh instanceof SFRequirementForAttribute) {
            SFRequirementForAttribute sFRequirementForAttribute = (SFRequirementForAttribute)this.cagh;
            int n = SFAttributeTypes.ace(string);
            if (n <= 0) {
                JOptionPane.showMessageDialog(this, "Attribute '" + string + "' is invalid!", "Error adding Requirement", 0);
                return;
            }
            if (n != sFRequirementForAttribute.AttributeType) {
                sFRequirementForAttribute.AttributeType = n;
            }
            try {
                sFRequirementForAttribute.AttributeValue = Float.parseFloat(this.bwjc.getText());
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showMessageDialog(this, "Must be a valid Float value!", "Error adding Requirement", 0);
                return;
            }
        } else if (this.cagh instanceof SFRequirementComposite) {
            JOptionPane.showMessageDialog(this, "Composite Requirements not supported!", "Error adding Requirement", 0);
            return;
        }
        this.dispose();
    }

    private void tyv() {
        String string = (String)this.bwrf.getSelectedItem();
        if (string == null) {
            return;
        }
        if (string.equals("Skill") && !(this.cagh instanceof SFRequirementForSkill)) {
            this.cagh = new SFRequirementForSkill();
        }
        if (string.equals("Attribute") && !(this.cagh instanceof SFRequirementForAttribute)) {
            this.cagh = new SFRequirementForAttribute();
        }
        if (string.equals("Composite") && !(this.cagh instanceof SFRequirementComposite)) {
            this.cagh = new SFRequirementComposite();
            ((SFRequirementComposite)this.cagh).Requirements = new del[0];
        }
        this.tyx();
    }

    private void tms() {
        this.cagh = null;
        this.dispose();
    }

    public del tyw() {
        return this.cagh;
    }

    public void aac(del del2) {
        this.cagh = del2;
        this.tyx();
    }

    private void tyx() {
        this.bwrf.setModel(new DefaultComboBoxModel<String>(SFTrainingRule.Types));
        if (this.cagh != null) {
            if (this.cagh instanceof SFRequirementForSkill) {
                this.bwrf.setSelectedItem("Skill");
                this.bwre.setText(((SFRequirementForSkill)this.cagh).getSkillName());
                this.bwjc.setText(Float.toString(((SFRequirementForSkill)this.cagh).SkillLevel));
                this.bwjc.setEnabled(true);
                this.bwhn.setListData(new Object[0]);
            }
            if (this.cagh instanceof SFRequirementForAttribute) {
                this.bwrf.setSelectedItem("Attribute");
                this.bwre.setText(((SFRequirementForAttribute)this.cagh).getAttributeName());
                this.bwjc.setText(Float.toString(((SFRequirementForAttribute)this.cagh).AttributeValue));
                this.bwjc.setEnabled(true);
                this.bwhn.setListData(new Object[0]);
            }
            if (this.cagh instanceof SFRequirementComposite) {
                SFRequirementComposite sFRequirementComposite = (SFRequirementComposite)this.cagh;
                this.bwrf.setSelectedItem("Composite");
                this.bwre.setText("Check Composite Details");
                this.bwjc.setEnabled(false);
                del[] delArray = sFRequirementComposite.Requirements;
                assert (delArray != null);
                this.bwhn.setListData(delArray);
            }
        } else {
            this.cagh = new SFRequirementForSkill();
        }
    }

    @Override
    public void bwp(String string) {
        if (this.cagh == null) {
            return;
        }
        if (this.cagh instanceof SFRequirementForSkill) {
            this.bwre.setText(string);
        }
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

