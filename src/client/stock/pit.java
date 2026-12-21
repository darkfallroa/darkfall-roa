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
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;

public class pit
extends JDialog {
    private JButton bzvg;
    private JList cagw;
    private JPanel bwcf;
    private JScrollPane hzy;
    private String[] btpq;
    boolean cagx = true;

    public pit(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.cagw = new JList();
        this.bzvg = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Add Skill");
        this.cagw.setModel(new piu(this));
        this.hzy.setViewportView(this.cagw);
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hzy, -1, 435, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hzy, -1, 399, Short.MAX_VALUE).addContainerGap()));
        this.bzvg.setText("Add Skill(s)");
        this.bzvg.addActionListener(new piv(this));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bzvg).addContainerGap(360, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bzvg).addContainerGap()));
        this.pack();
    }

    void afy(ActionEvent actionEvent) {
        this.tyy();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new piw());
    }

    private void tes() {
        if (this.cagx) {
            Map map2 = dho.iqq();
            SFTrainingRule[] sFTrainingRuleArray = map2.values().toArray(new SFTrainingRule[map2.size()]);
            this.cagw.setListData(sFTrainingRuleArray);
        }
    }

    private void tyy() {
        Object[] objectArray = this.cagw.getSelectedValues();
        if (objectArray == null || objectArray.length == 0) {
            JOptionPane.showMessageDialog(this, "No Skills Selected", "Error", 0);
            return;
        }
        this.btpq = new String[objectArray.length];
        for (int i = 0; i < objectArray.length; ++i) {
            SFTrainingRule sFTrainingRule = (SFTrainingRule)objectArray[i];
            this.btpq[i] = sFTrainingRule.getSkillName();
        }
        this.dispose();
    }

    public String[] tyz() {
        return this.btpq;
    }
}

