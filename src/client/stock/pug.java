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

public class pug
extends JDialog {
    private JButton byxm;
    private JButton cbnr;
    private JButton bxew;
    private JButton cbgu;
    JTextField cabg;
    private JComboBox bwip;
    private JLabel ick;
    private JLabel bwce;
    private JList bwhn;
    private JPanel bwcf;
    private JScrollPane hzy;
    private static final String cbns = "All Quests";
    private List cbnt = null;
    private nvt bwdk;
    private SFQuestDefinition cbnu;
    private psa cbee;
    private psb cbnv = null;

    public pug(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.cabg = new JTextField();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.cbgu = new JButton();
        this.cbnr = new JButton();
        this.byxm = new JButton();
        this.bwip = new JComboBox();
        this.ick = new JLabel();
        this.bxew = new JButton();
        this.bwce = new JLabel();
        this.setDefaultCloseOperation(2);
        this.setTitle("New / Edit / Delete Quests");
        this.bwhn.addListSelectionListener(new puh(this));
        this.bwhn.addMouseListener(new pui(this));
        this.hzy.setViewportView(this.bwhn);
        this.cbgu.setText("New");
        this.cbgu.addActionListener(new puj(this));
        this.cbnr.setText("Delete");
        this.cbnr.addActionListener(new puk(this));
        this.byxm.setText("close");
        this.byxm.addActionListener(new pul(this));
        this.bwip.setModel(new DefaultComboBoxModel<String>(new String[]{cbns, "Complex Quests", "Create Object Quests", "Delivery Quests", "Gather Quests", "Kill Quests", "Talk Quests", "Use Skill On Object Quests"}));
        this.bwip.addActionListener(new pum(this));
        this.ick.setText("Type :");
        this.bxew.setText("Edit");
        this.bxew.addActionListener(new pun(this));
        this.bwce.setText("Name :");
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.hzy, -1, 577, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.ick).add((Component)this.bwce)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bwip, 0, 350, Short.MAX_VALUE).add((Component)this.cabg, -1, 350, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.cbgu).addPreferredGap(0).add((Component)this.cbnr).add(4, 4, 4).add((GroupLayout.Group)groupLayout.createParallelGroup(2, false).add(1, (Component)this.byxm, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bxew, -1, -1, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hzy, -1, 322, Short.MAX_VALUE).add(6, 6, 6).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwip, -2, -1, -2).add((Component)this.ick).add((Component)this.bxew).add((Component)this.cbgu).add((Component)this.cbnr)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cabg, -2, -1, -2).add((Component)this.byxm)).add((Component)this.bwce)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aav(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2 && mouseEvent.getButton() == 1) {
            this.szw();
        }
    }

    void aci(ActionEvent actionEvent) {
        this.szw();
    }

    void aap(ActionEvent actionEvent) {
        if (this.bwip.getSelectedItem() == null) {
            return;
        }
        this.bxv((String)this.bwip.getSelectedItem());
    }

    void aaa(ListSelectionEvent listSelectionEvent) {
        nhv.aav(0, this.getClass().getSimpleName(), "listValueChanged() : Changed!");
        this.cbnu = (SFQuestDefinition)this.bwhn.getSelectedValue();
    }

    void aem(ActionEvent actionEvent) {
        this.dispose();
    }

    void ahq(ActionEvent actionEvent) {
        this.ueo();
    }

    void aho(ActionEvent actionEvent) {
        this.ude();
    }

    void bxu(String string) {
        this.cbnt = this.cbee.qnr();
        Collections.sort(this.cbnt);
        String string2 = (String)this.bwip.getSelectedItem();
        boolean bl = !string2.equals(cbns);
        Iterator iterator = this.cbnt.iterator();
        while (iterator.hasNext()) {
            boolean bl2;
            SFQuestDefinition sFQuestDefinition = (SFQuestDefinition)iterator.next();
            boolean bl3 = bl2 = bl ? sFQuestDefinition.Type.name().equals(string2) : true;
            if (sFQuestDefinition.Filename.toLowerCase().contains(string.toLowerCase()) && bl2) continue;
            iterator.remove();
        }
        this.bwhn.setListData(this.cbnt.toArray());
    }

    private void tes() {
        this.cbee = new psa();
        boolean bl = this.cbee.ruf();
        if (!bl) {
            JOptionPane.showMessageDialog(this.bwdk, "Error Connecting to Database! Check Log!", "Database Error", 0);
            return;
        }
        SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray = SFQuestDefinition$QuestTypes.values();
        String[] stringArray = new String[sFQuestDefinition$QuestTypesArray.length + 1];
        stringArray[0] = cbns;
        for (int i = 1; i < stringArray.length; ++i) {
            stringArray[i] = sFQuestDefinition$QuestTypesArray[i - 1].name();
        }
        this.bwip.setModel(new DefaultComboBoxModel<String>(stringArray));
        this.bxv(cbns);
        this.cabg.addKeyListener(new puo(this));
    }

    private void ude() {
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
        this.cbnu = sFQuestDefinition;
        this.szw();
    }

    private void szw() {
        if (this.cbnu == null) {
            JOptionPane.showMessageDialog(this, "Selected Quest is NULL!!!");
            return;
        }
        if (this.cbnv == null) {
            this.cbnv = new psb(this.cbnu, this.cbee);
            this.cbnv.aaa(this.bwdk);
            this.cbnv.aaa(this);
            this.bwdk.tdt().add(this.cbnv);
            this.cbnv.setVisible(true);
            this.setVisible(false);
        } else {
            this.cbnv.aad(this.cbnu);
        }
    }

    private void ueo() {
        if (this.cbnu == null) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete [" + this.cbnu.Type.name() + "] with name [" + this.cbnu.Name + "] ?", "Delete Quest", 0, 3);
        if (n != 0) {
            return;
        }
        int n2 = this.cbee.edy(this.cbnu.ID);
        if (n2 < 0) {
            JOptionPane.showMessageDialog(this, "Database Error!", "Delete Quest", 0);
            return;
        }
        JOptionPane.showMessageDialog(this, "[" + this.cbnu.Type.name() + "] with name [" + this.cbnu.Name + "] has been deleted.", "Delete Quest", 1);
        this.bxv(cbns);
    }

    private void bxv(String string) {
        this.cabg.setText("");
        this.cbnt = this.cbee.qnr();
        Collections.sort(this.cbnt);
        if (!string.equals(cbns)) {
            Iterator iterator = this.cbnt.iterator();
            while (iterator.hasNext()) {
                SFQuestDefinition sFQuestDefinition = (SFQuestDefinition)iterator.next();
                if (sFQuestDefinition.Type.name().equals(string)) continue;
                iterator.remove();
            }
        }
        this.bwhn.setListData(this.cbnt.toArray());
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

