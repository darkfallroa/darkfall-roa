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

public class pnd
extends JDialog {
    JTextArea cata;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    JProgressBar bwii;
    private JScrollPane hzy;

    public pnd(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.bwii = new JProgressBar();
        this.ick = new JLabel();
        this.hzy = new JScrollPane();
        this.cata = new JTextArea();
        this.setDefaultCloseOperation(2);
        this.setTitle("Preprocessing objects");
        this.icj.setText("Progress:");
        this.ick.setText("Objects Processed");
        this.cata.setColumns(20);
        this.cata.setEditable(false);
        this.cata.setRows(5);
        this.hzy.setViewportView(this.cata);
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwii, -1, 800, Short.MAX_VALUE).addComponent(this.icj).addComponent(this.ick).addComponent(this.hzy, -1, 800, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwii, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hzy, -1, 361, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new pne());
    }

    private void tes() {
        this.aap("preprocessing..", 0, 0);
    }

    private void aap(String string, int n, int n2) {
        this.bwii.setString("");
        this.bwii.setStringPainted(true);
        this.bwii.setMinimum(0);
        this.bwii.setMaximum(n);
        if (n == 0) {
            this.bwii.setIndeterminate(true);
        }
    }

    public void aai(int n, int n2, String string) {
        png png2 = new png(this, n, n2, string);
        SwingUtilities.invokeLater(png2);
    }
}

