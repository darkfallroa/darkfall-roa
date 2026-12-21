// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JList;
import javax.swing.JTextPane;
import javax.swing.text.BadLocationException;
import javax.swing.text.StyledDocument;

class ptl
implements ActionListener {
    final /* synthetic */ JList cbmn;
    final /* synthetic */ JTextPane cbmo;
    final /* synthetic */ psb cbmp;

    ptl(psb psb2, JList jList, JTextPane jTextPane) {
        this.cbmp = psb2;
        this.cbmn = jList;
        this.cbmo = jTextPane;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.cbmn.getSelectedIndex() != -1) {
            String string = this.cbmp.cbkt + this.cbmn.getSelectedValue().toString() + this.cbmp.cbkt + " ";
            try {
                StyledDocument styledDocument = this.cbmo.getStyledDocument();
                styledDocument.insertString(this.cbmo.getCaretPosition(), string, null);
            }
            catch (BadLocationException badLocationException) {
                badLocationException.printStackTrace();
            }
        }
    }
}

