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
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class ggg
extends JPanel {
    private JTextField fkA;
    private JTextField hjF;
    private JTextField hjG;
    private JCheckBox hjH;
    private JComboBox hjI;
    private JComboBox hjJ;
    private JButton hjK;
    private JButton hjL;
    private JButton hjM;
    private fwq Wu;
    private Color fAJ = Color.red;
    private Color ckW = Color.white;
    private String fAK = "";
    private cex hjN = null;
    private dux ResourceTree = hsj.bvJ();

    public ggg(fwq fwq2) {
        this.Wu = fwq2;
        this.init();
    }

    public String[] bdN() {
        String[] stringArray = new String[6];
        stringArray[0] = this.fkA.getText();
        stringArray[1] = this.hjF.getText();
        return stringArray;
    }

    public void s(String[] stringArray) {
        this.fkA.setText(stringArray[0]);
        this.hjF.setText(stringArray[1]);
        if (stringArray[0] == null || stringArray[0].trim().equals("")) {
            this.hjN = null;
            this.hjG.setText(null);
            this.hjH.setSelected(false);
            this.hjI.setSelectedItem(SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_NONE.name());
            this.hjJ.setSelectedItem(null);
        } else {
            this.hjN = (cex)this.ResourceTree.pi(this.ResourceTree.getType(stringArray[0]));
            assert (this.hjN != null);
            this.hjG.setText(this.hjN.kS().Name);
            this.hjH.setSelected(this.hjN.kT());
            this.hjI.setSelectedItem(this.hjN.acX().name());
            this.hjJ.setSelectedItem(this.hjN.zr().name());
        }
    }

    private void init() {
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)this.bdO(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        this.add((Component)this.bdP(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = 1;
        this.add((Component)new JPanel(), gridBagConstraints);
    }

    private JPanel bdO() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Resource Properties"));
        JLabel jLabel = new JLabel("Resource");
        this.fkA = new JTextField(20);
        this.fkA.setBackground(this.ckW);
        this.fkA.setEditable(true);
        JLabel jLabel2 = new JLabel("ParentResource");
        this.hjF = new JTextField(20);
        this.hjF.setBackground(this.ckW);
        this.hjF.setEditable(false);
        this.hjF.addMouseListener(new gtm(this));
        this.hjL = new JButton("Change ResourceName");
        this.hjL.addActionListener(new gti(this));
        this.hjM = new JButton("Move Resource");
        this.hjM.addActionListener(new gtj(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.hjL);
        jPanel2.add(this.hjM);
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
        jPanel.add((Component)this.fkA, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.hjF, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = 13;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel bdP() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("ResourceInfo Properties"));
        JLabel jLabel = new JLabel("TextureFileName");
        this.hjG = new JTextField(25);
        this.hjG.setBackground(this.ckW);
        this.hjG.setEditable(true);
        JLabel jLabel2 = new JLabel("HotActivatedAction");
        this.hjI = new JComboBox<String>(SFInventoryConstants$ActivatableActions.getActivatableActionNames());
        this.hjI.setBackground(this.ckW);
        this.hjI.setEditable(false);
        this.hjH = new JCheckBox("HotAccessible", false);
        this.hjH.setHorizontalTextPosition(2);
        JLabel jLabel3 = new JLabel("Layer");
        this.hjJ = new JComboBox<String>(SFPaperdollConstants$LayerTypes.getLayerNames());
        this.hjJ.setBackground(this.ckW);
        this.hjJ.setEditable(false);
        this.hjK = new JButton("Change Resource");
        this.hjK.addActionListener(new gth(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.hjK);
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
        jPanel.add((Component)this.hjG, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)this.hjH, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.hjI, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.hjJ, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = 13;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    static /* synthetic */ String a(ggg ggg2) {
        return ggg2.fAK;
    }

    static /* synthetic */ String a(ggg ggg2, String string) {
        ggg2.fAK = string;
        return ggg2.fAK;
    }

    static /* synthetic */ Color b(ggg ggg2) {
        return ggg2.ckW;
    }

    static /* synthetic */ JTextField c(ggg ggg2) {
        return ggg2.hjF;
    }

    static /* synthetic */ Color d(ggg ggg2) {
        return ggg2.fAJ;
    }

    static /* synthetic */ fwq e(ggg ggg2) {
        return ggg2.Wu;
    }

    static /* synthetic */ JTextField f(ggg ggg2) {
        return ggg2.fkA;
    }

    static /* synthetic */ JTextField g(ggg ggg2) {
        return ggg2.hjG;
    }

    static /* synthetic */ JCheckBox h(ggg ggg2) {
        return ggg2.hjH;
    }

    static /* synthetic */ JComboBox i(ggg ggg2) {
        return ggg2.hjI;
    }

    static /* synthetic */ JComboBox j(ggg ggg2) {
        return ggg2.hjJ;
    }

    static /* synthetic */ cex k(ggg ggg2) {
        return ggg2.hjN;
    }
}

