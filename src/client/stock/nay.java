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
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class nay
extends JPanel {
    JTextField bojo;
    JTextField bojp;
    private JButton bojq;
    private JButton bojr;
    JTextField bojs;
    JTextField bojt;
    private JButton boju;
    private JButton bojv;
    private JButton bojw;
    mxm bnxs = null;
    Color bobm = Color.red;
    Color bobn = Color.white;
    String bobo = "";
    private SFListItemTree bdwa = SFGamelogicInfo.sbu();

    public nay(mxm mxm2) {
        this.bnxs = mxm2;
        this.ack();
    }

    public void bos(boolean bl) {
        this.boju.setEnabled(bl);
        this.bojv.setEnabled(!bl);
        this.bojw.setEnabled(!bl);
        this.bobo = "";
        this.bojp.setBackground(this.bobn);
        this.bojp.select(0, 0);
        this.bnxs.bpc(this.bobo);
    }

    public String[] rvx() {
        String[] stringArray = new String[]{this.bojo.getText(), this.bojp.getText(), this.bojs.getText(), this.bojt.getText()};
        return stringArray;
    }

    public void abx(String[] stringArray) {
        this.bojo.setText(stringArray[0]);
        this.bojp.setText(stringArray[1]);
        this.bojs.setText(stringArray[2]);
        this.bojt.setText(stringArray[3]);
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
        this.add((Component)this.rxr(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.rxs(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel rxr() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Skill Properties"));
        JLabel jLabel = new JLabel("Skill");
        this.bojo = new JTextField(20);
        this.bojo.setEditable(true);
        JLabel jLabel2 = new JLabel("ParentSkill");
        this.bojp = new JTextField(20);
        this.bojp.setBackground(this.bobn);
        this.bojp.setEditable(false);
        this.bojp.addMouseListener(new naz(this));
        this.bojq = new JButton("Change SkillName");
        this.bojq.addActionListener(new nba(this));
        this.bojr = new JButton("Move Skill");
        this.bojr.addActionListener(new nbb(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.bojq);
        jPanel2.add(this.bojr);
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
        jPanel.add((Component)this.bojo, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.bojp, gridBagConstraints);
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

    private JPanel rxs() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("ActionSkill Mapping"));
        JLabel jLabel = new JLabel("Action");
        this.bojs = new JTextField(20);
        this.bojs.setBackground(this.bobn);
        this.bojs.setEditable(false);
        this.bojs.addMouseListener(new nbc(this));
        JLabel jLabel2 = new JLabel("Skill");
        this.bojt = new JTextField(20);
        this.bojt.setBackground(this.bobn);
        this.bojt.setEditable(false);
        this.bojt.addMouseListener(new nbd(this));
        this.boju = new JButton("Add Mapping");
        this.boju.addActionListener(new nbe(this));
        this.bojv = new JButton("Change Mapping");
        this.bojv.addActionListener(new nbf(this));
        this.bojw = new JButton("Delete Mapping");
        this.bojw.addActionListener(new nbg(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.boju);
        jPanel2.add(this.bojv);
        jPanel2.add(this.bojw);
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
        jPanel.add((Component)this.bojs, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.bojt, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }
}

