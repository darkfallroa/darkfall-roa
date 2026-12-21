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
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class hua
extends JPanel {
    private JTextField izE;
    private JTextField izF;
    private JButton izG;
    private JButton izH;
    private JTextField izI;
    private JTextField izJ;
    private JComboBox izK;
    private JComboBox izL;
    private JButton izM;
    private JButton izN;
    private JButton izO;
    private JTextField izP;
    private JComboBox izQ;
    private JButton izR;
    private JButton izS;
    private JButton izT;
    private fwq Wu;
    private Color fAJ = Color.red;
    private Color ckW = Color.white;
    private String fAK = "";

    public hua(fwq fwq2) {
        this.Wu = fwq2;
        this.init();
    }

    public void lz(boolean bl2) {
        this.izM.setEnabled(bl2);
        this.izN.setEnabled(!bl2);
        this.izO.setEnabled(!bl2);
    }

    public void lA(boolean bl2) {
        this.izR.setEnabled(bl2);
        this.izS.setEnabled(!bl2);
        this.izT.setEnabled(!bl2);
        this.fAK = "";
        this.izF.setBackground(this.ckW);
        this.izF.select(0, 0);
        this.Wu.jV(this.fAK);
    }

    public String[] bdN() {
        String[] stringArray = new String[]{this.izE.getText(), this.izF.getText(), (String)this.izK.getSelectedItem(), this.izI.getText(), (String)this.izL.getSelectedItem(), this.izJ.getText(), this.izP.getText(), (String)this.izQ.getSelectedItem()};
        return stringArray;
    }

    public void s(String[] stringArray) {
        this.izE.setText(stringArray[0]);
        this.izF.setText(stringArray[1]);
        this.izK.setSelectedItem(stringArray[2]);
        this.izI.setText(stringArray[3]);
        this.izL.setSelectedItem(stringArray[4]);
        this.izJ.setText(stringArray[5]);
        this.izP.setText(stringArray[6]);
        this.izQ.setSelectedItem(stringArray[7]);
    }

    public void by(Object[] objectArray) {
        String string = (String)this.izQ.getSelectedItem();
        DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.izQ.getModel();
        defaultComboBoxModel.removeAllElements();
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            defaultComboBoxModel.addElement(objectArray[i2]);
        }
        this.izQ.setSelectedItem(string);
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
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)this.bxm(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.bxn(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        this.add((Component)this.bxo(), gridBagConstraints);
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel bxm() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Function Properties"));
        JLabel jLabel = new JLabel("Function");
        this.izE = new JTextField(20);
        this.izE.setEditable(true);
        JLabel jLabel2 = new JLabel("ParentFunction");
        this.izF = new JTextField(20);
        this.izF.setBackground(this.ckW);
        this.izF.setEditable(false);
        this.izF.addMouseListener(new gy(this));
        this.izG = new JButton("Change FunctionName");
        this.izG.addActionListener(new hh(this));
        this.izH = new JButton("Move Function");
        this.izH.addActionListener(new hg(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.izG);
        jPanel2.add(this.izH);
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
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izE, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izF, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 0;
        gridBagConstraints.anchor = 13;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel bxn() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("ObjectFunction Mapping"));
        JLabel jLabel = new JLabel("ObjectType");
        this.izK = new JComboBox<String>(this.Wu.adf());
        this.izK.setBackground(this.ckW);
        this.izK.setEditable(false);
        this.izK.addItemListener(new he(this));
        JLabel jLabel2 = new JLabel("Function");
        this.izI = new JTextField(20);
        this.izI.setBackground(this.ckW);
        this.izI.setEditable(false);
        JLabel jLabel3 = new JLabel("FunctionObjectType");
        this.izL = new JComboBox<String>(SFFunctionConstants$FunctionObjectTypes.getFunctionObjectNames());
        this.izL.setBackground(this.ckW);
        this.izL.setEditable(false);
        JLabel jLabel4 = new JLabel("ReactionFunction");
        this.izJ = new JTextField(20);
        this.izJ.setBackground(this.ckW);
        this.izJ.setEditable(false);
        this.izJ.addMouseListener(new hc(this));
        this.izM = new JButton("Add Mapping");
        this.izM.addActionListener(new hl(this));
        this.izN = new JButton("Change Mapping");
        this.izN.addActionListener(new hk(this));
        this.izO = new JButton("Delete Mapping");
        this.izO.addActionListener(new hj(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.izM);
        jPanel2.add(this.izN);
        jPanel2.add(this.izO);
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
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izK, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izI, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izL, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izJ, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel bxo() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("FunctionAction Mapping"));
        JLabel jLabel = new JLabel("Function");
        this.izP = new JTextField(20);
        this.izP.setBackground(this.ckW);
        this.izP.setEditable(false);
        this.izP.addMouseListener(new hi(this));
        JLabel jLabel2 = new JLabel("Action");
        this.izQ = new JComboBox<Object>(this.Wu.aXt());
        this.izQ.setBackground(this.ckW);
        this.izQ.setEditable(false);
        this.izQ.addItemListener(new kug(this));
        this.izR = new JButton("Add Mapping");
        this.izR.addActionListener(new kuf(this));
        this.izS = new JButton("Change Mapping");
        this.izS.addActionListener(new kue(this));
        this.izT = new JButton("Delete Mapping");
        this.izT.addActionListener(new ktw(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.izR);
        jPanel2.add(this.izS);
        jPanel2.add(this.izT);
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
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izP, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.izQ, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    static /* synthetic */ String a(hua hua2) {
        return hua2.fAK;
    }

    static /* synthetic */ String a(hua hua2, String string) {
        hua2.fAK = string;
        return hua2.fAK;
    }

    static /* synthetic */ Color b(hua hua2) {
        return hua2.ckW;
    }

    static /* synthetic */ JTextField c(hua hua2) {
        return hua2.izF;
    }

    static /* synthetic */ Color d(hua hua2) {
        return hua2.fAJ;
    }

    static /* synthetic */ JTextField e(hua hua2) {
        return hua2.izJ;
    }

    static /* synthetic */ fwq f(hua hua2) {
        return hua2.Wu;
    }

    static /* synthetic */ JTextField g(hua hua2) {
        return hua2.izE;
    }

    static /* synthetic */ JComboBox h(hua hua2) {
        return hua2.izK;
    }

    static /* synthetic */ JTextField i(hua hua2) {
        return hua2.izI;
    }

    static /* synthetic */ JComboBox j(hua hua2) {
        return hua2.izL;
    }

    static /* synthetic */ JTextField k(hua hua2) {
        return hua2.izP;
    }

    static /* synthetic */ JComboBox l(hua hua2) {
        return hua2.izQ;
    }
}

