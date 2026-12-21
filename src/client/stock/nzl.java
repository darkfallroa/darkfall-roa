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
import java.util.Iterator;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.event.ListSelectionEvent;
import org.jdesktop.layout.GroupLayout;

public class nzl
extends JDialog {
    private JButton bojf;
    private JButton bwio;
    private JButton bwcz;
    private JComboBox bwip;
    private JLabel icj;
    private JList bwhn;
    private JPanel bwcf;
    private JScrollPane hzy;
    private final String bwiq = "shader";
    private String bwir;
    private boolean bwis;

    public nzl(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.bwio = new JButton();
        this.bwip = new JComboBox();
        this.setDefaultCloseOperation(2);
        this.setTitle("Change Shader for object");
        this.icj.setText("Choose new Shader:");
        this.bwhn.setModel(new nzm(this));
        this.bwhn.addListSelectionListener(new nzn(this));
        this.hzy.setViewportView(this.bwhn);
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new nzo(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new nzp(this));
        this.bwio.setText("Exclude");
        this.bwio.addActionListener(new nzq(this));
        this.bwip.setModel(new DefaultComboBoxModel<String>(new String[]{"Show Normal Mesh Shaders", "Show Animated Mesh Shaders"}));
        this.bwip.addActionListener(new nzr(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.hzy, -1, 294, Short.MAX_VALUE).add(1, (Component)this.icj, -1, 294, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0).add((Component)this.bojf).addPreferredGap(0, 109, Short.MAX_VALUE).add((Component)this.bwio)).add(1, (Component)this.bwip, 0, 294, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.icj).addPreferredGap(0).add((Component)this.hzy, -1, 305, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwip, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf).add((Component)this.bwio)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aap(ActionEvent actionEvent) {
        if (this.bwip.getSelectedIndex() < 0) {
            return;
        }
        this.bwis = this.bwip.getSelectedIndex() != 0;
        this.tgb();
    }

    void aaa(ListSelectionEvent listSelectionEvent) {
        nhv.aav(0, this.getClass().getSimpleName(), "listValueChanged() : Changed!");
        this.bwir = "shader" + (String)this.bwhn.getSelectedValue();
    }

    void aaq(ActionEvent actionEvent) {
        this.tgh();
    }

    void aar(ActionEvent actionEvent) {
        this.bwir = null;
        this.dispose();
    }

    void aas(ActionEvent actionEvent) {
        this.dispose();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new nzs());
    }

    private void tes() {
        this.tgb();
    }

    private void tgb() {
        List list = pxw.ugt();
        ArrayList arrayList = ner.dwb(list.size());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            String string = ((String)iterator.next()).toLowerCase();
            if (!string.startsWith("shader")) {
                assert (false);
                continue;
            }
            string = string.substring("shader".length());
            if (this.bwis) {
                if (!string.startsWith("anim")) continue;
                arrayList.add(string);
                continue;
            }
            if (string.startsWith("anim")) continue;
            arrayList.add(string);
        }
        this.bwhn.setListData(arrayList.toArray());
    }

    private void tgh() {
        String string = "shader" + (String)this.bwhn.getSelectedValue();
        int n = JOptionPane.showConfirmDialog(this, "Exclude [" + string + "] from shader list?", "Exclude shader", 0);
        if (n == 1) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(pxw.cbta));
        String string2 = "^" + string + "$";
        arrayList.add(string2);
        pxw.cbta = arrayList.toArray(new String[arrayList.size()]);
        pxw.ugu();
        this.tgb();
    }

    public String tgi() {
        return this.bwir;
    }
}

