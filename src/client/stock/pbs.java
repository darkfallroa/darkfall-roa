// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.DropMode;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.event.ListSelectionEvent;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class pbs
extends JInternalFrame
implements oxb {
    JTextField bxtx;
    private JButton bzkb;
    private JComboBox bzkc;
    private JComboBox bzkd;
    private JButton bxif;
    private JButton bwcv;
    private JPanel bxtz;
    private JList bzke;
    private JList bzkf;
    private JButton bzkg;
    private JButton bxfs;
    JTextField bxub;
    private JList bzkh;
    private JList bzki;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JPanel ibi;
    private JPanel ibj;
    private JPanel ibk;
    private JPanel bxan;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JScrollPane bxao;
    private JScrollPane byvu;
    oxc bxuc;
    private nvt bwdk;
    private Map bzkj = ner.rzk();
    private String bzkk;
    private boolean bzkl = false;
    private DefaultListModel bzkm;
    private DefaultListModel bzkn;
    private DefaultListModel bzko;
    private DefaultListModel bzkp;

    public pbs(boolean bl) {
        this.bzkl = bl;
        this.cpz();
        this.tes();
    }

    public pbs() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.icj = new JLabel();
        this.bxub = new JTextField();
        this.bxtx = new JTextField();
        this.bxtz = new JPanel();
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bzkh = new JList();
        this.bwcg = new JPanel();
        this.bwcv = new JButton();
        this.bxfs = new JButton();
        this.bxif = new JButton();
        this.bwih = new JPanel();
        this.bzkd = new JComboBox();
        this.bzkb = new JButton();
        this.bzkg = new JButton();
        this.ibi = new JPanel();
        this.hzz = new JScrollPane();
        this.bzke = new JList();
        this.ibj = new JPanel();
        this.bxao = new JScrollPane();
        this.bzki = new JList();
        this.ibk = new JPanel();
        this.byvu = new JScrollPane();
        this.bzkf = new JList();
        this.bxan = new JPanel();
        this.ick = new JLabel();
        this.bzkc = new JComboBox();
        this.setClosable(true);
        this.setTitle("Music Distributor Dialog");
        this.icj.setText("Selected Tile(s):");
        this.bxub.setEditable(false);
        this.bxtx.setEditable(false);
        GroupLayout groupLayout = new GroupLayout(this.bxtz);
        this.bxtz.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 584, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 520, Short.MAX_VALUE));
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Sunrise"));
        this.bzkh.addListSelectionListener(new pbt(this));
        this.bzkh.addKeyListener(new pca(this));
        this.hzy.setViewportView(this.bzkh);
        GroupLayout groupLayout2 = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.hzy, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.hzy, -2, 84, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwcv.setText("Load");
        this.bwcv.addActionListener(new pcb(this));
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(new pcc(this));
        this.bxif.setText("Clear");
        this.bxif.addActionListener(new pcd(this));
        GroupLayout groupLayout3 = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addComponent(this.bwcv).addGap(18, 18, 18).addComponent(this.bxfs).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 408, Short.MAX_VALUE).addComponent(this.bxif).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwcv).addComponent(this.bxfs).addComponent(this.bxif))));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Area"));
        this.bzkd.setModel(new DefaultComboBoxModel<String>(new String[]{"Ork Starting Area", "Human Starting Area"}));
        this.bzkd.addActionListener(new pce(this));
        this.bzkb.setText("Add");
        this.bzkb.addActionListener(new pcf(this));
        this.bzkg.setText("Remove");
        this.bzkg.addActionListener(new pcg(this));
        GroupLayout groupLayout4 = new GroupLayout(this.bwih);
        this.bwih.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bzkd, GroupLayout.Alignment.TRAILING, 0, 270, Short.MAX_VALUE).addGroup(groupLayout4.createSequentialGroup().addComponent(this.bzkb).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bzkg).addContainerGap(138, Short.MAX_VALUE)))));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.bzkd, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bzkb).addComponent(this.bzkg)).addContainerGap(-1, Short.MAX_VALUE)));
        this.ibi.setBorder(BorderFactory.createTitledBorder("Mid-day"));
        this.bzke.setModel(new pch(this));
        this.bzke.addKeyListener(new pbu(this));
        this.hzz.setViewportView(this.bzke);
        GroupLayout groupLayout5 = new GroupLayout(this.ibi);
        this.ibi.setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.hzz, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.hzz, -2, 90, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.ibj.setBorder(BorderFactory.createTitledBorder("Sunset"));
        this.bzki.setModel(new pbv(this));
        this.bzki.addKeyListener(new pbw(this));
        this.bxao.setViewportView(this.bzki);
        GroupLayout groupLayout6 = new GroupLayout(this.ibj);
        this.ibj.setLayout(groupLayout6);
        groupLayout6.setHorizontalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addContainerGap().addComponent(this.bxao, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addComponent(this.bxao, -2, 88, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.ibk.setBorder(BorderFactory.createTitledBorder("Midnight"));
        this.bzkf.setModel(new pbx(this));
        this.bzkf.addKeyListener(new pby(this));
        this.byvu.setViewportView(this.bzkf);
        GroupLayout groupLayout7 = new GroupLayout(this.ibk);
        this.ibk.setLayout(groupLayout7);
        groupLayout7.setHorizontalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addComponent(this.byvu, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addComponent(this.byvu, -2, 90, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.ick.setText("Random effect:");
        this.bzkc.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.bzkc.addActionListener(new pbz(this));
        GroupLayout groupLayout8 = new GroupLayout(this.bxan);
        this.bxan.setLayout(groupLayout8);
        groupLayout8.setHorizontalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bzkc, -2, -1, -2).addContainerGap(433, Short.MAX_VALUE)));
        groupLayout8.setVerticalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bzkc, -2, -1, -2)).addContainerGap(69, Short.MAX_VALUE)));
        GroupLayout groupLayout9 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout9);
        groupLayout9.setHorizontalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxub, -1, 428, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxtx, -2, 90, -2)).addComponent(this.bwcg, -1, -1, Short.MAX_VALUE).addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.bxan, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.bxtz, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE))).addGap(10, 10, 10).addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.ibk, -1, -1, Short.MAX_VALUE).addComponent(this.ibj, -1, -1, Short.MAX_VALUE).addComponent(this.ibi, -1, -1, Short.MAX_VALUE).addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addComponent(this.bwih, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout9.setVerticalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout9.createSequentialGroup().addContainerGap().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, groupLayout9.createSequentialGroup().addComponent(this.bwih, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwcf, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.ibi, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ibj, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ibk, -2, -1, -2)).addGroup(groupLayout9.createSequentialGroup().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bxub, -2, -1, -2).addComponent(this.bxtx, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxtz, -2, -1, -2).addGap(18, 18, 18).addComponent(this.bxan, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE).addComponent(this.bwcg, -2, -1, -2))).addContainerGap()));
        this.pack();
    }

    void abt(ActionEvent actionEvent) {
        this.twk();
    }

    void afo(ActionEvent actionEvent) {
        this.bxuc.tte();
    }

    void acn(ActionEvent actionEvent) {
        this.twj();
    }

    void afp(ActionEvent actionEvent) {
        this.bww((String)this.bzkd.getSelectedItem());
    }

    void aab(ListSelectionEvent listSelectionEvent) {
    }

    void afq(ActionEvent actionEvent) {
        this.twh();
    }

    void afr(ActionEvent actionEvent) {
        this.twi();
    }

    void aae(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.bzkh.getSelectedValue();
        if (string == null) {
            return;
        }
        this.aaa(this.bzkm, string);
    }

    void aaf(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.bzke.getSelectedValue();
        if (string == null) {
            return;
        }
        this.aaa(this.bzkn, string);
    }

    void aag(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.bzki.getSelectedValue();
        if (string == null) {
            return;
        }
        this.aaa(this.bzko, string);
    }

    void aah(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.bzkf.getSelectedValue();
        if (string == null) {
            return;
        }
        this.aaa(this.bzkp, string);
    }

    void afs(ActionEvent actionEvent) {
        this.twg();
    }

    private void tes() {
        this.bxuc = new oxc();
        this.bxtz.add((Component)this.bxuc, "Center");
        this.bxtz.repaint();
        this.bxuc.brm(false);
        this.bxuc.aaa(this);
        new Thread(new pcj(this)).start();
        this.bzkm = new DefaultListModel();
        this.bzkh.setDropMode(DropMode.INSERT);
        this.bzkh.setTransferHandler(new pci(this, this.bzkm));
        this.bzkh.setModel(this.bzkm);
        this.bzkn = new DefaultListModel();
        this.bzke.setDropMode(DropMode.INSERT);
        this.bzke.setTransferHandler(new pci(this, this.bzkn));
        this.bzke.setModel(this.bzkn);
        this.bzko = new DefaultListModel();
        this.bzki.setDropMode(DropMode.INSERT);
        this.bzki.setTransferHandler(new pci(this, this.bzko));
        this.bzki.setModel(this.bzko);
        this.bzkp = new DefaultListModel();
        this.bzkf.setDropMode(DropMode.INSERT);
        this.bzkf.setTransferHandler(new pci(this, this.bzkp));
        this.bzkf.setModel(this.bzkp);
        if (this.bzkl) {
            this.setTitle("Weather");
            this.bzkc.setModel(new DefaultComboBoxModel<SFEnvironment$AllowedEffects>(SFEnvironment$AllowedEffects.values()));
        } else {
            this.setTitle("Music");
            this.bzkc.setEnabled(false);
        }
        this.twk();
    }

    private void twg() {
    }

    private void aaa(DefaultListModel defaultListModel, String string) {
        if (string == null) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this, "Remove '" + string + "' ?", "Remove", 0);
        if (n != 0) {
            return;
        }
        if (this.bzkk == null) {
            return;
        }
        boolean bl = defaultListModel.removeElement(string);
        if (!bl) {
            // empty if block
        }
    }

    private void twh() {
        int n;
        String string = JOptionPane.showInputDialog(this, (Object)"Enter name for area:");
        if (string == null || string.isEmpty()) {
            return;
        }
        dvf dvf2 = (dvf)this.bzkj.get(string);
        if (dvf2 != null && (n = JOptionPane.showConfirmDialog(this, "'" + string + "' exists. Overwrite?")) == 0) {
            return;
        }
        dvf dvf3 = new dvf();
        dvf3.mop = ner.rzj();
        dvf3.moq = ner.rzj();
        dvf3.mor = ner.rzj();
        dvf3.mos = ner.rzj();
        dvf3.zoj = ner.rzj();
        dvf3.Name = string;
        this.bzkj.put(dvf3.Name, dvf3);
        this.bzkd.setModel(new DefaultComboBoxModel<Object>(this.bzkj.keySet().toArray()));
        this.bzkd.setSelectedItem(dvf3.Name);
    }

    private void twi() {
        String string = (String)this.bzkd.getSelectedItem();
        if (string == null) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this, "Remove Area '" + string + "' ?");
        if (n != 0) {
            return;
        }
        this.bzkj.remove(string);
        this.bzkd.setModel(new DefaultComboBoxModel<Object>(this.bzkj.keySet().toArray()));
        if (!this.bzkj.isEmpty()) {
            this.bzkd.setSelectedIndex(0);
        }
    }

    private void bww(String string) {
        dvf dvf2;
        if (string == null) {
            return;
        }
        if (this.bzkk != null && (dvf2 = (dvf)this.bzkj.get(this.bzkk)) != null) {
            this.aab(dvf2);
        }
        this.bxuc.tte();
        this.bxuc.brm(true);
        dvf2 = (dvf)this.bzkj.get(string);
        if (dvf2 == null) {
            return;
        }
        this.aaa(dvf2);
        this.bzkk = string;
    }

    private void twj() {
        Object object;
        if (this.bzkk != null && (object = (dvf)this.bzkj.get(this.bzkk)) != null) {
            this.aab((dvf)object);
        }
        object = new lvz();
        ArrayList arrayList = new ArrayList(this.bzkj.values());
        if (this.bzkl) {
            ((lvz)object).afa(arrayList);
        } else {
            ((lvz)object).aez(arrayList);
        }
    }

    private void twk() {
        this.bzkj.clear();
        ltx ltx2 = new ltx();
        List list = null;
        list = this.bzkl ? ltx2.qov() : ltx2.qow();
        for (dvf dvf2 : list) {
            this.bzkj.put(dvf2.Name, dvf2);
        }
        this.bzkd.setModel(new DefaultComboBoxModel<Object>(this.bzkj.keySet().toArray()));
        if (this.bzkj.isEmpty()) {
            return;
        }
        this.bzkd.setSelectedIndex(0);
        dvf dvf3 = (dvf)this.bzkj.get(this.bzkd.getItemAt(0));
        assert (dvf3 != null);
    }

    public void aaa(dvf dvf2) {
        Object object2;
        assert (dvf2 != null);
        assert (this.bxuc != null);
        this.bzkm.clear();
        for (Object object2 : dvf2.mop) {
            this.bzkm.addElement(object2);
        }
        this.bzkn.clear();
        for (Object object2 : dvf2.moq) {
            this.bzkn.addElement(object2);
        }
        this.bzko.clear();
        for (Object object2 : dvf2.mor) {
            this.bzko.addElement(object2);
        }
        this.bzkp.clear();
        for (Object object2 : dvf2.mos) {
            this.bzkp.addElement(object2);
        }
        if (this.bzkl) {
            this.bzkc.setSelectedIndex(dvf2.zoi);
        }
        Object object3 = this.bxuc.ttf();
        object2 = dvf2.zoj;
        try {
            Iterator iterator = object2.iterator();
            while (iterator.hasNext()) {
                SFVector3 sFVector3;
                String string = (String)iterator.next();
                int n = (string = string.toLowerCase()).lastIndexOf(".lvl");
                if (n != -1) {
                    string = string.substring(0, n);
                }
                if ((sFVector3 = SFDarkfallConfig.bqr(string)) == null) {
                    return;
                }
                ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
                object3[ngk2.qdc()][ngk2.qdd() - 1] = true;
            }
            this.bxuc.repaint();
        }
        catch (NumberFormatException numberFormatException) {
            Thread.dumpStack();
        }
    }

    public void aab(dvf dvf2) {
        int n;
        int n2;
        assert (dvf2 != null);
        assert (this.bxuc != null);
        List list = dvf2.mop;
        list.clear();
        int n3 = this.bzkm.getSize();
        for (n2 = 0; n2 < n3; ++n2) {
            list.add((String)this.bzkm.getElementAt(n2));
        }
        list = dvf2.moq;
        list.clear();
        n3 = this.bzkn.getSize();
        for (n2 = 0; n2 < n3; ++n2) {
            list.add((String)this.bzkn.getElementAt(n2));
        }
        list = dvf2.mor;
        list.clear();
        n3 = this.bzko.getSize();
        for (n2 = 0; n2 < n3; ++n2) {
            list.add((String)this.bzko.getElementAt(n2));
        }
        list = dvf2.mos;
        list.clear();
        n3 = this.bzkp.getSize();
        for (n2 = 0; n2 < n3; ++n2) {
            list.add((String)this.bzkp.getElementAt(n2));
        }
        if (this.bzkl && (n = this.bzkc.getSelectedIndex()) != -1) {
            dvf2.zoi = n;
        }
        List list2 = dvf2.zoj;
        list2.clear();
        int[][] nArray = this.bxuc.ttf();
        for (n3 = 0; n3 < nArray.length; ++n3) {
            for (int i = 0; i < nArray[n3].length; ++i) {
                ngk ngk2;
                String string;
                int n4 = nArray[n3][i];
                if (n4 == 0 || (string = SFDarkfallConfig.aag(ngk2 = new ngk(n3, i))) == null) continue;
                list2.add(string);
            }
        }
    }

    synchronized void tok() {
        Point point = this.bxuc.ttg();
        if (point == null) {
            return;
        }
        List list = this.bxuc.tth();
        SFMinimapMarker sFMinimapMarker = new SFMinimapMarker();
        sFMinimapMarker.tpw().height = 10;
        sFMinimapMarker.tpw().width = 10;
        sFMinimapMarker.aaf(Color.cyan);
        sFMinimapMarker.aad(Color.cyan);
        sFMinimapMarker.aaa(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
        sFMinimapMarker.aai(point);
        list.clear();
        list.add(sFMinimapMarker);
        this.bxuc.aak(null);
    }

    @Override
    public boolean akk(int n, int n2) {
        if (this.bzkk == null) {
            return true;
        }
        ngk ngk2 = new ngk(n, n2);
        String string = SFDarkfallConfig.aag(ngk2);
        for (String string2 : this.bzkj.keySet()) {
            if (string2.equals(this.bzkk)) continue;
            dvf dvf2 = (dvf)this.bzkj.get(string2);
            if (!dvf2.zoj.contains(string)) continue;
            return false;
        }
        return true;
    }

    public nvt thc() {
        return this.bwdk;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

