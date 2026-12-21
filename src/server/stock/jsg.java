// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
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

public class jsg
extends JPanel {
    private static final String jPl = hip.igT + "xml-files/server/persistence/";
    private static String[] jPm = null;
    private fwq Wu;
    private hcy jPn;
    private JComboBox jPo;
    private JTextField jPp;
    private JCheckBox jPq;
    private JCheckBox jPr;
    private JTextField jPs;
    private JTextField jPt;
    private JCheckBox jPu;
    private JTextField jPv;
    private String jPw;
    private String jPx;
    private String jPy;
    private String jPz;
    private String jPA;
    private String jPB;
    private String jPC;
    private String jPD;
    private String jPE;
    private String jPF;

    public jsg(fwq fwq2) {
        this.Wu = fwq2;
        try {
            jsn jsn2 = new jsn();
            jsn2.R();
        }
        catch (iyg iyg2) {
            dkh.log("SFXMLVerifierPropertyView", iyg2);
        }
        this.init();
    }

    private void init() {
        SFXMLVerifierPropertyView$OperationTypes[] sFXMLVerifierPropertyView$OperationTypesArray = SFXMLVerifierPropertyView$OperationTypes.values();
        jPm = new String[sFXMLVerifierPropertyView$OperationTypesArray.length];
        for (int i2 = 0; i2 < jPm.length; ++i2) {
            jsg.jPm[i2] = sFXMLVerifierPropertyView$OperationTypesArray[i2].name();
        }
        this.jPw = hip.igT + "xml-files/server/persistence/" + "skilltester" + "/";
        this.jPx = hip.igT + "xml-files/server/" + "skill_test" + "/";
        this.jPy = hip.igT + hip.iii;
        this.jPz = hip.igT + hip.iij;
        this.jPC = hip.igT + hip.iiF;
        this.jPA = hip.igT + "xml-files/client/resource/";
        this.jPB = hip.igT + "xml-files/server/resource/";
        this.jPD = hip.igT + "xml-files/server/resourcecontainers/monster inventory/";
        this.jPE = hip.igT + "xml-files/common/paperdoll/";
        this.jPF = hip.igT + "xml-files/server/resourcecontainers/shop inventory/";
        this.jPn = new hcy(false);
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
        this.add((Component)this.bUc(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.bdO(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        this.add((Component)this.bII(), gridBagConstraints);
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel bUc() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Verify files in directory"));
        JLabel jLabel = new JLabel("OperationTypes");
        this.jPo = new JComboBox<String>(jPm);
        this.jPo.setBackground(Color.white);
        this.jPo.addItemListener(new kva(this));
        JLabel jLabel2 = new JLabel("DirectoryName");
        this.jPp = new JTextField(25);
        this.jPp.setEditable(true);
        this.jPp.setText(this.jPB);
        this.jPq = new JCheckBox("Verify Only SubTypes", false);
        JButton jButton = new JButton("Select Directory");
        jButton.addActionListener(new kuz(this));
        JButton jButton2 = new JButton("Verify files");
        jButton2.addActionListener(new kuy(this));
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
        jPanel.add((Component)this.jPo, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.jPp, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)this.jPq, gridBagConstraints);
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel bdO() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Verify resource"));
        JLabel jLabel = new JLabel("ResourceName");
        this.jPt = new JTextField(25);
        this.jPt.setEditable(true);
        JLabel jLabel2 = new JLabel("DirectoryName");
        this.jPs = new JTextField(25);
        this.jPs.setEditable(true);
        this.jPr = new JCheckBox("Verify Backup Resource", true);
        this.jPr.addItemListener(new kuw(this));
        this.jPr.setSelected(false);
        JButton jButton = new JButton("Get Selected Resource");
        jButton.addActionListener(new kuu(this));
        JButton jButton2 = new JButton("Select ResourceFile");
        jButton2.addActionListener(new kut(this));
        JButton jButton3 = new JButton("Verify");
        jButton3.addActionListener(new kus(this));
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
        jPanel.add((Component)this.jPt, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.jPs, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)this.jPr, gridBagConstraints);
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel bII() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Verify skill"));
        JLabel jLabel = new JLabel("SkillName");
        this.jPv = new JTextField(25);
        this.jPv.setEditable(true);
        this.jPu = new JCheckBox("Use Test Skills", false);
        this.jPu.addItemListener(new kvi(this));
        JButton jButton = new JButton("Get Selected Skill");
        jButton.addActionListener(new kvh(this));
        JButton jButton2 = new JButton("Select SkillFile");
        jButton2.addActionListener(new avx(this));
        JButton jButton3 = new JButton("Verify");
        jButton3.addActionListener(new avd(this));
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
        jPanel.add((Component)this.jPv, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)this.jPu, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private String getDirectoryName() {
        String string = (String)this.jPo.getSelectedItem();
        SFXMLVerifierPropertyView$OperationTypes sFXMLVerifierPropertyView$OperationTypes = SFXMLVerifierPropertyView$OperationTypes.getOperationType(string);
        switch (sFXMLVerifierPropertyView$OperationTypes) {
            case VERIFY_RESOURCE_FILES: {
                return this.jPB;
            }
            case VERIFY_SKILL_FILES: {
                return this.jPy;
            }
            case VERIFY_SKILL_TEST_FILES: {
                return this.jPz;
            }
            case VERIFY_MONSTER_INVENTORY_FILES: {
                return this.jPD;
            }
            case VERIFY_VENDOR_SHOP_INVENTORY_FILES: {
                return this.jPF;
            }
            case VERIFY_OBJECTSTATEMANAGER_FILES: {
                return this.jPB;
            }
            case VERIFY_PAPERDOLLITEM_FILES: {
                return this.jPE;
            }
            case FIND_SUPERFLUOUS_FILES: {
                return "NULL";
            }
        }
        dkh.c(5, "SFXMLVerifierPropertyView", "getDirectoryName() Invalid operationtype found: " + (Object)((Object)sFXMLVerifierPropertyView$OperationTypes));
        return this.jPB;
    }

    static /* synthetic */ String a(jsg jsg2) {
        return jsg2.getDirectoryName();
    }

    static /* synthetic */ JTextField b(jsg jsg2) {
        return jsg2.jPp;
    }

    static /* synthetic */ JComboBox c(jsg jsg2) {
        return jsg2.jPo;
    }

    static /* synthetic */ JCheckBox d(jsg jsg2) {
        return jsg2.jPq;
    }

    static /* synthetic */ fwq e(jsg jsg2) {
        return jsg2.Wu;
    }

    static /* synthetic */ hcy f(jsg jsg2) {
        return jsg2.jPn;
    }

    static /* synthetic */ String g(jsg jsg2) {
        return jsg2.jPB;
    }

    static /* synthetic */ JCheckBox h(jsg jsg2) {
        return jsg2.jPr;
    }

    static /* synthetic */ JTextField i(jsg jsg2) {
        return jsg2.jPs;
    }

    static /* synthetic */ JTextField j(jsg jsg2) {
        return jsg2.jPt;
    }

    static /* synthetic */ String k(jsg jsg2) {
        return jsg2.jPw;
    }

    static /* synthetic */ String aCA() {
        return jPl;
    }

    static /* synthetic */ JCheckBox l(jsg jsg2) {
        return jsg2.jPu;
    }

    static /* synthetic */ JTextField m(jsg jsg2) {
        return jsg2.jPv;
    }

    static /* synthetic */ String n(jsg jsg2) {
        return jsg2.jPx;
    }

    static /* synthetic */ String o(jsg jsg2) {
        return jsg2.jPC;
    }
}

