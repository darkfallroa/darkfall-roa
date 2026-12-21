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

public class ry
extends JDialog
implements hof {
    private JButton Ns;
    private JButton Nt;
    private JTextField Nu;
    private JButton Nv;
    private JTextField Nw;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private String SkillName;
    private float oM;
    frh fx;

    public ry(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.Nw = new JTextField();
        this.Nt = new JButton();
        this.Nx = new JLabel();
        this.Nu = new JTextField();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Training rule Editor");
        this.dv.setText("Skill:");
        this.Nw.setToolTipText("If you know the name of the skill, you can write it here, or use the skill schooser instead");
        this.Nt.setText("Choose Skill..");
        this.Nt.addActionListener(new jkr(this));
        this.Nx.setText("Cost:");
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new jks(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new jky(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dv).add((Component)this.Nx)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.Nu).add((Component)this.Nw, -1, 155, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.Nt)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0, 299, Short.MAX_VALUE).add((Component)this.Ns))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.Nw, -2, -1, -2).add((Component)this.Nt)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.Nu, -2, -1, -2)).addPreferredGap(0, 41, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void b(ActionEvent actionEvent) {
        this.mS();
    }

    private void c(ActionEvent actionEvent) {
        this.mT();
    }

    private void d(ActionEvent actionEvent) {
        this.mU();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new jkz());
    }

    private void mS() {
        boe boe2 = new boe((Frame)this.fx, true, this);
        boe2.setLocationRelativeTo(this);
        boe2.setVisible(true);
    }

    public void aT(String string) {
        if (!hsj.bvK().contains(string)) {
            dkh.c(5, this.getClass().getSimpleName(), "setResourceType() : Not a skill!");
            return;
        }
        this.Nw.setText(string);
    }

    private void mT() {
        this.SkillName = this.Nw.getText();
        int n2 = hsj.bvK().getType(this.SkillName);
        if (n2 < 0) {
            JOptionPane.showMessageDialog(this, "Skill '" + this.SkillName + "' is invalid!", "Error adding Rule", 0);
            return;
        }
        try {
            this.oM = Float.parseFloat(this.Nu.getText());
        }
        catch (NumberFormatException numberFormatException) {
            JOptionPane.showMessageDialog(this, "Cost must be a valid Float value!", "Error adding Rule", 0);
            return;
        }
        this.dispose();
    }

    private void mU() {
        this.SkillName = null;
        this.dispose();
    }

    public String getSkillName() {
        return this.SkillName;
    }

    public float mV() {
        return this.oM;
    }

    @Override
    public void aU(String string) {
        this.SkillName = string;
        this.Nw.setText(this.SkillName);
        this.repaint();
    }

    public void al(float f2) {
        this.oM = f2;
        this.Nu.setText(Float.toString(this.oM));
        this.repaint();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(ry ry2, ActionEvent actionEvent) {
        ry2.b(actionEvent);
    }

    static /* synthetic */ void b(ry ry2, ActionEvent actionEvent) {
        ry2.c(actionEvent);
    }

    static /* synthetic */ void c(ry ry2, ActionEvent actionEvent) {
        ry2.d(actionEvent);
    }
}

