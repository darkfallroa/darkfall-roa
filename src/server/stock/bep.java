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

public class bep
extends dqj {
    private static final Dimension cnB = new Dimension(600, 700);
    private List cnC;
    private String SetName;
    private kws cnD;

    public bep(String string, List list) {
        super(false);
        this.SetName = string;
        this.cnC = list;
        assert (this.cnC != null) : "AnimationSetFrames is null!";
        this.setTitle("Animation Bone names for Set [" + this.SetName + "]");
        this.setPreferredSize(cnB);
        this.setMinimumSize(cnB);
        this.setClosable(true);
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.k(jPanel);
        this.ezQ.add((Component)jPanel3, "North");
        this.ezQ.add((Component)jPanel, "Center");
        this.ezQ.add((Component)jPanel2, "South");
    }

    private void k(JPanel jPanel) {
        kmv kmv2 = new kmv(this.cnC);
        this.cnD = new kws(kmv2);
        this.cnD.setSelectionMode(0);
        JTableHeader jTableHeader = this.cnD.getTableHeader();
        this.cnD.setShowVerticalLines(true);
        this.cnD.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        br br2 = new br(this);
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.cnD.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
            tableColumnModel.getColumn(i2).setCellRenderer(br2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cnD);
        jPanel.add(jScrollPane);
    }
}

