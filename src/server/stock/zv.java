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
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class zv
extends dqj
implements ActionListener {
    private Map aaT = kvs.cgz();
    private kyf aaU = null;
    private frh fx = null;
    private pz aaV = null;
    private final String aaW = "Loaded ObjectSpaces";
    private bps aaX = null;
    private boolean aaY = false;
    private static Map aaZ = kvs.cgz();
    private static Map aba = kvs.cgz();

    public zv(Map map2) {
        super(false);
        this.aaT = map2;
        this.setTitle("Loaded ObjectSpaces");
        Dimension dimension = new Dimension(500, 400);
        this.setPreferredSize(dimension);
        this.aaV = new pz(this);
        this.aaU = new kyf(this);
        this.qO();
        this.pack();
        this.addInternalFrameListener(new iwe(this));
        Thread thread = new Thread(new hlq(this, this.aaT));
        thread.start();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public void qO() {
        gha gha2 = new gha(this.aaT);
        this.aaX = new bps(gha2);
        this.aaX.addMouseListener(this.aaV);
        this.aaX.setSelectionMode(2);
        JTableHeader jTableHeader = this.aaX.getTableHeader();
        this.aaX.setShowVerticalLines(true);
        this.aaX.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        ehe ehe2 = new ehe(this);
        ken ken2 = new ken(this);
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.aaX.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
            if (i2 == 4 || i2 == 5) {
                tableColumnModel.getColumn(i2).setCellRenderer(ken2);
            } else {
                tableColumnModel.getColumn(i2).setCellRenderer(ehe2);
            }
            tableColumnModel.getColumn(i2).setPreferredWidth(gha.hnJ[i2]);
        }
        JScrollPane jScrollPane = new JScrollPane(this.aaX);
        this.ezQ.add(jScrollPane);
    }

    @Override
    protected void e(ActionEvent actionEvent) {
        try {
            this.setIcon(true);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    protected void f(ActionEvent actionEvent) {
        try {
            this.setIcon(true);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    protected void g(ActionEvent actionEvent) {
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
            int n2 = this.aaX.getSelectedRow();
            guv guv2 = ((gha)this.aaX.getModel()).wd(n2);
            guv2.setActive(true);
        } else if (actionEvent.getActionCommand().equals("View Contents")) {
            int n3 = this.aaX.getSelectedRow();
            guv guv3 = ((gha)this.aaX.getModel()).wd(n3);
            bqa bqa2 = new bqa(guv3.bky(), guv3.getObjectDescriptionFilename(), guv3.getGUID());
            bqa2.a(this.fx);
            this.getDesktopPane().add(bqa2);
            bqa2.setVisible(true);
        } else if (actionEvent.getActionCommand().equals("Disable")) {
            int n4 = this.aaX.getSelectedRow();
            guv guv4 = ((gha)this.aaX.getModel()).wd(n4);
            guv4.setActive(false);
        } else if (actionEvent.getActionCommand().equals("Add Sensors")) {
            int n5 = this.aaX.getSelectedRow();
            guv guv5 = ((gha)this.aaX.getModel()).wd(n5);
            lac lac2 = (lac)this.fx.g(4102);
            lac2.IE(1);
            lac2.mx(guv5.getGUID());
            this.fx.a(lac2);
        } else if (actionEvent.getActionCommand().equals("Remove")) {
            int[] nArray = this.aaX.getSelectedRows();
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                int n6 = nArray[i2];
                guv guv6 = ((gha)this.aaX.getModel()).wd(n6);
                lac lac3 = (lac)this.fx.g(4102);
                lac3.IE(2);
                lac3.mx(guv6.getGUID());
                this.fx.a(lac3);
            }
            this.qP();
        } else if (actionEvent.getActionCommand().equals("Remove All")) {
            for (guv guv7 : this.aaT.values()) {
                if (guv7.bkB() != 0 && guv7.bkB() != 1 && guv7.bkB() != 13 && guv7.bkB() != 14 && guv7.bkB() != 4) continue;
                lac lac4 = (lac)this.fx.g(4102);
                lac4.IE(2);
                lac4.mx(guv7.getGUID());
                this.fx.a(lac4);
            }
            this.qP();
        } else if (actionEvent.getActionCommand().equals("Update Table")) {
            ((gha)this.aaX.getModel()).fireTableDataChanged();
        } else if (actionEvent.getActionCommand().equals("Set Selected")) {
            this.qU();
        } else if (actionEvent.getActionCommand().equals("Create ObjectSpace")) {
            lac lac5 = (lac)this.fx.g(4102);
            lac5.IE(3);
            this.fx.a(lac5);
        } else if (actionEvent.getActionCommand().equals("Create Interaction ObjectSpace")) {
            lac lac6 = (lac)this.fx.g(4102);
            lac6.IE(3);
            lac6.xF(14);
            this.fx.a(lac6);
        } else if (actionEvent.getActionCommand().equals("Save ObjectSpace")) {
            this.qV();
        } else if (actionEvent.getActionCommand().equals("Rename")) {
            this.qT();
        } else if (actionEvent.getActionCommand().equals("Reposition ObjectSpace")) {
            this.qS();
        } else if (actionEvent.getActionCommand().equals("Move Selected Objects to this OS")) {
            gky gky2 = (gky)this.fx.g(4097);
            gky2.wu(49);
            int n7 = this.aaX.getSelectedRow();
            guv guv8 = ((gha)this.aaX.getModel()).wd(n7);
            gky2.c(guv8.getGUID());
            this.fx.a(gky2);
        }
    }

    private void qP() {
    }

    private synchronized void qQ() {
        if (this.aaX != null) {
            int[] nArray = this.aaX.getSelectedRows();
            dkh.c(0, this.getClass().getSimpleName(), "refreshTable() : Rows Selected = " + nArray.length);
            this.qR();
            ((gha)this.aaX.getModel()).bea();
            ((gha)this.aaX.getModel()).fireTableDataChanged();
            this.aaX.invalidate();
            for (int n2 : nArray) {
                int n3 = ((gha)this.aaX.getModel()).getRowCount();
                if (n3 <= n2) continue;
                this.aaX.setRowSelectionInterval(n2, n2);
            }
        }
    }

    private void qR() {
        Object object;
        int n2 = 0;
        int n3 = 0;
        if (this.aaT != null) {
            object = null;
            Object object2 = this.aaT.values().iterator();
            while (object2.hasNext()) {
                object = (guv)object2.next();
                n2 += ((guv)object).bky().size();
            }
        }
        for (Object object3 : object = this.aaX.getSelectedRows()) {
            guv guv2 = ((gha)this.aaX.getModel()).wd((int)object3);
            n3 += guv2.bky().size();
        }
        this.aaY = false;
        this.setTitle("Loaded ObjectSpaces, Objects = [" + n2 + "], Selected = [" + n3 + "]");
    }

    private void qS() {
        int n2 = this.aaX.getSelectedRow();
        guv guv2 = ((gha)this.aaX.getModel()).wd(n2);
        if (guv2 != null) {
            fla fla2 = new fla();
            fla2.f(new n());
            n n3 = fla2.a(this.fx, "Enter Movement Meters", "Enter X,Y,Z movement");
            if (n3 != null) {
                SFVector3 sFVector3 = new SFVector3();
                sFVector3.setX((float)(1.0 * (double)n3.getX()));
                sFVector3.setY((float)(1.0 * (double)n3.getY()));
                sFVector3.setZ((float)(1.0 * (double)n3.g()));
                gky gky2 = (gky)this.fx.g(4097);
                gky2.wu(33);
                gky2.c(guv2.getGUID());
                gky2.setRotation(new SFVector3());
                gky2.setPosition(sFVector3);
                this.fx.a(gky2);
            }
        }
    }

    private void qT() {
        Object object;
        int n2 = this.aaX.getSelectedRow();
        guv guv2 = ((gha)this.aaX.getModel()).wd(n2);
        if (guv2 == null) {
            return;
        }
        String string = guv2.getObjectDescriptionFilename();
        if (string.equals("n/a")) {
            string = "";
        }
        String string2 = hip.igT + "xml-files/objectspace/" + string;
        if ((string2 = kqo.qM(string2)) == null) {
            dkh.c(5, "SFWorldDataDialog", "renameObjectSpace() BaseDir is null! Not renaming.");
            return;
        }
        jtz jtz2 = new jtz(string2);
        if (!jtz2.exists()) {
            string2 = jtz2.bUC() != null && jtz2.bUC().isDirectory() ? jtz2.bUC().getAbsolutePath() : hip.igT + "xml-files/objectspace/";
        } else if (!jtz2.isDirectory()) {
            string2 = jtz2.bUC().getAbsolutePath();
        }
        krn krn2 = null;
        int n3 = 0;
        try {
            krn2 = new krn(string2);
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n3 = krn2.showDialog(this, "Set Filename");
        }
        catch (Exception exception) {
            dkh.print("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object != null && n3 == 0) {
            String string3 = ((File)object).getPath();
            string3 = string3.toLowerCase();
            String string4 = hip.igT + "xml-files/objectspace/";
            if (string3.startsWith(string4 = string4.toLowerCase().replace('/', '\\'))) {
                string3 = string3.substring(string4.length());
                guv2.setObjectDescriptionFilename(string3);
                dkh.c(0, this.getClass().getName(), "renameObjectSpace() : New name is: " + string3);
            } else {
                JOptionPane.showMessageDialog(this, "You must save the ObjectSpace in the OS directory!");
            }
        }
    }

    private void qU() {
        int n2 = this.aaX.getSelectedRow();
        guv guv2 = ((gha)this.aaX.getModel()).wd(n2);
        lac lac2 = (lac)this.fx.g(4102);
        lac2.IE(4);
        lac2.mx(guv2.getGUID());
        this.fx.a(lac2);
        if (this.fx.aTn() != null) {
            this.fx.aTn().a(guv2.getObjectDescriptionFilename(), guv2.getGUID());
            this.fx.aTn().a(guv2.bky(), guv2.getGUID());
        }
    }

    private void qV() {
        int n2 = this.aaX.getSelectedRow();
        guv guv2 = ((gha)this.aaX.getModel()).wd(n2);
        if (guv2 != null) {
            Object object;
            Object object2;
            String string;
            Object object3;
            krn krn2 = null;
            int n3 = 0;
            try {
                object3 = guv2.getObjectDescriptionFilename();
                if (((String)object3).equals("n/a")) {
                    object3 = "";
                }
                string = hip.igT + "xml-files/objectspace/" + (String)object3;
                if ((string = kqo.qM(string)) == null) {
                    dkh.c(5, "SFWorldDataDialog", "renameObjectSpace() BaseDir is null! Not renaming.");
                    return;
                }
                object2 = new jtz(string);
                if (!((File)object2).exists()) {
                    if (((jtz)object2).bUC() != null && ((jtz)object2).bUC().isDirectory()) {
                        string = ((jtz)object2).bUC().getAbsolutePath();
                    } else {
                        string = hip.igT + "xml-files/objectspace/";
                        if (act.ahl != null) {
                            string = act.ahl.getAbsolutePath();
                        }
                    }
                } else if (!((File)object2).isDirectory()) {
                    string = ((jtz)object2).bUC().getAbsolutePath();
                }
                krn2 = new krn(string);
                if (!((String)object3).equals("") && ((File)(object = new jtz(hip.igT + "xml-files/objectspace/" + (String)object3))).exists() && ((File)object).isFile()) {
                    krn2.setSelectedFile((File)object);
                }
                object = new fez("xml", "XML Files");
                krn2.ec(".xml");
                krn2.addChoosableFileFilter((FileFilter)object);
                krn2.setAcceptAllFileFilterUsed(false);
                krn2.setFileSelectionMode(0);
                n3 = krn2.showSaveDialog(this);
            }
            catch (Exception exception) {
                dkh.print("FileChooser exception: " + exception);
                return;
            }
            object3 = krn2.lR();
            if (object3 != null && n3 == 0) {
                string = hip.igT + "xml-files/objectspace/";
                string = string.toLowerCase().replace('/', '\\');
                object2 = ((File)object3).getPath().toLowerCase();
                object2 = ((String)object2).startsWith(string) ? ((String)object2).substring(string.length()) : ((File)object3).getName();
                guv2.setObjectDescriptionFilename((String)object2);
                object = (lac)this.fx.g(4102);
                ((lac)object).IE(5);
                ((lac)object).mx(guv2.getGUID());
                this.fx.a((SFMessageBase)object);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "ObjectSpace NULL. Could not be saved!");
        }
    }

    public static boolean aA(SFGUID sFGUID) {
        JCheckBox jCheckBox = (JCheckBox)aba.get(sFGUID);
        if (jCheckBox != null) {
            return jCheckBox.isSelected();
        }
        return false;
    }

    public static boolean aB(SFGUID sFGUID) {
        JCheckBox jCheckBox = (JCheckBox)aaZ.get(sFGUID);
        if (jCheckBox != null) {
            return jCheckBox.isSelected();
        }
        return false;
    }

    static /* synthetic */ bps a(zv zv2) {
        return zv2.aaX;
    }

    static /* synthetic */ void b(zv zv2) {
        zv2.qR();
    }

    static /* synthetic */ kyf c(zv zv2) {
        return zv2.aaU;
    }

    static /* synthetic */ boolean a(zv zv2, boolean bl2) {
        zv2.aaY = bl2;
        return zv2.aaY;
    }

    static /* synthetic */ frh d(zv zv2) {
        return zv2.fx;
    }

    static /* synthetic */ Map qW() {
        return aaZ;
    }

    static /* synthetic */ Map qX() {
        return aba;
    }

    static /* synthetic */ void e(zv zv2) {
        zv2.qU();
    }

    static /* synthetic */ boolean f(zv zv2) {
        return zv2.aaY;
    }

    static /* synthetic */ void g(zv zv2) {
        zv2.qQ();
    }
}

