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

public class omf
extends JDialog {
    private JButton bojf;
    private JButton bwcz;
    private JList bwhn;
    private JPanel bwcf;
    private JScrollPane hzy;
    private String[] bxpb = null;
    private final String bxpc = "AttachPoint_";

    public omf(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Choose new attachpoint");
        this.bwhn.setModel(new omg(this));
        this.hzy.setViewportView(this.bwhn);
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new omh(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new omi(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 313, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0).add((Component)this.bojf))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hzy, -1, 562, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aar(ActionEvent actionEvent) {
        this.bxpb = null;
        this.dispose();
    }

    void aas(ActionEvent actionEvent) {
        this.tnh();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new omj());
    }

    private void tnh() {
        String[] stringArray = this.tni();
        int[] nArray = this.bwhn.getSelectedIndices();
        if (nArray != null && nArray.length != 0) {
            this.bxpb = new String[nArray.length];
            for (int i = 0; i < nArray.length; ++i) {
                this.bxpb[i] = stringArray[nArray[i]];
            }
        } else {
            this.bxpb = null;
        }
        this.dispose();
    }

    private void tes() {
        String[] stringArray = this.tni();
        String[] stringArray2 = new String[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            String string = stringArray[i];
            if (string.startsWith("AttachPoint_")) {
                string = string.substring("AttachPoint_".length());
            }
            stringArray2[i] = string;
        }
        this.bwhn.setListData(stringArray2);
        SwingUtil.installActions((JComponent)this.bwhn, (Action[])new Action[]{new ListFindAction(false), new ListFindAction(true)});
    }

    private String[] tni() {
        int n;
        String[] stringArray = afl.anb();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (n = 0; n < stringArray.length; ++n) {
            arrayList.add(stringArray[n]);
        }
        Collections.sort(arrayList);
        n = 0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            stringArray[n] = (String)iterator.next();
            ++n;
        }
        return stringArray;
    }

    public String[] tnj() {
        return this.bxpb;
    }
}

