// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.LayoutManager;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import org.jdesktop.layout.GroupLayout;

public class phz
extends JInternalFrame {
    private JLabel icj;

    public phz() {
        this.cpz();
    }

    private void cpz() {
        this.icj = new JLabel();
        this.icj.setText("jLabel1");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.icj).addContainerGap(350, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.icj).addContainerGap(253, Short.MAX_VALUE)));
        this.pack();
    }
}

