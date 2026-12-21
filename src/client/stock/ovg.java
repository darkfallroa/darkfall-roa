// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.LayoutStyle;
import javax.swing.border.SoftBevelBorder;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.request.terraineditorrequest.SFTerrainEditorCarveListRequest;
import spenefett.request.terraineditorrequest.SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest$SFTerrainEditorMode;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class ovg
extends JInternalFrame {
    private JButton byuf;
    private JButton byug;
    private JButton byuh;
    private JButton byui;
    private JButton byuj;
    private ButtonGroup byuk;
    private JButton byul;
    private JButton byum;
    private JButton byun;
    private JButton byuo;
    JToggleButton byup;
    JToggleButton byuq;
    JToggleButton byur;
    JToggleButton byus;
    private JToggleButton byut;
    private JCheckBox byuu;
    private JCheckBox byuv;
    private JCheckBox byuw;
    private JCheckBox byux;
    private JCheckBox byuy;
    JCheckBox byuz;
    JComboBox byva;
    JButton byvb;
    private JLabel byvc;
    JList byvd;
    JList byve;
    JList byvf;
    private JButton cyrz;
    private JButton cysa;
    private JComboBox cysb;
    private JSlider cysc;
    private JSlider cysd = new JSlider(0, 100, 100);
    private JLabel cyse = new JLabel("Blend 100%");
    private JCheckBox cysf;
    JList cysg;
    private JComboBox cysh;
    private JLabel cysi;
    private JTextField cysj;
    private JPanel cysk;
    private JPanel byvg;
    private JPanel byvh;
    private JPanel byvi;
    private JPanel byvj;
    JSlider byvk;
    private JSlider byvl;
    private JSlider byvm;
    JTabbedPane byvn;
    private JTextField byvo;
    private JTextField byvp;
    private JTextPane byvq;
    private JToolBar byvr;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JLabel bphl;
    private JLabel bphm;
    private JPanel bwcg;
    private JPanel ibj;
    private JPanel ibk;
    private JPanel bxan;
    private JPanel byvs;
    private JPanel byvt;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JScrollPane bxao;
    private JScrollPane byvu;
    nvt bwdk = null;
    Map byti = ner.rzk();
    SFGUID[] bysv = null;
    int[] bmqc = null;
    Set byvv = ner.rzl();
    List byvw = null;
    String byvx = null;
    private Vector byvy = new Vector();
    private int bmpx = 1;
    static ovg byvz = null;
    private final hgd cysl = new soy(this);
    int bytk = -1;
    int bywa = 0;

    public ovg() {
        byvz = this;
        this.cpz();
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH;
    }

    private void cpz() {
        this.byuk = new ButtonGroup();
        this.byvj = new JPanel();
        this.bwcg = new JPanel();
        this.byuy = new JCheckBox();
        this.byux = new JCheckBox();
        this.byuz = new JCheckBox();
        this.ibj = new JPanel();
        this.byvs = new JPanel();
        this.byvk = new JSlider();
        this.icj = new JLabel();
        this.byvt = new JPanel();
        this.byvl = new JSlider();
        this.ick = new JLabel();
        this.ibk = new JPanel();
        this.byvb = new owq(this);
        this.byva = new JComboBox();
        this.bxan = new JPanel();
        this.bwce = new JLabel();
        this.byvp = new JTextField();
        this.byuu = new JCheckBox();
        this.byuf = new JButton();
        this.byuv = new JCheckBox();
        this.byvr = new JToolBar();
        this.byup = new JToggleButton();
        this.byuq = new JToggleButton();
        this.byut = new JToggleButton();
        this.byur = new JToggleButton();
        this.byus = new JToggleButton();
        this.byvn = new JTabbedPane();
        this.byvh = new JPanel();
        this.byuj = new JButton();
        this.byul = new JButton();
        this.byvi = new JPanel();
        this.hzy = new JScrollPane();
        this.byve = new JList();
        this.byuh = new JButton();
        this.byvg = new JPanel();
        this.cysk = new JPanel();
        this.cysj = new JTextField();
        this.cysb = new JComboBox();
        this.cysc = new JSlider(0, 60, 0);
        this.cysf = new JCheckBox("Draw a path (click places anchors)");
        this.cysg = new JList();
        this.cyrz = new JButton("Refresh");
        this.cysa = new JButton("Remove");
        this.cysh = new JComboBox();
        this.cysi = new JLabel(" ");
        this.hzz = new JScrollPane();
        this.byvf = new JList();
        this.byvm = new JSlider();
        this.hzx = new JLabel();
        this.byvo = new JTextField();
        this.byug = new JButton();
        this.bphl = new JLabel();
        this.byui = new JButton();
        this.byuw = new JCheckBox();
        this.bxao = new JScrollPane();
        this.byvd = new JList();
        this.bphm = new JLabel();
        this.byum = new JButton();
        this.byvc = new JLabel();
        this.byvu = new JScrollPane();
        this.byvq = new JTextPane();
        this.byun = new JButton();
        this.byuo = new JButton();
        this.setClosable(true);
        this.byvj.setBorder(BorderFactory.createTitledBorder("Tool Parameters..."));
        this.bwcg.setBorder(BorderFactory.createBevelBorder(0));
        this.byuy.setText(" Surface Normal");
        this.byux.setText("Show Light");
        this.byuz.setText("Wireframe(W)");
        GroupLayout groupLayout = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.byuy).addGap(2, 2, 2).addComponent(this.byux).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byuz).addContainerGap(49, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.byux, -2, 20, -2).addComponent(this.byuz).addComponent(this.byuy)).addContainerGap(8, Short.MAX_VALUE)));
        this.ibj.setBorder(BorderFactory.createBevelBorder(0));
        this.icj.setText("Brush Radius(R)");
        GroupLayout groupLayout2 = new GroupLayout(this.byvs);
        this.byvs.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE).addComponent(this.byvk, -2, -1, -2)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.byvk, -2, -1, -2).addComponent(this.icj)).addContainerGap()));
        this.ick.setText("Brush Strength(T)");
        GroupLayout groupLayout3 = new GroupLayout(this.byvt);
        this.byvt.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.byvl, -1, 212, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.byvl, -2, -1, -2).addComponent(this.ick)).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.ibj);
        this.ibj.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.byvt, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.byvs, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addComponent(this.byvs, -2, 32, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.byvt, -2, 32, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.ibk.setBorder(BorderFactory.createBevelBorder(0));
        this.byvb.setText("jButton1");
        this.byva.setModel(new DefaultComboBoxModel<String>(new String[]{"Linear", "Squared", "InvSquared", "Constant"}));
        GroupLayout groupLayout5 = new GroupLayout(this.ibk);
        this.ibk.setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.byva, 0, 95, Short.MAX_VALUE).addComponent(this.byvb, -1, 95, Short.MAX_VALUE));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.byvb, -2, 80, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byva, -2, -1, -2)));
        this.bxan.setBorder(BorderFactory.createBevelBorder(0));
        this.bwce.setText("Height(ALT)");
        this.byvp.setText("0");
        this.byuu.setText("Absolute Height");
        this.byuf.setText("BakeMaps");
        this.byuv.setText("Hide Water");
        GroupLayout groupLayout6 = new GroupLayout(this.bxan);
        this.bxan.setLayout(groupLayout6);
        groupLayout6.setHorizontalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addContainerGap().addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.byuu).addGroup(groupLayout6.createSequentialGroup().addComponent(this.bwce).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byvp))).addGroup(groupLayout6.createSequentialGroup().addComponent(this.byuf).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byuv))).addContainerGap(47, Short.MAX_VALUE)));
        groupLayout6.setVerticalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addContainerGap().addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwce).addComponent(this.byvp, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.byuu).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.byuf).addComponent(this.byuv)).addContainerGap(17, Short.MAX_VALUE)));
        GroupLayout groupLayout7 = new GroupLayout(this.byvj);
        this.byvj.setLayout(groupLayout7);
        groupLayout7.setHorizontalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout7.createSequentialGroup().addComponent(this.ibk, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxan, -1, -1, Short.MAX_VALUE)).addComponent(this.bwcg, -1, -1, Short.MAX_VALUE).addComponent(this.ibj, -1, -1, Short.MAX_VALUE))));
        groupLayout7.setVerticalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addComponent(this.ibj, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwcg, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bxan, -1, -1, Short.MAX_VALUE).addComponent(this.ibk, -2, -1, -2))));
        this.byvr.setBorder(new SoftBevelBorder(0));
        this.byvr.setFloatable(false);
        this.byvr.setRollover(true);
        this.byuk.add(this.byup);
        this.byup.setSelected(true);
        this.byup.setText("Add(A)");
        this.byvr.add(this.byup);
        this.byuk.add(this.byuq);
        this.byuq.setText("Flatten(F)");
        this.byvr.add(this.byuq);
        this.byuk.add(this.byut);
        this.byut.setText("Smooth(S)");
        this.byvr.add(this.byut);
        this.byuk.add(this.byur);
        this.byur.setText("Move(M)");
        this.byvr.add(this.byur);
        this.byuk.add(this.byus);
        this.byus.setText("Set(D)");
        this.byvr.add(this.byus);
        this.byuj.setText("Fit To Road");
        this.byul.setText("Recreate Physics");
        GroupLayout groupLayout8 = new GroupLayout(this.byvh);
        this.byvh.setLayout(groupLayout8);
        groupLayout8.setHorizontalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.byuj, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.byul, GroupLayout.Alignment.LEADING, -1, 126, Short.MAX_VALUE)).addContainerGap(223, Short.MAX_VALUE)));
        groupLayout8.setVerticalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addComponent(this.byuj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byul).addContainerGap(213, Short.MAX_VALUE)));
        this.byvn.addTab("Geometry", this.byvh);
        this.byve.setModel(new ovh(this));
        this.hzy.setViewportView(this.byve);
        this.byuh.setText("Change Material");
        GroupLayout groupLayout9 = new GroupLayout(this.byvi);
        this.byvi.setLayout(groupLayout9);
        groupLayout9.setHorizontalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addComponent(this.hzy, -2, 154, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byuh).addContainerGap(68, Short.MAX_VALUE)));
        groupLayout9.setVerticalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.byuh).addComponent(this.hzy, -1, 243, Short.MAX_VALUE)).addContainerGap()));
        JPanel jPanel = new JPanel(new FlowLayout(0));
        this.cysd.setToolTipText("<HTML>How much of the painted material a stroke settles at.<br>100% paints it pure, the way it always has. Lower values leave the material<br>already on the ground filling the rest, so holding the brush blends the two.</HTML>");
        jPanel.add(new JLabel("Paint strength:"));
        jPanel.add(this.cysd);
        jPanel.add(this.cyse);
        JPanel jPanel2 = new JPanel(new BorderLayout());
        jPanel2.add((Component)this.byvi, "Center");
        jPanel2.add((Component)jPanel, "South");
        this.byvn.addTab("Materials", jPanel2);
        this.byvf.setModel(new ovs(this));
        this.hzz.setViewportView(this.byvf);
        this.hzx.setText("Volume:");
        this.byvo.setText("jTextField1");
        this.byug.setText("Calc");
        this.bphl.setText("Dissip:");
        this.byui.setText("Clear");
        this.byuw.setText("Paint Override");
        this.byvd.setModel(new owd(this));
        this.bxao.setViewportView(this.byvd);
        this.bphm.setText("Used Audio Channels:");
        this.byum.setText("Refresh");
        this.byvc.setText("SelectedAudio");
        this.byvq.setEditable(false);
        this.byvq.setText("Audio Description");
        this.byvu.setViewportView(this.byvq);
        this.byun.setText("Reload");
        GroupLayout groupLayout10 = new GroupLayout(this.byvg);
        this.byvg.setLayout(groupLayout10);
        groupLayout10.setHorizontalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addContainerGap().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.byvu, -1, 112, Short.MAX_VALUE).addComponent(this.byvc, GroupLayout.Alignment.LEADING).addComponent(this.bxao, GroupLayout.Alignment.LEADING, -2, 112, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.hzz, -1, 213, Short.MAX_VALUE).addGroup(groupLayout10.createSequentialGroup().addComponent(this.hzx).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byvm, -1, 171, Short.MAX_VALUE)).addGroup(groupLayout10.createSequentialGroup().addComponent(this.bphm, -2, 107, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byum, -1, 102, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout10.createSequentialGroup().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addComponent(this.bphl, -1, 32, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byvo, -2, 45, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byug).addGap(2, 2, 2)).addGroup(groupLayout10.createSequentialGroup().addComponent(this.byuw, -2, 101, -2).addGap(41, 41, 41))).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.byui, -1, 71, Short.MAX_VALUE).addComponent(this.byun, -1, 71, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout10.setVerticalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.byvm, 0, 0, Short.MAX_VALUE).addComponent(this.hzx, -1, -1, Short.MAX_VALUE).addComponent(this.byvc, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addGroup(groupLayout10.createSequentialGroup().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.byuw, 0, 0, Short.MAX_VALUE).addComponent(this.byun, -2, 19, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.byui, -2, 19, -2).addComponent(this.byug, -2, 19, -2).addComponent(this.byvo, -2, 18, -2).addComponent(this.bphl)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bphm).addComponent(this.byum, -2, 19, -2))).addComponent(this.byvu, -2, 67, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bxao, -1, 158, Short.MAX_VALUE).addComponent(this.hzz, -1, 158, Short.MAX_VALUE)).addContainerGap()));
        this.byvn.addTab("Audio", this.byvg);
        this.cysj.setText("25");
        this.cysb.setModel(new DefaultComboBoxModel<String>(new String[]{"Cut", "Add", "Smooth"}));
        this.cysh.setModel(new DefaultComboBoxModel<String>(new String[]{"Keep terrain blend", "Slot 0", "Slot 1", "Slot 2", "Slot 3", "Slot 4", "Slot 5", "Slot 6", "Slot 7"}));
        this.cysk.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(4, 6, 4, 6);
        gridBagConstraints.anchor = 17;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        this.cysk.add((Component)new JLabel("Operation"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.weightx = 1.0;
        this.cysk.add((Component)this.cysb, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 0;
        gridBagConstraints.weightx = 0.0;
        this.cysk.add((Component)new JLabel("Depth"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.weightx = 1.0;
        this.cysk.add((Component)this.cysj, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = 0;
        gridBagConstraints.weightx = 0.0;
        this.cysk.add((Component)new JLabel("Wall"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.weightx = 1.0;
        this.cysk.add((Component)this.cysh, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = 0;
        gridBagConstraints.weightx = 0.0;
        this.cysk.add((Component)new JLabel("Roughness"), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.weightx = 1.0;
        this.cysk.add((Component)this.cysc, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        this.cysk.add((Component)this.cysf, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        this.cysk.add((Component)this.cysi, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        this.cysk.add((Component)new JLabel("Carves on this tile"), gridBagConstraints);
        this.cysg.setSelectionMode(0);
        this.cysg.setFont(new Font("Monospaced", 0, 11));
        JScrollPane jScrollPane = new JScrollPane(this.cysg);
        jScrollPane.setPreferredSize(new Dimension(240, 90));
        jScrollPane.setMinimumSize(new Dimension(80, 40));
        gridBagConstraints.gridy = 7;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.cysk.add((Component)jScrollPane, gridBagConstraints);
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new FlowLayout(0, 4, 0));
        jPanel3.add(this.cyrz);
        jPanel3.add(this.cysa);
        gridBagConstraints.gridy = 8;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        this.cysk.add((Component)jPanel3, gridBagConstraints);
        this.cyrz.addActionListener(new owk(this));
        this.cysa.addActionListener(new owl(this));
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        JTextArea jTextArea = new JTextArea("UNFINISHED - NOT RELIABLE. A single straight through-cut is\nthe only case that holds up; multi-segment paths leave a hole\nwhere the segments meet.\n\nTo carve a cave you can trust, export the tile with\nscripts/sftm.py, edit it in Blender, and import it back.\n\nClick the terrain to sink a shaft along its surface normal.\nDrag before releasing to angle the tunnel that way.\n\nRadius comes from the brush slider. The carve happens on\nrelease, not while dragging, because it adds geometry.\n\nAdd and Smooth always re-mesh a column of the tile around\nthe stroke - only one backend can do either, and that is\nhow it works. Sculpting inside that column is lost.\n\nSmooth relaxes the rock without adding or removing any.\nThe brush strength slider sets how far.\n\nSave writes the mesh; the tile still needs baking before\nthe cave appears in game.");
        jTextArea.setEditable(false);
        jTextArea.setOpaque(false);
        jTextArea.setLineWrap(true);
        jTextArea.setWrapStyleWord(true);
        JScrollPane jScrollPane2 = new JScrollPane(jTextArea);
        jScrollPane2.setBorder(null);
        jScrollPane2.getViewport().setOpaque(false);
        jScrollPane2.setOpaque(false);
        jScrollPane2.setPreferredSize(new Dimension(240, 90));
        jScrollPane2.setMinimumSize(new Dimension(80, 40));
        this.cysk.add((Component)jScrollPane2, gridBagConstraints);
        JScrollPane jScrollPane3 = new JScrollPane(this.cysk);
        jScrollPane3.setBorder(null);
        jScrollPane3.getVerticalScrollBar().setUnitIncrement(16);
        this.byvn.addTab("Cave (unfinished)", jScrollPane3);
        this.byuo.setText("Save");
        GroupLayout groupLayout11 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout11);
        groupLayout11.setHorizontalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addGap(12, 12, 12).addComponent(this.byvr, -2, 255, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byuo)).addGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.byvn, GroupLayout.Alignment.LEADING, 0, 354, Short.MAX_VALUE).addComponent(this.byvj, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)));
        groupLayout11.setVerticalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addContainerGap().addGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.byuo).addComponent(this.byvr, -2, 25, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byvj, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byvn, -2, 293, -2)));
        this.pack();
    }

    public static ovg tsg() {
        return byvz;
    }

    public void aad(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public void tes() {
        this.tsa();
        this.byvw = ner.rzj();
        for (dvg dvg2 : dvm.jtu().values()) {
            this.byvw.add(dvg2);
        }
        Collections.sort(this.byvw);
        this.byuh.addActionListener(new owm(this));
        this.byvd.setModel(new own(this));
        this.byvf.setModel(new owo(this));
        this.byvd.addListSelectionListener(new owp(this));
        this.byve.setModel(new ovi(this));
        this.byve.addListSelectionListener(new ovj(this));
        this.byvf.addListSelectionListener(new ovk(this));
        this.edf(1);
        this.byvm.addChangeListener(new ovl(this));
        ovm ovm2 = new ovm(this);
        this.byuu.addActionListener(ovm2);
        this.byux.addActionListener(ovm2);
        this.byuy.addActionListener(ovm2);
        this.byuz.addActionListener(ovm2);
        this.byup.addActionListener(ovm2);
        this.byuq.addActionListener(ovm2);
        this.byur.addActionListener(ovm2);
        this.byus.addActionListener(ovm2);
        this.byut.addActionListener(ovm2);
        this.byvk.setMinimum(1);
        this.byvk.setMaximum(10000);
        this.byvk.setValue(5000);
        this.byvk.addChangeListener(new ovn(this));
        this.byvk.setSnapToTicks(true);
        this.byvk.setMinorTickSpacing(10);
        this.byvk.setMinorTickSpacing(100);
        this.byvl.setMinimum(1);
        this.byvl.setMaximum(50);
        this.byvl.setValue(10);
        this.byvl.addChangeListener(new ovo(this));
        this.cysd.addChangeListener(new ovp(this));
        this.byva.addActionListener(new ovq(this));
        this.byva.setSelectedIndex(1);
        ((owq)this.byvb).edd(1);
        this.addInternalFrameListener(new ovr(this));
        this.cysf.addActionListener(new ovt(this));
        this.cysc.addChangeListener(new ovu(this));
        this.cysb.addActionListener(new ovv(this));
        this.cysh.addActionListener(new ovw(this));
        this.cysj.addActionListener(new ovx(this));
        this.cysj.addFocusListener(new ovy(this));
        this.byvn.addChangeListener(new ovz(this));
        this.byul.addActionListener(new owa(this));
        this.byuj.addActionListener(new owb(this));
        this.tse();
        this.byvm.setMinimum(0);
        this.byvm.setMaximum(255);
        this.byvm.setValue(255);
        this.byuo.addActionListener(new owc(this));
        this.byuf.addActionListener(new owe(this));
        this.byuv.addActionListener(new owf(this));
        this.byug.addActionListener(new owg(this));
        this.byui.addActionListener(new owh(this));
        this.byvo.setText("4.0");
        this.byuw.addActionListener(new owj(this));
        this.byum.addActionListener(new sow(this));
        this.byun.addActionListener(new sox(this));
    }

    void ytt() {
        this.cyse.setText("Blend " + this.cysd.getValue() + "%");
        this.tse();
    }

    void tsh() {
        dvm.jtt();
    }

    void brk(boolean bl) {
        moe moe2 = (moe)this.bwdk.atj(4112);
        moe2.dtt(this.bmpx);
        float f = Float.valueOf(this.byvo.getText()).floatValue();
        if (f <= 0.0f) {
            return;
        }
        moe2.axk(f);
        moe2.bnk(bl);
        this.bwdk.aaa(moe2, null, null);
    }

    public void ytu() {
        if (this.bwdk == null) {
            return;
        }
        SFTerrainEditorCarveListRequest sFTerrainEditorCarveListRequest = (SFTerrainEditorCarveListRequest)this.bwdk.atj(4113);
        if (sFTerrainEditorCarveListRequest == null) {
            return;
        }
        sFTerrainEditorCarveListRequest.ajyf = SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction.CARVE_LIST_QUERY.ordinal();
        sFTerrainEditorCarveListRequest.edw = -1;
        this.bwdk.aaa(sFTerrainEditorCarveListRequest, this.cysl, null);
    }

    public void ytv() {
        if (this.bwdk == null) {
            return;
        }
        int n = this.cysg.getSelectedIndex();
        if (n < 0) {
            this.abt("Select a carve to remove.", true);
            return;
        }
        SFTerrainEditorCarveListRequest sFTerrainEditorCarveListRequest = (SFTerrainEditorCarveListRequest)this.bwdk.atj(4113);
        if (sFTerrainEditorCarveListRequest == null) {
            return;
        }
        sFTerrainEditorCarveListRequest.ajyf = SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction.CARVE_LIST_REMOVE.ordinal();
        sFTerrainEditorCarveListRequest.edw = n;
        this.bwdk.aaa(sFTerrainEditorCarveListRequest, this.cysl, null);
    }

    public void abt(String string, boolean bl) {
        if (this.cysi == null) {
            return;
        }
        this.cysi.setForeground(bl ? Color.RED.darker() : Color.BLACK);
        this.cysi.setText("<HTML>" + string.replace("&", "&amp;").replace("<", "&lt;") + "</HTML>");
        this.cysi.setToolTipText(string);
        if (!bl) {
            this.ytu();
        }
    }

    void tsi() {
        boolean bl = this.byuv.isSelected();
        for (Map.Entry entry : this.bwdk.aby().entrySet()) {
            dxg dxg2 = (dxg)entry.getValue();
            for (SFObject sFObject : dxg2.kbr()) {
                duw duw2;
                String string;
                if (!(sFObject instanceof duw) || !(string = (duw2 = (duw)sFObject).getObjectDescriptionFilename().toLowerCase()).contains("waterplain") && !string.contains("surf") && !string.contains("river") && !string.contains("lake") && !string.contains("waterfall")) continue;
                duw2.setVisible(!bl);
            }
        }
    }

    public boolean ytw() {
        if (this.bysv == null || this.bysv.length == 0) {
            nhv.aav(4, this.getClass().getName(), "saveTerrainMeshes() : no terrain meshes selected - nothing to save.");
            return false;
        }
        this.tsj();
        return true;
    }

    void tsj() {
        moo moo2 = (moo)this.bwdk.atj(4101);
        this.bwdk.aaa(moo2, null, null);
        String string = SFDarkfallConfig.bprh + "worldbuilder/vegetation/vegetation.xml";
        String string2 = SFDarkfallConfig.bprh + "veg/";
        for (int i = 0; i < this.bysv.length; ++i) {
            mof mof2 = (mof)this.bwdk.atj(4108);
            mof2.ahm(this.bysv[i]);
            mof2.bmf(string2);
            mof2.bmg(string);
            mof2.bme("");
            this.bwdk.aaa(mof2, null, null);
        }
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void tsk() {
        String[] stringArray;
        String string = SFDarkfallConfig.bprh + "xml/terrain/";
        File file = new File(string);
        for (String string2 : stringArray = file.list()) {
            if (!string2.endsWith("_edit.xml")) continue;
            Document document = null;
            try {
                document = lrq.bfw("xml/terrain/" + string2);
            }
            catch (Exception exception) {
                nhv.aav(5, this.getClass().getName(), "scriptChangeEditXmlFiles() :failed to parse " + string2);
                continue;
            }
            Node node = lrq.aaa("SFObject", document);
            Node node2 = lrq.aaa("CollisionInformation", node);
            Node node3 = lrq.aaa("CollisionModelInformation", node2);
            Node node4 = lrq.aaa("StaticScheme", node3);
            Node node5 = lrq.aaa("Type", node4);
            Node node6 = node5.getAttributes().getNamedItem("Value");
            node6.setNodeValue("SFDUMMYCOLLISIONSCHEME");
            Node node7 = lrq.aaa("FileName", node4);
            node6 = node7.getAttributes().getNamedItem("Value");
            node6.setNodeValue("dummy.sfc");
            String string3 = SFDarkfallConfig.bprh + "mesh/";
            lrr.aaa(document, SFDarkfallConfig.bprh + "xml/terrain/" + string2);
            String string4 = SFDarkfallConfig.bprh + "worldbuilder/vegetation/vegetation.xml";
            String string5 = SFDarkfallConfig.bprh + "veg/";
            mof mof2 = (mof)this.bwdk.atj(4108);
            String string6 = string2.replace(".xml", ".sftm");
            String string7 = string2.replace(".xml", ".sfv");
            mof2.bme(string3 + string6);
            File file2 = new File(string3 + string6);
            if (!file2.exists()) continue;
            mof2.bmg(string4);
            mof2.bmf(string5 + string7);
            mof2.ahm(this.bysv[0]);
            soz soz2 = new soz(this);
            this.bwdk.aaa(mof2, soz2, string + string2);
        }
    }

    private void tsl() {
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/";
        File file = new File(string);
        String[] stringArray = file.list();
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i];
            if (string2.contains(".")) continue;
            File file2 = new File(string + string2);
            lqo lqo2 = new lqo(string + string2 + "/" + string2 + ".xml");
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (Exception exception) {
                nhv.aav(5, this.getClass().getName(), "scriptChangeObjectSpaces() :file" + lqo2.getAbsolutePath() + " could not be parsed!!");
                continue;
            }
            Node node = lrq.aaa("SFObjectSpace", document);
            List list = lrq.aac("SFWorldMeshObject", node);
            int n = 0;
            for (Node node2 : list) {
                Node node3 = lrq.aaa("DescriptionFilename", node2);
                Node node4 = lrq.aaa("SFString", node3);
                Node node5 = node4.getAttributes().getNamedItem("Value");
                String string3 = node5.getNodeValue();
                if (!string3.equals("terrain/terrain_" + string2 + ".xml")) continue;
                string3 = string3.replace(".xml", "_edit.xml");
                node5.setNodeValue(string3);
                ++n;
                Node node6 = lrq.aaa("ResourceType", node2);
                Node node7 = lrq.aaa("SFInteger", node6);
                Node node8 = node7.getAttributes().getNamedItem("Value");
                node8.setNodeValue("24");
            }
            if (n > 0) {
                lrr.aaa(document, lqo2);
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "scriptChangeObjectSpaces() :" + string2 + " no occurences were replaced!");
        }
    }

    void tsm() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileFilter(new pxc("sftm", "SFTM files "));
        jFileChooser.setMultiSelectionEnabled(true);
        jFileChooser.setCurrentDirectory(new File("./darkfall/data/dev/dfdata/mesh"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            File[] fileArray;
            for (File file : fileArray = jFileChooser.getSelectedFiles()) {
                mod mod2 = (mod)this.bwdk.atj(4109);
                mod2.bmc("./terrainbmps/");
                mod2.bmb(file.getAbsolutePath());
                mod2.bmd("");
                this.bwdk.aaa(mod2, null, null);
            }
        }
    }

    void tse() {
        if (this.bysv == null || this.bysv.length == 0 || this.bysv[0] == null) {
            nhv.aav(5, this.getClass().getName(), "setBrushPropertiesInEngine() : Engine guid is invalid or null. can not send set brush properties request");
            return;
        }
        SFTerrainEditorSetBrushRequest sFTerrainEditorSetBrushRequest = (SFTerrainEditorSetBrushRequest)this.bwdk.atj(4097);
        sFTerrainEditorSetBrushRequest.Radius = this.getRadius();
        sFTerrainEditorSetBrushRequest.jij = (float)this.byvl.getValue() / 10.0f;
        sFTerrainEditorSetBrushRequest.bmpo = this.bysv;
        sFTerrainEditorSetBrushRequest.bmpp = this.tsn();
        Float f = Float.valueOf(this.byvp.getText());
        sFTerrainEditorSetBrushRequest.zoc = f == null ? 0.0f : f.floatValue();
        sFTerrainEditorSetBrushRequest.bmpq = this.byuu.isSelected();
        sFTerrainEditorSetBrushRequest.bmpr = this.byva.getSelectedIndex();
        sFTerrainEditorSetBrushRequest.bmps = this.byuy.isSelected();
        sFTerrainEditorSetBrushRequest.bmpt = this.byux.isSelected();
        sFTerrainEditorSetBrushRequest.bmpu = this.byuz.isSelected();
        sFTerrainEditorSetBrushRequest.bmpv = this.byve.getSelectedIndex();
        int n = this.byvn.getSelectedIndex();
        if (n == 0) {
            sFTerrainEditorSetBrushRequest.bmpw = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_GEOMETRY.ordinal();
        } else if (n == 1) {
            sFTerrainEditorSetBrushRequest.bmpw = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_MATERIALS.ordinal();
        } else if (n == 2) {
            sFTerrainEditorSetBrushRequest.bmpw = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_AUDIO.ordinal();
        } else if (n == 3) {
            sFTerrainEditorSetBrushRequest.bmpw = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_CAVE.ordinal();
        }
        if (sFTerrainEditorSetBrushRequest.bmpv < 0 || sFTerrainEditorSetBrushRequest.bmpv > 7) {
            sFTerrainEditorSetBrushRequest.bmpv = 0;
        }
        sFTerrainEditorSetBrushRequest.bmpy = this.byvm.getValue();
        sFTerrainEditorSetBrushRequest.cxhd = (float)this.cysd.getValue() / 100.0f;
        if (n == 3) {
            float f2 = 25.0f;
            try {
                f2 = Float.parseFloat(this.cysj.getText().trim());
            }
            catch (NumberFormatException numberFormatException) {
                f2 = 25.0f;
            }
            if (f2 < 1.0f) {
                f2 = 1.0f;
            }
            sFTerrainEditorSetBrushRequest.zoc = f2;
            sFTerrainEditorSetBrushRequest.bmpv = this.cysh.getSelectedIndex() - 1;
            int n2 = this.cysb.getSelectedIndex();
            if (n2 < 0 || n2 >= SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp.values().length) {
                n2 = SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp.CAVE_SUBTRACT.ordinal();
            }
            sFTerrainEditorSetBrushRequest.cxha = n2;
            sFTerrainEditorSetBrushRequest.cxhb = (float)this.cysc.getValue() / 100.0f;
            sFTerrainEditorSetBrushRequest.cxhc = this.cysf.isSelected();
        }
        if (this.byuw.isSelected()) {
            sFTerrainEditorSetBrushRequest.bmpx = this.bmpx + 2000;
            if (sFTerrainEditorSetBrushRequest.bmpy == 0) {
                sFTerrainEditorSetBrushRequest.bmpy = 1;
            }
        } else {
            sFTerrainEditorSetBrushRequest.bmpx = this.bmpx + 1000;
        }
        this.bwdk.aaa(sFTerrainEditorSetBrushRequest, null, null);
    }

    private void tsa() {
        String string = "xml/terrain/TerrainMaterials.xml";
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "parseGlobalMaterials() : error parsing global materials" + String.valueOf(exception));
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFMaterial");
        if (nodeList.getLength() == 0) {
            nhv.aav(5, this.getClass().getName(), "parseGlobalMaterials() : no SFMaterial node found ");
            return;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node;
            Node node2 = nodeList.item(i);
            Node node3 = node2.getAttributes().getNamedItem("ID");
            Integer n = 0;
            if (node3 != null && node3.getNodeValue() != null) {
                n = Integer.parseInt(node3.getNodeValue());
            }
            if ((node = lrq.aae("Far", node2)) == null) continue;
            Node node4 = node.getAttributes().getNamedItem("Texture");
            if (node4 == null) {
                return;
            }
            String string2 = node4.getNodeValue();
            this.byti.put(n, new ows(this, string2));
        }
        document.getChildNodes();
    }

    public float getRadius() {
        return (float)this.byvk.getValue() / 100.0f;
    }

    public void setRadius(float f) {
        this.byvk.setValue((int)(f * 100.0f));
    }

    public float jff() {
        return (float)this.byvl.getValue() / 100.0f;
    }

    public void anp(float f) {
        this.byvl.setValue((int)(f * 100.0f));
    }

    public void ede(int n) {
        this.byvm.setValue(n);
    }

    public void apl(float f) {
        this.byvp.setText(String.valueOf(f));
        this.tse();
    }

    public void edb(int n) {
        if (n == -1) {
            return;
        }
        this.byve.setSelectedIndex(n);
        this.tse();
    }

    public void edc(int n) {
        if (n == 0) {
            this.byup.setSelected(true);
        } else if (n == 1 && this.byuq.isEnabled()) {
            this.byuq.setSelected(true);
        } else if (n == 2) {
            this.byut.setSelected(true);
        } else if (n == 3 && this.byur.isEnabled()) {
            this.byur.setSelected(true);
        } else if (n == 4) {
            this.byus.setSelected(true);
        }
        this.tse();
    }

    private int tsn() {
        if (this.byup.isSelected()) {
            return 0;
        }
        if (this.byuq.isSelected()) {
            return 1;
        }
        if (this.byut.isSelected()) {
            return 2;
        }
        if (this.byur.isSelected()) {
            return 3;
        }
        if (this.byus.isSelected()) {
            return 4;
        }
        return 0;
    }

    public void trz() {
        this.byuz.setSelected(!this.byuz.isSelected());
        this.tse();
    }

    public void aax(SFObject sFObject) {
        Object object2;
        if (!(sFObject instanceof duw)) {
            nhv.aav(5, this.getClass().getName(), "setEditedMesh() : object not a worldmesh object");
        }
        this.byvy.clear();
        duw duw2 = (duw)sFObject;
        ArrayList arrayList = ner.rzj();
        arrayList.add(duw2.jst());
        this.byvy.add(duw2.getObjectDescriptionFilename());
        for (Object object2 : this.bwdk.aby().values()) {
            for (SFObject sFObject2 : ((dxg)object2).kbr()) {
                String string = sFObject2.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water") || SFGUID.equal(duw2.getGUID(), sFObject2.getGUID())) continue;
                this.byvy.add(string);
                arrayList.add(sFObject2.getGUID());
            }
        }
        this.bysv = new SFGUID[arrayList.size()];
        arrayList.toArray(this.bysv);
        this.setTitle("Terrain Mesh Editor...Currently editing:" + duw2.getObjectDescriptionFilename());
        this.tse();
        moh moh2 = (moh)this.bwdk.atj(4103);
        object2 = new spa(this);
        this.bwdk.aaa(moh2, (hgd)object2, null);
        this.ytu();
        this.tst();
        this.byvd.setSelectedIndex(0);
        this.byvx = null;
        mno mno2 = (mno)this.bwdk.atj(3586);
        mno2.ahm(this.bysv[0]);
        mno2.ctf(2);
        mno2.bjk(true);
        this.bwdk.aaa(mno2, new spb(this), null);
    }

    void tsd() {
        Object object;
        nvt nvt2 = this.bwdk;
        JDialog jDialog = new JDialog((Frame)nvt2, true);
        jDialog.setTitle("Global Materials");
        jDialog.setSize(new Dimension(300, 700));
        JPanel jPanel = new JPanel(new BorderLayout());
        Vector<String> vector = new Vector<String>();
        for (int i = 0; i < this.byti.size(); ++i) {
            object = (ows)this.byti.get(i);
            if (object != null) {
                vector.add(((ows)object).DisplayName);
                continue;
            }
            vector.add("error not found");
        }
        JList jList = new JList(vector);
        object = new JScrollPane(jList);
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new spc(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new spd(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)object, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.bytk = -1;
        jDialog.setVisible(true);
    }

    public void close() {
        byvz = null;
        this.dispose();
    }

    public boolean tsc() {
        Vector<String> vector = new Vector<String>();
        Vector<SFObject> vector2 = new Vector<SFObject>();
        for (dxg dxg2 : this.bwdk.aby().values()) {
            for (SFObject sFObject : dxg2.kbr()) {
                String string = sFObject.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water")) continue;
                vector.add(string);
                vector2.add(sFObject);
            }
        }
        if (vector.size() == 0) {
            return false;
        }
        if (vector.size() == 1) {
            this.aax((SFObject)vector2.get(0));
            return true;
        }
        String string = (String)JOptionPane.showInternalInputDialog(this, "Please pick mesh whose palette will be editable.", "Pick pallette mesh", 1, null, vector.toArray(), vector.get(0));
        if (string != null) {
            int n;
            for (n = 0; n < vector.size() && !((String)vector.get(n)).equals(string); ++n) {
            }
            this.aax((SFObject)vector2.get(n));
            return true;
        }
        return false;
    }

    private void tso() {
    }

    private void tsp() {
    }

    private void tsq() {
        for (String string : this.byvy) {
            mpg mpg2 = (mpg)this.bwdk.aag(22);
            mpg2.bmsy = SFDarkfallConfig.bprh + "xml/" + string;
            mpg2.bmsz = mpg2.bmsy;
            mpg2.bmsx = 1;
            mpg2.bmtc = false;
            mpg2.bmta = true;
            if (pym.cbxl == null) {
                pym.uhl();
            }
            mpg2.bmtb = pym.cbxl;
            mpg2.Scale = 1.0f;
            this.bwdk.aad(mpg2);
        }
    }

    void tsr() {
        if (this.bysv == null || this.bysv.length == 0) {
            return;
        }
        for (int i = 0; i < this.bysv.length; ++i) {
            mot mot2 = (mot)this.bwdk.atj(4107);
            int[] nArray = new int[]{this.bmpx + 1000, this.bmpx, this.bmpx + 2000};
            mot2.ada(nArray);
            mot2.ahm(this.bysv[i]);
            this.bwdk.aaa(mot2, null, null);
        }
    }

    void tss() {
        if (osn.bypo == null) {
            return;
        }
        if (!osn.bypo.isVisible()) {
            return;
        }
        dwt dwt2 = osn.bypo.trh();
        mog mog2 = (mog)this.bwdk.atj(4105);
        mog2.bmpb = dwt2.jzb();
        mog2.bmpc = true;
        spe spe2 = new spe(this);
        this.bwdk.aaa(mog2, spe2, null);
    }

    public void tst() {
        this.bywa = this.bysv.length;
        this.byvv.clear();
        for (int i = 0; i < this.bysv.length; ++i) {
            moi moi2 = (moi)this.bwdk.atj(4106);
            moi2.ahm(this.bysv[i]);
            moi2.dtu(2);
            this.bwdk.aaa(moi2, new spg(this), null);
        }
    }

    void brl(boolean bl) {
        if (this.byvx == null || this.bysv == null || this.bysv.length == 0) {
            return;
        }
        for (int i = 0; i < this.bysv.length; ++i) {
            mnk mnk2 = (mnk)this.bwdk.atj(3585);
            mnk2.ctb(1);
            mnk2.ahm(this.bysv[i]);
            mnk2.bjk(false);
            int n = this.byvn.getSelectedIndex();
            if (!bl) {
                mnk2.setShaderName(this.byvx);
            } else {
                mnk2.setShaderName("shaderchannelpainting.xml");
            }
            this.bwdk.aaa(mnk2, null, null);
        }
    }

    public void edf(int n) {
        this.bmpx = n;
        dvg dvg2 = (dvg)dvm.jtu().get(this.bmpx);
        this.byvo.setText(String.valueOf(dvg2.zos));
        this.byvc.setText(dvg2.DisplayName);
        this.byvq.setText(dvg2.Description);
        this.tse();
        this.tsr();
    }
}

