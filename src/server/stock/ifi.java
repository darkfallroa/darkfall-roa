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

public class ifi
extends JDialog {
    private JButton hSa;
    private JList iNW;
    private JPanel tV;
    private JScrollPane tZ;
    private String[] iNX;
    boolean iNY = true;

    public ifi(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.iNW = new JList();
        this.hSa = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Add Skill");
        this.iNW.setModel(new gdl(this));
        this.tZ.setViewportView(this.iNW);
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.tZ, -1, 435, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.tZ, -1, 399, Short.MAX_VALUE).addContainerGap()));
        this.hSa.setText("Add Skill(s)");
        this.hSa.addActionListener(new gdm(this));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.hSa).addContainerGap(360, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.hSa).addContainerGap()));
        this.pack();
    }

    private void cw(ActionEvent actionEvent) {
        this.afQ();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new gdo());
    }

    private void it() {
        if (this.iNY) {
            Map map2 = lji.cmF();
            SFTrainingRule[] sFTrainingRuleArray = map2.values().toArray(new SFTrainingRule[map2.size()]);
            this.iNW.setListData(sFTrainingRuleArray);
        }
    }

    private void afQ() {
        Object[] objectArray = this.iNW.getSelectedValues();
        if (objectArray == null || objectArray.length == 0) {
            JOptionPane.showMessageDialog(this, "No Skills Selected", "Error", 0);
            return;
        }
        this.iNX = new String[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            SFTrainingRule sFTrainingRule = (SFTrainingRule)objectArray[i2];
            this.iNX[i2] = sFTrainingRule.getSkillName();
        }
        this.dispose();
    }

    public String[] bCx() {
        return this.iNX;
    }

    static /* synthetic */ void a(ifi ifi2, ActionEvent actionEvent) {
        ifi2.cw(actionEvent);
    }
}

