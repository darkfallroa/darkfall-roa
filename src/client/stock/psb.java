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
import java.util.Objects;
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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class psb
extends JInternalFrame
implements InternalFrameListener {
    private JButton cbfq;
    private JButton cbfr;
    private JCheckBox cbfs;
    private JCheckBox cbft;
    private JCheckBox cbfu;
    private JCheckBox cbfv;
    private JCheckBox cbfw;
    private JCheckBox cbfx;
    JCheckBox cbfy;
    private JButton cbfz;
    private JButton byxm;
    JCheckBox cbga;
    private JCheckBox cbgb;
    private JCheckBox cbgc;
    private JCheckBox cbgd;
    private JButton cbge;
    private JTable cbgf;
    private JButton cbgg;
    private JButton cbgh;
    private JComboBox cbgi;
    private JButton cbgj;
    private JTextField bxjl;
    private JTextField cbgk;
    JSpinner cbgl;
    private JTextField cbgm;
    JCheckBox cbgn;
    private JCheckBox cbgo;
    private JComboBox cbgp;
    private JButton bwcv;
    private JPanel cbgq;
    private JScrollPane cbgr;
    private JTable cbgs;
    JSpinner cbgt;
    private JTextField bwre;
    private JButton cbgu;
    JCheckBox cbgv;
    private JTextPane cbgw;
    private JComboBox cbgx;
    private JComboBox cbgy;
    private JComboBox cbgz;
    private JButton cbha;
    private JTextPane cbhb;
    private JComboBox cbhc;
    private JComboBox cbhd;
    private JComboBox cbhe;
    private JButton cbhf;
    private JTextPane cbhg;
    private JButton cbhh;
    private JButton cbhi;
    private JButton cbhj;
    private JButton cbhk;
    private JButton cbhl;
    private JTable cbhm;
    private JTextField cbhn;
    private JTextField cbho;
    private JTextField cbhp;
    private JTextField cbhq;
    private JList cbhr;
    private JButton cbhs;
    private JButton cbht;
    JTable cbhu;
    private JTextField cbhv;
    private JButton bxfs;
    JSpinner cbhw;
    JComboBox cbhx;
    private JComboBox cbhy;
    JList cbhz;
    private JTextPane cbia;
    JCheckBox cbib;
    private JCheckBox cbic;
    private JPanel cbid;
    private JPanel cbie;
    JButton cbif;
    JTextField cbig;
    private JTextPane cbih;
    private JCheckBox cbii;
    JTable cbij;
    private JButton cbik;
    private JButton cbil;
    private JButton cbim;
    JTextField cbin;
    JTextField cbio;
    private JPanel cbip;
    private JTextField bxpk;
    private JTextField cbiq;
    private JCheckBox cbir;
    private JTextField cbis;
    private JTextPane cbit;
    private JLabel icj;
    private JLabel cbiu;
    private JLabel cbiv;
    private JLabel cbiw;
    private JLabel cbix;
    private JLabel cbiy;
    private JLabel cbiz;
    private JLabel cbja;
    private JLabel cbjb;
    private JLabel cbjc;
    private JLabel ick;
    private JLabel cbjd;
    private JLabel cbje;
    private JLabel cbjf;
    private JLabel cbjg;
    private JLabel cbjh;
    private JLabel cbji;
    private JLabel cbjj;
    private JLabel cbjk;
    private JLabel bwce;
    private JLabel cbjl;
    private JLabel hzx;
    private JLabel bphl;
    private JLabel bphm;
    private JLabel bxrm;
    private JLabel bxrn;
    private JLabel bxro;
    private JPanel bwcf;
    private JPanel cbjm;
    private JPanel cbjn;
    private JPanel cbjo;
    private JPanel cbjp;
    private JPanel cbjq;
    private JPanel cbjr;
    private JPanel cbjs;
    private JPanel cbjt;
    private JPanel cbju;
    private JPanel bwcg;
    private JPanel cbjv;
    private JPanel cbjw;
    private JPanel cbjx;
    private JPanel cbjy;
    private JPanel cbjz;
    private JPanel cbka;
    private JPanel cbkb;
    private JPanel cbkc;
    private JPanel cbkd;
    private JPanel cbke;
    private JPanel bwih;
    private JPanel cbkf;
    private JPanel cbkg;
    private JPanel ibi;
    private JPanel ibj;
    private JPanel ibk;
    private JPanel bxan;
    private JPanel byvs;
    private JPanel byvt;
    private JScrollPane hzy;
    private JScrollPane cbkh;
    private JScrollPane cbki;
    private JScrollPane cbkj;
    private JScrollPane cbkk;
    private JScrollPane hzz;
    private JScrollPane bxao;
    private JScrollPane byvu;
    private JScrollPane cbkl;
    private JScrollPane cbkm;
    private JScrollPane cbkn;
    private JScrollPane cbko;
    private JTabbedPane cbkp;
    SFQuestDefinition cbkq;
    private psa cbee;
    nvt bwdk;
    pug cbkr = null;
    private Vector cbks = new Vector();
    String cbkt = "#";
    Vector cbku = new Vector();
    private Vector cbkv = new Vector();
    oac cbkw = null;
    boolean cbkx = false;
    private Vector cbky = new Vector();
    private final puq cbkz = new puq();

    private void cpz() {
        this.cbkp = new JTabbedPane();
        this.bwcf = new JPanel();
        this.ibi = new JPanel();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bwce = new JLabel();
        this.bwre = new JTextField();
        this.cbis = new JTextField();
        this.cbgm = new JTextField();
        this.cbfz = new JButton();
        this.cbjf = new JLabel();
        this.bxjl = new JTextField();
        this.cbgj = new JButton();
        this.cbjg = new JLabel();
        this.bxpk = new JTextField();
        this.byvt = new JPanel();
        this.bxao = new JScrollPane();
        this.cbia = new JTextPane();
        this.cbgv = new JCheckBox();
        this.cbir = new JCheckBox();
        this.bwcg = new JPanel();
        this.ibj = new JPanel();
        this.hzy = new JScrollPane();
        this.cbhg = new JTextPane();
        this.cbhf = new JButton();
        this.ibk = new JPanel();
        this.hzx = new JLabel();
        this.bphl = new JLabel();
        this.bphm = new JLabel();
        this.cbhd = new JComboBox();
        this.cbhe = new JComboBox();
        this.cbhc = new JComboBox();
        this.cbjq = new JPanel();
        this.cbjs = new JPanel();
        this.cbkl = new JScrollPane();
        this.cbih = new JTextPane();
        this.cbip = new JPanel();
        this.cbig = new JTextField();
        this.cbif = new JButton();
        this.cbiw = new JLabel();
        this.cbib = new JCheckBox();
        this.cbgn = new JCheckBox();
        this.cbio = new JTextField();
        this.cbjd = new JLabel();
        this.cbgq = new JPanel();
        this.cbgr = new JScrollPane();
        this.cbgs = new JTable();
        this.cbhh = new JButton();
        this.cbfr = new JButton();
        this.cbgo = new JCheckBox();
        this.cbid = new JPanel();
        this.cbjc = new JLabel();
        this.cbii = new JCheckBox();
        this.cbfy = new JCheckBox();
        this.cbiq = new JTextField();
        this.bwih = new JPanel();
        this.bxan = new JPanel();
        this.hzz = new JScrollPane();
        this.cbhb = new JTextPane();
        this.cbha = new JButton();
        this.byvs = new JPanel();
        this.bxrm = new JLabel();
        this.bxrn = new JLabel();
        this.bxro = new JLabel();
        this.cbgy = new JComboBox();
        this.cbgz = new JComboBox();
        this.cbgx = new JComboBox();
        this.cbkd = new JPanel();
        this.cbki = new JScrollPane();
        this.cbgw = new JTextPane();
        this.cbjn = new JPanel();
        this.cbjo = new JPanel();
        this.cbiu = new JLabel();
        this.cbiv = new JLabel();
        this.cbhv = new JTextField();
        this.cbgk = new JTextField();
        this.cbjp = new JPanel();
        this.byvu = new JScrollPane();
        this.cbhu = new JTable();
        this.cbhs = new JButton();
        this.cbht = new JButton();
        this.cbka = new JPanel();
        this.cbkb = new JPanel();
        this.cbkh = new JScrollPane();
        this.cbij = new JTable();
        this.cbik = new JButton();
        this.cbil = new JButton();
        this.cbkc = new JPanel();
        this.cbjb = new JLabel();
        this.cbin = new JTextField();
        this.cbim = new JButton();
        this.cbkf = new JPanel();
        this.cbkj = new JScrollPane();
        this.cbit = new JTextPane();
        this.cbjm = new JPanel();
        this.cbjt = new JPanel();
        this.cbix = new JLabel();
        this.cbhq = new JTextField();
        this.cbiy = new JLabel();
        this.cbhp = new JTextField();
        this.cbiz = new JLabel();
        this.cbho = new JTextField();
        this.cbjy = new JPanel();
        this.cbjw = new JPanel();
        this.cbkn = new JScrollPane();
        this.cbhm = new JTable();
        this.cbhk = new JButton();
        this.cbhl = new JButton();
        this.cbjv = new JPanel();
        this.cbkm = new JScrollPane();
        this.cbhr = new JList();
        this.cbhi = new JButton();
        this.cbhj = new JButton();
        this.cbic = new JCheckBox();
        this.cbkg = new JPanel();
        this.cbjl = new JLabel();
        this.cbhn = new JTextField();
        this.cbkk = new JScrollPane();
        this.cbhz = new JList();
        this.cbhx = new JComboBox();
        this.cbfq = new JButton();
        this.cbke = new JPanel();
        this.cbje = new JLabel();
        this.cbjh = new JLabel();
        this.cbhy = new JComboBox();
        this.cbgp = new JComboBox();
        this.cbjx = new JPanel();
        this.cbft = new JCheckBox();
        this.cbfu = new JCheckBox();
        this.cbfv = new JCheckBox();
        this.cbfw = new JCheckBox();
        this.cbfx = new JCheckBox();
        this.cbfs = new JCheckBox();
        this.cbjr = new JPanel();
        this.cbju = new JPanel();
        this.cbja = new JLabel();
        this.cbgd = new JCheckBox();
        this.cbgc = new JCheckBox();
        this.cbgb = new JCheckBox();
        this.cbgi = new JComboBox();
        this.cbie = new JPanel();
        this.cbgl = new JSpinner();
        this.cbgt = new JSpinner();
        this.cbhw = new JSpinner();
        this.cbji = new JLabel();
        this.cbjj = new JLabel();
        this.cbjk = new JLabel();
        this.cbga = new JCheckBox();
        this.cbjz = new JPanel();
        this.cbko = new JScrollPane();
        this.cbgf = new JTable();
        this.cbge = new JButton();
        this.cbgg = new JButton();
        this.bxfs = new JButton();
        this.byxm = new JButton();
        this.cbgh = new JButton();
        this.bwcv = new JButton();
        this.cbgu = new JButton();
        this.setClosable(true);
        this.setTitle("Quest Edit Dialog");
        this.ibi.setBorder(BorderFactory.createTitledBorder("Basic Attributes"));
        this.icj.setText("Name:");
        this.ick.setText("Type:");
        this.bwce.setText("ID:");
        this.cbis.setEditable(false);
        this.cbgm.setEditable(false);
        this.cbfz.setText("Change Type..");
        this.cbfz.setEnabled(false);
        this.cbfz.addActionListener(new psc(this));
        this.cbjf.setText("Filename:");
        this.cbgj.setText("Generate filename");
        this.cbgj.addActionListener(new psn(this));
        this.cbjg.setText("Tile Location:");
        GroupLayout groupLayout = new GroupLayout((Container)this.ibi);
        this.ibi.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.cbjg).add(2, (Component)this.cbjf).add(2, (Component)this.bwce).add(2, (Component)this.ick).add(2, (Component)this.icj)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.bxjl).add((Component)this.cbis).add((Component)this.cbgm).add((Component)this.bwre, -1, 326, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.cbfz).add((Component)this.cbgj))).add((Component)this.bxpk, -2, 43, -2)).addContainerGap(169, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bwre, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.cbis, -2, -1, -2).add((Component)this.cbfz)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwce).add((Component)this.cbgm, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cbjf).add((Component)this.bxjl, -2, -1, -2).add((Component)this.cbgj)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cbjg).add((Component)this.bxpk, -2, -1, -2)).addContainerGap(22, Short.MAX_VALUE)));
        this.byvt.setBorder(BorderFactory.createTitledBorder("Short Quest Description"));
        this.bxao.setViewportView(this.cbia);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.byvt);
        this.byvt.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bxao, -1, 679, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bxao, -1, 311, Short.MAX_VALUE).addContainerGap()));
        this.cbgv.setFont(new Font("Tahoma", 1, 11));
        this.cbgv.setText("Override quest progression message in quest diary with the above text :)");
        this.cbgv.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.cbgv.setMargin(new Insets(0, 0, 0, 0));
        this.cbir.setFont(new Font("Tahoma", 1, 11));
        this.cbir.setText("Training Quest");
        this.cbir.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.cbir.setMargin(new Insets(0, 0, 0, 0));
        this.cbir.addActionListener(new psy(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add(1, (Component)this.byvt, -1, -1, Short.MAX_VALUE).add(1, (Component)this.ibi, -2, -1, -2).add(1, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.cbgv).addPreferredGap(0, 164, Short.MAX_VALUE).add((Component)this.cbir, -2, 112, -2))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.ibi, -2, -1, -2).addPreferredGap(0).add((Component)this.byvt, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.cbgv).add((Component)this.cbir)).addContainerGap()));
        this.cbkp.addTab("General", this.bwcf);
        this.ibj.setBorder(BorderFactory.createTitledBorder("Quest Start Text (Pops up when accepting Quest at Vendor)"));
        this.hzy.setViewportView(this.cbhg);
        this.cbhf.setText("Add Variable");
        this.cbhf.addActionListener(new ptj(this));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.ibj);
        this.ibj.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.hzy, -1, 670, Short.MAX_VALUE).add((Component)this.cbhf)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.hzy, -1, 376, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.cbhf).addContainerGap()));
        this.ibk.setBorder(BorderFactory.createTitledBorder("Special Effects"));
        this.hzx.setText("Source:");
        this.bphl.setText("Target:");
        this.bphm.setText("Client:");
        this.cbhd.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.cbhe.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.cbhc.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        GroupLayout groupLayout5 = new GroupLayout((Container)this.ibk);
        this.ibk.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((Component)this.hzx).add((Component)this.bphl).add((Component)this.bphm)).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((Component)this.cbhd, 0, 255, Short.MAX_VALUE).add((Component)this.cbhe, 0, 255, Short.MAX_VALUE).add((Component)this.cbhc, 0, 255, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.hzx).add((Component)this.cbhd, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.bphl).add((Component)this.cbhe, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.bphm).add((Component)this.cbhc, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout6 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((Component)this.ibj, -1, -1, Short.MAX_VALUE).add((Component)this.ibk, -2, -1, -2)).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.ibj, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.ibk, -2, -1, -2).addContainerGap()));
        this.cbkp.addTab("Quest Start", this.bwcg);
        this.cbjs.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(51, 51, 255), new Color(51, 51, 51)), "SubQuest completed Text (Pops up as you complete the subquest, telling you to go to vendor or some such)"));
        this.cbkl.setViewportView(this.cbih);
        GroupLayout groupLayout7 = new GroupLayout((Container)this.cbjs);
        this.cbjs.setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.cbkl, -1, 679, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.cbkl, -1, 112, Short.MAX_VALUE).addContainerGap()));
        this.cbip.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(51, 0, 204), new Color(0, 0, 0)), "Sub Quest End Vendor", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 0, 153)));
        this.cbig.setEditable(false);
        this.cbif.setText("Select");
        this.cbiw.setText("Name");
        this.cbib.setFont(new Font("Tahoma", 1, 11));
        this.cbib.setText("Show Marker ");
        this.cbib.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.cbib.setMargin(new Insets(0, 0, 0, 0));
        this.cbgn.setFont(new Font("Tahoma", 1, 11));
        this.cbgn.setText("Non Alive");
        this.cbgn.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.cbgn.setMargin(new Insets(0, 0, 0, 0));
        this.cbio.setEditable(false);
        this.cbio.setEnabled(false);
        this.cbjd.setText("Caption");
        GroupLayout groupLayout8 = new GroupLayout((Container)this.cbip);
        this.cbip.setLayout((LayoutManager)groupLayout8);
        groupLayout8.setHorizontalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.cbjd, -2, 37, -2).addPreferredGap(1).add((Component)this.cbio, -2, 219, -2)).add(2, (GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.cbiw, -1, 37, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.cbig, -2, 220, -2).add(8, 8, 8))).addPreferredGap(0).add((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.cbif, -2, 63, -2).addPreferredGap(1).add((Component)this.cbgn, -2, 73, -2)).add((Component)this.cbib, -2, 145, -2)).addContainerGap()));
        groupLayout8.setVerticalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().add((GroupLayout.Group)groupLayout8.createParallelGroup(3).add((Component)this.cbif).add((Component)this.cbgn).add((Component)this.cbiw).add((Component)this.cbig, -2, -1, -2)).add(18, 18, 18).add((GroupLayout.Group)groupLayout8.createParallelGroup(3).add((Component)this.cbib).add((Component)this.cbio, -2, -1, -2).add((Component)this.cbjd)).addContainerGap(-1, Short.MAX_VALUE)));
        this.cbgq.setBorder(BorderFactory.createTitledBorder("Markers"));
        this.cbgr.setBorder(null);
        this.cbgs.setModel(new ptr(this, new Object[][]{{null, null, null, null, null, null}, {null, null, null, null, null, null}, {null, null, null, null, null, null}, {null, null, null, null, null, null}}, new String[]{"Filename", "Caption", "Type", "Position", "TargetType", "Visible"}));
        this.cbgs.getTableHeader().setReorderingAllowed(false);
        this.cbgr.setViewportView(this.cbgs);
        this.cbgs.getColumnModel().getColumn(2).setPreferredWidth(15);
        this.cbhh.setText("Remove");
        this.cbfr.setText("Add");
        this.cbgo.setFont(new Font("Tahoma", 1, 11));
        this.cbgo.setText("Link Spawnpoints (only kill quests)");
        this.cbgo.setBorder(new LineBorder(new Color(204, 0, 51), 2, true));
        this.cbgo.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout9 = new GroupLayout((Container)this.cbgq);
        this.cbgq.setLayout((LayoutManager)groupLayout9);
        groupLayout9.setHorizontalGroup((GroupLayout.Group)groupLayout9.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout9.createSequentialGroup().add((Component)this.cbgo, -2, 228, -2).addPreferredGap(0, 329, Short.MAX_VALUE).add((Component)this.cbfr).addPreferredGap(1).add((Component)this.cbhh).addContainerGap()).add((GroupLayout.Group)groupLayout9.createParallelGroup(1).add((Component)this.cbgr, -1, 699, Short.MAX_VALUE)));
        groupLayout9.setVerticalGroup((GroupLayout.Group)groupLayout9.createParallelGroup(1).add((GroupLayout.Group)groupLayout9.createSequentialGroup().addContainerGap(164, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout9.createParallelGroup(3).add((Component)this.cbhh).add((Component)this.cbfr).add((Component)this.cbgo)).addContainerGap()).add((GroupLayout.Group)groupLayout9.createParallelGroup(1).add((GroupLayout.Group)groupLayout9.createSequentialGroup().addContainerGap().add((Component)this.cbgr, -2, 146, -2).addContainerGap(41, Short.MAX_VALUE))));
        this.cbid.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 51, 0), new Color(0, 0, 0)), "Sub Quest Additional Stuff", 0, 0, new Font("Tahoma", 0, 11), new Color(102, 51, 0)));
        this.cbid.setForeground(new Color(204, 0, 0));
        this.cbjc.setText("Timer (HH:MM:SS):");
        this.cbii.setText("Survival Mode");
        this.cbii.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbii.setMargin(new Insets(0, 0, 0, 0));
        this.cbfy.setText("Chain Quest");
        this.cbfy.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbfy.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout10 = new GroupLayout((Container)this.cbid);
        this.cbid.setLayout((LayoutManager)groupLayout10);
        groupLayout10.setHorizontalGroup((GroupLayout.Group)groupLayout10.createParallelGroup(1).add((GroupLayout.Group)groupLayout10.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout10.createParallelGroup(1).add((GroupLayout.Group)groupLayout10.createSequentialGroup().add((Component)this.cbjc).addPreferredGap(0).add((Component)this.cbiq, -1, 135, Short.MAX_VALUE)).add((GroupLayout.Group)groupLayout10.createSequentialGroup().add((Component)this.cbfy).add(18, 18, 18).add((Component)this.cbii))).addContainerGap()));
        groupLayout10.setVerticalGroup((GroupLayout.Group)groupLayout10.createParallelGroup(1).add((GroupLayout.Group)groupLayout10.createSequentialGroup().add((GroupLayout.Group)groupLayout10.createParallelGroup(3).add((Component)this.cbjc).add((Component)this.cbiq, -2, -1, -2)).add(18, 18, 18).add((GroupLayout.Group)groupLayout10.createParallelGroup(3).add((Component)this.cbfy).add((Component)this.cbii)).addContainerGap(94, Short.MAX_VALUE)));
        GroupLayout groupLayout11 = new GroupLayout((Container)this.cbjq);
        this.cbjq.setLayout((LayoutManager)groupLayout11);
        groupLayout11.setHorizontalGroup((GroupLayout.Group)groupLayout11.createParallelGroup(1).add((GroupLayout.Group)groupLayout11.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout11.createParallelGroup(2, false).add(1, (Component)this.cbjs, -1, -1, Short.MAX_VALUE).add(1, (Component)this.cbgq, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout11.createSequentialGroup().add((Component)this.cbip, -2, -1, -2).addPreferredGap(0).add((Component)this.cbid, -1, -1, Short.MAX_VALUE))).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout11.setVerticalGroup((GroupLayout.Group)groupLayout11.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout11.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout11.createParallelGroup(1).add((Component)this.cbid, -1, -1, Short.MAX_VALUE).add((Component)this.cbip, -2, -1, -2)).addPreferredGap(0).add((Component)this.cbgq, -2, -1, -2).addPreferredGap(0).add((Component)this.cbjs, -2, -1, -2).addContainerGap()));
        this.cbkp.addTab("SubQuest Specific", this.cbjq);
        this.bxan.setBorder(BorderFactory.createTitledBorder("Quest Completed Text (Pops up when you go back to Vendor after completing quest)"));
        this.hzz.setViewportView(this.cbhb);
        this.cbha.setText("Add Variable");
        this.cbha.addActionListener(new pts(this));
        GroupLayout groupLayout12 = new GroupLayout((Container)this.bxan);
        this.bxan.setLayout((LayoutManager)groupLayout12);
        groupLayout12.setHorizontalGroup((GroupLayout.Group)groupLayout12.createParallelGroup(1).add((GroupLayout.Group)groupLayout12.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout12.createParallelGroup(1).add((Component)this.hzz, -1, 669, Short.MAX_VALUE).add((Component)this.cbha)).addContainerGap()));
        groupLayout12.setVerticalGroup((GroupLayout.Group)groupLayout12.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout12.createSequentialGroup().add((Component)this.hzz, -1, 161, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.cbha).addContainerGap()));
        this.byvs.setBorder(BorderFactory.createTitledBorder("Special Effects"));
        this.bxrm.setText("Source:");
        this.bxrn.setText("Target:");
        this.bxro.setText("Client:");
        this.cbgy.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.cbgz.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.cbgx.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        GroupLayout groupLayout13 = new GroupLayout((Container)this.byvs);
        this.byvs.setLayout((LayoutManager)groupLayout13);
        groupLayout13.setHorizontalGroup((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((GroupLayout.Group)groupLayout13.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((Component)this.bxrm).add((Component)this.bxrn).add((Component)this.bxro)).addPreferredGap(0).add((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((Component)this.cbgy, 0, 250, Short.MAX_VALUE).add((Component)this.cbgz, 0, 250, Short.MAX_VALUE).add((Component)this.cbgx, 0, 250, Short.MAX_VALUE)).addContainerGap()));
        groupLayout13.setVerticalGroup((GroupLayout.Group)groupLayout13.createParallelGroup(1).add((GroupLayout.Group)groupLayout13.createSequentialGroup().add((GroupLayout.Group)groupLayout13.createParallelGroup(3).add((Component)this.bxrm).add((Component)this.cbgy, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout13.createParallelGroup(3).add((Component)this.bxrn).add((Component)this.cbgz, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout13.createParallelGroup(3).add((Component)this.bxro).add((Component)this.cbgx, -2, -1, -2)).addContainerGap(37, Short.MAX_VALUE)));
        this.cbkd.setBorder(BorderFactory.createTitledBorder("Quest Diary Text"));
        this.cbki.setViewportView(this.cbgw);
        GroupLayout groupLayout14 = new GroupLayout((Container)this.cbkd);
        this.cbkd.setLayout((LayoutManager)groupLayout14);
        groupLayout14.setHorizontalGroup((GroupLayout.Group)groupLayout14.createParallelGroup(1).add((GroupLayout.Group)groupLayout14.createSequentialGroup().addContainerGap().add((Component)this.cbki, -1, 680, Short.MAX_VALUE).addContainerGap()));
        groupLayout14.setVerticalGroup((GroupLayout.Group)groupLayout14.createParallelGroup(1).add((GroupLayout.Group)groupLayout14.createSequentialGroup().add((Component)this.cbki, -1, 145, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout15 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout15);
        groupLayout15.setHorizontalGroup((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((GroupLayout.Group)groupLayout15.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((Component)this.cbkd, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout15.createSequentialGroup().add((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((Component)this.bxan, -2, -1, -2).add((Component)this.byvs, -2, -1, -2)).addContainerGap(11, Short.MAX_VALUE)))));
        groupLayout15.setVerticalGroup((GroupLayout.Group)groupLayout15.createParallelGroup(1).add((GroupLayout.Group)groupLayout15.createSequentialGroup().addContainerGap().add((Component)this.bxan, -2, -1, -2).addPreferredGap(0).add((Component)this.cbkd, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.byvs, -2, -1, -2).addContainerGap()));
        this.cbkp.addTab("Quest End", this.bwih);
        this.cbjo.setBorder(BorderFactory.createTitledBorder("Complex quest rewards"));
        this.cbiu.setText("Rumour Level Reward:");
        this.cbiv.setText("Glory Points Reward:");
        GroupLayout groupLayout16 = new GroupLayout((Container)this.cbjo);
        this.cbjo.setLayout((LayoutManager)groupLayout16);
        groupLayout16.setHorizontalGroup((GroupLayout.Group)groupLayout16.createParallelGroup(1).add((GroupLayout.Group)groupLayout16.createSequentialGroup().add((GroupLayout.Group)groupLayout16.createParallelGroup(1).add((Component)this.cbiu).add((Component)this.cbiv)).addPreferredGap(0).add((GroupLayout.Group)groupLayout16.createParallelGroup(1, false).add((Component)this.cbgk).add((Component)this.cbhv, -1, 78, Short.MAX_VALUE)).addContainerGap(499, Short.MAX_VALUE)));
        groupLayout16.setVerticalGroup((GroupLayout.Group)groupLayout16.createParallelGroup(1).add((GroupLayout.Group)groupLayout16.createSequentialGroup().add((GroupLayout.Group)groupLayout16.createParallelGroup(3).add((Component)this.cbiu).add((Component)this.cbhv, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout16.createParallelGroup(3).add((Component)this.cbiv).add((Component)this.cbgk, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.cbjp.setBorder(BorderFactory.createTitledBorder("Sub quest rewards"));
        this.cbhu.setModel(new ptt(this, new Object[][]{{null, null, null, null, null}, {null, null, null, null, null}, {null, null, null, null, null}, {null, null, null, null, null}}, new String[]{"Reward", "Amount", "Type", "From SubQuest", "Probability"}));
        this.cbhu.getTableHeader().setReorderingAllowed(false);
        this.byvu.setViewportView(this.cbhu);
        this.cbhs.setText("Add");
        this.cbhs.addActionListener(new ptu(this));
        this.cbht.setText("Remove");
        this.cbht.addActionListener(new ptv(this));
        GroupLayout groupLayout17 = new GroupLayout((Container)this.cbjp);
        this.cbjp.setLayout((LayoutManager)groupLayout17);
        groupLayout17.setHorizontalGroup((GroupLayout.Group)groupLayout17.createParallelGroup(1).add((GroupLayout.Group)groupLayout17.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout17.createParallelGroup(1).add((Component)this.byvu, -1, 670, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout17.createSequentialGroup().add((Component)this.cbhs).addPreferredGap(0).add((Component)this.cbht))).addContainerGap()));
        groupLayout17.setVerticalGroup((GroupLayout.Group)groupLayout17.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout17.createSequentialGroup().add((Component)this.byvu, -1, 397, Short.MAX_VALUE).addPreferredGap(1).add((GroupLayout.Group)groupLayout17.createParallelGroup(3).add((Component)this.cbhs).add((Component)this.cbht)).addContainerGap()));
        GroupLayout groupLayout18 = new GroupLayout((Container)this.cbjn);
        this.cbjn.setLayout((LayoutManager)groupLayout18);
        groupLayout18.setHorizontalGroup((GroupLayout.Group)groupLayout18.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout18.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout18.createParallelGroup(2).add(1, (Component)this.cbjp, -1, -1, Short.MAX_VALUE).add(1, (Component)this.cbjo, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout18.setVerticalGroup((GroupLayout.Group)groupLayout18.createParallelGroup(1).add((GroupLayout.Group)groupLayout18.createSequentialGroup().addContainerGap().add((Component)this.cbjo, -2, -1, -2).addPreferredGap(0).add((Component)this.cbjp, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.cbkp.addTab("Rewards", this.cbjn);
        this.cbkb.setBorder(BorderFactory.createTitledBorder("Target Resource(s)"));
        this.cbij.setModel(new psd(this, new Object[][]{{null, null, null}, {null, null, null}, {null, null, null}, {null, null, null}}, new String[]{"Name", "Amount", "Least Targets"}));
        this.cbij.setToolTipText("<html>The least targets column <b>(for now)</b> indicates how many mobs you have to kill in order to get a reward.<br/>\n<b>Is been used only for kill quests which are subquests in a highscore enabled ComplexQuest.</b><br/>\nThe chosen random reward will be based on  how many mobs the player killed after this number .</html>");
        this.cbkh.setViewportView(this.cbij);
        this.cbik.setText("Add");
        this.cbik.addActionListener(new pse(this));
        this.cbil.setText("Remove");
        this.cbil.addActionListener(new psf(this));
        GroupLayout groupLayout19 = new GroupLayout((Container)this.cbkb);
        this.cbkb.setLayout((LayoutManager)groupLayout19);
        groupLayout19.setHorizontalGroup((GroupLayout.Group)groupLayout19.createParallelGroup(1).add((GroupLayout.Group)groupLayout19.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout19.createParallelGroup(1).add((Component)this.cbkh, -1, 675, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout19.createSequentialGroup().add((Component)this.cbik).addPreferredGap(0).add((Component)this.cbil))).addContainerGap()));
        groupLayout19.setVerticalGroup((GroupLayout.Group)groupLayout19.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout19.createSequentialGroup().add((Component)this.cbkh, -1, 177, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout19.createParallelGroup(3).add((Component)this.cbik).add((Component)this.cbil)).addContainerGap()));
        this.cbkc.setBorder(BorderFactory.createTitledBorder("Target Skill"));
        this.cbjb.setText("Skillname:");
        this.cbim.setText("Choose skill..");
        this.cbim.addActionListener(new psg(this));
        GroupLayout groupLayout20 = new GroupLayout((Container)this.cbkc);
        this.cbkc.setLayout((LayoutManager)groupLayout20);
        groupLayout20.setHorizontalGroup((GroupLayout.Group)groupLayout20.createParallelGroup(1).add((GroupLayout.Group)groupLayout20.createSequentialGroup().addContainerGap().add((Component)this.cbjb).addPreferredGap(0).add((Component)this.cbin, -2, 270, -2).addPreferredGap(0).add((Component)this.cbim).addContainerGap(263, Short.MAX_VALUE)));
        groupLayout20.setVerticalGroup((GroupLayout.Group)groupLayout20.createParallelGroup(1).add((GroupLayout.Group)groupLayout20.createSequentialGroup().add((GroupLayout.Group)groupLayout20.createParallelGroup(3).add((Component)this.cbjb).add((Component)this.cbin, -2, -1, -2).add((Component)this.cbim)).addContainerGap(-1, Short.MAX_VALUE)));
        this.cbkf.setBorder(BorderFactory.createTitledBorder("Use Skill Message"));
        this.cbkj.setViewportView(this.cbit);
        GroupLayout groupLayout21 = new GroupLayout((Container)this.cbkf);
        this.cbkf.setLayout((LayoutManager)groupLayout21);
        groupLayout21.setHorizontalGroup((GroupLayout.Group)groupLayout21.createParallelGroup(1).add((GroupLayout.Group)groupLayout21.createSequentialGroup().addContainerGap().add((Component)this.cbkj, -1, 675, Short.MAX_VALUE).addContainerGap()));
        groupLayout21.setVerticalGroup((GroupLayout.Group)groupLayout21.createParallelGroup(1).add((GroupLayout.Group)groupLayout21.createSequentialGroup().add((Component)this.cbkj, -1, 61, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout22 = new GroupLayout((Container)this.cbka);
        this.cbka.setLayout((LayoutManager)groupLayout22);
        groupLayout22.setHorizontalGroup((GroupLayout.Group)groupLayout22.createParallelGroup(1).add((GroupLayout.Group)groupLayout22.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout22.createParallelGroup(2).add(1, (Component)this.cbkf, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout22.createParallelGroup(2, false).add(1, (Component)this.cbkb, -1, -1, Short.MAX_VALUE).add(1, (Component)this.cbkc, -1, -1, Short.MAX_VALUE))).add(166, 166, 166)));
        groupLayout22.setVerticalGroup((GroupLayout.Group)groupLayout22.createParallelGroup(1).add((GroupLayout.Group)groupLayout22.createSequentialGroup().addContainerGap().add((Component)this.cbkb, -2, -1, -2).addPreferredGap(0).add((Component)this.cbkc, -2, -1, -2).addPreferredGap(0).add((Component)this.cbkf, -2, -1, -2).addContainerGap(154, Short.MAX_VALUE)));
        this.cbkp.addTab("SubQuest Targets", this.cbka);
        this.cbjt.setBorder(BorderFactory.createTitledBorder("Min/max"));
        this.cbix.setText("Mininum Glory points:");
        this.cbiy.setText("Minimum Alignment:");
        this.cbiz.setText("Maximum Alignment:");
        GroupLayout groupLayout23 = new GroupLayout((Container)this.cbjt);
        this.cbjt.setLayout((LayoutManager)groupLayout23);
        groupLayout23.setHorizontalGroup((GroupLayout.Group)groupLayout23.createParallelGroup(1).add((GroupLayout.Group)groupLayout23.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout23.createParallelGroup(1).add((Component)this.cbix).add((Component)this.cbiy)).addPreferredGap(0).add((GroupLayout.Group)groupLayout23.createParallelGroup(1, false).add((Component)this.cbhp).add((Component)this.cbhq, -1, 78, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.cbiz).addPreferredGap(0).add((Component)this.cbho, -2, 88, -2).addContainerGap(52, Short.MAX_VALUE)));
        groupLayout23.setVerticalGroup((GroupLayout.Group)groupLayout23.createParallelGroup(1).add((GroupLayout.Group)groupLayout23.createSequentialGroup().add((GroupLayout.Group)groupLayout23.createParallelGroup(3).add((Component)this.cbix).add((Component)this.cbhq, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout23.createParallelGroup(3).add((Component)this.cbiy).add((Component)this.cbhp, -2, -1, -2).add((Component)this.cbiz).add((Component)this.cbho, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.cbjy.setBorder(BorderFactory.createTitledBorder("Complex Quest Requirements"));
        this.cbjw.setBorder(BorderFactory.createTitledBorder("Required Skills"));
        this.cbhm.setModel(new psh(this, new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, new String[]{"Skillname", "Value"}));
        this.cbkn.setViewportView(this.cbhm);
        this.cbhm.getColumnModel().getColumn(1).setPreferredWidth(15);
        this.cbhk.setText("Add");
        this.cbhk.addActionListener(new psi(this));
        this.cbhl.setText("Remove");
        this.cbhl.addActionListener(new psj(this));
        GroupLayout groupLayout24 = new GroupLayout((Container)this.cbjw);
        this.cbjw.setLayout((LayoutManager)groupLayout24);
        groupLayout24.setHorizontalGroup((GroupLayout.Group)groupLayout24.createParallelGroup(1).add((GroupLayout.Group)groupLayout24.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout24.createParallelGroup(1).add((Component)this.cbkn, -1, 330, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout24.createSequentialGroup().add((Component)this.cbhk).addPreferredGap(0).add((Component)this.cbhl))).addContainerGap()));
        groupLayout24.setVerticalGroup((GroupLayout.Group)groupLayout24.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout24.createSequentialGroup().add((Component)this.cbkn, -1, 105, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout24.createParallelGroup(3).add((Component)this.cbhk).add((Component)this.cbhl))));
        this.cbjv.setBorder(BorderFactory.createTitledBorder("Prequisite Quest(s)"));
        this.cbkm.setViewportView(this.cbhr);
        this.cbhi.setText("Add");
        this.cbhi.addActionListener(new psk(this));
        this.cbhj.setText("Remove");
        this.cbhj.addActionListener(new psl(this));
        this.cbic.setText("Binary");
        this.cbic.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbic.setMargin(new Insets(0, 0, 0, 0));
        this.cbic.setName("BinaryCheckBox");
        GroupLayout groupLayout25 = new GroupLayout((Container)this.cbjv);
        this.cbjv.setLayout((LayoutManager)groupLayout25);
        groupLayout25.setHorizontalGroup((GroupLayout.Group)groupLayout25.createParallelGroup(1).add((GroupLayout.Group)groupLayout25.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout25.createParallelGroup(1).add((Component)this.cbkm, -1, 283, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout25.createSequentialGroup().add((Component)this.cbhi).addPreferredGap(0).add((Component)this.cbhj).add(18, 18, 18).add((Component)this.cbic, -1, 137, Short.MAX_VALUE))).addContainerGap()));
        groupLayout25.setVerticalGroup((GroupLayout.Group)groupLayout25.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout25.createSequentialGroup().add((Component)this.cbkm, -1, 271, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout25.createParallelGroup(3).add((Component)this.cbhi).add((Component)this.cbhj).add((Component)this.cbic)).addContainerGap()));
        this.cbkg.setBorder(BorderFactory.createTitledBorder("Solved Faction Quests Requirements"));
        this.cbjl.setText("Required Solved Quests Number :");
        this.cbhz.setSelectionMode(0);
        this.cbkk.setViewportView(this.cbhz);
        this.cbfq.setText("Add");
        GroupLayout groupLayout26 = new GroupLayout((Container)this.cbkg);
        this.cbkg.setLayout((LayoutManager)groupLayout26);
        groupLayout26.setHorizontalGroup((GroupLayout.Group)groupLayout26.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout26.createSequentialGroup().add((Component)this.cbhx, 0, 293, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.cbfq)).add((GroupLayout.Group)groupLayout26.createSequentialGroup().add((Component)this.cbjl).addPreferredGap(0).add((Component)this.cbhn, -1, 184, Short.MAX_VALUE)).add((Component)this.cbkk, -1, 350, Short.MAX_VALUE));
        groupLayout26.setVerticalGroup((GroupLayout.Group)groupLayout26.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout26.createSequentialGroup().add((GroupLayout.Group)groupLayout26.createParallelGroup(3).add((Component)this.cbhx, -2, -1, -2).add((Component)this.cbfq)).addPreferredGap(0).add((Component)this.cbkk, -1, 182, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout26.createParallelGroup(3).add((Component)this.cbjl).add((Component)this.cbhn, -2, -1, -2))));
        this.cbke.setBorder(BorderFactory.createTitledBorder("Linked with (Link with the previous story line quest)"));
        this.cbje.setText("Name :");
        this.cbjh.setText("Index :");
        GroupLayout groupLayout27 = new GroupLayout((Container)this.cbke);
        this.cbke.setLayout((LayoutManager)groupLayout27);
        groupLayout27.setHorizontalGroup((GroupLayout.Group)groupLayout27.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout27.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout27.createParallelGroup(1).add((Component)this.cbjh).add((Component)this.cbje)).addPreferredGap(0).add((GroupLayout.Group)groupLayout27.createParallelGroup(1).add((Component)this.cbhy, 0, 244, Short.MAX_VALUE).add((Component)this.cbgp, 0, 244, Short.MAX_VALUE)).addContainerGap()));
        groupLayout27.setVerticalGroup((GroupLayout.Group)groupLayout27.createParallelGroup(1).add((GroupLayout.Group)groupLayout27.createSequentialGroup().add((GroupLayout.Group)groupLayout27.createParallelGroup(3).add((Component)this.cbje).add((Component)this.cbgp, -2, -1, -2)).addPreferredGap(1).add((GroupLayout.Group)groupLayout27.createParallelGroup(3).add((Component)this.cbjh).add((Component)this.cbhy, -2, -1, -2))));
        GroupLayout groupLayout28 = new GroupLayout((Container)this.cbjy);
        this.cbjy.setLayout((LayoutManager)groupLayout28);
        groupLayout28.setHorizontalGroup((GroupLayout.Group)groupLayout28.createParallelGroup(1).add((GroupLayout.Group)groupLayout28.createSequentialGroup().add((GroupLayout.Group)groupLayout28.createParallelGroup(2, false).add((Component)this.cbke, -1, -1, Short.MAX_VALUE).add((Component)this.cbjv, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout28.createParallelGroup(1).add((Component)this.cbkg, -1, -1, Short.MAX_VALUE).add((Component)this.cbjw, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout28.setVerticalGroup((GroupLayout.Group)groupLayout28.createParallelGroup(1).add((GroupLayout.Group)groupLayout28.createSequentialGroup().add((GroupLayout.Group)groupLayout28.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout28.createSequentialGroup().add((Component)this.cbjv, -1, -1, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.cbke, -2, 82, -2)).add((GroupLayout.Group)groupLayout28.createSequentialGroup().add((Component)this.cbjw, -2, -1, -2).addPreferredGap(0).add((Component)this.cbkg, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        this.cbjx.setBorder(BorderFactory.createTitledBorder("Races Allowed"));
        this.cbft.setText("Dwarf");
        this.cbft.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbft.setMargin(new Insets(0, 0, 0, 0));
        this.cbfu.setText("Human");
        this.cbfu.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbfu.setMargin(new Insets(0, 0, 0, 0));
        this.cbfv.setText("Mahirim");
        this.cbfv.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbfv.setMargin(new Insets(0, 0, 0, 0));
        this.cbfw.setText("Mirdain");
        this.cbfw.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbfw.setMargin(new Insets(0, 0, 0, 0));
        this.cbfx.setText("Ork");
        this.cbfx.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbfx.setMargin(new Insets(0, 0, 0, 0));
        this.cbfs.setText("Alfar");
        this.cbfs.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbfs.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout29 = new GroupLayout((Container)this.cbjx);
        this.cbjx.setLayout((LayoutManager)groupLayout29);
        groupLayout29.setHorizontalGroup((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((GroupLayout.Group)groupLayout29.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((GroupLayout.Group)groupLayout29.createSequentialGroup().add((Component)this.cbft).add(14, 14, 14).add((Component)this.cbfw)).add((GroupLayout.Group)groupLayout29.createSequentialGroup().add((Component)this.cbfv).addPreferredGap(1).add((Component)this.cbfx))).addPreferredGap(0).add((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((Component)this.cbfs).add((Component)this.cbfu)).addContainerGap(52, Short.MAX_VALUE)));
        groupLayout29.setVerticalGroup((GroupLayout.Group)groupLayout29.createParallelGroup(1).add((GroupLayout.Group)groupLayout29.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout29.createParallelGroup(3).add((Component)this.cbft).add((Component)this.cbfu).add((Component)this.cbfw)).addPreferredGap(0).add((GroupLayout.Group)groupLayout29.createParallelGroup(3).add((Component)this.cbfv).add((Component)this.cbfx).add((Component)this.cbfs)).addContainerGap(10, Short.MAX_VALUE)));
        GroupLayout groupLayout30 = new GroupLayout((Container)this.cbjm);
        this.cbjm.setLayout((LayoutManager)groupLayout30);
        groupLayout30.setHorizontalGroup((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((GroupLayout.Group)groupLayout30.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((Component)this.cbjy, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout30.createSequentialGroup().add((Component)this.cbjt, -2, -1, -2).addPreferredGap(1).add((Component)this.cbjx, -2, -1, -2))).addContainerGap()));
        groupLayout30.setVerticalGroup((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((GroupLayout.Group)groupLayout30.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout30.createParallelGroup(1).add((Component)this.cbjt, -2, -1, -2).add((Component)this.cbjx, -2, 84, -2)).addPreferredGap(0).add((Component)this.cbjy, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.cbkp.addTab("Complex Requirements", this.cbjm);
        this.cbju.setBorder(BorderFactory.createTitledBorder("Misc"));
        this.cbja.setText("Faction Icon:");
        this.cbgd.setText("RESTART IF FAILED");
        this.cbgd.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbgd.setMargin(new Insets(0, 0, 0, 0));
        this.cbgc.setText("RESTART IF CANCELED");
        this.cbgc.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbgc.setMargin(new Insets(0, 0, 0, 0));
        this.cbgb.setSelected(true);
        this.cbgb.setText("RECORD SCORE");
        this.cbgb.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbgb.setMargin(new Insets(0, 0, 0, 0));
        this.cbie.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 51, 0), new Color(0, 0, 0)), "Available Every", 0, 0, new Font("Tahoma", 0, 11), new Color(102, 51, 0)));
        this.cbie.setForeground(new Color(204, 0, 0));
        this.cbji.setText("Hours     :");
        this.cbjj.setText("Minutes  :");
        this.cbjk.setText("Seconds :");
        this.cbga.setSelected(true);
        this.cbga.setText("Available only once");
        this.cbga.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cbga.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout31 = new GroupLayout((Container)this.cbie);
        this.cbie.setLayout((LayoutManager)groupLayout31);
        groupLayout31.setHorizontalGroup((GroupLayout.Group)groupLayout31.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout31.createSequentialGroup().addContainerGap(34, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout31.createParallelGroup(2, false).add((Component)this.cbjk, -1, -1, Short.MAX_VALUE).add((Component)this.cbjj, -1, -1, Short.MAX_VALUE).add((Component)this.cbji, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout31.createParallelGroup(1, false).add(2, (Component)this.cbgt).add(2, (Component)this.cbgl, -1, 64, Short.MAX_VALUE).add(2, (Component)this.cbhw)).addContainerGap()).add((GroupLayout.Group)groupLayout31.createSequentialGroup().add((Component)this.cbga).addContainerGap(50, Short.MAX_VALUE)));
        groupLayout31.setVerticalGroup((GroupLayout.Group)groupLayout31.createParallelGroup(1).add((GroupLayout.Group)groupLayout31.createSequentialGroup().add((GroupLayout.Group)groupLayout31.createParallelGroup(3).add((Component)this.cbgl, -2, -1, -2).add((Component)this.cbji)).addPreferredGap(0).add((GroupLayout.Group)groupLayout31.createParallelGroup(3).add((Component)this.cbgt, -2, -1, -2).add((Component)this.cbjj)).addPreferredGap(0).add((GroupLayout.Group)groupLayout31.createParallelGroup(1).add((Component)this.cbhw, -2, -1, -2).add((Component)this.cbjk)).addPreferredGap(0, 16, Short.MAX_VALUE).add((Component)this.cbga)));
        GroupLayout groupLayout32 = new GroupLayout((Container)this.cbju);
        this.cbju.setLayout((LayoutManager)groupLayout32);
        groupLayout32.setHorizontalGroup((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((GroupLayout.Group)groupLayout32.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((Component)this.cbie, -2, -1, -2).add((Component)this.cbgd).add((Component)this.cbgb).add((Component)this.cbgc)).addPreferredGap(0, 210, Short.MAX_VALUE).add((Component)this.cbja).addPreferredGap(0).add((Component)this.cbgi, -2, 232, -2)));
        groupLayout32.setVerticalGroup((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((GroupLayout.Group)groupLayout32.createSequentialGroup().add((GroupLayout.Group)groupLayout32.createParallelGroup(1).add((GroupLayout.Group)groupLayout32.createParallelGroup(3).add((Component)this.cbja).add((Component)this.cbgi, -2, -1, -2)).add((GroupLayout.Group)groupLayout32.createSequentialGroup().add((Component)this.cbgd).addPreferredGap(0).add((Component)this.cbgc).addPreferredGap(0).add((Component)this.cbgb))).addPreferredGap(0).add((Component)this.cbie, -2, -1, -2).addContainerGap(16, Short.MAX_VALUE)));
        this.cbjz.setBorder(BorderFactory.createTitledBorder("SubQuests"));
        this.cbgf.setModel(new psm(this, new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, new String[]{"Name", "Type"}));
        this.cbko.setViewportView(this.cbgf);
        this.cbge.setText("Add");
        this.cbge.addActionListener(new pso(this));
        this.cbgg.setText("Remove");
        this.cbgg.addActionListener(new psp(this));
        GroupLayout groupLayout33 = new GroupLayout((Container)this.cbjz);
        this.cbjz.setLayout((LayoutManager)groupLayout33);
        groupLayout33.setHorizontalGroup((GroupLayout.Group)groupLayout33.createParallelGroup(1).add((GroupLayout.Group)groupLayout33.createSequentialGroup().add((GroupLayout.Group)groupLayout33.createParallelGroup(1).add((GroupLayout.Group)groupLayout33.createSequentialGroup().add((Component)this.cbge).addPreferredGap(0).add((Component)this.cbgg)).add((Component)this.cbko, -1, 680, Short.MAX_VALUE)).addContainerGap()));
        groupLayout33.setVerticalGroup((GroupLayout.Group)groupLayout33.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout33.createSequentialGroup().add((Component)this.cbko, -1, 251, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout33.createParallelGroup(3).add((Component)this.cbge).add((Component)this.cbgg)).addContainerGap()));
        GroupLayout groupLayout34 = new GroupLayout((Container)this.cbjr);
        this.cbjr.setLayout((LayoutManager)groupLayout34);
        groupLayout34.setHorizontalGroup((GroupLayout.Group)groupLayout34.createParallelGroup(1).add((GroupLayout.Group)groupLayout34.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout34.createParallelGroup(1).add((Component)this.cbju, -1, -1, Short.MAX_VALUE).add((Component)this.cbjz, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout34.setVerticalGroup((GroupLayout.Group)groupLayout34.createParallelGroup(1).add((GroupLayout.Group)groupLayout34.createSequentialGroup().addContainerGap().add((Component)this.cbju, -2, -1, -2).addPreferredGap(0).add((Component)this.cbjz, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.cbkp.addTab("Complex Quest Misc", this.cbjr);
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(new psq(this));
        this.byxm.setText("Cancel");
        this.byxm.addActionListener(new psr(this));
        this.cbgh.setText("Creat Linked ComplexQuest");
        this.cbgh.addActionListener(new pss(this));
        this.bwcv.setText("Load");
        this.cbgu.setText("New");
        this.cbgu.addActionListener(new pst(this));
        GroupLayout groupLayout35 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout35);
        groupLayout35.setHorizontalGroup((GroupLayout.Group)groupLayout35.createParallelGroup(1).add((GroupLayout.Group)groupLayout35.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout35.createParallelGroup(1).add((Component)this.cbkp, -2, 727, -2).add((GroupLayout.Group)groupLayout35.createSequentialGroup().add((Component)this.bxfs).addPreferredGap(0).add((Component)this.cbgh).addPreferredGap(0).add((Component)this.bwcv).addPreferredGap(0).add((Component)this.cbgu).addPreferredGap(0, 314, Short.MAX_VALUE).add((Component)this.byxm))).addContainerGap()));
        groupLayout35.setVerticalGroup((GroupLayout.Group)groupLayout35.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout35.createSequentialGroup().add((Component)this.cbkp, -1, 609, Short.MAX_VALUE).addPreferredGap(1).add((GroupLayout.Group)groupLayout35.createParallelGroup(3).add((Component)this.bxfs).add((Component)this.cbgh).add((Component)this.bwcv).add((Component)this.cbgu).add((Component)this.byxm)).addContainerGap()));
        this.pack();
    }

    void agy(ActionEvent actionEvent) {
        this.uej();
    }

    void agz(ActionEvent actionEvent) {
        this.uek();
    }

    void aha(ActionEvent actionEvent) {
        this.udk();
    }

    void ahb(ActionEvent actionEvent) {
        this.uec();
    }

    void ahc(ActionEvent actionEvent) {
        this.ued();
    }

    void ahd(ActionEvent actionEvent) {
        this.udy();
    }

    void ahe(ActionEvent actionEvent) {
        this.udz();
    }

    void acn(ActionEvent actionEvent) {
        this.ueg();
    }

    void ahf(ActionEvent actionEvent) {
        this.udf();
    }

    void ahg(ActionEvent actionEvent) {
        this.aaa(this.cbhg);
    }

    void ahh(ActionEvent actionEvent) {
        this.aaa(this.cbhb);
    }

    void ahi(ActionEvent actionEvent) {
        this.uee();
    }

    void ahj(ActionEvent actionEvent) {
        this.uea();
    }

    void ahk(ActionEvent actionEvent) {
        this.ueb();
    }

    void ahl(ActionEvent actionEvent) {
        this.uef();
    }

    void ahm(ActionEvent actionEvent) {
        this.udw();
    }

    void ahn(ActionEvent actionEvent) {
        this.udx();
    }

    void aem(ActionEvent actionEvent) {
        int n = JOptionPane.showConfirmDialog(this, "Do you want to close this window?", "Close Quest Edit Dialog", 0);
        if (n != 0) {
            return;
        }
        this.dispose();
    }

    void aho(ActionEvent actionEvent) {
        this.ude();
    }

    void ahp(ActionEvent actionEvent) {
    }

    public psb(SFQuestDefinition sFQuestDefinition, psa psa2) {
        this.cbkq = sFQuestDefinition;
        this.cbee = psa2;
        this.cpz();
        this.tes();
        this.ucx();
        this.addInternalFrameListener(this);
    }

    private void ucx() {
        this.cbgp.setEnabled(true);
        this.cbgp.setEditable(false);
        this.cbgv.addMouseListener(new psu(this));
        this.cbfy.addActionListener(new psv(this));
        this.cbib.addActionListener(new psw(this));
        this.cbio.setToolTipText("Press enter after editing to evaluate changes");
        this.cbio.addKeyListener(new psx(this));
        this.bwcv.addActionListener(new psz(this));
        this.cbgn.addActionListener(new pta(this));
        this.cbib.setEnabled(true);
        this.cbib.setVisible(true);
        this.cbhz.setListData(this.cbku);
        this.cbfq.addActionListener(new ptb(this));
        this.cbhz.addKeyListener(new ptc(this));
        this.cbif.addActionListener(new ptd(this));
        this.cbfr.addActionListener(new pte(this));
        this.cbhh.addActionListener(new ptf(this));
        this.cbib.addActionListener(new ptg(this));
        for (int i = 0; i < QuestMarkerTypes.values().length; ++i) {
            this.cbkv.add(QuestMarkerTypes.values()[i].getName());
        }
        TableColumn tableColumn = this.cbgs.getColumnModel().getColumn(2);
        tableColumn.setCellEditor(new pty(this, this.cbkv));
        tableColumn.setCellRenderer(new ptz(this, this.cbkv));
        this.cbky.add(Boolean.TRUE.toString());
        this.cbky.add(Boolean.FALSE.toString());
        TableColumn tableColumn2 = this.cbgs.getColumnModel().getColumn(5);
        tableColumn2.setCellEditor(new pty(this, this.cbky));
        tableColumn2.setCellRenderer(new ptz(this, this.cbky));
        this.cbga.addActionListener(new pth(this));
        pud pud2 = new pud(this);
        this.cbgl.addChangeListener(pud2);
        this.cbgt.addChangeListener(pud2);
        this.cbhw.addChangeListener(pud2);
    }

    void ucy() {
        this.cbkx = false;
        this.aab(SFMinimapMarker$MarkerTypes.FREE);
    }

    void ucz() {
        if (this.cbfy.isSelected()) {
            JOptionPane.showMessageDialog(this.bwdk, "You can not select a SubQuest End Vendor For A Chain Quest");
            return;
        }
        this.cbkx = true;
        if (!this.cbgn.isSelected()) {
            this.aab(SFMinimapMarker$MarkerTypes.VENDOR);
        } else {
            this.aab(SFMinimapMarker$MarkerTypes.QUEST_ITEMS);
        }
    }

    private void aab(SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes) {
        int n = -1;
        n = sFMinimapMarker$MarkerTypes == SFMinimapMarker$MarkerTypes.VENDOR ? 5120 : 13376;
        if (this.cbkw == null) {
            pti pti2 = new pti(this);
            this.cbkw = new oac(this.bwdk, pti2, n);
            this.bwdk.tdt().add(this.cbkw);
            this.cbkw.setVisible(true);
            this.cbkw.moveToFront();
        } else {
            this.cbkw.setVisible(true);
            this.cbkw.moveToFront();
            this.cbkw.tgo();
        }
    }

    void uda() {
        assert (!(this.cbkq instanceof SFComplexQuestDefinitionNew));
        assert (((SFSimpleQuestDefinitionNew)this.cbkq).QuestEndNpcName != null);
        assert (!((SFSimpleQuestDefinitionNew)this.cbkq).QuestEndNpcName.trim().equals(""));
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        if (this.cbio.getText().trim().equals("")) {
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
            this.cbib.setSelected(false);
            this.cbio.setEditable(false);
            this.cbio.setEnabled(false);
        } else {
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = this.cbio.getText();
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = true;
        }
        this.udc();
    }

    void udb() {
        assert (!(this.cbkq instanceof SFComplexQuestDefinitionNew));
        assert (((SFSimpleQuestDefinitionNew)this.cbkq).QuestEndNpcName != null);
        assert (!((SFSimpleQuestDefinitionNew)this.cbkq).QuestEndNpcName.trim().equals(""));
        String string = this.cbig.getText();
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        if (this.cbib.isSelected()) {
            this.cbio.setText(string);
            this.cbio.setEditable(true);
            this.cbio.setEnabled(true);
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = this.cbio.getText();
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = true;
        } else {
            this.cbio.setText("");
            this.cbio.setEditable(false);
            this.cbio.setEnabled(false);
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
        }
        this.udc();
    }

    void aaa(SFQuestMarkerUtil sFQuestMarkerUtil) {
        assert (!(this.cbkq instanceof SFComplexQuestDefinitionNew));
        assert (sFQuestMarkerUtil.Caption != null);
        assert (!sFQuestMarkerUtil.Caption.trim().equals(""));
        if (sFQuestMarkerUtil == null) {
            return;
        }
        if (this.cbgn.isSelected()) {
            if (!pup.bya(sFQuestMarkerUtil.getFileName())) {
                JOptionPane.showInternalMessageDialog(this, "Selected object is not a quest target item");
                return;
            }
            sFQuestMarkerUtil.Caption = pup.byb(sFQuestMarkerUtil.getFileName());
            assert (sFQuestMarkerUtil.Caption != null);
        } else if (pup.bya(sFQuestMarkerUtil.getFileName())) {
            JOptionPane.showInternalMessageDialog(this, "Selected object is not a valid npc object.");
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        this.cbig.setText(sFQuestMarkerUtil.Caption);
        sFSimpleQuestDefinitionNew.QuestEndNpcName = sFQuestMarkerUtil.Caption;
        sFSimpleQuestDefinitionNew.NonAliveTarget = this.cbgn.isSelected();
        this.cbib.setEnabled(true);
        this.udb();
        this.udc();
    }

    void udc() {
        if (this.cbkw != null) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
            sFSimpleQuestDefinitionNew.setReLoadMarkers(true);
            sFSimpleQuestDefinitionNew.loadMarkers();
            this.cbkw.tgo();
        }
    }

    void aab(SFQuestMarkerUtil sFQuestMarkerUtil) {
        if (sFQuestMarkerUtil == null) {
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        ArrayList<SFQuestMarkerUtil> arrayList = sFQuestMarkerUtilArray != null ? new ArrayList<SFQuestMarkerUtil>(Arrays.asList(sFQuestMarkerUtilArray)) : new ArrayList();
        for (SFQuestMarkerUtil sFQuestMarkerUtil2 : arrayList) {
            if (!sFQuestMarkerUtil2.equals(sFQuestMarkerUtil)) continue;
            return;
        }
        arrayList.add(sFQuestMarkerUtil);
        sFSimpleQuestDefinitionNew.Markers = arrayList.toArray(new SFQuestMarkerUtil[arrayList.size()]);
        this.udr();
        if (!arrayList.isEmpty()) {
            this.cbgs.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
        this.udc();
    }

    void udd() {
        int n = this.cbgs.getSelectedRow();
        if (n < 0) {
            return;
        }
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        ArrayList<SFQuestMarkerUtil> arrayList = new ArrayList<SFQuestMarkerUtil>(Arrays.asList(sFQuestMarkerUtilArray));
        arrayList.remove(n);
        sFSimpleQuestDefinitionNew.Markers = arrayList.toArray(new SFQuestMarkerUtil[arrayList.size()]);
        this.udr();
        if (!arrayList.isEmpty()) {
            this.cbgs.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
        this.udc();
    }

    private void ude() {
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = this.cbkq.Type;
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
        this.aad(sFQuestDefinition);
    }

    private void udf() {
        int n = JOptionPane.showConfirmDialog(this.bwdk, "WARNING : After quest type change check again your markers.", "Warning", 2);
        if (n != 0) {
            return;
        }
        SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray = SFQuestDefinition$QuestTypes.values();
        ArrayList arrayList = ner.rzj();
        for (SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes : sFQuestDefinition$QuestTypesArray) {
            if (sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) continue;
            arrayList.add(sFQuestDefinition$QuestTypes);
        }
        SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray2 = arrayList.toArray(new SFQuestDefinition$QuestTypes[arrayList.size()]);
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = (SFQuestDefinition$QuestTypes)((Object)JOptionPane.showInputDialog(this, "Choose new QuestType", "Change Quest Type", 3, null, (Object[])sFQuestDefinition$QuestTypesArray2, (Object)this.cbkq.Type));
        if (sFQuestDefinition$QuestTypes == null) {
            return;
        }
        this.cbkq.Type = sFQuestDefinition$QuestTypes;
        this.cbis.setText(sFQuestDefinition$QuestTypes.name());
        this.udi();
    }

    private void tes() {
        if (this.cbkq == null) {
            return;
        }
        this.setTitle("Edit Quest Type [ " + this.cbkq.Type.name() + " ]");
        if (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            puc puc2 = new puc(this);
            ((DefaultTableModel)this.cbhu.getModel()).addTableModelListener(puc2);
            pua pua2 = new pua(this);
            ((DefaultTableModel)this.cbij.getModel()).addTableModelListener(pua2);
            ptx ptx2 = new ptx(this);
            ((DefaultTableModel)this.cbgs.getModel()).addTableModelListener(ptx2);
        } else {
            Vector<String> vector = new Vector<String>();
            vector.add("No Avatar Selected");
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            ngx ngx2 = sFListItemTree.sgl();
            Object object = sFListItemTree.aag(ngx2);
            while (object != null) {
                this.aaa(sFListItemTree, (ngx)object, vector);
                object = sFListItemTree.aah((ngx)object);
            }
            this.cbgi.setModel(new DefaultComboBoxModel(vector));
            object = new Vector();
            ((Vector)object).addAll(vector);
            ((Vector)object).remove(0);
            this.cbhx.setModel(new DefaultComboBoxModel(object));
            pub pub2 = new pub(this);
            ((DefaultTableModel)this.cbhm.getModel()).addTableModelListener(pub2);
            for (int i = 0; i < 100; ++i) {
                this.cbhy.addItem(String.valueOf(i));
            }
            this.cbgp.addItem("");
            List list = this.cbkz.cboo;
            for (String string : list) {
                this.cbgp.addItem(string);
            }
        }
        this.cbhz.setSelectionMode(0);
        this.cbkp.setMnemonicAt(0, 49);
        this.cbkp.setMnemonicAt(1, 50);
        this.cbkp.setMnemonicAt(2, 51);
        this.cbkp.setMnemonicAt(3, 52);
        this.cbkp.setMnemonicAt(4, 53);
        this.cbkp.setMnemonicAt(5, 54);
        this.cbkp.setMnemonicAt(6, 55);
        this.cbkp.setMnemonicAt(7, 56);
        this.udv();
        this.udh();
    }

    private void aaa(SFListItemTree sFListItemTree, ngx ngx2, Vector vector) {
        int n = SFResourceConstants.unl;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    vector.add(ngx3.getName());
                } else {
                    vector.add(ngx3.getName());
                    this.aaa(sFListItemTree, ngx3, vector);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void udg() {
        this.cbgl.setValue(0);
        this.cbgt.setValue(0);
        this.cbhw.setValue(0);
        this.cbhc.setSelectedIndex(0);
        this.cbhd.setSelectedIndex(0);
        this.cbhe.setSelectedIndex(0);
        this.cbgx.setSelectedIndex(0);
        this.cbgy.setSelectedIndex(0);
        this.cbgz.setSelectedIndex(0);
        this.bwre.setText("");
        this.cbgm.setText("");
        this.cbhr.setListData(new String[0]);
        ((DefaultTableModel)this.cbgf.getModel()).getDataVector().clear();
        this.cbhg.setText("");
        this.cbhb.setText("");
        this.cbia.setText("");
        this.cbfw.setSelected(false);
        this.cbfu.setSelected(false);
        this.cbfx.setSelected(false);
        this.cbft.setSelected(false);
        this.cbfv.setSelected(false);
        this.cbfs.setSelected(false);
        this.cbhq.setText("");
        this.cbhp.setText("");
        this.cbho.setText("");
        this.cbga.setSelected(false);
        this.cbgc.setSelected(false);
        this.cbgd.setSelected(false);
        this.cbgb.setSelected(false);
        this.cbhv.setText("");
        this.cbgk.setText("");
        this.cbig.setText("");
        this.cbib.setSelected(false);
        this.bxjl.setText("");
        this.bxpk.setText("");
        this.cbih.setText("");
        ((DefaultTableModel)this.cbhu.getModel()).getDataVector().clear();
        ((DefaultTableModel)this.cbij.getModel()).getDataVector().clear();
        ((DefaultTableModel)this.cbgs.getModel()).getDataVector().clear();
        this.cbfy.setSelected(false);
        this.cbin.setText("");
        this.cbfy.setSelected(false);
    }

    public void aad(SFQuestDefinition sFQuestDefinition) {
        this.udg();
        this.aae(sFQuestDefinition);
    }

    private void udh() {
        Vector vector = this.udu();
        this.cbgx.setModel(new DefaultComboBoxModel(vector));
        this.cbgy.setModel(new DefaultComboBoxModel(vector));
        this.cbgz.setModel(new DefaultComboBoxModel(vector));
        this.cbhc.setModel(new DefaultComboBoxModel(vector));
        this.cbhd.setModel(new DefaultComboBoxModel(vector));
        this.cbhe.setModel(new DefaultComboBoxModel(vector));
        this.cbgx.setSelectedItem(this.cbkq.QuestEndClientSpecialEffect);
        this.cbgy.setSelectedItem(this.cbkq.QuestEndSourceSpecialEffect);
        this.cbgz.setSelectedItem(this.cbkq.QuestEndTargetSpecialEffect);
        this.cbhc.setSelectedItem(this.cbkq.QuestStartClientSpecialEffect);
        this.cbhd.setSelectedItem(this.cbkq.QuestStartSourceSpecialEffect);
        this.cbhe.setSelectedItem(this.cbkq.QuestStartTargetSpecialEffect);
        this.bxpk.setText(this.cbkq.TileLocation);
        this.bxjl.setText(this.cbkq.Filename);
        this.cbku.clear();
        this.cbhn.setText("0");
        this.aae(this.cbkq);
    }

    private void udi() {
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        this.udj();
        switch (this.cbkq.Type) {
            case CREATE_OBJECT_QUEST: {
                this.cbkb.setBorder(BorderFactory.createTitledBorder("Create Resource(s)"));
                break;
            }
            case DELIVERY_QUEST: {
                this.cbkb.setBorder(BorderFactory.createTitledBorder("Deliver Resource(s)"));
                break;
            }
            case GATHER_QUEST: {
                this.cbkb.setBorder(BorderFactory.createTitledBorder("Gather Resource(s)"));
                break;
            }
            case KILL_QUEST: {
                this.cbkb.setBorder(BorderFactory.createTitledBorder("Kill Creature(s)"));
                break;
            }
            case TALK_QUEST: {
                this.cbij.setEnabled(false);
                this.cbik.setEnabled(false);
                this.cbil.setEnabled(false);
                this.cbkb.setBorder(BorderFactory.createTitledBorder("Disabled.. USE QuestEndVendor as target!"));
                this.cbkp.setEnabledAt(5, false);
                break;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                this.cbkb.setBorder(BorderFactory.createTitledBorder("Use Skill on Resource(s)"));
                this.cbim.setEnabled(true);
                this.cbin.setEnabled(true);
            }
        }
    }

    private void aae(SFQuestDefinition sFQuestDefinition) {
        this.cbkq = sFQuestDefinition;
        this.bwre.setText(this.cbkq.Name);
        this.cbgm.setText(Integer.toString(this.cbkq.ID));
        this.cbis.setText(this.cbkq.Type.name());
        this.cbhg.setText(this.cbkq.QuestStartText);
        this.cbhb.setText(this.cbkq.QuestEndText);
        this.cbia.setText(this.cbkq.ShortDescription);
        if (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            int n;
            this.cbgv.setEnabled(false);
            this.cbgv.setVisible(false);
            this.cbkp.setEnabledAt(2, false);
            this.cbkp.setEnabledAt(5, false);
            this.cbhs.setEnabled(false);
            this.cbht.setEnabled(false);
            this.cbjp.setBorder(BorderFactory.createTitledBorder("SubQuest rewards list (uneditable)"));
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
            this.cbhq.setText(Float.toString(sFComplexQuestDefinitionNew.MinGloryRequirement));
            this.cbhp.setText(Float.toString(sFComplexQuestDefinitionNew.MinAlignmentRequirement));
            this.cbho.setText(Float.toString(sFComplexQuestDefinitionNew.MaxAlignmentRequirement));
            this.cbga.setSelected(sFComplexQuestDefinitionNew.OneTimeOnly);
            long l = sFComplexQuestDefinitionNew.AvailabilityTimeWindow;
            if (sFComplexQuestDefinitionNew.OneTimeOnly) {
                this.cbgl.setValue(0);
                this.cbgt.setValue(0);
                this.cbhw.setValue(0);
                this.cbgl.setEnabled(false);
                this.cbgt.setEnabled(false);
                this.cbhw.setEnabled(false);
            } else if (l != 0L) {
                n = (int)(l / 3600000L);
                long l2 = l - (long)n * 3600000L;
                int n2 = (int)(l2 / 60000L);
                int n3 = (int)((l - (long)n2 * 60000L - (long)n * 3600000L) / 1000L);
                this.cbgl.setValue(n);
                this.cbgt.setValue(n2);
                this.cbhw.setValue(n3);
            }
            this.cbgc.setSelected(sFComplexQuestDefinitionNew.RestartIfCancelled);
            this.cbgd.setSelected(sFComplexQuestDefinitionNew.RestartIfFailed);
            this.cbgb.setSelected(sFComplexQuestDefinitionNew.HighScoreRecording);
            this.udp();
            this.udo();
            this.udn();
            this.udm();
            this.udl();
            this.cbhv.setText(Integer.toString(sFComplexQuestDefinitionNew.RumourLevelReward));
            this.cbgk.setText(Integer.toString(sFComplexQuestDefinitionNew.GloryPointsReward));
            if (sFComplexQuestDefinitionNew.FactionAvatar != null) {
                this.cbgi.setSelectedItem(sFComplexQuestDefinitionNew.FactionAvatar);
            }
            this.cbgh.setEnabled(false);
            if (sFComplexQuestDefinitionNew.FactionsRequired != null && sFComplexQuestDefinitionNew.FactionsRequired.length > 0) {
                for (String string : sFComplexQuestDefinitionNew.FactionsRequired) {
                    this.cbku.add(string);
                }
                this.cbhz.setListData(this.cbku);
                this.cbhz.revalidate();
            }
            this.cbhn.setText(String.valueOf(sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber));
            this.cbic.setSelected(sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective);
            n = this.cbgp.getItemCount();
            assert (n != 0);
            this.cbgp.setSelectedItem(sFComplexQuestDefinitionNew.StoryLineName);
            this.cbgp.revalidate();
            this.cbhy.setSelectedItem(String.valueOf(sFComplexQuestDefinitionNew.StoryLineIndex));
            this.cbhy.revalidate();
            this.cbir.setEnabled(true);
            this.cbir.setSelected(sFComplexQuestDefinitionNew.TrainingQuest);
        } else {
            this.cbir.setEnabled(false);
            this.cbir.setSelected(false);
            this.udj();
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
            this.udq();
            this.uds();
            this.udt();
            this.udr();
            this.cbib.setSelected(sFSimpleQuestDefinitionNew.ShowMarkerOnTarget);
            this.cbgo.setSelected(sFSimpleQuestDefinitionNew.LinkedSpawnpoints);
            if (sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption != null && !sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption.trim().equals("")) {
                this.cbio.setText(sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption);
                this.cbio.setEditable(true);
                this.cbio.setEnabled(true);
            }
            if (sFSimpleQuestDefinitionNew.QuestEndNpcName == null || sFSimpleQuestDefinitionNew.QuestEndNpcName.trim().equals("")) {
                this.cbib.setSelected(false);
                this.cbib.setEnabled(false);
            }
            this.cbij.setEnabled(true);
            this.cbik.setEnabled(true);
            this.cbil.setEnabled(true);
            this.cbit.setText("");
            this.cbit.setEditable(false);
            this.cbit.setEnabled(false);
            switch (this.cbkq.Type) {
                case CREATE_OBJECT_QUEST: {
                    this.cbkb.setBorder(BorderFactory.createTitledBorder("Create Resource(s)"));
                    break;
                }
                case DELIVERY_QUEST: {
                    this.cbkb.setBorder(BorderFactory.createTitledBorder("Deliver Resource(s)"));
                    break;
                }
                case GATHER_QUEST: {
                    this.cbkb.setBorder(BorderFactory.createTitledBorder("Gather Resource(s)"));
                    break;
                }
                case KILL_QUEST: {
                    this.cbkb.setBorder(BorderFactory.createTitledBorder("Kill Creature(s)"));
                    this.cbfy.setSelected(sFSimpleQuestDefinitionNew.isChainQuest());
                    break;
                }
                case TALK_QUEST: {
                    this.cbij.setEnabled(false);
                    this.cbik.setEnabled(false);
                    this.cbil.setEnabled(false);
                    this.cbkb.setBorder(BorderFactory.createTitledBorder("Disabled.. USE QuestEndVendor as target!"));
                    this.cbkp.setEnabledAt(5, false);
                    break;
                }
                case USE_SKILL_ON_OBJECT_QUEST: {
                    this.cbkb.setBorder(BorderFactory.createTitledBorder("Use Skill on Resource(s)"));
                    this.cbim.setEnabled(true);
                    this.cbin.setEnabled(true);
                    this.cbin.setText(sFSimpleQuestDefinitionNew.SkillName);
                    this.cbfy.setSelected(sFSimpleQuestDefinitionNew.isChainQuest());
                    this.cbgv.setSelected(sFSimpleQuestDefinitionNew.OverrideTextProgression);
                    this.cbit.setText(sFSimpleQuestDefinitionNew.UseSkillMessage);
                    this.cbit.setEditable(true);
                    this.cbit.setEnabled(true);
                }
            }
        }
    }

    private void udj() {
        if (this.cbkq.Type != SFQuestDefinition$QuestTypes.KILL_QUEST && this.cbkq.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            this.cbfy.setSelected(false);
            this.cbfy.setEnabled(false);
        } else {
            this.cbfy.setEnabled(true);
        }
        if (this.cbkq.Type != SFQuestDefinition$QuestTypes.KILL_QUEST && this.cbkq.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            this.cbii.setSelected(false);
            this.cbii.setEnabled(false);
            this.cbgo.setSelected(false);
            this.cbgo.setEnabled(false);
        } else {
            this.cbii.setEnabled(true);
            this.cbgo.setEnabled(true);
        }
        if (this.cbkq.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            this.cbgv.setEnabled(false);
            this.cbgv.setVisible(false);
            this.cbin.setText("");
            this.cbin.setEditable(false);
            this.cbin.setEnabled(false);
            this.cbim.setEnabled(false);
        } else {
            this.cbgv.setEnabled(true);
            this.cbgv.setVisible(true);
            this.cbin.setEditable(true);
            this.cbin.setEnabled(true);
            this.cbim.setEnabled(true);
        }
        if (this.cbib.isSelected()) {
            this.cbio.setEditable(true);
            this.cbio.setEnabled(true);
        } else {
            this.cbio.setEditable(false);
            this.cbio.setEnabled(false);
        }
        this.cbgh.setEnabled(true);
        this.cbkp.setEnabledAt(2, true);
        this.cbkp.setEnabledAt(5, true);
        this.cbkp.setEnabledAt(6, false);
        this.cbkp.setEnabledAt(7, false);
        this.cbhv.setEnabled(false);
        this.cbgk.setEnabled(false);
        this.cbhr.setEnabled(false);
        this.cbhi.setEnabled(false);
        this.cbhj.setEnabled(false);
        this.cbhm.setEnabled(false);
        this.cbhk.setEnabled(false);
        this.cbhl.setEnabled(false);
        this.cbim.setEnabled(false);
        this.cbin.setEnabled(false);
        this.cbfz.setEnabled(true);
    }

    private void udk() {
        if (this.bwre.getText().length() == 0) {
            return;
        }
        Object object = this.bwre.getText().toLowerCase();
        object = ((String)object).replace(" ", "_");
        object = psb.bxr((String)object);
        String string = psb.bxr(this.bxpk.getText()).toLowerCase();
        object = string + "_" + (String)object + ".xml";
        this.bxjl.setText((String)object);
    }

    static String bxr(String string) {
        return string.replaceAll("[^a-zA-Z0-9_]", "");
    }

    private void udl() {
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        String[] stringArray = sFComplexQuestDefinitionNew.RaceRequirement;
        for (int i = 0; i < stringArray.length; ++i) {
            String string = stringArray[i];
            if (string.equals("human")) {
                this.cbfu.setSelected(true);
                continue;
            }
            if (string.equals("dwarf")) {
                this.cbft.setSelected(true);
                continue;
            }
            if (string.equals("mahirim")) {
                this.cbfv.setSelected(true);
                continue;
            }
            if (string.equals("mirdain")) {
                this.cbfw.setSelected(true);
                continue;
            }
            if (string.equals("ork")) {
                this.cbfx.setSelected(true);
                continue;
            }
            if (!string.equals("alfar")) continue;
            this.cbfs.setSelected(true);
        }
    }

    private void udm() {
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Name");
        vector2.add("Type");
        List list = this.cbee.ucw();
        Map map2 = ner.rzk();
        for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : list) {
            map2.put(sFSimpleQuestDefinitionNew.ID, sFSimpleQuestDefinitionNew);
        }
        Object object = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i = 0; i < ((Object)object).length; ++i) {
            Object object2 = object[i];
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)map2.get((int)object2);
            assert (sFSimpleQuestDefinitionNew != null);
            Vector<String> vector3 = new Vector<String>();
            vector3.add(sFSimpleQuestDefinitionNew.Name);
            vector3.add(sFSimpleQuestDefinitionNew.Type.name());
            vector.add(vector3);
        }
        ((DefaultTableModel)this.cbgf.getModel()).setDataVector(vector, vector2);
    }

    private void udn() {
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        Vector<String> vector = new Vector<String>();
        List list = this.cbee.ucv();
        Map map2 = ner.rzk();
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 : list) {
            map2.put(sFComplexQuestDefinitionNew2.ID, sFComplexQuestDefinitionNew2);
        }
        Object object = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
        for (int i = 0; i < ((Object)object).length; ++i) {
            Object object2 = object[i];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew3 = (SFComplexQuestDefinitionNew)map2.get((int)object2);
            assert (sFComplexQuestDefinitionNew3 != null) : " Complex Quest :" + (int)object2 + " doesn't exist in map";
            vector.add(sFComplexQuestDefinitionNew3.Name);
        }
        this.cbhr.setListData(vector);
    }

    private void udo() {
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("SkillName");
        vector2.add("Value");
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        for (int i = 0; i < sFComplexQuestDefinitionNew$SFSkillRequirementArray.length; ++i) {
            SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew$SFSkillRequirementArray[i];
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName);
            vector3.add(Float.valueOf(sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel));
            vector.add(vector3);
        }
        ((DefaultTableModel)this.cbhm.getModel()).setDataVector(vector, vector2);
    }

    private void udp() {
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Reward");
        vector2.add("Amount");
        vector2.add("Type");
        vector2.add("From SubQuest");
        vector2.add("Probability");
        List list = this.cbee.ucw();
        Map map2 = ner.rzk();
        for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : list) {
            map2.put(sFSimpleQuestDefinitionNew.ID, sFSimpleQuestDefinitionNew);
        }
        Object object = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i = 0; i < ((Object)object).length; ++i) {
            Object object2 = object[i];
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)map2.get((int)object2);
            if (sFSimpleQuestDefinitionNew == null) continue;
            SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
            for (int j = 0; j < sFQuestDefinition$SFRewardsArray.length; ++j) {
                SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[j];
                Vector<Object> vector3 = new Vector<Object>();
                vector3.add(sFQuestDefinition$SFRewards.ResourceName);
                vector3.add(sFQuestDefinition$SFRewards.Amount);
                vector3.add("RESOURCE");
                vector3.add(sFSimpleQuestDefinitionNew.Name);
                vector3.add(Float.valueOf(sFQuestDefinition$SFRewards.Probability));
                vector.add(vector3);
            }
        }
        ((DefaultTableModel)this.cbhu.getModel()).setDataVector(vector, vector2);
    }

    void udq() {
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Reward");
        vector2.add("Amount");
        vector2.add("Type");
        vector2.add("From SubQuest");
        vector2.add("Probability");
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        for (int i = 0; i < sFQuestDefinition$SFRewardsArray.length; ++i) {
            SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[i];
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(sFQuestDefinition$SFRewards.ResourceName);
            vector3.add(sFQuestDefinition$SFRewards.Amount);
            vector3.add("RESOURCE");
            vector3.add(sFSimpleQuestDefinitionNew.Name);
            vector3.add(Float.valueOf(sFQuestDefinition$SFRewards.Probability));
            vector.add(vector3);
        }
        ((DefaultTableModel)this.cbhu.getModel()).setDataVector(vector, vector2);
    }

    private void udr() {
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        ((DefaultTableModel)this.cbgs.getModel()).getDataVector().clear();
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        if (sFQuestMarkerUtilArray != null) {
            for (int i = 0; i < sFQuestMarkerUtilArray.length; ++i) {
                SFQuestMarkerUtil sFQuestMarkerUtil = sFQuestMarkerUtilArray[i];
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
                ((DefaultTableModel)this.cbgs.getModel()).addRow(vector);
            }
            ((DefaultTableModel)this.cbgs.getModel()).fireTableDataChanged();
        }
    }

    void uds() {
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        Vector vector = new Vector();
        Vector<String> vector2 = new Vector<String>();
        vector2.add("Name");
        vector2.add("Amount");
        vector2.add("Least Targets");
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            Vector<Object> vector3 = new Vector<Object>();
            vector3.add(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            vector3.add(sFQuestDefinition$SFResourceAndQuantity.Amount);
            vector3.add(sFQuestDefinition$SFResourceAndQuantity.LeastTargets);
            vector.add(vector3);
        }
        ((DefaultTableModel)this.cbij.getModel()).setDataVector(vector, vector2);
    }

    private void udt() {
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        this.cbig.setText(sFSimpleQuestDefinitionNew.QuestEndNpcName);
        this.cbiq.setText(sFSimpleQuestDefinitionNew.getTimeLimit());
        this.cbii.setSelected(sFSimpleQuestDefinitionNew.SurvivalMode);
        this.cbih.setText(sFSimpleQuestDefinitionNew.QuestFinishedText);
        this.cbgw.setText(sFSimpleQuestDefinitionNew.QuestDiaryText);
        this.cbgn.setSelected(sFSimpleQuestDefinitionNew.NonAliveTarget);
        this.cbib.setSelected(sFSimpleQuestDefinitionNew.ShowMarkerOnTarget);
    }

    private Vector udu() {
        Map map2 = SFGamelogicInfo.scb();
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

    private void aaa(JTextPane jTextPane) {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Quest Variables");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Variable");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new ptk(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        JList jList = new JList();
        jList.setListData(this.cbks);
        jScrollPane.getViewport().add(jList);
        jButton.addActionListener(new ptl(this, jList, jTextPane));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(200, 150);
        jDialog.setLocationRelativeTo(this);
        jDialog.setVisible(true);
    }

    private void udv() {
        SFQuestTextVariables[] sFQuestTextVariablesArray = SFQuestTextVariables.values();
        for (int i = SFQuestTextVariables.ALFAR_NEGATIVE.ordinal(); i < sFQuestTextVariablesArray.length; ++i) {
            this.cbks.add(sFQuestTextVariablesArray[i].getName());
        }
    }

    private void udw() {
        int n = this.cbhu.getSelectedRow();
        if (n < 0) {
            return;
        }
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        ArrayList<SFQuestDefinition$SFRewards> arrayList = new ArrayList<SFQuestDefinition$SFRewards>(Arrays.asList(sFQuestDefinition$SFRewardsArray));
        arrayList.remove(n);
        sFSimpleQuestDefinitionNew.Rewards = arrayList.toArray(new SFQuestDefinition$SFRewards[arrayList.size()]);
        this.udq();
        if (!arrayList.isEmpty()) {
            this.cbhu.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    private void udx() {
        osa osa2 = new osa((Frame)this.bwdk, false, "r_Items", new ptm(this));
        osa2.setLocationRelativeTo(this);
        osa2.brh(false);
        osa2.setVisible(true);
    }

    private void udy() {
        int n = this.cbij.getSelectedRow();
        if (n < 0) {
            return;
        }
        assert (this.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        ArrayList<SFQuestDefinition$SFResourceAndQuantity> arrayList = new ArrayList<SFQuestDefinition$SFResourceAndQuantity>(Arrays.asList(sFQuestDefinition$SFResourceAndQuantityArray));
        arrayList.remove(n);
        sFSimpleQuestDefinitionNew.TargetedResources = arrayList.toArray(new SFQuestDefinition$SFResourceAndQuantity[arrayList.size()]);
        this.uds();
        if (!arrayList.isEmpty()) {
            this.cbij.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    private void udz() {
        osa osa2 = new osa((Frame)this.bwdk, false, "Resource", new ptn(this));
        osa2.brj(true);
        osa2.setLocationRelativeTo(this);
        osa2.brh(false);
        osa2.setVisible(true);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void uea() {
        otl otl2 = new otl((Frame)this.bwdk, true, new pto(this));
        otl2.setLocationRelativeTo(this);
        otl2.setVisible(true);
    }

    private void ueb() {
        int n = this.cbhm.getSelectedRow();
        if (n < 0) {
            return;
        }
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement> arrayList = new ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement>(Arrays.asList(sFComplexQuestDefinitionNew$SFSkillRequirementArray));
        arrayList.remove(n);
        sFComplexQuestDefinitionNew.SkillRequirement = arrayList.toArray(new SFComplexQuestDefinitionNew$SFSkillRequirement[arrayList.size()]);
        this.udo();
        if (!arrayList.isEmpty()) {
            this.cbhm.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    void bxs(String string) {
        nhv.aav(0, this.getClass().getSimpleName(), "addSkillRequireMent() : New Skill =" + string);
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement> arrayList = new ArrayList<SFComplexQuestDefinitionNew$SFSkillRequirement>(Arrays.asList(sFComplexQuestDefinitionNew$SFSkillRequirementArray));
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = sFComplexQuestDefinitionNew;
        Objects.requireNonNull(sFComplexQuestDefinitionNew2);
        SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = new SFComplexQuestDefinitionNew$SFSkillRequirement(sFComplexQuestDefinitionNew2);
        sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel = 10.0f;
        sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName = string;
        arrayList.add(sFComplexQuestDefinitionNew$SFSkillRequirement);
        sFComplexQuestDefinitionNew.SkillRequirement = arrayList.toArray(new SFComplexQuestDefinitionNew$SFSkillRequirement[arrayList.size()]);
        this.udo();
        if (!arrayList.isEmpty()) {
            this.cbhm.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    private void uec() {
        int n;
        int n2 = this.cbgf.getSelectedRow();
        if (n2 < 0) {
            return;
        }
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        ArrayList arrayList = ner.rzj();
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (n = 0; n < nArray.length; ++n) {
            arrayList.add(nArray[n]);
        }
        arrayList.remove(n2);
        nArray = new int[arrayList.size()];
        n = 0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            int n3;
            nArray[n] = n3 = ((Integer)iterator.next()).intValue();
            ++n;
        }
        sFComplexQuestDefinitionNew.SubQuestIDs = nArray;
        this.udm();
    }

    private void ued() {
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        List list = this.cbee.ucw();
        Collections.sort(list, new ptw(this));
        Object[] objectArray = list.toArray(new SFSimpleQuestDefinitionNew[list.size()]);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)JOptionPane.showInputDialog(this, "Add Sub Quest", "", -1, null, objectArray, (Object)this.cbkq.Type);
        if (sFSimpleQuestDefinitionNew == null) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != sFSimpleQuestDefinitionNew.ID) continue;
            nhv.aav(4, this.getClass().getSimpleName(), "addSubQuest() : SubQuest with ID [" + sFSimpleQuestDefinitionNew.ID + "] already exists!");
            return;
        }
        int[] nArray2 = new int[nArray.length + 1];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        nArray2[nArray.length] = sFSimpleQuestDefinitionNew.ID;
        sFComplexQuestDefinitionNew.SubQuestIDs = nArray2;
        this.udm();
    }

    private void uee() {
        int n;
        int n2 = this.cbhr.getSelectedIndex();
        if (n2 < 0) {
            return;
        }
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
        ArrayList arrayList = ner.rzj();
        int[] nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
        for (n = 0; n < nArray.length; ++n) {
            arrayList.add(nArray[n]);
        }
        arrayList.remove(n2);
        nArray = new int[arrayList.size()];
        n = 0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            int n3;
            nArray[n] = n3 = ((Integer)iterator.next()).intValue();
            ++n;
        }
        sFComplexQuestDefinitionNew.SolvedQuestsRequirement = nArray;
        this.udn();
    }

    private void uef() {
        assert (this.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST);
        List list = this.cbee.ucv();
        Object[] objectArray = list.toArray(new SFComplexQuestDefinitionNew[list.size()]);
        Arrays.sort(objectArray);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)JOptionPane.showInputDialog(this, "Choose a Required COMPLEX_QUEST to add:", "Add COMPLEX_QUEST", -1, null, objectArray, (Object)this.cbkq.Type);
        if (sFComplexQuestDefinitionNew == null) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = (SFComplexQuestDefinitionNew)this.cbkq;
        int[] nArray = sFComplexQuestDefinitionNew2.SolvedQuestsRequirement;
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != sFComplexQuestDefinitionNew.ID) continue;
            nhv.aav(4, this.getClass().getSimpleName(), "addPreRequisiteQuest() : COMPLEX_QUEST with ID [" + sFComplexQuestDefinitionNew.ID + "] already added!");
            return;
        }
        int[] nArray2 = new int[nArray.length + 1];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        nArray2[nArray.length] = sFComplexQuestDefinitionNew.ID;
        sFComplexQuestDefinitionNew2.SolvedQuestsRequirement = nArray2;
        this.udn();
    }

    private boolean ueg() {
        this.ueh();
        if (!this.uei()) {
            JOptionPane.showMessageDialog(this, "Cannot save Quest in Database. Quest is not valid!", "Save Error", 0);
            return false;
        }
        try {
            lsp lsp2 = new lsp();
            lsp2.aaa(this.cbkq, this.cbkq.Filename);
        }
        catch (acf acf2) {
            nhv.aav(5, this.getClass().getSimpleName(), "exportQuestsToFile() : Error saving Quest [" + this.cbkq.Filename + "] -->");
            acf2.printStackTrace();
        }
        try {
            this.cbee.aab(this.cbkq);
        }
        catch (SQLException sQLException) {
            sQLException.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving Quest! Error = " + sQLException.getMessage(), "Save Error", 0);
            return false;
        }
        JOptionPane.showMessageDialog(this, "[" + this.cbkq.Type.name() + "] Quest [" + this.cbkq.Name + "] saved!", "Save Complete", 1);
        return true;
    }

    private void ueh() {
        this.cbkq.Name = this.bwre.getText();
        this.cbkq.ShortDescription = this.cbia.getText();
        this.cbkq.QuestEndText = this.cbhb.getText();
        this.cbkq.QuestStartText = this.cbhg.getText();
        this.cbkq.TileLocation = this.bxpk.getText();
        this.cbkq.Filename = this.bxjl.getText();
        if (this.cbgx.getSelectedItem() != null && this.cbgx.getSelectedIndex() != 0) {
            this.cbkq.QuestEndClientSpecialEffect = (String)this.cbgx.getSelectedItem();
        }
        if (this.cbgy.getSelectedItem() != null && this.cbgy.getSelectedIndex() != 0) {
            this.cbkq.QuestEndSourceSpecialEffect = (String)this.cbgy.getSelectedItem();
        }
        if (this.cbgz.getSelectedItem() != null && this.cbgz.getSelectedIndex() != 0) {
            this.cbkq.QuestEndTargetSpecialEffect = (String)this.cbgz.getSelectedItem();
        }
        if (this.cbhc.getSelectedItem() != null && this.cbhc.getSelectedIndex() != 0) {
            this.cbkq.QuestStartClientSpecialEffect = (String)this.cbhc.getSelectedItem();
        }
        if (this.cbhd.getSelectedItem() != null && this.cbhd.getSelectedIndex() != 0) {
            this.cbkq.QuestStartSourceSpecialEffect = (String)this.cbhd.getSelectedItem();
        }
        if (this.cbhe.getSelectedItem() != null && this.cbhe.getSelectedIndex() != 0) {
            this.cbkq.QuestStartTargetSpecialEffect = (String)this.cbhe.getSelectedItem();
        }
        if (this.cbkq instanceof SFComplexQuestDefinitionNew) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbkq;
            try {
                long l;
                long l2;
                if (this.cbgi.getSelectedItem() != null && this.cbgi.getSelectedIndex() > 0) {
                    sFComplexQuestDefinitionNew.FactionAvatar = this.cbgi.getSelectedItem().toString();
                }
                sFComplexQuestDefinitionNew.GloryPointsReward = Integer.parseInt(this.cbgk.getText());
                sFComplexQuestDefinitionNew.HighScoreRecording = this.cbgb.isSelected();
                sFComplexQuestDefinitionNew.MinGloryRequirement = Float.parseFloat(this.cbhq.getText());
                sFComplexQuestDefinitionNew.MinAlignmentRequirement = Float.parseFloat(this.cbhp.getText());
                sFComplexQuestDefinitionNew.MaxAlignmentRequirement = Float.parseFloat(this.cbho.getText());
                sFComplexQuestDefinitionNew.OneTimeOnly = this.cbga.isSelected();
                sFComplexQuestDefinitionNew.RestartIfCancelled = this.cbgc.isSelected();
                sFComplexQuestDefinitionNew.RestartIfFailed = this.cbgd.isSelected();
                sFComplexQuestDefinitionNew.RumourLevelReward = Integer.parseInt(this.cbhv.getText());
                sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber = Integer.parseInt(this.cbhn.getText());
                sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective = this.cbic.isSelected();
                sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber = Integer.parseInt(this.cbhn.getText());
                sFComplexQuestDefinitionNew.FactionsRequired = this.cbku.toArray(new String[this.cbku.size()]);
                if (this.cbgp.getSelectedItem() != null) {
                    sFComplexQuestDefinitionNew.StoryLineName = this.cbgp.getSelectedItem().toString();
                }
                if (this.cbhy.getSelectedItem() != null) {
                    sFComplexQuestDefinitionNew.StoryLineIndex = Integer.parseInt(this.cbhy.getSelectedItem().toString());
                }
                sFComplexQuestDefinitionNew.TrainingQuest = this.cbir.isSelected();
                long l3 = (long)Integer.parseInt(this.cbgl.getValue().toString()) * 3600000L;
                long l4 = l3 + (l2 = (long)Integer.parseInt(this.cbgt.getValue().toString()) * 60000L) + (l = (long)Integer.parseInt(this.cbhw.getValue().toString()) * 1000L);
                if (l4 > 0L) {
                    sFComplexQuestDefinitionNew.AvailabilityTimeWindow = l4;
                }
                ArrayList arrayList = ner.rzj();
                if (this.cbfu.isSelected()) {
                    arrayList.add("human");
                }
                if (this.cbft.isSelected()) {
                    arrayList.add("dwarf");
                }
                if (this.cbfs.isSelected()) {
                    arrayList.add("alfar");
                }
                if (this.cbfv.isSelected()) {
                    arrayList.add("mahirim");
                }
                if (this.cbfw.isSelected()) {
                    arrayList.add("mirdain");
                }
                if (this.cbfx.isSelected()) {
                    arrayList.add("ork");
                }
                sFComplexQuestDefinitionNew.RaceRequirement = arrayList.toArray(new String[arrayList.size()]);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "saveData() : Problem with number formatting!");
                numberFormatException.printStackTrace();
                JOptionPane.showMessageDialog(this, "Cannot save Quest in Database. Quest is not valid!", "Number Formatting Error!", 0);
                return;
            }
        } else {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbkq;
            sFSimpleQuestDefinitionNew.QuestEndNpcName = this.cbig.getText();
            sFSimpleQuestDefinitionNew.SurvivalMode = this.cbii.isSelected();
            sFSimpleQuestDefinitionNew.QuestFinishedText = this.cbih.getText();
            sFSimpleQuestDefinitionNew.QuestDiaryText = this.cbgw.getText();
            sFSimpleQuestDefinitionNew.SkillName = this.cbin.getText();
            sFSimpleQuestDefinitionNew.LinkedSpawnpoints = this.cbgo.isSelected();
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = this.cbib.isSelected();
            sFSimpleQuestDefinitionNew.NonAliveTarget = this.cbgn.isSelected();
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = this.cbio.getText();
            sFSimpleQuestDefinitionNew.setTimeLimit(this.cbiq.getText());
            switch (sFSimpleQuestDefinitionNew.Type) {
                case USE_SKILL_ON_OBJECT_QUEST: {
                    sFSimpleQuestDefinitionNew.UseSkillMessage = this.cbit.getText();
                }
                case KILL_QUEST: {
                    sFSimpleQuestDefinitionNew.setChainQuest(this.cbfy.isSelected());
                }
            }
        }
    }

    private boolean uei() {
        if (this.cbkq.Name.length() == 0) {
            return false;
        }
        if (this.cbkq.QuestStartText.length() == 0 && this.cbkq.QuestEndText.length() == 0 && this.cbkq.ShortDescription.length() == 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "checkQuestIsValid() : Quest is missing text!");
            return false;
        }
        return true;
    }

    private void uej() {
        otl otl2 = new otl((Frame)this.bwdk, true, new ptp(this));
        otl2.brj(true);
        otl2.setLocationRelativeTo(this);
        otl2.setVisible(true);
    }

    private void uek() {
        boolean bl = this.ueg();
        if (!bl) {
            JOptionPane.showMessageDialog(this, "Cannot create Complex wrapper Quest. This SubQuest is invalid. Fix this quest first.", "Error creating Complex Wrapper Quest", 0);
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = new SFComplexQuestDefinitionNew();
        sFComplexQuestDefinitionNew.Type = SFQuestDefinition$QuestTypes.COMPLEX_QUEST;
        sFComplexQuestDefinitionNew.SubQuestIDs = new int[]{this.cbkq.ID};
        psb psb2 = new psb(sFComplexQuestDefinitionNew, this.cbee);
        psb2.aaa(this.bwdk);
        psb2.aaa(this.cbkr);
        this.bwdk.tdt().add(psb2);
        psb2.setVisible(true);
    }

    public void aaa(pug pug2) {
        this.cbkr = pug2;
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
        if (this.cbkw != null) {
            this.cbkw.dispose();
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
        if (this.cbkw != null) {
            this.cbkw.dispose();
        }
    }
}

