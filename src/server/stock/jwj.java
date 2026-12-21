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

class jwj
implements ActionListener {
    final /* synthetic */ JList gUS;
    final /* synthetic */ JTextPane jTf;
    final /* synthetic */ clw cFm;

    jwj(clw clw2, JList jList, JTextPane jTextPane) {
        this.cFm = clw2;
        this.gUS = jList;
        this.jTf = jTextPane;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.gUS.getSelectedIndex() != -1) {
            String string = clw.y(this.cFm) + this.gUS.getSelectedValue().toString() + clw.y(this.cFm) + " ";
            try {
                StyledDocument styledDocument = this.jTf.getStyledDocument();
                styledDocument.insertString(this.jTf.getCaretPosition(), string, null);
            }
            catch (BadLocationException badLocationException) {
                badLocationException.printStackTrace();
            }
        }
    }
}

