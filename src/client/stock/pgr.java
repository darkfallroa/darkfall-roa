// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.LayoutStyle;
import javax.swing.border.SoftBevelBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class pgr
extends nzd {
    private nvt bwdk = null;
    private final Dimension caat = new Dimension(897, 878);
    private JTaskPane bzmh = new JTaskPane();
    JTaskPaneGroup caau = new JTaskPaneGroup();
    JTree bysa;
    private DefaultMutableTreeNode bysg;
    Map btct = SFGamelogicInfo.scr();
    private lyz caav = new lyz();
    private lzi caaw = new lzi();
    Map caax = ner.rzk();
    protected JButton bwhl;
    protected JPanel bwwq;
    protected JComboBox caay;
    protected JCheckBox caaz;
    protected JCheckBox caba;
    protected JPanel cabb;
    protected JCheckBox cabc;
    protected JCheckBox cabd;
    protected JComboBox cabe;
    protected JButton bxfs;
    protected JButton boje;
    protected JPanel cabf;
    protected JTextField cabg;
    protected JComboBox bwrf;
    private JFormattedTextField cabh;
    protected JPanel cabi;
    protected JScrollPane cabj;
    protected JLabel icj;
    protected JLabel ick;
    protected JLabel bwce;
    protected JLabel hzx;
    protected JLabel cabk;
    protected JLabel cabl;

    public pgr() {
        super(false);
        this.cpz();
        this.setTitle("Weapon Reach Editor");
        this.setClosable(true);
        this.setSize(this.caat);
        this.setResizable(false);
        this.tge();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bwdk.getAlignmentX();
    }

    private void cpz() {
        this.cabi = new JPanel();
        this.cabj = new JScrollPane();
        this.bwwq = new JPanel();
        this.bxfs = new JButton();
        this.bwhl = new JButton();
        this.cabk = new JLabel();
        this.cabl = new JLabel();
        this.cabf = new JPanel();
        this.bwrf = new JComboBox();
        this.cabe = new JComboBox();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bwce = new JLabel();
        this.cabg = new JTextField();
        this.boje = new JButton();
        this.cabb = new JPanel();
        this.cabc = new JCheckBox();
        this.cabd = new JCheckBox();
        this.caba = new JCheckBox();
        this.cabh = new JFormattedTextField(new DecimalFormat("#.#"));
        this.setBorder(BorderFactory.createEtchedBorder());
        this.setIconifiable(true);
        this.setTitle("Weapon Reach Editor");
        GroupLayout groupLayout = new GroupLayout(this.cabi);
        this.cabi.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cabj, -1, 774, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cabj, -1, 738, Short.MAX_VALUE));
        this.bwwq.setBorder(BorderFactory.createBevelBorder(0));
        this.bxfs.setText("Save");
        this.bwhl.setText("Add");
        this.cabk.setText("Number Of Weapons");
        this.cabl.setText(" ");
        this.cabl.setBorder(BorderFactory.createEtchedBorder());
        GroupLayout groupLayout2 = new GroupLayout(this.bwwq);
        this.bwwq.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addComponent(this.cabk).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cabl, -2, 52, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 607, Short.MAX_VALUE).addComponent(this.bwhl).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxfs).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bxfs).addComponent(this.bwhl).addComponent(this.cabk).addComponent(this.cabl)).addContainerGap()));
        this.cabf.setBorder(new SoftBevelBorder(0));
        this.bwrf.setModel(new DefaultComboBoxModel<String>(new String[]{"All", "Melee", "Magic Staffs", "Bows"}));
        this.cabe.setModel(new DefaultComboBoxModel<String>(new String[]{"------", "10", "20", "30", "40", "50", "60", "70", "80", "90", "100"}));
        this.icj.setText(" Type");
        this.ick.setText("Rank");
        this.bwce.setText("Item Name");
        this.boje.setText("Search");
        GroupLayout groupLayout3 = new GroupLayout(this.cabf);
        this.cabf.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bwce).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cabg, -2, 155, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.boje).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 280, Short.MAX_VALUE).addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwrf, -2, 173, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.ick, -2, 32, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cabe, -2, 55, -2).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwce).addComponent(this.cabg, -2, -1, -2).addComponent(this.boje).addComponent(this.cabe, -2, -1, -2).addComponent(this.ick).addComponent(this.bwrf, -2, -1, -2).addComponent(this.icj)).addContainerGap(-1, Short.MAX_VALUE)));
        this.cabb.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, new Color(0, 0, 0)));
        this.cabc.setText("Lock Rank");
        this.cabd.setText("Lock Reach");
        this.caba.setText("Lock Angle");
        this.cabh.setText("100");
        this.cabh.setBorder(BorderFactory.createTitledBorder("Unit"));
        GroupLayout groupLayout4 = new GroupLayout(this.cabb);
        this.cabb.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cabh, -1, 89, Short.MAX_VALUE).addComponent(this.cabc).addComponent(this.cabd).addComponent(this.caba)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.cabc).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.cabd).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.caba).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 596, Short.MAX_VALUE).addComponent(this.cabh, -2, -1, -2).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cabf, -1, -1, Short.MAX_VALUE).addComponent(this.bwwq, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addGroup(groupLayout5.createSequentialGroup().addComponent(this.cabi, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cabb, -1, -1, Short.MAX_VALUE)));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.cabf, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cabb, -1, -1, Short.MAX_VALUE).addComponent(this.cabi, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwwq, -2, -1, -2)));
        this.pack();
    }

    private void tge() {
        this.cabj.getViewport().add((Component)this.bzmh);
        this.bzmh.add(this.caau);
        this.caau.setTitle("Weapons");
        this.tyl();
        ArrayList arrayList = ner.rzj();
        arrayList.add("All");
        int n = 0;
        while ((float)n < 85.0f) {
            arrayList.add(String.valueOf(n));
            n += 5;
        }
        this.cabe.setModel(new DefaultComboBoxModel<Object>(arrayList.toArray()));
        ArrayList arrayList2 = ner.rzj();
        arrayList2.add("All");
        ngx ngx2 = SFGamelogicInfo.sby().dxj(SFResourceConstants.ugx);
        List list = SFGamelogicInfo.sby().aaa(ngx2, true, true);
        for (int i = 0; i < list.size(); ++i) {
            ngx ngx3 = (ngx)list.get(i);
            List list2 = SFGamelogicInfo.sby().aaa(ngx3, true, true);
            boolean bl = list2 != null && !list2.isEmpty();
            boolean bl2 = SFGamelogicInfo.sby().adz(ngx3.getType(), SFResourceConstants.ugw);
            if (ngx3.getType() == SFResourceConstants.ugw || bl2 || !bl) continue;
            String string = ngx3.getName();
            arrayList2.add(string);
        }
        this.bwrf.setModel(new DefaultComboBoxModel<Object>(arrayList2.toArray()));
        this.bxfs.addActionListener(new pgs(this));
        this.bwhl.addActionListener(new pgz(this));
        this.boje.addActionListener(new pha(this));
        this.cabg.addKeyListener(new phb(this));
        this.cabe.addActionListener(new phc(this));
        this.bwrf.addActionListener(new phd(this));
    }

    void rrt() {
        this.caau.removeAll();
        Component[] componentArray = this.caau.getComponents();
        for (int i = 0; i < componentArray.length; ++i) {
            this.caau.remove(componentArray[i]);
        }
        this.caau.revalidate();
        this.caax.clear();
        this.bwrf.setSelectedIndex(0);
        this.cabe.setSelectedIndex(0);
        String string = this.cabg.getText();
        if (string != null) {
            if (string.length() == 0) {
                this.tyl();
            } else {
                for (String string2 : this.btct.keySet()) {
                    if (!string2.contains(string.toLowerCase())) continue;
                    dex dex2 = (dex)this.btct.get(string2);
                    nlc nlc2 = this.aaa(string2, dex2);
                    this.caax.put(dex2, nlc2);
                }
            }
        }
    }

    void bai(float f) {
        this.caau.removeAll();
        this.caau.revalidate();
        this.caax.clear();
        boolean bl = this.cabg.getText() != null && !this.cabg.getText().equals("");
        boolean bl2 = this.bwrf.getSelectedIndex() != -1 && this.bwrf.getSelectedIndex() != 0;
        boolean bl3 = true;
        for (Map.Entry entry : this.btct.entrySet()) {
            int n;
            int n2;
            dex dex2 = (dex)entry.getValue();
            String string = (String)entry.getKey();
            if (f != -1.0f) {
                int n3 = n2 = bl && string.contains(this.cabg.getText()) || !bl ? 1 : 0;
                if (bl2) {
                    n = SFGamelogicInfo.sby().arm((String)this.bwrf.getSelectedItem());
                    boolean bl4 = SFGamelogicInfo.sby().adz(dex2.vkp, n);
                    boolean bl5 = bl3 = bl2 && bl4 || !bl2;
                }
                if (dex2.vkr != f || n2 == 0 || !bl3) continue;
                nlc nlc2 = this.aaa(string, dex2);
                this.caax.put(dex2, nlc2);
                continue;
            }
            n2 = SFGamelogicInfo.sby().arm((String)this.bwrf.getSelectedItem());
            n = SFGamelogicInfo.sby().adz(dex2.vkp, n2);
            boolean bl6 = bl3 = bl2 && n != 0 || !bl2;
            if ((!bl || !string.contains(this.cabg.getText())) && bl || !bl3) continue;
            nlc nlc3 = this.aaa(string, dex2);
            this.caax.put(dex2, nlc3);
        }
    }

    void edn(int n) {
        this.caau.removeAll();
        this.caau.revalidate();
        this.caax.clear();
        boolean bl = this.cabg.getText() != null && !this.cabg.getText().equals("");
        boolean bl2 = this.cabe.getSelectedIndex() != -1 && this.cabe.getSelectedIndex() != 0;
        boolean bl3 = true;
        boolean bl4 = true;
        for (Map.Entry entry : this.btct.entrySet()) {
            nlc nlc2;
            dex dex2 = (dex)entry.getValue();
            String string = (String)entry.getKey();
            boolean bl5 = SFGamelogicInfo.sby().adz(dex2.vkp, n);
            if (n != -1) {
                bl3 = bl && string.contains(this.cabg.getText()) || !bl;
                boolean bl6 = bl4 = bl2 && dex2.vkr == Float.parseFloat((String)this.cabe.getSelectedItem()) || !bl2;
                if (!bl5 || !bl3 || !bl4) continue;
                nlc2 = this.aaa(string, dex2);
                this.caax.put(dex2, nlc2);
                continue;
            }
            bl3 = bl && string.contains(this.cabg.getText()) || !bl;
            boolean bl7 = bl4 = bl2 && dex2.vkr == Float.parseFloat((String)this.cabe.getSelectedItem()) || !bl2;
            if (!bl3 || !bl4) continue;
            nlc2 = this.aaa(string, dex2);
            this.caax.put(dex2, nlc2);
        }
    }

    void aaa(JSlider jSlider, float f) {
        boolean bl = this.cabc.isSelected();
        if (bl) {
            for (Map.Entry entry : this.caax.entrySet()) {
                nlc nlc2 = (nlc)entry.getValue();
                nhz nhz2 = (nhz)nlc2.bszv;
                JSlider jSlider2 = (JSlider)nhz2.bszv;
                JLabel jLabel = (JLabel)nhz2.bszw;
                if (jSlider != jSlider2) {
                    float f2 = f;
                    jSlider2.setValue((int)f2);
                    jLabel.setText(String.valueOf(f2));
                }
                dex dex2 = (dex)entry.getKey();
                dex2.vkr = f;
            }
        }
    }

    void aab(JSlider jSlider, float f) {
        boolean bl = this.cabd.isSelected();
        if (bl) {
            for (Map.Entry entry : this.caax.entrySet()) {
                nlc nlc2 = (nlc)entry.getValue();
                nhz nhz2 = (nhz)nlc2.bszw;
                JSlider jSlider2 = (JSlider)nhz2.bszv;
                JLabel jLabel = (JLabel)nhz2.bszw;
                if (jSlider != jSlider2) {
                    float f2 = f;
                    jSlider2.setValue((int)(f2 * 10.0f));
                    jLabel.setText(String.valueOf(f2));
                }
                dex dex2 = (dex)entry.getKey();
                if (!SFGamelogicInfo.sby().adz(dex2.vkp, SFResourceConstants.ugo)) continue;
                dex2.ikd = f;
            }
        }
    }

    void aac(JSlider jSlider, float f) {
        boolean bl = this.caba.isSelected();
        if (bl) {
            for (Map.Entry entry : this.caax.entrySet()) {
                nlc nlc2 = (nlc)entry.getValue();
                nhz nhz2 = (nhz)nlc2.bszx;
                JSlider jSlider2 = (JSlider)nhz2.bszv;
                JLabel jLabel = (JLabel)nhz2.bszw;
                if (jSlider != jSlider2) {
                    float f2 = f;
                    jSlider2.setValue((int)f2);
                    jLabel.setText(String.valueOf(f2));
                }
                dex dex2 = (dex)entry.getKey();
                if (!SFGamelogicInfo.sby().adz(dex2.vkp, SFResourceConstants.ugo)) continue;
                dex2.vkq = f;
            }
        }
    }

    private void tyl() {
        block3: {
            try {
                this.btct = this.caav.qqb();
            }
            catch (acf acf2) {
                nhv.aad("SFWeaponReachEditor", acf2);
                if (cabm) break block3;
                throw new AssertionError();
            }
        }
        for (String string : this.btct.keySet()) {
            dex dex2 = (dex)this.btct.get(string);
            nlc nlc2 = this.aaa(string, dex2);
            this.caax.put(dex2, nlc2);
        }
        this.cabh.setText(String.valueOf(this.caav.qqa()));
    }

    void tym() {
        int n = JOptionPane.showConfirmDialog(this, "Do you want to save the changes?", "Save Weapon Reach Map.", 1);
        if (n == 0) {
            float f = Float.parseFloat(this.cabh.getText());
            this.caaw.aaa(this.btct, f);
        }
    }

    nlc aaa(String string, dex dex2) {
        float f = dex2.vkq;
        float f2 = dex2.vkr;
        float f3 = dex2.ikd;
        boolean bl = SFGamelogicInfo.sby().adz(dex2.vkp, SFResourceConstants.ugo);
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        JPanel jPanel2 = new JPanel(new GridLayout());
        jPanel2.setOpaque(false);
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.setOpaque(false);
        JTextField jTextField = new JTextField();
        jTextField.setForeground(Color.BLUE);
        jTextField.setText(string);
        jTextField.setEditable(false);
        jPanel3.add((Component)jTextField, "Center");
        JPanel jPanel4 = new JPanel(new BorderLayout());
        JLabel jLabel = new JLabel(" Reach :");
        jLabel.setForeground(Color.BLUE);
        JLabel jLabel2 = new JLabel(String.valueOf(f3));
        jPanel4.setOpaque(false);
        jLabel2.setBorder(BorderFactory.createTitledBorder(""));
        jLabel2.setOpaque(false);
        JSlider jSlider = new JSlider();
        if (bl) {
            jSlider.setOpaque(false);
            jSlider.setMinimum(0);
            jSlider.setMaximum(100);
            jSlider.setMajorTickSpacing(10);
            jSlider.setMinorTickSpacing(1);
            jSlider.setSnapToTicks(true);
            jSlider.addMouseListener(new phe(this, jSlider, jLabel2, string));
            jSlider.addKeyListener(new phf(this, jSlider, jLabel2, string));
        } else {
            jSlider.setEnabled(false);
            jSlider.setVisible(false);
            jLabel.setVisible(false);
            jLabel2.setVisible(false);
        }
        jPanel4.add((Component)jLabel, "West");
        jPanel4.add((Component)jSlider, "Center");
        String string2 = String.valueOf(f3 * 10.0f);
        string2 = string2.substring(0, string2.indexOf("."));
        jSlider.setValue(Integer.valueOf(string2));
        jSlider.revalidate();
        jPanel4.add((Component)jLabel2, "East");
        JPanel jPanel5 = new JPanel(new BorderLayout());
        JLabel jLabel3 = new JLabel(" Angle :");
        jLabel3.setForeground(Color.BLUE);
        JLabel jLabel4 = new JLabel(String.valueOf(f));
        JSlider jSlider2 = new JSlider();
        if (bl) {
            jSlider2.setOpaque(false);
            jSlider2.setValue(0);
            jSlider2.setMinimum(0);
            jSlider2.setMaximum(360);
            jSlider2.setMajorTickSpacing(5);
            jSlider2.setMinorTickSpacing(5);
            jSlider2.addMouseListener(new phg(this, jSlider2, jLabel4, string));
            jSlider2.addKeyListener(new pgt(this, jSlider2, jLabel4, string));
        } else {
            jSlider2.setEnabled(false);
            jSlider2.setVisible(false);
            jLabel3.setVisible(false);
            jLabel4.setVisible(false);
        }
        jLabel4.setBorder(BorderFactory.createTitledBorder(""));
        jPanel5.add((Component)jLabel3, "West");
        jPanel5.add((Component)jSlider2, "Center");
        jPanel5.add((Component)jLabel4, "East");
        jSlider2.setValue((int)f);
        jSlider2.revalidate();
        JPanel jPanel6 = new JPanel(new BorderLayout());
        jPanel6.setOpaque(false);
        JLabel jLabel5 = new JLabel(" Rank :");
        jLabel5.setForeground(Color.BLUE);
        JLabel jLabel6 = new JLabel(String.valueOf(f2));
        jLabel6.setBorder(BorderFactory.createTitledBorder(""));
        jLabel6.setOpaque(false);
        JSlider jSlider3 = new JSlider();
        jSlider3.setOpaque(false);
        jSlider3.setMinimum(0);
        jSlider3.setMaximum(80);
        jSlider3.setMajorTickSpacing(5);
        jSlider3.setMinorTickSpacing(5);
        jSlider3.addMouseListener(new pgu(this, jSlider3, jLabel6, string));
        jSlider3.addKeyListener(new pgv(this, jSlider3, jLabel6, string));
        jPanel6.add((Component)jLabel5, "West");
        jPanel6.add((Component)jSlider3, "Center");
        jSlider3.setValue((int)f2);
        jSlider3.revalidate();
        jPanel6.add((Component)jLabel6, "East");
        jPanel2.add(jPanel3);
        jPanel2.add(jPanel4);
        jPanel2.add(jPanel5);
        jPanel2.add(jPanel6);
        JPanel jPanel7 = new JPanel(new GridLayout());
        jPanel7.setOpaque(false);
        JButton jButton = new JButton("X");
        jButton.setForeground(Color.RED);
        jPanel7.add(jButton);
        jButton.addActionListener(new pgw(this, jPanel, string));
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel7, "East");
        this.caau.add((Component)jPanel);
        this.caau.revalidate();
        return new nlc(new nhz(jSlider3, jLabel6), new nhz(jSlider, jLabel2), new nhz(jSlider2, jLabel4));
    }

    void tww() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Weapons");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Weapon");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new pgx(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.trq();
        jScrollPane.getViewport().add(this.bysa);
        jButton.addActionListener(new pgy(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.caat.getWidth() / 2, (int)this.caat.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void trq() {
        this.bysg = new DefaultMutableTreeNode("Weapons");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), SFResourceConstants.uky);
            if (bl) {
                this.aac(this.bysg, sFListItemTree, ngx3);
                break;
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aac(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), SFResourceConstants.ugx);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_5);
                } else {
                    var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_5);
                    this.aac(var4_5, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.bysa = new JTree(defaultMutableTreeNode);
        this.bysa.getSelectionModel().setSelectionMode(1);
    }
}

