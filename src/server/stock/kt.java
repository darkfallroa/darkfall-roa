// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.LayoutManager;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import org.jdesktop.layout.GroupLayout;

public class kt
extends JInternalFrame {
    private JLabel dv;

    public kt() {
        this.hf();
    }

    private void hf() {
        this.dv = new JLabel();
        this.dv.setText("jLabel1");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.dv).addContainerGap(350, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.dv).addContainerGap(253, Short.MAX_VALUE)));
        this.pack();
    }
}

