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

public class mi
extends JDialog {
    private JTextArea tS;
    private JTextArea tT;
    private JButton tU;
    private JLabel dv;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JProgressBar tY;
    private JScrollPane tZ;
    private JScrollPane ua;

    public mi(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
        this.tS.setFont(new Font("Tiresias PCFont Z", 1, 15));
        this.tT.setFont(new Font("Tiresias PCFont Z", 1, 13));
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.tS = new JTextArea();
        this.tW = new JPanel();
        this.tU = new JButton();
        this.dv = new JLabel();
        this.ua = new JScrollPane();
        this.tT = new JTextArea();
        this.tX = new JPanel();
        this.tY = new JProgressBar();
        this.setDefaultCloseOperation(2);
        this.setTitle("Results");
        this.tV.setBorder(BorderFactory.createTitledBorder("Result Info"));
        this.tS.setColumns(20);
        this.tS.setRows(5);
        this.tZ.setViewportView(this.tS);
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.tZ, -1, 729, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.tZ, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.tW.setBorder(BorderFactory.createTitledBorder("Result Log"));
        this.tU.setText("Close");
        this.tU.addActionListener(new fks(this));
        this.dv.setText("CTRL-I to search Result-text. CTRL-SHIFT-I for case insensitive search of Result text.");
        this.tT.setColumns(20);
        this.tT.setRows(5);
        this.ua.setViewportView(this.tT);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.ua, -1, 729, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.tU).addPreferredGap(0).add((Component)this.dv, -2, 521, -2))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.ua, -1, 308, Short.MAX_VALUE).addPreferredGap(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.tU).add((Component)this.dv)).addContainerGap()));
        this.tX.setBorder(BorderFactory.createTitledBorder("Progress"));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.tY, -1, 729, Short.MAX_VALUE).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.tY, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add((Component)this.tV, -1, -1, Short.MAX_VALUE).add((Component)this.tW, -1, -1, Short.MAX_VALUE).add(1, (Component)this.tX, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tV, -2, -1, -2).addPreferredGap(0).add((Component)this.tX, -2, -1, -2).addPreferredGap(0).add((Component)this.tW, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    private void a(ActionEvent actionEvent) {
        this.dispose();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new fkt());
    }

    public void ab(String string) {
        this.tT.setText(string);
    }

    public void ac(String string) {
        this.tS.setText(string);
    }

    private void it() {
        SwingUtil.installActions((JComponent)this.tT, (Action[])new Action[]{new TextComponentFindAction(false), new TextComponentFindAction(true)});
        this.tT.requestFocus();
        this.a("working..", 0, 0);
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
        fku fku2 = new fku(this, n2, n3, string);
        SwingUtilities.invokeLater(fku2);
    }

    static /* synthetic */ void a(mi mi2, ActionEvent actionEvent) {
        mi2.a(actionEvent);
    }

    static /* synthetic */ JProgressBar a(mi mi2) {
        return mi2.tY;
    }

    static /* synthetic */ JTextArea b(mi mi2) {
        return mi2.tT;
    }
}

