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

public class prr
extends JDialog {
    static final Cursor cbel = new Cursor(0);
    static final Cursor cbem = new Cursor(3);
    protected JScrollPane cben;
    protected JButton cbeo;
    protected JButton byxm;
    protected JPanel cbep;
    protected JPanel cbeq;
    protected JButton cber;
    protected JList cbes;
    protected JScrollPane cbet;
    protected JTextArea cbeu;
    protected JPanel bztk;
    protected JTextField cbev;
    protected JComboBox cbew;
    protected JCheckBox cbex;
    protected JPanel cbey;
    private Vector cbez = new Vector();
    nvt bwdk;
    pro cbfa = new pro();

    private void cpz() {
        this.bztk = new JPanel();
        this.cben = new JScrollPane();
        this.cbeu = new JTextArea();
        this.cbey = new JPanel();
        this.cbex = new JCheckBox();
        this.cbew = new JComboBox();
        this.cbev = new JTextField();
        this.cbep = new JPanel();
        this.byxm = new JButton();
        this.cber = new JButton();
        this.cbeo = new JButton();
        this.cbeq = new JPanel();
        this.cbet = new JScrollPane();
        this.cbes = new JList();
        this.setResizable(true);
        this.setTitle("Quest Reporter");
        this.setName("Form");
        this.bztk.setName("RightPanel");
        this.cben.setName("CentralScrollPane");
        this.cbeu.setColumns(20);
        this.cbeu.setRows(5);
        this.cbeu.setName("ReportTextArea");
        this.cben.setViewportView(this.cbeu);
        GroupLayout groupLayout = new GroupLayout(this.bztk);
        this.bztk.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.cben, -1, 395, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.cben, -1, 380, Short.MAX_VALUE).addContainerGap()));
        this.cbey.setName("UpperPanel");
        this.cbex.setText("Show Warnings");
        this.cbex.setName("ShowWarningsCheckBox");
        this.cbew.setModel(new DefaultComboBoxModel<String>(new String[]{"Complex Quests", "Simple    Quests"}));
        this.cbew.setName("SelectQuestTypeComboBox");
        this.cbev.setText("");
        this.cbev.setName("SearchQuestNameTextField");
        GroupLayout groupLayout2 = new GroupLayout(this.cbey);
        this.cbey.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(20, 20, 20).addComponent(this.cbex).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cbew, -2, 110, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cbev, -2, 109, -2).addContainerGap(430, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cbex).addComponent(this.cbew, -2, -1, -2).addComponent(this.cbev, -2, -1, -2))));
        this.cbep.setName("DownPanel");
        this.byxm.setText("Close");
        this.byxm.setName("CloseButton");
        this.cber.setText("Open Report File");
        this.cber.setName("OpenReportFileButton");
        this.cbeo.setText("Check Again");
        this.cbeo.setName("CheckAgainButton");
        GroupLayout groupLayout3 = new GroupLayout(this.cbep);
        this.cbep.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.cbeo).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 473, Short.MAX_VALUE).addComponent(this.cber).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.byxm).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.byxm).addComponent(this.cber)).addComponent(this.cbeo, GroupLayout.Alignment.TRAILING)));
        this.cbeq.setName("LeftPanel");
        this.cbet.setName("QuestListScrollPane");
        this.cbes.setSelectionMode(0);
        this.cbes.setName("QuestList");
        this.cbet.setViewportView(this.cbes);
        GroupLayout groupLayout4 = new GroupLayout(this.cbeq);
        this.cbeq.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.cbet, -1, 325, Short.MAX_VALUE).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.cbet, -1, 380, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout5.createSequentialGroup().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.cbey, -1, -1, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.cbep, -1, -1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.cbeq, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bztk, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.cbey, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cbeq, -1, -1, Short.MAX_VALUE).addComponent(this.bztk, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cbep, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    public prr(JFrame jFrame, boolean bl, nvt nvt2) {
        super((Frame)jFrame, bl);
        this.bwdk = nvt2;
        nvt2.setCursor(cbem);
        this.cpz();
        this.cbfa.ucm();
        this.ucs();
        nvt2.setCursor(cbel);
    }

    private void ucs() {
        this.cbeu.setFont(new Font("Arial", 1, 12));
        this.cbeu.setEditable(false);
        this.cbex.setSelected(true);
        this.cbex.addActionListener(new prs(this));
        this.byxm.addActionListener(new prt(this));
        this.cber.addActionListener(new pru(this));
        this.cbes.addMouseListener(new prv(this));
        this.cbes.addKeyListener(new prw(this));
        this.cbew.addActionListener(new prx(this));
        this.cbeo.addActionListener(new pry(this));
        this.cbev.addKeyListener(new prz(this));
        this.uct();
    }

    void uct() {
        this.cbez.clear();
        List list = this.cbew.getSelectedIndex() == 0 ? this.cbfa.ucn() : this.cbfa.uco();
        for (prq prq2 : list) {
            if (!prq2.ucq().isEmpty()) {
                if (!this.cbev.getText().trim().equals("") && !prq2.Name.toLowerCase().contains(this.cbev.getText().toLowerCase())) continue;
                this.cbez.add(prq2.Name);
                continue;
            }
            if (!this.cbex.isSelected() || !this.cbev.getText().trim().equals("") && !prq2.Name.toLowerCase().contains(this.cbev.getText().toLowerCase())) continue;
            this.cbez.add(prq2.Name);
        }
        this.cbes.setListData(this.cbez);
        this.cbes.revalidate();
    }

    void ucu() {
        int n = this.cbes.getSelectedIndex();
        if (n != -1) {
            this.cbeu.setText("");
            String string = this.cbes.getSelectedValue().toString();
            prq prq2 = this.cbfa.bxo(string);
            assert (prq2 != null);
            if (!prq2.ucq().isEmpty()) {
                this.cbeu.append("Errors\n");
                for (String string2 : prq2.ucq()) {
                    this.cbeu.append("- [" + string2 + "]\n");
                }
            }
            if (this.cbex.isSelected() && !prq2.ucr().isEmpty()) {
                this.cbeu.append("Warnings\n");
                for (String string2 : prq2.ucr()) {
                    this.cbeu.append("- [" + string2 + "]\n");
                }
            }
        }
    }
}

