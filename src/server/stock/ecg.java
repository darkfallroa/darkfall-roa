// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.filechooser.FileFilter;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;

public class ecg
extends JInternalFrame {
    private JButton akz;
    private JComboBox fec;
    private JTextField fed;
    private JPanel fee;
    private JPanel fef;
    private JButton avr;
    private JButton akA;
    private JButton alM;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tW;
    private JScrollPane tZ;
    private List feg = kvs.cgy();
    private List feh = kvs.cgy();

    public ecg() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.fef = new JPanel();
        this.tZ = new JScrollPane();
        this.fee = new JPanel();
        this.tW = new JPanel();
        this.akA = new JButton();
        this.akz = new JButton();
        this.alM = new JButton();
        this.avr = new JButton();
        this.dv = new JLabel();
        this.fed = new JTextField();
        this.Nx = new JLabel();
        this.fec = new JComboBox();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Create Environment Config");
        this.fef.setLayout(new BorderLayout());
        this.fee.setLayout(new BoxLayout(this.fee, 1));
        this.tZ.setViewportView(this.fee);
        this.fef.add((Component)this.tZ, "Center");
        this.akA.setText("Remove");
        this.akA.addActionListener(new fhx(this));
        this.akz.setText("Add");
        this.akz.addActionListener(new fhz(this));
        this.alM.setText("Save");
        this.alM.addActionListener(new fia(this));
        this.avr.setText("Load");
        this.avr.addActionListener(new fhq(this));
        this.dv.setText("Config Filename:");
        this.fed.setEditable(false);
        this.Nx.setText("Allow effect:");
        this.fec.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        GroupLayout groupLayout = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.fec, -2, -1, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.akz).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.akA).addGap(18, 18, 18).addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fed, -1, 439, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.avr).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.alM))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.fec, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.akz).addComponent(this.akA).addComponent(this.alM).addComponent(this.avr).addComponent(this.dv).addComponent(this.fed, -2, -1, -2)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.tW, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.fef, GroupLayout.Alignment.TRAILING, -1, 825, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.fef, -1, 392, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tW, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void aE(ActionEvent actionEvent) {
        this.aAd();
    }

    private void aD(ActionEvent actionEvent) {
        this.aAe();
    }

    private void q(ActionEvent actionEvent) {
        this.aAf();
    }

    private void p(ActionEvent actionEvent) {
        this.aAg();
    }

    private void it() {
        this.fec.setModel(new DefaultComboBoxModel<SFEnvironment$AllowedEffects>(SFEnvironment$AllowedEffects.values()));
    }

    private void aAd() {
        ch ch2 = new ch(0, 0, "choose file");
        fox fox2 = new fox();
        fox2.a(ch2);
        this.feg.add(fox2);
        this.feh.add(ch2);
        this.fee.add(fox2);
        this.fee.revalidate();
    }

    private void aAe() {
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        for (fox fox2 : this.feg) {
            if (!fox2.aSm()) continue;
            arrayList2.add(fox2);
            arrayList.add(this.feh.get(this.feg.indexOf(fox2)));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            this.feh.remove(iterator.next());
        }
        for (fox fox2 : arrayList2) {
            this.feg.remove(fox2);
            this.fee.remove(fox2);
        }
        this.fee.revalidate();
    }

    private void aAf() {
        Object object;
        jtz jtz2;
        krn krn2 = null;
        int n2 = 0;
        try {
            jtz2 = new jtz(hip.igT + "xml-files/object/environment/");
            krn2 = new krn(jtz2);
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showDialog(this, "Load Config");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz2 = krn2.lR();
        if (jtz2 == null || n2 != 0) {
            return;
        }
        object = new btu();
        List list = ((btu)object).er(jtz2.getAbsolutePath());
        this.fec.setSelectedItem((Object)((btu)object).Wi());
        if (list == null) {
            return;
        }
        this.feh.clear();
        this.feg.clear();
        this.fee.removeAll();
        for (ch ch2 : list) {
            fox fox2 = new fox();
            fox2.a(ch2);
            this.fee.add(fox2);
            this.feg.add(fox2);
            this.feh.add(ch2);
        }
        this.revalidate();
        this.fed.setText(jtz2.getName());
    }

    private void aAg() {
        Object object;
        jtz jtz2;
        for (fox fox2 : this.feg) {
            if (fox2.aSk()) continue;
            JOptionPane.showMessageDialog(this, "Invalid Values in [" + fox2.ms() + "]");
            return;
        }
        Object object2 = null;
        int n2 = 0;
        try {
            jtz2 = new jtz(hip.igT + "xml-files/object/environment/");
            object2 = new krn(jtz2);
            object = new fez("xml", "XML Files");
            ((krn)object2).ec(".xml");
            ((JFileChooser)object2).addChoosableFileFilter((FileFilter)object);
            ((JFileChooser)object2).setFileSelectionMode(0);
            n2 = ((JFileChooser)object2).showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz2 = ((krn)object2).lR();
        if (jtz2 == null || n2 != 0) {
            return;
        }
        object = new gds();
        int n3 = this.fec.getSelectedIndex();
        if (n3 == -1) {
            n3 = 0;
        }
        ((gds)object).a(jtz2.getName(), this.feh, SFEnvironment$AllowedEffects.values()[n3]);
        this.fed.setText(jtz2.getName());
    }

    static /* synthetic */ void a(ecg ecg2, ActionEvent actionEvent) {
        ecg2.aD(actionEvent);
    }

    static /* synthetic */ void b(ecg ecg2, ActionEvent actionEvent) {
        ecg2.aE(actionEvent);
    }

    static /* synthetic */ void c(ecg ecg2, ActionEvent actionEvent) {
        ecg2.p(actionEvent);
    }

    static /* synthetic */ void d(ecg ecg2, ActionEvent actionEvent) {
        ecg2.q(actionEvent);
    }
}

