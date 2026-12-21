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
import spenefett.util.SFDarkfallConfig;

public class nyx
extends JDialog {
    private JButton bwhl;
    private JButton bwhm;
    private JLabel icj;
    private JList bwhn;
    private JPanel bwcf;
    private JScrollPane hzy;

    public nyx(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.bwhm = new JButton();
        this.bwhl = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Blacklisted Objects");
        this.icj.setText("Blacklisted Objects:");
        this.bwhn.setModel(new nyy(this));
        this.bwhn.addListSelectionListener(new nyz(this));
        this.hzy.setViewportView(this.bwhn);
        this.bwhm.setText("Remove Object(s)");
        this.bwhm.addActionListener(new nza(this));
        this.bwhl.setText("Add Object(s)");
        this.bwhl.addActionListener(new nzb(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.hzy, -1, 294, Short.MAX_VALUE).add(1, (Component)this.icj, -1, 294, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwhm).addPreferredGap(0, 76, Short.MAX_VALUE).add((Component)this.bwhl))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.icj).addPreferredGap(0).add((Component)this.hzy, -1, 333, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwhm).add((Component)this.bwhl)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aaa(ListSelectionEvent listSelectionEvent) {
        nhv.aav(0, this.getClass().getSimpleName(), "listValueChanged() : Changed!");
    }

    void aam(ActionEvent actionEvent) {
        this.tgc();
    }

    void aan(ActionEvent actionEvent) {
        this.tgd();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new nzc());
    }

    private void tes() {
        this.tgb();
    }

    private void tgb() {
        String[] stringArray = pxi.cbta;
        if (stringArray == null) {
            try {
                pxi.ugp();
            }
            catch (acf acf2) {
                acf2.printStackTrace();
                return;
            }
            stringArray = pxi.cbta;
        }
        this.bwhn.setListData(stringArray);
    }

    private void tgc() {
        lqo[] lqoArray;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml/");
            lqoArray = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)lqoArray);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setMultiSelectionEnabled(true);
            nwx2.setFileSelectionMode(2);
            n = nwx2.showDialog(this, "Add To Blacklist");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqoArray = nwx2.tfc();
        if (lqoArray != null && n == 0) {
            for (lqo lqo2 : lqoArray) {
                String string = lqo2.getName();
                ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(pxi.cbta));
                String string2 = "^" + string + "$";
                arrayList.add(string2);
                pxi.cbta = arrayList.toArray(new String[arrayList.size()]);
                pxi.ugo();
                this.tgb();
            }
        }
    }

    private void tgd() {
        String string = (String)this.bwhn.getSelectedValue();
        if (string == null) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this, "Remove [" + string + "] from blacklist?", "Remove Object", 0);
        if (n == 1) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(pxi.cbta));
        arrayList.remove(string);
        pxi.cbta = arrayList.toArray(new String[arrayList.size()]);
        pxi.ugo();
    }
}

