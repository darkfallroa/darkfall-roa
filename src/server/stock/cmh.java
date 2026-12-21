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
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;

public class cmh
extends JDialog
implements hof {
    private JButton dMC;
    private JButton Ns;
    private JButton dMD;
    private JButton dME;
    private JTextField dxC;
    private JButton Nv;
    private JButton dMF;
    private JComboBox cHK;
    private JTextField dMG;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JList aJu;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JScrollPane tZ;
    private kjq dMH;
    private frh fx;

    public cmh(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.tW = new JPanel();
        this.ajJ = new JLabel();
        this.Nx = new JLabel();
        this.dxC = new JTextField();
        this.dMD = new JButton();
        this.dv = new JLabel();
        this.cHK = new JComboBox();
        this.dMG = new JTextField();
        this.tX = new JPanel();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.dMC = new JButton();
        this.dME = new JButton();
        this.dMF = new JButton();
        this.setDefaultCloseOperation(2);
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new lib(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new lhz(this));
        this.ajJ.setText("Value:");
        this.Nx.setText("Name:");
        this.dxC.setToolTipText("If you know the name of the typel, you can write it here, or use the skill schooser instead");
        this.dMD.setText("Choose..");
        this.dMD.addActionListener(new lhy(this));
        this.dv.setText("Type:");
        this.cHK.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.cHK.addActionListener(new lhx(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.ajJ).addPreferredGap(0).add((Component)this.dMG)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nx).addPreferredGap(0).add((Component)this.dxC)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dv).add(7, 7, 7).add((Component)this.cHK, -2, 129, -2))).addPreferredGap(0).add((Component)this.dMD).addContainerGap(87, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.cHK, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.dxC, -2, -1, -2).add((Component)this.dMD)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.dMG, -2, -1, -2)).addContainerGap(44, Short.MAX_VALUE)));
        this.tX.setBorder(BorderFactory.createTitledBorder("Composite Details"));
        this.tZ.setViewportView(this.aJu);
        this.dMC.setText("Add");
        this.dMC.setEnabled(false);
        this.dMC.addActionListener(new lhv(this));
        this.dME.setText("Edit");
        this.dME.setEnabled(false);
        this.dME.addActionListener(new lim(this));
        this.dMF.setText("Remove");
        this.dMF.setEnabled(false);
        this.dMF.addActionListener(new lik(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.dMC).addPreferredGap(0).add((Component)this.dME).addPreferredGap(0).add((Component)this.dMF)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(10, 10, 10).add((Component)this.tZ, -1, 308, Short.MAX_VALUE))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.tZ, -1, 150, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.dMC).add((Component)this.dME).add((Component)this.dMF))));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.Nv).addPreferredGap(0, 214, Short.MAX_VALUE).add((Component)this.Ns).addContainerGap()).add(2, (Component)this.tW, -1, -1, Short.MAX_VALUE).add((Component)this.tX, -1, -1, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.tW, -2, -1, -2).addPreferredGap(0).add((Component)this.tX, -2, -1, -2).addPreferredGap(0, 20, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns)).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void aY(ActionEvent actionEvent) {
    }

    private void aZ(ActionEvent actionEvent) {
    }

    private void ba(ActionEvent actionEvent) {
    }

    private void bb(ActionEvent actionEvent) {
        this.ahc();
    }

    private void bc(ActionEvent actionEvent) {
        this.mS();
    }

    private void d(ActionEvent actionEvent) {
        this.mU();
    }

    private void c(ActionEvent actionEvent) {
        this.mT();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new lii());
    }

    private void it() {
        this.ahe();
    }

    private void mS() {
        if (this.dMH != null && this.dMH instanceof SFRequirementForSkill) {
            boe boe2 = new boe((Frame)this.fx, true, this);
            boe2.setLocationRelativeTo(this);
            boe2.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Choose only implemented for Skill Requirements.");
        }
    }

    private void mT() {
        String string = this.dxC.getText();
        if (this.dMH instanceof SFRequirementForSkill) {
            SFRequirementForSkill sFRequirementForSkill = (SFRequirementForSkill)this.dMH;
            int n2 = hsj.bvK().getType(string);
            if (n2 <= 0) {
                JOptionPane.showMessageDialog(this, "Skill '" + string + "' is invalid!", "Error adding Requirement", 0);
                return;
            }
            if (n2 != sFRequirementForSkill.SkillType) {
                sFRequirementForSkill.SkillType = n2;
            }
            try {
                sFRequirementForSkill.SkillLevel = Float.parseFloat(this.dMG.getText());
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showMessageDialog(this, "Must be a valid Float value!", "Error adding Requirement", 0);
                return;
            }
        } else if (this.dMH instanceof SFRequirementForAttribute) {
            SFRequirementForAttribute sFRequirementForAttribute = (SFRequirementForAttribute)this.dMH;
            int n3 = nc.ai(string);
            if (n3 <= 0) {
                JOptionPane.showMessageDialog(this, "Attribute '" + string + "' is invalid!", "Error adding Requirement", 0);
                return;
            }
            if (n3 != sFRequirementForAttribute.AttributeType) {
                sFRequirementForAttribute.AttributeType = n3;
            }
            try {
                sFRequirementForAttribute.AttributeValue = Float.parseFloat(this.dMG.getText());
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showMessageDialog(this, "Must be a valid Float value!", "Error adding Requirement", 0);
                return;
            }
        } else if (this.dMH instanceof SFRequirementComposite) {
            JOptionPane.showMessageDialog(this, "Composite Requirements not supported!", "Error adding Requirement", 0);
            return;
        }
        this.dispose();
    }

    private void ahc() {
        String string = (String)this.cHK.getSelectedItem();
        if (string == null) {
            return;
        }
        if (string.equals("Skill") && !(this.dMH instanceof SFRequirementForSkill)) {
            this.dMH = new SFRequirementForSkill();
        }
        if (string.equals("Attribute") && !(this.dMH instanceof SFRequirementForAttribute)) {
            this.dMH = new SFRequirementForAttribute();
        }
        if (string.equals("Composite") && !(this.dMH instanceof SFRequirementComposite)) {
            this.dMH = new SFRequirementComposite();
            ((SFRequirementComposite)this.dMH).Requirements = new kjq[0];
        }
        this.ahe();
    }

    private void mU() {
        this.dMH = null;
        this.dispose();
    }

    public kjq ahd() {
        return this.dMH;
    }

    public void a(kjq kjq2) {
        this.dMH = kjq2;
        this.ahe();
    }

    private void ahe() {
        this.cHK.setModel(new DefaultComboBoxModel<String>(SFTrainingRule.Types));
        if (this.dMH != null) {
            if (this.dMH instanceof SFRequirementForSkill) {
                this.cHK.setSelectedItem("Skill");
                this.dxC.setText(((SFRequirementForSkill)this.dMH).getSkillName());
                this.dMG.setText(Float.toString(((SFRequirementForSkill)this.dMH).SkillLevel));
                this.dMG.setEnabled(true);
                this.aJu.setListData(new Object[0]);
            }
            if (this.dMH instanceof SFRequirementForAttribute) {
                this.cHK.setSelectedItem("Attribute");
                this.dxC.setText(((SFRequirementForAttribute)this.dMH).getAttributeName());
                this.dMG.setText(Float.toString(((SFRequirementForAttribute)this.dMH).AttributeValue));
                this.dMG.setEnabled(true);
                this.aJu.setListData(new Object[0]);
            }
            if (this.dMH instanceof SFRequirementComposite) {
                SFRequirementComposite sFRequirementComposite = (SFRequirementComposite)this.dMH;
                this.cHK.setSelectedItem("Composite");
                this.dxC.setText("Check Composite Details");
                this.dMG.setEnabled(false);
                kjq[] kjqArray = sFRequirementComposite.Requirements;
                assert (kjqArray != null);
                this.aJu.setListData(kjqArray);
            }
        } else {
            this.dMH = new SFRequirementForSkill();
        }
    }

    @Override
    public void aU(String string) {
        if (this.dMH == null) {
            return;
        }
        if (this.dMH instanceof SFRequirementForSkill) {
            this.dxC.setText(string);
        }
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(cmh cmh2, ActionEvent actionEvent) {
        cmh2.c(actionEvent);
    }

    static /* synthetic */ void b(cmh cmh2, ActionEvent actionEvent) {
        cmh2.d(actionEvent);
    }

    static /* synthetic */ void c(cmh cmh2, ActionEvent actionEvent) {
        cmh2.bc(actionEvent);
    }

    static /* synthetic */ void d(cmh cmh2, ActionEvent actionEvent) {
        cmh2.bb(actionEvent);
    }

    static /* synthetic */ void e(cmh cmh2, ActionEvent actionEvent) {
        cmh2.aZ(actionEvent);
    }

    static /* synthetic */ void f(cmh cmh2, ActionEvent actionEvent) {
        cmh2.ba(actionEvent);
    }

    static /* synthetic */ void g(cmh cmh2, ActionEvent actionEvent) {
        cmh2.aY(actionEvent);
    }
}

