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
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class myo
extends JPanel {
    private mxm bnxs = null;
    private JCheckBox boci;
    JCheckBox bocj;
    JComboBox bock;
    JComboBox bocl;
    JComboBox bocm;
    JComboBox bocn;
    JTextField boco;
    JTextField bocp;
    SFListItemTree kps = SFGamelogicInfo.sbz();

    public myo(mxm mxm2) {
        this.bnxs = mxm2;
        this.ack();
    }

    private void ack() {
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
        this.add((Component)this.rwb(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.rwc(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel rwb() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Configure Attribute"));
        JLabel jLabel = new JLabel("AttributeName");
        this.bock = new JComboBox<String>(this.rwe());
        this.bock.setEditable(false);
        this.bock.addItemListener(new myp(this));
        JLabel jLabel2 = new JLabel("AttributeRelationName");
        this.bocl = new JComboBox<String>(this.rwf());
        this.bocl.setEditable(false);
        JLabel jLabel3 = new JLabel("AttributeValue");
        this.boco = new JTextField(30);
        this.boco.setEditable(true);
        this.boco.setText(null);
        JLabel jLabel4 = new JLabel("AddValue");
        this.bocj = new JCheckBox("", false);
        JButton jButton = new JButton("Send AttributeMessage");
        jButton.addActionListener(new myq(this));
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
        jPanel.add((Component)this.bock, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bocl, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.boco, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bocj, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rwc() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Configure SkillProperty"));
        JLabel jLabel = new JLabel("ServerSkill");
        this.boci = new JCheckBox("", false);
        JLabel jLabel2 = new JLabel("SkillName");
        this.bocm = new JComboBox<String>(this.rwg());
        this.bocm.setEditable(false);
        JLabel jLabel3 = new JLabel("PropertyName");
        this.bocn = new JComboBox<String>(this.rwh());
        this.bocn.setEditable(false);
        JLabel jLabel4 = new JLabel("PropertyValue");
        this.bocp = new JTextField(30);
        this.bocp.setEditable(true);
        this.bocp.setText(null);
        JButton jButton = new JButton("Send SkillMessage");
        jButton.addActionListener(new myr(this));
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
        jPanel.add((Component)this.boci, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bocm, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bocn, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bocp, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel rwd() {
        return null;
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

    private String[] rwf() {
        String[] stringArray = new String[]{"Plain", "Min", "Max", "MaxMax"};
        return stringArray;
    }

    private String[] rwg() {
        String[] stringArray = new String[]{"s_Archery", "s_Swordplay"};
        return stringArray;
    }

    private String[] rwh() {
        String[] stringArray = new String[]{"DelayTimerLength", "DurationTimerLength", "BlockingTimerLength"};
        return stringArray;
    }
}

