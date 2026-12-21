// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.border.LineBorder;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.interaction.quest.server.SFQuestTextVariables;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class clw
extends JInternalFrame
implements InternalFrameListener {
    private JButton dJE;
    private JButton dJF;
    private JCheckBox dJG;
    private JCheckBox dJH;
    private JCheckBox dJI;
    private JCheckBox dJJ;
    private JCheckBox dJK;
    private JCheckBox dJL;
    private JCheckBox dJM;
    private JButton dJN;
    private JButton bvk;
    private JCheckBox dJO;
    private JCheckBox dJP;
    private JCheckBox dJQ;
    private JCheckBox dJR;
    private JButton dJS;
    private JTable dJT;
    private JButton dJU;
    private JButton dJV;
    private JComboBox dJW;
    private JButton dJX;
    private JTextField coV;
    private JTextField dJY;
    private JSpinner dJZ;
    private JTextField dKa;
    private JCheckBox dKb;
    private JCheckBox dKc;
    private JComboBox dKd;
    private JButton avr;
    private JPanel dKe;
    private JScrollPane dKf;
    private JTable dKg;
    private JSpinner dKh;
    private JTextField dxC;
    private JButton dKi;
    private JCheckBox dKj;
    private JTextPane dKk;
    private JComboBox dKl;
    private JComboBox dKm;
    private JComboBox dKn;
    private JButton dKo;
    private JTextPane dKp;
    private JComboBox dKq;
    private JComboBox dKr;
    private JComboBox dKs;
    private JButton dKt;
    private JTextPane dKu;
    private JButton dKv;
    private JButton dKw;
    private JButton dKx;
    private JButton dKy;
    private JButton dKz;
    private JTable dKA;
    private JTextField dKB;
    private JTextField dKC;
    private JTextField dKD;
    private JTextField dKE;
    private JList dKF;
    private JButton dKG;
    private JButton dKH;
    private JTable dKI;
    private JTextField dKJ;
    private JButton alM;
    private JSpinner dKK;
    private JComboBox dKL;
    private JComboBox dKM;
    private JList dKN;
    private JTextPane dKO;
    private JCheckBox dKP;
    private JCheckBox dKQ;
    private JPanel dKR;
    private JPanel dKS;
    private JButton dKT;
    private JTextField dKU;
    private JTextPane dKV;
    private JCheckBox dKW;
    private JTable dKX;
    private JButton dKY;
    private JButton dKZ;
    private JButton dLa;
    private JTextField dLb;
    private JTextField dLc;
    private JPanel dLd;
    private JTextField ajI;
    private JTextField dLe;
    private JCheckBox dLf;
    private JTextField dLg;
    private JTextPane dLh;
    private JLabel dv;
    private JLabel dLi;
    private JLabel dLj;
    private JLabel dLk;
    private JLabel dLl;
    private JLabel dLm;
    private JLabel dLn;
    private JLabel dLo;
    private JLabel dLp;
    private JLabel dLq;
    private JLabel Nx;
    private JLabel dLr;
    private JLabel dLs;
    private JLabel dLt;
    private JLabel dLu;
    private JLabel dLv;
    private JLabel dLw;
    private JLabel dLx;
    private JLabel dLy;
    private JLabel ajJ;
    private JLabel dLz;
    private JLabel ajK;
    private JLabel cGA;
    private JLabel cGB;
    private JLabel dLA;
    private JLabel dLB;
    private JLabel dLC;
    private JPanel tV;
    private JPanel dLD;
    private JPanel dLE;
    private JPanel dLF;
    private JPanel dLG;
    private JPanel dLH;
    private JPanel dLI;
    private JPanel dLJ;
    private JPanel dLK;
    private JPanel dLL;
    private JPanel tW;
    private JPanel dLM;
    private JPanel dLN;
    private JPanel dLO;
    private JPanel dLP;
    private JPanel dLQ;
    private JPanel dLR;
    private JPanel dLS;
    private JPanel dLT;
    private JPanel dLU;
    private JPanel dLV;
    private JPanel tX;
    private JPanel dLW;
    private JPanel dLX;
    private JPanel avC;
    private JPanel avD;
    private JPanel cGC;
    private JPanel cGD;
    private JPanel cGE;
    private JPanel cGF;
    private JScrollPane tZ;
    private JScrollPane dLY;
    private JScrollPane dLZ;
    private JScrollPane dMa;
    private JScrollPane dMb;
    private JScrollPane ua;
    private JScrollPane cGG;
    private JScrollPane cGH;
    private JScrollPane dMc;
    private JScrollPane dMd;
    private JScrollPane dMe;
    private JScrollPane dMf;
    private JTabbedPane dMg;
    private SFQuestDefinition dMh;
    private ldv dMi;
    private frh fx;
    private hjg dMj = null;
    private Vector dMk = new Vector();
    private String dMl = "#";
    private Vector dMm = new Vector();
    private Vector dMn = new Vector();
    private jyb dMo = null;
    private boolean dMp = false;
    private Vector dMq = new Vector();
    private final aiy dMr = new aiy();

    private void hf() {
        this.dMg = new JTabbedPane();
        this.tV = new JPanel();
        this.avC = new JPanel();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.ajJ = new JLabel();
        this.dxC = new JTextField();
        this.dLg = new JTextField();
        this.dKa = new JTextField();
        this.dJN = new JButton();
        this.dLt = new JLabel();
        this.coV = new JTextField();
        this.dJX = new JButton();
        this.dLu = new JLabel();
        this.ajI = new JTextField();
        this.cGF = new JPanel();
        this.cGG = new JScrollPane();
        this.dKO = new JTextPane();
        this.dKj = new JCheckBox();
        this.dLf = new JCheckBox();
        this.tW = new JPanel();
        this.avD = new JPanel();
        this.tZ = new JScrollPane();
        this.dKu = new JTextPane();
        this.dKt = new JButton();
        this.cGC = new JPanel();
        this.ajK = new JLabel();
        this.cGA = new JLabel();
        this.cGB = new JLabel();
        this.dKr = new JComboBox();
        this.dKs = new JComboBox();
        this.dKq = new JComboBox();
        this.dLH = new JPanel();
        this.dLJ = new JPanel();
        this.dMc = new JScrollPane();
        this.dKV = new JTextPane();
        this.dLd = new JPanel();
        this.dKU = new JTextField();
        this.dKT = new JButton();
        this.dLk = new JLabel();
        this.dKP = new JCheckBox();
        this.dKb = new JCheckBox();
        this.dLc = new JTextField();
        this.dLr = new JLabel();
        this.dKe = new JPanel();
        this.dKf = new JScrollPane();
        this.dKg = new JTable();
        this.dKv = new JButton();
        this.dJF = new JButton();
        this.dKc = new JCheckBox();
        this.dKR = new JPanel();
        this.dLq = new JLabel();
        this.dKW = new JCheckBox();
        this.dJM = new JCheckBox();
        this.dLe = new JTextField();
        this.tX = new JPanel();
        this.cGD = new JPanel();
        this.ua = new JScrollPane();
        this.dKp = new JTextPane();
        this.dKo = new JButton();
        this.cGE = new JPanel();
        this.dLA = new JLabel();
        this.dLB = new JLabel();
        this.dLC = new JLabel();
        this.dKm = new JComboBox();
        this.dKn = new JComboBox();
        this.dKl = new JComboBox();
        this.dLU = new JPanel();
        this.dLZ = new JScrollPane();
        this.dKk = new JTextPane();
        this.dLE = new JPanel();
        this.dLF = new JPanel();
        this.dLi = new JLabel();
        this.dLj = new JLabel();
        this.dKJ = new JTextField();
        this.dJY = new JTextField();
        this.dLG = new JPanel();
        this.cGH = new JScrollPane();
        this.dKI = new JTable();
        this.dKG = new JButton();
        this.dKH = new JButton();
        this.dLR = new JPanel();
        this.dLS = new JPanel();
        this.dLY = new JScrollPane();
        this.dKX = new JTable();
        this.dKY = new JButton();
        this.dKZ = new JButton();
        this.dLT = new JPanel();
        this.dLp = new JLabel();
        this.dLb = new JTextField();
        this.dLa = new JButton();
        this.dLW = new JPanel();
        this.dMa = new JScrollPane();
        this.dLh = new JTextPane();
        this.dLD = new JPanel();
        this.dLK = new JPanel();
        this.dLl = new JLabel();
        this.dKE = new JTextField();
        this.dLm = new JLabel();
        this.dKD = new JTextField();
        this.dLn = new JLabel();
        this.dKC = new JTextField();
        this.dLP = new JPanel();
        this.dLN = new JPanel();
        this.dMe = new JScrollPane();
        this.dKA = new JTable();
        this.dKy = new JButton();
        this.dKz = new JButton();
        this.dLM = new JPanel();
        this.dMd = new JScrollPane();
        this.dKF = new JList();
        this.dKw = new JButton();
        this.dKx = new JButton();
        this.dKQ = new JCheckBox();
        this.dLX = new JPanel();
        this.dLz = new JLabel();
        this.dKB = new JTextField();
        this.dMb = new JScrollPane();
        this.dKN = new JList();
        this.dKL = new JComboBox();
        this.dJE = new JButton();
        this.dLV = new JPanel();
        this.dLs = new JLabel();
        this.dLv = new JLabel();
        this.dKM = new JComboBox();
        this.dKd = new JComboBox();
        this.dLO = new JPanel();
        this.dJH = new JCheckBox();
        this.dJI = new JCheckBox();
        this.dJJ = new JCheckBox();
        this.dJK = new JCheckBox();
        this.dJL = new JCheckBox();
        this.dJG = new JCheckBox();
        this.dLI = new JPanel();
        this.dLL = new JPanel();
        this.dLo = new JLabel();
        this.dJR = new JCheckBox();
        this.dJQ = new JCheckBox();
        this.dJP = new JCheckBox();
        this.dJW = new JComboBox();
        this.dKS = new JPanel();
        this.dJZ = new JSpinner();
        this.dKh = new JSpinner();
        this.dKK = new JSpinner();
        this.dLw = new JLabel();
        this.dLx = new JLabel();
        this.dLy = new JLabel();
        this.dJO = new JCheckBox();
        this.dLQ = new JPanel();
        this.dMf = new JScrollPane();
        this.dJT = new JTable();
        this.dJS = new JButton();
        this.dJU = new JButton();
        this.alM = new JButton();
        this.bvk = new JButton();
        this.dJV = new JButton();
        this.avr = new JButton();
        this.dKi = new JButton();
        this.setClosable(true);
        this.setTitle("Quest Edit Dialog");
        this.avC.setBorder(BorderFactory.createTitledBorder("Basic Attributes"));
        this.dv.setText("Name:");
        this.Nx.setText("Type:");
        this.ajJ.setText("ID:");
        this.dLg.setEditable(false);
        this.dKa.setEditable(false);
        this.dJN.setText("Change Type..");
        this.dJN.setEnabled(false);
        this.dJN.addActionListener(new dfk(this));
        this.dLt.setText("Filename:");
        this.dJX.setText("Generate filename");
        this.dJX.addActionListener(new dfm(this));
        this.dLu.setText("Tile Location:");
        GroupLayout groupLayout = new GroupLayout((Container)this.avC);
        this.avC.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.dLu).add(2, (Component)this.dLt).add(2, (Component)this.ajJ).add(2, (Component)this.Nx).add(2, (Component)this.dv)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.coV).add((Component)this.dLg).add((Component)this.dKa).add((Component)this.dxC, -1, 326, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dJN).add((Component)this.dJX))).add((Component)this.ajI, -2, 43, -2)).addContainerGap(169, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.dxC, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.dLg, -2, -1, -2).add((Component)this.dJN)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.dKa, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dLt).add((Component)this.coV, -2, -1, -2).add((Component)this.dJX)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dLu).add((Component)this.ajI, -2, -1, -2)).addContainerGap(22, Short.MAX_VALUE)));
        this.cGF.setBorder(BorderFactory.createTitledBorder("Short Quest Description"));
        this.cGG.setViewportView(this.dKO);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.cGF);
        this.cGF.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.cGG, -1, 679, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.cGG, -1, 311, Short.MAX_VALUE).addContainerGap()));
        this.dKj.setFont(new Font("Tahoma", 1, 11));
        this.dKj.setText("Override quest progression message in quest diary with the above text :)");
        this.dKj.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.dKj.setMargin(new Insets(0, 0, 0, 0));
        this.dLf.setFont(new Font("Tahoma", 1, 11));
        this.dLf.setText("Training Quest");
        this.dLf.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.dLf.setMargin(new Insets(0, 0, 0, 0));
        this.dLf.addActionListener(new deu(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add(1, (Component)this.cGF, -1, -1, Short.MAX_VALUE).add(1, (Component)this.avC, -2, -1, -2).add(1, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.dKj).addPreferredGap(0, 164, Short.MAX_VALUE).add((Component)this.dLf, -2, 112, -2))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.avC, -2, -1, -2).addPreferredGap(0).add((Component)this.cGF, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.dKj).add((Component)this.dLf)).addContainerGap()));
        this.dMg.addTab("General", this.tV);
        this.avD.setBorder(BorderFactory.createTitledBorder("Quest Start Text (Pops up when accepting Quest at Vendor)"));
        this.tZ.setViewportView(this.dKu);
        this.dKt.setText("Add Variable");
        this.dKt.addActionListener(new det(this));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.avD);
        this.avD.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tZ, -1, 670, Short.MAX_VALUE).add((Component)this.dKt)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tZ, -1, 376, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.dKt).addContainerGap()));
        this.cGC.setBorder(BorderFactory.createTitledBorder("Special Effects"));
        this.ajK.setText("Source:");
        this.cGA.setText("Target:");
        this.cGB.setText("Client:");
        this.dKr.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.dKs.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.dKq.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        GroupLayout groupLayout5 = new GroupLayout((Container)this.cGC);
        this.cGC.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((Component)this.ajK).add((Component)this.cGA).add((Component)this.cGB)).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((Component)this.dKr, 0, 255, Short.MAX_VALUE).add((Component)this.dKs, 0, 255, Short.MAX_VALUE).add((Component)this.dKq, 0, 255, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.ajK).add((Component)this.dKr, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.cGA).add((Component)this.dKs, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.cGB).add((Component)this.dKq, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout6 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((Component)this.avD, -1, -1, Short.MAX_VALUE).add((Component)this.cGC, -2, -1, -2)).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.avD, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.cGC, -2, -1, -2).addContainerGap()));
        this.dMg.addTab("Quest Start", this.tW);
        this.dLJ.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(51, 51, 255), new Color(51, 51, 51)), "SubQuest completed Text (Pops up as you complete the subquest, telling you to go to vendor or some such)"));
        this.dMc.setViewportView(this.dKV);
        GroupLayout groupLayout7 = new GroupLayout((Container)this.dLJ);
        this.dLJ.setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.dMc, -1, 679, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.dMc, -1, 112, Short.MAX_VALUE).addContainerGap()));
        this.dLd.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(51, 0, 204), new Color(0, 0, 0)), "Sub Quest End Vendor", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 0, 153)));
        this.dKU.setEditable(false);
        this.dKT.setText("Select");
        this.dLk.setText("Name");
        this.dKP.setFont(new Font("Tahoma", 1, 11));
        this.dKP.setText("Show Marker ");
        this.dKP.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.dKP.setMargin(new Insets(0, 0, 0, 0));
        this.dKb.setFont(new Font("Tahoma", 1, 11));
        this.dKb.setText("Non Alive");
        this.dKb.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.dKb.setMargin(new Insets(0, 0, 0, 0));
        this.dLc.setEditable(false);
        this.dLc.setEnabled(false);
        this.dLr.setText("Caption");
        GroupLayout groupLayout8 = new GroupLayout((Container)this.dLd);
        this.dLd.setLayout((LayoutManager)groupLayout8);
        groupLayout8.setHorizontalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.dLr, -2, 37, -2).addPreferredGap(1).add((Component)this.dLc, -2, 219, -2)).add(2, (GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.dLk, -1, 37, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.dKU, -2, 220, -2).add(8, 8, 8))).addPreferredGap(0).add((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.dKT, -2, 63, -2).addPreferredGap(1).add((Component)this.dKb, -2, 73, -2)).add((Component)this.dKP, -2, 145, -2)).addContainerGap()));
        groupLayout8.setVerticalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((GroupLayout.Group)groupLayout8.createParallelGroup(3).add((Component)this.dKT).add((Component)this.dKb).add((Component)this.dLk).add((Component)this.dKU, -2, -1, -2)).add(18, 18, 18).add((GroupLayout.Group)groupLayout8.createParallelGroup(3).add((Component)this.dKP).add((Component)this.dLc, -2, -1, -2).add((Component)this.dLr)).addContainerGap(-1, Short.MAX_VALUE)));
        this.dKe.setBorder(BorderFactory.createTitledBorder("Markers"));
        this.dKf.setBorder(null);
        this.dKg.setModel(new dfa(this, new Object[][]{{null, null, null, null, null, null}, {null, null, null, null, null, null}, {null, null, null, null, null, null}, {null, null, null, null, null, null}}, new String[]{"Filename", "Caption", "Type", "Position", "TargetType", "Visible"}));
        this.dKg.getTableHeader().setReorderingAllowed(false);
        this.dKf.setViewportView(this.dKg);
        this.dKg.getColumnModel().getColumn(2).setPreferredWidth(15);
        this.dKv.setText("Remove");
        this.dJF.setText("Add");
        this.dKc.setFont(new Font("Tahoma", 1, 11));
        this.dKc.setText("Link Spawnpoints (only kill quests)");
        this.dKc.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.dKc.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout9 = new GroupLayout((Container)this.dKe);
        this.dKe.setLayout((LayoutManager)groupLayout9);
        groupLayout9.setHorizontalGroup((GroupLayout.Group)groupLayout9.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout9.createSequentialGroup().add((Component)this.dKc, -2, 228, -2).addPreferredGap(0, 329, Short.MAX_VALUE).add((Component)this.dJF).addPreferredGap(1).add((Component)this.dKv).addContainerGap()).add((GroupLayout.Group)groupLayout9.createParallelGroup(1).add((Component)this.dKf, -1, 699, Short.MAX_VALUE)));
        groupLayout9.setVerticalGroup((GroupLayout.Group)groupLayout9.createParallelGroup(1).add((GroupLayout.Group)groupLayout9.createSequentialGroup().addContainerGap(164, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout9.createParallelGroup(3).add((Component)this.dKv).add((Component)this.dJF).add((Component)this.dKc)).addContainerGap()).add((GroupLayout.Group)groupLayout9.createParallelGroup(1).add((GroupLayout.Group)groupLayout9.createSequentialGroup().addContainerGap().add((Component)this.dKf, -2, 146, -2).addContainerGap(41, Short.MAX_VALUE))));
        this.dKR.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 51, 0), new Color(0, 0, 0)), "Sub Quest Additional Stuff", 0, 0, new Font("Tahoma", 0, 11), new Color(102, 51, 0)));
        this.dKR.setForeground(new Color(204, 0, 0));
        this.dLq.setText("Timer (HH:MM:SS):");
        this.dKW.setText("Survival Mode");
        this.dKW.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dKW.setMargin(new Insets(0, 0, 0, 0));
        this.dJM.setText("Chain Quest");
        this.dJM.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJM.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout10 = new GroupLayout((Container)this.dKR);
        this.dKR.setLayout((LayoutManager)groupLayout10);
        groupLayout10.setHorizontalGroup((GroupLayout.Group)groupLayout10.createParallelGroup(1).add((GroupLayout.Group)groupLayout10.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout10.createParallelGroup(1).add((GroupLayout.Group)groupLayout10.createSequentialGroup().add((Component)this.dLq).addPreferredGap(0).add((Component)this.dLe, -1, 135, Short.MAX_VALUE)).add((GroupLayout.Group)groupLayout10.createSequentialGroup().add((Component)this.dJM).add(18, 18, 18).add((Component)this.dKW))).addContainerGap()));
        groupLayout10.setVerticalGroup((GroupLayout.Group)groupLayout10.createParallelGroup(1).add((GroupLayout.Group)groupLayout10.createSequentialGroup().add((GroupLayout.Group)groupLayout10.createParallelGroup(3).add((Component)this.dLq).add((Component)this.dLe, -2, -1, -2)).add(18, 18, 18).add((GroupLayout.Group)groupLayout10.createParallelGroup(3).add((Component)this.dJM).add((Component)this.dKW)).addContainerGap(94, Short.MAX_VALUE)));
        GroupLayout groupLayout11 = new GroupLayout((Container)this.dLH);
        this.dLH.setLayout((LayoutManager)groupLayout11);
        groupLayout11.setHorizontalGroup((GroupLayout.Group)groupLayout11.createParallelGroup(1).add((GroupLayout.Group)groupLayout11.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout11.createParallelGroup(2, false).add(1, (Component)this.dLJ, -1, -1, Short.MAX_VALUE).add(1, (Component)this.dKe, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout11.createSequentialGroup().add((Component)this.dLd, -2, -1, -2).addPreferredGap(0).add((Component)this.dKR, -1, -1, Short.MAX_VALUE))).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout11.setVerticalGroup((GroupLayout.Group)groupLayout11.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout11.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout11.createParallelGroup(1).add((Component)this.dKR, -1, -1, Short.MAX_VALUE).add((Component)this.dLd, -2, -1, -2)).addPreferredGap(0).add((Component)this.dKe, -2, -1, -2).addPreferredGap(0).add((Component)this.dLJ, -2, -1, -2).addContainerGap()));
        this.dMg.addTab("SubQuest Specific", this.dLH);
        this.cGD.setBorder(BorderFactory.createTitledBorder("Quest Completed Text (Pops up when you go back to Vendor after completing quest)"));
        this.ua.setViewportView(this.dKp);
        this.dKo.setText("Add Variable");
        this.dKo.addActionListener(new dez(this));
        GroupLayout groupLayout12 = new GroupLayout((Container)this.cGD);
        this.cGD.setLayout((LayoutManager)groupLayout12);
        groupLayout12.setHorizontalGroup((GroupLayout.Group)groupLayout12.createParallelGroup(1).add((GroupLayout.Group)groupLayout12.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout12.createParallelGroup(1).add((Component)this.ua, -1, 669, Short.MAX_VALUE).add((Component)this.dKo)).addContainerGap()));
        groupLayout12.setVerticalGroup((GroupLayout.Group)groupLayout12.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout12.createSequentialGroup().add((Component)this.ua, -1, 161, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.dKo).addContainerGap()));
        this.cGE.setBorder(BorderFactory.createTitledBorder("Special Effects"));
        this.dLA.setText("Source:");
        this.dLB.setText("Target:");
        this.dLC.setText("Client:");
        this.dKm.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.dKn.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.dKl.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        GroupLayout groupLayout13 = new GroupLayout((Container)this.cGE);
        this.cGE.setLayout((LayoutManager)groupLayout13);
        groupLayout13.setHorizontalGroup((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((GroupLayout.Group)groupLayout13.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((Component)this.dLA).add((Component)this.dLB).add((Component)this.dLC)).addPreferredGap(0).add((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((Component)this.dKm, 0, 250, Short.MAX_VALUE).add((Component)this.dKn, 0, 250, Short.MAX_VALUE).add((Component)this.dKl, 0, 250, Short.MAX_VALUE)).addContainerGap()));
        groupLayout13.setVerticalGroup((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((GroupLayout.Group)groupLayout13.createSequentialGroup().add((GroupLayout.Group)groupLayout13.createParallelGroup(3).add((Component)this.dLA).add((Component)this.dKm, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout13.createParallelGroup(3).add((Component)this.dLB).add((Component)this.dKn, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout13.createParallelGroup(3).add((Component)this.dLC).add((Component)this.dKl, -2, -1, -2)).addContainerGap(37, Short.MAX_VALUE)));
        this.dLU.setBorder(BorderFactory.createTitledBorder("Quest Diary Text"));
        this.dLZ.setViewportView(this.dKk);
        GroupLayout groupLayout14 = new GroupLayout((Container)this.dLU);
        this.dLU.setLayout((LayoutManager)groupLayout14);
        groupLayout14.setHorizontalGroup((GroupLayout.Group)groupLayout14.createParallelGroup(1).add((GroupLayout.Group)groupLayout14.createSequentialGroup().addContainerGap().add((Component)this.dLZ, -1, 680, Short.MAX_VALUE).addContainerGap()));
        groupLayout14.setVerticalGroup((GroupLayout.Group)groupLayout14.createParallelGroup(1).add((GroupLayout.Group)groupLayout14.createSequentialGroup().add((Component)this.dLZ, -1, 145, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout15 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout15);
        groupLayout15.setHorizontalGroup((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((GroupLayout.Group)groupLayout15.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((Component)this.dLU, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout15.createSequentialGroup().add((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((Component)this.cGD, -2, -1, -2).add((Component)this.cGE, -2, -1, -2)).addContainerGap(11, Short.MAX_VALUE)))));
        groupLayout15.setVerticalGroup((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((GroupLayout.Group)groupLayout15.createSequentialGroup().addContainerGap().add((Component)this.cGD, -2, -1, -2).addPreferredGap(0).add((Component)this.dLU, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.cGE, -2, -1, -2).addContainerGap()));
        this.dMg.addTab("Quest End", this.tX);
        this.dLF.setBorder(BorderFactory.createTitledBorder("Complex quest rewards"));
        this.dLi.setText("Rumour Level Reward:");
        this.dLj.setText("Glory Points Reward:");
        GroupLayout groupLayout16 = new GroupLayout((Container)this.dLF);
        this.dLF.setLayout((LayoutManager)groupLayout16);
        groupLayout16.setHorizontalGroup((GroupLayout.Group)groupLayout16.createParallelGroup(1).add((GroupLayout.Group)groupLayout16.createSequentialGroup().add((GroupLayout.Group)groupLayout16.createParallelGroup(1).add((Component)this.dLi).add((Component)this.dLj)).addPreferredGap(0).add((GroupLayout.Group)groupLayout16.createParallelGroup(1, false).add((Component)this.dJY).add((Component)this.dKJ, -1, 78, Short.MAX_VALUE)).addContainerGap(499, Short.MAX_VALUE)));
        groupLayout16.setVerticalGroup((GroupLayout.Group)groupLayout16.createParallelGroup(1).add((GroupLayout.Group)groupLayout16.createSequentialGroup().add((GroupLayout.Group)groupLayout16.createParallelGroup(3).add((Component)this.dLi).add((Component)this.dKJ, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout16.createParallelGroup(3).add((Component)this.dLj).add((Component)this.dJY, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.dLG.setBorder(BorderFactory.createTitledBorder("Sub quest rewards"));
        this.dKI.setModel(new dfd(this, new Object[][]{{null, null, null, null, null}, {null, null, null, null, null}, {null, null, null, null, null}, {null, null, null, null, null}}, new String[]{"Reward", "Amount", "Type", "From SubQuest", "Probability"}));
        this.dKI.getTableHeader().setReorderingAllowed(false);
        this.cGH.setViewportView(this.dKI);
        this.dKG.setText("Add");
        this.dKG.addActionListener(new dfb(this));
        this.dKH.setText("Remove");
        this.dKH.addActionListener(new dfg(this));
        GroupLayout groupLayout17 = new GroupLayout((Container)this.dLG);
        this.dLG.setLayout((LayoutManager)groupLayout17);
        groupLayout17.setHorizontalGroup((GroupLayout.Group)groupLayout17.createParallelGroup(1).add((GroupLayout.Group)groupLayout17.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout17.createParallelGroup(1).add((Component)this.cGH, -1, 670, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout17.createSequentialGroup().add((Component)this.dKG).addPreferredGap(0).add((Component)this.dKH))).addContainerGap()));
        groupLayout17.setVerticalGroup((GroupLayout.Group)groupLayout17.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout17.createSequentialGroup().add((Component)this.cGH, -1, 397, Short.MAX_VALUE).addPreferredGap(1).add((GroupLayout.Group)groupLayout17.createParallelGroup(3).add((Component)this.dKG).add((Component)this.dKH)).addContainerGap()));
        GroupLayout groupLayout18 = new GroupLayout((Container)this.dLE);
        this.dLE.setLayout((LayoutManager)groupLayout18);
        groupLayout18.setHorizontalGroup((GroupLayout.Group)groupLayout18.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout18.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout18.createParallelGroup(2).add(1, (Component)this.dLG, -1, -1, Short.MAX_VALUE).add(1, (Component)this.dLF, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout18.setVerticalGroup((GroupLayout.Group)groupLayout18.createParallelGroup(1).add((GroupLayout.Group)groupLayout18.createSequentialGroup().addContainerGap().add((Component)this.dLF, -2, -1, -2).addPreferredGap(0).add((Component)this.dLG, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.dMg.addTab("Rewards", this.dLE);
        this.dLS.setBorder(BorderFactory.createTitledBorder("Target Resource(s)"));
        this.dKX.setModel(new jvl(this, new Object[][]{{null, null, null}, {null, null, null}, {null, null, null}, {null, null, null}}, new String[]{"Name", "Amount", "Least Targets"}));
        this.dKX.setToolTipText("<html>The least targets column <b>(for now)</b> indicates how many mobs you have to kill in order to get a reward.<br/>\n<b>Is been used only for kill quests which are subquests in a highscore enabled ComplexQuest.</b><br/>\nThe chosen random reward will be based on  how many mobs the player killed after this number .</html>");
        this.dLY.setViewportView(this.dKX);
        this.dKY.setText("Add");
        this.dKY.addActionListener(new jvm(this));
        this.dKZ.setText("Remove");
        this.dKZ.addActionListener(new jvu(this));
        GroupLayout groupLayout19 = new GroupLayout((Container)this.dLS);
        this.dLS.setLayout((LayoutManager)groupLayout19);
        groupLayout19.setHorizontalGroup((GroupLayout.Group)groupLayout19.createParallelGroup(1).add((GroupLayout.Group)groupLayout19.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout19.createParallelGroup(1).add((Component)this.dLY, -1, 675, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout19.createSequentialGroup().add((Component)this.dKY).addPreferredGap(0).add((Component)this.dKZ))).addContainerGap()));
        groupLayout19.setVerticalGroup((GroupLayout.Group)groupLayout19.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout19.createSequentialGroup().add((Component)this.dLY, -1, 177, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout19.createParallelGroup(3).add((Component)this.dKY).add((Component)this.dKZ)).addContainerGap()));
        this.dLT.setBorder(BorderFactory.createTitledBorder("Target Skill"));
        this.dLp.setText("Skillname:");
        this.dLa.setText("Choose skill..");
        this.dLa.addActionListener(new jvx(this));
        GroupLayout groupLayout20 = new GroupLayout((Container)this.dLT);
        this.dLT.setLayout((LayoutManager)groupLayout20);
        groupLayout20.setHorizontalGroup((GroupLayout.Group)groupLayout20.createParallelGroup(1).add((GroupLayout.Group)groupLayout20.createSequentialGroup().addContainerGap().add((Component)this.dLp).addPreferredGap(0).add((Component)this.dLb, -2, 270, -2).addPreferredGap(0).add((Component)this.dLa).addContainerGap(263, Short.MAX_VALUE)));
        groupLayout20.setVerticalGroup((GroupLayout.Group)groupLayout20.createParallelGroup(1).add((GroupLayout.Group)groupLayout20.createSequentialGroup().add((GroupLayout.Group)groupLayout20.createParallelGroup(3).add((Component)this.dLp).add((Component)this.dLb, -2, -1, -2).add((Component)this.dLa)).addContainerGap(-1, Short.MAX_VALUE)));
        this.dLW.setBorder(BorderFactory.createTitledBorder("Use Skill Message"));
        this.dMa.setViewportView(this.dLh);
        GroupLayout groupLayout21 = new GroupLayout((Container)this.dLW);
        this.dLW.setLayout((LayoutManager)groupLayout21);
        groupLayout21.setHorizontalGroup((GroupLayout.Group)groupLayout21.createParallelGroup(1).add((GroupLayout.Group)groupLayout21.createSequentialGroup().addContainerGap().add((Component)this.dMa, -1, 675, Short.MAX_VALUE).addContainerGap()));
        groupLayout21.setVerticalGroup((GroupLayout.Group)groupLayout21.createParallelGroup(1).add((GroupLayout.Group)groupLayout21.createSequentialGroup().add((Component)this.dMa, -1, 61, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout22 = new GroupLayout((Container)this.dLR);
        this.dLR.setLayout((LayoutManager)groupLayout22);
        groupLayout22.setHorizontalGroup((GroupLayout.Group)groupLayout22.createParallelGroup(1).add((GroupLayout.Group)groupLayout22.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout22.createParallelGroup(2).add(1, (Component)this.dLW, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout22.createParallelGroup(2, false).add(1, (Component)this.dLS, -1, -1, Short.MAX_VALUE).add(1, (Component)this.dLT, -1, -1, Short.MAX_VALUE))).add(166, 166, 166)));
        groupLayout22.setVerticalGroup((GroupLayout.Group)groupLayout22.createParallelGroup(1).add((GroupLayout.Group)groupLayout22.createSequentialGroup().addContainerGap().add((Component)this.dLS, -2, -1, -2).addPreferredGap(0).add((Component)this.dLT, -2, -1, -2).addPreferredGap(0).add((Component)this.dLW, -2, -1, -2).addContainerGap(154, Short.MAX_VALUE)));
        this.dMg.addTab("SubQuest Targets", this.dLR);
        this.dLK.setBorder(BorderFactory.createTitledBorder("Min/max"));
        this.dLl.setText("Mininum Glory points:");
        this.dLm.setText("Minimum Alignment:");
        this.dLn.setText("Maximum Alignment:");
        GroupLayout groupLayout23 = new GroupLayout((Container)this.dLK);
        this.dLK.setLayout((LayoutManager)groupLayout23);
        groupLayout23.setHorizontalGroup((GroupLayout.Group)groupLayout23.createParallelGroup(1).add((GroupLayout.Group)groupLayout23.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout23.createParallelGroup(1).add((Component)this.dLl).add((Component)this.dLm)).addPreferredGap(0).add((GroupLayout.Group)groupLayout23.createParallelGroup(1, false).add((Component)this.dKD).add((Component)this.dKE, -1, 78, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.dLn).addPreferredGap(0).add((Component)this.dKC, -2, 88, -2).addContainerGap(52, Short.MAX_VALUE)));
        groupLayout23.setVerticalGroup((GroupLayout.Group)groupLayout23.createParallelGroup(1).add((GroupLayout.Group)groupLayout23.createSequentialGroup().add((GroupLayout.Group)groupLayout23.createParallelGroup(3).add((Component)this.dLl).add((Component)this.dKE, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout23.createParallelGroup(3).add((Component)this.dLm).add((Component)this.dKD, -2, -1, -2).add((Component)this.dLn).add((Component)this.dKC, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.dLP.setBorder(BorderFactory.createTitledBorder("Complex Quest Requirements"));
        this.dLN.setBorder(BorderFactory.createTitledBorder("Required Skills"));
        this.dKA.setModel(new jvr(this, new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, new String[]{"Skillname", "Value"}));
        this.dMe.setViewportView(this.dKA);
        this.dKA.getColumnModel().getColumn(1).setPreferredWidth(15);
        this.dKy.setText("Add");
        this.dKy.addActionListener(new jvt(this));
        this.dKz.setText("Remove");
        this.dKz.addActionListener(new jvi(this));
        GroupLayout groupLayout24 = new GroupLayout((Container)this.dLN);
        this.dLN.setLayout((LayoutManager)groupLayout24);
        groupLayout24.setHorizontalGroup((GroupLayout.Group)groupLayout24.createParallelGroup(1).add((GroupLayout.Group)groupLayout24.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout24.createParallelGroup(1).add((Component)this.dMe, -1, 330, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout24.createSequentialGroup().add((Component)this.dKy).addPreferredGap(0).add((Component)this.dKz))).addContainerGap()));
        groupLayout24.setVerticalGroup((GroupLayout.Group)groupLayout24.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout24.createSequentialGroup().add((Component)this.dMe, -1, 105, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout24.createParallelGroup(3).add((Component)this.dKy).add((Component)this.dKz))));
        this.dLM.setBorder(BorderFactory.createTitledBorder("Prequisite Quest(s)"));
        this.dMd.setViewportView(this.dKF);
        this.dKw.setText("Add");
        this.dKw.addActionListener(new jvj(this));
        this.dKx.setText("Remove");
        this.dKx.addActionListener(new jvg(this));
        this.dKQ.setText("Binary");
        this.dKQ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dKQ.setMargin(new Insets(0, 0, 0, 0));
        this.dKQ.setName("BinaryCheckBox");
        GroupLayout groupLayout25 = new GroupLayout((Container)this.dLM);
        this.dLM.setLayout((LayoutManager)groupLayout25);
        groupLayout25.setHorizontalGroup((GroupLayout.Group)groupLayout25.createParallelGroup(1).add((GroupLayout.Group)groupLayout25.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout25.createParallelGroup(1).add((Component)this.dMd, -1, 283, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout25.createSequentialGroup().add((Component)this.dKw).addPreferredGap(0).add((Component)this.dKx).add(18, 18, 18).add((Component)this.dKQ, -1, 137, Short.MAX_VALUE))).addContainerGap()));
        groupLayout25.setVerticalGroup((GroupLayout.Group)groupLayout25.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout25.createSequentialGroup().add((Component)this.dMd, -1, 271, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout25.createParallelGroup(3).add((Component)this.dKw).add((Component)this.dKx).add((Component)this.dKQ)).addContainerGap()));
        this.dLX.setBorder(BorderFactory.createTitledBorder("Solved Faction Quests Requirements"));
        this.dLz.setText("Required Solved Quests Number :");
        this.dKN.setSelectionMode(0);
        this.dMb.setViewportView(this.dKN);
        this.dJE.setText("Add");
        GroupLayout groupLayout26 = new GroupLayout((Container)this.dLX);
        this.dLX.setLayout((LayoutManager)groupLayout26);
        groupLayout26.setHorizontalGroup((GroupLayout.Group)groupLayout26.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout26.createSequentialGroup().add((Component)this.dKL, 0, 293, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.dJE)).add((GroupLayout.Group)groupLayout26.createSequentialGroup().add((Component)this.dLz).addPreferredGap(0).add((Component)this.dKB, -1, 184, Short.MAX_VALUE)).add((Component)this.dMb, -1, 350, Short.MAX_VALUE));
        groupLayout26.setVerticalGroup((GroupLayout.Group)groupLayout26.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout26.createSequentialGroup().add((GroupLayout.Group)groupLayout26.createParallelGroup(3).add((Component)this.dKL, -2, -1, -2).add((Component)this.dJE)).addPreferredGap(0).add((Component)this.dMb, -1, 182, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout26.createParallelGroup(3).add((Component)this.dLz).add((Component)this.dKB, -2, -1, -2))));
        this.dLV.setBorder(BorderFactory.createTitledBorder("Linked with (Link with the previous story line quest)"));
        this.dLs.setText("Name :");
        this.dLv.setText("Index :");
        GroupLayout groupLayout27 = new GroupLayout((Container)this.dLV);
        this.dLV.setLayout((LayoutManager)groupLayout27);
        groupLayout27.setHorizontalGroup((GroupLayout.Group)groupLayout27.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout27.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout27.createParallelGroup(1).add((Component)this.dLv).add((Component)this.dLs)).addPreferredGap(0).add((GroupLayout.Group)groupLayout27.createParallelGroup(1).add((Component)this.dKM, 0, 244, Short.MAX_VALUE).add((Component)this.dKd, 0, 244, Short.MAX_VALUE)).addContainerGap()));
        groupLayout27.setVerticalGroup((GroupLayout.Group)groupLayout27.createParallelGroup(1).add((GroupLayout.Group)groupLayout27.createSequentialGroup().add((GroupLayout.Group)groupLayout27.createParallelGroup(3).add((Component)this.dLs).add((Component)this.dKd, -2, -1, -2)).addPreferredGap(1).add((GroupLayout.Group)groupLayout27.createParallelGroup(3).add((Component)this.dLv).add((Component)this.dKM, -2, -1, -2))));
        GroupLayout groupLayout28 = new GroupLayout((Container)this.dLP);
        this.dLP.setLayout((LayoutManager)groupLayout28);
        groupLayout28.setHorizontalGroup((GroupLayout.Group)groupLayout28.createParallelGroup(1).add((GroupLayout.Group)groupLayout28.createSequentialGroup().add((GroupLayout.Group)groupLayout28.createParallelGroup(2, false).add((Component)this.dLV, -1, -1, Short.MAX_VALUE).add((Component)this.dLM, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout28.createParallelGroup(1).add((Component)this.dLX, -1, -1, Short.MAX_VALUE).add((Component)this.dLN, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout28.setVerticalGroup((GroupLayout.Group)groupLayout28.createParallelGroup(1).add((GroupLayout.Group)groupLayout28.createSequentialGroup().add((GroupLayout.Group)groupLayout28.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout28.createSequentialGroup().add((Component)this.dLM, -1, -1, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.dLV, -2, 82, -2)).add((GroupLayout.Group)groupLayout28.createSequentialGroup().add((Component)this.dLN, -2, -1, -2).addPreferredGap(0).add((Component)this.dLX, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        this.dLO.setBorder(BorderFactory.createTitledBorder("Races Allowed"));
        this.dJH.setText("Dwarf");
        this.dJH.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJH.setMargin(new Insets(0, 0, 0, 0));
        this.dJI.setText("Human");
        this.dJI.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJI.setMargin(new Insets(0, 0, 0, 0));
        this.dJJ.setText("Mahirim");
        this.dJJ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJJ.setMargin(new Insets(0, 0, 0, 0));
        this.dJK.setText("Mirdain");
        this.dJK.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJK.setMargin(new Insets(0, 0, 0, 0));
        this.dJL.setText("Ork");
        this.dJL.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJL.setMargin(new Insets(0, 0, 0, 0));
        this.dJG.setText("Alfar");
        this.dJG.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJG.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout29 = new GroupLayout((Container)this.dLO);
        this.dLO.setLayout((LayoutManager)groupLayout29);
        groupLayout29.setHorizontalGroup((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((GroupLayout.Group)groupLayout29.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((GroupLayout.Group)groupLayout29.createSequentialGroup().add((Component)this.dJH).add(14, 14, 14).add((Component)this.dJK)).add((GroupLayout.Group)groupLayout29.createSequentialGroup().add((Component)this.dJJ).addPreferredGap(1).add((Component)this.dJL))).addPreferredGap(0).add((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((Component)this.dJG).add((Component)this.dJI)).addContainerGap(52, Short.MAX_VALUE)));
        groupLayout29.setVerticalGroup((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((GroupLayout.Group)groupLayout29.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout29.createParallelGroup(3).add((Component)this.dJH).add((Component)this.dJI).add((Component)this.dJK)).addPreferredGap(0).add((GroupLayout.Group)groupLayout29.createParallelGroup(3).add((Component)this.dJJ).add((Component)this.dJL).add((Component)this.dJG)).addContainerGap(10, Short.MAX_VALUE)));
        GroupLayout groupLayout30 = new GroupLayout((Container)this.dLD);
        this.dLD.setLayout((LayoutManager)groupLayout30);
        groupLayout30.setHorizontalGroup((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((GroupLayout.Group)groupLayout30.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((Component)this.dLP, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout30.createSequentialGroup().add((Component)this.dLK, -2, -1, -2).addPreferredGap(1).add((Component)this.dLO, -2, -1, -2))).addContainerGap()));
        groupLayout30.setVerticalGroup((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((GroupLayout.Group)groupLayout30.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((Component)this.dLK, -2, -1, -2).add((Component)this.dLO, -2, 84, -2)).addPreferredGap(0).add((Component)this.dLP, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.dMg.addTab("Complex Requirements", this.dLD);
        this.dLL.setBorder(BorderFactory.createTitledBorder("Misc"));
        this.dLo.setText("Faction Icon:");
        this.dJR.setText("RESTART IF FAILED");
        this.dJR.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJR.setMargin(new Insets(0, 0, 0, 0));
        this.dJQ.setText("RESTART IF CANCELED");
        this.dJQ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJQ.setMargin(new Insets(0, 0, 0, 0));
        this.dJP.setSelected(true);
        this.dJP.setText("RECORD SCORE");
        this.dJP.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJP.setMargin(new Insets(0, 0, 0, 0));
        this.dKS.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 51, 0), new Color(0, 0, 0)), "Available Every", 0, 0, new Font("Tahoma", 0, 11), new Color(102, 51, 0)));
        this.dKS.setForeground(new Color(204, 0, 0));
        this.dLw.setText("Hours     :");
        this.dLx.setText("Minutes  :");
        this.dLy.setText("Seconds :");
        this.dJO.setSelected(true);
        this.dJO.setText("Available only once");
        this.dJO.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.dJO.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout31 = new GroupLayout((Container)this.dKS);
        this.dKS.setLayout((LayoutManager)groupLayout31);
        groupLayout31.setHorizontalGroup((GroupLayout.Group)groupLayout31.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout31.createSequentialGroup().addContainerGap(34, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout31.createParallelGroup(2, false).add((Component)this.dLy, -1, -1, Short.MAX_VALUE).add((Component)this.dLx, -1, -1, Short.MAX_VALUE).add((Component)this.dLw, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout31.createParallelGroup(1, false).add(2, (Component)this.dKh).add(2, (Component)this.dJZ, -1, 64, Short.MAX_VALUE).add(2, (Component)this.dKK)).addContainerGap()).add((GroupLayout.Group)groupLayout31.createSequentialGroup().add((Component)this.dJO).addContainerGap(50, Short.MAX_VALUE)));
        groupLayout31.setVerticalGroup((GroupLayout.Group)groupLayout31.createParallelGroup(1).add((GroupLayout.Group)groupLayout31.createSequentialGroup().add((GroupLayout.Group)groupLayout31.createParallelGroup(3).add((Component)this.dJZ, -2, -1, -2).add((Component)this.dLw)).addPreferredGap(0).add((GroupLayout.Group)groupLayout31.createParallelGroup(3).add((Component)this.dKh, -2, -1, -2).add((Component)this.dLx)).addPreferredGap(0).add((GroupLayout.Group)groupLayout31.createParallelGroup(1).add((Component)this.dKK, -2, -1, -2).add((Component)this.dLy)).addPreferredGap(0, 16, Short.MAX_VALUE).add((Component)this.dJO)));
        GroupLayout groupLayout32 = new GroupLayout((Container)this.dLL);
        this.dLL.setLayout((LayoutManager)groupLayout32);
        groupLayout32.setHorizontalGroup((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((GroupLayout.Group)groupLayout32.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((Component)this.dKS, -2, -1, -2).add((Component)this.dJR).add((Component)this.dJP).add((Component)this.dJQ)).addPreferredGap(0, 210, Short.MAX_VALUE).add((Component)this.dLo).addPreferredGap(0).add((Component)this.dJW, -2, 232, -2)));
        groupLayout32.setVerticalGroup((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((GroupLayout.Group)groupLayout32.createSequentialGroup().add((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((GroupLayout.Group)groupLayout32.createParallelGroup(3).add((Component)this.dLo).add((Component)this.dJW, -2, -1, -2)).add((GroupLayout.Group)groupLayout32.createSequentialGroup().add((Component)this.dJR).addPreferredGap(0).add((Component)this.dJQ).addPreferredGap(0).add((Component)this.dJP))).addPreferredGap(0).add((Component)this.dKS, -2, -1, -2).addContainerGap(16, Short.MAX_VALUE)));
        this.dLQ.setBorder(BorderFactory.createTitledBorder("SubQuests"));
        this.dJT.setModel(new jvh(this, new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, new String[]{"Name", "Type"}));
        this.dMf.setViewportView(this.dJT);
        this.dJS.setText("Add");
        this.dJS.addActionListener(new jum(this));
        this.dJU.setText("Remove");
        this.dJU.addActionListener(new jun(this));
        GroupLayout groupLayout33 = new GroupLayout((Container)this.dLQ);
        this.dLQ.setLayout((LayoutManager)groupLayout33);
        groupLayout33.setHorizontalGroup((GroupLayout.Group)groupLayout33.createParallelGroup(1).add((GroupLayout.Group)groupLayout33.createSequentialGroup().add((GroupLayout.Group)groupLayout33.createParallelGroup(1).add((GroupLayout.Group)groupLayout33.createSequentialGroup().add((Component)this.dJS).addPreferredGap(0).add((Component)this.dJU)).add((Component)this.dMf, -1, 680, Short.MAX_VALUE)).addContainerGap()));
        groupLayout33.setVerticalGroup((GroupLayout.Group)groupLayout33.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout33.createSequentialGroup().add((Component)this.dMf, -1, 251, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout33.createParallelGroup(3).add((Component)this.dJS).add((Component)this.dJU)).addContainerGap()));
        GroupLayout groupLayout34 = new GroupLayout((Container)this.dLI);
        this.dLI.setLayout((LayoutManager)groupLayout34);
        groupLayout34.setHorizontalGroup((GroupLayout.Group)groupLayout34.createParallelGroup(1).add((GroupLayout.Group)groupLayout34.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout34.createParallelGroup(1).add((Component)this.dLL, -1, -1, Short.MAX_VALUE).add((Component)this.dLQ, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout34.setVerticalGroup((GroupLayout.Group)groupLayout34.createParallelGroup(1).add((GroupLayout.Group)groupLayout34.createSequentialGroup().addContainerGap().add((Component)this.dLL, -2, -1, -2).addPreferredGap(0).add((Component)this.dLQ, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.dMg.addTab("Complex Quest Misc", this.dLI);
        this.alM.setText("Save");
        this.alM.addActionListener(new jup(this));
        this.bvk.setText("Cancel");
        this.bvk.addActionListener(new juq(this));
        this.dJV.setText("Creat Linked ComplexQuest");
        this.dJV.addActionListener(new jus(this));
        this.avr.setText("Load");
        this.dKi.setText("New");
        this.dKi.addActionListener(new jut(this));
        GroupLayout groupLayout35 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout35);
        groupLayout35.setHorizontalGroup((GroupLayout.Group)groupLayout35.createParallelGroup(1).add((GroupLayout.Group)groupLayout35.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout35.createParallelGroup(1).add((Component)this.dMg, -2, 727, -2).add((GroupLayout.Group)groupLayout35.createSequentialGroup().add((Component)this.alM).addPreferredGap(0).add((Component)this.dJV).addPreferredGap(0).add((Component)this.avr).addPreferredGap(0).add((Component)this.dKi).addPreferredGap(0, 314, Short.MAX_VALUE).add((Component)this.bvk))).addContainerGap()));
        groupLayout35.setVerticalGroup((GroupLayout.Group)groupLayout35.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout35.createSequentialGroup().add((Component)this.dMg, -1, 609, Short.MAX_VALUE).addPreferredGap(1).add((GroupLayout.Group)groupLayout35.createParallelGroup(3).add((Component)this.alM).add((Component)this.dJV).add((Component)this.avr).add((Component)this.dKi).add((Component)this.bvk)).addContainerGap()));
        this.pack();
    }

    private void aF(ActionEvent actionEvent) {
        this.agZ();
    }

    private void aG(ActionEvent actionEvent) {
        this.aha();
    }

    private void aH(ActionEvent actionEvent) {
        this.agA();
    }

    private void aI(ActionEvent actionEvent) {
        this.agS();
    }

    private void aJ(ActionEvent actionEvent) {
        this.agT();
    }

    private void aK(ActionEvent actionEvent) {
        this.agO();
    }

    private void aL(ActionEvent actionEvent) {
        this.agP();
    }

    private void p(ActionEvent actionEvent) {
        this.agW();
    }

    private void aM(ActionEvent actionEvent) {
        this.agv();
    }

    private void aN(ActionEvent actionEvent) {
        this.a(this.dKu);
    }

    private void aO(ActionEvent actionEvent) {
        this.a(this.dKp);
    }

    private void aP(ActionEvent actionEvent) {
        this.agU();
    }

    private void aQ(ActionEvent actionEvent) {
        this.agQ();
    }

    private void aR(ActionEvent actionEvent) {
        this.agR();
    }

    private void aS(ActionEvent actionEvent) {
        this.agV();
    }

    private void aT(ActionEvent actionEvent) {
        this.agM();
    }

    private void aU(ActionEvent actionEvent) {
        this.agN();
    }

    private void aV(ActionEvent actionEvent) {
        int n2 = JOptionPane.showConfirmDialog(this, "Do you want to close this window?", "Close Quest Edit Dialog", 0);
        if (n2 != 0) {
            return;
        }
        this.dispose();
    }

    private void aW(ActionEvent actionEvent) {
        this.agu();
    }

    private void aX(ActionEvent actionEvent) {
    }

    public clw(SFQuestDefinition sFQuestDefinition, ldv ldv2) {
        this.dMh = sFQuestDefinition;
        this.dMi = ldv2;
        this.hf();
        this.it();
        this.agn();
        this.addInternalFrameListener(this);
    }

    private void agn() {
        this.dKd.setEnabled(true);
        this.dKd.setEditable(false);
        this.dKj.addMouseListener(new juv(this));
        this.dJM.addActionListener(new jub(this));
        this.dKP.addActionListener(new jud(this));
        this.dLc.setToolTipText("Press enter after editing to evaluate changes");
        this.dLc.addKeyListener(new juf(this));
        this.avr.addActionListener(new jxp(this));
        this.dKb.addActionListener(new jxr(this));
        this.dKP.setEnabled(true);
        this.dKP.setVisible(true);
        this.dKN.setListData(this.dMm);
        this.dJE.addActionListener(new jxl(this));
        this.dKN.addKeyListener(new jxn(this));
        this.dKT.addActionListener(new jxj(this));
        this.dJF.addActionListener(new jxk(this));
        this.dKv.addActionListener(new jxh(this));
        this.dKP.addActionListener(new jxi(this));
        for (int i2 = 0; i2 < QuestMarkerTypes.values().length; ++i2) {
            this.dMn.add(QuestMarkerTypes.values()[i2].getName());
        }
        TableColumn tableColumn = this.dKg.getColumnModel().getColumn(2);
        tableColumn.setCellEditor(new ijm(this, this.dMn));
        tableColumn.setCellRenderer(new lzz(this, this.dMn));
        this.dMq.add(Boolean.TRUE.toString());
        this.dMq.add(Boolean.FALSE.toString());
        TableColumn tableColumn2 = this.dKg.getColumnModel().getColumn(5);
        tableColumn2.setCellEditor(new ijm(this, this.dMq));
        tableColumn2.setCellRenderer(new lzz(this, this.dMq));
        this.dJO.addActionListener(new jxe(this));
        ivg ivg2 = new ivg(this);
        this.dJZ.addChangeListener(ivg2);
        this.dKh.addChangeListener(ivg2);
        this.dKK.addChangeListener(ivg2);
    }

    private void ago() {
        this.dMp = false;
        this.b(SFMinimapMarker$MarkerTypes.FREE);
    }

    private void agp() {
        if (this.dJM.isSelected()) {
            JOptionPane.showMessageDialog(this.fx, "You can not select a SubQuest End Vendor For A Chain Quest");
            return;
        }
        this.dMp = true;
        if (!this.dKb.isSelected()) {
            this.b(SFMinimapMarker$MarkerTypes.VENDOR);
        } else {
            this.b(SFMinimapMarker$MarkerTypes.QUEST_ITEMS);
        }
    }

    private void b(SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes) {
        int n2 = -1;
        n2 = sFMinimapMarker$MarkerTypes == SFMinimapMarker$MarkerTypes.VENDOR ? 5120 : 13376;
        if (this.dMo == null) {
            jxf jxf2 = new jxf(this);
            this.dMo = new jyb(this.fx, jxf2, n2);
            this.fx.aVC().add(this.dMo);
            this.dMo.setVisible(true);
            this.dMo.moveToFront();
        } else {
            this.dMo.setVisible(true);
            this.dMo.moveToFront();
            this.dMo.bVN();
        }
    }

    private void agq() {
        assert (!(this.dMh instanceof SFComplexQuestDefinitionNew));
        assert (((SFSimpleQuestDefinitionNew)this.dMh).QuestEndNpcName != null);
        assert (!((SFSimpleQuestDefinitionNew)this.dMh).QuestEndNpcName.trim().equals(""));
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        if (this.dLc.getText().trim().equals("")) {
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
            this.dKP.setSelected(false);
            this.dLc.setEditable(false);
            this.dLc.setEnabled(false);
        } else {
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = this.dLc.getText();
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = true;
        }
        this.ags();
    }

    private void agr() {
        assert (!(this.dMh instanceof SFComplexQuestDefinitionNew));
        assert (((SFSimpleQuestDefinitionNew)this.dMh).QuestEndNpcName != null);
        assert (!((SFSimpleQuestDefinitionNew)this.dMh).QuestEndNpcName.trim().equals(""));
        String string = this.dKU.getText();
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        if (this.dKP.isSelected()) {
            this.dLc.setText(string);
            this.dLc.setEditable(true);
            this.dLc.setEnabled(true);
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = this.dLc.getText();
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = true;
        } else {
            this.dLc.setText("");
            this.dLc.setEditable(false);
            this.dLc.setEnabled(false);
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
        }
        this.ags();
    }

    private void a(SFQuestMarkerUtil sFQuestMarkerUtil) {
        assert (!(this.dMh instanceof SFComplexQuestDefinitionNew));
        assert (sFQuestMarkerUtil.Caption != null);
        assert (!sFQuestMarkerUtil.Caption.trim().equals(""));
        if (sFQuestMarkerUtil == null) {
            return;
        }
        if (this.dKb.isSelected()) {
            if (!mc.Y(sFQuestMarkerUtil.getFileName())) {
                JOptionPane.showInternalMessageDialog(this, "Selected object is not a quest target item");
                return;
            }
            sFQuestMarkerUtil.Caption = mc.Z(sFQuestMarkerUtil.getFileName());
            assert (sFQuestMarkerUtil.Caption != null);
        } else if (mc.Y(sFQuestMarkerUtil.getFileName())) {
            JOptionPane.showInternalMessageDialog(this, "Selected object is not a valid npc object.");
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        this.dKU.setText(sFQuestMarkerUtil.Caption);
        sFSimpleQuestDefinitionNew.QuestEndNpcName = sFQuestMarkerUtil.Caption;
        sFSimpleQuestDefinitionNew.NonAliveTarget = this.dKb.isSelected();
        this.dKP.setEnabled(true);
        this.agr();
        this.ags();
    }

    private void ags() {
        if (this.dMo != null) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
            sFSimpleQuestDefinitionNew.setReLoadMarkers(true);
            sFSimpleQuestDefinitionNew.loadMarkers();
            this.dMo.bVN();
        }
    }

    private void b(SFQuestMarkerUtil sFQuestMarkerUtil) {
        if (sFQuestMarkerUtil == null) {
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        ArrayList<SFQuestMarkerUtil> arrayList = sFQuestMarkerUtilArray != null ? new ArrayList<SFQuestMarkerUtil>(Arrays.asList(sFQuestMarkerUtilArray)) : new ArrayList();
        for (SFQuestMarkerUtil sFQuestMarkerUtil2 : arrayList) {
            if (!sFQuestMarkerUtil2.equals(sFQuestMarkerUtil)) continue;
            return;
        }
        arrayList.add(sFQuestMarkerUtil);
        sFSimpleQuestDefinitionNew.Markers = arrayList.toArray(new SFQuestMarkerUtil[arrayList.size()]);
        this.agH();
        if (!arrayList.isEmpty()) {
            this.dKg.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
        this.ags();
    }

    private void agt() {
        int n2 = this.dKg.getSelectedRow();
        if (n2 < 0) {
            return;
        }
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        ArrayList<SFQuestMarkerUtil> arrayList = new ArrayList<SFQuestMarkerUtil>(Arrays.asList(sFQuestMarkerUtilArray));
        arrayList.remove(n2);
        sFSimpleQuestDefinitionNew.Markers = arrayList.toArray(new SFQuestMarkerUtil[arrayList.size()]);
        this.agH();
        if (!arrayList.isEmpty()) {
            this.dKg.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
        this.ags();
    }

    private void agu() {
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = this.dMh.Type;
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
            sFQuestDefinition.Type = sFQuestDefinition$QuestTypes != SFQuestDefinition$QuestTypes.COMPLEX_QUEST ? sFQuestDefinition$QuestTypes : SFQuestDefinition$QuestTypes.KILL_QUEST;
        }
        this.a(sFQuestDefinition);
    }

    private void agv() {
        int n2 = JOptionPane.showConfirmDialog(this.fx, "WARNING : After quest type change check again your markers.", "Warning", 2);
        if (n2 != 0) {
            return;
        }
        SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray = SFQuestDefinition$QuestTypes.values();
        ArrayList arrayList = kvs.cgy();
        for (SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes : sFQuestDefinition$QuestTypesArray) {
            if (sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) continue;
            arrayList.add(sFQuestDefinition$QuestTypes);
        }
        SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray2 = arrayList.toArray(new SFQuestDefinition$QuestTypes[arrayList.size()]);
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = (SFQuestDefinition$QuestTypes)((Object)JOptionPane.showInputDialog(this, "Choose new QuestType", "Change Quest Type", 3, null, (Object[])sFQuestDefinition$QuestTypesArray2, (Object)this.dMh.Type));
        if (sFQuestDefinition$QuestTypes == null) {
            return;
        }
        this.dMh.Type = sFQuestDefinition$QuestTypes;
        this.dLg.setText(sFQuestDefinition$QuestTypes.name());
        this.agy();
    }

    private void it() {
        if (this.dMh == null) {
            return;
        }
        this.setTitle("Edit Quest Type [ " + this.dMh.Type.name() + " ]");
        if (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            lmz lmz2 = new lmz(this);
            ((DefaultTableModel)this.dKI.getModel()).addTableModelListener(lmz2);
            kkh kkh2 = new kkh(this);
            ((DefaultTableModel)this.dKX.getModel()).addTableModelListener(kkh2);
            grb grb2 = new grb(this);
            ((DefaultTableModel)this.dKg.getModel()).addTableModelListener(grb2);
        } else {
            Vector<String> vector = new Vector<String>();
            vector.add("No Avatar Selected");
            dux dux2 = hsj.bvJ();
            fcv fcv2 = dux2.awh();
            Object object = dux2.d(fcv2);
            while (object != null) {
                this.a(dux2, (fcv)object, vector);
                object = dux2.e((fcv)object);
            }
            this.dJW.setModel(new DefaultComboBoxModel(vector));
            object = new Vector();
            ((Vector)object).addAll(vector);
            ((Vector)object).remove(0);
            this.dKL.setModel(new DefaultComboBoxModel(object));
            kqt kqt2 = new kqt(this);
            ((DefaultTableModel)this.dKA.getModel()).addTableModelListener(kqt2);
            for (int i2 = 0; i2 < 100; ++i2) {
                this.dKM.addItem(String.valueOf(i2));
            }
            this.dKd.addItem("");
            List list = this.dMr.aCh;
            for (String string : list) {
                this.dKd.addItem(string);
            }
        }
        this.dKN.setSelectionMode(0);
        this.dMg.setMnemonicAt(0, 49);
        this.dMg.setMnemonicAt(1, 50);
        this.dMg.setMnemonicAt(2, 51);
        this.dMg.setMnemonicAt(3, 52);
        this.dMg.setMnemonicAt(4, 53);
        this.dMg.setMnemonicAt(5, 54);
        this.dMg.setMnemonicAt(6, 55);
        this.dMg.setMnemonicAt(7, 56);
        this.agL();
        this.agx();
    }

    private void a(dux dux2, fcv fcv2, Vector vector) {
        int n2 = lft.lbr;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                if (dux2.d(fcv3) == null) {
                    vector.add(fcv3.getName());
                } else {
                    vector.add(fcv3.getName());
                    this.a(dux2, fcv3, vector);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void agw() {
        this.dJZ.setValue(0);
        this.dKh.setValue(0);
        this.dKK.setValue(0);
        this.dKq.setSelectedIndex(0);
        this.dKr.setSelectedIndex(0);
        this.dKs.setSelectedIndex(0);
        this.dKl.setSelectedIndex(0);
        this.dKm.setSelectedIndex(0);
        this.dKn.setSelectedIndex(0);
        this.dxC.setText("");
        this.dKa.setText("");
        this.dKF.setListData(new String[0]);
        ((DefaultTableModel)this.dJT.getModel()).getDataVector().clear();
        this.dKu.setText("");
        this.dKp.setText("");
        this.dKO.setText("");
        this.dJK.setSelected(false);
        this.dJI.setSelected(false);
        this.dJL.setSelected(false);
        this.dJH.setSelected(false);
        this.dJJ.setSelected(false);
        this.dJG.setSelected(false);
        this.dKE.setText("");
        this.dKD.setText("");
        this.dKC.setText("");
        this.dJO.setSelected(false);
        this.dJQ.setSelected(false);
        this.dJR.setSelected(false);
        this.dJP.setSelected(false);
        this.dKJ.setText("");
        this.dJY.setText("");
        this.dKU.setText("");
        this.dKP.setSelected(false);
        this.coV.setText("");
        this.ajI.setText("");
        this.dKV.setText("");
        ((DefaultTableModel)this.dKI.getModel()).getDataVector().clear();
        ((DefaultTableModel)this.dKX.getModel()).getDataVector().clear();
        ((DefaultTableModel)this.dKg.getModel()).getDataVector().clear();
        this.dJM.setSelected(false);
        this.dLb.setText("");
        this.dJM.setSelected(false);
    }

    public void a(SFQuestDefinition sFQuestDefinition) {
        this.agw();
        this.b(sFQuestDefinition);
    }

    private void agx() {
        Vector vector = this.agK();
        this.dKl.setModel(new DefaultComboBoxModel(vector));
        this.dKm.setModel(new DefaultComboBoxModel(vector));
        this.dKn.setModel(new DefaultComboBoxModel(vector));
        this.dKq.setModel(new DefaultComboBoxModel(vector));
        this.dKr.setModel(new DefaultComboBoxModel(vector));
        this.dKs.setModel(new DefaultComboBoxModel(vector));
        this.dKl.setSelectedItem(this.dMh.QuestEndClientSpecialEffect);
        this.dKm.setSelectedItem(this.dMh.QuestEndSourceSpecialEffect);
        this.dKn.setSelectedItem(this.dMh.QuestEndTargetSpecialEffect);
        this.dKq.setSelectedItem(this.dMh.QuestStartClientSpecialEffect);
        this.dKr.setSelectedItem(this.dMh.QuestStartSourceSpecialEffect);
        this.dKs.setSelectedItem(this.dMh.QuestStartTargetSpecialEffect);
        this.ajI.setText(this.dMh.TileLocation);
        this.coV.setText(this.dMh.Filename);
        this.dMm.clear();
        this.dKB.setText("0");
        this.b(this.dMh);
    }

    private void agy() {
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        this.agz();
        switch (this.dMh.Type) {
            case CREATE_OBJECT_QUEST: {
                this.dLS.setBorder(BorderFactory.createTitledBorder("Create Resource(s)"));
                break;
            }
            case DELIVERY_QUEST: {
                this.dLS.setBorder(BorderFactory.createTitledBorder("Deliver Resource(s)"));
                break;
            }
            case GATHER_QUEST: {
                this.dLS.setBorder(BorderFactory.createTitledBorder("Gather Resource(s)"));
                break;
            }
            case KILL_QUEST: {
                this.dLS.setBorder(BorderFactory.createTitledBorder("Kill Creature(s)"));
                break;
            }
            case TALK_QUEST: {
                this.dKX.setEnabled(false);
                this.dKY.setEnabled(false);
                this.dKZ.setEnabled(false);
                this.dLS.setBorder(BorderFactory.createTitledBorder("Disabled.. USE QuestEndVendor as target!"));
                this.dMg.setEnabledAt(5, false);
                break;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                this.dLS.setBorder(BorderFactory.createTitledBorder("Use Skill on Resource(s)"));
                this.dLa.setEnabled(true);
                this.dLb.setEnabled(true);
            }
        }
    }

    private void b(SFQuestDefinition sFQuestDefinition) {
        this.dMh = sFQuestDefinition;
        this.dxC.setText(this.dMh.Name);
        this.dKa.setText(Integer.toString(this.dMh.ID));
        this.dLg.setText(this.dMh.Type.name());
        this.dKu.setText(this.dMh.QuestStartText);
        this.dKp.setText(this.dMh.QuestEndText);
        this.dKO.setText(this.dMh.ShortDescription);
        if (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            int n2;
            this.dKj.setEnabled(false);
            this.dKj.setVisible(false);
            this.dMg.setEnabledAt(2, false);
            this.dMg.setEnabledAt(5, false);
            this.dKG.setEnabled(false);
            this.dKH.setEnabled(false);
            this.dLG.setBorder(BorderFactory.createTitledBorder("SubQuest rewards list (uneditable)"));
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
            this.dKE.setText(Float.toString(sFComplexQuestDefinitionNew.MinGloryRequirement));
            this.dKD.setText(Float.toString(sFComplexQuestDefinitionNew.MinAlignmentRequirement));
            this.dKC.setText(Float.toString(sFComplexQuestDefinitionNew.MaxAlignmentRequirement));
            this.dJO.setSelected(sFComplexQuestDefinitionNew.OneTimeOnly);
            long l2 = sFComplexQuestDefinitionNew.AvailabilityTimeWindow;
            if (sFComplexQuestDefinitionNew.OneTimeOnly) {
                this.dJZ.setValue(0);
                this.dKh.setValue(0);
                this.dKK.setValue(0);
                this.dJZ.setEnabled(false);
                this.dKh.setEnabled(false);
                this.dKK.setEnabled(false);
            } else if (l2 != 0L) {
                n2 = (int)(l2 / 3600000L);
                long l3 = l2 - (long)n2 * 3600000L;
                int n3 = (int)(l3 / 60000L);
                int n4 = (int)((l2 - (long)n3 * 60000L - (long)n2 * 3600000L) / 1000L);
                this.dJZ.setValue(n2);
                this.dKh.setValue(n3);
                this.dKK.setValue(n4);
            }
            this.dJQ.setSelected(sFComplexQuestDefinitionNew.RestartIfCancelled);
            this.dJR.setSelected(sFComplexQuestDefinitionNew.RestartIfFailed);
            this.dJP.setSelected(sFComplexQuestDefinitionNew.HighScoreRecording);
            this.agF();
            this.agE();
            this.agD();
            this.agC();
            this.agB();
            this.dKJ.setText(Integer.toString(sFComplexQuestDefinitionNew.RumourLevelReward));
            this.dJY.setText(Integer.toString(sFComplexQuestDefinitionNew.GloryPointsReward));
            if (sFComplexQuestDefinitionNew.FactionAvatar != null) {
                this.dJW.setSelectedItem(sFComplexQuestDefinitionNew.FactionAvatar);
            }
            this.dJV.setEnabled(false);
            if (sFComplexQuestDefinitionNew.FactionsRequired != null && sFComplexQuestDefinitionNew.FactionsRequired.length > 0) {
                for (String string : sFComplexQuestDefinitionNew.FactionsRequired) {
                    this.dMm.add(string);
                }
                this.dKN.setListData(this.dMm);
                this.dKN.revalidate();
            }
            this.dKB.setText(String.valueOf(sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber));
            this.dKQ.setSelected(sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective);
            n2 = this.dKd.getItemCount();
            assert (n2 != 0);
            this.dKd.setSelectedItem(sFComplexQuestDefinitionNew.StoryLineName);
            this.dKd.revalidate();
            this.dKM.setSelectedItem(String.valueOf(sFComplexQuestDefinitionNew.StoryLineIndex));
            this.dKM.revalidate();
            this.dLf.setEnabled(true);
            this.dLf.setSelected(sFComplexQuestDefinitionNew.TrainingQuest);
        } else {
            this.dLf.setEnabled(false);
            this.dLf.setSelected(false);
            this.agz();
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
            this.agG();
            this.agI();
            this.agJ();
            this.agH();
            this.dKP.setSelected(sFSimpleQuestDefinitionNew.ShowMarkerOnTarget);
            this.dKc.setSelected(sFSimpleQuestDefinitionNew.LinkedSpawnpoints);
            if (sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption != null && !sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption.trim().equals("")) {
                this.dLc.setText(sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption);
                this.dLc.setEditable(true);
                this.dLc.setEnabled(true);
            }
            if (sFSimpleQuestDefinitionNew.QuestEndNpcName == null || sFSimpleQuestDefinitionNew.QuestEndNpcName.trim().equals("")) {
                this.dKP.setSelected(false);
                this.dKP.setEnabled(false);
            }
            this.dKX.setEnabled(true);
            this.dKY.setEnabled(true);
            this.dKZ.setEnabled(true);
            this.dLh.setText("");
            this.dLh.setEditable(false);
            this.dLh.setEnabled(false);
            switch (this.dMh.Type) {
                case CREATE_OBJECT_QUEST: {
                    this.dLS.setBorder(BorderFactory.createTitledBorder("Create Resource(s)"));
                    break;
                }
                case DELIVERY_QUEST: {
                    this.dLS.setBorder(BorderFactory.createTitledBorder("Deliver Resource(s)"));
                    break;
                }
                case GATHER_QUEST: {
                    this.dLS.setBorder(BorderFactory.createTitledBorder("Gather Resource(s)"));
                    break;
                }
                case KILL_QUEST: {
                    this.dLS.setBorder(BorderFactory.createTitledBorder("Kill Creature(s)"));
                    this.dJM.setSelected(sFSimpleQuestDefinitionNew.isChainQuest());
                    break;
                }
                case TALK_QUEST: {
                    this.dKX.setEnabled(false);
                    this.dKY.setEnabled(false);
                    this.dKZ.setEnabled(false);
                    this.dLS.setBorder(BorderFactory.createTitledBorder("Disabled.. USE QuestEndVendor as target!"));
                    this.dMg.setEnabledAt(5, false);
                    break;
                }
                case USE_SKILL_ON_OBJECT_QUEST: {
                    this.dLS.setBorder(BorderFactory.createTitledBorder("Use Skill on Resource(s)"));
                    this.dLa.setEnabled(true);
                    this.dLb.setEnabled(true);
                    this.dLb.setText(sFSimpleQuestDefinitionNew.SkillName);
                    this.dJM.setSelected(sFSimpleQuestDefinitionNew.isChainQuest());
                    this.dKj.setSelected(sFSimpleQuestDefinitionNew.OverrideTextProgression);
                    this.dLh.setText(sFSimpleQuestDefinitionNew.UseSkillMessage);
                    this.dLh.setEditable(true);
                    this.dLh.setEnabled(true);
                }
            }
        }
    }

    private void agz() {
        if (this.dMh.Type != SFQuestDefinition$QuestTypes.KILL_QUEST && this.dMh.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            this.dJM.setSelected(false);
            this.dJM.setEnabled(false);
        } else {
            this.dJM.setEnabled(true);
        }
        if (this.dMh.Type != SFQuestDefinition$QuestTypes.KILL_QUEST && this.dMh.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            this.dKW.setSelected(false);
            this.dKW.setEnabled(false);
            this.dKc.setSelected(false);
            this.dKc.setEnabled(false);
        } else {
            this.dKW.setEnabled(true);
            this.dKc.setEnabled(true);
        }
        if (this.dMh.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            this.dKj.setEnabled(false);
            this.dKj.setVisible(false);
            this.dLb.setText("");
            this.dLb.setEditable(false);
            this.dLb.setEnabled(false);
            this.dLa.setEnabled(false);
        } else {
            this.dKj.setEnabled(true);
            this.dKj.setVisible(true);
            this.dLb.setEditable(true);
            this.dLb.setEnabled(true);
            this.dLa.setEnabled(true);
        }
        if (this.dKP.isSelected()) {
            this.dLc.setEditable(true);
            this.dLc.setEnabled(true);
        } else {
            this.dLc.setEditable(false);
            this.dLc.setEnabled(false);
        }
        this.dJV.setEnabled(true);
        this.dMg.setEnabledAt(2, true);
        this.dMg.setEnabledAt(5, true);
        this.dMg.setEnabledAt(6, false);
        this.dMg.setEnabledAt(7, false);
        this.dKJ.setEnabled(false);
        this.dJY.setEnabled(false);
        this.dKF.setEnabled(false);
        this.dKw.setEnabled(false);
        this.dKx.setEnabled(false);
        this.dKA.setEnabled(false);
        this.dKy.setEnabled(false);
        this.dKz.setEnabled(false);
        this.dLa.setEnabled(false);
        this.dLb.setEnabled(false);
        this.dJN.setEnabled(true);
    }

    private void agA() {
        if (this.dxC.getText().length() == 0) {
            return;
        }
        String string = this.dxC.getText().toLowerCase();
        string = string.replace(" ", "_");
        string = clw.fn(string);
        String string2 = clw.fn(this.ajI.getText()).toLowerCase();
        string = string2 + "_" + string + ".xml";
        this.coV.setText(string);
    }

    static String fn(String string) {
        return string.replaceAll("[^a-zA-Z0-9_]", "");
    }

    private void agB() {
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        String[] stringArray = sFComplexQuestDefinitionNew.RaceRequirement;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string = stringArray[i2];
            if (string.equals("human")) {
                this.dJI.setSelected(true);
                continue;
            }
            if (string.equals("dwarf")) {
                this.dJH.setSelected(true);
                continue;
            }
            if (string.equals("mahirim")) {
                this.dJJ.setSelected(true);
                continue;
            }
            if (string.equals("mirdain")) {
                this.dJK.setSelected(true);
                continue;
            }
            if (string.equals("ork")) {
                this.dJL.setSelected(true);
                continue;
            }
            if (!string.equals("alfar")) continue;
            this.dJG.setSelected(true);
        }
    }

    private void agC() {
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Name");
        vector2.add("Type");
        List list = this.dMi.ckC();
        Map map2 = kvs.cgz();
        for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : list) {
            map2.put(sFSimpleQuestDefinitionNew.ID, sFSimpleQuestDefinitionNew);
        }
        Object object = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
            Object object2 = object[i2];
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)map2.get((int)object2);
            assert (sFSimpleQuestDefinitionNew != null);
            Vector<String> vector3 = new Vector<String>();
            vector3.add(sFSimpleQuestDefinitionNew.Name);
            vector3.add(sFSimpleQuestDefinitionNew.Type.name());
            vector.add(vector3);
        }
        ((DefaultTableModel)this.dJT.getModel()).setDataVector(vector, vector2);
    }

    private void agD() {
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        Vector<String> vector = new Vector<String>();
        List list = this.dMi.ckB();
        Map map2 = kvs.cgz();
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 : list) {
            map2.put(sFComplexQuestDefinitionNew2.ID, sFComplexQuestDefinitionNew2);
        }
        Object object = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
        for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
            Object object2 = object[i2];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew3 = (SFComplexQuestDefinitionNew)map2.get((int)object2);
            assert (sFComplexQuestDefinitionNew3 != null) : " Complex Quest :" + (int)object2 + " doesn't exist in map";
            vector.add(sFComplexQuestDefinitionNew3.Name);
        }
        this.dKF.setListData(vector);
    }

    private void agE() {
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("SkillName");
        vector2.add("Value");
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        for (int i2 = 0; i2 < sFComplexQuestDefinitionNew$SFSkillRequirementArray.length; ++i2) {
            SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew$SFSkillRequirementArray[i2];
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName);
            vector3.add(Float.valueOf(sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel));
            vector.add(vector3);
        }
        ((DefaultTableModel)this.dKA.getModel()).setDataVector(vector, vector2);
    }

    private void agF() {
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Reward");
        vector2.add("Amount");
        vector2.add("Type");
        vector2.add("From SubQuest");
        vector2.add("Probability");
        List list = this.dMi.ckC();
        Map map2 = kvs.cgz();
        for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : list) {
            map2.put(sFSimpleQuestDefinitionNew.ID, sFSimpleQuestDefinitionNew);
        }
        Object object = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
            Object object2 = object[i2];
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)map2.get((int)object2);
            if (sFSimpleQuestDefinitionNew == null) continue;
            SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
            for (int i3 = 0; i3 < sFQuestDefinition$SFRewardsArray.length; ++i3) {
                SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[i3];
                Vector<Object> vector3 = new Vector<Object>();
                vector3.add(sFQuestDefinition$SFRewards.ResourceName);
                vector3.add(sFQuestDefinition$SFRewards.Amount);
                vector3.add("RESOURCE");
                vector3.add(sFSimpleQuestDefinitionNew.Name);
                vector3.add(Float.valueOf(sFQuestDefinition$SFRewards.Probability));
                vector.add(vector3);
            }
        }
        ((DefaultTableModel)this.dKI.getModel()).setDataVector(vector, vector2);
    }

    private void agG() {
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Reward");
        vector2.add("Amount");
        vector2.add("Type");
        vector2.add("From SubQuest");
        vector2.add("Probability");
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        for (int i2 = 0; i2 < sFQuestDefinition$SFRewardsArray.length; ++i2) {
            SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[i2];
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(sFQuestDefinition$SFRewards.ResourceName);
            vector3.add(sFQuestDefinition$SFRewards.Amount);
            vector3.add("RESOURCE");
            vector3.add(sFSimpleQuestDefinitionNew.Name);
            vector3.add(Float.valueOf(sFQuestDefinition$SFRewards.Probability));
            vector.add(vector3);
        }
        ((DefaultTableModel)this.dKI.getModel()).setDataVector(vector, vector2);
    }

    private void agH() {
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        ((DefaultTableModel)this.dKg.getModel()).getDataVector().clear();
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        if (sFQuestMarkerUtilArray != null) {
            for (int i2 = 0; i2 < sFQuestMarkerUtilArray.length; ++i2) {
                SFQuestMarkerUtil sFQuestMarkerUtil = sFQuestMarkerUtilArray[i2];
                Vector<Object> vector = new Vector<Object>();
                if (sFQuestMarkerUtil.getMarkerTargetType().equals(SFMinimapMarker$MarkerTypes.FREE.name())) {
                    vector.add("Static");
                } else {
                    vector.add(sFQuestMarkerUtil.getFileName());
                }
                vector.add(sFQuestMarkerUtil.Caption);
                vector.add(sFQuestMarkerUtil.MarkerIconType);
                if (sFQuestMarkerUtil.getMarkerTargetType().equals(SFMinimapMarker$MarkerTypes.FREE.name())) {
                    vector.add(sFQuestMarkerUtil.getPosition());
                } else {
                    vector.add("Dynamic");
                }
                vector.add(sFQuestMarkerUtil.getMarkerTargetType());
                vector.add(Boolean.valueOf(sFQuestMarkerUtil.isVisible()).toString());
                ((DefaultTableModel)this.dKg.getModel()).addRow(vector);
            }
            ((DefaultTableModel)this.dKg.getModel()).fireTableDataChanged();
        }
    }

    private void agI() {
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Name");
        vector2.add("Amount");
        vector2.add("Least Targets");
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            vector3.add(sFQuestDefinition$SFResourceAndQuantity.Amount);
            vector3.add(sFQuestDefinition$SFResourceAndQuantity.LeastTargets);
            vector.add(vector3);
        }
        ((DefaultTableModel)this.dKX.getModel()).setDataVector(vector, vector2);
    }

    private void agJ() {
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        this.dKU.setText(sFSimpleQuestDefinitionNew.QuestEndNpcName);
        this.dLe.setText(sFSimpleQuestDefinitionNew.getTimeLimit());
        this.dKW.setSelected(sFSimpleQuestDefinitionNew.SurvivalMode);
        this.dKV.setText(sFSimpleQuestDefinitionNew.QuestFinishedText);
        this.dKk.setText(sFSimpleQuestDefinitionNew.QuestDiaryText);
        this.dKb.setSelected(sFSimpleQuestDefinitionNew.NonAliveTarget);
        this.dKP.setSelected(sFSimpleQuestDefinitionNew.ShowMarkerOnTarget);
    }

    private Vector agK() {
        Map map2 = hsj.bvM();
        Vector<String> vector = new Vector<String>();
        vector.add("NONE");
        Iterator iterator = map2.values().iterator();
        Object var4_4 = null;
        String string = null;
        while (iterator.hasNext()) {
            var4_4 = iterator.next();
            if (!(var4_4 instanceof String) || !(string = (String)var4_4).toLowerCase().startsWith("se_quest")) continue;
            vector.add(string);
        }
        Collections.sort(vector);
        return vector;
    }

    private void a(JTextPane jTextPane) {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Quest Variables");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Variable");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new jws(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        JList jList = new JList();
        jList.setListData(this.dMk);
        jScrollPane.getViewport().add(jList);
        jButton.addActionListener(new jwj(this, jList, jTextPane));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(200, 150);
        jDialog.setLocationRelativeTo(this);
        jDialog.setVisible(true);
    }

    private void agL() {
        SFQuestTextVariables[] sFQuestTextVariablesArray = SFQuestTextVariables.values();
        for (int i2 = SFQuestTextVariables.ALFAR_NEGATIVE.ordinal(); i2 < sFQuestTextVariablesArray.length; ++i2) {
            this.dMk.add(sFQuestTextVariablesArray[i2].getName());
        }
    }

    private void agM() {
        int n2 = this.dKI.getSelectedRow();
        if (n2 < 0) {
            return;
        }
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        ArrayList<SFQuestDefinition$SFRewards> arrayList = new ArrayList<SFQuestDefinition$SFRewards>(Arrays.asList(sFQuestDefinition$SFRewardsArray));
        arrayList.remove(n2);
        sFSimpleQuestDefinitionNew.Rewards = arrayList.toArray(new SFQuestDefinition$SFRewards[arrayList.size()]);
        this.agG();
        if (!arrayList.isEmpty()) {
            this.dKI.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    private void agN() {
        hok hok2 = new hok((Frame)this.fx, false, "r_Items", new jwm(this));
        hok2.setLocationRelativeTo(this);
        hok2.ls(false);
        hok2.setVisible(true);
    }

    private void agO() {
        int n2 = this.dKX.getSelectedRow();
        if (n2 < 0) {
            return;
        }
        assert (this.dMh.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        ArrayList<SFQuestDefinition$SFResourceAndQuantity> arrayList = new ArrayList<SFQuestDefinition$SFResourceAndQuantity>(Arrays.asList(sFQuestDefinition$SFResourceAndQuantityArray));
        arrayList.remove(n2);
        sFSimpleQuestDefinitionNew.TargetedResources = arrayList.toArray(new SFQuestDefinition$SFResourceAndQuantity[arrayList.size()]);
        this.agI();
        if (!arrayList.isEmpty()) {
            this.dKX.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    private void agP() {
        hok hok2 = new hok((Frame)this.fx, false, "Resource", new jwo(this));
        hok2.dq(true);
        hok2.setLocationRelativeTo(this);
        hok2.ls(false);
        hok2.setVisible(true);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void agQ() {
        boe boe2 = new boe((Frame)this.fx, true, new jwq(this));
        boe2.setLocationRelativeTo(this);
        boe2.setVisible(true);
    }

    private void agR() {
        int n2 = this.dKA.getSelectedRow();
        if (n2 < 0) {
            return;
        }
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement> arrayList = new ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement>(Arrays.asList(sFComplexQuestDefinitionNew$SFSkillRequirementArray));
        arrayList.remove(n2);
        sFComplexQuestDefinitionNew.SkillRequirement = arrayList.toArray(new SFComplexQuestDefinitionNew$SFSkillRequirement[arrayList.size()]);
        this.agE();
        if (!arrayList.isEmpty()) {
            this.dKA.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    private void fo(String string) {
        dkh.c(0, this.getClass().getSimpleName(), "addSkillRequireMent() : New Skill =" + string);
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement> arrayList = new ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement>(Arrays.asList(sFComplexQuestDefinitionNew$SFSkillRequirementArray));
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = sFComplexQuestDefinitionNew;
        sFComplexQuestDefinitionNew2.getClass();
        SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = new SFComplexQuestDefinitionNew$SFSkillRequirement(sFComplexQuestDefinitionNew2);
        sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel = 10.0f;
        sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName = string;
        arrayList.add(sFComplexQuestDefinitionNew$SFSkillRequirement);
        sFComplexQuestDefinitionNew.SkillRequirement = arrayList.toArray(new SFComplexQuestDefinitionNew$SFSkillRequirement[arrayList.size()]);
        this.agE();
        if (!arrayList.isEmpty()) {
            this.dKA.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    private void agS() {
        int n2;
        int n3 = this.dJT.getSelectedRow();
        if (n3 < 0) {
            return;
        }
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        ArrayList arrayList = kvs.cgy();
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (n2 = 0; n2 < nArray.length; ++n2) {
            arrayList.add(nArray[n2]);
        }
        arrayList.remove(n3);
        nArray = new int[arrayList.size()];
        n2 = 0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            int n4;
            nArray[n2] = n4 = ((Integer)iterator.next()).intValue();
            ++n2;
        }
        sFComplexQuestDefinitionNew.SubQuestIDs = nArray;
        this.agC();
    }

    private void agT() {
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        List list = this.dMi.ckC();
        Collections.sort(list, new bnd(this));
        Object[] objectArray = list.toArray(new SFSimpleQuestDefinitionNew[list.size()]);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)JOptionPane.showInputDialog(this, "Add Sub Quest", "", -1, null, objectArray, (Object)this.dMh.Type);
        if (sFSimpleQuestDefinitionNew == null) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] != sFSimpleQuestDefinitionNew.ID) continue;
            dkh.c(4, this.getClass().getSimpleName(), "addSubQuest() : SubQuest with ID [" + sFSimpleQuestDefinitionNew.ID + "] already exists!");
            return;
        }
        int[] nArray2 = new int[nArray.length + 1];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        nArray2[nArray.length] = sFSimpleQuestDefinitionNew.ID;
        sFComplexQuestDefinitionNew.SubQuestIDs = nArray2;
        this.agC();
    }

    private void agU() {
        int n2;
        int n3 = this.dKF.getSelectedIndex();
        if (n3 < 0) {
            return;
        }
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
        ArrayList arrayList = kvs.cgy();
        int[] nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
        for (n2 = 0; n2 < nArray.length; ++n2) {
            arrayList.add(nArray[n2]);
        }
        arrayList.remove(n3);
        nArray = new int[arrayList.size()];
        n2 = 0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            int n4;
            nArray[n2] = n4 = ((Integer)iterator.next()).intValue();
            ++n2;
        }
        sFComplexQuestDefinitionNew.SolvedQuestsRequirement = nArray;
        this.agD();
    }

    private void agV() {
        assert (this.dMh.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        List list = this.dMi.ckB();
        Object[] objectArray = list.toArray(new SFComplexQuestDefinitionNew[list.size()]);
        Arrays.sort(objectArray);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)JOptionPane.showInputDialog(this, "Choose a Required COMPLEX_QUEST to add:", "Add COMPLEX_QUEST", -1, null, objectArray, (Object)this.dMh.Type);
        if (sFComplexQuestDefinitionNew == null) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = (SFComplexQuestDefinitionNew)this.dMh;
        int[] nArray = sFComplexQuestDefinitionNew2.SolvedQuestsRequirement;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] != sFComplexQuestDefinitionNew.ID) continue;
            dkh.c(4, this.getClass().getSimpleName(), "addPreRequisiteQuest() : COMPLEX_QUEST with ID [" + sFComplexQuestDefinitionNew.ID + "] already added!");
            return;
        }
        int[] nArray2 = new int[nArray.length + 1];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        nArray2[nArray.length] = sFComplexQuestDefinitionNew.ID;
        sFComplexQuestDefinitionNew2.SolvedQuestsRequirement = nArray2;
        this.agD();
    }

    private boolean agW() {
        this.agX();
        if (!this.agY()) {
            JOptionPane.showMessageDialog(this, "Cannot save Quest in Database. Quest is not valid!", "Save Error", 0);
            return false;
        }
        try {
            this.dMi.d(this.dMh);
        }
        catch (SQLException sQLException) {
            sQLException.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving Quest! Error = " + sQLException.getMessage(), "Save Error", 0);
            return false;
        }
        JOptionPane.showMessageDialog(this, "[" + this.dMh.Type.name() + "] Quest [" + this.dMh.Name + "] saved!", "Save Complete", 1);
        return true;
    }

    private void agX() {
        this.dMh.Name = this.dxC.getText();
        this.dMh.ShortDescription = this.dKO.getText();
        this.dMh.QuestEndText = this.dKp.getText();
        this.dMh.QuestStartText = this.dKu.getText();
        this.dMh.TileLocation = this.ajI.getText();
        this.dMh.Filename = this.coV.getText();
        if (this.dKl.getSelectedItem() != null && this.dKl.getSelectedIndex() != 0) {
            this.dMh.QuestEndClientSpecialEffect = (String)this.dKl.getSelectedItem();
        }
        if (this.dKm.getSelectedItem() != null && this.dKm.getSelectedIndex() != 0) {
            this.dMh.QuestEndSourceSpecialEffect = (String)this.dKm.getSelectedItem();
        }
        if (this.dKn.getSelectedItem() != null && this.dKn.getSelectedIndex() != 0) {
            this.dMh.QuestEndTargetSpecialEffect = (String)this.dKn.getSelectedItem();
        }
        if (this.dKq.getSelectedItem() != null && this.dKq.getSelectedIndex() != 0) {
            this.dMh.QuestStartClientSpecialEffect = (String)this.dKq.getSelectedItem();
        }
        if (this.dKr.getSelectedItem() != null && this.dKr.getSelectedIndex() != 0) {
            this.dMh.QuestStartSourceSpecialEffect = (String)this.dKr.getSelectedItem();
        }
        if (this.dKs.getSelectedItem() != null && this.dKs.getSelectedIndex() != 0) {
            this.dMh.QuestStartTargetSpecialEffect = (String)this.dKs.getSelectedItem();
        }
        if (this.dMh instanceof SFComplexQuestDefinitionNew) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dMh;
            try {
                long l2;
                long l3;
                if (this.dJW.getSelectedItem() != null && this.dJW.getSelectedIndex() > 0) {
                    sFComplexQuestDefinitionNew.FactionAvatar = this.dJW.getSelectedItem().toString();
                }
                sFComplexQuestDefinitionNew.GloryPointsReward = Integer.parseInt(this.dJY.getText());
                sFComplexQuestDefinitionNew.HighScoreRecording = this.dJP.isSelected();
                sFComplexQuestDefinitionNew.MinGloryRequirement = Float.parseFloat(this.dKE.getText());
                sFComplexQuestDefinitionNew.MinAlignmentRequirement = Float.parseFloat(this.dKD.getText());
                sFComplexQuestDefinitionNew.MaxAlignmentRequirement = Float.parseFloat(this.dKC.getText());
                sFComplexQuestDefinitionNew.OneTimeOnly = this.dJO.isSelected();
                sFComplexQuestDefinitionNew.RestartIfCancelled = this.dJQ.isSelected();
                sFComplexQuestDefinitionNew.RestartIfFailed = this.dJR.isSelected();
                sFComplexQuestDefinitionNew.RumourLevelReward = Integer.parseInt(this.dKJ.getText());
                sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber = Integer.parseInt(this.dKB.getText());
                sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective = this.dKQ.isSelected();
                sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber = Integer.parseInt(this.dKB.getText());
                sFComplexQuestDefinitionNew.FactionsRequired = this.dMm.toArray(new String[this.dMm.size()]);
                if (this.dKd.getSelectedItem() != null) {
                    sFComplexQuestDefinitionNew.StoryLineName = this.dKd.getSelectedItem().toString();
                }
                if (this.dKM.getSelectedItem() != null) {
                    sFComplexQuestDefinitionNew.StoryLineIndex = Integer.parseInt(this.dKM.getSelectedItem().toString());
                }
                sFComplexQuestDefinitionNew.TrainingQuest = this.dLf.isSelected();
                long l4 = (long)Integer.parseInt(this.dJZ.getValue().toString()) * 3600000L;
                long l5 = l4 + (l3 = (long)Integer.parseInt(this.dKh.getValue().toString()) * 60000L) + (l2 = (long)Integer.parseInt(this.dKK.getValue().toString()) * 1000L);
                if (l5 > 0L) {
                    sFComplexQuestDefinitionNew.AvailabilityTimeWindow = l5;
                }
                ArrayList arrayList = kvs.cgy();
                if (this.dJI.isSelected()) {
                    arrayList.add("human");
                }
                if (this.dJH.isSelected()) {
                    arrayList.add("dwarf");
                }
                if (this.dJG.isSelected()) {
                    arrayList.add("alfar");
                }
                if (this.dJJ.isSelected()) {
                    arrayList.add("mahirim");
                }
                if (this.dJK.isSelected()) {
                    arrayList.add("mirdain");
                }
                if (this.dJL.isSelected()) {
                    arrayList.add("ork");
                }
                sFComplexQuestDefinitionNew.RaceRequirement = arrayList.toArray(new String[arrayList.size()]);
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, this.getClass().getSimpleName(), "saveData() : Problem with number formatting!");
                numberFormatException.printStackTrace();
                JOptionPane.showMessageDialog(this, "Cannot save Quest in Database. Quest is not valid!", "Number Formatting Error!", 0);
                return;
            }
        } else {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.dMh;
            sFSimpleQuestDefinitionNew.QuestEndNpcName = this.dKU.getText();
            sFSimpleQuestDefinitionNew.SurvivalMode = this.dKW.isSelected();
            sFSimpleQuestDefinitionNew.QuestFinishedText = this.dKV.getText();
            sFSimpleQuestDefinitionNew.QuestDiaryText = this.dKk.getText();
            sFSimpleQuestDefinitionNew.SkillName = this.dLb.getText();
            sFSimpleQuestDefinitionNew.LinkedSpawnpoints = this.dKc.isSelected();
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = this.dKP.isSelected();
            sFSimpleQuestDefinitionNew.NonAliveTarget = this.dKb.isSelected();
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = this.dLc.getText();
            sFSimpleQuestDefinitionNew.setTimeLimit(this.dLe.getText());
            switch (sFSimpleQuestDefinitionNew.Type) {
                case USE_SKILL_ON_OBJECT_QUEST: {
                    sFSimpleQuestDefinitionNew.UseSkillMessage = this.dLh.getText();
                }
                case KILL_QUEST: {
                    sFSimpleQuestDefinitionNew.setChainQuest(this.dJM.isSelected());
                }
            }
        }
    }

    private boolean agY() {
        if (this.dMh.Name.length() == 0) {
            return false;
        }
        if (this.dMh.QuestStartText.length() == 0 && this.dMh.QuestEndText.length() == 0 && this.dMh.ShortDescription.length() == 0) {
            dkh.c(5, this.getClass().getSimpleName(), "checkQuestIsValid() : Quest is missing text!");
            return false;
        }
        return true;
    }

    private void agZ() {
        boe boe2 = new boe((Frame)this.fx, true, new jwf(this));
        boe2.dq(true);
        boe2.setLocationRelativeTo(this);
        boe2.setVisible(true);
    }

    private void aha() {
        boolean bl2 = this.agW();
        if (!bl2) {
            JOptionPane.showMessageDialog(this, "Cannot create Complex wrapper Quest. This SubQuest is invalid. Fix this quest first.", "Error creating Complex Wrapper Quest", 0);
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = new SFComplexQuestDefinitionNew();
        sFComplexQuestDefinitionNew.Type = SFQuestDefinition$QuestTypes.COMPLEX_QUEST;
        sFComplexQuestDefinitionNew.SubQuestIDs = new int[]{this.dMh.ID};
        clw clw2 = new clw(sFComplexQuestDefinitionNew, this.dMi);
        clw2.a(this.fx);
        clw2.a(this.dMj);
        this.fx.aVC().add(clw2);
        clw2.setVisible(true);
    }

    public void a(hjg hjg2) {
        this.dMj = hjg2;
    }

    @Override
    public void internalFrameOpened(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameIconified(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        System.out.println("Closing.");
        if (this.dMo != null) {
            this.dMo.dispose();
        }
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameDeactivated(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameDeiconified(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
        System.out.println("Closed.");
        if (this.dMo != null) {
            this.dMo.dispose();
        }
    }

    static /* synthetic */ void a(clw clw2, ActionEvent actionEvent) {
        clw2.aM(actionEvent);
    }

    static /* synthetic */ void b(clw clw2, ActionEvent actionEvent) {
        clw2.aH(actionEvent);
    }

    static /* synthetic */ void c(clw clw2, ActionEvent actionEvent) {
        clw2.aX(actionEvent);
    }

    static /* synthetic */ void d(clw clw2, ActionEvent actionEvent) {
        clw2.aN(actionEvent);
    }

    static /* synthetic */ void e(clw clw2, ActionEvent actionEvent) {
        clw2.aO(actionEvent);
    }

    static /* synthetic */ void f(clw clw2, ActionEvent actionEvent) {
        clw2.aU(actionEvent);
    }

    static /* synthetic */ void g(clw clw2, ActionEvent actionEvent) {
        clw2.aT(actionEvent);
    }

    static /* synthetic */ void h(clw clw2, ActionEvent actionEvent) {
        clw2.aL(actionEvent);
    }

    static /* synthetic */ void i(clw clw2, ActionEvent actionEvent) {
        clw2.aK(actionEvent);
    }

    static /* synthetic */ void j(clw clw2, ActionEvent actionEvent) {
        clw2.aF(actionEvent);
    }

    static /* synthetic */ void k(clw clw2, ActionEvent actionEvent) {
        clw2.aQ(actionEvent);
    }

    static /* synthetic */ void l(clw clw2, ActionEvent actionEvent) {
        clw2.aR(actionEvent);
    }

    static /* synthetic */ void m(clw clw2, ActionEvent actionEvent) {
        clw2.aS(actionEvent);
    }

    static /* synthetic */ void n(clw clw2, ActionEvent actionEvent) {
        clw2.aP(actionEvent);
    }

    static /* synthetic */ void o(clw clw2, ActionEvent actionEvent) {
        clw2.aJ(actionEvent);
    }

    static /* synthetic */ void p(clw clw2, ActionEvent actionEvent) {
        clw2.aI(actionEvent);
    }

    static /* synthetic */ void q(clw clw2, ActionEvent actionEvent) {
        clw2.p(actionEvent);
    }

    static /* synthetic */ void r(clw clw2, ActionEvent actionEvent) {
        clw2.aV(actionEvent);
    }

    static /* synthetic */ void s(clw clw2, ActionEvent actionEvent) {
        clw2.aG(actionEvent);
    }

    static /* synthetic */ void t(clw clw2, ActionEvent actionEvent) {
        clw2.aW(actionEvent);
    }

    static /* synthetic */ SFQuestDefinition a(clw clw2) {
        return clw2.dMh;
    }

    static /* synthetic */ JCheckBox b(clw clw2) {
        return clw2.dKj;
    }

    static /* synthetic */ JCheckBox c(clw clw2) {
        return clw2.dJM;
    }

    static /* synthetic */ JTextField d(clw clw2) {
        return clw2.dKU;
    }

    static /* synthetic */ frh e(clw clw2) {
        return clw2.fx;
    }

    static /* synthetic */ JButton f(clw clw2) {
        return clw2.dKT;
    }

    static /* synthetic */ JCheckBox g(clw clw2) {
        return clw2.dKb;
    }

    static /* synthetic */ JCheckBox h(clw clw2) {
        return clw2.dKP;
    }

    static /* synthetic */ JTextField i(clw clw2) {
        return clw2.dLc;
    }

    static /* synthetic */ void j(clw clw2) {
        clw2.ags();
    }

    static /* synthetic */ void k(clw clw2) {
        clw2.agr();
    }

    static /* synthetic */ void l(clw clw2) {
        clw2.agq();
    }

    static /* synthetic */ hjg m(clw clw2) {
        return clw2.dMj;
    }

    static /* synthetic */ JComboBox n(clw clw2) {
        return clw2.dKL;
    }

    static /* synthetic */ Vector o(clw clw2) {
        return clw2.dMm;
    }

    static /* synthetic */ JList p(clw clw2) {
        return clw2.dKN;
    }

    static /* synthetic */ void q(clw clw2) {
        clw2.agp();
    }

    static /* synthetic */ void r(clw clw2) {
        clw2.ago();
    }

    static /* synthetic */ void s(clw clw2) {
        clw2.agt();
    }

    static /* synthetic */ JCheckBox t(clw clw2) {
        return clw2.dJO;
    }

    static /* synthetic */ JSpinner u(clw clw2) {
        return clw2.dJZ;
    }

    static /* synthetic */ JSpinner v(clw clw2) {
        return clw2.dKh;
    }

    static /* synthetic */ JSpinner w(clw clw2) {
        return clw2.dKK;
    }

    static /* synthetic */ jyb a(clw clw2, jyb jyb2) {
        clw2.dMo = jyb2;
        return clw2.dMo;
    }

    static /* synthetic */ void a(clw clw2, SFQuestMarkerUtil sFQuestMarkerUtil) {
        clw2.b(sFQuestMarkerUtil);
    }

    static /* synthetic */ boolean x(clw clw2) {
        return clw2.dMp;
    }

    static /* synthetic */ void b(clw clw2, SFQuestMarkerUtil sFQuestMarkerUtil) {
        clw2.a(sFQuestMarkerUtil);
    }

    static /* synthetic */ String y(clw clw2) {
        return clw2.dMl;
    }

    static /* synthetic */ void z(clw clw2) {
        clw2.agG();
    }

    static /* synthetic */ JTable A(clw clw2) {
        return clw2.dKI;
    }

    static /* synthetic */ void B(clw clw2) {
        clw2.agI();
    }

    static /* synthetic */ JTable C(clw clw2) {
        return clw2.dKX;
    }

    static /* synthetic */ void a(clw clw2, String string) {
        clw2.fo(string);
    }

    static /* synthetic */ JTextField D(clw clw2) {
        return clw2.dLb;
    }
}

