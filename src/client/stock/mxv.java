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

public class mxv
extends JPanel {
    JTextField boaw;
    JTextField boax;
    private JButton boay;
    private JButton boaz;
    JTextField boba;
    JTextField bobb;
    JComboBox bobc;
    JComboBox bobd;
    private JButton bobe;
    private JButton bobf;
    private JButton bobg;
    JTextField bobh;
    JComboBox bobi;
    private JButton bobj;
    private JButton bobk;
    private JButton bobl;
    mxm bnxs;
    Color bobm = Color.red;
    Color bobn = Color.white;
    String bobo = "";

    public mxv(mxm mxm2) {
        this.bnxs = mxm2;
        this.ack();
    }

    public void boq(boolean bl) {
        this.bobe.setEnabled(bl);
        this.bobf.setEnabled(!bl);
        this.bobg.setEnabled(!bl);
    }

    public void bor(boolean bl) {
        this.bobj.setEnabled(bl);
        this.bobk.setEnabled(!bl);
        this.bobl.setEnabled(!bl);
        this.bobo = "";
        this.boax.setBackground(this.bobn);
        this.boax.select(0, 0);
        this.bnxs.boz(this.bobo);
    }

    public String[] rvx() {
        String[] stringArray = new String[]{this.boaw.getText(), this.boax.getText(), (String)this.bobc.getSelectedItem(), this.boba.getText(), (String)this.bobd.getSelectedItem(), this.bobb.getText(), this.bobh.getText(), (String)this.bobi.getSelectedItem()};
        return stringArray;
    }

    public void abx(String[] stringArray) {
        this.boaw.setText(stringArray[0]);
        this.boax.setText(stringArray[1]);
        this.bobc.setSelectedItem(stringArray[2]);
        this.boba.setText(stringArray[3]);
        this.bobd.setSelectedItem(stringArray[4]);
        this.bobb.setText(stringArray[5]);
        this.bobh.setText(stringArray[6]);
        this.bobi.setSelectedItem(stringArray[7]);
    }

    public void ahl(Object[] objectArray) {
        String string = (String)this.bobi.getSelectedItem();
        DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.bobi.getModel();
        defaultComboBoxModel.removeAllElements();
        for (int i = 0; i < objectArray.length; ++i) {
            defaultComboBoxModel.addElement(objectArray[i]);
        }
        this.bobi.setSelectedItem(string);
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
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)this.rvy(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.rvz(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        this.add((Component)this.rwa(), gridBagConstraints);
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel rvy() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Function Properties"));
        JLabel jLabel = new JLabel("Function");
        this.boaw = new JTextField(20);
        this.boaw.setEditable(true);
        JLabel jLabel2 = new JLabel("ParentFunction");
        this.boax = new JTextField(20);
        this.boax.setBackground(this.bobn);
        this.boax.setEditable(false);
        this.boax.addMouseListener(new mxw(this));
        this.boay = new JButton("Change FunctionName");
        this.boay.addActionListener(new myb(this));
        this.boaz = new JButton("Move Function");
        this.boaz.addActionListener(new myc(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.boay);
        jPanel2.add(this.boaz);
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
        jPanel.add((Component)this.boaw, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.boax, gridBagConstraints);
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

    private JPanel rvz() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("ObjectFunction Mapping"));
        JLabel jLabel = new JLabel("ObjectType");
        this.bobc = new JComboBox<String>(this.bnxs.rvg());
        this.bobc.setBackground(this.bobn);
        this.bobc.setEditable(false);
        this.bobc.addItemListener(new myd(this));
        JLabel jLabel2 = new JLabel("Function");
        this.boba = new JTextField(20);
        this.boba.setBackground(this.bobn);
        this.boba.setEditable(false);
        JLabel jLabel3 = new JLabel("FunctionObjectType");
        this.bobd = new JComboBox<String>(SFFunctionConstants$FunctionObjectTypes.getFunctionObjectNames());
        this.bobd.setBackground(this.bobn);
        this.bobd.setEditable(false);
        JLabel jLabel4 = new JLabel("ReactionFunction");
        this.bobb = new JTextField(20);
        this.bobb.setBackground(this.bobn);
        this.bobb.setEditable(false);
        this.bobb.addMouseListener(new mye(this));
        this.bobe = new JButton("Add Mapping");
        this.bobe.addActionListener(new myf(this));
        this.bobf = new JButton("Change Mapping");
        this.bobf.addActionListener(new myg(this));
        this.bobg = new JButton("Delete Mapping");
        this.bobg.addActionListener(new myh(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.bobe);
        jPanel2.add(this.bobf);
        jPanel2.add(this.bobg);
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
        jPanel.add((Component)this.bobc, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.boba, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.bobd, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.bobb, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rwa() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("FunctionAction Mapping"));
        JLabel jLabel = new JLabel("Function");
        this.bobh = new JTextField(20);
        this.bobh.setBackground(this.bobn);
        this.bobh.setEditable(false);
        this.bobh.addMouseListener(new myi(this));
        JLabel jLabel2 = new JLabel("Action");
        this.bobi = new JComboBox<Object>(this.bnxs.rvi());
        this.bobi.setBackground(this.bobn);
        this.bobi.setEditable(false);
        this.bobi.addItemListener(new mxx(this));
        this.bobj = new JButton("Add Mapping");
        this.bobj.addActionListener(new mxy(this));
        this.bobk = new JButton("Change Mapping");
        this.bobk.addActionListener(new mxz(this));
        this.bobl = new JButton("Delete Mapping");
        this.bobl.addActionListener(new mya(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.bobj);
        jPanel2.add(this.bobk);
        jPanel2.add(this.bobl);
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
        jPanel.add((Component)this.bobh, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.bobi, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }
}

