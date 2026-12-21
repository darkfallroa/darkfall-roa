// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.FocusEvent;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.LayoutStyle;
import javax.swing.SpinnerDateModel;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAIWeatherConditions;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAIWindConditions;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFGUID;

public class jak
extends dqj {
    private static final jtz jsP = new jtz(hip.igT + "xml-files/object/spawnpoint/");
    private JCheckBox jsQ;
    private JCheckBox jsR;
    private SFGUID jsS;
    private eal jsT;
    private JFormattedTextField jsU;
    private JFormattedTextField jsV;
    private JFormattedTextField jsW;
    private JFormattedTextField jsX;
    private JFormattedTextField jsY;
    private JFormattedTextField jsZ;
    private final Map fbw = kvs.cgz();
    private JCheckBox jta;
    private JTextField jtb;
    private JCheckBox jtc;
    private final auy jtd = new auy();
    private JCheckBox jte;
    private JFormattedTextField jtf;
    private JSpinner jtg;
    private JPanel jth;
    private cwp jti;
    private JTextField jtj;
    private JComboBox jtk;
    private JComboBox jtl;
    private final jew jtm = new jew();
    JComboBox jtn;
    JButton gXh;
    JButton jto;
    JButton avr;
    JComboBox jtp;
    JFormattedTextField jtq;
    JTree jtr;
    JButton alM;
    JCheckBox jts;
    JTextField jtt;
    JComboBox jtu;
    JCheckBox jtv;

    public jak() {
        super(false);
        this.hf();
        this.bND();
        this.setClosable(true);
    }

    public jak(cwp cwp2) {
        super(false);
        this.jti = cwp2;
        this.hf();
        this.b((DefaultMutableTreeNode)this.jtr.getModel().getRoot());
        if (this.jti.akY() != null) {
            this.oY(this.jti.akY());
        } else {
            this.bND();
        }
        this.setClosable(true);
    }

    public void bNz() {
        this.bNC();
    }

    public void c(FocusEvent focusEvent) {
        this.bNC();
    }

    public void p(MouseEvent mouseEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode = this.bNB();
        if (defaultMutableTreeNode != null && mouseEvent.getClickCount() == 2) {
            this.a(defaultMutableTreeNode.toString(), -1, false);
        }
    }

    public void bNA() {
        this.bNE();
    }

    public void a(frh frh2) {
    }

    private void a(String string, int n2, boolean bl2) {
        if (!bl2 && this.fbw.containsKey(string.toLowerCase())) {
            return;
        }
        fjw fjw2 = new fjw(this);
        fjw.iL(true);
        fjw2.jf(string);
        int n3 = n2;
        float f2 = (float)n2 / 100.0f;
        if (n2 < 0) {
            if (this.jth.getComponentCount() == 0) {
                n3 = 100;
                f2 = 1.0f;
            } else {
                n3 = 0;
                f2 = 0.0f;
            }
        }
        fjw2.tD(n3);
        fjw2.gh(f2);
        this.jth.add(fjw2);
        if (this.jth.getComponentCount() == 1) {
            fjw2.setEnabled(false);
        } else if (!this.jth.getComponent(0).isEnabled()) {
            this.jth.getComponent(0).setEnabled(true);
        }
        fjw.iL(false);
        this.fbw.put(string.toLowerCase(), fjw2.aQx());
        this.pack();
    }

    private void aCy() {
        String string = "";
        this.jtj.setText("");
        this.jtq.setText("");
        this.jsX.setText("");
        this.jsY.setText("");
        this.jsZ.setText("");
        this.jsU.setText("");
        this.jsV.setText("");
        this.jsW.setText("");
        this.jtf.setText("");
        this.jta.setSelected(true);
        this.jsQ.setSelected(true);
        this.jsR.setSelected(true);
        this.jtc.setSelected(true);
        this.jts.setSelected(false);
        this.jtg.setEnabled(false);
        this.jte.setSelected(false);
        this.jtv.setSelected(false);
        this.jtk.setSelectedItem((Object)SFAISpawnpoint$SFAIWeatherConditions.SUNNY);
        this.jtk.setEnabled(false);
        this.jtn.setSelectedIndex(0);
        this.jtn.setEnabled(false);
        this.jtl.setSelectedItem((Object)SFAISpawnpoint$SFAIWindConditions.CALM);
        this.jtl.setEnabled(false);
        this.jth.removeAll();
        this.jth.revalidate();
        this.pack();
    }

    private boolean a(eal eal2) {
        int n2;
        float f2;
        if ("".equals(this.jtj.getText())) {
            this.pb("You must specify a name for this Spawnpoint.");
            return false;
        }
        if ("".equals(this.jtq.getText()) || Float.valueOf(this.jtq.getText()).floatValue() < 0.0f) {
            this.pb("You must specify a valid Radius value.");
            return false;
        }
        if (this.jsZ.getValue() == null) {
            this.pb("Indicate a minimum respawn delay");
            return false;
        }
        if (this.jsW.getValue() == null) {
            this.pb("Indicate a maximum respawn delay");
            return false;
        }
        float f3 = ((Number)this.jsZ.getValue()).floatValue();
        if (f3 > (f2 = ((Number)this.jsW.getValue()).floatValue())) {
            this.pb("Minimum respawn delay should be less than maximum!");
            return false;
        }
        if (this.jsY.getValue() == null) {
            this.pb("Indicate a minimum number of monster to spawn.");
            return false;
        }
        if (this.jsV.getValue() == null) {
            this.pb("Indicate a maximum number of monster to spawn.");
            return false;
        }
        int n3 = ((Number)this.jsY.getValue()).intValue();
        if (n3 > (n2 = ((Number)this.jsV.getValue()).intValue())) {
            this.pb("Minimum number of mobs should be less than maximum!");
            return false;
        }
        if (this.fbw.isEmpty()) {
            this.pb("You must add at least one Monster to this Spawnpoint.");
            return false;
        }
        if (!(this.jta.isSelected() || this.jsQ.isSelected() || this.jsR.isSelected() || this.jtc.isSelected())) {
            this.pb("Please select the in-game time(s) at which this spawnpoint is active!");
            return false;
        }
        int n4 = 0;
        String string = this.jtj.getText() + ".xml";
        for (int i2 = 0; i2 < jsP.list().length; ++i2) {
            if (!jsP.list()[i2].equalsIgnoreCase(string)) continue;
            n4 = JOptionPane.showConfirmDialog(this, "SFFile " + string + " exists. Overwrite?", "Overwrite file", 0);
            break;
        }
        if (n4 == 1) {
            return false;
        }
        try {
            eal2.fQ(this.jti.getGUID());
            if (eal2.ayM() == null) {
                eal2.fQ(this.jsS);
            }
            if ("".equalsIgnoreCase(eal2.ayH())) {
                eal2.hI(this.jtb.getText());
            }
            eal2.setName(this.jtj.getText());
            eal2.setObjectDescriptionFilename(eal2.getName());
            String string2 = "nm_" + this.jtj.getText();
            eal2.hI(string2);
            SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType = (SFAINavMeshGenerator$SFAINavMeshType)((Object)this.jtp.getSelectedItem());
            eal2.b(sFAINavMeshGenerator$SFAINavMeshType);
            float f4 = ((Number)this.jtq.getValue()).floatValue();
            eal2.setRadius(f4);
            this.jti.en(eal2.getRadius());
            this.jti.akZ();
            eal2.pI(n2);
            eal2.pH(n2);
            eal2.fr(f3);
            eal2.fq(f2);
            if (!"".equals(this.jtf.getText())) {
                eal2.an(((Number)this.jtf.getValue()).doubleValue());
            }
            eal2.k(this.fbw);
            if (this.jtv.isSelected()) {
                eal2.T(new Object[]{this.jtk.getSelectedItem(), this.jtn.getSelectedItem(), this.jtl.isEnabled() ? this.jtl.getSelectedItem() : null});
            }
            return this.jtm.c(eal2);
        }
        catch (Exception exception) {
            this.oZ("Error saving the file: " + exception.getMessage());
            exception.printStackTrace();
            return false;
        }
    }

    private void hf() {
        JTabbedPane jTabbedPane = new JTabbedPane();
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel();
        JLabel jLabel = new JLabel();
        this.jtj = new JTextField();
        JLabel jLabel2 = new JLabel();
        JLabel jLabel3 = new JLabel();
        this.jtq = new JFormattedTextField();
        JPanel jPanel3 = new JPanel();
        JLabel jLabel4 = new JLabel();
        this.jtb = new JTextField();
        JLabel jLabel5 = new JLabel();
        this.jtp = new JComboBox<SFAINavMeshGenerator$SFAINavMeshType>(SFAINavMeshGenerator$SFAINavMeshType.values());
        JSplitPane jSplitPane = new JSplitPane();
        JScrollPane jScrollPane = new JScrollPane();
        JScrollPane jScrollPane2 = new JScrollPane();
        this.jth = new JPanel();
        JPanel jPanel4 = new JPanel();
        JLabel jLabel6 = new JLabel();
        this.jsY = new JFormattedTextField();
        JLabel jLabel7 = new JLabel();
        this.jsV = new JFormattedTextField();
        JPanel jPanel5 = new JPanel();
        JLabel jLabel8 = new JLabel();
        this.jsZ = new JFormattedTextField();
        JLabel jLabel9 = new JLabel();
        this.jsW = new JFormattedTextField();
        JPanel jPanel6 = new JPanel();
        JLabel jLabel10 = new JLabel();
        this.jsX = new JFormattedTextField();
        JLabel jLabel11 = new JLabel();
        this.jsU = new JFormattedTextField();
        JPanel jPanel7 = new JPanel();
        JLabel jLabel12 = new JLabel();
        this.jtf = new JFormattedTextField();
        JLabel jLabel13 = new JLabel();
        this.jtt = new JTextField();
        this.jto = new JButton();
        JPanel jPanel8 = new JPanel();
        JPanel jPanel9 = new JPanel();
        JPanel jPanel10 = new JPanel();
        this.jta = new JCheckBox();
        this.jsR = new JCheckBox();
        this.jsQ = new JCheckBox();
        this.jtc = new JCheckBox();
        JPanel jPanel11 = new JPanel();
        this.jts = new JCheckBox();
        this.jtg = new JSpinner();
        JPanel jPanel12 = new JPanel();
        this.jte = new JCheckBox();
        JPanel jPanel13 = new JPanel();
        this.jtv = new JCheckBox();
        this.jtk = new JComboBox<SFAISpawnpoint$SFAIWeatherConditions>(SFAISpawnpoint$SFAIWeatherConditions.values());
        this.jtn = new JComboBox();
        this.jtl = new JComboBox<SFAISpawnpoint$SFAIWindConditions>(SFAISpawnpoint$SFAIWindConditions.values());
        this.alM = new JButton();
        this.avr = new JButton();
        this.gXh = new JButton();
        this.jtu = new JComboBox();
        mx mx2 = new mx(this);
        this.setDefaultCloseOperation(2);
        this.setTitle("Spawnpoint Creator Tool - God Edition");
        jPanel2.setBorder(BorderFactory.createTitledBorder("Spawnpoint"));
        jLabel.setText("Name");
        jLabel.setFocusable(false);
        this.jtj.setHorizontalAlignment(4);
        this.jtj.setText("");
        this.jtu.addActionListener(mx2);
        jLabel2.setText("Type");
        jLabel2.setFocusable(false);
        jLabel3.setText("Radius");
        jLabel3.setFocusable(false);
        this.jtq.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jtq.setHorizontalAlignment(4);
        this.jtq.setText("");
        this.jtq.setToolTipText("Radius in meters.");
        this.jtq.addFocusListener(mx2);
        this.jtq.setFocusLostBehavior(3);
        GroupLayout groupLayout = new GroupLayout(jPanel2);
        jPanel2.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel3).addComponent(jLabel2).addComponent(jLabel, -1, 39, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jtj, GroupLayout.Alignment.TRAILING, -1, 149, Short.MAX_VALUE).addComponent(this.jtu, 0, 149, Short.MAX_VALUE).addComponent(this.jtq, -2, 47, -2)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel).addComponent(this.jtj, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(this.jtu, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel3).addComponent(this.jtq, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel3.setBorder(BorderFactory.createTitledBorder("Nav Mesh"));
        jLabel4.setText("Name");
        jLabel4.setFocusable(false);
        this.jtb.setText("");
        this.jtb.setEnabled(false);
        this.jtb.setFocusable(false);
        this.jtp.addActionListener(mx2);
        jLabel5.setText("Type");
        jLabel5.setFocusable(false);
        GroupLayout groupLayout2 = new GroupLayout(jPanel3);
        jPanel3.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jLabel5, -1, -1, Short.MAX_VALUE).addComponent(jLabel4, -1, 38, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.jtp, 0, 150, Short.MAX_VALUE).addComponent(this.jtb, -1, 150, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel4).addComponent(this.jtb, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jtp, -2, -1, -2).addComponent(jLabel5)).addContainerGap(-1, Short.MAX_VALUE)));
        jSplitPane.setDividerLocation(200);
        jSplitPane.setFocusable(false);
        this.jtr = new JTree(new DefaultMutableTreeNode("Monsters"));
        this.jtr.setFocusable(false);
        jScrollPane.setViewportView(this.jtr);
        this.jtr.getSelectionModel().setSelectionMode(1);
        this.jtr.addMouseListener(mx2);
        jSplitPane.setLeftComponent(jScrollPane);
        this.jth.setLayout(new BoxLayout(this.jth, 3));
        jScrollPane2.setViewportView(this.jth);
        jSplitPane.setRightComponent(jScrollPane2);
        jPanel4.setBorder(BorderFactory.createTitledBorder("No. of Monsters"));
        jLabel6.setText("Min");
        this.jsY.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jsY.setHorizontalAlignment(11);
        jLabel7.setText("Max");
        this.jsV.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jsV.setHorizontalAlignment(11);
        GroupLayout groupLayout3 = new GroupLayout(jPanel4);
        jPanel4.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel6).addComponent(jLabel7)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jsV, -1, 50, Short.MAX_VALUE).addComponent(this.jsY, -1, 50, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel6).addComponent(this.jsY, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel7).addComponent(this.jsV, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel5.setBorder(BorderFactory.createTitledBorder("Respawn Delay"));
        jLabel8.setText("Min");
        this.jsZ.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jsZ.setHorizontalAlignment(11);
        jLabel9.setText("Max");
        this.jsW.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jsW.setHorizontalAlignment(11);
        GroupLayout groupLayout4 = new GroupLayout(jPanel5);
        jPanel5.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout4.createSequentialGroup().addComponent(jLabel8).addGap(8, 8, 8)).addGroup(groupLayout4.createSequentialGroup().addComponent(jLabel9).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED))).addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jsZ, -1, 48, Short.MAX_VALUE).addComponent(this.jsW, -1, 48, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel8).addComponent(this.jsZ, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jsW, -2, -1, -2).addComponent(jLabel9)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel6.setBorder(BorderFactory.createTitledBorder("Global Delay"));
        jLabel10.setText("Min");
        this.jsX.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jsX.setHorizontalAlignment(11);
        jLabel11.setText("Max");
        this.jsU.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jsU.setHorizontalAlignment(11);
        GroupLayout groupLayout5 = new GroupLayout(jPanel6);
        jPanel6.setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addContainerGap().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel10).addComponent(jLabel11)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jsX, -1, 50, Short.MAX_VALUE).addComponent(this.jsU, -1, 50, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel10).addComponent(this.jsX, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel11).addComponent(this.jsU, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel7.setBorder(BorderFactory.createTitledBorder("Revenge Memory"));
        jLabel12.setText("Days");
        this.jtf.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.jtf.setHorizontalAlignment(11);
        GroupLayout groupLayout6 = new GroupLayout(jPanel7);
        jPanel7.setLayout(groupLayout6);
        groupLayout6.setHorizontalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addGap(10, 10, 10).addComponent(jLabel12).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jtf, -1, 48, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel12).addComponent(this.jtf, -2, -1, -2)).addContainerGap(37, Short.MAX_VALUE)));
        jLabel13.setText("Search");
        jLabel13.setFocusable(false);
        this.jtt.setText("");
        this.jtt.setHorizontalAlignment(11);
        this.jtt.addActionListener(mx2);
        this.jto.setText("GO");
        this.jto.setFocusPainted(false);
        this.jto.setFocusable(false);
        this.jto.addActionListener(mx2);
        GroupLayout groupLayout7 = new GroupLayout(jPanel);
        jPanel.setLayout(groupLayout7);
        groupLayout7.setHorizontalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout7.createSequentialGroup().addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(jPanel4, -2, -1, -2).addComponent(jPanel6, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel7, -2, -1, -2).addComponent(jPanel5, -2, -1, -2))).addComponent(jPanel3, -1, -1, Short.MAX_VALUE).addComponent(jPanel2, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout7.createSequentialGroup().addComponent(jLabel13).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jtt, -2, 96, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jto, -2, 47, -2)).addComponent(jSplitPane, -1, 641, Short.MAX_VALUE)).addContainerGap()));
        groupLayout7.setVerticalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addGap(8, 8, 8).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jto).addComponent(this.jtt, -2, -1, -2).addComponent(jLabel13)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jSplitPane, -1, 366, Short.MAX_VALUE)).addGroup(groupLayout7.createSequentialGroup().addComponent(jPanel2, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel3, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jPanel4, -1, -1, Short.MAX_VALUE).addComponent(jPanel5, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jPanel6, -1, -1, Short.MAX_VALUE).addComponent(jPanel7, -1, -1, Short.MAX_VALUE)))).addContainerGap(-1, Short.MAX_VALUE)));
        jTabbedPane.addTab("General", jPanel);
        jPanel9.setBorder(BorderFactory.createTitledBorder("Time Driven"));
        jPanel10.setBorder(BorderFactory.createTitledBorder("Active Day Periods"));
        this.jta.setText("Morning");
        this.jsR.setText("Evening");
        this.jsQ.setText("Day");
        this.jtc.setText("Night");
        GroupLayout groupLayout8 = new GroupLayout(jPanel10);
        jPanel10.setLayout(groupLayout8);
        groupLayout8.setHorizontalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jsQ).addComponent(this.jta)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jsR).addComponent(this.jtc)).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout8.setVerticalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jta).addComponent(this.jsR)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jsQ).addComponent(this.jtc)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel11.setBorder(BorderFactory.createTitledBorder("Scheduled Event"));
        this.jts.setText("");
        this.jts.addActionListener(mx2);
        this.jtg.setModel(new SpinnerDateModel(new Date(), null, null, 12));
        GroupLayout groupLayout9 = new GroupLayout(jPanel11);
        jPanel11.setLayout(groupLayout9);
        groupLayout9.setHorizontalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addComponent(this.jts).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jtg, -2, -1, -2).addContainerGap(23, Short.MAX_VALUE)));
        groupLayout9.setVerticalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jts).addComponent(this.jtg, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout10 = new GroupLayout(jPanel9);
        jPanel9.setLayout(groupLayout10);
        groupLayout10.setHorizontalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addContainerGap().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel10, -2, -1, -2).addComponent(jPanel11, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout10.setVerticalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addComponent(jPanel10, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel11, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel12.setBorder(BorderFactory.createTitledBorder("Quest Driven"));
        this.jte.setText("Quest Activated");
        this.jte.setEnabled(false);
        GroupLayout groupLayout11 = new GroupLayout(jPanel12);
        jPanel12.setLayout(groupLayout11);
        groupLayout11.setHorizontalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addContainerGap().addComponent(this.jte).addContainerGap(18, Short.MAX_VALUE)));
        groupLayout11.setVerticalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addComponent(this.jte).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel13.setBorder(BorderFactory.createTitledBorder("Weather Driven"));
        this.jtv.setText("");
        this.jtv.addActionListener(mx2);
        this.jtn.setModel(new DefaultComboBoxModel<String>(new String[]{"", "And", "Or", "Not"}));
        this.jtn.addActionListener(mx2);
        GroupLayout groupLayout12 = new GroupLayout(jPanel13);
        jPanel13.setLayout(groupLayout12);
        groupLayout12.setHorizontalGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout12.createSequentialGroup().addGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout12.createSequentialGroup().addContainerGap().addComponent(this.jtv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jtk, 0, 88, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout12.createSequentialGroup().addGap(29, 29, 29).addComponent(this.jtn, 0, 88, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout12.createSequentialGroup().addGap(29, 29, 29).addComponent(this.jtl, 0, 88, Short.MAX_VALUE))).addContainerGap()));
        groupLayout12.setVerticalGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout12.createSequentialGroup().addContainerGap().addGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.jtk, -2, -1, -2).addComponent(this.jtv)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jtn, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jtl, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout13 = new GroupLayout(jPanel8);
        jPanel8.setLayout(groupLayout13);
        groupLayout13.setHorizontalGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout13.createSequentialGroup().addContainerGap().addComponent(jPanel9, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jPanel13, -1, -1, Short.MAX_VALUE).addComponent(jPanel12, -1, -1, Short.MAX_VALUE)).addContainerGap(542, Short.MAX_VALUE)));
        groupLayout13.setVerticalGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout13.createSequentialGroup().addContainerGap().addGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout13.createSequentialGroup().addComponent(jPanel12, -2, -1, -2).addGap(13, 13, 13).addComponent(jPanel13, -2, -1, -2)).addComponent(jPanel9, -2, -1, -2)).addGap(259, 259, 259)));
        jTabbedPane.addTab("Extra", jPanel8);
        this.alM.setText("Save");
        this.alM.addActionListener(mx2);
        this.avr.setText("Load");
        this.avr.addActionListener(mx2);
        this.gXh.setText("Clear");
        this.gXh.addActionListener(mx2);
        GroupLayout groupLayout14 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout14);
        groupLayout14.setHorizontalGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout14.createSequentialGroup().addContainerGap().addGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jTabbedPane, -1, 896, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.TRAILING, groupLayout14.createSequentialGroup().addComponent(this.alM).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.avr).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.gXh))).addContainerGap()));
        groupLayout14.setVerticalGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout14.createSequentialGroup().addContainerGap().addComponent(jTabbedPane, -2, 451, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.gXh).addComponent(this.avr).addComponent(this.alM)).addContainerGap(-1, Short.MAX_VALUE)));
        this.setResizable(false);
        this.pack();
    }

    private DefaultMutableTreeNode bNB() {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.jtr.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.jtr.getLastSelectedPathComponent()).isLeaf()) {
            return defaultMutableTreeNode;
        }
        return null;
    }

    private void bNC() {
        SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType = (SFAINavMeshGenerator$SFAINavMeshType)((Object)this.jtp.getSelectedItem());
        try {
            this.jtq.commitEdit();
        }
        catch (ParseException parseException) {
            this.jtq.setText(this.jtq.getValue().toString());
        }
        Number number = (Number)this.jtq.getValue();
        float f2 = number.floatValue();
        float f3 = hpf.c(sFAINavMeshGenerator$SFAINavMeshType);
        assert (f3 >= 0.0f);
        f2 = f2 > f3 ? f3 : (f2 < 0.0f ? 0.0f : f2);
        float f4 = f3 * 0.66f;
        float f5 = 250.0f / (f3 - f4);
        float f6 = (f2 - f4) * f5;
        int n2 = (int)(250.0f - (f6 > 0.0f ? f6 : f6 * -1.0f));
        this.jtq.setForeground(new Color(f6 > 0.0f ? (int)f6 : 0, n2 > 0 ? (n2 > 250 ? 250 : n2) : 0, 0));
        this.jtq.setText("" + f2);
    }

    private void bND() {
        this.jtq.setValue(Float.valueOf(100.0f));
        this.jtp.setSelectedItem((Object)SFAINavMeshGenerator$SFAINavMeshType.BIG);
        this.jsY.setValue(4);
        this.jsV.setValue(4);
        this.jsZ.setValue(Float.valueOf(2.0f));
        this.jsW.setValue(Float.valueOf(5.0f));
        this.jtf.setValue(Float.valueOf(1.0f));
        this.jta.setSelected(true);
        this.jsQ.setSelected(true);
        this.jsR.setSelected(true);
        this.jtc.setSelected(true);
        this.jtv.setSelected(false);
        this.jtk.setEnabled(false);
        this.jtn.setEnabled(false);
        this.jtl.setEnabled(false);
        this.jts.setSelected(false);
        this.jtg.setEnabled(false);
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode) {
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.pi(lft.kYd);
        this.c(defaultMutableTreeNode, dux2, fcv2);
    }

    private void oY(String string) {
        this.jsT = this.jtd.cN(string);
        if (this.jsT == null) {
            this.oZ("Cannot open " + string);
            return;
        }
        this.aCy();
        this.jsS = this.jsT.ayM();
        this.jtj.setText(this.jsT.getName());
        this.jtq.setValue(Float.valueOf(this.jsT.getRadius()));
        this.jtb.setText(this.jsT.ayH());
        this.jtp.setSelectedItem((Object)this.jsT.ayI());
        this.b(this.jsT);
        this.jsZ.setValue(Float.valueOf(this.jsT.ayD()));
        this.jsW.setValue(Float.valueOf(this.jsT.ayC()));
        double d2 = this.jsT.ayL();
        this.jtf.setValue(d2 == 0.0 ? 0.1 : d2);
        for (String string2 : this.jsT.ayG().keySet()) {
            int n2 = (Integer)this.jsT.ayG().get(string2);
            this.a(string2, n2, true);
        }
    }

    private void c(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            DefaultMutableTreeNode defaultMutableTreeNode2;
            if (dux2.d(fcv3) == null) {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
            } else {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.c(defaultMutableTreeNode2, dux2, fcv3);
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void oZ(String string) {
        JOptionPane.showMessageDialog(this, string, "ERROR", 0);
    }

    private void pa(String string) {
        JOptionPane.showMessageDialog(this, string, "Info", 1);
    }

    private void pb(String string) {
        JOptionPane.showMessageDialog(this, string, "Missing or Invalid value", 2);
    }

    private void b(eal eal2) {
        this.jsX.setEnabled(false);
        this.jsU.setEnabled(false);
        if (eal2 != null) {
            int n2 = eal2.ayE();
            this.jsY.setValue(n2);
            this.jsV.setValue(n2);
        }
    }

    private void bNE() {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(((DefaultTreeModel)this.jtr.getModel()).getRoot());
        Enumeration enumeration = ((DefaultMutableTreeNode)defaultMutableTreeNode.getUserObject()).depthFirstEnumeration();
        String string = this.jtt.getText();
        while (enumeration.hasMoreElements()) {
            DefaultMutableTreeNode defaultMutableTreeNode2 = (DefaultMutableTreeNode)enumeration.nextElement();
            if (!((String)defaultMutableTreeNode2.getUserObject()).toLowerCase().contains(string.toLowerCase())) continue;
            Object[] objectArray = ((DefaultTreeModel)this.jtr.getModel()).getPathToRoot(defaultMutableTreeNode2);
            TreePath treePath = new TreePath(objectArray);
            this.jtr.scrollPathToVisible(treePath);
            return;
        }
        this.pa("Cannot find: " + string);
    }

    void bNF() {
        this.jtl.setEnabled(this.jtn.getSelectedItem() != "");
    }

    void a(fjw fjw2, boolean bl2) {
        fjw[] fjwArray;
        int n2;
        int n3;
        block19: {
            int n4;
            ArrayList arrayList;
            int n5;
            block18: {
                n5 = (int)(fjw2.aQv() * 100.0f);
                n3 = fjw2.aQx();
                n2 = n3 - n5;
                if (bl2) {
                    n2 *= -1;
                }
                if (n2 % 5 != 0) {
                    return;
                }
                Component[] componentArray = this.jth.getComponents();
                fjwArray = new fjw[componentArray.length];
                for (int i2 = 0; i2 < componentArray.length; ++i2) {
                    fjw fjw3;
                    if (!(componentArray[i2] instanceof fjw)) continue;
                    fjwArray[i2] = fjw3 = (fjw)componentArray[i2];
                }
                if (fjwArray.length == 1) {
                    fjw2.tD(100);
                    fjw2.gh(1.0f);
                    return;
                }
                arrayList = kvs.cgy();
                n4 = 0;
                for (fjw fjw4 : fjwArray) {
                    if (fjw4.equals(fjw2) || fjw4.aQy()) continue;
                    if (n2 > 0) {
                        if (fjw4.aQx() - 1 < 0) continue;
                        n4 += fjw4.aQx();
                    } else {
                        if (fjw4.aQx() + 1 > 100) continue;
                        n4 += 100 - fjw4.aQx();
                    }
                    arrayList.add(fjw4);
                }
                if (arrayList.size() > 0) break block18;
                fjw2.tD(n5);
                break block19;
            }
            if (n4 < Math.abs(n2)) {
                n2 = (int)((float)n4 * Math.signum(n2));
                fjw2.tD(n2 + n5);
            }
            int n6 = Math.abs(n2);
            int n7 = 0;
            while (n6 > 0) {
                block21: {
                    block22: {
                        int n8;
                        fjw fjw5;
                        block20: {
                            if (n7 >= arrayList.size()) {
                                n7 = 0;
                            }
                            fjw5 = (fjw)arrayList.get(n7);
                            n8 = fjw5.aQx();
                            if (n2 <= 0) break block20;
                            if (n8 - 5 < 0) break block21;
                            fjw5.tD(n8 - 5);
                            break block22;
                        }
                        if (n8 + 5 > 100) break block21;
                        fjw5.tD(n8 + 5);
                    }
                    n6 -= 5;
                }
                ++n7;
            }
        }
        for (fjw fjw6 : fjwArray) {
            int n9;
            if (fjw6.equals(fjw2)) {
                if (bl2) {
                    n9 = n3 + n2;
                    n9 = n9 < 0 ? 0 : (n9 > 100 ? 100 : n9);
                    fjw6.tD(n9);
                } else {
                    n9 = fjw6.aQx();
                }
                fjw6.gh(n9);
            } else {
                n9 = fjw6.aQx();
                fjw6.gh(n9);
            }
            this.fbw.put(fjw6.aQw().toLowerCase(), new Integer(n9));
        }
    }

    void cE(ActionEvent actionEvent) {
        this.aCy();
    }

    void bNG() {
        this.bNE();
    }

    void bNH() {
        krn krn2 = null;
        try {
            krn2 = new krn(jsP);
            fez fez2 = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter(fez2);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            krn2.showOpenDialog(this);
            jtz jtz2 = krn2.lR();
            if (jtz2 == null) {
                this.oZ("Select a file before hitting OK!");
            } else {
                String string = jtz2.getName();
                if (string.lastIndexOf(".xml") < 0) {
                    this.oY((string + ".xml").intern());
                } else if (!jtz2.exists()) {
                    this.oZ("File " + string + " does not exist!");
                } else {
                    this.oY(string);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            dkh.c(5, "SFSpawnPointDialog", "loadSpawnPointFile() Exception");
        }
    }

    void a(fjw fjw2) {
        fjw.iL(true);
        fjw2.tD(0);
        this.a(fjw2, false);
        fjw.iL(false);
        this.jth.remove(fjw2);
        if (this.jth.getComponentCount() == 1) {
            this.jth.getComponent(0).setEnabled(false);
        }
        this.fbw.remove(fjw2.aQw().toLowerCase());
        this.jth.revalidate();
        this.pack();
    }

    void bNI() {
        if (this.jsS != null || this.jti.getGUID() != null) {
            boolean bl2 = false;
            eal eal2 = new eal();
            bl2 = this.a(eal2);
            if (bl2) {
                this.pa("Spawnpoint saved as: " + this.jtj.getText() + ".xml");
                this.jti.gf(this.jtj.getText() + ".xml");
            }
        } else {
            this.oZ("This Spawnpoint does not have a GUID.\nReason could be:\n1) You are trying to save a new Spawnpoint not registered with any objectspace.\n\nSolution:\nDefine a new Spawnpoint within an objectspace. (Normal Worldbuilder procedure).");
        }
    }

    void cF(ActionEvent actionEvent) {
        this.jtg.setEnabled(this.jts.isSelected());
    }

    void bNJ() {
        this.jsX.setEnabled(false);
        this.jsU.setEnabled(false);
    }

    void bNK() {
        this.jtk.setEnabled(this.jtv.isSelected());
        this.jtn.setEnabled(this.jtv.isSelected());
        this.jtl.setEnabled(this.jtn.isEnabled() && this.jtn.getSelectedItem() != "");
    }
}

