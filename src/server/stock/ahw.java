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

public class ahw
extends dqj
implements ActionListener,
kec {
    private JButton[] aym = null;
    private JButton[] ayn = null;
    private JButton ayo = new JButton("Convert Animation");
    private JButton ayp = new JButton("Create Default Files");
    private JButton ayq = new JButton("Load Anim Template");
    private JButton ayr = new JButton("Open BonePicker");
    private gzz ays = new gzz("New filename", "DefaultName");
    private gzz[] ayt = null;
    private gzz[] ayu = null;
    private abo ayv = null;
    private iau ayw = null;
    private frh fx = null;
    private List ayx = kvs.cgy();
    private bso ayy;
    private JButton ayz = new JButton("AutoLoad");
    private Dimension dP = new Dimension(1080, 550);
    private static int ayA = 60;
    private JLabel ayB = new JLabel("Step One:");
    private JLabel ayC = new JLabel("Step Two:");
    private JLabel ayD = new JLabel("Step Three:");
    private iyb ayE = null;
    private crp ayF = new crp();
    private Box ayG = null;
    private boy ayH;
    private dwq ayI = null;
    private dwq ayJ = null;
    private dwq ayK = null;
    private dwq ayL = null;
    private JButton ayM = new JButton("Open Explorer");
    private JButton ayN = new JButton("Set Dir");
    private final String ayO = "x_modelinfo_";
    private gzz ayP;
    private JLabel Oc = new JLabel("<HTML><b>SFAS SFFile Setup. Drag&Drop into Panel</b></HTML>");
    private List ayQ = kvs.cgL();
    private JButton ayR = new JButton("New SFAS SFFile");
    private JButton ayS = new JButton("Save Part SFFile");
    private JButton ayT = new JButton("Convert to SFAS Files");
    private hxr ayU;
    private JPanel ayV = new JPanel();
    private dwp ayW;
    private boolean bX = true;
    public static final String EMPTY_STRING = "n/a";
    private JCheckBox ayX = new JCheckBox("Use SFAS SFFile Table", false);
    private JCheckBox ayY = new JCheckBox("Use SFAS Setup Files ", true);
    private String ayZ = ".\\dfart\\";
    private String aza;

    public ahw() {
        super(false);
        this.setTitle("Animation Convert Dialog");
        this.setPreferredSize(this.dP);
        this.setMinimumSize(this.dP);
        this.setClosable(true);
        this.ayw = new iau(this);
        this.ayE = new iyb();
        this.ayE.Ev(1);
        this.ayE.z(new String[]{"Whole Animation"});
        Map map2 = kvs.cgz();
        this.ayE.w(map2);
        this.wo();
        this.ayy = new bso(this);
        this.ayU = new hxr(this);
        this.pack();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void wo() {
        if (this.ayG != null) {
            this.wp();
            return;
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        this.ayq.setToolTipText("<HTML>Change the Number of Parts.</HTML>");
        this.ayq.addActionListener(new fts(this));
        if (this.ayG == null) {
            this.ayG = Box.createVerticalBox();
        }
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        this.wp();
        jPanel2.add(this.ayX);
        jPanel2.add(this.ayY);
        this.ayM.setToolTipText("Opens the SFFile Explorer in the Animation PSK Files directory.");
        this.ayM.addActionListener(new ftu(this));
        jPanel2.add(this.ayM);
        this.ayN.setToolTipText("Sets the Animation Files directory.");
        this.ayN.addActionListener(new ftt(this));
        jPanel2.add(this.ayN);
        jPanel2.add(this.ayB);
        this.ayz.setToolTipText("<HTML>Tries to Auto-load <b>all</b> Animation information</HTML>");
        this.ayz.addActionListener(new ftp(this));
        jPanel2.add(this.ayz);
        jPanel2.add(this.ayC);
        this.ayo.setToolTipText("<HTML>Converts the Animation</HTML>");
        this.ayo.addActionListener(new fto(this));
        jPanel2.add(this.ayo);
        jPanel2.add(this.ayD);
        this.ayp.setToolTipText("<HTML><b>Press this button if you havent converted this object before.</b></HTML>");
        this.ayp.addActionListener(new ftr(this));
        jPanel2.add(this.ayp);
        this.ayr.setToolTipText("<HTML><b>Press this button to adjust remove bones from animationSets.</b></HTML>");
        this.ayr.addActionListener(new ftq(this));
        jPanel2.add(this.ayr);
        JScrollPane jScrollPane = new JScrollPane(this.ayG);
        this.d(jPanel3);
        jPanel.add((Component)jPanel3, "East");
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        this.ezQ.add((Component)jPanel, "Center");
    }

    private void wp() {
        Object object;
        this.ayG.removeAll();
        JPanel jPanel = new JPanel(new FlowLayout(0));
        this.ays.md(20);
        jPanel.add(this.ays);
        jPanel.setBorder(BorderFactory.createEtchedBorder());
        jPanel.add(this.ayq);
        this.ayG.add(jPanel);
        jPanel = new JPanel(new FlowLayout(0));
        this.ayJ = new dwq("Cull Bones With Same Key", true, false);
        this.ayJ.setToolTipText("<HTML>Removes bones where all the keys are equal, and effectively creates a partial animationset if there are any such keys. <BR><B>Default is Checked (TRUE)</B>.</HTML>");
        jPanel.add(this.ayJ);
        this.ayL = new dwq("Cull Unused Bones", false, false);
        this.ayL.setToolTipText("<HTML>Removes Unused bones. <BR><B>Default is UnChecked (FALSE)</B>.</HTML>");
        jPanel.add(this.ayL);
        this.ayI = new dwq("Anim From Char.Studio", false, false);
        this.ayI.setToolTipText("<HTML>If Animation was created with Character Studio<BR>then check this checkbox.</HTML>");
        jPanel.add(this.ayI);
        this.ayK = new dwq("Smooth Model", true, false);
        this.ayK.setToolTipText("<HTML>Applies smoothing to the model, if checked.</HTML>");
        jPanel.add(this.ayK);
        this.ayG.add(jPanel);
        jPanel = null;
        int n2 = 1;
        String[] stringArray = new String[]{"Whole Animation"};
        if (this.ayE != null) {
            n2 = this.ayE.bLI();
            stringArray = this.ayE.bLJ();
        }
        this.ayt = new gzz[n2];
        this.ayu = new gzz[n2];
        this.ayn = new JButton[n2];
        this.aym = new JButton[n2];
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        this.ayP = new gzz("Master PSK file", "");
        this.ayP.md(ayA);
        if (this.ayE != null && !((String)(object = this.ayE.bLK())).equals("")) {
            this.ayP.k((String)object + ".psk");
        }
        jPanel2.add(this.ayP);
        jPanel2.setBorder(BorderFactory.createEtchedBorder());
        object = new JButton("..");
        ((JComponent)object).setToolTipText("<HTML>Loads the Master PSK SFFile</HTML>");
        ((AbstractButton)object).addActionListener(new fqb(this));
        jPanel2.add((Component)object);
        this.ayG.add(jPanel2);
        for (int i2 = 0; i2 < n2; ++i2) {
            jPanel = new JPanel(new FlowLayout(2));
            jPanel.setBorder(BorderFactory.createTitledBorder("Part[" + stringArray[i2] + "]"));
            jPanel.setPreferredSize(new Dimension(350, 130));
            object = new JPanel(new FlowLayout());
            this.ayu[i2] = new gzz("PSK file", "", false);
            this.ayu[i2].md(ayA);
            ((Container)object).add(this.ayu[i2]);
            ((JComponent)object).setBorder(BorderFactory.createEtchedBorder());
            this.ayn[i2] = new JButton("..");
            this.ayn[i2].setToolTipText("<HTML>Loads the PSK SFFile</HTML>");
            int n3 = i2;
            this.ayn[i2].addActionListener(new fqd(this, n3));
            ((Container)object).add(this.ayn[i2]);
            jPanel.add((Component)object);
            object = new JPanel(new FlowLayout());
            this.ayt[i2] = new gzz("Modelinfo file", "", false);
            this.ayt[i2].md(ayA);
            ((Container)object).add(this.ayt[i2]);
            ((JComponent)object).setBorder(BorderFactory.createEtchedBorder());
            this.aym[i2] = new JButton("..");
            this.aym[i2].setToolTipText("<HTML>Loads the Modelinfo SFFile</HTML>");
            n3 = i2;
            this.aym[i2].addActionListener(new jok(this, n3));
            ((Container)object).add(this.aym[i2]);
            jPanel.add((Component)object);
            this.ayG.add(jPanel);
        }
        lld lld2 = new lld(this, new BorderLayout());
        lld2.setPreferredSize(new Dimension(360, 100));
        this.c(lld2);
        this.ayG.add(lld2);
    }

    private void c(JPanel jPanel) {
        lsi lsi2 = new lsi(this.ayx);
        this.ayv = new abo(lsi2);
        this.ayv.setToolTipText("Doubleclick on a SFAS-file to Open the bone-picker dialog");
        this.ayv.addMouseListener(this.ayw);
        this.ayv.setSelectionMode(2);
        JTableHeader jTableHeader = this.ayv.getTableHeader();
        this.ayv.setShowVerticalLines(true);
        this.ayv.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.ayv.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.ayv);
        jPanel.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        jPanel.add(jScrollPane);
    }

    private void d(JPanel jPanel) {
        JPanel jPanel2 = new JPanel();
        JPanel jPanel3 = new JPanel();
        jPanel2.add(this.Oc);
        this.ayV.setLayout(new BoxLayout(this.ayV, 1));
        this.e(this.ayV);
        this.ayR.setToolTipText("Adds a new SFASFile");
        this.ayR.addActionListener(new jon(this));
        jPanel3.add(this.ayR);
        this.ayS.setToolTipText("Create a new SFAS SFFile, and add to list.");
        this.ayS.addActionListener(new joo(this));
        jPanel3.add(this.ayS);
        this.ayT.setToolTipText("Converts the Files in the list-panels to SFAS Files.");
        this.ayT.addActionListener(new joq(this));
        jPanel3.add(this.ayT);
        jPanel.add((Component)jPanel2, "North");
        jPanel.add((Component)this.ayV, "Center");
        jPanel.add((Component)jPanel3, "South");
    }

    private void e(JPanel jPanel) {
        this.ayQ.clear();
        jPanel.removeAll();
        Set set = this.ayE.bLL().keySet();
        for (String string : set) {
            List list;
            if (string == null || (list = (List)this.ayE.bLL().get(string)) == null) continue;
            lpf lpf2 = new lpf(list, string, true);
            lpf2.rX(".psa");
            lpf2.b(this);
            lpf2.setDropEnabled(true);
            this.ayQ.add(lpf2);
            lpf2.setDropTarget(new DropTarget(this, 1, new fxe(), true));
            lpf2.addMouseListener(this.ayw);
            jPanel.add(lpf2);
        }
    }

    private void wq() {
        this.ayE.w(this.wt());
        String string = JOptionPane.showInternalInputDialog(this, "New SFAS Filename (Input will be lowercased)", "New SFASFile", 3);
        if (string != null) {
            if (!(string = string.toLowerCase()).endsWith(".sfas")) {
                string = string + ".sfas";
            }
            this.ayE.bLL().put(string, kvs.cgy());
            this.e(this.ayV);
            this.ayV.revalidate();
        }
    }

    private void wr() {
        jgf jgf2 = new jgf();
        this.ayE.w(this.wt());
        jgf2.b(this.ayE);
    }

    private void ws() {
        dkh.c(0, this.getClass().getName(), "convertFilesButton_actionPerformed() : Converting PSA to SFAS!");
        assert (this.fx != null) : "Worldbuilder Desktop is null! FIX THIS";
        Map map2 = this.wt();
        int n2 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            String string;
            String string2 = (String)entry.getKey();
            List list = (List)entry.getValue();
            String string3 = hip.igT + "mesh/sfa/" + string2;
            String[] stringArray = new String[list.size()];
            int n3 = 0;
            Object object = list.iterator();
            while (object.hasNext()) {
                stringArray[n3] = string = (String)object.next();
                ++n3;
                ++n2;
            }
            object = this.ayP.ait();
            if (!new jtz((String)object).exists()) {
                string = "PSK Master SFFile [" + (String)object + "] does not exist!";
                dkh.c(5, this.getClass().getName(), "convertFilesButton_actionPerformed() : " + string);
                JOptionPane.showInternalMessageDialog(this, string, "Error", 0);
            }
            int n4 = 16;
            jzf[] jzfArray = this.wy();
            if (jzfArray != null) {
                dkh.c(0, this.getClass().getName(), "convertAnimation() : ConvertType = SFWorldbuilderResourceSkinnedConversionMessage.ConvertActorXToSFAMRemoveSelectedBones");
            }
            if (jzfArray == null) {
                jzfArray = new jzf[]{new jzf()};
            } else {
                dkh.c(0, this.getClass().getSimpleName(), "convertAnimation() : Using ExcludeArray, with [" + jzfArray.length + "] excluded bones");
            }
            ayt ayt2 = (ayt)this.fx.g(4110);
            ayt2.gE(n4);
            ayt2.cX(EMPTY_STRING);
            ayt2.cY(EMPTY_STRING);
            ayt2.g(stringArray);
            ayt2.cZ((String)object);
            ayt2.da(EMPTY_STRING);
            ayt2.db(string3);
            ayt2.dc((String)object);
            ayt2.cv(this.fx.DT());
            ayt2.bU(this.ayJ.awL());
            ayt2.bV(this.ayL.awL());
            ayt2.bW(false);
            ayt2.bX(this.ayI.awL());
            ayt2.a(jzfArray);
            this.fx.a(ayt2);
        }
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "ConvertButton_actionPerformed() : Got Exception in Sleep() ->" + exception.getMessage());
        }
        String string = "Converted [" + map2.size() + "] SFAS Files with [" + n2 + "] PSA files.";
        JOptionPane.showInternalMessageDialog(this, string);
    }

    private Map wt() {
        Map map2 = kvs.cgz();
        for (lpf lpf2 : this.ayQ) {
            dwp dwp2 = (dwp)lpf2.getList();
            String string = lpf2.getTitle();
            ArrayList arrayList = kvs.cgy();
            for (int i2 = 0; i2 < ((DefaultListModel)dwp2.getModel()).size(); ++i2) {
                arrayList.add(((DefaultListModel)dwp2.getModel()).getElementAt(i2));
            }
            map2.put(string, arrayList);
        }
        return map2;
    }

    private void v(jtz jtz2) {
        if (jtz2 != null) {
            String string = jtz2.getAbsolutePath().toLowerCase();
            if (string.endsWith(".sfas")) {
                ((lsi)this.ayv.getModel()).sd(string);
            } else {
                JOptionPane.showInternalMessageDialog(this.fx.aVC(), "Must drop SFAS (*.sfas) files into this window!", "Drop Error", 0);
            }
        }
    }

    private void t(ActionEvent actionEvent) {
        this.wu();
    }

    private void wu() {
        if (this.aza == null) {
            JOptionPane.showInternalMessageDialog(this, "Must choose a PSA file!");
            return;
        }
        if (this.ayH != null) {
            // empty if block
        }
        this.ayH = new boy(this.fx, this.aza);
        this.fx.aVC().add(this.ayH);
        this.ayH.setLocation(0, this.dP.height);
        this.ayH.setVisible(true);
    }

    private void wv() {
        String string = this.bc(true);
        fez fez2 = null;
        FileFilter[] fileFilterArray = new FileFilter[4];
        fileFilterArray[0] = fez2;
        fez2 = new fez("*", "All Files");
        fez2 = new fez("sfas", "SFAS AnimFiles");
        fileFilterArray[1] = fez2;
        fez2 = new fez("psk", "PSK AnimFiles");
        fileFilterArray[2] = fez2;
        fez2 = new fez("psa", "PSA AnimFiles");
        fileFilterArray[3] = fez2;
        dbg dbg2 = new dbg(this.fx.aVC(), string, fileFilterArray, true);
        dbg2.a(this.fx);
        this.fx.aVC().add(dbg2);
        dbg2.setVisible(true);
    }

    private String bc(boolean bl2) {
        if (bl2) {
            jtz jtz2 = new jtz(this.ayZ);
            String string = jtz2.getParent();
            if (string == null) {
                string = this.ayZ;
            }
            return string;
        }
        return this.ayZ;
    }

    private void ww() {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(this.bc(true));
            krn2.setFileSelectionMode(1);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        if (n2 == 0) {
            String string = krn2.lR().getAbsolutePath();
            if (this.ayE != null) {
                this.ayE.setDirectory(string);
            }
            dkh.c(0, this.getClass().getName(), "loadPartFile() : Setting Dir!");
            for (int i2 = 0; i2 < this.ayE.bLI(); ++i2) {
                this.ayu[i2].k(string + File.separator + this.ayu[i2].ait());
                this.ayt[i2].k(string + File.separator + this.ayt[i2].ait());
            }
            this.ayP.k(string + File.separator + this.ayP.ait());
        }
    }

    private void a(ActionEvent actionEvent, int n2) {
        jtz jtz2 = this.a(new fez("psk", "PSK Files (*.psk)"), hip.igT);
        if (jtz2 != null) {
            this.ayu[n2].k(jtz2.getAbsolutePath());
        }
    }

    private void b(ActionEvent actionEvent, int n2) {
        jtz jtz2 = this.a(new fez("log", "Model Info Files (*.log)"), hip.igT);
        if (jtz2 != null) {
            this.ayt[n2].k(jtz2.getAbsolutePath());
        }
    }

    private void u(ActionEvent actionEvent) {
        String string = this.bc(false);
        jtz jtz2 = this.a(new fez("psk", "PSK Files (*.psk)"), string);
        if (jtz2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "AutoLoadButton_actionPerformed() : No file.");
            return;
        }
        if (this.ayH != null) {
            this.ayH.dispose();
            this.ayH = null;
        }
        String string2 = null;
        String string3 = null;
        String string4 = null;
        String string5 = jtz2.getAbsolutePath();
        string5 = string5.substring(string5.lastIndexOf(File.separator) + 1);
        string5 = string5.substring(0, string5.lastIndexOf("."));
        String string6 = jtz2.getAbsolutePath();
        string6 = string6.substring(0, string6.lastIndexOf(File.separator) + 1);
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "AutoLoadButton_actionPerformed() : BaseFilename is : " + string5);
        this.ayZ = string6;
        string2 = jtz2.getAbsolutePath();
        if (!new jtz(string2).exists()) {
            JOptionPane.showInternalMessageDialog(this.fx.aVC(), "PSK SFFile [" + string2 + "] does not exist!", "Error Autoloading Animation files", 0);
        } else {
            this.ayu[0].k(string2);
            this.ayP.k(string2);
        }
        string4 = string5;
        this.ays.k(string4);
        string3 = string6 + "X_ModelInfo_" + string5 + ".LOG";
        if (!new jtz(string3).exists()) {
            JOptionPane.showInternalMessageDialog(this.fx.aVC(), "ModelInfoFile SFFile [" + string3 + "] does not exist!", "Error Autoloading Animation files", 0);
        } else {
            this.ayt[0].k(string3);
        }
        String string7 = this.bc(true);
        string7 = string7 + File.separator + "psa";
        jtz jtz3 = new jtz(string7);
        if (!jtz3.exists()) {
            return;
        }
        jtz[] jtzArray = jtz3.bUB();
        ArrayList arrayList = kvs.cgy();
        int n2 = jtzArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string8 = jtzArray[i2].getAbsolutePath().toLowerCase();
            if (!string8.endsWith(".psa")) continue;
            arrayList.add(string8);
        }
        this.ayQ.clear();
        this.ayE.w(this.wt());
        String string9 = string5;
        if (string9 != null) {
            if (!(string9 = string9.toLowerCase()).endsWith(".sfas")) {
                string9 = string9 + ".sfas";
            }
            this.ayE.bLL().put(string9, arrayList);
            this.e(this.ayV);
            this.ayV.revalidate();
        }
    }

    private jtz a(fez fez2, String string) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            krn2.addChoosableFileFilter(fez2);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        jtz jtz2 = null;
        if (n2 == 0) {
            jtz2 = krn2.lR();
        }
        return jtz2;
    }

    private void wx() {
        Object object2;
        String[] stringArray;
        boolean bl2 = false;
        int n2 = 1;
        String[] stringArray2 = null;
        ArrayList arrayList = kvs.cgy();
        if (this.ayE.bLI() > 1) {
            n2 = this.ayE.bLI();
            stringArray2 = new String[n2];
        }
        if (this.ayE != null && this.ayY.isSelected()) {
            stringArray = this.ayE.bLL();
            object2 = null;
            object2 = stringArray.keySet();
            Iterator iterator = object2.iterator();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                int n3 = string.lastIndexOf(File.separator);
                if (n3 != -1) {
                    string = string.substring(n3 + 1);
                }
                arrayList.add(string);
            }
        }
        if (this.ayX.isSelected()) {
            for (Object object2 : this.ayx) {
                int n4 = ((String)object2).lastIndexOf(File.separator);
                if (n4 != -1) {
                    object2 = ((String)object2).substring(n4 + 1);
                }
                arrayList.add(object2);
            }
        }
        if (arrayList.isEmpty()) {
            JOptionPane.showMessageDialog(this.fx.aVC(), "Could not Convert [" + this.ayP.ait() + "]. No SFAS Files found!", "Error Creating XML file", 0);
            return;
        }
        stringArray = arrayList.toArray(new String[arrayList.size()]);
        object2 = this.ays.ait();
        System.out.println("\n\nNUMBER OF PARTS IS [" + n2 + "]\n\n");
        for (int i2 = 0; i2 < n2; ++i2) {
            if (n2 > 1) {
                assert (stringArray2 != null);
                object2 = this.ayu[i2].ait();
                object2 = ((String)object2).substring(((String)object2).lastIndexOf(File.separator) + 1);
                stringArray2[i2] = object2 = ((String)object2).substring(0, ((String)object2).lastIndexOf("."));
            }
            if (!(bl2 = this.h((String)object2, i2))) {
                JOptionPane.showMessageDialog(this.fx.aVC(), "Could not convert Animation! Check debug output!", "Error converting Animation", 0);
                return;
            }
            if (n2 != 1 || (bl2 = this.a((String)object2, new String[]{object2}, stringArray, true))) continue;
            JOptionPane.showMessageDialog(this.fx.aVC(), "Could not create XML file for [" + (String)object2 + "]", "Error Creating XML file", 0);
        }
        if (n2 > 1) {
            object2 = this.ays.ait();
            System.out.println("Should be Saving this Multipart-Animation to [" + (String)object2 + "]");
            bl2 = this.a((String)object2, stringArray2, stringArray, true);
            if (!bl2) {
                JOptionPane.showMessageDialog(this.fx.aVC(), "Could not create Multipart Anim XML file for [" + (String)object2 + "]", "Error Creating XML file", 0);
            }
        }
        JOptionPane.showInternalMessageDialog(this, "Animation convertion done. Look in DOS window for any errors.", "Convertion", 1);
    }

    private boolean h(String string, int n2) {
        jtz jtz2 = new jtz(this.ayt[n2].ait());
        jtz jtz3 = new jtz(this.ayu[n2].ait());
        if (string.lastIndexOf(".") > 0) {
            String string2 = "Animation Filename [" + string + "] is invalid!";
            dkh.c(5, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : " + string2);
            JOptionPane.showMessageDialog(this.fx.aVC(), string2, "Error converting Animation", 0);
            return false;
        }
        if (!jtz2.exists() || !jtz3.exists()) {
            dkh.c(5, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : \nModelInfoFile.exists()=" + jtz2.exists() + " [" + jtz2 + "]" + "\nPSKFile.exists()" + jtz3.exists() + "[" + jtz3 + "]" + "\n(AnimationPSAFiles.size() > 0) = " + (this.ayx.size() > 0));
            return false;
        }
        this.bY(string);
        int n3 = 8;
        String string3 = hip.igT + "mesh/sfa/" + string + ".sfam";
        String string4 = this.ayP.ait();
        ayt ayt2 = (ayt)this.fx.g(4110);
        ayt2.cX(EMPTY_STRING);
        ayt2.cY(jtz2.getAbsolutePath());
        ayt2.cZ(jtz3.getAbsolutePath());
        ayt2.da(string3);
        ayt2.db(EMPTY_STRING);
        ayt2.cv(this.fx.DT());
        ayt2.gE(n3);
        jzf[] jzfArray = new jzf[]{new jzf()};
        ayt2.a(jzfArray);
        ayt2.bU(this.ayJ.awL());
        ayt2.dc(string4);
        ayt2.bV(this.ayL.awL());
        ayt2.bX(this.ayI.awL());
        ayt2.bY(this.ayK.awL());
        ayt2.bW(false);
        this.fx.a(ayt2);
        if (this.bX) {
            dkh.c(0, this.getClass().getName(), "convertAnimation() : -- Sending ResourceSkinned Conversion Message Params = XFilename = " + ayt2.GM() + "\n" + "ModelInfoFile = " + ayt2.GN() + "\n" + "PSKFile = " + ayt2.GO() + "\n");
        }
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : Got Exception in Sleep() ->" + exception.getMessage());
        }
        return true;
    }

    private jzf[] wy() {
        if (this.ayH == null) {
            return null;
        }
        return this.ayH.wy();
    }

    private boolean a(String string, String[] stringArray, String[] stringArray2, boolean bl2) {
        jtz jtz2;
        jtz jtz3 = new jtz(hip.igT + "xml/animations/");
        jtz jtz4 = new jtz(string);
        int n2 = string.lastIndexOf(".");
        if (n2 > 0) {
            string = string.substring(0, n2);
        }
        string = string + ".xml";
        jtz jtz5 = new jtz(jtz3 + File.separator + string);
        if (jtz5.exists()) {
            bl2 = false;
        }
        if ((jtz2 = this.ayF.a(jtz4, jtz3, stringArray, stringArray2)) == null) {
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "convertAnimation() : XMLSaveFile was null!");
            return false;
        }
        if (bl2) {
            ijf ijf2 = (ijf)this.fx.g(4107);
            ijf2.ao(32);
            ijf2.C(false);
            ijf2.setXMLFileName(jtz2.getAbsolutePath());
            ijf2.o(jtz2.getAbsolutePath());
            ijf2.jY(this.fx.DT());
            ijf2.B(true);
            ijf2.setVersion("1");
            ijf2.setScale(0.0254f);
            ijf2.ai(jtz2);
            ijf2.G(jtz2.getAbsolutePath());
            ijf2.H(jtz2.getAbsolutePath());
            ijf2.F(jtz2.getAbsolutePath() + "u");
            ijf2.A(false);
            ijf2.md(true);
            this.fx.a(ijf2);
        }
        return true;
    }

    private void bY(String string) {
        String string2 = hip.igT + "mesh/sfa/";
        jtz jtz2 = null;
        jtz jtz3 = null;
        jtz2 = new jtz(string2 + string);
        jtz3 = new jtz(string2 + "bkp" + File.separator + string);
        if (jtz3.exists()) {
            jtz3.delete();
        }
        if (jtz2.exists()) {
            boolean bl2 = jtz2.renameTo(jtz3);
            if (bl2) {
                jtz2.delete();
            } else {
                dkh.c(5, this.getClass().getName(), "Renaming SFFile [" + jtz2 + "] to [" + jtz3 + "]");
            }
        }
    }

    private void v(ActionEvent actionEvent) {
        this.wz();
        JOptionPane.showInternalMessageDialog(this.fx.aVC(), "Animation Files created.", "Create Default Files", 1);
    }

    private void wz() {
        jtz jtz2 = new jtz(this.ays.ait());
        String string = jtz2.getName();
        int n2 = string.lastIndexOf(".");
        if (n2 > 0) {
            string = string.substring(0, n2);
        }
        string = string + ".xml";
        jxv jxv2 = new jxv();
        String string2 = null;
        if (this.ayE != null) {
            string2 = this.ayE.ms();
        }
        jxv2.ab(string, string2);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.ayW != null) {
            dkh.c(0, this.getClass().getName(), "actionPerformed() : PoupSource is being used.");
            dwp dwp2 = this.ayW;
            if (actionEvent.getActionCommand().equals("Remove Selected")) {
                Object[] objectArray = dwp2.getSelectedValues();
                if (objectArray != null) {
                    for (int i2 = 0; i2 < objectArray.length; ++i2) {
                        ((DefaultListModel)dwp2.getModel()).removeElement(objectArray[i2]);
                        dkh.c(0, this.getClass().getName(), "actionPerformed() : Removing SFAS SFFile [" + objectArray[i2] + "]");
                    }
                }
            } else if (actionEvent.getActionCommand().equals("Remove Whole SFAS SFFile")) {
                if (this.ayW.awI() != null) {
                    String string = dwp2.awI().getTitle();
                    this.ayE.bLL().remove(string);
                    this.e(this.ayV);
                    this.ayV.revalidate();
                } else {
                    dkh.c(0, this.getClass().getName(), "actionPerformed() : Shit. Parent = " + dwp2.getParent());
                }
            } else if (actionEvent.getActionCommand().equals("Rename SFAS SFFile")) {
                if (this.ayW.awI() != null) {
                    String string = dwp2.awI().getTitle();
                    String string2 = JOptionPane.showInputDialog(this, "Rename SFAS SFFile", string);
                    if (string2 != null) {
                        Map map2 = this.wt();
                        Object v2 = map2.remove(string);
                        if (v2 == null) {
                            dkh.c(5, this.getClass().getName(), "actionPerformed() : PSAFiles List is null!! Error");
                            assert (false);
                            return;
                        }
                        map2.put(string2, v2);
                        this.ayE.w(map2);
                        this.e(this.ayV);
                        this.ayV.revalidate();
                    }
                } else {
                    dkh.c(0, this.getClass().getName(), "actionPerformed() : Shit. Parent = " + dwp2.getParent());
                }
            } else if (actionEvent.getActionCommand().equals("Refresh")) {
                dwp2.revalidate();
            }
            this.ayW = null;
        } else {
            dkh.c(0, this.getClass().getName(), "actionPerformed() : Popupsource == null");
            if (actionEvent.getActionCommand().equals("Refresh")) {
                this.ayv.repaint();
            } else if (actionEvent.getActionCommand().equals("Remove")) {
                int n2 = this.ayv.getSelectedRow();
                lsi lsi2 = (lsi)this.ayv.getModel();
                String string = lsi2.Ly(n2);
                this.ayx.remove(string);
                this.ayv.repaint();
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "actionPerformed() : Removing PSAFilename: " + string);
            }
        }
    }

    private void wA() {
        String string = hip.igT + "xml-files/object/animation/parts/";
        jtz jtz2 = this.a(new fez("xml", "Part Files (*.xml)"), string);
        if (jtz2 != null) {
            dse dse2 = new dse();
            this.ayE = dse2.gR(jtz2.getName());
            if (this.ayE == null) {
                dkh.c(5, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "loadPartFile() : PartFile is null!");
                return;
            }
            this.wp();
            this.ayP.k(this.ayE.getDirectory() + File.separator + this.ayE.bLK() + ".psk");
            if (this.ayE.bLK() != null && !this.ayE.bLK().equals("")) {
                dkh.c(0, this.getClass().getName(), "loadPartFile() : Setting names!");
                String string2 = this.ayE.bLK();
                this.ays.k(string2);
                String string3 = null;
                String string4 = null;
                String[] stringArray = this.ayE.bLJ();
                for (int i2 = 0; i2 < this.ayE.bLI(); ++i2) {
                    string3 = string2 + "_" + stringArray[i2] + ".psk";
                    string4 = "x_modelinfo_" + string2 + "_" + stringArray[i2] + ".log";
                    this.ayu[i2].k(this.ayE.getDirectory() + File.separator + string3);
                    this.ayt[i2].k(this.ayE.getDirectory() + File.separator + string4);
                }
                this.e(this.ayV);
                this.ayV.revalidate();
            }
            this.validate();
            this.repaint();
        }
    }

    @Override
    public String bZ(String string) {
        String string2 = string;
        return string2;
    }

    static /* synthetic */ void a(ahw ahw2) {
        ahw2.wA();
    }

    static /* synthetic */ void b(ahw ahw2) {
        ahw2.wv();
    }

    static /* synthetic */ void c(ahw ahw2) {
        ahw2.ww();
    }

    static /* synthetic */ void a(ahw ahw2, ActionEvent actionEvent) {
        ahw2.u(actionEvent);
    }

    static /* synthetic */ void d(ahw ahw2) {
        ahw2.wx();
    }

    static /* synthetic */ void b(ahw ahw2, ActionEvent actionEvent) {
        ahw2.v(actionEvent);
    }

    static /* synthetic */ void c(ahw ahw2, ActionEvent actionEvent) {
        ahw2.t(actionEvent);
    }

    static /* synthetic */ void a(ahw ahw2, ActionEvent actionEvent, int n2) {
        ahw2.a(actionEvent, n2);
    }

    static /* synthetic */ void b(ahw ahw2, ActionEvent actionEvent, int n2) {
        ahw2.b(actionEvent, n2);
    }

    static /* synthetic */ void e(ahw ahw2) {
        ahw2.wq();
    }

    static /* synthetic */ void f(ahw ahw2) {
        ahw2.wr();
    }

    static /* synthetic */ void g(ahw ahw2) {
        ahw2.ws();
    }

    static /* synthetic */ abo h(ahw ahw2) {
        return ahw2.ayv;
    }

    static /* synthetic */ bso i(ahw ahw2) {
        return ahw2.ayy;
    }

    static /* synthetic */ hxr j(ahw ahw2) {
        return ahw2.ayU;
    }

    static /* synthetic */ dwp a(ahw ahw2, dwp dwp2) {
        ahw2.ayW = dwp2;
        return ahw2.ayW;
    }

    static /* synthetic */ String a(ahw ahw2, String string) {
        ahw2.aza = string;
        return ahw2.aza;
    }

    static /* synthetic */ String k(ahw ahw2) {
        return ahw2.aza;
    }

    static /* synthetic */ void l(ahw ahw2) {
        ahw2.wu();
    }

    static /* synthetic */ void a(ahw ahw2, jtz jtz2) {
        ahw2.v(jtz2);
    }
}

