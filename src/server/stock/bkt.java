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

public class bkt
extends JDialog {
    private JButton Ns;
    private JButton cAx;
    private JButton Nv;
    private JComboBox cAy;
    private JLabel dv;
    private JList aJu;
    private JPanel tV;
    private JScrollPane tZ;
    private final String cAz = "shader";
    private String cAA;
    private boolean cAB;

    public bkt(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.cAx = new JButton();
        this.cAy = new JComboBox();
        this.setDefaultCloseOperation(2);
        this.setTitle("Change Shader for object");
        this.dv.setText("Choose new Shader:");
        this.aJu.setModel(new efy(this));
        this.aJu.addListSelectionListener(new efz(this));
        this.tZ.setViewportView(this.aJu);
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new efv(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new efx(this));
        this.cAx.setText("Exclude");
        this.cAx.addActionListener(new efs(this));
        this.cAy.setModel(new DefaultComboBoxModel<String>(new String[]{"Show Normal Mesh Shaders", "Show Animated Mesh Shaders"}));
        this.cAy.addActionListener(new eft(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.tZ, -1, 294, Short.MAX_VALUE).add(1, (Component)this.dv, -1, 294, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0).add((Component)this.Ns).addPreferredGap(0, 109, Short.MAX_VALUE).add((Component)this.cAx)).add(1, (Component)this.cAy, 0, 294, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.dv).addPreferredGap(0).add((Component)this.tZ, -1, 305, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.cAy, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns).add((Component)this.cAx)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void P(ActionEvent actionEvent) {
        if (this.cAy.getSelectedIndex() < 0) {
            return;
        }
        this.cAB = this.cAy.getSelectedIndex() != 0;
        this.Qr();
    }

    private void a(ListSelectionEvent listSelectionEvent) {
        dkh.c(0, this.getClass().getSimpleName(), "listValueChanged() : Changed!");
        this.cAA = "shader" + (String)this.aJu.getSelectedValue();
    }

    private void Q(ActionEvent actionEvent) {
        this.Qs();
    }

    private void d(ActionEvent actionEvent) {
        this.cAA = null;
        this.dispose();
    }

    private void c(ActionEvent actionEvent) {
        this.dispose();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new efq());
    }

    private void it() {
        this.Qr();
    }

    private void Qr() {
        List list = cye.alO();
        ArrayList arrayList = kvs.Il(list.size());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            String string = ((String)iterator.next()).toLowerCase();
            if (!string.startsWith("shader")) {
                assert (false);
                continue;
            }
            string = string.substring("shader".length());
            if (this.cAB) {
                if (!string.startsWith("anim")) continue;
                arrayList.add(string);
                continue;
            }
            if (string.startsWith("anim")) continue;
            arrayList.add(string);
        }
        this.aJu.setListData(arrayList.toArray());
    }

    private void Qs() {
        String string = "shader" + (String)this.aJu.getSelectedValue();
        int n2 = JOptionPane.showConfirmDialog(this, "Exclude [" + string + "] from shader list?", "Exclude shader", 0);
        if (n2 == 1) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(cye.egH));
        String string2 = "^" + string + "$";
        arrayList.add(string2);
        cye.egH = arrayList.toArray(new String[arrayList.size()]);
        cye.alP();
        this.Qr();
    }

    public String Qt() {
        return this.cAA;
    }

    static /* synthetic */ void a(bkt bkt2, ListSelectionEvent listSelectionEvent) {
        bkt2.a(listSelectionEvent);
    }

    static /* synthetic */ void a(bkt bkt2, ActionEvent actionEvent) {
        bkt2.c(actionEvent);
    }

    static /* synthetic */ void b(bkt bkt2, ActionEvent actionEvent) {
        bkt2.d(actionEvent);
    }

    static /* synthetic */ void c(bkt bkt2, ActionEvent actionEvent) {
        bkt2.Q(actionEvent);
    }

    static /* synthetic */ void d(bkt bkt2, ActionEvent actionEvent) {
        bkt2.P(actionEvent);
    }
}

