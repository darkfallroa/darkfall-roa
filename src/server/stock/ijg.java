// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ijg
extends JPanel {
    private fwq Wu = null;
    private JCheckBox iTO;
    private JCheckBox iTP;
    private JComboBox iTQ;
    private JComboBox iTR;
    private JComboBox iTS;
    private JComboBox iTT;
    private JTextField iTU;
    private JTextField iTV;
    private dux Xl = hsj.bvK();

    public ijg(fwq fwq2) {
        this.Wu = fwq2;
        this.init();
    }

    private void init() {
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
        this.add((Component)this.bFe(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.bFf(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel bFe() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Configure Attribute"));
        JLabel jLabel = new JLabel("AttributeName");
        this.iTQ = new JComboBox<String>(this.getAttributeNames());
        this.iTQ.setEditable(false);
        this.iTQ.addItemListener(new lva(this));
        JLabel jLabel2 = new JLabel("AttributeRelationName");
        this.iTR = new JComboBox<String>(this.bFh());
        this.iTR.setEditable(false);
        JLabel jLabel3 = new JLabel("AttributeValue");
        this.iTU = new JTextField(30);
        this.iTU.setEditable(true);
        this.iTU.setText(null);
        JLabel jLabel4 = new JLabel("AddValue");
        this.iTP = new JCheckBox("", false);
        JButton jButton = new JButton("Send AttributeMessage");
        jButton.addActionListener(new lux(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new BorderLayout());
        jPanel2.add((Component)jButton, "East");
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.iTQ, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.iTR, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.iTU, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.iTP, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel bFf() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Configure SkillProperty"));
        JLabel jLabel = new JLabel("ServerSkill");
        this.iTO = new JCheckBox("", false);
        JLabel jLabel2 = new JLabel("SkillName");
        this.iTS = new JComboBox<String>(this.bFi());
        this.iTS.setEditable(false);
        JLabel jLabel3 = new JLabel("PropertyName");
        this.iTT = new JComboBox<String>(this.getPropertyNames());
        this.iTT.setEditable(false);
        JLabel jLabel4 = new JLabel("PropertyValue");
        this.iTV = new JTextField(30);
        this.iTV.setEditable(true);
        this.iTV.setText(null);
        JButton jButton = new JButton("Send SkillMessage");
        jButton.addActionListener(new luy(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new BorderLayout());
        jPanel2.add((Component)jButton, "East");
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.iTO, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.iTS, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.iTT, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.iTV, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel bFg() {
        return null;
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

    private String[] bFh() {
        String[] stringArray = new String[]{"Plain", "Min", "Max", "MaxMax"};
        return stringArray;
    }

    private String[] bFi() {
        String[] stringArray = new String[]{"s_Archery", "s_Swordplay"};
        return stringArray;
    }

    private String[] getPropertyNames() {
        String[] stringArray = new String[]{"DelayTimerLength", "DurationTimerLength", "BlockingTimerLength"};
        return stringArray;
    }

    static /* synthetic */ JComboBox a(ijg ijg2) {
        return ijg2.iTR;
    }

    static /* synthetic */ JComboBox b(ijg ijg2) {
        return ijg2.iTQ;
    }

    static /* synthetic */ JTextField c(ijg ijg2) {
        return ijg2.iTU;
    }

    static /* synthetic */ JCheckBox d(ijg ijg2) {
        return ijg2.iTP;
    }

    static /* synthetic */ JComboBox e(ijg ijg2) {
        return ijg2.iTS;
    }

    static /* synthetic */ dux f(ijg ijg2) {
        return ijg2.Xl;
    }

    static /* synthetic */ JComboBox g(ijg ijg2) {
        return ijg2.iTT;
    }

    static /* synthetic */ JTextField h(ijg ijg2) {
        return ijg2.iTV;
    }
}

