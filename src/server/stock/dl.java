// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JPanel;

public class dl
extends dqj {
    private frh fx = null;
    private Dimension dP = new Dimension(300, 600);
    private jtz fy = new jtz(hip.igT + "worldbuilder/vegetation/" + "region_material.xml");
    private JButton fz = new JButton("Set Mesh Edit Mode");
    private JButton fA = new JButton("Save Mesh");
    private lpf fB;
    private List fC;
    private gel fD;

    public dl() {
        super(false);
        this.setClosable(true);
        this.setPreferredSize(this.dP);
        this.fD = new gel(this);
        this.bX();
        this.setTitle("Mesh Material Editor");
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        this.a(jPanel3);
        this.fz.addActionListener(new ub(this));
        this.fz.setToolTipText("<HTML><B>Remember to Select the correct object before setting this mode!</B></HTML>");
        jPanel2.add(this.fz);
        this.fA.addActionListener(new ua(this));
        this.fA.setToolTipText("<HTML>Saves the edited Mesh</HTML>");
        jPanel2.add(this.fA);
        this.ezQ.add((Component)jPanel, "North");
        this.ezQ.add((Component)jPanel3, "Center");
        this.ezQ.add((Component)jPanel2, "South");
    }

    private void a(JPanel jPanel) {
        this.fC = this.bY();
        Object[] objectArray = new String[this.fC.size()];
        for (int i2 = 0; i2 < this.fC.size(); ++i2) {
            gsa gsa2 = (gsa)this.fC.get(i2);
            objectArray[i2] = gsa2.Bc();
            ++i2;
        }
        this.fB = new lpf(objectArray, "Textures", true);
        this.fB.b(this.fD);
        jPanel.add((Component)this.fB, "West");
    }

    private List bY() {
        hmn hmn2 = new hmn();
        return hmn2.aa(this.fy);
    }

    private void bZ() {
        if (this.fx != null) {
            gky gky2 = (gky)this.fx.g(4097);
            gky2.wu(40);
            gky2.c(act.agr);
            this.fx.a(gky2);
        } else {
            dkh.c(5, this.getClass().getName(), "sendMeshSaveMessage() : WBDesktop is null!!");
        }
    }

    public frh ca() {
        return this.fx;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(dl dl2) {
        dl2.bZ();
    }

    static /* synthetic */ lpf b(dl dl2) {
        return dl2.fB;
    }

    static /* synthetic */ List c(dl dl2) {
        return dl2.fC;
    }
}

