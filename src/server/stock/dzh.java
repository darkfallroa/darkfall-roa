// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import org.jdesktop.layout.GroupLayout;
import skt.swing.SwingUtil;
import skt.swing.search.ListFindAction;

public class dzh
extends JDialog {
    private JButton Ns;
    private JButton Nv;
    private JList aJu;
    private JPanel tV;
    private JScrollPane tZ;
    private String[] eNw = null;
    private final String eNx = "AttachPoint_";

    public dzh(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Choose new attachpoint");
        this.aJu.setModel(new iqp(this));
        this.tZ.setViewportView(this.aJu);
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new iqo(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new iqr(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 313, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0).add((Component)this.Ns))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.tZ, -1, 562, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void d(ActionEvent actionEvent) {
        this.eNw = null;
        this.dispose();
    }

    private void c(ActionEvent actionEvent) {
        this.axZ();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new iqq());
    }

    private void axZ() {
        String[] stringArray = this.aya();
        int[] nArray = this.aJu.getSelectedIndices();
        if (nArray != null && nArray.length != 0) {
            this.eNw = new String[nArray.length];
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                this.eNw[i2] = stringArray[nArray[i2]];
            }
        } else {
            this.eNw = null;
        }
        this.dispose();
    }

    private void it() {
        String[] stringArray = this.aya();
        String[] stringArray2 = new String[stringArray.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string = stringArray[i2];
            if (string.startsWith("AttachPoint_")) {
                string = string.substring("AttachPoint_".length());
            }
            stringArray2[i2] = string;
        }
        this.aJu.setListData(stringArray2);
        SwingUtil.installActions((JComponent)this.aJu, (Action[])new Action[]{new ListFindAction(false), new ListFindAction(true)});
    }

    private String[] aya() {
        int n2;
        String[] stringArray = ezk.aKZ();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            arrayList.add(stringArray[n2]);
        }
        Collections.sort(arrayList);
        n2 = 0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            stringArray[n2] = (String)iterator.next();
            ++n2;
        }
        return stringArray;
    }

    public String[] ayb() {
        return this.eNw;
    }

    static /* synthetic */ void a(dzh dzh2, ActionEvent actionEvent) {
        dzh2.c(actionEvent);
    }

    static /* synthetic */ void b(dzh dzh2, ActionEvent actionEvent) {
        dzh2.d(actionEvent);
    }
}

