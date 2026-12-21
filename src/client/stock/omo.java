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
import spenefett.util.SFDarkfallConfig;

public class omo
extends nzd {
    Dimension bwny = new Dimension(300, 350);

    public omo() {
        super(false);
        this.setClosable(true);
        this.setTitle("-Information-");
        this.setDefaultCloseOperation(2);
        this.tnl();
        this.setPreferredSize(this.bwny);
        this.pack();
    }

    private void tnl() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JEditorPane jEditorPane = null;
        String string = "file://localhost/" + SFDarkfallConfig.bprh + "xml-files/worldbuilder/buildlog.html";
        try {
            jEditorPane = new JEditorPane(string);
        }
        catch (IOException iOException) {
            return;
        }
        jEditorPane.setEditable(false);
        JScrollPane jScrollPane = new JScrollPane(jEditorPane);
        jPanel.add(jScrollPane);
        this.bwhv.add(jPanel);
    }
}

