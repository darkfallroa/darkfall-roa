// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.filechooser.FileFilter;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import spenefett.util.SFDarkfallConfig;

public class obj
extends nzd
implements ActionListener,
nwo {
    private JButton[] bwon = null;
    private JButton[] bwoo = null;
    private JButton bwop = new JButton("Convert Animation");
    private JButton bwoq = new JButton("Create Default Files");
    private JButton bwor = new JButton("Load Anim Template");
    private JButton bwos = new JButton("Open BonePicker");
    private nym bwot = new nym("New filename", "DefaultName");
    private nym[] bwou = null;
    private nym[] bwov = null;
    occ bwow = null;
    private oby bwox = null;
    private nvt bwdk = null;
    private List bwoy = ner.rzj();
    oca bwoz;
    private JButton bwpa = new JButton("AutoLoad");
    private Dimension bwny = new Dimension(1080, 550);
    private static int bwpb = 60;
    private JLabel bwpc = new JLabel("Step One:");
    private JLabel bwpd = new JLabel("Step Two:");
    private JLabel bwpe = new JLabel("Step Three:");
    private nna bwpf = null;
    private pyb bwaq = new pyb();
    private Box bwpg = null;
    private obc bwph;
    private nyc bwpi = null;
    private nyc bwpj = null;
    private nyc bwpk = null;
    private nyc bwpl = null;
    private JButton bwpm = new JButton("Open Explorer");
    private JButton bwpn = new JButton("Set Dir");
    private final String bwpo = "x_modelinfo_";
    private nym bwpp;
    private JLabel bwpq = new JLabel("<HTML><b>SFAS SFFile Setup. Drag&Drop into Panel</b></HTML>");
    private List bwpr = ner.rzv();
    private JButton bwps = new JButton("New SFAS SFFile");
    private JButton bwpt = new JButton("Save Part SFFile");
    private JButton bwpu = new JButton("Convert to SFAS Files");
    ocb bwpv;
    private JPanel bwpw = new JPanel();
    nxw bwpx;
    private boolean abf = true;
    public static final String bwpy = "n/a";
    private JCheckBox bwpz = new JCheckBox("Use SFAS SFFile Table", false);
    private JCheckBox bwqa = new JCheckBox("Use SFAS Setup Files ", true);
    private String bwqb = ".\\dfart\\";
    String bwqc;

    public obj() {
        super(false);
        this.setTitle("Animation Convert Dialog");
        this.setPreferredSize(this.bwny);
        this.setMinimumSize(this.bwny);
        this.setClosable(true);
        this.bwox = new oby(this);
        this.bwpf = new nna();
        this.bwpf.dyt(1);
        this.bwpf.acb(new String[]{"Whole Animation"});
        Map map2 = ner.rzk();
        this.bwpf.abk(map2);
        this.thf();
        this.bwoz = new oca(this);
        this.bwpv = new ocb(this);
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void thf() {
        if (this.bwpg != null) {
            this.thg();
            return;
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        this.bwor.setToolTipText("<HTML>Change the Number of Parts.</HTML>");
        this.bwor.addActionListener(new obk(this));
        if (this.bwpg == null) {
            this.bwpg = Box.createVerticalBox();
        }
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        this.thg();
        jPanel2.add(this.bwpz);
        jPanel2.add(this.bwqa);
        this.bwpm.setToolTipText("Opens the SFFile Explorer in the Animation PSK Files directory.");
        this.bwpm.addActionListener(new obp(this));
        jPanel2.add(this.bwpm);
        this.bwpn.setToolTipText("Sets the Animation Files directory.");
        this.bwpn.addActionListener(new obq(this));
        jPanel2.add(this.bwpn);
        jPanel2.add(this.bwpc);
        this.bwpa.setToolTipText("<HTML>Tries to Auto-load <b>all</b> Animation information</HTML>");
        this.bwpa.addActionListener(new obr(this));
        jPanel2.add(this.bwpa);
        jPanel2.add(this.bwpd);
        this.bwop.setToolTipText("<HTML>Converts the Animation</HTML>");
        this.bwop.addActionListener(new obs(this));
        jPanel2.add(this.bwop);
        jPanel2.add(this.bwpe);
        this.bwoq.setToolTipText("<HTML><b>Press this button if you havent converted this object before.</b></HTML>");
        this.bwoq.addActionListener(new obt(this));
        jPanel2.add(this.bwoq);
        this.bwos.setToolTipText("<HTML><b>Press this button to adjust remove bones from animationSets.</b></HTML>");
        this.bwos.addActionListener(new obu(this));
        jPanel2.add(this.bwos);
        JScrollPane jScrollPane = new JScrollPane(this.bwpg);
        this.aad(jPanel3);
        jPanel.add((Component)jPanel3, "East");
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        this.bwhv.add((Component)jPanel, "Center");
    }

    private void thg() {
        Object object;
        this.bwpg.removeAll();
        JPanel jPanel = new JPanel(new FlowLayout(0));
        this.bwot.ebu(20);
        jPanel.add(this.bwot);
        jPanel.setBorder(BorderFactory.createEtchedBorder());
        jPanel.add(this.bwor);
        this.bwpg.add(jPanel);
        jPanel = new JPanel(new FlowLayout(0));
        this.bwpj = new nyc("Cull Bones With Same Key", true, false);
        this.bwpj.setToolTipText("<HTML>Removes bones where all the keys are equal, and effectively creates a partial animationset if there are any such keys. <BR><B>Default is Checked (TRUE)</B>.</HTML>");
        jPanel.add(this.bwpj);
        this.bwpl = new nyc("Cull Unused Bones", false, false);
        this.bwpl.setToolTipText("<HTML>Removes Unused bones. <BR><B>Default is UnChecked (FALSE)</B>.</HTML>");
        jPanel.add(this.bwpl);
        this.bwpi = new nyc("Anim From Char.Studio", false, false);
        this.bwpi.setToolTipText("<HTML>If Animation was created with Character Studio<BR>then check this checkbox.</HTML>");
        jPanel.add(this.bwpi);
        this.bwpk = new nyc("Smooth Model", true, false);
        this.bwpk.setToolTipText("<HTML>Applies smoothing to the model, if checked.</HTML>");
        jPanel.add(this.bwpk);
        this.bwpg.add(jPanel);
        jPanel = null;
        int n = 1;
        String[] stringArray = new String[]{"Whole Animation"};
        if (this.bwpf != null) {
            n = this.bwpf.snt();
            stringArray = this.bwpf.snu();
        }
        this.bwou = new nym[n];
        this.bwov = new nym[n];
        this.bwoo = new JButton[n];
        this.bwon = new JButton[n];
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        this.bwpp = new nym("Master PSK file", "");
        this.bwpp.ebu(bwpb);
        if (this.bwpf != null && !((String)(object = this.bwpf.snv())).equals("")) {
            this.bwpp.bvb((String)object + ".psk");
        }
        jPanel2.add(this.bwpp);
        jPanel2.setBorder(BorderFactory.createEtchedBorder());
        object = new JButton("..");
        ((JComponent)object).setToolTipText("<HTML>Loads the Master PSK SFFile</HTML>");
        ((AbstractButton)object).addActionListener(new obv(this));
        jPanel2.add((Component)object);
        this.bwpg.add(jPanel2);
        for (int i = 0; i < n; ++i) {
            jPanel = new JPanel(new FlowLayout(2));
            jPanel.setBorder(BorderFactory.createTitledBorder("Part[" + stringArray[i] + "]"));
            jPanel.setPreferredSize(new Dimension(350, 130));
            object = new JPanel(new FlowLayout());
            this.bwov[i] = new nym("PSK file", "", false);
            this.bwov[i].ebu(bwpb);
            ((Container)object).add(this.bwov[i]);
            ((JComponent)object).setBorder(BorderFactory.createEtchedBorder());
            this.bwoo[i] = new JButton("..");
            this.bwoo[i].setToolTipText("<HTML>Loads the PSK SFFile</HTML>");
            int n2 = i;
            this.bwoo[i].addActionListener(new obw(this, n2));
            ((Container)object).add(this.bwoo[i]);
            jPanel.add((Component)object);
            object = new JPanel(new FlowLayout());
            this.bwou[i] = new nym("Modelinfo file", "", false);
            this.bwou[i].ebu(bwpb);
            ((Container)object).add(this.bwou[i]);
            ((JComponent)object).setBorder(BorderFactory.createEtchedBorder());
            this.bwon[i] = new JButton("..");
            this.bwon[i].setToolTipText("<HTML>Loads the Modelinfo SFFile</HTML>");
            n2 = i;
            this.bwon[i].addActionListener(new obl(this, n2));
            ((Container)object).add(this.bwon[i]);
            jPanel.add((Component)object);
            this.bwpg.add(jPanel);
        }
        obx obx2 = new obx(this, new BorderLayout());
        obx2.setPreferredSize(new Dimension(360, 100));
        this.aac(obx2);
        this.bwpg.add(obx2);
    }

    private void aac(JPanel jPanel) {
        obz obz2 = new obz(this.bwoy);
        this.bwow = new occ(obz2);
        this.bwow.setToolTipText("Doubleclick on a SFAS-file to Open the bone-picker dialog");
        this.bwow.addMouseListener(this.bwox);
        this.bwow.setSelectionMode(2);
        JTableHeader jTableHeader = this.bwow.getTableHeader();
        this.bwow.setShowVerticalLines(true);
        this.bwow.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.bwow.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.bwow);
        jPanel.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        jPanel.add(jScrollPane);
    }

    private void aad(JPanel jPanel) {
        JPanel jPanel2 = new JPanel();
        JPanel jPanel3 = new JPanel();
        jPanel2.add(this.bwpq);
        this.bwpw.setLayout(new BoxLayout(this.bwpw, 1));
        this.aae(this.bwpw);
        this.bwps.setToolTipText("Adds a new SFASFile");
        this.bwps.addActionListener(new obm(this));
        jPanel3.add(this.bwps);
        this.bwpt.setToolTipText("Create a new SFAS SFFile, and add to list.");
        this.bwpt.addActionListener(new obn(this));
        jPanel3.add(this.bwpt);
        this.bwpu.setToolTipText("Converts the Files in the list-panels to SFAS Files.");
        this.bwpu.addActionListener(new obo(this));
        jPanel3.add(this.bwpu);
        jPanel.add((Component)jPanel2, "North");
        jPanel.add((Component)this.bwpw, "Center");
        jPanel.add((Component)jPanel3, "South");
    }

    private void aae(JPanel jPanel) {
        this.bwpr.clear();
        jPanel.removeAll();
        Set set2 = this.bwpf.snw().keySet();
        for (String string : set2) {
            List list;
            if (string == null || (list = (List)this.bwpf.snw().get(string)) == null) continue;
            nxx nxx2 = new nxx(list, string, true);
            nxx2.bvi(".psa");
            nxx2.aab(this);
            nxx2.bqr(true);
            this.bwpr.add(nxx2);
            nxx2.setDropTarget(new DropTarget(this, 1, new pwj(), true));
            nxx2.addMouseListener(this.bwox);
            jPanel.add(nxx2);
        }
    }

    void thh() {
        this.bwpf.abk(this.thk());
        Object object = JOptionPane.showInternalInputDialog(this, "New SFAS Filename (Input will be lowercased)", "New SFASFile", 3);
        if (object != null) {
            if (!((String)(object = ((String)object).toLowerCase())).endsWith(".sfas")) {
                object = (String)object + ".sfas";
            }
            this.bwpf.snw().put(object, ner.rzj());
            this.aae(this.bwpw);
            this.bwpw.revalidate();
        }
    }

    void thi() {
        lwo lwo2 = new lwo();
        this.bwpf.abk(this.thk());
        lwo2.aab(this.bwpf);
    }

    void thj() {
        nhv.aav(0, this.getClass().getName(), "convertFilesButton_actionPerformed() : Converting PSA to SFAS!");
        assert (this.bwdk != null) : "Worldbuilder Desktop is null! FIX THIS";
        Map map2 = this.thk();
        int n = 0;
        for (Map.Entry entry : map2.entrySet()) {
            String string = (String)entry.getKey();
            List list = (List)entry.getValue();
            String string2 = SFDarkfallConfig.bprh + "mesh/sfa/" + string;
            String[] stringArray = new String[list.size()];
            int n2 = 0;
            for (Object object : list) {
                stringArray[n2] = object;
                ++n2;
                ++n;
            }
            String string3 = this.bwpp.ter();
            if (!new lqo(string3).exists()) {
                Object object;
                object = "PSK Master SFFile [" + (String)string3 + "] does not exist!";
                nhv.aav(5, this.getClass().getName(), "convertFilesButton_actionPerformed() : " + (String)object);
                JOptionPane.showInternalMessageDialog(this, object, "Error", 0);
            }
            int n3 = 16;
            njh[] njhArray = this.the();
            if (njhArray != null) {
                nhv.aav(0, this.getClass().getName(), "convertAnimation() : ConvertType = SFWorldbuilderResourceSkinnedConversionMessage.ConvertActorXToSFAMRemoveSelectedBones");
            }
            if (njhArray == null) {
                njhArray = new njh[]{new njh()};
            } else {
                nhv.aav(0, this.getClass().getSimpleName(), "convertAnimation() : Using ExcludeArray, with [" + njhArray.length + "] excluded bones");
            }
            hgx hgx2 = (hgx)this.bwdk.aac(4110);
            hgx2.cwd(n3);
            hgx2.axw(bwpy);
            hgx2.axx(bwpy);
            hgx2.abm(stringArray);
            hgx2.axy(string3);
            hgx2.axz(bwpy);
            hgx2.aya(string2);
            hgx2.ayb(string3);
            hgx2.bjv(this.bwdk.kbu());
            hgx2.bad(this.bwpj.tfp());
            hgx2.bae(this.bwpl.tfp());
            hgx2.baf(false);
            hgx2.bag(this.bwpi.tfp());
            hgx2.aaa(njhArray);
            this.bwdk.aaa(hgx2);
        }
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "ConvertButton_actionPerformed() : Got Exception in Sleep() ->" + exception.getMessage());
        }
        String string = "Converted [" + map2.size() + "] SFAS Files with [" + n + "] PSA files.";
        JOptionPane.showInternalMessageDialog(this, string);
    }

    private Map thk() {
        Map map2 = ner.rzk();
        for (nxx nxx2 : this.bwpr) {
            nxw nxw2 = (nxw)nxx2.tfn();
            String string = nxx2.tfo();
            ArrayList arrayList = ner.rzj();
            for (int i = 0; i < ((DefaultListModel)nxw2.getModel()).size(); ++i) {
                arrayList.add(((DefaultListModel)nxw2.getModel()).getElementAt(i));
            }
            map2.put(string, arrayList);
        }
        return map2;
    }

    void abq(lqo lqo2) {
        if (lqo2 != null) {
            String string = lqo2.getAbsolutePath().toLowerCase();
            if (string.endsWith(".sfas")) {
                ((obz)this.bwow.getModel()).bvq(string);
            } else {
                JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "Must drop SFAS (*.sfas) files into this window!", "Drop Error", 0);
            }
        }
    }

    void aay(ActionEvent actionEvent) {
        this.thl();
    }

    void thl() {
        if (this.bwqc == null) {
            JOptionPane.showInternalMessageDialog(this, "Must choose a PSA file!");
            return;
        }
        if (this.bwph != null) {
            // empty if block
        }
        this.bwph = new obc(this.bwdk, this.bwqc);
        this.bwdk.tdt().add(this.bwph);
        this.bwph.setLocation(0, this.bwny.height);
        this.bwph.setVisible(true);
    }

    void thm() {
        String string = this.bqw(true);
        pxa pxa2 = null;
        FileFilter[] fileFilterArray = new FileFilter[4];
        fileFilterArray[0] = pxa2;
        pxa2 = new pxa("*", "All Files");
        pxa2 = new pxa("sfas", "SFAS AnimFiles");
        fileFilterArray[1] = pxa2;
        pxa2 = new pxa("psk", "PSK AnimFiles");
        fileFilterArray[2] = pxa2;
        pxa2 = new pxa("psa", "PSA AnimFiles");
        fileFilterArray[3] = pxa2;
        ooe ooe2 = new ooe(this.bwdk.tdt(), string, fileFilterArray, true);
        ooe2.aaa(this.bwdk);
        this.bwdk.tdt().add(ooe2);
        ooe2.setVisible(true);
    }

    private String bqw(boolean bl) {
        if (bl) {
            lqo lqo2 = new lqo(this.bwqb);
            String string = lqo2.getParent();
            if (string == null) {
                string = this.bwqb;
            }
            return string;
        }
        return this.bwqb;
    }

    void thn() {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(this.bqw(true));
            nwx2.setFileSelectionMode(1);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        if (n == 0) {
            String string = nwx2.tfa().getAbsolutePath();
            if (this.bwpf != null) {
                this.bwpf.blq(string);
            }
            nhv.aav(0, this.getClass().getName(), "loadPartFile() : Setting Dir!");
            for (int i = 0; i < this.bwpf.snt(); ++i) {
                this.bwov[i].bvb(string + File.separator + this.bwov[i].ter());
                this.bwou[i].bvb(string + File.separator + this.bwou[i].ter());
            }
            this.bwpp.bvb(string + File.separator + this.bwpp.ter());
        }
    }

    void aaa(ActionEvent actionEvent, int n) {
        lqo lqo2 = this.aaa(new pxa("psk", "PSK Files (*.psk)"), SFDarkfallConfig.bprh);
        if (lqo2 != null) {
            this.bwov[n].bvb(lqo2.getAbsolutePath());
        }
    }

    void aab(ActionEvent actionEvent, int n) {
        lqo lqo2 = this.aaa(new pxa("log", "Model Info Files (*.log)"), SFDarkfallConfig.bprh);
        if (lqo2 != null) {
            this.bwou[n].bvb(lqo2.getAbsolutePath());
        }
    }

    void aaz(ActionEvent actionEvent) {
        String string = this.bqw(false);
        lqo lqo2 = this.aaa(new pxa("psk", "PSK Files (*.psk)"), string);
        if (lqo2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "AutoLoadButton_actionPerformed() : No file.");
            return;
        }
        if (this.bwph != null) {
            this.bwph.dispose();
            this.bwph = null;
        }
        String string2 = null;
        String string3 = null;
        String string4 = null;
        String string5 = lqo2.getAbsolutePath();
        string5 = string5.substring(string5.lastIndexOf(File.separator) + 1);
        string5 = string5.substring(0, string5.lastIndexOf("."));
        String string6 = lqo2.getAbsolutePath();
        string6 = string6.substring(0, string6.lastIndexOf(File.separator) + 1);
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "AutoLoadButton_actionPerformed() : BaseFilename is : " + string5);
        this.bwqb = string6;
        string2 = lqo2.getAbsolutePath();
        if (!new lqo(string2).exists()) {
            JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "PSK SFFile [" + string2 + "] does not exist!", "Error Autoloading Animation files", 0);
        } else {
            this.bwov[0].bvb(string2);
            this.bwpp.bvb(string2);
        }
        string4 = string5;
        this.bwot.bvb(string4);
        string3 = string6 + "X_ModelInfo_" + string5 + ".LOG";
        if (!new lqo(string3).exists()) {
            JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "ModelInfoFile SFFile [" + string3 + "] does not exist!", "Error Autoloading Animation files", 0);
        } else {
            this.bwou[0].bvb(string3);
        }
        Object object = this.bqw(true);
        object = (String)object + File.separator + "psa";
        lqo lqo3 = new lqo((String)object);
        if (!lqo3.exists()) {
            return;
        }
        lqo[] lqoArray = lqo3.qlt();
        ArrayList arrayList = ner.rzj();
        int n = lqoArray.length;
        for (int i = 0; i < n; ++i) {
            String string7 = lqoArray[i].getAbsolutePath().toLowerCase();
            if (!string7.endsWith(".psa")) continue;
            arrayList.add(string7);
        }
        this.bwpr.clear();
        this.bwpf.abk(this.thk());
        Object object2 = string5;
        if (object2 != null) {
            if (!((String)(object2 = ((String)object2).toLowerCase())).endsWith(".sfas")) {
                object2 = (String)object2 + ".sfas";
            }
            this.bwpf.snw().put(object2, arrayList);
            this.aae(this.bwpw);
            this.bwpw.revalidate();
        }
    }

    private lqo aaa(pxa pxa2, String string) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        lqo lqo2 = null;
        if (n == 0) {
            lqo2 = nwx2.tfa();
        }
        return lqo2;
    }

    void tho() {
        Object object2;
        String[] stringArray;
        boolean bl = false;
        int n = 1;
        String[] stringArray2 = null;
        ArrayList arrayList = ner.rzj();
        if (this.bwpf.snt() > 1) {
            n = this.bwpf.snt();
            stringArray2 = new String[n];
        }
        if (this.bwpf != null && this.bwqa.isSelected()) {
            stringArray = this.bwpf.snw();
            object2 = null;
            object2 = stringArray.keySet();
            Iterator iterator = object2.iterator();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                int n2 = string.lastIndexOf(File.separator);
                if (n2 != -1) {
                    string = string.substring(n2 + 1);
                }
                arrayList.add(string);
            }
        }
        if (this.bwpz.isSelected()) {
            for (Object object2 : this.bwoy) {
                int n3 = ((String)object2).lastIndexOf(File.separator);
                if (n3 != -1) {
                    object2 = ((String)object2).substring(n3 + 1);
                }
                arrayList.add(object2);
            }
        }
        if (arrayList.isEmpty()) {
            JOptionPane.showMessageDialog(this.bwdk.tdt(), "Could not Convert [" + this.bwpp.ter() + "]. No SFAS Files found!", "Error Creating XML file", 0);
            return;
        }
        stringArray = arrayList.toArray(new String[arrayList.size()]);
        object2 = this.bwot.ter();
        System.out.println("\n\nNUMBER OF PARTS IS [" + n + "]\n\n");
        for (int i = 0; i < n; ++i) {
            if (n > 1) {
                assert (stringArray2 != null);
                object2 = this.bwov[i].ter();
                object2 = ((String)object2).substring(((String)object2).lastIndexOf(File.separator) + 1);
                stringArray2[i] = object2 = ((String)object2).substring(0, ((String)object2).lastIndexOf("."));
            }
            if (!(bl = this.abo((String)object2, i))) {
                JOptionPane.showMessageDialog(this.bwdk.tdt(), "Could not convert Animation! Check debug output!", "Error converting Animation", 0);
                return;
            }
            if (n != 1 || (bl = this.aaa((String)object2, new String[]{object2}, stringArray, true))) continue;
            JOptionPane.showMessageDialog(this.bwdk.tdt(), "Could not create XML file for [" + (String)object2 + "]", "Error Creating XML file", 0);
        }
        if (n > 1) {
            object2 = this.bwot.ter();
            System.out.println("Should be Saving this Multipart-Animation to [" + (String)object2 + "]");
            bl = this.aaa((String)object2, stringArray2, stringArray, true);
            if (!bl) {
                JOptionPane.showMessageDialog(this.bwdk.tdt(), "Could not create Multipart Anim XML file for [" + (String)object2 + "]", "Error Creating XML file", 0);
            }
        }
        JOptionPane.showInternalMessageDialog(this, "Animation convertion done. Look in DOS window for any errors.", "Convertion", 1);
    }

    private boolean abo(String string, int n) {
        lqo lqo2 = new lqo(this.bwou[n].ter());
        lqo lqo3 = new lqo(this.bwov[n].ter());
        if (string.lastIndexOf(".") > 0) {
            String string2 = "Animation Filename [" + string + "] is invalid!";
            nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : " + string2);
            JOptionPane.showMessageDialog(this.bwdk.tdt(), string2, "Error converting Animation", 0);
            return false;
        }
        if (!lqo2.exists() || !lqo3.exists()) {
            nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : \nModelInfoFile.exists()=" + lqo2.exists() + " [" + String.valueOf(lqo2) + "]\nPSKFile.exists()" + lqo3.exists() + "[" + String.valueOf(lqo3) + "]\n(AnimationPSAFiles.size() > 0) = " + (this.bwoy.size() > 0));
            return false;
        }
        this.bvp(string);
        int n2 = 8;
        String string3 = SFDarkfallConfig.bprh + "mesh/sfa/" + string + ".sfam";
        String string4 = this.bwpp.ter();
        hgx hgx2 = (hgx)this.bwdk.aac(4110);
        hgx2.axw(bwpy);
        hgx2.axx(lqo2.getAbsolutePath());
        hgx2.axy(lqo3.getAbsolutePath());
        hgx2.axz(string3);
        hgx2.aya(bwpy);
        hgx2.bjv(this.bwdk.kbu());
        hgx2.cwd(n2);
        njh[] njhArray = new njh[]{new njh()};
        hgx2.aaa(njhArray);
        hgx2.bad(this.bwpj.tfp());
        hgx2.ayb(string4);
        hgx2.bae(this.bwpl.tfp());
        hgx2.bag(this.bwpi.tfp());
        hgx2.bah(this.bwpk.tfp());
        hgx2.baf(false);
        this.bwdk.aaa(hgx2);
        if (this.abf) {
            nhv.aav(0, this.getClass().getName(), "convertAnimation() : -- Sending ResourceSkinned Conversion Message Params = XFilename = " + hgx2.lva() + "\nModelInfoFile = " + hgx2.lvb() + "\nPSKFile = " + hgx2.lvc() + "\n");
        }
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : Got Exception in Sleep() ->" + exception.getMessage());
        }
        return true;
    }

    private njh[] the() {
        if (this.bwph == null) {
            return null;
        }
        return this.bwph.the();
    }

    private boolean aaa(String object, String[] stringArray, String[] stringArray2, boolean bl) {
        lqo lqo2;
        lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml/animations/");
        lqo lqo4 = new lqo((String)object);
        int n = ((String)object).lastIndexOf(".");
        if (n > 0) {
            object = ((String)object).substring(0, n);
        }
        object = (String)object + ".xml";
        lqo lqo5 = new lqo(String.valueOf(lqo3) + File.separator + (String)object);
        if (lqo5.exists()) {
            bl = false;
        }
        if ((lqo2 = this.bwaq.aaa(lqo4, lqo3, stringArray, stringArray2)) == null) {
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : XMLSaveFile was null!");
            return false;
        }
        if (bl) {
            hgs hgs2 = (hgs)this.bwdk.aac(4107);
            hgs2.cvv(32);
            hgs2.azy(false);
            hgs2.setXMLFileName(lqo2.getAbsolutePath());
            hgs2.ata(lqo2.getAbsolutePath());
            hgs2.bju(this.bwdk.kbu());
            hgs2.azx(true);
            hgs2.axf("1");
            hgs2.setScale(0.0254f);
            hgs2.aae(lqo2);
            hgs2.axg(lqo2.getAbsolutePath());
            hgs2.axh(lqo2.getAbsolutePath());
            hgs2.axe(lqo2.getAbsolutePath() + "u");
            hgs2.azw(false);
            hgs2.azz(true);
            this.bwdk.aaa(hgs2);
        }
        return true;
    }

    private void bvp(String string) {
        String string2 = SFDarkfallConfig.bprh + "mesh/sfa/";
        lqo lqo2 = null;
        lqo lqo3 = null;
        lqo2 = new lqo(string2 + string);
        lqo3 = new lqo(string2 + "bkp" + File.separator + string);
        if (lqo3.exists()) {
            lqo3.delete();
        }
        if (lqo2.exists()) {
            boolean bl = lqo2.renameTo(lqo3);
            if (bl) {
                lqo2.delete();
            } else {
                nhv.aav(5, this.getClass().getName(), "Renaming SFFile [" + String.valueOf(lqo2) + "] to [" + String.valueOf(lqo3) + "]");
            }
        }
    }

    void aba(ActionEvent actionEvent) {
        this.thp();
        JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "Animation Files created.", "Create Default Files", 1);
    }

    private void thp() {
        lqo lqo2 = new lqo(this.bwot.ter());
        Object object = lqo2.getName();
        int n = ((String)object).lastIndexOf(".");
        if (n > 0) {
            object = ((String)object).substring(0, n);
        }
        object = (String)object + ".xml";
        lwq lwq2 = new lwq();
        String string = null;
        if (this.bwpf != null) {
            string = this.bwpf.lfj();
        }
        lwq2.ach((String)object, string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bwpx != null) {
            nhv.aav(0, this.getClass().getName(), "actionPerformed() : PoupSource is being used.");
            nxw nxw2 = this.bwpx;
            if (actionEvent.getActionCommand().equals("Remove Selected")) {
                Object[] objectArray = nxw2.getSelectedValues();
                if (objectArray != null) {
                    for (int i = 0; i < objectArray.length; ++i) {
                        ((DefaultListModel)nxw2.getModel()).removeElement(objectArray[i]);
                        nhv.aav(0, this.getClass().getName(), "actionPerformed() : Removing SFAS SFFile [" + String.valueOf(objectArray[i]) + "]");
                    }
                }
            } else if (actionEvent.getActionCommand().equals("Remove Whole SFAS SFFile")) {
                if (this.bwpx.tfh() != null) {
                    String string = nxw2.tfh().tfo();
                    this.bwpf.snw().remove(string);
                    this.aae(this.bwpw);
                    this.bwpw.revalidate();
                } else {
                    nhv.aav(0, this.getClass().getName(), "actionPerformed() : Shit. Parent = " + String.valueOf(nxw2.getParent()));
                }
            } else if (actionEvent.getActionCommand().equals("Rename SFAS SFFile")) {
                if (this.bwpx.tfh() != null) {
                    String string = nxw2.tfh().tfo();
                    String string2 = JOptionPane.showInputDialog(this, "Rename SFAS SFFile", string);
                    if (string2 != null) {
                        Map map2 = this.thk();
                        Object v = map2.remove(string);
                        if (v == null) {
                            nhv.aav(5, this.getClass().getName(), "actionPerformed() : PSAFiles List is null!! Error");
                            assert (false);
                            return;
                        }
                        map2.put(string2, v);
                        this.bwpf.abk(map2);
                        this.aae(this.bwpw);
                        this.bwpw.revalidate();
                    }
                } else {
                    nhv.aav(0, this.getClass().getName(), "actionPerformed() : Shit. Parent = " + String.valueOf(nxw2.getParent()));
                }
            } else if (actionEvent.getActionCommand().equals("Refresh")) {
                nxw2.revalidate();
            }
            this.bwpx = null;
        } else {
            nhv.aav(0, this.getClass().getName(), "actionPerformed() : Popupsource == null");
            if (actionEvent.getActionCommand().equals("Refresh")) {
                this.bwow.repaint();
            } else if (actionEvent.getActionCommand().equals("Remove")) {
                int n = this.bwow.getSelectedRow();
                obz obz2 = (obz)this.bwow.getModel();
                String string = obz2.ece(n);
                this.bwoy.remove(string);
                this.bwow.repaint();
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "actionPerformed() : Removing PSAFilename: " + string);
            }
        }
    }

    void thq() {
        String string = SFDarkfallConfig.bprh + "xml-files/object/animation/parts/";
        lqo lqo2 = this.aaa(new pxa("xml", "Part Files (*.xml)"), string);
        if (lqo2 != null) {
            lvm lvm2 = new lvm();
            this.bwpf = lvm2.bjf(lqo2.getName());
            if (this.bwpf == null) {
                nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "loadPartFile() : PartFile is null!");
                return;
            }
            this.thg();
            this.bwpp.bvb(this.bwpf.qwg() + File.separator + this.bwpf.snv() + ".psk");
            if (this.bwpf.snv() != null && !this.bwpf.snv().equals("")) {
                nhv.aav(0, this.getClass().getName(), "loadPartFile() : Setting names!");
                String string2 = this.bwpf.snv();
                this.bwot.bvb(string2);
                String string3 = null;
                String string4 = null;
                String[] stringArray = this.bwpf.snu();
                for (int i = 0; i < this.bwpf.snt(); ++i) {
                    string3 = string2 + "_" + stringArray[i] + ".psk";
                    string4 = "x_modelinfo_" + string2 + "_" + stringArray[i] + ".log";
                    this.bwov[i].bvb(this.bwpf.qwg() + File.separator + string3);
                    this.bwou[i].bvb(this.bwpf.qwg() + File.separator + string4);
                }
                this.aae(this.bwpw);
                this.bwpw.revalidate();
            }
            this.validate();
            this.repaint();
        }
    }

    @Override
    public String bva(String string) {
        String string2 = string;
        return string2;
    }
}

