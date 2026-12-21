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

public class mvg
extends JFrame {
    private final int bnqz = 320;
    private final int bnra = 225;
    private final mvq bnrb;
    private JTextField bnrc;
    private JRadioButton bnrd;
    private JCheckBox bnre;
    private JCheckBox bnrf;
    mvz bnrg = null;
    private mvw bnrh = null;
    private List bnri = ner.rzj();

    public mvg(mvq mvq2) {
        this.bnrb = mvq2;
        this.rro();
        this.setSize(320, 225);
        this.setResizable(false);
        this.addWindowListener(new mvh(this));
    }

    public void aaa(mvz mvz2) {
        assert (mvz2 != null);
        assert (this.bnrg == null);
        this.bnrg = mvz2;
        this.bnrc.requestFocusInWindow();
        this.bnrc.selectAll();
        this.setVisible(true);
    }

    private void rro() {
        JPanel jPanel = new JPanel();
        this.setContentPane(jPanel);
        JLabel jLabel = new JLabel("Find");
        this.bnrc = new JTextField();
        this.bnrc.setEditable(true);
        this.bnrc.addKeyListener(new mvi(this));
        JButton jButton = new JButton("Find");
        jButton.setMinimumSize(new Dimension(100, 20));
        jButton.addActionListener(new mvj(this));
        JButton jButton2 = new JButton("Cancel");
        jButton2.setMinimumSize(new Dimension(100, 20));
        jButton2.addActionListener(new mvk(this));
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
        jPanel.add((Component)this.bnrc, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.rrp(), gridBagConstraints);
        gridBagConstraints.gridx = 2;
        jPanel.add((Component)this.rrq(), gridBagConstraints);
        gridBagConstraints.anchor = 12;
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
    }

    private JPanel rrp() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Direction"));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        this.bnrd = new JRadioButton("Forward");
        this.bnrd.setAlignmentX(0.0f);
        this.bnrd.setSelected(true);
        JRadioButton jRadioButton = new JRadioButton("Backward");
        jRadioButton.setAlignmentX(0.0f);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(this.bnrd);
        buttonGroup.add(jRadioButton);
        jPanel.add(this.bnrd);
        jPanel.add(jRadioButton);
        return jPanel;
    }

    private JPanel rrq() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Options"));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        this.bnre = new JCheckBox("Case Sensitive");
        this.bnre.setAlignmentX(0.0f);
        this.bnre.setSelected(false);
        this.bnrf = new JCheckBox("Wrap Search");
        this.bnrf.setAlignmentX(0.0f);
        this.bnrf.setSelected(true);
        jPanel.add(this.bnre);
        jPanel.add(this.bnrf);
        return jPanel;
    }

    void rrr() {
        mvw mvw2 = new mvw();
        mvw2.bntp = this.bnrc.getText();
        mvw2.bntq = this.bnrd.isSelected();
        mvw2.bntr = this.bnre.isSelected();
        mvw2.bnts = this.bnrf.isSelected();
        if (this.bnrh == null || !this.bnrh.aaa(mvw2)) {
            nhv.aav(0, "SFLogViewSearchDialog", "checkSearchConfig() NEW SEARCH  ......");
            this.bnrh = mvw2;
            this.rrt();
        } else {
            nhv.aav(0, "SFLogViewSearchDialog", "checkSearchConfig()  ......");
            SwingUtilities.invokeLater(new mvl(this));
        }
        nhv.aav(0, "SFLogViewSearchDialog", "checkSearchConfig() DotPosition=" + this.bnrg.rto().rti().getCaret().getDot());
    }

    private int abw(int n, boolean bl) {
        assert (n >= 0);
        assert (!this.bnri.isEmpty());
        if (bl) {
            int n2 = this.bnri.size();
            for (int i = 0; i < n2; ++i) {
                mvv mvv2 = (mvv)this.bnri.get(i);
                if (mvv2.bntn <= n) continue;
                nhv.aav(0, "SFLogViewSearchDialog", "getCurrentMatchIndex() Match for index=" + i + " CaretPosition=" + n + " Match.StartIndex=" + mvv2.bntn);
                return i;
            }
            nhv.aav(0, "SFLogViewSearchDialog", "getCurrentMatchIndex() No match.");
            return -1;
        }
        for (int i = this.bnri.size() - 1; i >= 0; --i) {
            mvv mvv3 = (mvv)this.bnri.get(i);
            if (mvv3.bnto >= n) continue;
            return i;
        }
        return -1;
    }

    synchronized void rrs() {
        StyledDocument styledDocument = (StyledDocument)this.bnrg.rto().rti().getDocument();
        int n = this.bnrg.rto().rti().getCaret().getDot();
        int n2 = styledDocument.getRootElements()[0].getElementIndex(n) + 1;
        int n3 = n + n2 - 1;
        int n4 = this.abw(n3, this.bnrh.bntq);
        nhv.aav(0, "SFLogViewSearchDialog", "highlightPatternMatch() CaretPosition=" + n + " StartPosition=" + n3 + " PatternMatchIndex=" + n4);
        if (n4 < 0 && this.bnrh.bnts) {
            n3 = this.bnrh.bntq ? 0 : this.bnrg.rto().rti().getText().length();
            nhv.aav(0, "SFLogViewSearchDialog", "highlightPatternMatch() Wrapped StartPosition=" + n3);
            n4 = this.abw(n3, this.bnrh.bntq);
        }
        if (n4 < 0) {
            nhv.aav(0, "SFLogViewSearchDialog", "highlightPatternMatch() No match was found.");
            return;
        }
        mvv mvv2 = (mvv)this.bnri.get(n4);
        n2 = styledDocument.getRootElements()[0].getElementIndex(mvv2.bntn) + 1;
        nhv.aav(0, "SFLogViewSearchDialog", "highlightPatternMatch() Showing: " + String.valueOf(mvv2) + " on line " + n2);
        Caret caret = this.bnrg.rto().rti().getCaret();
        nhv.aav(0, "SFLogViewSearchDialog", "highlightPatternMatch() CaretPosition before: " + caret.getDot());
        caret.setDot(mvv2.bntn - n2 + 1);
        caret.moveDot(mvv2.bnto - n2 + 1);
        nhv.aav(0, "SFLogViewSearchDialog", "highlightPatternMatch() CaretPosition after: " + caret.getDot());
    }

    private void rrt() {
        assert (this.bnrh != null);
        if (this.bnrh.bntp == null || this.bnrh.bntp.trim().equals("")) {
            return;
        }
        nhv.aav(0, "SFLogViewSearchDialog", "performSearch() SearchText='" + this.bnrh.bntp + "'");
        Pattern pattern = null;
        pattern = this.bnre.isSelected() ? Pattern.compile(this.bnrh.bntp) : Pattern.compile(this.bnrh.bntp, 2);
        this.bnri.clear();
        Matcher matcher = pattern.matcher(this.bnrg.rto().rti().getText());
        while (matcher.find()) {
            mvv mvv2 = new mvv(matcher.start(), matcher.end());
            this.bnri.add(mvv2);
        }
        if (!this.bnri.isEmpty()) {
            SwingUtilities.invokeLater(new mvm(this));
        }
    }
}

