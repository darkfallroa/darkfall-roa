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
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class myz
extends JPanel {
    private final String boec = "MaterialShaderPairPane";
    private final String boed = "MeshPane";
    private JTextField boee;
    private JTextField boef;
    private JPanel boeg;
    private CardLayout bnsf;
    JComboBox boeh;
    JTextField boei;
    JTextField boej;
    JTextField boek;
    private JButton boel;
    private JTextField boem;
    JTextField boen;
    JComboBox boeo;
    JComboBox boep;
    JComboBox boeq;
    private JButton boer;
    private String[] boes;
    private String[] boet;
    private String[] boeu;
    private String[] boev;
    mxm bnxs = null;
    private Color bobm = Color.red;
    private Color bobn = Color.white;
    private String bobo = "";
    cpj boew = null;
    SFMeshItem boex = null;
    private cpo boey = null;
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public myz(mxm mxm2) {
        this.bnxs = mxm2;
        this.ack();
    }

    public void aae(cpj cpj2) {
        this.boew = cpj2;
        if (this.boew != null) {
            this.boeh.setSelectedItem(this.boew.gre().name());
            this.boei.setText("" + this.boew.gra());
            this.boej.setText(this.boew.grf().grb()[0]);
            this.boek.setText(this.boew.grg().gtz());
        } else {
            this.boeh.setSelectedItem(null);
            this.boei.setText(null);
            this.boej.setText(null);
            this.boek.setText(null);
        }
        this.bnsf.show(this.boeg, "MaterialShaderPairPane");
    }

    public void aae(SFMeshItem sFMeshItem) {
        this.boex = sFMeshItem;
        if (this.boex != null) {
            String string = this.boex.grk().name();
            this.boem.setText(string);
            String string2 = this.boex.grp();
            this.boeo.setSelectedItem(string2);
            switch (this.boex.grk()) {
                case ATTACHED_MESHITEM: {
                    DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.boep.getModel();
                    defaultComboBoxModel.removeAllElements();
                    int n = this.boes.length;
                    for (int i = 0; i < n; ++i) {
                        defaultComboBoxModel.addElement(this.boes[i]);
                    }
                    cox cox2 = (cox)this.boex;
                    this.boep.setSelectedItem(cox2.gqm().name());
                    this.boeq.setSelectedItem(cox2.getAttachPointName());
                    this.boeq.setEnabled(true);
                    this.boen.setText(cox2.gqn());
                    this.boen.setEnabled(true);
                    break;
                }
                case DUMMY_MESHITEM: {
                    DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.boep.getModel();
                    defaultComboBoxModel.removeAllElements();
                    int n = this.boet.length;
                    for (int i = 0; i < n; ++i) {
                        defaultComboBoxModel.addElement(this.boet[i]);
                    }
                    cpd cpd2 = (cpd)this.boex;
                    this.boep.setSelectedItem(cpd2.gqw().name());
                    this.boeq.setSelectedItem(null);
                    this.boeq.setEnabled(false);
                    this.boen.setText(null);
                    this.boen.setEnabled(false);
                    break;
                }
                case SUBSET_MESHITEM: {
                    DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.boep.getModel();
                    defaultComboBoxModel.removeAllElements();
                    int n = this.boev.length;
                    for (int i = 0; i < n; ++i) {
                        defaultComboBoxModel.addElement(this.boev[i]);
                    }
                    cqb cqb2 = (cqb)this.boex;
                    this.boep.setSelectedItem(cqb2.gub().name());
                    this.boeq.setSelectedItem(null);
                    this.boeq.setEnabled(false);
                    this.boen.setText(cqb2.guc());
                    this.boen.setEnabled(true);
                    break;
                }
                default: {
                    nhv.aav(5, "SFXMLPaperDollPropertyView", "notifyMeshItemSelected() Invalid meshitemtype provided: " + String.valueOf((Object)this.boex.grk()));
                    assert (false);
                    return;
                }
            }
        } else {
            this.boem.setText(null);
            this.boeo.setSelectedItem(null);
            this.boep.setSelectedItem(null);
            this.boeq.setSelectedItem(null);
            this.boen.setText(null);
        }
        this.bnsf.show(this.boeg, "MeshPane");
    }

    public void aac(cpo cpo2) {
        this.boey = cpo2;
        if (this.boey != null) {
            this.boee.setText(this.boey.gsl());
            if (this.boey instanceof cpq) {
                cpq cpq2 = (cpq)this.boey;
                this.boef.setText(cpq2.dyz());
            } else {
                this.boef.setText(null);
            }
        } else {
            this.boee.setText(null);
            this.boef.setText(null);
        }
        this.bnsf.show(this.boeg, "MeshPane");
    }

    private void ack() {
        this.boes = SFPaperdollConstants$AttachedMeshPriorityLevels.getPriorityLevelNames();
        this.boet = SFPaperdollConstants$DummyMeshPriorityLevels.getPriorityLevelNames();
        this.boeu = SFPaperdollConstants$MaterialPriorityLevels.getPriorityLevelNames();
        this.boev = SFPaperdollConstants$SubsetMeshPriorityLevels.getPriorityLevelNames();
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
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)this.rwo(), gridBagConstraints);
        this.bnsf = new CardLayout();
        this.boeg = new JPanel();
        this.boeg.setLayout(this.bnsf);
        this.boeg.add((Component)this.rwp(), "MaterialShaderPairPane");
        this.boeg.add((Component)this.rwq(), "MeshPane");
        this.bnsf.show(this.boeg, "MaterialShaderPairPane");
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 2;
        this.add((Component)this.boeg, gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel rwo() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("PaperdollItem Properties"));
        JLabel jLabel = new JLabel("ResourceName");
        this.boee = new JTextField(20);
        this.boee.setBackground(this.bobn);
        this.boee.setEditable(false);
        JLabel jLabel2 = new JLabel("NPCName");
        this.boef = new JTextField(20);
        this.boef.setBackground(this.bobn);
        this.boef.setEditable(false);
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
        jPanel.add((Component)this.boee, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.boef, gridBagConstraints);
        return jPanel;
    }

    private JPanel rwp() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("MaterialShaderPair Properties"));
        JLabel jLabel = new JLabel("PriorityLevel");
        this.boeh = new JComboBox<String>(this.boeu);
        this.boeh.setBackground(this.bobn);
        this.boeh.setEditable(false);
        JLabel jLabel2 = new JLabel("MaterialID");
        this.boei = new JTextField(5);
        this.boei.setBackground(this.bobn);
        this.boei.setEditable(true);
        JLabel jLabel3 = new JLabel("TextureName");
        this.boej = new JTextField(25);
        this.boej.setBackground(this.bobn);
        this.boej.setEditable(true);
        JLabel jLabel4 = new JLabel("ShaderName");
        this.boek = new JTextField(25);
        this.boek.setBackground(this.bobn);
        this.boek.setEditable(true);
        this.boel = new JButton("Change MaterialShaderPair");
        this.boel.addActionListener(new mza(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.boel);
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
        jPanel.add((Component)this.boeh, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.boei, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.boej, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.boek, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rwq() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("MeshItem Properties"));
        JLabel jLabel = new JLabel("MeshItemType");
        this.boem = new JTextField(25);
        this.boem.setBackground(this.bobn);
        this.boem.setEditable(false);
        JLabel jLabel2 = new JLabel("SubsetID");
        this.boeo = new JComboBox<String>(SFPaperdollConstants.grx());
        this.boeo.setBackground(this.bobn);
        this.boeo.setEditable(false);
        JLabel jLabel3 = new JLabel("PriorityLevel");
        this.boep = new JComboBox();
        this.boep.setBackground(this.bobn);
        this.boep.setEditable(false);
        JLabel jLabel4 = new JLabel("AttachPointName");
        this.boeq = new JComboBox<String>(afl.anc());
        this.boeq.setBackground(this.bobn);
        this.boeq.setEditable(false);
        JLabel jLabel5 = new JLabel("FileName");
        this.boen = new JTextField(25);
        this.boen.setBackground(this.bobn);
        this.boen.setEditable(true);
        this.boer = new JButton("Change MeshItem");
        this.boer.addActionListener(new mzb(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.boer);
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
        jPanel.add((Component)this.boem, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.boeo, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.boep, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel5, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.boen, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.boeq, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }
}

