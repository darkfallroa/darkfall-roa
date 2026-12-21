// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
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
import javax.swing.event.ListSelectionEvent;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class hjg
extends JDialog {
    private JButton bvk;
    private JButton ilW;
    private JButton dxB;
    private JButton dKi;
    private JTextField cHJ;
    private JComboBox cAy;
    private JLabel Nx;
    private JLabel ajJ;
    private JList aJu;
    private JPanel tV;
    private JScrollPane tZ;
    private static final String ilX = "All Quests";
    private List ilY = null;
    private frh fx;
    private SFQuestDefinition ilZ;
    private ldv dMi;
    private clw ima = null;

    public hjg(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.cHJ = new JTextField();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.dKi = new JButton();
        this.ilW = new JButton();
        this.bvk = new JButton();
        this.cAy = new JComboBox();
        this.Nx = new JLabel();
        this.dxB = new JButton();
        this.ajJ = new JLabel();
        this.setDefaultCloseOperation(2);
        this.setTitle("New / Edit / Delete Quests");
        this.aJu.addListSelectionListener(new hyf(this));
        this.aJu.addMouseListener(new hyg(this));
        this.tZ.setViewportView(this.aJu);
        this.dKi.setText("New");
        this.dKi.addActionListener(new hyh(this));
        this.ilW.setText("Delete");
        this.ilW.addActionListener(new hyi(this));
        this.bvk.setText("close");
        this.bvk.addActionListener(new hxz(this));
        this.cAy.setModel(new DefaultComboBoxModel<String>(new String[]{ilX, "Complex Quests", "Create Object Quests", "Delivery Quests", "Gather Quests", "Kill Quests", "Talk Quests", "Use Skill On Object Quests"}));
        this.cAy.addActionListener(new hyb(this));
        this.Nx.setText("Type :");
        this.dxB.setText("Edit");
        this.dxB.addActionListener(new hyc(this));
        this.ajJ.setText("Name :");
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.tZ, -1, 577, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.Nx).add((Component)this.ajJ)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.cAy, 0, 350, Short.MAX_VALUE).add((Component)this.cHJ, -1, 350, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.dKi).addPreferredGap(0).add((Component)this.ilW).add(4, 4, 4).add((GroupLayout.Group)groupLayout.createParallelGroup(2, false).add(1, (Component)this.bvk, -1, -1, Short.MAX_VALUE).add(1, (Component)this.dxB, -1, -1, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.tZ, -1, 322, Short.MAX_VALUE).add(6, 6, 6).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cAy, -2, -1, -2).add((Component)this.Nx).add((Component)this.dxB).add((Component)this.dKi).add((Component)this.ilW)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cHJ, -2, -1, -2).add((Component)this.bvk)).add((Component)this.ajJ)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void n(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2 && mouseEvent.getButton() == 1) {
            this.aTI();
        }
    }

    private void aw(ActionEvent actionEvent) {
        this.aTI();
    }

    private void P(ActionEvent actionEvent) {
        if (this.cAy.getSelectedItem() == null) {
            return;
        }
        this.lL((String)this.cAy.getSelectedItem());
    }

    private void a(ListSelectionEvent listSelectionEvent) {
        dkh.c(0, this.getClass().getSimpleName(), "listValueChanged() : Changed!");
        this.ilZ = (SFQuestDefinition)this.aJu.getSelectedValue();
    }

    private void aV(ActionEvent actionEvent) {
        this.dispose();
    }

    private void cq(ActionEvent actionEvent) {
        this.bqX();
    }

    private void aW(ActionEvent actionEvent) {
        this.agu();
    }

    private void lK(String string) {
        this.ilY = this.dMi.MT();
        Collections.sort(this.ilY);
        String string2 = (String)this.cAy.getSelectedItem();
        boolean bl2 = !string2.equals(ilX);
        Iterator iterator = this.ilY.iterator();
        while (iterator.hasNext()) {
            boolean bl3;
            SFQuestDefinition sFQuestDefinition = (SFQuestDefinition)iterator.next();
            boolean bl4 = bl3 = bl2 ? sFQuestDefinition.Type.name().equals(string2) : true;
            if (sFQuestDefinition.Filename.toLowerCase().contains(string.toLowerCase()) && bl3) continue;
            iterator.remove();
        }
        this.aJu.setListData(this.ilY.toArray());
    }

    private void it() {
        this.dMi = new ldv();
        boolean bl2 = this.dMi.cjN();
        if (!bl2) {
            JOptionPane.showMessageDialog(this.fx, "Error Connecting to Database! Check Log!", "Database Error", 0);
            return;
        }
        SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray = SFQuestDefinition$QuestTypes.values();
        String[] stringArray = new String[sFQuestDefinition$QuestTypesArray.length + 1];
        stringArray[0] = ilX;
        for (int i2 = 1; i2 < stringArray.length; ++i2) {
            stringArray[i2] = sFQuestDefinition$QuestTypesArray[i2 - 1].name();
        }
        this.cAy.setModel(new DefaultComboBoxModel<String>(stringArray));
        this.lL(ilX);
        this.cHJ.addKeyListener(new hye(this));
    }

    private void agu() {
        Object[] objectArray = new String[]{"Complex Quest", "Sub-Quest"};
        Object object = JOptionPane.showInputDialog(this, "Choose Quest type:", "New Quest", -1, null, objectArray, objectArray[0]);
        if (object == null) {
            return;
        }
        SFQuestDefinition sFQuestDefinition = null;
        if (object == objectArray[0]) {
            sFQuestDefinition = new SFComplexQuestDefinitionNew();
            sFQuestDefinition.Type = SFQuestDefinition$QuestTypes.COMPLEX_QUEST;
        } else {
            sFQuestDefinition = new SFSimpleQuestDefinitionNew();
            sFQuestDefinition.Type = SFQuestDefinition$QuestTypes.KILL_QUEST;
        }
        this.ilZ = sFQuestDefinition;
        this.aTI();
    }

    private void aTI() {
        if (this.ilZ == null) {
            JOptionPane.showMessageDialog(this, "Selected Quest is NULL!!!");
            return;
        }
        if (this.ima == null) {
            this.ima = new clw(this.ilZ, this.dMi);
            this.ima.a(this.fx);
            this.ima.a(this);
            this.fx.aVC().add(this.ima);
            this.ima.setVisible(true);
            this.setVisible(false);
        } else {
            this.ima.a(this.ilZ);
        }
    }

    private void bqX() {
        if (this.ilZ == null) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete [" + this.ilZ.Type.name() + "] with name [" + this.ilZ.Name + "] ?", "Delete Quest", 0, 3);
        if (n2 != 0) {
            return;
        }
        int n3 = this.dMi.IU(this.ilZ.ID);
        if (n3 < 0) {
            JOptionPane.showMessageDialog(this, "Database Error!", "Delete Quest", 0);
            return;
        }
        JOptionPane.showMessageDialog(this, "[" + this.ilZ.Type.name() + "] with name [" + this.ilZ.Name + "] has been deleted.", "Delete Quest", 1);
        this.lL(ilX);
    }

    private void lL(String string) {
        this.cHJ.setText("");
        this.ilY = this.dMi.MT();
        Collections.sort(this.ilY);
        if (!string.equals(ilX)) {
            Iterator iterator = this.ilY.iterator();
            while (iterator.hasNext()) {
                SFQuestDefinition sFQuestDefinition = (SFQuestDefinition)iterator.next();
                if (sFQuestDefinition.Type.name().equals(string)) continue;
                iterator.remove();
            }
        }
        this.aJu.setListData(this.ilY.toArray());
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(hjg hjg2, ListSelectionEvent listSelectionEvent) {
        hjg2.a(listSelectionEvent);
    }

    static /* synthetic */ void a(hjg hjg2, MouseEvent mouseEvent) {
        hjg2.n(mouseEvent);
    }

    static /* synthetic */ void a(hjg hjg2, ActionEvent actionEvent) {
        hjg2.aW(actionEvent);
    }

    static /* synthetic */ void b(hjg hjg2, ActionEvent actionEvent) {
        hjg2.cq(actionEvent);
    }

    static /* synthetic */ void c(hjg hjg2, ActionEvent actionEvent) {
        hjg2.aV(actionEvent);
    }

    static /* synthetic */ void d(hjg hjg2, ActionEvent actionEvent) {
        hjg2.P(actionEvent);
    }

    static /* synthetic */ void e(hjg hjg2, ActionEvent actionEvent) {
        hjg2.aw(actionEvent);
    }

    static /* synthetic */ JTextField b(hjg hjg2) {
        return hjg2.cHJ;
    }

    static /* synthetic */ void a(hjg hjg2, String string) {
        hjg2.lK(string);
    }
}

