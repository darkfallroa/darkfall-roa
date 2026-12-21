// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.text.Caret;
import javax.swing.text.StyledDocument;

public class lbx
extends JFrame {
    private final int kUp = 320;
    private final int kUq = 225;
    private final gmu cJg;
    private JTextField kUr;
    private JRadioButton kUs;
    private JCheckBox kUt;
    private JCheckBox kUu;
    private iae eKP = null;
    private hvx kUv = null;
    private List kUw = kvs.cgy();

    public lbx(gmu gmu2) {
        this.cJg = gmu2;
        this.ckl();
        this.setSize(320, 225);
        this.setResizable(false);
        this.addWindowListener(new deq(this));
    }

    public void d(iae iae2) {
        assert (iae2 != null);
        assert (this.eKP == null);
        this.eKP = iae2;
        this.kUr.requestFocusInWindow();
        this.kUr.selectAll();
        this.setVisible(true);
    }

    private void ckl() {
        JPanel jPanel = new JPanel();
        this.setContentPane(jPanel);
        JLabel jLabel = new JLabel("Find");
        this.kUr = new JTextField();
        this.kUr.setEditable(true);
        this.kUr.addKeyListener(new den(this));
        JButton jButton = new JButton("Find");
        jButton.setMinimumSize(new Dimension(100, 20));
        jButton.addActionListener(new deo(this));
        JButton jButton2 = new JButton("Cancel");
        jButton2.setMinimumSize(new Dimension(100, 20));
        jButton2.addActionListener(new dff(this));
        JPanel jPanel2 = new JPanel(new GridLayout(1, 1, 4, 0));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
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
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.kUr, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.ckm(), gridBagConstraints);
        gridBagConstraints.gridx = 2;
        jPanel.add((Component)this.ckn(), gridBagConstraints);
        gridBagConstraints.anchor = 12;
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
    }

    private JPanel ckm() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Direction"));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        this.kUs = new JRadioButton("Forward");
        this.kUs.setAlignmentX(0.0f);
        this.kUs.setSelected(true);
        JRadioButton jRadioButton = new JRadioButton("Backward");
        jRadioButton.setAlignmentX(0.0f);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(this.kUs);
        buttonGroup.add(jRadioButton);
        jPanel.add(this.kUs);
        jPanel.add(jRadioButton);
        return jPanel;
    }

    private JPanel ckn() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Options"));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        this.kUt = new JCheckBox("Case Sensitive");
        this.kUt.setAlignmentX(0.0f);
        this.kUt.setSelected(false);
        this.kUu = new JCheckBox("Wrap Search");
        this.kUu.setAlignmentX(0.0f);
        this.kUu.setSelected(true);
        jPanel.add(this.kUt);
        jPanel.add(this.kUu);
        return jPanel;
    }

    private void cko() {
        hvx hvx2 = new hvx();
        hvx2.iCA = this.kUr.getText();
        hvx2.iCB = this.kUs.isSelected();
        hvx2.iCC = this.kUt.isSelected();
        hvx2.iCD = this.kUu.isSelected();
        if (this.kUv == null || !this.kUv.a(hvx2)) {
            dkh.c(0, "SFLogViewSearchDialog", "checkSearchConfig() NEW SEARCH  ......");
            this.kUv = hvx2;
            this.TN();
        } else {
            dkh.c(0, "SFLogViewSearchDialog", "checkSearchConfig()  ......");
            SwingUtilities.invokeLater(new dfh(this));
        }
        dkh.c(0, "SFLogViewSearchDialog", "checkSearchConfig() DotPosition=" + this.eKP.bAh().axI().getCaret().getDot());
    }

    private int U(int n2, boolean bl2) {
        assert (n2 >= 0);
        assert (!this.kUw.isEmpty());
        if (bl2) {
            int n3 = this.kUw.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                hrj hrj2 = (hrj)this.kUw.get(i2);
                if (hrj2.amQ <= n2) continue;
                dkh.c(0, "SFLogViewSearchDialog", "getCurrentMatchIndex() Match for index=" + i2 + " CaretPosition=" + n2 + " Match.StartIndex=" + hrj2.amQ);
                return i2;
            }
            dkh.c(0, "SFLogViewSearchDialog", "getCurrentMatchIndex() No match.");
            return -1;
        }
        for (int i3 = this.kUw.size() - 1; i3 >= 0; --i3) {
            hrj hrj3 = (hrj)this.kUw.get(i3);
            if (hrj3.ivy >= n2) continue;
            return i3;
        }
        return -1;
    }

    private synchronized void ckp() {
        StyledDocument styledDocument = (StyledDocument)this.eKP.bAh().axI().getDocument();
        int n2 = this.eKP.bAh().axI().getCaret().getDot();
        int n3 = styledDocument.getRootElements()[0].getElementIndex(n2) + 1;
        int n4 = n2 + n3 - 1;
        int n5 = this.U(n4, this.kUv.iCB);
        dkh.c(0, "SFLogViewSearchDialog", "highlightPatternMatch() CaretPosition=" + n2 + " StartPosition=" + n4 + " PatternMatchIndex=" + n5);
        if (n5 < 0 && this.kUv.iCD) {
            n4 = this.kUv.iCB ? 0 : this.eKP.bAh().axI().getText().length();
            dkh.c(0, "SFLogViewSearchDialog", "highlightPatternMatch() Wrapped StartPosition=" + n4);
            n5 = this.U(n4, this.kUv.iCB);
        }
        if (n5 < 0) {
            dkh.c(0, "SFLogViewSearchDialog", "highlightPatternMatch() No match was found.");
            return;
        }
        hrj hrj2 = (hrj)this.kUw.get(n5);
        n3 = styledDocument.getRootElements()[0].getElementIndex(hrj2.amQ) + 1;
        dkh.c(0, "SFLogViewSearchDialog", "highlightPatternMatch() Showing: " + hrj2 + " on line " + n3);
        Caret caret = this.eKP.bAh().axI().getCaret();
        dkh.c(0, "SFLogViewSearchDialog", "highlightPatternMatch() CaretPosition before: " + caret.getDot());
        caret.setDot(hrj2.amQ - n3 + 1);
        caret.moveDot(hrj2.ivy - n3 + 1);
        dkh.c(0, "SFLogViewSearchDialog", "highlightPatternMatch() CaretPosition after: " + caret.getDot());
    }

    private void TN() {
        assert (this.kUv != null);
        if (this.kUv.iCA == null || this.kUv.iCA.trim().equals("")) {
            return;
        }
        dkh.c(0, "SFLogViewSearchDialog", "performSearch() SearchText='" + this.kUv.iCA + "'");
        Pattern pattern = null;
        pattern = this.kUt.isSelected() ? Pattern.compile(this.kUv.iCA) : Pattern.compile(this.kUv.iCA, 2);
        this.kUw.clear();
        Matcher matcher = pattern.matcher(this.eKP.bAh().axI().getText());
        while (matcher.find()) {
            hrj hrj2 = new hrj(matcher.start(), matcher.end());
            this.kUw.add(hrj2);
        }
        if (!this.kUw.isEmpty()) {
            SwingUtilities.invokeLater(new dfc(this));
        }
    }

    static /* synthetic */ iae a(lbx lbx2, iae iae2) {
        lbx2.eKP = iae2;
        return lbx2.eKP;
    }

    static /* synthetic */ void a(lbx lbx2) {
        lbx2.cko();
    }

    static /* synthetic */ void b(lbx lbx2) {
        lbx2.ckp();
    }
}

