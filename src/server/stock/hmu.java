// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.EventQueue;
import java.awt.Frame;
import javax.swing.GroupLayout;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.LayoutStyle;
import javax.swing.SwingUtilities;

public class hmu
extends JDialog {
    private JTextArea ipI;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JProgressBar tY;
    private JScrollPane tZ;

    public hmu(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.tY = new JProgressBar();
        this.Nx = new JLabel();
        this.tZ = new JScrollPane();
        this.ipI = new JTextArea();
        this.setDefaultCloseOperation(2);
        this.setTitle("Preprocessing objects");
        this.dv.setText("Progress:");
        this.Nx.setText("Objects Processed");
        this.ipI.setColumns(20);
        this.ipI.setEditable(false);
        this.ipI.setRows(5);
        this.tZ.setViewportView(this.ipI);
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.tY, -1, 800, Short.MAX_VALUE).addComponent(this.dv).addComponent(this.Nx).addComponent(this.tZ, -1, 800, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tY, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tZ, -1, 361, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new jdu());
    }

    private void it() {
        this.a("preprocessing..", 0, 0);
    }

    private void a(String string, int n2, int n3) {
        this.tY.setString("");
        this.tY.setStringPainted(true);
        this.tY.setMinimum(0);
        this.tY.setMaximum(n2);
        if (n2 == 0) {
            this.tY.setIndeterminate(true);
        }
    }

    public void b(int n2, int n3, String string) {
        jdq jdq2 = new jdq(this, n2, n3, string);
        SwingUtilities.invokeLater(jdq2);
    }

    static /* synthetic */ JProgressBar a(hmu hmu2) {
        return hmu2.tY;
    }

    static /* synthetic */ JTextArea b(hmu hmu2) {
        return hmu2.ipI;
    }
}

