// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import org.jdesktop.layout.GroupLayout;
import skt.swing.SwingUtil;
import skt.swing.search.TextComponentFindAction;

public class nzh
extends JDialog {
    private JTextArea bwif;
    JTextArea bwig;
    private JButton bwcd;
    private JLabel icj;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    JProgressBar bwii;
    private JScrollPane hzy;
    private JScrollPane hzz;

    public nzh(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
        this.bwif.setFont(new Font("Tiresias PCFont Z", 1, 15));
        this.bwig.setFont(new Font("Tiresias PCFont Z", 1, 13));
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bwif = new JTextArea();
        this.bwcg = new JPanel();
        this.bwcd = new JButton();
        this.icj = new JLabel();
        this.hzz = new JScrollPane();
        this.bwig = new JTextArea();
        this.bwih = new JPanel();
        this.bwii = new JProgressBar();
        this.setDefaultCloseOperation(2);
        this.setTitle("Results");
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Result Info"));
        this.bwif.setColumns(20);
        this.bwif.setRows(5);
        this.hzy.setViewportView(this.bwif);
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hzy, -1, 729, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.hzy, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Result Log"));
        this.bwcd.setText("Close");
        this.bwcd.addActionListener(new nzi(this));
        this.icj.setText("CTRL-I to search Result-text. CTRL-SHIFT-I for case insensitive search of Result text.");
        this.bwig.setColumns(20);
        this.bwig.setRows(5);
        this.hzz.setViewportView(this.bwig);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.hzz, -1, 729, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwcd).addPreferredGap(0).add((Component)this.icj, -2, 521, -2))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.hzz, -1, 308, Short.MAX_VALUE).addPreferredGap(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwcd).add((Component)this.icj)).addContainerGap()));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Progress"));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bwii, -1, 729, Short.MAX_VALUE).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bwii, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bwih, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwcf, -2, -1, -2).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2).addPreferredGap(0).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void aah(ActionEvent actionEvent) {
        this.dispose();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new nzj());
    }

    public void bvl(String string) {
        this.bwig.setText(string);
    }

    public void bvm(String string) {
        this.bwif.setText(string);
    }

    private void tes() {
        SwingUtil.installActions((JComponent)this.bwig, (Action[])new Action[]{new TextComponentFindAction(false), new TextComponentFindAction(true)});
        this.bwig.requestFocus();
        this.aap("working..", 0, 0);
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
        nzk nzk2 = new nzk(this, n, n2, string);
        SwingUtilities.invokeLater(nzk2);
    }
}

