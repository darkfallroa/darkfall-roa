// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.BadLocationException;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyleContext;

public class dyx
extends JPanel {
    private iae eKP = null;
    private JTextPane eKQ = null;
    private gdx eKR = null;
    private JScrollPane eKS = null;
    private Style[] eKT = null;

    public dyx(iae iae2) {
        this.eKP = iae2;
        this.init();
    }

    public iae axH() {
        return this.eKP;
    }

    public JTextPane axI() {
        return this.eKQ;
    }

    public gdx axJ() {
        return this.eKR;
    }

    public void axK() {
        try {
            this.eKR.replace(0, this.eKR.getLength(), "", null);
        }
        catch (BadLocationException badLocationException) {
            badLocationException.printStackTrace();
        }
    }

    public void b(bhp bhp2) {
        if (this.eKP.Mj() > bhp2.Mj()) {
            return;
        }
        if (this.eKP.bAl()) {
            this.eKR.a(bhp2.Mn() + "    ", this.eKT[8]);
        }
        if (this.eKP.bAm() || this.eKP.bAk()) {
            if (this.eKP.bAm()) {
                this.eKR.a(bhp2.Mk(), this.eKT[7]);
            }
            if (this.eKP.bAk()) {
                this.eKR.a("  " + bhp2.Ml(), this.eKT[7]);
            }
            this.eKR.a("  ", this.eKT[7]);
        }
        this.eKR.a("(" + dkh.etx[bhp2.Mj()] + ")  ", this.eKT[bhp2.Mj()]);
        this.eKR.a(bhp2.Mm(), this.eKT[bhp2.Mj()]);
        this.eKR.a(this.eKT[bhp2.Mj()]);
    }

    public void axL() {
        this.eKR.a(this.eKT[0]);
        this.eKR.vI(this.eKR.getLength());
        if (this.eKP.bAj()) {
            this.eKQ.scrollRectToVisible(new Rectangle(0, this.eKR.getLength(), this.eKS.getViewport().getWidth(), this.eKS.getViewport().getHeight()));
        }
    }

    private void axM() {
        Style style;
        this.eKT = new Style[9];
        this.eKT[7] = style = StyleContext.getDefaultStyleContext().getStyle("default");
        huv huv2 = this.eKP.bAg().bfV();
        Style style2 = this.eKQ.addStyle("DebugStyle", style);
        StyleConstants.setForeground(style2, huv2.iAo);
        StyleConstants.setFontSize(style2, 12);
        this.eKT[0] = style2;
        Style style3 = this.eKQ.addStyle("VerboseStyle", style);
        StyleConstants.setForeground(style3, huv2.iAp);
        StyleConstants.setFontSize(style3, 12);
        this.eKT[1] = style3;
        Style style4 = this.eKQ.addStyle("InfoStyle", style);
        StyleConstants.setForeground(style4, huv2.iAq);
        StyleConstants.setFontSize(style4, 12);
        this.eKT[2] = style4;
        Style style5 = this.eKQ.addStyle("NoticeStyle", style);
        StyleConstants.setForeground(style5, huv2.iAr);
        StyleConstants.setFontSize(style5, 12);
        this.eKT[3] = style5;
        Style style6 = this.eKQ.addStyle("WarningStyle", style);
        StyleConstants.setForeground(style6, huv2.iAs);
        StyleConstants.setFontSize(style6, 12);
        this.eKT[4] = style6;
        Style style7 = this.eKQ.addStyle("ErrorStyle", style);
        StyleConstants.setForeground(style7, huv2.iAt);
        StyleConstants.setFontSize(style7, 12);
        this.eKT[5] = style7;
        Style style8 = this.eKQ.addStyle("FatalStyle", style);
        StyleConstants.setForeground(style8, huv2.iAu);
        StyleConstants.setFontSize(style8, 12);
        this.eKT[6] = style8;
        Style style9 = this.eKQ.addStyle("LineNumberStyle", style);
        StyleConstants.setForeground(style9, huv2.iAw);
        StyleConstants.setFontSize(style9, 12);
        this.eKT[8] = style9;
    }

    private void init() {
        this.setBackground(this.eKP.bAg().bfV().iAv);
        this.eKQ = new JTextPane();
        this.eKQ.setBackground(this.eKP.bAg().bfV().iAx);
        this.eKR = new gdx();
        this.eKQ.setDocument(this.eKR);
        this.eKS = new JScrollPane(this.eKQ);
        this.axM();
        this.eKS.setVerticalScrollBarPolicy(20);
        this.eKS.setHorizontalScrollBarPolicy(30);
        this.eKS.setPreferredSize(new Dimension(500, 400));
        this.eKS.setMinimumSize(new Dimension(300, 300));
        GridBagLayout gridBagLayout = new GridBagLayout();
        this.setLayout(gridBagLayout);
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.anchor = 18;
        gridBagConstraints.fill = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        gridBagLayout.setConstraints(this.eKS, gridBagConstraints);
        this.add(this.eKS);
    }
}

