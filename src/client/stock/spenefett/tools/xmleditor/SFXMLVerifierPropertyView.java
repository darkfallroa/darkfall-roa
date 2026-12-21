// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.xmleditor;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView$OperationTypes;
import spenefett.util.SFDarkfallConfig;

public class SFXMLVerifierPropertyView
extends JPanel {
    public static final String boml = SFDarkfallConfig.bprh + "xml-files/server/persistence/";
    private static String[] bomm = null;
    public mxm bnxs;
    public ncf bomn;
    public JComboBox bomo;
    public JTextField bomp;
    public JCheckBox bomq;
    public JCheckBox bomr;
    public JTextField boms;
    public JTextField bomt;
    public JCheckBox bomu;
    public JTextField bomv;
    public String bomw;
    public String bomx;
    private String bomy;
    private String bomz;
    private String bona;
    public String bonb;
    public String bonc;
    private String bond;
    private String bone;
    private String bonf;

    public SFXMLVerifierPropertyView(mxm mxm2) {
        this.bnxs = mxm2;
        try {
            lww lww2 = new lww();
            lww2.qoa();
        }
        catch (acf acf2) {
            nhv.aad("SFXMLVerifierPropertyView", acf2);
        }
        this.ack();
    }

    private void ack() {
        SFXMLVerifierPropertyView$OperationTypes[] sFXMLVerifierPropertyView$OperationTypesArray = SFXMLVerifierPropertyView$OperationTypes.values();
        bomm = new String[sFXMLVerifierPropertyView$OperationTypesArray.length];
        for (int i = 0; i < bomm.length; ++i) {
            SFXMLVerifierPropertyView.bomm[i] = sFXMLVerifierPropertyView$OperationTypesArray[i].name();
        }
        this.bomw = SFDarkfallConfig.bprh + "xml-files/server/persistence/skilltester/";
        this.bomx = SFDarkfallConfig.bprh + "xml-files/server/skill_test/";
        this.bomy = SFDarkfallConfig.bprh + SFDarkfallConfig.bptx;
        this.bomz = SFDarkfallConfig.bprh + SFDarkfallConfig.bpty;
        this.bonc = SFDarkfallConfig.bprh + SFDarkfallConfig.bpuv;
        this.bona = SFDarkfallConfig.bprh + "xml-files/client/resource/";
        this.bonb = SFDarkfallConfig.bprh + "xml-files/server/resource/";
        this.bond = SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/monster inventory/";
        this.bone = SFDarkfallConfig.bprh + "xml-files/common/paperdoll/";
        this.bonf = SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/shop inventory/";
        this.bomn = new ncf(false);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)this.ryg(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.rxm(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        this.add((Component)this.rxr(), gridBagConstraints);
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel ryg() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Verify files in directory"));
        JLabel jLabel = new JLabel("OperationTypes");
        this.bomo = new JComboBox<String>(bomm);
        this.bomo.setBackground(Color.white);
        this.bomo.addItemListener(new nch(this));
        JLabel jLabel2 = new JLabel("DirectoryName");
        this.bomp = new JTextField(25);
        this.bomp.setEditable(true);
        this.bomp.setText(this.bonb);
        this.bomq = new JCheckBox("Verify Only SubTypes", false);
        JButton jButton = new JButton("Select Directory");
        jButton.addActionListener(new nck(this));
        JButton jButton2 = new JButton("Verify files");
        jButton2.addActionListener(new ncl(this));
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
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bomo, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.bomp, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)this.bomq, gridBagConstraints);
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rxm() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Verify resource"));
        JLabel jLabel = new JLabel("ResourceName");
        this.bomt = new JTextField(25);
        this.bomt.setEditable(true);
        JLabel jLabel2 = new JLabel("DirectoryName");
        this.boms = new JTextField(25);
        this.boms.setEditable(true);
        this.bomr = new JCheckBox("Verify Backup Resource", true);
        this.bomr.addItemListener(new ncm(this));
        this.bomr.setSelected(false);
        JButton jButton = new JButton("Get Selected Resource");
        jButton.addActionListener(new ncn(this));
        JButton jButton2 = new JButton("Select ResourceFile");
        jButton2.addActionListener(new nco(this));
        JButton jButton3 = new JButton("Verify");
        jButton3.addActionListener(new ncp(this));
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
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.bomt, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.boms, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)this.bomr, gridBagConstraints);
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rxr() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Verify skill"));
        JLabel jLabel = new JLabel("SkillName");
        this.bomv = new JTextField(25);
        this.bomv.setEditable(true);
        this.bomu = new JCheckBox("Use Test Skills", false);
        this.bomu.addItemListener(new ncq(this));
        JButton jButton = new JButton("Get Selected Skill");
        jButton.addActionListener(new ncr(this));
        JButton jButton2 = new JButton("Select SkillFile");
        jButton2.addActionListener(new nci(this));
        JButton jButton3 = new JButton("Verify");
        jButton3.addActionListener(new ncj(this));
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
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.bomv, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)this.bomu, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    public String bdx() {
        String string = (String)this.bomo.getSelectedItem();
        SFXMLVerifierPropertyView$OperationTypes sFXMLVerifierPropertyView$OperationTypes = SFXMLVerifierPropertyView$OperationTypes.getOperationType(string);
        switch (sFXMLVerifierPropertyView$OperationTypes.ordinal()) {
            case 0: {
                return this.bonb;
            }
            case 1: {
                return this.bomy;
            }
            case 2: {
                return this.bomz;
            }
            case 3: {
                return this.bond;
            }
            case 4: {
                return this.bonf;
            }
            case 5: {
                return this.bonb;
            }
            case 6: {
                return this.bone;
            }
            case 7: {
                return "NULL";
            }
        }
        nhv.aav(5, "SFXMLVerifierPropertyView", "getDirectoryName() Invalid operationtype found: " + String.valueOf((Object)sFXMLVerifierPropertyView$OperationTypes));
        return this.bonb;
    }
}

