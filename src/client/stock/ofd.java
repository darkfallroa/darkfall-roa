// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;

public class ofd
extends nzd {
    private static final Dimension bwzi = new Dimension(600, 700);
    private List bwzj;
    private String SetName;
    private nya bwzk;

    public ofd(String string, List list) {
        super(false);
        this.SetName = string;
        this.bwzj = list;
        assert (this.bwzj != null) : "AnimationSetFrames is null!";
        this.setTitle("Animation Bone names for Set [" + this.SetName + "]");
        this.setPreferredSize(bwzi);
        this.setMinimumSize(bwzi);
        this.setClosable(true);
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.aaf(jPanel);
        this.bwhv.add((Component)jPanel3, "North");
        this.bwhv.add((Component)jPanel, "Center");
        this.bwhv.add((Component)jPanel2, "South");
    }

    private void aaf(JPanel jPanel) {
        ofg ofg2 = new ofg(this.bwzj);
        this.bwzk = new nya(ofg2);
        this.bwzk.setSelectionMode(0);
        JTableHeader jTableHeader = this.bwzk.getTableHeader();
        this.bwzk.setShowVerticalLines(true);
        this.bwzk.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        ofe ofe2 = new ofe(this);
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.bwzk.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
            tableColumnModel.getColumn(i).setCellRenderer(ofe2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.bwzk);
        jPanel.add(jScrollPane);
    }
}

