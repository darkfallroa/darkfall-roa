// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Map;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.filechooser.FileFilter;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pvh
extends nzd
implements ActionListener {
    private Map bcjn = ner.rzk();
    pvo cbpu = null;
    nvt bwdk = null;
    private pvl cbpv = null;
    private pvk cbpw = null;
    private final String cbpx = "Loaded ObjectSpaces";
    ooz cbpy = null;
    boolean cbpz = false;
    static Map cbqa = ner.rzk();
    static Map cbqb = ner.rzk();

    public pvh(Map map2) {
        super(false);
        this.bcjn = map2;
        this.setTitle("Loaded ObjectSpaces");
        Dimension dimension = new Dimension(500, 400);
        this.setPreferredSize(dimension);
        this.cbpv = new pvl(this);
        this.cbpw = new pvk(this);
        this.cbpu = new pvo(this);
        this.ubn();
        this.pack();
        this.addInternalFrameListener(new pvi(this));
        Thread thread = new Thread(new pvn(this, this.bcjn));
        thread.start();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public void ubn() {
        pvp pvp2 = new pvp(this.bcjn);
        this.cbpy = new ooz(pvp2);
        this.cbpy.addMouseListener(this.cbpv);
        this.cbpy.addKeyListener(this.cbpw);
        this.cbpy.setSelectionMode(2);
        JTableHeader jTableHeader = this.cbpy.getTableHeader();
        this.cbpy.setShowVerticalLines(true);
        this.cbpy.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        pvm pvm2 = new pvm(this);
        pvj pvj2 = new pvj(this);
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.cbpy.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
            if (i == 4 || i == 5) {
                tableColumnModel.getColumn(i).setCellRenderer(pvj2);
            } else {
                tableColumnModel.getColumn(i).setCellRenderer(pvm2);
            }
            tableColumnModel.getColumn(i).setPreferredWidth(pvp.cbqi[i]);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cbpy);
        this.bwhv.add(jScrollPane);
    }

    @Override
    protected void aaj(ActionEvent actionEvent) {
        try {
            this.setIcon(true);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    protected void aao(ActionEvent actionEvent) {
        try {
            this.setIcon(true);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    protected void aak(ActionEvent actionEvent) {
        try {
            this.setIcon(true);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Enable")) {
            int n = this.cbpy.getSelectedRow();
            dxg dxg2 = ((pvp)this.cbpy.getModel()).edz(n);
            dxg2.setActive(true);
        } else if (actionEvent.getActionCommand().equals("View Contents")) {
            int n = this.cbpy.getSelectedRow();
            dxg dxg3 = ((pvp)this.cbpy.getModel()).edz(n);
            prf prf2 = new prf(dxg3.kbr(), dxg3.getObjectDescriptionFilename(), dxg3.getGUID());
            prf2.aaa(this.bwdk);
            this.getDesktopPane().add(prf2);
            prf2.setVisible(true);
        } else if (actionEvent.getActionCommand().equals("Disable")) {
            int n = this.cbpy.getSelectedRow();
            dxg dxg4 = ((pvp)this.cbpy.getModel()).edz(n);
            dxg4.setActive(false);
        } else if (actionEvent.getActionCommand().equals("Add Sensors")) {
            int n = this.cbpy.getSelectedRow();
            dxg dxg5 = ((pvp)this.cbpy.getModel()).edz(n);
            hgj hgj2 = (hgj)this.bwdk.aac(4102);
            hgj2.cvo(1);
            hgj2.bjs(dxg5.getGUID());
            this.bwdk.aaa(hgj2);
        } else if (actionEvent.getActionCommand().equals("Remove")) {
            int[] nArray = this.cbpy.getSelectedRows();
            for (int i = 0; i < nArray.length; ++i) {
                int n = nArray[i];
                dxg dxg6 = ((pvp)this.cbpy.getModel()).edz(n);
                hgj hgj3 = (hgj)this.bwdk.aac(4102);
                hgj3.cvo(2);
                hgj3.bjs(dxg6.getGUID());
                this.bwdk.aaa(hgj3);
            }
            this.ufg();
        } else if (actionEvent.getActionCommand().equals("Remove All")) {
            for (dxg dxg7 : this.bcjn.values()) {
                if (dxg7.kca() != 0 && dxg7.kca() != 1 && dxg7.kca() != 13 && dxg7.kca() != 14 && dxg7.kca() != 4) continue;
                hgj hgj4 = (hgj)this.bwdk.aac(4102);
                hgj4.cvo(2);
                hgj4.bjs(dxg7.getGUID());
                this.bwdk.aaa(hgj4);
            }
            this.ufg();
        } else if (actionEvent.getActionCommand().equals("Update Table")) {
            ((pvp)this.cbpy.getModel()).fireTableDataChanged();
        } else if (actionEvent.getActionCommand().equals("Set Selected")) {
            this.ufj();
        } else if (actionEvent.getActionCommand().equals("Create ObjectSpace")) {
            hgj hgj5 = (hgj)this.bwdk.aac(4102);
            hgj5.cvo(3);
            this.bwdk.aaa(hgj5);
        } else if (actionEvent.getActionCommand().equals("Create Interaction ObjectSpace")) {
            hgj hgj6 = (hgj)this.bwdk.aac(4102);
            hgj6.cvo(3);
            hgj6.cfu(14);
            this.bwdk.aaa(hgj6);
        } else if (actionEvent.getActionCommand().equals("Save ObjectSpace")) {
            this.ufk();
        } else if (actionEvent.getActionCommand().equals("Rename")) {
            this.ufi();
        } else if (actionEvent.getActionCommand().equals("Reposition ObjectSpace")) {
            this.ufh();
        } else if (actionEvent.getActionCommand().equals("Move Selected Objects to this OS")) {
            hge hge2 = (hge)this.bwdk.aac(4097);
            hge2.cvj(49);
            int n = this.cbpy.getSelectedRow();
            dxg dxg8 = ((pvp)this.cbpy.getModel()).edz(n);
            hge2.ahm(dxg8.getGUID());
            this.bwdk.aaa(hge2);
        }
    }

    private void ufg() {
    }

    synchronized void ucd() {
        if (this.cbpy != null) {
            int[] nArray = this.cbpy.getSelectedRows();
            nhv.aav(0, this.getClass().getSimpleName(), "refreshTable() : Rows Selected = " + nArray.length);
            this.uce();
            ((pvp)this.cbpy.getModel()).tmn();
            ((pvp)this.cbpy.getModel()).fireTableDataChanged();
            this.cbpy.invalidate();
            for (int n : nArray) {
                int n2 = ((pvp)this.cbpy.getModel()).getRowCount();
                if (n2 <= n) continue;
                this.cbpy.setRowSelectionInterval(n, n);
            }
        }
    }

    void uce() {
        Object object;
        int n = 0;
        int n2 = 0;
        if (this.bcjn != null) {
            object = null;
            Object object2 = this.bcjn.values().iterator();
            while (object2.hasNext()) {
                object = (dxg)object2.next();
                n += ((dxg)object).kbr().size();
            }
        }
        for (Object object3 : object = this.cbpy.getSelectedRows()) {
            dxg dxg2 = ((pvp)this.cbpy.getModel()).edz((int)object3);
            n2 += dxg2.kbr().size();
        }
        this.cbpz = false;
        this.setTitle("Loaded ObjectSpaces, Objects = [" + n + "], Selected = [" + n2 + "]");
    }

    private void ufh() {
        int n = this.cbpy.getSelectedRow();
        dxg dxg2 = ((pvp)this.cbpy.getModel()).edz(n);
        if (dxg2 != null) {
            nwu nwu2 = new nwu();
            nwu2.aam(new ngl());
            ngl ngl2 = nwu2.aaa(this.bwdk, "Enter Movement Meters", "Enter X,Y,Z movement");
            if (ngl2 != null) {
                SFVector3 sFVector3 = new SFVector3();
                sFVector3.setX((float)(1.0 * (double)ngl2.qdc()));
                sFVector3.setY((float)(1.0 * (double)ngl2.qdd()));
                sFVector3.setZ((float)(1.0 * (double)ngl2.sfn()));
                hge hge2 = (hge)this.bwdk.aac(4097);
                hge2.cvj(33);
                hge2.ahm(dxg2.getGUID());
                hge2.setRotation(new SFVector3());
                hge2.setPosition(sFVector3);
                this.bwdk.aaa(hge2);
            }
        }
    }

    private void ufi() {
        Object object;
        int n = this.cbpy.getSelectedRow();
        dxg dxg2 = ((pvp)this.cbpy.getModel()).edz(n);
        if (dxg2 == null) {
            return;
        }
        String string = dxg2.getObjectDescriptionFilename();
        if (string.equals("n/a")) {
            string = "";
        }
        Object object2 = SFDarkfallConfig.bprh + "xml-files/objectspace/" + string;
        if ((object2 = lqq.bfe((String)object2)) == null) {
            nhv.aav(5, "SFWorldDataDialog", "renameObjectSpace() BaseDir is null! Not renaming.");
            return;
        }
        lqo lqo2 = new lqo((String)object2);
        if (!lqo2.exists()) {
            object2 = lqo2.qlu() != null && lqo2.qlu().isDirectory() ? lqo2.qlu().getAbsolutePath() : SFDarkfallConfig.bprh + "xml-files/objectspace/";
        } else if (!lqo2.isDirectory()) {
            object2 = lqo2.qlu().getAbsolutePath();
        }
        nwx nwx2 = null;
        int n2 = 0;
        try {
            nwx2 = new nwx((String)object2);
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n2 = nwx2.showDialog(this, "Set Filename");
        }
        catch (Exception exception) {
            nhv.brk("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object != null && n2 == 0) {
            String string2 = ((File)object).getPath();
            string2 = string2.toLowerCase();
            Object object3 = SFDarkfallConfig.bprh + "xml-files/objectspace/";
            if (string2.startsWith((String)(object3 = ((String)object3).toLowerCase().replace('/', '\\')))) {
                string2 = string2.substring(((String)object3).length());
                dxg2.setObjectDescriptionFilename(string2);
                nhv.aav(0, this.getClass().getName(), "renameObjectSpace() : New name is: " + string2);
            } else {
                JOptionPane.showMessageDialog(this, "You must save the ObjectSpace in the OS directory!");
            }
        }
    }

    void ufj() {
        int n = this.cbpy.getSelectedRow();
        dxg dxg2 = ((pvp)this.cbpy.getModel()).edz(n);
        hgj hgj2 = (hgj)this.bwdk.aac(4102);
        hgj2.cvo(4);
        hgj2.bjs(dxg2.getGUID());
        this.bwdk.aaa(hgj2);
        if (this.bwdk.szb() != null) {
            this.bwdk.szb().aaj(dxg2.getObjectDescriptionFilename(), dxg2.getGUID());
            this.bwdk.szb().aaa(dxg2.kbr(), dxg2.getGUID());
        }
    }

    private void ufk() {
        int n = this.cbpy.getSelectedRow();
        dxg dxg2 = ((pvp)this.cbpy.getModel()).edz(n);
        if (dxg2 != null) {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            nwx nwx2 = null;
            int n2 = 0;
            try {
                object4 = dxg2.getObjectDescriptionFilename();
                if (((String)object4).equals("n/a")) {
                    object4 = "";
                }
                object3 = SFDarkfallConfig.bprh + "xml-files/objectspace/" + (String)object4;
                if ((object3 = lqq.bfe((String)object3)) == null) {
                    nhv.aav(5, "SFWorldDataDialog", "renameObjectSpace() BaseDir is null! Not renaming.");
                    return;
                }
                object2 = new lqo((String)object3);
                if (!((File)object2).exists()) {
                    if (((lqo)object2).qlu() != null && ((lqo)object2).qlu().isDirectory()) {
                        object3 = ((lqo)object2).qlu().getAbsolutePath();
                    } else {
                        object3 = SFDarkfallConfig.bprh + "xml-files/objectspace/";
                        if (SFWorldbuilderGlobals.bvye != null) {
                            object3 = SFWorldbuilderGlobals.bvye.getAbsolutePath();
                        }
                    }
                } else if (!((File)object2).isDirectory()) {
                    object3 = ((lqo)object2).qlu().getAbsolutePath();
                }
                nwx2 = new nwx((String)object3);
                if (!((String)object4).equals("") && ((File)(object = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/" + (String)object4))).exists() && ((File)object).isFile()) {
                    nwx2.setSelectedFile((File)object);
                }
                object = new pxa("xml", "XML Files");
                nwx2.bve(".xml");
                nwx2.addChoosableFileFilter((FileFilter)object);
                nwx2.setAcceptAllFileFilterUsed(false);
                nwx2.setFileSelectionMode(0);
                n2 = nwx2.showSaveDialog(this);
            }
            catch (Exception exception) {
                nhv.brk("FileChooser exception: " + String.valueOf(exception));
                return;
            }
            object4 = nwx2.tfa();
            if (object4 != null && n2 == 0) {
                object3 = SFDarkfallConfig.bprh + "xml-files/objectspace/";
                object3 = ((String)object3).toLowerCase().replace('/', '\\');
                object2 = ((File)object4).getPath().toLowerCase();
                object2 = ((String)object2).startsWith((String)object3) ? ((String)object2).substring(((String)object3).length()) : ((File)object4).getName();
                dxg2.setObjectDescriptionFilename((String)object2);
                object = (hgj)this.bwdk.aac(4102);
                ((hgj)object).cvo(5);
                ((hgj)object).bjs(dxg2.getGUID());
                this.bwdk.aaa((SFMessageBase)object);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "ObjectSpace NULL. Could not be saved!");
        }
    }

    public static boolean bnt(SFGUID sFGUID) {
        JCheckBox jCheckBox = (JCheckBox)cbqb.get(sFGUID);
        if (jCheckBox != null) {
            return jCheckBox.isSelected();
        }
        return false;
    }

    public static boolean bnu(SFGUID sFGUID) {
        JCheckBox jCheckBox = (JCheckBox)cbqa.get(sFGUID);
        if (jCheckBox != null) {
            return jCheckBox.isSelected();
        }
        return false;
    }
}

