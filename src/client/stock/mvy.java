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

public class mvy
extends JPanel {
    private mvz bnrg = null;
    private JTextPane bnty = null;
    private mut bntz = null;
    private JScrollPane bnua = null;
    private Style[] bnub = null;

    public mvy(mvz mvz2) {
        this.bnrg = mvz2;
        this.ack();
    }

    public mvz rth() {
        return this.bnrg;
    }

    public JTextPane rti() {
        return this.bnty;
    }

    public mut rtj() {
        return this.bntz;
    }

    public void rtk() {
        try {
            this.bntz.replace(0, this.bntz.getLength(), "", null);
        }
        catch (BadLocationException badLocationException) {
            badLocationException.printStackTrace();
        }
    }

    public void aab(muv muv2) {
        if (this.bnrg.rtr() > muv2.rqy()) {
            return;
        }
        if (this.bnrg.rtu()) {
            this.bntz.aaa(muv2.rrc() + "    ", this.bnub[8]);
        }
        if (this.bnrg.rtv() || this.bnrg.rtt()) {
            if (this.bnrg.rtv()) {
                this.bntz.aaa(muv2.rqz(), this.bnub[7]);
            }
            if (this.bnrg.rtt()) {
                this.bntz.aaa("  " + muv2.rra(), this.bnub[7]);
            }
            this.bntz.aaa("  ", this.bnub[7]);
        }
        this.bntz.aaa("(" + nhv.btjb[muv2.rqy()] + ")  ", this.bnub[muv2.rqy()]);
        this.bntz.aaa(muv2.rrb(), this.bnub[muv2.rqy()]);
        this.bntz.aaa(this.bnub[muv2.rqy()]);
    }

    public void rtl() {
        this.bntz.aaa(this.bnub[0]);
        this.bntz.dve(this.bntz.getLength());
        if (this.bnrg.rts()) {
            this.bnty.scrollRectToVisible(new Rectangle(0, this.bntz.getLength(), this.bnua.getViewport().getWidth(), this.bnua.getViewport().getHeight()));
        }
    }

    private void rtm() {
        Style style;
        this.bnub = new Style[9];
        this.bnub[7] = style = StyleContext.getDefaultStyleContext().getStyle("default");
        mux mux2 = this.bnrg.rtn().rry();
        Style style2 = this.bnty.addStyle("DebugStyle", style);
        StyleConstants.setForeground(style2, mux2.bnlm);
        StyleConstants.setFontSize(style2, 12);
        this.bnub[0] = style2;
        Style style3 = this.bnty.addStyle("VerboseStyle", style);
        StyleConstants.setForeground(style3, mux2.bnln);
        StyleConstants.setFontSize(style3, 12);
        this.bnub[1] = style3;
        Style style4 = this.bnty.addStyle("InfoStyle", style);
        StyleConstants.setForeground(style4, mux2.bnlo);
        StyleConstants.setFontSize(style4, 12);
        this.bnub[2] = style4;
        Style style5 = this.bnty.addStyle("NoticeStyle", style);
        StyleConstants.setForeground(style5, mux2.bnlp);
        StyleConstants.setFontSize(style5, 12);
        this.bnub[3] = style5;
        Style style6 = this.bnty.addStyle("WarningStyle", style);
        StyleConstants.setForeground(style6, mux2.bnlq);
        StyleConstants.setFontSize(style6, 12);
        this.bnub[4] = style6;
        Style style7 = this.bnty.addStyle("ErrorStyle", style);
        StyleConstants.setForeground(style7, mux2.bnlr);
        StyleConstants.setFontSize(style7, 12);
        this.bnub[5] = style7;
        Style style8 = this.bnty.addStyle("FatalStyle", style);
        StyleConstants.setForeground(style8, mux2.bnls);
        StyleConstants.setFontSize(style8, 12);
        this.bnub[6] = style8;
        Style style9 = this.bnty.addStyle("LineNumberStyle", style);
        StyleConstants.setForeground(style9, mux2.bnlu);
        StyleConstants.setFontSize(style9, 12);
        this.bnub[8] = style9;
    }

    private void ack() {
        this.setBackground(this.bnrg.rtn().rry().bnlt);
        this.bnty = new JTextPane();
        this.bnty.setBackground(this.bnrg.rtn().rry().bnlv);
        this.bntz = new mut();
        this.bnty.setDocument(this.bntz);
        this.bnua = new JScrollPane(this.bnty);
        this.rtm();
        this.bnua.setVerticalScrollBarPolicy(20);
        this.bnua.setHorizontalScrollBarPolicy(30);
        this.bnua.setPreferredSize(new Dimension(500, 400));
        this.bnua.setMinimumSize(new Dimension(300, 300));
        GridBagLayout gridBagLayout = new GridBagLayout();
        this.setLayout(gridBagLayout);
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.anchor = 18;
        gridBagConstraints.fill = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        gridBagLayout.setConstraints(this.bnua, gridBagConstraints);
        this.add(this.bnua);
    }
}

