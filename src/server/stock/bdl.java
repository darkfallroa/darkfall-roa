// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class bdl
extends JPanel {
    private final String ckP = "CRAFTINGPANE";
    private final String ckQ = "ENCHANTINGPANE";
    private final String ckR = "INGREDIENTPANE";
    private final String ckS = "REQUIREDSKILLPANE";
    private final String ckT = "ENCHANTMENTCONFIGURATIONPANE";
    private fwq Wu = null;
    private JPanel ckU;
    private CardLayout ckV;
    private Color ckW = Color.WHITE;
    private JTextField ckX;
    private JTextField ckY;
    private JTextField ckZ;
    private JTextField cla;
    private JTextField clb;
    private JTextField clc;
    private JTextField cld;
    private JTextField cle;
    private JTextField clf;
    private JTextField clg;
    private JTextField clh;
    private JTextField cli;
    private JTextField clj;
    private JTextField clk;
    private JTextField cll;
    private JTextField clm;
    private JTextField cln;
    private JTextField clo;
    private JCheckBox clp;
    private JComboBox clq;
    private JComboBox clr;
    private JComboBox cls;
    private JComboBox clt;
    private JButton clu;
    private JButton clv;
    private JButton clw;
    private dux si = hsj.bvG();
    private dux ResourceTree = hsj.bvJ();
    private dux Xl = hsj.bvK();
    private Map clx = null;
    private aax cly = null;
    private fnj clz = null;
    private hou clA = null;
    private jhw clB = null;
    private atq clC = null;

    public bdl(fwq fwq2) {
        this.Wu = fwq2;
        this.init();
    }

    public void a(aax aax2) {
        this.cly = aax2;
        if (this.cly != null) {
            this.ckX.setText(this.cly.getResourceName());
            this.ckY.setText("" + this.cly.eo());
            this.ckZ.setText("" + this.cly.rm());
            this.cla.setText("" + this.cly.rn());
            this.clb.setText(this.cly.hQ());
        } else {
            this.ckX.setText(null);
            this.ckY.setText(null);
            this.ckZ.setText(null);
            this.cla.setText(null);
            this.clb.setText(null);
        }
        this.ckV.show(this.ckU, "CRAFTINGPANE");
    }

    public void a(fnj fnj2) {
    }

    public void a(atq atq2) {
        this.clC = atq2;
        if (this.clC != null) {
            this.clq.setSelectedItem(atq2.Ea());
            this.clr.setSelectedItem(atq2.Eb());
            switch (atq2.DW()) {
                case 1: {
                    this.cls.setSelectedItem(null);
                    this.clt.setSelectedItem(null);
                    this.cll.setText(atq2.getEffectName());
                    this.clm.setText(null);
                    this.cln.setText(atq2.getSkillName());
                    this.clo.setText("" + atq2.getEnchantmentMagnitude());
                    break;
                }
                case 2: {
                    this.cls.setSelectedItem(null);
                    this.clt.setSelectedItem(null);
                    this.cll.setText(null);
                    this.clm.setText(null);
                    this.cln.setText(atq2.getSkillName());
                    this.clo.setText("" + atq2.getEnchantmentMagnitude());
                    break;
                }
                case 3: {
                    this.cls.setSelectedItem(null);
                    this.clt.setSelectedItem(null);
                    this.cll.setText(null);
                    this.clm.setText(atq2.getResourceName());
                    this.cln.setText(null);
                    this.clo.setText("" + atq2.getEnchantmentMagnitude());
                    break;
                }
                case 4: {
                    this.cls.setSelectedItem(atq2.Ec());
                    this.clt.setSelectedItem(atq2.Ed());
                    this.cll.setText(null);
                    this.clm.setText(null);
                    this.cln.setText(null);
                    this.clo.setText("" + atq2.getEnchantmentMagnitude());
                    break;
                }
                case 5: {
                    this.cls.setSelectedItem(atq2.Ec());
                    this.clt.setSelectedItem(atq2.Ed());
                    this.cll.setText(null);
                    this.clm.setText(null);
                    this.cln.setText(null);
                    this.clo.setText("" + atq2.getEnchantmentMagnitude());
                    break;
                }
                case 6: {
                    this.cls.setSelectedItem(null);
                    this.clt.setSelectedItem(null);
                    this.cll.setText(null);
                    this.clm.setText(null);
                    this.cln.setText(atq2.getSkillName());
                    this.clo.setText(null);
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            this.hf(atq2.DW());
        } else {
            this.clq.setSelectedItem(null);
            this.cls.setSelectedItem(null);
            this.clt.setSelectedItem(null);
            this.cll.setText(null);
            this.clm.setText(null);
            this.cln.setText(null);
            this.clo.setText(null);
            this.hf(0);
        }
        this.ckV.show(this.ckU, "ENCHANTMENTCONFIGURATIONPANE");
    }

    public void a(hou hou2) {
        this.clA = hou2;
        if (this.clA != null) {
            this.clf.setText(this.clA.getResourceName());
            this.clg.setText("" + this.clA.jW);
            this.clh.setText("" + this.clA.itE);
        } else {
            this.clf.setText(null);
            this.clg.setText(null);
            this.clh.setText(null);
        }
        this.ckV.show(this.ckU, "INGREDIENTPANE");
    }

    public void c(jhw jhw2) {
        this.clB = jhw2;
        if (jhw2 != null) {
            this.cli.setText(this.clB.getSkillName());
            this.clj.setText("" + this.clB.SkillLevel);
            this.clk.setText("" + this.clB.iVx);
            this.clp.setSelected(this.clB.jAE);
        } else {
            this.cli.setText(null);
            this.clj.setText(null);
            this.clk.setText(null);
            this.clp.setSelected(false);
        }
        this.ckV.show(this.ckU, "REQUIREDSKILLPANE");
    }

    private void init() {
        this.ckV = new CardLayout();
        this.ckU = new JPanel();
        this.ckU.setLayout(this.ckV);
        this.ckU.add((Component)this.JI(), "CRAFTINGPANE");
        this.ckU.add((Component)this.JJ(), "INGREDIENTPANE");
        this.ckU.add((Component)this.JK(), "REQUIREDSKILLPANE");
        this.ckU.add((Component)this.JL(), "ENCHANTMENTCONFIGURATIONPANE");
        this.ckV.show(this.ckU, "CRAFTINGPANE");
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 1;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)this.ckU, gridBagConstraints);
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel JI() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("RecipeCrafting Properties"));
        JLabel jLabel = new JLabel("ResourceName");
        this.ckX = new JTextField(5);
        this.ckX.setBackground(this.ckW);
        this.ckX.setEditable(false);
        JLabel jLabel2 = new JLabel("Quantity");
        this.ckY = new JTextField(5);
        this.ckY.setBackground(this.ckW);
        this.ckY.setEditable(true);
        JLabel jLabel3 = new JLabel("Difficulty");
        this.ckZ = new JTextField(5);
        this.ckZ.setBackground(this.ckW);
        this.ckZ.setEditable(true);
        JLabel jLabel4 = new JLabel("DurationMultiplier");
        this.cla = new JTextField(5);
        this.cla.setBackground(this.ckW);
        this.cla.setEditable(true);
        JLabel jLabel5 = new JLabel("RequiredResourceName");
        this.clb = new JTextField(5);
        this.clb.setBackground(this.ckW);
        this.clb.setEditable(false);
        JButton jButton = new JButton("Set Resource");
        jButton.addActionListener(new jcv(this));
        JButton jButton2 = new JButton("Change Recipe");
        jButton2.addActionListener(new jct(this));
        JButton jButton3 = new JButton("Set RequiredResource");
        jButton3.addActionListener(new jcu(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)this.ckX, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.ckY, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.ckZ, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.cla, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        jPanel.add((Component)jLabel5, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)this.clb, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel JJ() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Ingredient Properties"));
        JLabel jLabel = new JLabel("ResourceName");
        this.clf = new JTextField(25);
        this.clf.setBackground(this.ckW);
        this.clf.setEditable(false);
        JLabel jLabel2 = new JLabel("Quantity");
        this.clg = new JTextField(5);
        this.clg.setBackground(this.ckW);
        this.clg.setEditable(true);
        JLabel jLabel3 = new JLabel("FractionLoss  ( Max=10.0 )");
        this.clh = new JTextField(5);
        this.clh.setBackground(this.ckW);
        this.clh.setEditable(true);
        JButton jButton = new JButton("Set SelectedResource");
        jButton.addActionListener(new jda(this));
        JButton jButton2 = new JButton("Change Ingredient");
        jButton2.addActionListener(new jdb(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.clf, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clg, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clh, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel JK() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("RequiredSkill Properties"));
        JLabel jLabel = new JLabel("SkillName");
        this.cli = new JTextField(25);
        this.cli.setBackground(this.ckW);
        this.cli.setEditable(false);
        JLabel jLabel2 = new JLabel("SkillLevel");
        this.clj = new JTextField(5);
        this.clj.setBackground(this.ckW);
        this.clj.setEditable(true);
        JLabel jLabel3 = new JLabel("InheritancePortion");
        this.clk = new JTextField(5);
        this.clk.setBackground(this.ckW);
        this.clk.setEditable(true);
        this.clp = new JCheckBox("UseInCraftingCheck", false);
        JButton jButton = new JButton("Set SelectedSkill");
        jButton.addActionListener(new jcw(this));
        JButton jButton2 = new JButton("Change RequiredSkill");
        jButton2.addActionListener(new jcy(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.cli, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clj, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clk, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clp, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel JL() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("EnchantmentConfiguration Properties"));
        JLabel jLabel = new JLabel("EnchantmentClassName");
        this.clq = new JComboBox<String>(huz.bxY());
        this.clq.setEditable(false);
        this.clq.setBackground(Color.white);
        this.clq.addItemListener(new jdm(this));
        JLabel jLabel2 = new JLabel("ItemClassName");
        this.clr = new JComboBox<String>(huz.bxZ());
        this.clr.setEditable(false);
        this.clr.setBackground(Color.white);
        JLabel jLabel3 = new JLabel("AttributeName");
        this.cls = new JComboBox<String>(this.getAttributeNames());
        this.cls.setEditable(false);
        this.cls.setBackground(Color.white);
        JLabel jLabel4 = new JLabel("AttributeRelationName");
        this.clt = new JComboBox<String>(nc.jW());
        this.clt.setEditable(false);
        this.clt.setBackground(Color.white);
        JLabel jLabel5 = new JLabel("EffectName");
        this.cll = new JTextField(25);
        this.cll.setBackground(this.ckW);
        this.cll.setEditable(false);
        JLabel jLabel6 = new JLabel("ResourceName");
        this.clm = new JTextField(25);
        this.clm.setBackground(this.ckW);
        this.clm.setEditable(false);
        JLabel jLabel7 = new JLabel("SkillName");
        this.cln = new JTextField(25);
        this.cln.setBackground(this.ckW);
        this.cln.setEditable(false);
        JLabel jLabel8 = new JLabel("EnchantmentMagnitude");
        this.clo = new JTextField(5);
        this.clo.setBackground(this.ckW);
        this.clo.setEditable(true);
        this.clu = new JButton("Set SelectedEffect");
        this.clu.addActionListener(new jdl(this));
        this.clv = new JButton("Set SelectedResource");
        this.clv.addActionListener(new bgl(this));
        this.clw = new JButton("Set SelectedSkill");
        this.clw.addActionListener(new bgf(this));
        JButton jButton = new JButton("Change Configuration");
        jButton.addActionListener(new bge(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.clu);
        jPanel2.add(this.clv);
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new FlowLayout());
        jPanel3.add(this.clw);
        jPanel3.add(jButton);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clq, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clr, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.cls, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clt, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel5, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.cll, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel6, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.clm, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel7, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.cln, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel8, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.clo, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)jPanel3, gridBagConstraints);
        return jPanel;
    }

    private void hf(int n2) {
        switch (n2) {
            case 1: {
                this.clu.setEnabled(true);
                this.clv.setEnabled(false);
                this.clw.setEnabled(true);
                break;
            }
            case 2: {
                this.clu.setEnabled(false);
                this.clv.setEnabled(false);
                this.clw.setEnabled(true);
                break;
            }
            case 3: {
                this.clu.setEnabled(false);
                this.clv.setEnabled(true);
                this.clw.setEnabled(false);
                break;
            }
            case 4: {
                this.clu.setEnabled(false);
                this.clv.setEnabled(false);
                this.clw.setEnabled(false);
                break;
            }
            case 5: {
                this.clu.setEnabled(false);
                this.clv.setEnabled(false);
                this.clw.setEnabled(false);
                break;
            }
            case 6: {
                this.clu.setEnabled(false);
                this.clv.setEnabled(false);
                this.clw.setEnabled(true);
                break;
            }
            default: {
                this.clu.setEnabled(true);
                this.clv.setEnabled(false);
                this.clw.setEnabled(true);
            }
        }
    }

    private String[] getAttributeNames() {
        ArrayList arrayList = kvs.cgy();
        Iterator iterator = nc.jX().values().iterator();
        emx emx2 = null;
        while (iterator.hasNext()) {
            emx2 = (emx)iterator.next();
            if (!nc.aZ(emx2.Type)) continue;
            arrayList.add(emx2.Name);
        }
        Collections.sort(arrayList);
        return arrayList.toArray(new String[arrayList.size()]);
    }

    private float dz(String string) {
        if (string == null || string.trim().equals("")) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(string);
        }
        catch (Exception exception) {
            return 0.0f;
        }
    }

    private int dA(String string) {
        if (string == null || string.trim().equals("")) {
            return 0;
        }
        try {
            return Integer.parseInt(string);
        }
        catch (Exception exception) {
            return 0;
        }
    }

    static /* synthetic */ fwq a(bdl bdl2) {
        return bdl2.Wu;
    }

    static /* synthetic */ JTextField b(bdl bdl2) {
        return bdl2.ckX;
    }

    static /* synthetic */ dux c(bdl bdl2) {
        return bdl2.ResourceTree;
    }

    static /* synthetic */ JTextField d(bdl bdl2) {
        return bdl2.ckY;
    }

    static /* synthetic */ int a(bdl bdl2, String string) {
        return bdl2.dA(string);
    }

    static /* synthetic */ JTextField e(bdl bdl2) {
        return bdl2.ckZ;
    }

    static /* synthetic */ float b(bdl bdl2, String string) {
        return bdl2.dz(string);
    }

    static /* synthetic */ JTextField f(bdl bdl2) {
        return bdl2.cla;
    }

    static /* synthetic */ JTextField g(bdl bdl2) {
        return bdl2.clb;
    }

    static /* synthetic */ aax h(bdl bdl2) {
        return bdl2.cly;
    }

    static /* synthetic */ JTextField i(bdl bdl2) {
        return bdl2.clf;
    }

    static /* synthetic */ JTextField j(bdl bdl2) {
        return bdl2.clg;
    }

    static /* synthetic */ JTextField k(bdl bdl2) {
        return bdl2.clh;
    }

    static /* synthetic */ hou l(bdl bdl2) {
        return bdl2.clA;
    }

    static /* synthetic */ JTextField m(bdl bdl2) {
        return bdl2.cli;
    }

    static /* synthetic */ dux n(bdl bdl2) {
        return bdl2.Xl;
    }

    static /* synthetic */ JTextField o(bdl bdl2) {
        return bdl2.clj;
    }

    static /* synthetic */ JTextField p(bdl bdl2) {
        return bdl2.clk;
    }

    static /* synthetic */ JCheckBox q(bdl bdl2) {
        return bdl2.clp;
    }

    static /* synthetic */ jhw r(bdl bdl2) {
        return bdl2.clB;
    }

    static /* synthetic */ JComboBox s(bdl bdl2) {
        return bdl2.clq;
    }

    static /* synthetic */ void a(bdl bdl2, int n2) {
        bdl2.hf(n2);
    }

    static /* synthetic */ JTextField t(bdl bdl2) {
        return bdl2.cll;
    }

    static /* synthetic */ JTextField u(bdl bdl2) {
        return bdl2.clm;
    }

    static /* synthetic */ JTextField v(bdl bdl2) {
        return bdl2.cln;
    }

    static /* synthetic */ JComboBox w(bdl bdl2) {
        return bdl2.clr;
    }

    static /* synthetic */ dux x(bdl bdl2) {
        return bdl2.si;
    }

    static /* synthetic */ JTextField y(bdl bdl2) {
        return bdl2.clo;
    }

    static /* synthetic */ atq z(bdl bdl2) {
        return bdl2.clC;
    }

    static /* synthetic */ JComboBox A(bdl bdl2) {
        return bdl2.cls;
    }

    static /* synthetic */ JComboBox B(bdl bdl2) {
        return bdl2.clt;
    }
}

