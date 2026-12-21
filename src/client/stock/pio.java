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
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFGamelogicInfo;

public class pio
extends JDialog
implements otk {
    private JButton bojf;
    private JButton cagq;
    private JTextField cagr;
    private JButton bwcz;
    private JTextField cags;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private String SkillName;
    private float gpi;
    nvt bwdk;

    public pio(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.cags = new JTextField();
        this.cagq = new JButton();
        this.ick = new JLabel();
        this.cagr = new JTextField();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Training rule Editor");
        this.icj.setText("Skill:");
        this.cags.setToolTipText("If you know the name of the skill, you can write it here, or use the skill schooser instead");
        this.cagq.setText("Choose Skill..");
        this.cagq.addActionListener(new pip(this));
        this.ick.setText("Cost:");
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new piq(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new pir(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.icj).add((Component)this.ick)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.cagr).add((Component)this.cags, -1, 155, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.cagq)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0, 299, Short.MAX_VALUE).add((Component)this.bojf))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.cags, -2, -1, -2).add((Component)this.cagq)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.cagr, -2, -1, -2)).addPreferredGap(0, 41, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void afx(ActionEvent actionEvent) {
        this.tyu();
    }

    void aas(ActionEvent actionEvent) {
        this.tmr();
    }

    void aar(ActionEvent actionEvent) {
        this.tms();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new pis());
    }

    private void tyu() {
        otl otl2 = new otl((Frame)this.bwdk, true, this);
        otl2.setLocationRelativeTo(this);
        otl2.setVisible(true);
    }

    public void bst(String string) {
        if (!SFGamelogicInfo.sbz().aje(string)) {
            nhv.aav(5, this.getClass().getSimpleName(), "setResourceType() : Not a skill!");
            return;
        }
        this.cags.setText(string);
    }

    private void tmr() {
        this.SkillName = this.cags.getText();
        int n = SFGamelogicInfo.sbz().arm(this.SkillName);
        if (n < 0) {
            JOptionPane.showMessageDialog(this, "Skill '" + this.SkillName + "' is invalid!", "Error adding Rule", 0);
            return;
        }
        try {
            this.gpi = Float.parseFloat(this.cagr.getText());
        }
        catch (NumberFormatException numberFormatException) {
            JOptionPane.showMessageDialog(this, "Cost must be a valid Float value!", "Error adding Rule", 0);
            return;
        }
        this.dispose();
    }

    private void tms() {
        this.SkillName = null;
        this.dispose();
    }

    public String getSkillName() {
        return this.SkillName;
    }

    public float cbu() {
        return this.gpi;
    }

    @Override
    public void bwp(String string) {
        this.SkillName = string;
        this.cags.setText(this.SkillName);
        this.repaint();
    }

    public void abs(float f) {
        this.gpi = f;
        this.cagr.setText(Float.toString(this.gpi));
        this.repaint();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

