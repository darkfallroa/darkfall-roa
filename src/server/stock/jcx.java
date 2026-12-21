// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.IOException;
import javax.swing.JEditorPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class jcx
extends dqj {
    Dimension dP = new Dimension(300, 350);

    public jcx() {
        super(false);
        this.setClosable(true);
        this.setTitle("-Information-");
        this.setDefaultCloseOperation(2);
        this.bOC();
        this.setPreferredSize(this.dP);
        this.pack();
    }

    private void bOC() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JEditorPane jEditorPane = null;
        String string = "file://localhost/" + hip.igT + "xml-files/worldbuilder/buildlog.html";
        try {
            jEditorPane = new JEditorPane(string);
        }
        catch (IOException iOException) {
            return;
        }
        jEditorPane.setEditable(false);
        JScrollPane jScrollPane = new JScrollPane(jEditorPane);
        jPanel.add(jScrollPane);
        this.ezQ.add(jPanel);
    }
}

