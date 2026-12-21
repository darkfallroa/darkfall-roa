// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class prf
extends nzd
implements ActionListener {
    private Dimension bwny = new Dimension(750, 320);
    Collection cbdf = ner.rzj();
    private SFGUID pdx = null;
    prl cbdg = null;
    private nvt bwdk = null;
    private pri cbdh = null;
    private String bwjz;
    pre cbdi = null;
    boolean bxfk = true;
    private prm cbde;
    int cbdj = 0;
    private SFVector3 cbdk = null;
    private SFVector3 cbdl = null;
    public static prf cbdm = null;
    final List cyue = new ArrayList();
    boolean cyuf;

    public prf(Collection collection, String string, SFGUID sFGUID) {
        super(false);
        cbdm = this;
        this.setClosable(true);
        this.pdx = sFGUID;
        this.cbdf = collection;
        this.aaj(string, this.pdx);
        this.setPreferredSize(this.bwny);
        this.cbdh = new pri(this);
        this.cbdg = new prl(this);
        this.ubn();
        this.pack();
        Thread thread = new Thread(new prk(this));
        thread.start();
        this.addInternalFrameListener(new prg(this));
    }

    public void aaj(String string, SFGUID sFGUID) {
        this.bwjz = " ObjectSpace [" + string + "] with GUID [" + sFGUID.getObjectSpaceGUID() + "]";
        this.setTitle(this.bwjz);
    }

    public void aaa(Collection collection, SFGUID sFGUID) {
        this.cbdj = -1;
        this.cbdf = collection;
        this.pdx = sFGUID;
        this.cbdi.bgf(sFGUID);
    }

    public SFGUID kev() {
        return this.pdx;
    }

    public void bdu(SFGUID sFGUID) {
        int n;
        int n2 = -1;
        prm prm2 = (prm)this.cbdi.getModel();
        for (n = 0; n < prm2.getRowCount(); ++n) {
            if (!sFGUID.equals(prm2.edq(n).getGUID())) continue;
            n2 = n;
            break;
        }
        if (n2 != -1) {
            n = n2;
            SFGUID sFGUID2 = sFGUID;
            prh prh2 = new prh(this, n, sFGUID2);
            if (SwingUtilities.isEventDispatchThread()) {
                prh2.run();
            } else {
                SwingUtilities.invokeLater(prh2);
            }
        }
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.cbdi.aaa(nvt2);
    }

    public void ubn() {
        this.cbde = new prm(this.cbdf);
        this.cbdi = new pre(this.cbde);
        this.cbdi.bgf(this.pdx);
        this.cbdi.addMouseListener(this.cbdh);
        this.cbdi.setSelectionMode(2);
        for (int i = 0; i < this.cbdi.getColumnCount(); ++i) {
            this.cbdi.getColumnModel().getColumn(i).setPreferredWidth(this.cbde.uch()[i]);
        }
        JTableHeader jTableHeader = this.cbdi.getTableHeader();
        this.cbdi.setShowVerticalLines(true);
        this.cbdi.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        prj prj2 = new prj(this);
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.cbdi.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
            tableColumnModel.getColumn(i).setCellRenderer(prj2);
        }
        ListSelectionModel listSelectionModel = this.cbdi.getSelectionModel();
        listSelectionModel.addListSelectionListener(new spp(this));
        JScrollPane jScrollPane = new JScrollPane(this.cbdi);
        this.bwhv.add(jScrollPane);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = actionEvent.getActionCommand();
        if (string.equals("Object Properties")) {
            this.ucc();
        } else if (string.equals("Delete")) {
            this.ubz();
        } else if (string.equals("Update Table")) {
            ((prm)this.cbdi.getModel()).fireTableDataChanged();
        } else if (string.equals("Set Selected")) {
            this.uca();
        } else if (string.equals("Group Selected Rows(`)")) {
            this.cba(true);
        } else if (string.equals("Ungroup Selected Rows")) {
            this.cba(false);
        } else if (string.equals("Go to Object")) {
            this.bsg(false);
        } else if (string.equals("Dissolve Collecion")) {
            this.aky();
        } else if (string.equals("Inline Collecion")) {
            this.ubx();
        } else if (string.equals("Set Selected Height Object")) {
            this.ubw();
        } else if (string.equals("Set Global Shader")) {
            this.ubv();
        } else if (string.equals("Set as Selected Attachable")) {
            this.ubu();
        } else if (string.equals("Toggle Editing of Collection")) {
            this.ubt();
        } else if (string.equals("Turn ON Shadowcasting")) {
            this.bsh(true);
        } else if (string.equals("Turn OFF Shadowcasting")) {
            this.bsh(false);
        } else if (string.equals("Align object(s) to ground")) {
            this.uby();
        } else if (string.equals("Edit Mesh")) {
            this.ucf();
        } else if (string.equals("Hide Selected")) {
            this.ubq();
        } else if (string.equals("Show Selected")) {
            this.ubr();
        } else if (string.equals("Unhide All")) {
            this.ubs();
        } else if (string.equals("Move Selected Objects to this OS")) {
            this.ucg();
        } else if (string.equals("Set Object Category")) {
            this.ucb();
        } else if (string.equals("Copy Pos & Rot")) {
            this.ubo();
        } else if (string.equals("Paste Pos & Rot")) {
            this.ubp();
        }
    }

    private void ubo() {
        int[] nArray = this.cbdi.getSelectedRows();
        int n = 0;
        for (int i = 0; i < nArray.length && i <= 0; ++i) {
            n = nArray[i];
            SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
            if (!(sFObject instanceof duw)) continue;
            duw duw2 = (duw)sFObject;
            this.cbdk = duw2.getPosition();
            this.cbdl = duw2.cob();
        }
    }

    private void ubp() {
        int[] nArray = this.cbdi.getSelectedRows();
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            n = nArray[i];
            SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
            if (!(sFObject instanceof duw) || this.cbdk == null || this.cbdl == null) continue;
            duw duw2 = (duw)sFObject;
            duw2.setPosition(this.cbdk);
            duw2.aab(this.cbdl);
            gda gda2 = (gda)this.bwdk.aac(1025);
            gda2.bfa(duw2.getGUID());
            gda2.setPosition(this.cbdk);
            gda2.setRotation(new nir(this.cbdl));
            gda2.cqj(8);
            this.bwdk.aaa(gda2);
        }
    }

    private void ubq() {
        int[] nArray = this.cbdi.getSelectedRows();
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            n = nArray[i];
            SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
            if (!(sFObject instanceof duw)) continue;
            duw duw2 = (duw)sFObject;
            duw2.setVisible(false);
        }
    }

    private void ubr() {
        int[] nArray = this.cbdi.getSelectedRows();
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            n = nArray[i];
            SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
            if (!(sFObject instanceof duw)) continue;
            duw duw2 = (duw)sFObject;
            duw2.setVisible(true);
        }
    }

    private void ubs() {
    }

    private void ubt() {
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.cvj(38);
        this.bwdk.aaa(hge2);
    }

    private void ubu() {
        int n = this.cbdi.getSelectedRow();
        SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
        if (sFObject == null) {
            return;
        }
        int n2 = sFObject.getObjectType();
        switch (n2) {
            case 5: 
            case 13: {
                this.bwdk.bnp(sFObject.getGUID());
                break;
            }
        }
    }

    private void ubv() {
        int n = this.cbdi.getSelectedRowCount();
        if (n > 0) {
            nzl nzl2 = new nzl((Frame)this.bwdk, true);
            nzl2.setLocationRelativeTo(this);
            nzl2.setVisible(true);
            String string = nzl2.tgi();
            if (string != null) {
                int[] nArray = this.cbdi.getSelectedRows();
                int n2 = 0;
                block3: for (int i = 0; i < nArray.length; ++i) {
                    n2 = nArray[i];
                    SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n2);
                    int n3 = sFObject.getObjectType();
                    switch (n3) {
                        case 5: 
                        case 24: 
                        case 29: 
                        case 38: {
                            gqb gqb2 = (gqb)this.bwdk.aac(6913);
                            gqb2.bfa(sFObject.getGUID());
                            gqb2.aal(net.bowf);
                            gqb2.ctb(gqb.ajpd);
                            gqb2.bgu(0);
                            gqb2.cgq(1);
                            gqb2.setShaderName(string);
                            this.bwdk.aaa(gqb2);
                            continue block3;
                        }
                    }
                }
            }
        } else {
            JOptionPane.showInternalMessageDialog(this, "No Object(s) or Selected!  Rowcount=" + n, "Error", 0);
        }
    }

    private void ubw() {
        int n = this.cbdi.getSelectedRow();
        SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
        if (sFObject == null) {
            return;
        }
        int n2 = sFObject.getObjectType();
        switch (n2) {
            case 5: 
            case 24: 
            case 29: 
            case 38: {
                this.bwdk.bno(sFObject.getGUID());
                break;
            }
        }
    }

    private void ubx() {
        if (SFWorldbuilderGlobals.zvd != null) {
            fds fds2 = (fds)this.bwdk.aac(9476);
            fds2.cly(3);
            fds2.bfa(SFWorldbuilderGlobals.zvd);
            fds2.aal(net.bowf);
            this.bwdk.aaa(fds2);
        } else {
            JOptionPane.showInternalMessageDialog(this, "No Object Selected!", "Error", 0);
        }
    }

    private void aky() {
        if (SFWorldbuilderGlobals.zvd != null) {
            fds fds2 = (fds)this.bwdk.aac(9476);
            fds2.cly(1);
            fds2.bfa(SFWorldbuilderGlobals.zvd);
            fds2.aal(net.bowf);
            this.bwdk.aaa(fds2);
            this.bwdk.bdu(null);
        } else {
            JOptionPane.showInternalMessageDialog(this, "No Collection Selected!", "Error", 0);
        }
    }

    private void uby() {
        if (SFWorldbuilderGlobals.bvwn == null) {
            return;
        }
        int[] nArray = this.cbdi.getSelectedRows();
        int n = 0;
        block3: for (int i = 0; i < nArray.length; ++i) {
            n = nArray[i];
            SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
            int n2 = sFObject.getObjectType();
            switch (n2) {
                case 5: 
                case 29: 
                case 38: {
                    fhq fhq2 = new fhq();
                    fhq2.cnf(mht.ahld);
                    fhq2.bfa(sFObject.getGUID());
                    fhq2.aal(net.boyu);
                    fhq2.ahm(SFWorldbuilderGlobals.bvwn);
                    this.bwdk.aaa(fhq2);
                    continue block3;
                }
            }
        }
    }

    private void ubz() {
        int[] nArray = this.cbdi.getSelectedRows();
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            n = nArray[i];
            SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
            hgi hgi2 = (hgi)this.bwdk.aac(4101);
            hgi2.cvn(2);
            hgi2.ahm(sFObject.getGUID());
            this.bwdk.aaa(hgi2);
        }
        ((prm)this.cbdi.getModel()).fireTableDataChanged();
    }

    private void uca() {
        int n = this.cbdi.getSelectedRow();
        SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
        prf.aaa(sFObject, this.bwdk);
    }

    void ytz() {
        int n;
        int[] nArray = this.cbdi.getSelectedRows();
        if (nArray.length == 0) {
            return;
        }
        prm prm2 = (prm)this.cbdi.getModel();
        ArrayList<SFObject> arrayList = new ArrayList<SFObject>();
        ArrayList<SFGUID> arrayList2 = new ArrayList<SFGUID>();
        for (n = 0; n < nArray.length; ++n) {
            SFObject sFObject = prm2.edq(nArray[n]);
            if (sFObject == null) continue;
            arrayList.add(sFObject);
            arrayList2.add(sFObject.getGUID());
        }
        if (arrayList.isEmpty() || arrayList2.equals(this.cyue)) {
            return;
        }
        for (n = 0; n < this.cyue.size() && n < arrayList2.size() && ((SFGUID)arrayList2.get(n)).equals(this.cyue.get(n)); ++n) {
        }
        if (n > 0 && n == this.cyue.size()) {
            var6_7 = n;
        } else {
            prf.aaa((SFObject)arrayList.get(0), this.bwdk);
            var6_7 = 1;
        }
        for (int i = var6_7; i < arrayList.size(); ++i) {
            prf.aab((SFObject)arrayList.get(i), this.bwdk);
        }
        this.cyue.clear();
        this.cyue.addAll(arrayList2);
    }

    private void yua() {
        this.cyue.clear();
        this.ytz();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aab(SFObject sFObject, nvt nvt2) {
        SFGUID sFGUID = null;
        Object object = sFObject;
        synchronized (object) {
            sFGUID = sFObject.getGUID();
            sFGUID = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        }
        object = (hge)nvt2.aac(4097);
        ((hge)object).cvj(53);
        ((hge)object).ahm(sFGUID);
        nvt2.aaa((SFMessageBase)object);
    }

    private void cba(boolean bl) {
        if (this.cbdi.getSelectedRowCount() < 1) {
            return;
        }
        this.yua();
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.cvj(bl ? 46 : 47);
        this.bwdk.aaa(hge2);
    }

    private void ucb() {
        int[] nArray = this.cbdi.getSelectedRows();
        String string = JOptionPane.showInputDialog("Please enter Category Text:");
        if (string != null) {
            for (int i = 0; i < nArray.length; ++i) {
                SFObject sFObject = ((prm)this.cbdi.getModel()).edq(nArray[i]);
                if (string.equals("")) {
                    SFWorldbuilderGlobals.bvyy.remove(sFObject.getGUID());
                    continue;
                }
                SFWorldbuilderGlobals.bvyy.put(sFObject.getGUID(), string);
            }
            this.cbdi.updateUI();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aaa(SFObject sFObject, nvt nvt2) {
        Object object;
        if (sFObject instanceof dwu && (object = oto.byrp) != null) {
            dwu dwu2 = (dwu)sFObject;
            ((oto)object).aab(dwu2);
        }
        object = null;
        int n = 0;
        SFObject sFObject2 = sFObject;
        synchronized (sFObject2) {
            if (sFObject == null) {
                return;
            }
            n = sFObject.getObjectType();
            object = sFObject.getGUID();
            object = new SFGUID(((SFGUID)object).getNodeID(), ((SFGUID)object).getObjectSpaceGUID(), ((SFGUID)object).getObjectGUID());
        }
        switch (n) {
            case 5: 
            case 13: 
            case 24: 
            case 29: 
            case 38: 
            case 46: 
            case 53: 
            case 94: 
            case 96: 
            case 106: 
            case 120: 
            case 121: 
            case 140: 
            case 141: 
            case 142: 
            case 144: 
            case 151: 
            case 158: 
            case 168: {
                nvt2.bdu((SFGUID)object);
                if (!SFWorldbuilderGlobals.bvxz) break;
                prf.aaa(sFObject, nvt2, true);
                break;
            }
            default: {
                if (n <= bbi.hxo.length) break;
                nhv.aav(4, "SFObjectSpaceDialog", "getValueAt() Invalid objectType =  " + n);
            }
        }
    }

    private void bsg(boolean bl) {
        int n = this.cbdi.getSelectedRow();
        SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
        prf.aaa(sFObject, this.bwdk, bl);
    }

    public static void aaa(SFObject sFObject, nvt nvt2, boolean bl) {
        int n = sFObject.getObjectType();
        hge hge2 = (hge)nvt2.aac(4097);
        hge2.cvj(115);
        hge2.ahm(sFObject.getGUID());
        hge2.akpo = bl;
        nvt2.aaa(hge2);
    }

    private void bsh(boolean bl) {
        int n = this.cbdi.getSelectedRow();
        SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
        int n2 = sFObject.getObjectType();
        switch (n2) {
            case 5: {
                gqd gqd2 = (gqd)this.bwdk.aac(6915);
                gqd2.bfa(sFObject.getGUID());
                gqd2.aal(net.bowf);
                gqd2.aym(bl);
                gqd2.cte(gqd.ajpr);
                this.bwdk.aaa(gqd2);
                break;
            }
        }
    }

    void ucc() {
        int n = this.cbdi.getSelectedRow();
        SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
        if (sFObject == null) {
            return;
        }
        int n2 = sFObject.getObjectType();
        switch (n2) {
            case 13: {
                ocs ocs2 = new ocs((SFAnimatedMeshObjectClient)sFObject);
                ocs2.aaa(this.bwdk);
                this.getDesktopPane().add(ocs2);
                ocs2.setVisible(true);
                break;
            }
            case 5: {
                pnk pnk2 = new pnk((duw)sFObject);
                pnk2.aaa(this.bwdk);
                this.getDesktopPane().add(pnk2);
                pnk2.setVisible(true);
                break;
            }
            case 33: {
                pnv pnv2 = new pnv((dvx)sFObject);
                pnv2.aaa(this.bwdk);
                this.getDesktopPane().add(pnv2);
                pnv2.setVisible(true);
                break;
            }
            case 50: {
                pnq pnq2 = new pnq((dvo)sFObject);
                pnq2.aaa(this.bwdk);
                this.getDesktopPane().add(pnq2);
                pnq2.setVisible(true);
                break;
            }
            case 51: {
                pny pny2 = new pny((dvp)sFObject);
                pny2.aaa(this.bwdk);
                this.getDesktopPane().add(pny2);
                pny2.setVisible(true);
                break;
            }
            case 58: {
                poc poc2 = new poc((dvq)sFObject);
                poc2.aaa(this.bwdk);
                this.getDesktopPane().add(poc2);
                poc2.setVisible(true);
                break;
            }
            case 59: {
                poi poi2 = new poi((dvs)sFObject);
                poi2.aaa(this.bwdk);
                this.getDesktopPane().add(poi2);
                poi2.setVisible(true);
                break;
            }
            case 29: 
            case 38: {
                plq plq2 = new plq((bps)sFObject);
                plq2.aaa(this.bwdk);
                this.getDesktopPane().add(plq2);
                plq2.setVisible(true);
                break;
            }
            case 8: 
            case 9: 
            case 10: {
                poz poz2 = new poz((dwf)sFObject);
                poz2.aaa(this.bwdk);
                this.getDesktopPane().add(poz2);
                poz2.setVisible(true);
                break;
            }
            case 36: {
                ppq ppq2 = new ppq((dwj)sFObject);
                ppq2.aaa(this.bwdk);
                this.getDesktopPane().add(ppq2);
                ppq2.setVisible(true);
                break;
            }
            case 47: {
                ppv ppv2 = new ppv((dwk)sFObject);
                ppv2.aaa(this.bwdk);
                this.getDesktopPane().add(ppv2);
                ppv2.setVisible(true);
                break;
            }
            case 53: {
                pmr pmr2 = new pmr((dwv)sFObject);
                pmr2.aaa(this.bwdk);
                this.getDesktopPane().add(pmr2);
                pmr2.setVisible(true);
                break;
            }
            case 74: {
                ppf ppf2 = new ppf((dwh)sFObject);
                ppf2.aaa(this.bwdk);
                this.getDesktopPane().add(ppf2);
                ppf2.setVisible(true);
                break;
            }
            case 69: {
                pon pon2 = new pon((dwe)sFObject);
                pon2.aaa(this.bwdk);
                this.getDesktopPane().add(pon2);
                pon2.setVisible(true);
                break;
            }
            case 23: {
                pmw pmw2 = new pmw();
                pmw2.aaa((dwy)sFObject);
                pmw2.aaa(this.bwdk);
                this.getDesktopPane().add(pmw2);
                pmw2.setVisible(true);
                break;
            }
            case 106: {
                pni pni2 = new pni();
                pni2.aaa((SFSphereShapeRepresentationObject)sFObject);
                this.getDesktopPane().add(pni2);
                pni2.setVisible(true);
                break;
            }
            case 121: {
                ora ora2 = new ora();
                ora2.aaa((dwr)sFObject);
                ora2.aaa(this.bwdk);
                this.getDesktopPane().add(ora2);
                ora2.setVisible(true);
                break;
            }
            case 140: {
                ooq ooq2 = new ooq((dwo)sFObject);
                this.getDesktopPane().add(ooq2);
                ooq2.setVisible(true);
                break;
            }
            case 144: {
                oto oto2 = oto.byrp;
                if (oto2 == null) {
                    oto2 = new oto();
                    oto2.tes();
                    this.getDesktopPane().add(oto2);
                    oto2.setVisible(true);
                }
                oto2.aab((dwu)sFObject);
                oto2.getDesktopPane().getDesktopManager().activateFrame(oto2);
                try {
                    oto2.setSelected(true);
                }
                catch (Exception exception) {}
                break;
            }
            case 168: {
                sph sph2 = new sph();
                sph2.aaa(this.bwdk);
                sph2.aaa((rsb)sFObject);
                this.getDesktopPane().add(sph2);
                sph2.setVisible(true);
                break;
            }
            case 141: {
                osn osn2 = new osn(this.bwdk, (dwt)sFObject);
                this.getDesktopPane().add(osn2);
                osn2.setVisible(true);
                break;
            }
            default: {
                if (!(sFObject instanceof cgf)) break;
                pie pie2 = new pie((cgf)sFObject);
                pie2.aaa(this.bwdk);
                this.getDesktopPane().add(pie2);
                pie2.setVisible(true);
            }
        }
    }

    void ucd() {
        if (this.cbdi != null) {
            this.cbde.abc(this.cbdf);
            ((prm)this.cbdi.getModel()).tmn();
            ((prm)this.cbdi.getModel()).fireTableDataChanged();
            this.cbdi.invalidate();
            this.uce();
        }
    }

    private void uce() {
        int n = 0;
        n = this.cbdf.size();
        this.setTitle(this.bwjz + ", Objects = [" + n + "]");
    }

    private void ucf() {
        int n = this.cbdi.getSelectedRow();
        SFObject sFObject = ((prm)this.cbdi.getModel()).edq(n);
        if (sFObject == null) {
            return;
        }
        int n2 = sFObject.getObjectType();
        if (n2 == 24 || n2 == 5) {
            ouh ouh2 = new ouh(this.bwdk);
            this.getDesktopPane().add(ouh2);
            ouh2.aax(sFObject);
            ouh2.setVisible(true);
        }
    }

    public void ucg() {
    }
}

