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
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAIWeatherConditions;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAIWindConditions;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class pmr
extends nzd {
    private static final lqo carc = new lqo(SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/");
    private JCheckBox card;
    private JCheckBox care;
    private SFGUID carf;
    private SFAISpawnpoint carg;
    private JFormattedTextField carh;
    private JFormattedTextField cari;
    private JFormattedTextField carj;
    private JFormattedTextField cark;
    private JFormattedTextField carl;
    private JFormattedTextField carm;
    private final Map carn = ner.rzk();
    private JCheckBox caro;
    private JTextField carp;
    private JCheckBox carq;
    private final luy carr = new luy();
    private JCheckBox cars;
    private JFormattedTextField cart;
    private JSpinner caru;
    private JPanel carv;
    private dwv carw;
    private JTextField carx;
    private JComboBox cary;
    private JComboBox carz;
    private final lwf casa = new lwf();
    JComboBox casb;
    JButton bxif;
    JButton caql;
    JButton bwcv;
    JComboBox casc;
    JFormattedTextField casd;
    JTree casf;
    JButton bxfs;
    JCheckBox casg;
    JTextField bysc;
    JComboBox cash;
    JCheckBox casi;

    public pmr() {
        super(false);
        this.cpz();
        this.uaq();
        this.setClosable(true);
    }

    public pmr(dwv dwv2) {
        super(false);
        this.carw = dwv2;
        this.cpz();
        this.aaa((DefaultMutableTreeNode)this.casf.getModel().getRoot());
        if (this.carw.jzk() != null) {
            this.bxj(this.carw.jzk());
        } else {
            this.uaq();
        }
        this.setClosable(true);
    }

    public void uam() {
        this.uap();
    }

    public void aac(FocusEvent focusEvent) {
        this.uap();
    }

    public void aau(MouseEvent mouseEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode = this.uao();
        if (defaultMutableTreeNode != null && mouseEvent.getClickCount() == 2) {
            this.aab(defaultMutableTreeNode.toString(), -1, false);
        }
    }

    public void uan() {
        this.uah();
    }

    public void aaa(nvt nvt2) {
    }

    private void aab(String string, int n, boolean bl) {
        if (!bl && this.carn.containsKey(string.toLowerCase())) {
            return;
        }
        pmp pmp2 = new pmp(this);
        pmp.bsc(true);
        pmp2.bxi(string);
        int n2 = n;
        float f = (float)n / 100.0f;
        if (n < 0) {
            if (this.carv.getComponentCount() == 0) {
                n2 = 100;
                f = 1.0f;
            } else {
                n2 = 0;
                f = 0.0f;
            }
        }
        pmp2.edr(n2);
        pmp2.bal(f);
        this.carv.add(pmp2);
        if (this.carv.getComponentCount() == 1) {
            pmp2.setEnabled(false);
        } else if (!this.carv.getComponent(0).isEnabled()) {
            this.carv.getComponent(0).setEnabled(true);
        }
        pmp.bsc(false);
        this.carn.put(string.toLowerCase(), pmp2.uak());
        this.pack();
    }

    private void tpf() {
        String string = "";
        this.carx.setText("");
        this.casd.setText("");
        this.cark.setText("");
        this.carl.setText("");
        this.carm.setText("");
        this.carh.setText("");
        this.cari.setText("");
        this.carj.setText("");
        this.cart.setText("");
        this.caro.setSelected(true);
        this.card.setSelected(true);
        this.care.setSelected(true);
        this.carq.setSelected(true);
        this.casg.setSelected(false);
        this.caru.setEnabled(false);
        this.cars.setSelected(false);
        this.casi.setSelected(false);
        this.cary.setSelectedItem((Object)SFAISpawnpoint$SFAIWeatherConditions.SUNNY);
        this.cary.setEnabled(false);
        this.casb.setSelectedIndex(0);
        this.casb.setEnabled(false);
        this.carz.setSelectedItem((Object)SFAISpawnpoint$SFAIWindConditions.CALM);
        this.carz.setEnabled(false);
        this.carv.removeAll();
        this.carv.revalidate();
        this.pack();
    }

    private boolean aab(SFAISpawnpoint sFAISpawnpoint) {
        int n;
        float f;
        if ("".equals(this.carx.getText())) {
            this.bxm("You must specify a name for this Spawnpoint.");
            return false;
        }
        if ("".equals(this.casd.getText()) || Float.valueOf(this.casd.getText()).floatValue() < 0.0f) {
            this.bxm("You must specify a valid Radius value.");
            return false;
        }
        if (this.carm.getValue() == null) {
            this.bxm("Indicate a minimum respawn delay");
            return false;
        }
        if (this.carj.getValue() == null) {
            this.bxm("Indicate a maximum respawn delay");
            return false;
        }
        float f2 = ((Number)this.carm.getValue()).floatValue();
        if (f2 > (f = ((Number)this.carj.getValue()).floatValue())) {
            this.bxm("Minimum respawn delay should be less than maximum!");
            return false;
        }
        if (this.carl.getValue() == null) {
            this.bxm("Indicate a minimum number of monster to spawn.");
            return false;
        }
        if (this.cari.getValue() == null) {
            this.bxm("Indicate a maximum number of monster to spawn.");
            return false;
        }
        int n2 = ((Number)this.carl.getValue()).intValue();
        if (n2 > (n = ((Number)this.cari.getValue()).intValue())) {
            this.bxm("Minimum number of mobs should be less than maximum!");
            return false;
        }
        if (this.carn.isEmpty()) {
            this.bxm("You must add at least one Monster to this Spawnpoint.");
            return false;
        }
        if (!(this.caro.isSelected() || this.card.isSelected() || this.care.isSelected() || this.carq.isSelected())) {
            this.bxm("Please select the in-game time(s) at which this spawnpoint is active!");
            return false;
        }
        int n3 = 0;
        String string = this.carx.getText() + ".xml";
        for (int i = 0; i < carc.list().length; ++i) {
            if (!carc.list()[i].equalsIgnoreCase(string)) continue;
            n3 = JOptionPane.showConfirmDialog(this, "SFFile " + string + " exists. Overwrite?", "Overwrite file", 0);
            break;
        }
        if (n3 == 1) {
            return false;
        }
        try {
            sFAISpawnpoint.ajs(this.carw.getGUID());
            if (sFAISpawnpoint.dil() == null) {
                sFAISpawnpoint.ajs(this.carf);
            }
            if ("".equalsIgnoreCase(sFAISpawnpoint.dib())) {
                sFAISpawnpoint.ahj(this.carp.getText());
            }
            sFAISpawnpoint.ahi(this.carx.getText());
            sFAISpawnpoint.setObjectDescriptionFilename(sFAISpawnpoint.getName());
            String string2 = "nm_" + this.carx.getText();
            sFAISpawnpoint.ahj(string2);
            SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType = (SFAINavMeshGenerator$SFAINavMeshType)((Object)this.casc.getSelectedItem());
            sFAISpawnpoint.aaa(sFAINavMeshGenerator$SFAINavMeshType);
            float f3 = ((Number)this.casd.getValue()).floatValue();
            sFAISpawnpoint.aev(f3);
            this.carw.arg(sFAISpawnpoint.dij());
            this.carw.jym();
            sFAISpawnpoint.ary(n);
            sFAISpawnpoint.arx(n);
            sFAISpawnpoint.aet(f2);
            sFAISpawnpoint.aes(f);
            if (!"".equals(this.cart.getText())) {
                sFAISpawnpoint.acb(((Number)this.cart.getValue()).doubleValue());
            }
            sFAISpawnpoint.aaj(this.carn);
            if (this.carg != null) {
                sFAISpawnpoint.bwa(this.carg.wou());
            }
            if (this.casi.isSelected()) {
                sFAISpawnpoint.aab(new Object[]{this.cary.getSelectedItem(), this.casb.getSelectedItem(), this.carz.isEnabled() ? this.carz.getSelectedItem() : null});
            }
            return this.casa.aaa(sFAISpawnpoint);
        }
        catch (Exception exception) {
            this.bxk("Error saving the file: " + exception.getMessage());
            exception.printStackTrace();
            return false;
        }
    }

    private void cpz() {
        JTabbedPane jTabbedPane = new JTabbedPane();
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel();
        JLabel jLabel = new JLabel();
        this.carx = new JTextField();
        JLabel jLabel2 = new JLabel();
        JLabel jLabel3 = new JLabel();
        this.casd = new JFormattedTextField();
        JPanel jPanel3 = new JPanel();
        JLabel jLabel4 = new JLabel();
        this.carp = new JTextField();
        JLabel jLabel5 = new JLabel();
        this.casc = new JComboBox<SFAINavMeshGenerator$SFAINavMeshType>(SFAINavMeshGenerator$SFAINavMeshType.values());
        JSplitPane jSplitPane = new JSplitPane();
        JScrollPane jScrollPane = new JScrollPane();
        JScrollPane jScrollPane2 = new JScrollPane();
        this.carv = new JPanel();
        JPanel jPanel4 = new JPanel();
        JLabel jLabel6 = new JLabel();
        this.carl = new JFormattedTextField();
        JLabel jLabel7 = new JLabel();
        this.cari = new JFormattedTextField();
        JPanel jPanel5 = new JPanel();
        JLabel jLabel8 = new JLabel();
        this.carm = new JFormattedTextField();
        JLabel jLabel9 = new JLabel();
        this.carj = new JFormattedTextField();
        JPanel jPanel6 = new JPanel();
        JLabel jLabel10 = new JLabel();
        this.cark = new JFormattedTextField();
        JLabel jLabel11 = new JLabel();
        this.carh = new JFormattedTextField();
        JPanel jPanel7 = new JPanel();
        JLabel jLabel12 = new JLabel();
        this.cart = new JFormattedTextField();
        JLabel jLabel13 = new JLabel();
        this.bysc = new JTextField();
        this.caql = new JButton();
        JPanel jPanel8 = new JPanel();
        JPanel jPanel9 = new JPanel();
        JPanel jPanel10 = new JPanel();
        this.caro = new JCheckBox();
        this.care = new JCheckBox();
        this.card = new JCheckBox();
        this.carq = new JCheckBox();
        JPanel jPanel11 = new JPanel();
        this.casg = new JCheckBox();
        this.caru = new JSpinner();
        JPanel jPanel12 = new JPanel();
        this.cars = new JCheckBox();
        JPanel jPanel13 = new JPanel();
        this.casi = new JCheckBox();
        this.cary = new JComboBox<SFAISpawnpoint$SFAIWeatherConditions>(SFAISpawnpoint$SFAIWeatherConditions.values());
        this.casb = new JComboBox();
        this.carz = new JComboBox<SFAISpawnpoint$SFAIWindConditions>(SFAISpawnpoint$SFAIWindConditions.values());
        this.bxfs = new JButton();
        this.bwcv = new JButton();
        this.bxif = new JButton();
        this.cash = new JComboBox();
        pms pms2 = new pms(this);
        this.setDefaultCloseOperation(2);
        this.setTitle("Spawnpoint Creator Tool - God Edition");
        jPanel2.setBorder(BorderFactory.createTitledBorder("Spawnpoint"));
        jLabel.setText("Name");
        jLabel.setFocusable(false);
        this.carx.setHorizontalAlignment(4);
        this.carx.setText("");
        this.cash.addActionListener(pms2);
        jLabel2.setText("Type");
        jLabel2.setFocusable(false);
        jLabel3.setText("Radius");
        jLabel3.setFocusable(false);
        this.casd.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.casd.setHorizontalAlignment(4);
        this.casd.setText("");
        this.casd.setToolTipText("Radius in meters.");
        this.casd.addFocusListener(pms2);
        this.casd.setFocusLostBehavior(3);
        GroupLayout groupLayout = new GroupLayout(jPanel2);
        jPanel2.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel3).addComponent(jLabel2).addComponent(jLabel, -1, 39, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.carx, GroupLayout.Alignment.TRAILING, -1, 149, Short.MAX_VALUE).addComponent(this.cash, 0, 149, Short.MAX_VALUE).addComponent(this.casd, -2, 47, -2)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel).addComponent(this.carx, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(this.cash, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel3).addComponent(this.casd, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel3.setBorder(BorderFactory.createTitledBorder("Nav Mesh"));
        jLabel4.setText("Name");
        jLabel4.setFocusable(false);
        this.carp.setText("");
        this.carp.setEnabled(false);
        this.carp.setFocusable(false);
        this.casc.addActionListener(pms2);
        jLabel5.setText("Type");
        jLabel5.setFocusable(false);
        GroupLayout groupLayout2 = new GroupLayout(jPanel3);
        jPanel3.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jLabel5, -1, -1, Short.MAX_VALUE).addComponent(jLabel4, -1, 38, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.casc, 0, 150, Short.MAX_VALUE).addComponent(this.carp, -1, 150, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel4).addComponent(this.carp, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.casc, -2, -1, -2).addComponent(jLabel5)).addContainerGap(-1, Short.MAX_VALUE)));
        jSplitPane.setDividerLocation(200);
        jSplitPane.setFocusable(false);
        this.casf = new JTree(new DefaultMutableTreeNode("Monsters"));
        this.casf.setFocusable(false);
        jScrollPane.setViewportView(this.casf);
        this.casf.getSelectionModel().setSelectionMode(1);
        this.casf.addMouseListener(pms2);
        jSplitPane.setLeftComponent(jScrollPane);
        this.carv.setLayout(new BoxLayout(this.carv, 3));
        jScrollPane2.setViewportView(this.carv);
        jSplitPane.setRightComponent(jScrollPane2);
        jPanel4.setBorder(BorderFactory.createTitledBorder("No. of Monsters"));
        jLabel6.setText("Min");
        this.carl.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.carl.setHorizontalAlignment(11);
        jLabel7.setText("Max");
        this.cari.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.cari.setHorizontalAlignment(11);
        GroupLayout groupLayout3 = new GroupLayout(jPanel4);
        jPanel4.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel6).addComponent(jLabel7)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cari, -1, 50, Short.MAX_VALUE).addComponent(this.carl, -1, 50, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel6).addComponent(this.carl, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel7).addComponent(this.cari, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel5.setBorder(BorderFactory.createTitledBorder("Respawn Delay"));
        jLabel8.setText("Min");
        this.carm.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.carm.setHorizontalAlignment(11);
        jLabel9.setText("Max");
        this.carj.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.carj.setHorizontalAlignment(11);
        GroupLayout groupLayout4 = new GroupLayout(jPanel5);
        jPanel5.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout4.createSequentialGroup().addComponent(jLabel8).addGap(8, 8, 8)).addGroup(groupLayout4.createSequentialGroup().addComponent(jLabel9).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED))).addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.carm, -1, 48, Short.MAX_VALUE).addComponent(this.carj, -1, 48, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel8).addComponent(this.carm, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.carj, -2, -1, -2).addComponent(jLabel9)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel6.setBorder(BorderFactory.createTitledBorder("Global Delay"));
        jLabel10.setText("Min");
        this.cark.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.cark.setHorizontalAlignment(11);
        jLabel11.setText("Max");
        this.carh.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.carh.setHorizontalAlignment(11);
        GroupLayout groupLayout5 = new GroupLayout(jPanel6);
        jPanel6.setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addContainerGap().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel10).addComponent(jLabel11)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cark, -1, 50, Short.MAX_VALUE).addComponent(this.carh, -1, 50, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel10).addComponent(this.cark, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel11).addComponent(this.carh, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel7.setBorder(BorderFactory.createTitledBorder("Revenge Memory"));
        jLabel12.setText("Days");
        this.cart.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(NumberFormat.getNumberInstance())));
        this.cart.setHorizontalAlignment(11);
        GroupLayout groupLayout6 = new GroupLayout(jPanel7);
        jPanel7.setLayout(groupLayout6);
        groupLayout6.setHorizontalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addGap(10, 10, 10).addComponent(jLabel12).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cart, -1, 48, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel12).addComponent(this.cart, -2, -1, -2)).addContainerGap(37, Short.MAX_VALUE)));
        jLabel13.setText("Search");
        jLabel13.setFocusable(false);
        this.bysc.setText("");
        this.bysc.setHorizontalAlignment(11);
        this.bysc.addActionListener(pms2);
        this.caql.setText("GO");
        this.caql.setFocusPainted(false);
        this.caql.setFocusable(false);
        this.caql.addActionListener(pms2);
        GroupLayout groupLayout7 = new GroupLayout(jPanel);
        jPanel.setLayout(groupLayout7);
        groupLayout7.setHorizontalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout7.createSequentialGroup().addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(jPanel4, -2, -1, -2).addComponent(jPanel6, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel7, -2, -1, -2).addComponent(jPanel5, -2, -1, -2))).addComponent(jPanel3, -1, -1, Short.MAX_VALUE).addComponent(jPanel2, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout7.createSequentialGroup().addComponent(jLabel13).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bysc, -2, 96, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.caql, -2, 47, -2)).addComponent(jSplitPane, -1, 641, Short.MAX_VALUE)).addContainerGap()));
        groupLayout7.setVerticalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addGap(8, 8, 8).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.caql).addComponent(this.bysc, -2, -1, -2).addComponent(jLabel13)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jSplitPane, -1, 366, Short.MAX_VALUE)).addGroup(groupLayout7.createSequentialGroup().addComponent(jPanel2, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel3, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jPanel4, -1, -1, Short.MAX_VALUE).addComponent(jPanel5, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jPanel6, -1, -1, Short.MAX_VALUE).addComponent(jPanel7, -1, -1, Short.MAX_VALUE)))).addContainerGap(-1, Short.MAX_VALUE)));
        jTabbedPane.addTab("General", jPanel);
        jPanel9.setBorder(BorderFactory.createTitledBorder("Time Driven"));
        jPanel10.setBorder(BorderFactory.createTitledBorder("Active Day Periods"));
        this.caro.setText("Morning");
        this.care.setText("Evening");
        this.card.setText("Day");
        this.carq.setText("Night");
        GroupLayout groupLayout8 = new GroupLayout(jPanel10);
        jPanel10.setLayout(groupLayout8);
        groupLayout8.setHorizontalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.card).addComponent(this.caro)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.care).addComponent(this.carq)).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout8.setVerticalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.caro).addComponent(this.care)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.card).addComponent(this.carq)).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel11.setBorder(BorderFactory.createTitledBorder("Scheduled Event"));
        this.casg.setText("");
        this.casg.addActionListener(pms2);
        this.caru.setModel(new SpinnerDateModel(new Date(), null, null, 12));
        GroupLayout groupLayout9 = new GroupLayout(jPanel11);
        jPanel11.setLayout(groupLayout9);
        groupLayout9.setHorizontalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addComponent(this.casg).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.caru, -2, -1, -2).addContainerGap(23, Short.MAX_VALUE)));
        groupLayout9.setVerticalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.casg).addComponent(this.caru, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout10 = new GroupLayout(jPanel9);
        jPanel9.setLayout(groupLayout10);
        groupLayout10.setHorizontalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addContainerGap().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel10, -2, -1, -2).addComponent(jPanel11, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout10.setVerticalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addComponent(jPanel10, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel11, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel12.setBorder(BorderFactory.createTitledBorder("Quest Driven"));
        this.cars.setText("Quest Activated");
        this.cars.setEnabled(false);
        GroupLayout groupLayout11 = new GroupLayout(jPanel12);
        jPanel12.setLayout(groupLayout11);
        groupLayout11.setHorizontalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addContainerGap().addComponent(this.cars).addContainerGap(18, Short.MAX_VALUE)));
        groupLayout11.setVerticalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addComponent(this.cars).addContainerGap(-1, Short.MAX_VALUE)));
        jPanel13.setBorder(BorderFactory.createTitledBorder("Weather Driven"));
        this.casi.setText("");
        this.casi.addActionListener(pms2);
        this.casb.setModel(new DefaultComboBoxModel<String>(new String[]{"", "And", "Or", "Not"}));
        this.casb.addActionListener(pms2);
        GroupLayout groupLayout12 = new GroupLayout(jPanel13);
        jPanel13.setLayout(groupLayout12);
        groupLayout12.setHorizontalGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout12.createSequentialGroup().addGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout12.createSequentialGroup().addContainerGap().addComponent(this.casi).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cary, 0, 88, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout12.createSequentialGroup().addGap(29, 29, 29).addComponent(this.casb, 0, 88, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout12.createSequentialGroup().addGap(29, 29, 29).addComponent(this.carz, 0, 88, Short.MAX_VALUE))).addContainerGap()));
        groupLayout12.setVerticalGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout12.createSequentialGroup().addContainerGap().addGroup(groupLayout12.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.cary, -2, -1, -2).addComponent(this.casi)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.casb, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.carz, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout13 = new GroupLayout(jPanel8);
        jPanel8.setLayout(groupLayout13);
        groupLayout13.setHorizontalGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout13.createSequentialGroup().addContainerGap().addComponent(jPanel9, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jPanel13, -1, -1, Short.MAX_VALUE).addComponent(jPanel12, -1, -1, Short.MAX_VALUE)).addContainerGap(542, Short.MAX_VALUE)));
        groupLayout13.setVerticalGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout13.createSequentialGroup().addContainerGap().addGroup(groupLayout13.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout13.createSequentialGroup().addComponent(jPanel12, -2, -1, -2).addGap(13, 13, 13).addComponent(jPanel13, -2, -1, -2)).addComponent(jPanel9, -2, -1, -2)).addGap(259, 259, 259)));
        jTabbedPane.addTab("Extra", jPanel8);
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(pms2);
        this.bwcv.setText("Load");
        this.bwcv.addActionListener(pms2);
        this.bxif.setText("Clear");
        this.bxif.addActionListener(pms2);
        GroupLayout groupLayout14 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout14);
        groupLayout14.setHorizontalGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout14.createSequentialGroup().addContainerGap().addGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jTabbedPane, -1, 896, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.TRAILING, groupLayout14.createSequentialGroup().addComponent(this.bxfs).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwcv).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxif))).addContainerGap()));
        groupLayout14.setVerticalGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout14.createSequentialGroup().addContainerGap().addComponent(jTabbedPane, -2, 451, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout14.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bxif).addComponent(this.bwcv).addComponent(this.bxfs)).addContainerGap(-1, Short.MAX_VALUE)));
        this.setResizable(false);
        this.pack();
    }

    private DefaultMutableTreeNode uao() {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.casf.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.casf.getLastSelectedPathComponent()).isLeaf()) {
            return defaultMutableTreeNode;
        }
        return null;
    }

    private void uap() {
        SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType = (SFAINavMeshGenerator$SFAINavMeshType)((Object)this.casc.getSelectedItem());
        try {
            this.casd.commitEdit();
        }
        catch (ParseException parseException) {
            this.casd.setText(this.casd.getValue().toString());
        }
        Number number = (Number)this.casd.getValue();
        float f = number.floatValue();
        float f2 = SFAIConstants.aab(sFAINavMeshGenerator$SFAINavMeshType);
        assert (f2 >= 0.0f);
        f = f > f2 ? f2 : (f < 0.0f ? 0.0f : f);
        float f3 = f2 * 0.66f;
        float f4 = 250.0f / (f2 - f3);
        float f5 = (f - f3) * f4;
        int n = (int)(250.0f - (f5 > 0.0f ? f5 : f5 * -1.0f));
        this.casd.setForeground(new Color(f5 > 0.0f ? (int)f5 : 0, n > 0 ? (n > 250 ? 250 : n) : 0, 0));
        this.casd.setText("" + f);
    }

    private void uaq() {
        this.casd.setValue(Float.valueOf(100.0f));
        this.casc.setSelectedItem((Object)SFAINavMeshGenerator$SFAINavMeshType.BIG);
        this.carl.setValue(4);
        this.cari.setValue(4);
        this.carm.setValue(Float.valueOf(2.0f));
        this.carj.setValue(Float.valueOf(5.0f));
        this.cart.setValue(Float.valueOf(1.0f));
        this.caro.setSelected(true);
        this.card.setSelected(true);
        this.care.setSelected(true);
        this.carq.setSelected(true);
        this.casi.setSelected(false);
        this.cary.setEnabled(false);
        this.casb.setEnabled(false);
        this.carz.setEnabled(false);
        this.casg.setSelected(false);
        this.caru.setEnabled(false);
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.dxj(SFResourceConstants.ucn);
        this.aaa(defaultMutableTreeNode, sFListItemTree, ngx2);
    }

    private void bxj(String string) {
        this.carg = this.carr.bis(string);
        if (this.carg == null) {
            this.bxk("Cannot open " + string);
            return;
        }
        this.tpf();
        this.carf = this.carg.dil();
        this.carx.setText(this.carg.getName());
        this.casd.setValue(Float.valueOf(this.carg.dij()));
        this.carp.setText(this.carg.dib());
        this.casc.setSelectedItem((Object)this.carg.dic());
        this.aac(this.carg);
        this.carm.setValue(Float.valueOf(this.carg.dhx()));
        this.carj.setValue(Float.valueOf(this.carg.dhw()));
        double d = this.carg.dik();
        this.cart.setValue(d == 0.0 ? 0.1 : d);
        for (String string2 : this.carg.dia().keySet()) {
            int n = (Integer)this.carg.dia().get(string2);
            this.aab(string2, n, true);
        }
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            if (sFListItemTree.aag(ngx3) == null) {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
            } else {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
                this.aaa(var4_5, sFListItemTree, ngx3);
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void bxk(String string) {
        JOptionPane.showMessageDialog(this, string, "ERROR", 0);
    }

    private void bxl(String string) {
        JOptionPane.showMessageDialog(this, string, "Info", 1);
    }

    private void bxm(String string) {
        JOptionPane.showMessageDialog(this, string, "Missing or Invalid value", 2);
    }

    private void aac(SFAISpawnpoint sFAISpawnpoint) {
        this.cark.setEnabled(false);
        this.carh.setEnabled(false);
        if (sFAISpawnpoint != null) {
            int n = sFAISpawnpoint.dhy();
            this.carl.setValue(n);
            this.cari.setValue(n);
        }
    }

    private void uah() {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(((DefaultTreeModel)this.casf.getModel()).getRoot());
        Enumeration enumeration = ((DefaultMutableTreeNode)defaultMutableTreeNode.getUserObject()).depthFirstEnumeration();
        String string = this.bysc.getText();
        while (enumeration.hasMoreElements()) {
            DefaultMutableTreeNode defaultMutableTreeNode2 = (DefaultMutableTreeNode)enumeration.nextElement();
            if (!((String)defaultMutableTreeNode2.getUserObject()).toLowerCase().contains(string.toLowerCase())) continue;
            Object[] objectArray = ((DefaultTreeModel)this.casf.getModel()).getPathToRoot(defaultMutableTreeNode2);
            TreePath treePath = new TreePath(objectArray);
            this.casf.scrollPathToVisible(treePath);
            return;
        }
        this.bxl("Cannot find: " + string);
    }

    void uar() {
        this.carz.setEnabled(this.casb.getSelectedItem() != "");
    }

    void aaa(pmp pmp2, boolean bl) {
        pmp[] pmpArray;
        int n;
        int n2;
        block19: {
            int n3;
            ArrayList arrayList;
            int n4;
            block18: {
                n4 = (int)(pmp2.uai() * 100.0f);
                n2 = pmp2.uak();
                n = n2 - n4;
                if (bl) {
                    n *= -1;
                }
                if (n % 5 != 0) {
                    return;
                }
                Component[] componentArray = this.carv.getComponents();
                pmpArray = new pmp[componentArray.length];
                for (int i = 0; i < componentArray.length; ++i) {
                    pmp pmp3;
                    if (!(componentArray[i] instanceof pmp)) continue;
                    pmpArray[i] = pmp3 = (pmp)componentArray[i];
                }
                if (pmpArray.length == 1) {
                    pmp2.edr(100);
                    pmp2.bal(1.0f);
                    return;
                }
                arrayList = ner.rzj();
                n3 = 0;
                for (pmp pmp4 : pmpArray) {
                    if (pmp4.equals(pmp2) || pmp4.ual()) continue;
                    if (n > 0) {
                        if (pmp4.uak() - 1 < 0) continue;
                        n3 += pmp4.uak();
                    } else {
                        if (pmp4.uak() + 1 > 100) continue;
                        n3 += 100 - pmp4.uak();
                    }
                    arrayList.add(pmp4);
                }
                if (arrayList.size() > 0) break block18;
                pmp2.edr(n4);
                break block19;
            }
            if (n3 < Math.abs(n)) {
                n = (int)((float)n3 * Math.signum(n));
                pmp2.edr(n + n4);
            }
            int n5 = Math.abs(n);
            int n6 = 0;
            while (n5 > 0) {
                block21: {
                    block22: {
                        int n7;
                        pmp pmp5;
                        block20: {
                            if (n6 >= arrayList.size()) {
                                n6 = 0;
                            }
                            pmp5 = (pmp)arrayList.get(n6);
                            n7 = pmp5.uak();
                            if (n <= 0) break block20;
                            if (n7 - 5 < 0) break block21;
                            pmp5.edr(n7 - 5);
                            break block22;
                        }
                        if (n7 + 5 > 100) break block21;
                        pmp5.edr(n7 + 5);
                    }
                    n5 -= 5;
                }
                ++n6;
            }
        }
        for (pmp pmp6 : pmpArray) {
            int n8;
            if (pmp6.equals(pmp2)) {
                if (bl) {
                    n8 = n2 + n;
                    n8 = n8 < 0 ? 0 : (n8 > 100 ? 100 : n8);
                    pmp6.edr(n8);
                } else {
                    n8 = pmp6.uak();
                }
                pmp6.bal(n8);
            } else {
                n8 = pmp6.uak();
                pmp6.bal(n8);
            }
            this.carn.put(pmp6.uaj().toLowerCase(), new Integer(n8));
        }
    }

    void ags(ActionEvent actionEvent) {
        this.tpf();
    }

    void uas() {
        this.uah();
    }

    void uat() {
        nwx nwx2 = null;
        try {
            nwx2 = new nwx(carc);
            pxa pxa2 = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            nwx2.showOpenDialog(this);
            lqo lqo2 = nwx2.tfa();
            if (lqo2 == null) {
                this.bxk("Select a file before hitting OK!");
            } else {
                String string = lqo2.getName();
                if (string.lastIndexOf(".xml") < 0) {
                    this.bxj((string + ".xml").intern());
                } else if (!lqo2.exists()) {
                    this.bxk("File " + string + " does not exist!");
                } else {
                    this.bxj(string);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            nhv.aav(5, "SFSpawnPointDialog", "loadSpawnPointFile() Exception");
        }
    }

    void aaa(pmp pmp2) {
        pmp.bsc(true);
        pmp2.edr(0);
        this.aaa(pmp2, false);
        pmp.bsc(false);
        this.carv.remove(pmp2);
        if (this.carv.getComponentCount() == 1) {
            this.carv.getComponent(0).setEnabled(false);
        }
        this.carn.remove(pmp2.uaj().toLowerCase());
        this.carv.revalidate();
        this.pack();
    }

    void uau() {
        if (this.carf != null || this.carw.getGUID() != null) {
            boolean bl = false;
            SFAISpawnpoint sFAISpawnpoint = new SFAISpawnpoint();
            bl = this.aab(sFAISpawnpoint);
            if (bl) {
                this.bxl("Spawnpoint saved as: " + this.carx.getText() + ".xml");
                this.carw.asp(this.carx.getText() + ".xml");
            }
        } else {
            this.bxk("This Spawnpoint does not have a GUID.\nReason could be:\n1) You are trying to save a new Spawnpoint not registered with any objectspace.\n\nSolution:\nDefine a new Spawnpoint within an objectspace. (Normal Worldbuilder procedure).");
        }
    }

    void agt(ActionEvent actionEvent) {
        this.caru.setEnabled(this.casg.isSelected());
    }

    void uav() {
        this.cark.setEnabled(false);
        this.carh.setEnabled(false);
    }

    void uaw() {
        this.cary.setEnabled(this.casi.isSelected());
        this.casb.setEnabled(this.casi.isSelected());
        this.carz.setEnabled(this.casb.isEnabled() && this.casb.getSelectedItem() != "");
    }
}

