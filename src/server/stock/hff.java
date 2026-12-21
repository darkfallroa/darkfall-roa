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
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.filechooser.FileFilter;
import org.jdesktop.layout.GroupLayout;

public class hff
extends JDialog {
    private JButton akz;
    private JButton akA;
    private JLabel dv;
    private JList aJu;
    private JPanel tV;
    private JScrollPane tZ;

    public hff(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.akA = new JButton();
        this.akz = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Blacklisted Objects");
        this.dv.setText("Blacklisted Objects:");
        this.aJu.setModel(new dno(this));
        this.aJu.addListSelectionListener(new dnf(this));
        this.tZ.setViewportView(this.aJu);
        this.akA.setText("Remove Object(s)");
        this.akA.addActionListener(new dni(this));
        this.akz.setText("Add Object(s)");
        this.akz.addActionListener(new dnr(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.tZ, -1, 294, Short.MAX_VALUE).add(1, (Component)this.dv, -1, 294, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.akA).addPreferredGap(0, 76, Short.MAX_VALUE).add((Component)this.akz))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.dv).addPreferredGap(0).add((Component)this.tZ, -1, 333, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.akA).add((Component)this.akz)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void a(ListSelectionEvent listSelectionEvent) {
        dkh.c(0, this.getClass().getSimpleName(), "listValueChanged() : Changed!");
    }

    private void aE(ActionEvent actionEvent) {
        this.bpu();
    }

    private void aD(ActionEvent actionEvent) {
        this.bpv();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new dnt());
    }

    private void it() {
        this.Qr();
    }

    private void Qr() {
        String[] stringArray = dvi.egH;
        if (stringArray == null) {
            try {
                dvi.awk();
            }
            catch (iyg iyg2) {
                iyg2.printStackTrace();
                return;
            }
            stringArray = dvi.egH;
        }
        this.aJu.setListData(stringArray);
    }

    private void bpu() {
        jtz[] jtzArray;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml/");
            jtzArray = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)jtzArray);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setMultiSelectionEnabled(true);
            krn2.setFileSelectionMode(2);
            n2 = krn2.showDialog(this, "Add To Blacklist");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtzArray = krn2.cft();
        if (jtzArray != null && n2 == 0) {
            for (jtz jtz2 : jtzArray) {
                String string = jtz2.getName();
                ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(dvi.egH));
                String string2 = "^" + string + "$";
                arrayList.add(string2);
                dvi.egH = arrayList.toArray(new String[arrayList.size()]);
                dvi.awj();
                this.Qr();
            }
        }
    }

    private void bpv() {
        String string = (String)this.aJu.getSelectedValue();
        if (string == null) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this, "Remove [" + string + "] from blacklist?", "Remove Object", 0);
        if (n2 == 1) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(dvi.egH));
        arrayList.remove(string);
        dvi.egH = arrayList.toArray(new String[arrayList.size()]);
        dvi.awj();
    }

    static /* synthetic */ void a(hff hff2, ListSelectionEvent listSelectionEvent) {
        hff2.a(listSelectionEvent);
    }

    static /* synthetic */ void a(hff hff2, ActionEvent actionEvent) {
        hff2.aD(actionEvent);
    }

    static /* synthetic */ void b(hff hff2, ActionEvent actionEvent) {
        hff2.aE(actionEvent);
    }
}

