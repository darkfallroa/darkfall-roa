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
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class hvs
extends JInternalFrame
implements ajs {
    private JTextField hcZ;
    private JButton iCd;
    private JComboBox fec;
    private JComboBox iCe;
    private JButton gXh;
    private JButton avr;
    private JPanel daL;
    private JList iCf;
    private JList iCg;
    private JButton iCh;
    private JButton alM;
    private JTextField hdf;
    private JList iCi;
    private JList iCj;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JPanel avC;
    private JPanel avD;
    private JPanel cGC;
    private JPanel cGD;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JScrollPane cGG;
    private JScrollPane cGH;
    private lfw hdh;
    private frh fx;
    private Map iCk = kvs.cgz();
    private String iCl;
    private boolean iCm = false;
    private DefaultListModel iCn;
    private DefaultListModel iCo;
    private DefaultListModel iCp;
    private DefaultListModel iCq;

    public hvs(boolean bl2) {
        this.iCm = bl2;
        this.hf();
        this.it();
    }

    public hvs() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.dv = new JLabel();
        this.hdf = new JTextField();
        this.hcZ = new JTextField();
        this.daL = new JPanel();
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.iCi = new JList();
        this.tW = new JPanel();
        this.avr = new JButton();
        this.alM = new JButton();
        this.gXh = new JButton();
        this.tX = new JPanel();
        this.iCe = new JComboBox();
        this.iCd = new JButton();
        this.iCh = new JButton();
        this.avC = new JPanel();
        this.ua = new JScrollPane();
        this.iCf = new JList();
        this.avD = new JPanel();
        this.cGG = new JScrollPane();
        this.iCj = new JList();
        this.cGC = new JPanel();
        this.cGH = new JScrollPane();
        this.iCg = new JList();
        this.cGD = new JPanel();
        this.Nx = new JLabel();
        this.fec = new JComboBox();
        this.setClosable(true);
        this.setTitle("Music Distributor Dialog");
        this.dv.setText("Selected Tile(s):");
        this.hdf.setEditable(false);
        this.hcZ.setEditable(false);
        GroupLayout groupLayout = new GroupLayout(this.daL);
        this.daL.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 584, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 520, Short.MAX_VALUE));
        this.tV.setBorder(BorderFactory.createTitledBorder("Sunrise"));
        this.iCi.addListSelectionListener(new flz(this));
        this.iCi.addKeyListener(new fly(this));
        this.tZ.setViewportView(this.iCi);
        GroupLayout groupLayout2 = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tZ, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.tZ, -2, 84, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.avr.setText("Load");
        this.avr.addActionListener(new fmf(this));
        this.alM.setText("Save");
        this.alM.addActionListener(new fme(this));
        this.gXh.setText("Clear");
        this.gXh.addActionListener(new fmc(this));
        GroupLayout groupLayout3 = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addComponent(this.avr).addGap(18, 18, 18).addComponent(this.alM).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 408, Short.MAX_VALUE).addComponent(this.gXh).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.avr).addComponent(this.alM).addComponent(this.gXh))));
        this.tX.setBorder(BorderFactory.createTitledBorder("Area"));
        this.iCe.setModel(new DefaultComboBoxModel<String>(new String[]{"Ork Starting Area", "Human Starting Area"}));
        this.iCe.addActionListener(new fmb(this));
        this.iCd.setText("Add");
        this.iCd.addActionListener(new fmk(this));
        this.iCh.setText("Remove");
        this.iCh.addActionListener(new fmj(this));
        GroupLayout groupLayout4 = new GroupLayout(this.tX);
        this.tX.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.iCe, GroupLayout.Alignment.TRAILING, 0, 270, Short.MAX_VALUE).addGroup(groupLayout4.createSequentialGroup().addComponent(this.iCd).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.iCh).addContainerGap(138, Short.MAX_VALUE)))));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.iCe, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.iCd).addComponent(this.iCh)).addContainerGap(-1, Short.MAX_VALUE)));
        this.avC.setBorder(BorderFactory.createTitledBorder("Mid-day"));
        this.iCf.setModel(new fmi(this));
        this.iCf.addKeyListener(new goc(this));
        this.ua.setViewportView(this.iCf);
        GroupLayout groupLayout5 = new GroupLayout(this.avC);
        this.avC.setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.ua, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.ua, -2, 90, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.avD.setBorder(BorderFactory.createTitledBorder("Sunset"));
        this.iCj.setModel(new goe(this));
        this.iCj.addKeyListener(new gnt(this));
        this.cGG.setViewportView(this.iCj);
        GroupLayout groupLayout6 = new GroupLayout(this.avD);
        this.avD.setLayout(groupLayout6);
        groupLayout6.setHorizontalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addContainerGap().addComponent(this.cGG, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addComponent(this.cGG, -2, 88, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.cGC.setBorder(BorderFactory.createTitledBorder("Midnight"));
        this.iCg.setModel(new gnv(this));
        this.iCg.addKeyListener(new gnx(this));
        this.cGH.setViewportView(this.iCg);
        GroupLayout groupLayout7 = new GroupLayout(this.cGC);
        this.cGC.setLayout(groupLayout7);
        groupLayout7.setHorizontalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addComponent(this.cGH, -1, 260, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addComponent(this.cGH, -2, 90, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.Nx.setText("Random effect:");
        this.fec.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.fec.addActionListener(new gny(this));
        GroupLayout groupLayout8 = new GroupLayout(this.cGD);
        this.cGD.setLayout(groupLayout8);
        groupLayout8.setHorizontalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.fec, -2, -1, -2).addContainerGap(433, Short.MAX_VALUE)));
        groupLayout8.setVerticalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addContainerGap().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.fec, -2, -1, -2)).addContainerGap(69, Short.MAX_VALUE)));
        GroupLayout groupLayout9 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout9);
        groupLayout9.setHorizontalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hdf, -1, 428, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hcZ, -2, 90, -2)).addComponent(this.tW, -1, -1, Short.MAX_VALUE).addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.cGD, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.daL, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE))).addGap(10, 10, 10).addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.cGC, -1, -1, Short.MAX_VALUE).addComponent(this.avD, -1, -1, Short.MAX_VALUE).addComponent(this.avC, -1, -1, Short.MAX_VALUE).addComponent(this.tV, -1, -1, Short.MAX_VALUE).addComponent(this.tX, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout9.setVerticalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout9.createSequentialGroup().addContainerGap().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, groupLayout9.createSequentialGroup().addComponent(this.tX, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.tV, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.avC, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.avD, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGC, -2, -1, -2)).addGroup(groupLayout9.createSequentialGroup().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.hdf, -2, -1, -2).addComponent(this.hcZ, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.daL, -2, -1, -2).addGap(18, 18, 18).addComponent(this.cGD, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE).addComponent(this.tW, -2, -1, -2))).addContainerGap()));
        this.pack();
    }

    private void q(ActionEvent actionEvent) {
        this.aAf();
    }

    private void cr(ActionEvent actionEvent) {
        this.hdh.clo();
    }

    private void p(ActionEvent actionEvent) {
        this.aAg();
    }

    private void cs(ActionEvent actionEvent) {
        this.mO((String)this.iCe.getSelectedItem());
    }

    private void b(ListSelectionEvent listSelectionEvent) {
    }

    private void ct(ActionEvent actionEvent) {
        this.byk();
    }

    private void cu(ActionEvent actionEvent) {
        this.byl();
    }

    private void c(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.iCi.getSelectedValue();
        if (string == null) {
            return;
        }
        this.a(this.iCn, string);
    }

    private void d(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.iCf.getSelectedValue();
        if (string == null) {
            return;
        }
        this.a(this.iCo, string);
    }

    private void e(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.iCj.getSelectedValue();
        if (string == null) {
            return;
        }
        this.a(this.iCp, string);
    }

    private void f(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 127) {
            return;
        }
        String string = (String)this.iCg.getSelectedValue();
        if (string == null) {
            return;
        }
        this.a(this.iCq, string);
    }

    private void cv(ActionEvent actionEvent) {
        this.byj();
    }

    private void it() {
        this.hdh = new lfw();
        this.daL.add((Component)this.hdh, "Center");
        this.daL.repaint();
        this.hdh.oH(false);
        this.hdh.a(this);
        new Thread(new llv(this, null)).start();
        this.iCn = new DefaultListModel();
        this.iCi.setDropMode(DropMode.INSERT);
        this.iCi.setTransferHandler(new cst(this, this.iCn));
        this.iCi.setModel(this.iCn);
        this.iCo = new DefaultListModel();
        this.iCf.setDropMode(DropMode.INSERT);
        this.iCf.setTransferHandler(new cst(this, this.iCo));
        this.iCf.setModel(this.iCo);
        this.iCp = new DefaultListModel();
        this.iCj.setDropMode(DropMode.INSERT);
        this.iCj.setTransferHandler(new cst(this, this.iCp));
        this.iCj.setModel(this.iCp);
        this.iCq = new DefaultListModel();
        this.iCg.setDropMode(DropMode.INSERT);
        this.iCg.setTransferHandler(new cst(this, this.iCq));
        this.iCg.setModel(this.iCq);
        if (this.iCm) {
            this.setTitle("Weather");
            this.fec.setModel(new DefaultComboBoxModel<SFEnvironment$AllowedEffects>(SFEnvironment$AllowedEffects.values()));
        } else {
            this.setTitle("Music");
            this.fec.setEnabled(false);
        }
        this.aAf();
    }

    private void byj() {
    }

    private void a(DefaultListModel defaultListModel, String string) {
        if (string == null) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this, "Remove '" + string + "' ?", "Remove", 0);
        if (n2 != 0) {
            return;
        }
        if (this.iCl == null) {
            return;
        }
        boolean bl2 = defaultListModel.removeElement(string);
        if (!bl2) {
            // empty if block
        }
    }

    private void byk() {
        int n2;
        String string = JOptionPane.showInputDialog(this, (Object)"Enter name for area:");
        if (string == null || string.isEmpty()) {
            return;
        }
        jwc jwc2 = (jwc)this.iCk.get(string);
        if (jwc2 != null && (n2 = JOptionPane.showConfirmDialog(this, "'" + string + "' exists. Overwrite?")) == 0) {
            return;
        }
        jwc jwc3 = new jwc();
        jwc3.UC = kvs.cgy();
        jwc3.UD = kvs.cgy();
        jwc3.UE = kvs.cgy();
        jwc3.UF = kvs.cgy();
        jwc3.jSY = kvs.cgy();
        jwc3.Name = string;
        this.iCk.put(jwc3.Name, jwc3);
        this.iCe.setModel(new DefaultComboBoxModel<Object>(this.iCk.keySet().toArray()));
        this.iCe.setSelectedItem(jwc3.Name);
    }

    private void byl() {
        String string = (String)this.iCe.getSelectedItem();
        if (string == null) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this, "Remove Area '" + string + "' ?");
        if (n2 != 0) {
            return;
        }
        this.iCk.remove(string);
        this.iCe.setModel(new DefaultComboBoxModel<Object>(this.iCk.keySet().toArray()));
        if (!this.iCk.isEmpty()) {
            this.iCe.setSelectedIndex(0);
        }
    }

    private void mO(String string) {
        jwc jwc2;
        if (string == null) {
            return;
        }
        if (this.iCl != null && (jwc2 = (jwc)this.iCk.get(this.iCl)) != null) {
            this.b(jwc2);
        }
        this.hdh.clo();
        this.hdh.oH(true);
        jwc2 = (jwc)this.iCk.get(string);
        if (jwc2 == null) {
            return;
        }
        this.a(jwc2);
        this.iCl = string;
    }

    private void aAg() {
        Object object;
        if (this.iCl != null && (object = (jwc)this.iCk.get(this.iCl)) != null) {
            this.b((jwc)object);
        }
        object = new kvb();
        ArrayList arrayList = new ArrayList(this.iCk.values());
        if (this.iCm) {
            ((kvb)object).bk(arrayList);
        } else {
            ((kvb)object).bj(arrayList);
        }
    }

    private void aAf() {
        this.iCk.clear();
        gyv gyv2 = new gyv();
        List list = null;
        list = this.iCm ? gyv2.bmf() : gyv2.bmg();
        for (jwc jwc2 : list) {
            this.iCk.put(jwc2.Name, jwc2);
        }
        this.iCe.setModel(new DefaultComboBoxModel<Object>(this.iCk.keySet().toArray()));
        if (this.iCk.isEmpty()) {
            return;
        }
        this.iCe.setSelectedIndex(0);
        jwc jwc3 = (jwc)this.iCk.get(this.iCe.getItemAt(0));
        assert (jwc3 != null);
    }

    public void a(jwc jwc2) {
        Object object2;
        assert (jwc2 != null);
        assert (this.hdh != null);
        this.iCn.clear();
        for (Object object2 : jwc2.UC) {
            this.iCn.addElement(object2);
        }
        this.iCo.clear();
        for (Object object2 : jwc2.UD) {
            this.iCo.addElement(object2);
        }
        this.iCp.clear();
        for (Object object2 : jwc2.UE) {
            this.iCp.addElement(object2);
        }
        this.iCq.clear();
        for (Object object2 : jwc2.UF) {
            this.iCq.addElement(object2);
        }
        if (this.iCm) {
            this.fec.setSelectedIndex(jwc2.jSX);
        }
        Object object3 = this.hdh.clp();
        object2 = jwc2.jSY;
        try {
            Iterator iterator = object2.iterator();
            while (iterator.hasNext()) {
                SFVector3 sFVector3;
                String string = (String)iterator.next();
                int n2 = (string = string.toLowerCase()).lastIndexOf(".lvl");
                if (n2 != -1) {
                    string = string.substring(0, n2);
                }
                if ((sFVector3 = hip.lI(string)) == null) {
                    return;
                }
                o o2 = hip.bX(sFVector3);
                object3[o2.getX()][o2.getY() - 1] = true;
            }
            this.hdh.repaint();
        }
        catch (NumberFormatException numberFormatException) {
            Thread.dumpStack();
        }
    }

    public void b(jwc jwc2) {
        int n2;
        int n3;
        assert (jwc2 != null);
        assert (this.hdh != null);
        List list = jwc2.UC;
        list.clear();
        int n4 = this.iCn.getSize();
        for (n3 = 0; n3 < n4; ++n3) {
            list.add((String)this.iCn.getElementAt(n3));
        }
        list = jwc2.UD;
        list.clear();
        n4 = this.iCo.getSize();
        for (n3 = 0; n3 < n4; ++n3) {
            list.add((String)this.iCo.getElementAt(n3));
        }
        list = jwc2.UE;
        list.clear();
        n4 = this.iCp.getSize();
        for (n3 = 0; n3 < n4; ++n3) {
            list.add((String)this.iCp.getElementAt(n3));
        }
        list = jwc2.UF;
        list.clear();
        n4 = this.iCq.getSize();
        for (n3 = 0; n3 < n4; ++n3) {
            list.add((String)this.iCq.getElementAt(n3));
        }
        if (this.iCm && (n2 = this.fec.getSelectedIndex()) != -1) {
            jwc2.jSX = n2;
        }
        List list2 = jwc2.jSY;
        list2.clear();
        int[][] nArray = this.hdh.clp();
        for (n4 = 0; n4 < nArray.length; ++n4) {
            for (int i2 = 0; i2 < nArray[n4].length; ++i2) {
                o o2;
                String string;
                int n5 = nArray[n4][i2];
                if (n5 == 0 || (string = hip.i(o2 = new o(n4, i2))) == null) continue;
                list2.add(string);
            }
        }
    }

    private synchronized void baG() {
        Point point = this.hdh.clq();
        if (point == null) {
            return;
        }
        List list = this.hdh.clr();
        cq cq2 = new cq();
        cq2.getDefaultSize().height = 10;
        cq2.getDefaultSize().width = 10;
        cq2.c(Color.cyan);
        cq2.a(Color.cyan);
        cq2.a(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
        cq2.a(point);
        list.clear();
        list.add(cq2);
        this.hdh.k(null);
    }

    @Override
    public boolean t(int n2, int n3) {
        if (this.iCl == null) {
            return true;
        }
        o o2 = new o(n2, n3);
        String string = hip.i(o2);
        for (String string2 : this.iCk.keySet()) {
            if (string2.equals(this.iCl)) continue;
            jwc jwc2 = (jwc)this.iCk.get(string2);
            if (!jwc2.jSY.contains(string)) continue;
            return false;
        }
        return true;
    }

    public frh ca() {
        return this.fx;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(hvs hvs2, ListSelectionEvent listSelectionEvent) {
        hvs2.b(listSelectionEvent);
    }

    static /* synthetic */ void a(hvs hvs2, KeyEvent keyEvent) {
        hvs2.c(keyEvent);
    }

    static /* synthetic */ void a(hvs hvs2, ActionEvent actionEvent) {
        hvs2.q(actionEvent);
    }

    static /* synthetic */ void b(hvs hvs2, ActionEvent actionEvent) {
        hvs2.p(actionEvent);
    }

    static /* synthetic */ void c(hvs hvs2, ActionEvent actionEvent) {
        hvs2.cr(actionEvent);
    }

    static /* synthetic */ void d(hvs hvs2, ActionEvent actionEvent) {
        hvs2.cs(actionEvent);
    }

    static /* synthetic */ void e(hvs hvs2, ActionEvent actionEvent) {
        hvs2.ct(actionEvent);
    }

    static /* synthetic */ void f(hvs hvs2, ActionEvent actionEvent) {
        hvs2.cu(actionEvent);
    }

    static /* synthetic */ void b(hvs hvs2, KeyEvent keyEvent) {
        hvs2.d(keyEvent);
    }

    static /* synthetic */ void c(hvs hvs2, KeyEvent keyEvent) {
        hvs2.e(keyEvent);
    }

    static /* synthetic */ void d(hvs hvs2, KeyEvent keyEvent) {
        hvs2.f(keyEvent);
    }

    static /* synthetic */ void g(hvs hvs2, ActionEvent actionEvent) {
        hvs2.cv(actionEvent);
    }

    static /* synthetic */ lfw a(hvs hvs2) {
        return hvs2.hdh;
    }

    static /* synthetic */ JTextField b(hvs hvs2) {
        return hvs2.hdf;
    }

    static /* synthetic */ JTextField c(hvs hvs2) {
        return hvs2.hcZ;
    }

    static /* synthetic */ void d(hvs hvs2) {
        hvs2.baG();
    }
}

