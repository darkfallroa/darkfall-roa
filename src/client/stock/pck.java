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
import spenefett.util.SFDarkfallConfig;

public class pck
extends JInternalFrame {
    private JButton bwhl;
    private JComboBox bzkc;
    private JTextField bzlj;
    private JPanel bxfr;
    private JPanel bzlk;
    private JButton bwcv;
    private JButton bwhm;
    private JButton bxfs;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcg;
    private JScrollPane hzy;
    private List bzll = ner.rzj();
    private List bzlm = ner.rzj();

    public pck() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bzlk = new JPanel();
        this.hzy = new JScrollPane();
        this.bxfr = new JPanel();
        this.bwcg = new JPanel();
        this.bwhm = new JButton();
        this.bwhl = new JButton();
        this.bxfs = new JButton();
        this.bwcv = new JButton();
        this.icj = new JLabel();
        this.bzlj = new JTextField();
        this.ick = new JLabel();
        this.bzkc = new JComboBox();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Create Environment Config");
        this.bzlk.setLayout(new BorderLayout());
        this.bxfr.setLayout(new BoxLayout(this.bxfr, 1));
        this.hzy.setViewportView(this.bxfr);
        this.bzlk.add((Component)this.hzy, "Center");
        this.bwhm.setText("Remove");
        this.bwhm.addActionListener(new pcl(this));
        this.bwhl.setText("Add");
        this.bwhl.addActionListener(new pcm(this));
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(new pcn(this));
        this.bwcv.setText("Load");
        this.bwcv.addActionListener(new pco(this));
        this.icj.setText("Config Filename:");
        this.bzlj.setEditable(false);
        this.ick.setText("Allow effect:");
        this.bzkc.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        GroupLayout groupLayout = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bzkc, -2, -1, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.bwhl).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwhm).addGap(18, 18, 18).addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bzlj, -1, 439, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwcv).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxfs))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bzkc, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwhl).addComponent(this.bwhm).addComponent(this.bxfs).addComponent(this.bwcv).addComponent(this.icj).addComponent(this.bzlj, -2, -1, -2)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwcg, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.bzlk, GroupLayout.Alignment.TRAILING, -1, 825, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bzlk, -1, 392, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwcg, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    void aam(ActionEvent actionEvent) {
        this.twl();
    }

    void aan(ActionEvent actionEvent) {
        this.twm();
    }

    void abt(ActionEvent actionEvent) {
        this.twk();
    }

    void acn(ActionEvent actionEvent) {
        this.twj();
    }

    private void tes() {
        this.bzkc.setModel(new DefaultComboBoxModel<SFEnvironment$AllowedEffects>(SFEnvironment$AllowedEffects.values()));
    }

    private void twl() {
        brg brg2 = new brg(0, 0, "choose file");
        pcp pcp2 = new pcp();
        pcp2.aaa(brg2);
        this.bzll.add(pcp2);
        this.bzlm.add(brg2);
        this.bxfr.add(pcp2);
        this.bxfr.revalidate();
    }

    private void twm() {
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (pcp pcp2 : this.bzll) {
            if (!pcp2.twp()) continue;
            arrayList2.add(pcp2);
            arrayList.add((brg)this.bzlm.get(this.bzll.indexOf(pcp2)));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            this.bzlm.remove(iterator.next());
        }
        for (pcp pcp2 : arrayList2) {
            this.bzll.remove(pcp2);
            this.bxfr.remove(pcp2);
        }
        this.bxfr.revalidate();
    }

    private void twk() {
        Object object;
        lqo lqo2;
        nwx nwx2 = null;
        int n = 0;
        try {
            lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/environment/");
            nwx2 = new nwx(lqo2);
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showDialog(this, "Load Config");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo2 = nwx2.tfa();
        if (lqo2 == null || n != 0) {
            return;
        }
        object = new lty();
        List list = ((lty)object).bhw(lqo2.getAbsolutePath());
        this.bzkc.setSelectedItem((Object)((lty)object).ewh());
        if (list == null) {
            return;
        }
        this.bzlm.clear();
        this.bzll.clear();
        this.bxfr.removeAll();
        for (brg brg2 : list) {
            pcp pcp2 = new pcp();
            pcp2.aaa(brg2);
            this.bxfr.add(pcp2);
            this.bzll.add(pcp2);
            this.bzlm.add(brg2);
        }
        this.revalidate();
        this.bzlj.setText(lqo2.getName());
    }

    private void twj() {
        Object object;
        lqo lqo2;
        for (pcp pcp2 : this.bzll) {
            if (pcp2.twn()) continue;
            JOptionPane.showMessageDialog(this, "Invalid Values in [" + pcp2.lfj() + "]");
            return;
        }
        Object object2 = null;
        int n = 0;
        try {
            lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/environment/");
            object2 = new nwx(lqo2);
            object = new pxa("xml", "XML Files");
            ((nwx)object2).bve(".xml");
            ((JFileChooser)object2).addChoosableFileFilter((FileFilter)object);
            ((JFileChooser)object2).setFileSelectionMode(0);
            n = ((JFileChooser)object2).showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo2 = ((nwx)object2).tfa();
        if (lqo2 == null || n != 0) {
            return;
        }
        object = new lvv();
        int n2 = this.bzkc.getSelectedIndex();
        if (n2 == -1) {
            n2 = 0;
        }
        ((lvv)object).aaa(lqo2.getName(), this.bzlm, SFEnvironment$AllowedEffects.values()[n2]);
        this.bzlj.setText(lqo2.getName());
    }
}

