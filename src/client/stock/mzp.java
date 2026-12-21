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
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class mzp
extends JPanel {
    private final String bofv = "CRAFTINGPANE";
    private final String bofw = "ENCHANTINGPANE";
    private final String bofx = "INGREDIENTPANE";
    private final String bofy = "REQUIREDSKILLPANE";
    private final String bofz = "ENCHANTMENTCONFIGURATIONPANE";
    mxm bnxs = null;
    private JPanel boeg;
    private CardLayout bnsf;
    private Color bobn = Color.WHITE;
    JTextField boga;
    JTextField bogb;
    JTextField bogc;
    JTextField bogd;
    JTextField boge;
    private JTextField bogf;
    private JTextField bogg;
    private JTextField bogh;
    JTextField bogi;
    JTextField bogj;
    JTextField bogk;
    JTextField bogl;
    JTextField bogm;
    JTextField bogn;
    JTextField bogo;
    JTextField bogp;
    JTextField bogq;
    JTextField bogr;
    JCheckBox bogs;
    JComboBox bogt;
    JComboBox bogu;
    JComboBox bogv;
    JComboBox bogw;
    private JButton bogx;
    private JButton bogy;
    private JButton bogz;
    SFListItemTree caw = SFGamelogicInfo.sbv();
    SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    SFListItemTree kps = SFGamelogicInfo.sbz();
    private Map boha = null;
    deh bohb = null;
    private dei bohc = null;
    ddz bohd = null;
    dek bohe = null;
    azq bohf = null;

    public mzp(mxm mxm2) {
        this.bnxs = mxm2;
        this.ack();
    }

    public void aaj(deh deh2) {
        this.bohb = deh2;
        if (this.bohb != null) {
            this.boga.setText(this.bohb.igd());
            this.bogb.setText("" + this.bohb.byd());
            this.bogc.setText("" + this.bohb.ify());
            this.bogd.setText("" + this.bohb.ifz());
            this.boge.setText(this.bohb.ige());
        } else {
            this.boga.setText(null);
            this.bogb.setText(null);
            this.bogc.setText(null);
            this.bogd.setText(null);
            this.boge.setText(null);
        }
        this.bnsf.show(this.boeg, "CRAFTINGPANE");
    }

    public void aab(dei dei2) {
    }

    public void aab(azq azq2) {
        this.bohf = azq2;
        if (this.bohf != null) {
            this.bogt.setSelectedItem(azq2.chq());
            this.bogu.setSelectedItem(azq2.chr());
            switch (azq2.chn()) {
                case 1: {
                    this.bogv.setSelectedItem(null);
                    this.bogw.setSelectedItem(null);
                    this.bogo.setText(azq2.getEffectName());
                    this.bogp.setText(null);
                    this.bogq.setText(azq2.getSkillName());
                    this.bogr.setText("" + azq2.getEnchantmentMagnitude());
                    break;
                }
                case 2: {
                    this.bogv.setSelectedItem(null);
                    this.bogw.setSelectedItem(null);
                    this.bogo.setText(null);
                    this.bogp.setText(null);
                    this.bogq.setText(azq2.getSkillName());
                    this.bogr.setText("" + azq2.getEnchantmentMagnitude());
                    break;
                }
                case 3: {
                    this.bogv.setSelectedItem(null);
                    this.bogw.setSelectedItem(null);
                    this.bogo.setText(null);
                    this.bogp.setText(azq2.getResourceName());
                    this.bogq.setText(null);
                    this.bogr.setText("" + azq2.getEnchantmentMagnitude());
                    break;
                }
                case 4: {
                    this.bogv.setSelectedItem(azq2.chs());
                    this.bogw.setSelectedItem(azq2.cht());
                    this.bogo.setText(null);
                    this.bogp.setText(null);
                    this.bogq.setText(null);
                    this.bogr.setText("" + azq2.getEnchantmentMagnitude());
                    break;
                }
                case 5: {
                    this.bogv.setSelectedItem(azq2.chs());
                    this.bogw.setSelectedItem(azq2.cht());
                    this.bogo.setText(null);
                    this.bogp.setText(null);
                    this.bogq.setText(null);
                    this.bogr.setText("" + azq2.getEnchantmentMagnitude());
                    break;
                }
                case 6: {
                    this.bogv.setSelectedItem(null);
                    this.bogw.setSelectedItem(null);
                    this.bogo.setText(null);
                    this.bogp.setText(null);
                    this.bogq.setText(azq2.getSkillName());
                    this.bogr.setText(null);
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            this.dvu(azq2.chn());
        } else {
            this.bogt.setSelectedItem(null);
            this.bogv.setSelectedItem(null);
            this.bogw.setSelectedItem(null);
            this.bogo.setText(null);
            this.bogp.setText(null);
            this.bogq.setText(null);
            this.bogr.setText(null);
            this.dvu(0);
        }
        this.bnsf.show(this.boeg, "ENCHANTMENTCONFIGURATIONPANE");
    }

    public void aab(ddz ddz2) {
        this.bohd = ddz2;
        if (this.bohd != null) {
            this.bogi.setText(this.bohd.ifu());
            this.bogj.setText("" + this.bohd.gjm);
            this.bogk.setText("" + this.bohd.uao);
        } else {
            this.bogi.setText(null);
            this.bogj.setText(null);
            this.bogk.setText(null);
        }
        this.bnsf.show(this.boeg, "INGREDIENTPANE");
    }

    public void aad(dek dek2) {
        this.bohe = dek2;
        if (dek2 != null) {
            this.bogl.setText(this.bohe.igg());
            this.bogm.setText("" + this.bohe.SkillLevel);
            this.bogn.setText("" + this.bohe.ubr);
            this.bogs.setSelected(this.bohe.ubs);
        } else {
            this.bogl.setText(null);
            this.bogm.setText(null);
            this.bogn.setText(null);
            this.bogs.setSelected(false);
        }
        this.bnsf.show(this.boeg, "REQUIREDSKILLPANE");
    }

    private void ack() {
        this.bnsf = new CardLayout();
        this.boeg = new JPanel();
        this.boeg.setLayout(this.bnsf);
        this.boeg.add((Component)this.rxh(), "CRAFTINGPANE");
        this.boeg.add((Component)this.rxi(), "INGREDIENTPANE");
        this.boeg.add((Component)this.rxj(), "REQUIREDSKILLPANE");
        this.boeg.add((Component)this.rxk(), "ENCHANTMENTCONFIGURATIONPANE");
        this.bnsf.show(this.boeg, "CRAFTINGPANE");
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
        this.add((Component)this.boeg, gridBagConstraints);
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel rxh() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("RecipeCrafting Properties"));
        JLabel jLabel = new JLabel("ResourceName");
        this.boga = new JTextField(5);
        this.boga.setBackground(this.bobn);
        this.boga.setEditable(false);
        JLabel jLabel2 = new JLabel("Quantity");
        this.bogb = new JTextField(5);
        this.bogb.setBackground(this.bobn);
        this.bogb.setEditable(true);
        JLabel jLabel3 = new JLabel("Difficulty");
        this.bogc = new JTextField(5);
        this.bogc.setBackground(this.bobn);
        this.bogc.setEditable(true);
        JLabel jLabel4 = new JLabel("DurationMultiplier");
        this.bogd = new JTextField(5);
        this.bogd.setBackground(this.bobn);
        this.bogd.setEditable(true);
        JLabel jLabel5 = new JLabel("RequiredResourceName");
        this.boge = new JTextField(5);
        this.boge.setBackground(this.bobn);
        this.boge.setEditable(false);
        JButton jButton = new JButton("Set Resource");
        jButton.addActionListener(new mzq(this));
        JButton jButton2 = new JButton("Change Recipe");
        jButton2.addActionListener(new mzu(this));
        JButton jButton3 = new JButton("Set RequiredResource");
        jButton3.addActionListener(new mzv(this));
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
        jPanel.add((Component)this.boga, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bogb, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bogc, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bogd, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        jPanel.add((Component)jLabel5, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)this.boge, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rxi() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Ingredient Properties"));
        JLabel jLabel = new JLabel("ResourceName");
        this.bogi = new JTextField(25);
        this.bogi.setBackground(this.bobn);
        this.bogi.setEditable(false);
        JLabel jLabel2 = new JLabel("Quantity");
        this.bogj = new JTextField(5);
        this.bogj.setBackground(this.bobn);
        this.bogj.setEditable(true);
        JLabel jLabel3 = new JLabel("FractionLoss  ( Max=10.0 )");
        this.bogk = new JTextField(5);
        this.bogk.setBackground(this.bobn);
        this.bogk.setEditable(true);
        JButton jButton = new JButton("Set SelectedResource");
        jButton.addActionListener(new mzw(this));
        JButton jButton2 = new JButton("Change Ingredient");
        jButton2.addActionListener(new mzx(this));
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
        jPanel.add((Component)this.bogi, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogj, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogk, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rxj() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("RequiredSkill Properties"));
        JLabel jLabel = new JLabel("SkillName");
        this.bogl = new JTextField(25);
        this.bogl.setBackground(this.bobn);
        this.bogl.setEditable(false);
        JLabel jLabel2 = new JLabel("SkillLevel");
        this.bogm = new JTextField(5);
        this.bogm.setBackground(this.bobn);
        this.bogm.setEditable(true);
        JLabel jLabel3 = new JLabel("InheritancePortion");
        this.bogn = new JTextField(5);
        this.bogn.setBackground(this.bobn);
        this.bogn.setEditable(true);
        this.bogs = new JCheckBox("UseInCraftingCheck", false);
        JButton jButton = new JButton("Set SelectedSkill");
        jButton.addActionListener(new mzy(this));
        JButton jButton2 = new JButton("Change RequiredSkill");
        jButton2.addActionListener(new mzz(this));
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
        jPanel.add((Component)this.bogl, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogm, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogn, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogs, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rxk() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("EnchantmentConfiguration Properties"));
        JLabel jLabel = new JLabel("EnchantmentClassName");
        this.bogt = new JComboBox<String>(azs.chx());
        this.bogt.setEditable(false);
        this.bogt.setBackground(Color.white);
        this.bogt.addItemListener(new naa(this));
        JLabel jLabel2 = new JLabel("ItemClassName");
        this.bogu = new JComboBox<String>(azs.chy());
        this.bogu.setEditable(false);
        this.bogu.setBackground(Color.white);
        JLabel jLabel3 = new JLabel("AttributeName");
        this.bogv = new JComboBox<String>(this.rwe());
        this.bogv.setEditable(false);
        this.bogv.setBackground(Color.white);
        JLabel jLabel4 = new JLabel("AttributeRelationName");
        this.bogw = new JComboBox<String>(SFAttributeTypes.anw());
        this.bogw.setEditable(false);
        this.bogw.setBackground(Color.white);
        JLabel jLabel5 = new JLabel("EffectName");
        this.bogo = new JTextField(25);
        this.bogo.setBackground(this.bobn);
        this.bogo.setEditable(false);
        JLabel jLabel6 = new JLabel("ResourceName");
        this.bogp = new JTextField(25);
        this.bogp.setBackground(this.bobn);
        this.bogp.setEditable(false);
        JLabel jLabel7 = new JLabel("SkillName");
        this.bogq = new JTextField(25);
        this.bogq.setBackground(this.bobn);
        this.bogq.setEditable(false);
        JLabel jLabel8 = new JLabel("EnchantmentMagnitude");
        this.bogr = new JTextField(5);
        this.bogr.setBackground(this.bobn);
        this.bogr.setEditable(true);
        this.bogx = new JButton("Set SelectedEffect");
        this.bogx.addActionListener(new nab(this));
        this.bogy = new JButton("Set SelectedResource");
        this.bogy.addActionListener(new mzr(this));
        this.bogz = new JButton("Set SelectedSkill");
        this.bogz.addActionListener(new mzs(this));
        JButton jButton = new JButton("Change Configuration");
        jButton.addActionListener(new mzt(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.bogx);
        jPanel2.add(this.bogy);
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new FlowLayout());
        jPanel3.add(this.bogz);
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
        jPanel.add((Component)this.bogt, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogu, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogv, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogw, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel5, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bogo, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel6, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bogp, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel7, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bogq, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel8, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bogr, gridBagConstraints);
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

    void dvu(int n) {
        switch (n) {
            case 1: {
                this.bogx.setEnabled(true);
                this.bogy.setEnabled(false);
                this.bogz.setEnabled(true);
                break;
            }
            case 2: {
                this.bogx.setEnabled(false);
                this.bogy.setEnabled(false);
                this.bogz.setEnabled(true);
                break;
            }
            case 3: {
                this.bogx.setEnabled(false);
                this.bogy.setEnabled(true);
                this.bogz.setEnabled(false);
                break;
            }
            case 4: {
                this.bogx.setEnabled(false);
                this.bogy.setEnabled(false);
                this.bogz.setEnabled(false);
                break;
            }
            case 5: {
                this.bogx.setEnabled(false);
                this.bogy.setEnabled(false);
                this.bogz.setEnabled(false);
                break;
            }
            case 6: {
                this.bogx.setEnabled(false);
                this.bogy.setEnabled(false);
                this.bogz.setEnabled(true);
                break;
            }
            default: {
                this.bogx.setEnabled(true);
                this.bogy.setEnabled(false);
                this.bogz.setEnabled(true);
            }
        }
    }

    private String[] rwe() {
        ArrayList arrayList = ner.rzj();
        Iterator iterator = SFAttributeTypes.anx().values().iterator();
        afr afr2 = null;
        while (iterator.hasNext()) {
            afr2 = (afr)iterator.next();
            if (!SFAttributeTypes.adq(afr2.cbf)) continue;
            arrayList.add(afr2.cbg);
        }
        Collections.sort(arrayList);
        return arrayList.toArray(new String[arrayList.size()]);
    }

    float bpv(String string) {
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

    int bpw(String string) {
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
}

