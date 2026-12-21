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

public class iry
extends JPanel {
    private JTextField jfb;
    private JTextField jfc;
    private JButton jfd;
    private JButton jfe;
    private JTextField jff;
    private JTextField jfg;
    private JButton jfh;
    private JButton jfi;
    private JButton jfj;
    private fwq Wu = null;
    private Color fAJ = Color.red;
    private Color ckW = Color.white;
    private String fAK = "";
    private dux dXA = hsj.bvF();

    public iry(fwq fwq2) {
        this.Wu = fwq2;
        this.init();
    }

    public void mr(boolean bl2) {
        this.jfh.setEnabled(bl2);
        this.jfi.setEnabled(!bl2);
        this.jfj.setEnabled(!bl2);
        this.fAK = "";
        this.jfc.setBackground(this.ckW);
        this.jfc.select(0, 0);
        this.Wu.jY(this.fAK);
    }

    public String[] bdN() {
        String[] stringArray = new String[]{this.jfb.getText(), this.jfc.getText(), this.jff.getText(), this.jfg.getText()};
        return stringArray;
    }

    public void s(String[] stringArray) {
        this.jfb.setText(stringArray[0]);
        this.jfc.setText(stringArray[1]);
        this.jff.setText(stringArray[2]);
        this.jfg.setText(stringArray[3]);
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
        this.add((Component)this.bII(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        this.add((Component)this.bIJ(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel bII() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Skill Properties"));
        JLabel jLabel = new JLabel("Skill");
        this.jfb = new JTextField(20);
        this.jfb.setEditable(true);
        JLabel jLabel2 = new JLabel("ParentSkill");
        this.jfc = new JTextField(20);
        this.jfc.setBackground(this.ckW);
        this.jfc.setEditable(false);
        this.jfc.addMouseListener(new aak(this));
        this.jfd = new JButton("Change SkillName");
        this.jfd.addActionListener(new aal(this));
        this.jfe = new JButton("Move Skill");
        this.jfe.addActionListener(new aai(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.jfd);
        jPanel2.add(this.jfe);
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
        jPanel.add((Component)this.jfb, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.jfc, gridBagConstraints);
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

    private JPanel bIJ() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("ActionSkill Mapping"));
        JLabel jLabel = new JLabel("Action");
        this.jff = new JTextField(20);
        this.jff.setBackground(this.ckW);
        this.jff.setEditable(false);
        this.jff.addMouseListener(new aaj(this));
        JLabel jLabel2 = new JLabel("Skill");
        this.jfg = new JTextField(20);
        this.jfg.setBackground(this.ckW);
        this.jfg.setEditable(false);
        this.jfg.addMouseListener(new aap(this));
        this.jfh = new JButton("Add Mapping");
        this.jfh.addActionListener(new aar(this));
        this.jfi = new JButton("Change Mapping");
        this.jfi.addActionListener(new aam(this));
        this.jfj = new JButton("Delete Mapping");
        this.jfj.addActionListener(new aao(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.jfh);
        jPanel2.add(this.jfi);
        jPanel2.add(this.jfj);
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
        jPanel.add((Component)this.jff, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.jfg, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    static /* synthetic */ String a(iry iry2) {
        return iry2.fAK;
    }

    static /* synthetic */ String a(iry iry2, String string) {
        iry2.fAK = string;
        return iry2.fAK;
    }

    static /* synthetic */ Color b(iry iry2) {
        return iry2.ckW;
    }

    static /* synthetic */ JTextField c(iry iry2) {
        return iry2.jfc;
    }

    static /* synthetic */ Color d(iry iry2) {
        return iry2.fAJ;
    }

    static /* synthetic */ fwq e(iry iry2) {
        return iry2.Wu;
    }

    static /* synthetic */ JTextField f(iry iry2) {
        return iry2.jfb;
    }

    static /* synthetic */ JTextField g(iry iry2) {
        return iry2.jff;
    }

    static /* synthetic */ JTextField h(iry iry2) {
        return iry2.jfg;
    }
}

