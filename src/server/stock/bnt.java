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

public class bnt
extends dqj {
    private frh fx = null;
    private final Dimension aks = new Dimension(897, 878);
    private JTaskPane akC = new JTaskPane();
    private JTaskPaneGroup cHu = new JTaskPaneGroup();
    private JTree alN;
    private DefaultMutableTreeNode alO;
    private Map cHv = hsj.bwd();
    private mao cHw = new mao();
    private gpz cHx = new gpz();
    private Map cHy = kvs.cgz();
    protected JButton akz;
    protected JPanel cHz;
    protected JComboBox cHA;
    protected JCheckBox cHB;
    protected JCheckBox cHC;
    protected JPanel cHD;
    protected JCheckBox cHE;
    protected JCheckBox cHF;
    protected JComboBox cHG;
    protected JButton alM;
    protected JButton cHH;
    protected JPanel cHI;
    protected JTextField cHJ;
    protected JComboBox cHK;
    private JFormattedTextField cHL;
    protected JPanel cHM;
    protected JScrollPane cHN;
    protected JLabel dv;
    protected JLabel Nx;
    protected JLabel ajJ;
    protected JLabel ajK;
    protected JLabel cHO;
    protected JLabel cHP;

    public bnt() {
        super(false);
        this.hf();
        this.setTitle("Weapon Reach Editor");
        this.setClosable(true);
        this.setSize(this.aks);
        this.setResizable(false);
        this.bX();
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.fx.getAlignmentX();
    }

    private void hf() {
        this.cHM = new JPanel();
        this.cHN = new JScrollPane();
        this.cHz = new JPanel();
        this.alM = new JButton();
        this.akz = new JButton();
        this.cHO = new JLabel();
        this.cHP = new JLabel();
        this.cHI = new JPanel();
        this.cHK = new JComboBox();
        this.cHG = new JComboBox();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.ajJ = new JLabel();
        this.cHJ = new JTextField();
        this.cHH = new JButton();
        this.cHD = new JPanel();
        this.cHE = new JCheckBox();
        this.cHF = new JCheckBox();
        this.cHC = new JCheckBox();
        this.cHL = new JFormattedTextField(new DecimalFormat("#.#"));
        this.setBorder(BorderFactory.createEtchedBorder());
        this.setIconifiable(true);
        this.setTitle("Weapon Reach Editor");
        GroupLayout groupLayout = new GroupLayout(this.cHM);
        this.cHM.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cHN, -1, 774, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cHN, -1, 738, Short.MAX_VALUE));
        this.cHz.setBorder(BorderFactory.createBevelBorder(0));
        this.alM.setText("Save");
        this.akz.setText("Add");
        this.cHO.setText("Number Of Weapons");
        this.cHP.setText(" ");
        this.cHP.setBorder(BorderFactory.createEtchedBorder());
        GroupLayout groupLayout2 = new GroupLayout(this.cHz);
        this.cHz.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addComponent(this.cHO).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cHP, -2, 52, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 607, Short.MAX_VALUE).addComponent(this.akz).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.alM).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.alM).addComponent(this.akz).addComponent(this.cHO).addComponent(this.cHP)).addContainerGap()));
        this.cHI.setBorder(new SoftBevelBorder(0));
        this.cHK.setModel(new DefaultComboBoxModel<String>(new String[]{"All", "Melee", "Magic Staffs", "Bows"}));
        this.cHG.setModel(new DefaultComboBoxModel<String>(new String[]{"------", "10", "20", "30", "40", "50", "60", "70", "80", "90", "100"}));
        this.dv.setText(" Type");
        this.Nx.setText("Rank");
        this.ajJ.setText("Item Name");
        this.cHH.setText("Search");
        GroupLayout groupLayout3 = new GroupLayout(this.cHI);
        this.cHI.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.ajJ).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cHJ, -2, 155, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cHH).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 280, Short.MAX_VALUE).addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cHK, -2, 173, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.Nx, -2, 32, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cHG, -2, 55, -2).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajJ).addComponent(this.cHJ, -2, -1, -2).addComponent(this.cHH).addComponent(this.cHG, -2, -1, -2).addComponent(this.Nx).addComponent(this.cHK, -2, -1, -2).addComponent(this.dv)).addContainerGap(-1, Short.MAX_VALUE)));
        this.cHD.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, new Color(0, 0, 0)));
        this.cHE.setText("Lock Rank");
        this.cHF.setText("Lock Reach");
        this.cHC.setText("Lock Angle");
        this.cHL.setText("100");
        this.cHL.setBorder(BorderFactory.createTitledBorder("Unit"));
        GroupLayout groupLayout4 = new GroupLayout(this.cHD);
        this.cHD.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cHL, -1, 89, Short.MAX_VALUE).addComponent(this.cHE).addComponent(this.cHF).addComponent(this.cHC)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.cHE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.cHF).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.cHC).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 596, Short.MAX_VALUE).addComponent(this.cHL, -2, -1, -2).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cHI, -1, -1, Short.MAX_VALUE).addComponent(this.cHz, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addGroup(groupLayout5.createSequentialGroup().addComponent(this.cHM, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cHD, -1, -1, Short.MAX_VALUE)));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.cHI, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cHD, -1, -1, Short.MAX_VALUE).addComponent(this.cHM, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cHz, -2, -1, -2)));
        this.pack();
    }

    private void bX() {
        this.cHN.getViewport().add((Component)this.akC);
        this.akC.add(this.cHu);
        this.cHu.setTitle("Weapons");
        this.TO();
        ArrayList arrayList = kvs.cgy();
        arrayList.add("All");
        int n2 = 0;
        while ((float)n2 < 85.0f) {
            arrayList.add(String.valueOf(n2));
            n2 += 5;
        }
        this.cHG.setModel(new DefaultComboBoxModel<Object>(arrayList.toArray()));
        ArrayList arrayList2 = kvs.cgy();
        arrayList2.add("All");
        fcv fcv2 = hsj.bvJ().pi(lft.kZw);
        List list = hsj.bvJ().a(fcv2, true, true);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            fcv fcv3 = (fcv)list.get(i2);
            List list2 = hsj.bvJ().a(fcv3, true, true);
            boolean bl2 = list2 != null && !list2.isEmpty();
            boolean bl3 = hsj.bvJ().isDescendant(fcv3.getType(), lft.kZv);
            if (fcv3.getType() == lft.kZv || bl3 || !bl2) continue;
            String string = fcv3.getName();
            arrayList2.add(string);
        }
        this.cHK.setModel(new DefaultComboBoxModel<Object>(arrayList2.toArray()));
        this.alM.addActionListener(new ais(this));
        this.akz.addActionListener(new air(this));
        this.cHH.addActionListener(new aiq(this));
        this.cHJ.addKeyListener(new aip(this));
        this.cHG.addActionListener(new aio(this));
        this.cHK.addActionListener(new ain(this));
    }

    private void TN() {
        this.cHu.removeAll();
        Component[] componentArray = this.cHu.getComponents();
        for (int i2 = 0; i2 < componentArray.length; ++i2) {
            this.cHu.remove(componentArray[i2]);
        }
        this.cHu.revalidate();
        this.cHy.clear();
        this.cHK.setSelectedIndex(0);
        this.cHG.setSelectedIndex(0);
        String string = this.cHJ.getText();
        if (string != null) {
            if (string.length() == 0) {
                this.TO();
            } else {
                for (String string2 : this.cHv.keySet()) {
                    if (!string2.contains(string.toLowerCase())) continue;
                    fmy fmy2 = (fmy)this.cHv.get(string2);
                    hir hir2 = this.a(string2, fmy2);
                    this.cHy.put(fmy2, hir2);
                }
            }
        }
    }

    private void df(float f2) {
        this.cHu.removeAll();
        this.cHu.revalidate();
        this.cHy.clear();
        boolean bl2 = this.cHJ.getText() != null && !this.cHJ.getText().equals("");
        boolean bl3 = this.cHK.getSelectedIndex() != -1 && this.cHK.getSelectedIndex() != 0;
        boolean bl4 = true;
        for (Map.Entry entry : this.cHv.entrySet()) {
            int n2;
            int n3;
            fmy fmy2 = (fmy)entry.getValue();
            String string = (String)entry.getKey();
            if (f2 != -1.0f) {
                int n4 = n3 = bl2 && string.contains(this.cHJ.getText()) || !bl2 ? 1 : 0;
                if (bl3) {
                    n2 = hsj.bvJ().getType((String)this.cHK.getSelectedItem());
                    boolean bl5 = hsj.bvJ().isDescendant(fmy2.ResourceType, n2);
                    boolean bl6 = bl4 = bl3 && bl5 || !bl3;
                }
                if (fmy2.ghU != f2 || n3 == 0 || !bl4) continue;
                hir hir2 = this.a(string, fmy2);
                this.cHy.put(fmy2, hir2);
                continue;
            }
            n3 = hsj.bvJ().getType((String)this.cHK.getSelectedItem());
            n2 = hsj.bvJ().isDescendant(fmy2.ResourceType, n3);
            boolean bl7 = bl4 = bl3 && n2 != 0 || !bl3;
            if ((!bl2 || !string.contains(this.cHJ.getText())) && bl2 || !bl4) continue;
            hir hir3 = this.a(string, fmy2);
            this.cHy.put(fmy2, hir3);
        }
    }

    private void iI(int n2) {
        this.cHu.removeAll();
        this.cHu.revalidate();
        this.cHy.clear();
        boolean bl2 = this.cHJ.getText() != null && !this.cHJ.getText().equals("");
        boolean bl3 = this.cHG.getSelectedIndex() != -1 && this.cHG.getSelectedIndex() != 0;
        boolean bl4 = true;
        boolean bl5 = true;
        for (Map.Entry entry : this.cHv.entrySet()) {
            hir hir2;
            fmy fmy2 = (fmy)entry.getValue();
            String string = (String)entry.getKey();
            boolean bl6 = hsj.bvJ().isDescendant(fmy2.ResourceType, n2);
            if (n2 != -1) {
                bl4 = bl2 && string.contains(this.cHJ.getText()) || !bl2;
                boolean bl7 = bl5 = bl3 && fmy2.ghU == Float.parseFloat((String)this.cHG.getSelectedItem()) || !bl3;
                if (!bl6 || !bl4 || !bl5) continue;
                hir2 = this.a(string, fmy2);
                this.cHy.put(fmy2, hir2);
                continue;
            }
            bl4 = bl2 && string.contains(this.cHJ.getText()) || !bl2;
            boolean bl8 = bl5 = bl3 && fmy2.ghU == Float.parseFloat((String)this.cHG.getSelectedItem()) || !bl3;
            if (!bl4 || !bl5) continue;
            hir2 = this.a(string, fmy2);
            this.cHy.put(fmy2, hir2);
        }
    }

    private void a(JSlider jSlider, float f2) {
        boolean bl2 = this.cHE.isSelected();
        if (bl2) {
            for (Map.Entry entry : this.cHy.entrySet()) {
                hir hir2 = (hir)entry.getValue();
                gms gms2 = (gms)hir2.fGI;
                JSlider jSlider2 = (JSlider)gms2.fGI;
                JLabel jLabel = (JLabel)gms2.fGJ;
                if (jSlider != jSlider2) {
                    float f3 = f2;
                    jSlider2.setValue((int)f3);
                    jLabel.setText(String.valueOf(f3));
                }
                fmy fmy2 = (fmy)entry.getKey();
                fmy2.ghU = f2;
            }
        }
    }

    private void b(JSlider jSlider, float f2) {
        boolean bl2 = this.cHF.isSelected();
        if (bl2) {
            for (Map.Entry entry : this.cHy.entrySet()) {
                hir hir2 = (hir)entry.getValue();
                gms gms2 = (gms)hir2.fGJ;
                JSlider jSlider2 = (JSlider)gms2.fGI;
                JLabel jLabel = (JLabel)gms2.fGJ;
                if (jSlider != jSlider2) {
                    float f3 = f2;
                    jSlider2.setValue((int)(f3 * 10.0f));
                    jLabel.setText(String.valueOf(f3));
                }
                fmy fmy2 = (fmy)entry.getKey();
                if (!hsj.bvJ().isDescendant(fmy2.ResourceType, lft.kZn)) continue;
                fmy2.exq = f2;
            }
        }
    }

    private void c(JSlider jSlider, float f2) {
        boolean bl2 = this.cHC.isSelected();
        if (bl2) {
            for (Map.Entry entry : this.cHy.entrySet()) {
                hir hir2 = (hir)entry.getValue();
                gms gms2 = (gms)hir2.fGK;
                JSlider jSlider2 = (JSlider)gms2.fGI;
                JLabel jLabel = (JLabel)gms2.fGJ;
                if (jSlider != jSlider2) {
                    float f3 = f2;
                    jSlider2.setValue((int)f3);
                    jLabel.setText(String.valueOf(f3));
                }
                fmy fmy2 = (fmy)entry.getKey();
                if (!hsj.bvJ().isDescendant(fmy2.ResourceType, lft.kZn)) continue;
                fmy2.ghT = f2;
            }
        }
    }

    private void TO() {
        block3: {
            try {
                this.cHv = this.cHw.cuR();
            }
            catch (iyg iyg2) {
                dkh.log("SFWeaponReachEditor", iyg2);
                if (s) break block3;
                throw new AssertionError();
            }
        }
        for (String string : this.cHv.keySet()) {
            fmy fmy2 = (fmy)this.cHv.get(string);
            hir hir2 = this.a(string, fmy2);
            this.cHy.put(fmy2, hir2);
        }
        this.cHL.setText(String.valueOf(this.cHw.cuQ()));
    }

    private void TP() {
        int n2 = JOptionPane.showConfirmDialog(this, "Do you want to save the changes?", "Save Weapon Reach Map.", 1);
        if (n2 == 0) {
            float f2 = Float.parseFloat(this.cHL.getText());
            this.cHx.a(this.cHv, f2);
        }
    }

    private hir a(String string, fmy fmy2) {
        float f2 = fmy2.ghT;
        float f3 = fmy2.ghU;
        float f4 = fmy2.exq;
        boolean bl2 = hsj.bvJ().isDescendant(fmy2.ResourceType, lft.kZn);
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
        JLabel jLabel2 = new JLabel(String.valueOf(f4));
        jPanel4.setOpaque(false);
        jLabel2.setBorder(BorderFactory.createTitledBorder(""));
        jLabel2.setOpaque(false);
        JSlider jSlider = new JSlider();
        if (bl2) {
            jSlider.setOpaque(false);
            jSlider.setMinimum(0);
            jSlider.setMaximum(30);
            jSlider.setMajorTickSpacing(1);
            jSlider.setMinorTickSpacing(1);
            jSlider.setSnapToTicks(true);
            jSlider.addMouseListener(new aim(this, jSlider, jLabel2, string));
            jSlider.addKeyListener(new ail(this, jSlider, jLabel2, string));
        } else {
            jSlider.setEnabled(false);
            jSlider.setVisible(false);
            jLabel.setVisible(false);
            jLabel2.setVisible(false);
        }
        jPanel4.add((Component)jLabel, "West");
        jPanel4.add((Component)jSlider, "Center");
        String string2 = String.valueOf(f4 * 10.0f);
        string2 = string2.substring(0, string2.indexOf("."));
        jSlider.setValue(Integer.valueOf(string2));
        jSlider.revalidate();
        jPanel4.add((Component)jLabel2, "East");
        JPanel jPanel5 = new JPanel(new BorderLayout());
        JLabel jLabel3 = new JLabel(" Angle :");
        jLabel3.setForeground(Color.BLUE);
        JLabel jLabel4 = new JLabel(String.valueOf(f2));
        JSlider jSlider2 = new JSlider();
        if (bl2) {
            jSlider2.setOpaque(false);
            jSlider2.setValue(0);
            jSlider2.setMinimum(0);
            jSlider2.setMaximum(360);
            jSlider2.setMajorTickSpacing(5);
            jSlider2.setMinorTickSpacing(5);
            jSlider2.addMouseListener(new aik(this, jSlider2, jLabel4, string));
            jSlider2.addKeyListener(new chx(this, jSlider2, jLabel4, string));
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
        jSlider2.setValue((int)f2);
        jSlider2.revalidate();
        JPanel jPanel6 = new JPanel(new BorderLayout());
        jPanel6.setOpaque(false);
        JLabel jLabel5 = new JLabel(" Rank :");
        jLabel5.setForeground(Color.BLUE);
        JLabel jLabel6 = new JLabel(String.valueOf(f3));
        jLabel6.setBorder(BorderFactory.createTitledBorder(""));
        jLabel6.setOpaque(false);
        JSlider jSlider3 = new JSlider();
        jSlider3.setOpaque(false);
        jSlider3.setMinimum(0);
        jSlider3.setMaximum(80);
        jSlider3.setMajorTickSpacing(5);
        jSlider3.setMinorTickSpacing(5);
        jSlider3.addMouseListener(new cib(this, jSlider3, jLabel6, string));
        jSlider3.addKeyListener(new chy(this, jSlider3, jLabel6, string));
        jPanel6.add((Component)jLabel5, "West");
        jPanel6.add((Component)jSlider3, "Center");
        jSlider3.setValue((int)f3);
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
        jButton.addActionListener(new ciu(this, jPanel, string));
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel7, "East");
        this.cHu.add((Component)jPanel);
        this.cHu.revalidate();
        return new hir(new gms(jSlider3, jLabel6), new gms(jSlider, jLabel2), new gms(jSlider2, jLabel4));
    }

    private void ud() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Weapons");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Weapon");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new civ(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.ue();
        jScrollPane.getViewport().add(this.alN);
        jButton.addActionListener(new ciq(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.aks.getWidth() / 2, (int)this.aks.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void ue() {
        this.alO = new DefaultMutableTreeNode("Weapons");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), lft.lau);
            if (bl2) {
                this.b(this.alO, dux2, fcv3);
                break;
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), lft.kZw);
            if (bl2) {
                DefaultMutableTreeNode defaultMutableTreeNode2;
                if (dux2.d(fcv3) == null) {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                } else {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                    this.b(defaultMutableTreeNode2, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.alN = new JTree(defaultMutableTreeNode);
        this.alN.getSelectionModel().setSelectionMode(1);
    }

    static /* synthetic */ void a(bnt bnt2) {
        bnt2.TP();
    }

    static /* synthetic */ void b(bnt bnt2) {
        bnt2.ud();
    }

    static /* synthetic */ void c(bnt bnt2) {
        bnt2.TN();
    }

    static /* synthetic */ void a(bnt bnt2, float f2) {
        bnt2.df(f2);
    }

    static /* synthetic */ void a(bnt bnt2, int n2) {
        bnt2.iI(n2);
    }

    static /* synthetic */ Map d(bnt bnt2) {
        return bnt2.cHv;
    }

    static /* synthetic */ void a(bnt bnt2, JSlider jSlider, float f2) {
        bnt2.b(jSlider, f2);
    }

    static /* synthetic */ void b(bnt bnt2, JSlider jSlider, float f2) {
        bnt2.c(jSlider, f2);
    }

    static /* synthetic */ void c(bnt bnt2, JSlider jSlider, float f2) {
        bnt2.a(jSlider, f2);
    }

    static /* synthetic */ JTaskPaneGroup e(bnt bnt2) {
        return bnt2.cHu;
    }

    static /* synthetic */ JTree f(bnt bnt2) {
        return bnt2.alN;
    }

    static /* synthetic */ hir a(bnt bnt2, String string, fmy fmy2) {
        return bnt2.a(string, fmy2);
    }

    static /* synthetic */ Map g(bnt bnt2) {
        return bnt2.cHy;
    }
}

