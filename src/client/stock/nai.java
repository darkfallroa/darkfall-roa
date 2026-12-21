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
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class nai
extends JPanel {
    JTextField boig;
    JTextField boih;
    JTextField boii;
    JCheckBox boij;
    JComboBox boik;
    JComboBox boil;
    private JButton boim;
    private JButton boin;
    private JButton boio;
    mxm bnxs;
    Color bobm = Color.red;
    Color bobn = Color.white;
    String bobo = "";
    njb boip = null;
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public nai(mxm mxm2) {
        this.bnxs = mxm2;
        this.ack();
    }

    public String[] rvx() {
        String[] stringArray = new String[6];
        stringArray[0] = this.boig.getText();
        stringArray[1] = this.boih.getText();
        return stringArray;
    }

    public void abx(String[] stringArray) {
        this.boig.setText(stringArray[0]);
        this.boih.setText(stringArray[1]);
        if (stringArray[0] == null || stringArray[0].trim().equals("")) {
            this.boip = null;
            this.boii.setText(null);
            this.boij.setSelected(false);
            this.boik.setSelectedItem(SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_NONE.name());
            this.boil.setSelectedItem(null);
        } else {
            this.boip = (njb)this.ResourceTree.dxj(this.ResourceTree.arm(stringArray[0]));
            assert (this.boip != null);
            this.boii.setText(this.boip.fja().btxv);
            this.boij.setSelected(this.boip.ftt());
            this.boik.setSelectedItem(this.boip.sjd().name());
            this.boil.setSelectedItem(this.boip.fnn().name());
        }
    }

    private void ack() {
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
        this.add((Component)this.rxm(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        this.add((Component)this.rxn(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = 1;
        this.add((Component)new JPanel(), gridBagConstraints);
    }

    private JPanel rxm() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Resource Properties"));
        JLabel jLabel = new JLabel("Resource");
        this.boig = new JTextField(20);
        this.boig.setBackground(this.bobn);
        this.boig.setEditable(true);
        JLabel jLabel2 = new JLabel("ParentResource");
        this.boih = new JTextField(20);
        this.boih.setBackground(this.bobn);
        this.boih.setEditable(false);
        this.boih.addMouseListener(new naj(this));
        this.boin = new JButton("Change ResourceName");
        this.boin.addActionListener(new nak(this));
        this.boio = new JButton("Move Resource");
        this.boio.addActionListener(new nal(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.boin);
        jPanel2.add(this.boio);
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
        jPanel.add((Component)this.boig, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.boih, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = 13;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rxn() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("ResourceInfo Properties"));
        JLabel jLabel = new JLabel("TextureFileName");
        this.boii = new JTextField(25);
        this.boii.setBackground(this.bobn);
        this.boii.setEditable(true);
        JLabel jLabel2 = new JLabel("HotActivatedAction");
        this.boik = new JComboBox<String>(SFInventoryConstants$ActivatableActions.getActivatableActionNames());
        this.boik.setBackground(this.bobn);
        this.boik.setEditable(false);
        this.boij = new JCheckBox("HotAccessible", false);
        this.boij.setHorizontalTextPosition(2);
        JLabel jLabel3 = new JLabel("Layer");
        this.boil = new JComboBox<String>(SFPaperdollConstants$LayerTypes.getLayerNames());
        this.boil.setBackground(this.bobn);
        this.boil.setEditable(false);
        this.boim = new JButton("Change Resource");
        this.boim.addActionListener(new nam(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.boim);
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
        jPanel.add((Component)this.boii, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)this.boij, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.boik, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.boil, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = 13;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }
}

