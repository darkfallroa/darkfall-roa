// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Frame;
import java.util.List;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;

public class bbl
extends JDialog {
    private static final Cursor bvg = new Cursor(0);
    private static final Cursor bvh = new Cursor(3);
    protected JScrollPane bvi;
    protected JButton bvj;
    protected JButton bvk;
    protected JPanel bvl;
    protected JPanel bvm;
    protected JButton bvn;
    protected JList bvo;
    protected JScrollPane bvp;
    protected JTextArea bvq;
    protected JPanel bvr;
    protected JTextField bvs;
    protected JComboBox bvt;
    protected JCheckBox bvu;
    protected JPanel bvv;
    private Vector bvw = new Vector();
    private frh fx;
    private efk bvx = new efk();

    private void hf() {
        this.bvr = new JPanel();
        this.bvi = new JScrollPane();
        this.bvq = new JTextArea();
        this.bvv = new JPanel();
        this.bvu = new JCheckBox();
        this.bvt = new JComboBox();
        this.bvs = new JTextField();
        this.bvl = new JPanel();
        this.bvk = new JButton();
        this.bvn = new JButton();
        this.bvj = new JButton();
        this.bvm = new JPanel();
        this.bvp = new JScrollPane();
        this.bvo = new JList();
        this.setResizable(true);
        this.setTitle("Quest Reporter");
        this.setName("Form");
        this.bvr.setName("RightPanel");
        this.bvi.setName("CentralScrollPane");
        this.bvq.setColumns(20);
        this.bvq.setRows(5);
        this.bvq.setName("ReportTextArea");
        this.bvi.setViewportView(this.bvq);
        GroupLayout groupLayout = new GroupLayout(this.bvr);
        this.bvr.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.bvi, -1, 395, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.bvi, -1, 380, Short.MAX_VALUE).addContainerGap()));
        this.bvv.setName("UpperPanel");
        this.bvu.setText("Show Warnings");
        this.bvu.setName("ShowWarningsCheckBox");
        this.bvt.setModel(new DefaultComboBoxModel<String>(new String[]{"Complex Quests", "Simple    Quests"}));
        this.bvt.setName("SelectQuestTypeComboBox");
        this.bvs.setText("");
        this.bvs.setName("SearchQuestNameTextField");
        GroupLayout groupLayout2 = new GroupLayout(this.bvv);
        this.bvv.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(20, 20, 20).addComponent(this.bvu).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bvt, -2, 110, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bvs, -2, 109, -2).addContainerGap(430, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bvu).addComponent(this.bvt, -2, -1, -2).addComponent(this.bvs, -2, -1, -2))));
        this.bvl.setName("DownPanel");
        this.bvk.setText("Close");
        this.bvk.setName("CloseButton");
        this.bvn.setText("Open Report File");
        this.bvn.setName("OpenReportFileButton");
        this.bvj.setText("Check Again");
        this.bvj.setName("CheckAgainButton");
        GroupLayout groupLayout3 = new GroupLayout(this.bvl);
        this.bvl.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bvj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 473, Short.MAX_VALUE).addComponent(this.bvn).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bvk).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bvk).addComponent(this.bvn)).addComponent(this.bvj, GroupLayout.Alignment.TRAILING)));
        this.bvm.setName("LeftPanel");
        this.bvp.setName("QuestListScrollPane");
        this.bvo.setSelectionMode(0);
        this.bvo.setName("QuestList");
        this.bvp.setViewportView(this.bvo);
        GroupLayout groupLayout4 = new GroupLayout(this.bvm);
        this.bvm.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.bvp, -1, 325, Short.MAX_VALUE).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.bvp, -1, 380, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout5.createSequentialGroup().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.bvv, -1, -1, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.bvl, -1, -1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.bvm, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bvr, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.bvv, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bvm, -1, -1, Short.MAX_VALUE).addComponent(this.bvr, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bvl, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    public bbl(JFrame jFrame, boolean bl2, frh frh2) {
        super((Frame)jFrame, bl2);
        this.fx = frh2;
        frh2.setCursor(bvh);
        this.hf();
        this.bvx.aBO();
        this.HR();
        frh2.setCursor(bvg);
    }

    private void HR() {
        this.bvq.setFont(new Font("Arial", 1, 12));
        this.bvq.setEditable(false);
        this.bvu.setSelected(true);
        this.bvu.addActionListener(new flt(this));
        this.bvk.addActionListener(new flu(this));
        this.bvn.addActionListener(new flr(this));
        this.bvo.addMouseListener(new fls(this));
        this.bvo.addKeyListener(new flf(this));
        this.bvt.addActionListener(new fle(this));
        this.bvj.addActionListener(new flc(this));
        this.bvs.addKeyListener(new flb(this));
        this.HS();
    }

    private void HS() {
        this.bvw.clear();
        List list = this.bvt.getSelectedIndex() == 0 ? this.bvx.aBP() : this.bvx.aBQ();
        for (adx adx2 : list) {
            if (!adx2.ul().isEmpty()) {
                if (!this.bvs.getText().trim().equals("") && !adx2.Name.toLowerCase().contains(this.bvs.getText().toLowerCase())) continue;
                this.bvw.add(adx2.Name);
                continue;
            }
            if (!this.bvu.isSelected() || !this.bvs.getText().trim().equals("") && !adx2.Name.toLowerCase().contains(this.bvs.getText().toLowerCase())) continue;
            this.bvw.add(adx2.Name);
        }
        this.bvo.setListData(this.bvw);
        this.bvo.revalidate();
    }

    private void HT() {
        int n2 = this.bvo.getSelectedIndex();
        if (n2 != -1) {
            this.bvq.setText("");
            String string = this.bvo.getSelectedValue().toString();
            adx adx2 = this.bvx.hT(string);
            assert (adx2 != null);
            if (!adx2.ul().isEmpty()) {
                this.bvq.append("Errors\n");
                for (String string2 : adx2.ul()) {
                    this.bvq.append("- [" + string2 + "]\n");
                }
            }
            if (this.bvu.isSelected() && !adx2.um().isEmpty()) {
                this.bvq.append("Warnings\n");
                for (String string2 : adx2.um()) {
                    this.bvq.append("- [" + string2 + "]\n");
                }
            }
        }
    }

    static /* synthetic */ void a(bbl bbl2) {
        bbl2.HS();
    }

    static /* synthetic */ efk b(bbl bbl2) {
        return bbl2.bvx;
    }

    static /* synthetic */ frh c(bbl bbl2) {
        return bbl2.fx;
    }

    static /* synthetic */ void d(bbl bbl2) {
        bbl2.HT();
    }

    static /* synthetic */ Cursor HU() {
        return bvh;
    }

    static /* synthetic */ Cursor HV() {
        return bvg;
    }
}

