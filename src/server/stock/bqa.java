// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collection;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import spenefett.util.SFGUID;

public class bqa
extends dqj
implements ActionListener {
    private Dimension dP = new Dimension(750, 320);
    private Collection cKU = kvs.cgy();
    private SFGUID cKV = null;
    private hjn cKW = null;
    private frh fx = null;
    private ehk cKX = null;
    private String aaW;
    private jni cKY = null;
    private boolean cKZ = true;
    private ayh cLa;
    private int cLb = 0;
    public static bqa cLc = null;

    public bqa(Collection collection, String string, SFGUID sFGUID) {
        super(false);
        cLc = this;
        this.setClosable(true);
        this.cKV = sFGUID;
        this.cKU = collection;
        this.a(string, this.cKV);
        this.setPreferredSize(this.dP);
        this.cKX = new ehk(this);
        this.cKW = new hjn(this);
        this.qO();
        this.pack();
        Thread thread = new Thread(new alh(this));
        thread.start();
        this.addInternalFrameListener(new fze(this));
    }

    public void a(String string, SFGUID sFGUID) {
        this.aaW = " ObjectSpace [" + string + "] with GUID [" + sFGUID.getObjectSpaceGUID() + "]";
        this.setTitle(this.aaW);
    }

    public void a(Collection collection, SFGUID sFGUID) {
        this.cLb = -1;
        this.cKU = collection;
        this.cKV = sFGUID;
        this.cKY.kZ(sFGUID);
    }

    public SFGUID DV() {
        return this.cKV;
    }

    public void dD(SFGUID sFGUID) {
        int n2 = -1;
        ayh ayh2 = (ayh)this.cKY.getModel();
        for (int i2 = 0; i2 < ayh2.getRowCount(); ++i2) {
            if (!sFGUID.equals(ayh2.gy(i2).getGUID())) continue;
            n2 = i2;
            break;
        }
        if (n2 != -1) {
            this.cKY.changeSelection(n2, 0, false, false);
        }
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.cKY.a(frh2);
    }

    public void qO() {
        this.cLa = new ayh(this.cKU);
        this.cKY = new jni(this.cLa);
        this.cKY.kZ(this.cKV);
        this.cKY.addMouseListener(this.cKX);
        this.cKY.setSelectionMode(2);
        for (int i2 = 0; i2 < this.cKY.getColumnCount(); ++i2) {
            this.cKY.getColumnModel().getColumn(i2).setPreferredWidth(this.cLa.GB()[i2]);
        }
        JTableHeader jTableHeader = this.cKY.getTableHeader();
        this.cKY.setShowVerticalLines(true);
        this.cKY.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        ez ez2 = new ez(this);
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.cKY.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i3 = 0; i3 < n2; ++i3) {
            tableColumnModel.getColumn(i3).setHeaderRenderer(bmg2);
            tableColumnModel.getColumn(i3).setCellRenderer(ez2);
        }
        ListSelectionModel listSelectionModel = this.cKY.getSelectionModel();
        listSelectionModel.addListSelectionListener(new fzg(this));
        JScrollPane jScrollPane = new JScrollPane(this.cKY);
        this.ezQ.add(jScrollPane);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = actionEvent.getActionCommand();
        if (string.equals("Object Properties")) {
            this.Vc();
        } else if (string.equals("Delete")) {
            this.UZ();
        } else if (string.equals("Update Table")) {
            ((ayh)this.cKY.getModel()).fireTableDataChanged();
        } else if (string.equals("Set Selected")) {
            this.Va();
        } else if (string.equals("Go to Object")) {
            this.dr(false);
        } else if (string.equals("Dissolve Collecion")) {
            this.PQ();
        } else if (string.equals("Inline Collecion")) {
            this.UX();
        } else if (string.equals("Set Selected Height Object")) {
            this.UW();
        } else if (string.equals("Set Global Shader")) {
            this.UV();
        } else if (string.equals("Set as Selected Attachable")) {
            this.UU();
        } else if (string.equals("Toggle Editing of Collection")) {
            this.UT();
        } else if (string.equals("Turn ON Shadowcasting")) {
            this.ds(true);
        } else if (string.equals("Turn OFF Shadowcasting")) {
            this.ds(false);
        } else if (string.equals("Align object(s) to ground")) {
            this.UY();
        } else if (string.equals("Edit Mesh")) {
            this.Vd();
        } else if (string.equals("Hide Selected")) {
            this.UR();
        } else if (string.equals("Unhide All")) {
            this.US();
        } else if (string.equals("Move Selected Objects to this OS")) {
            this.Ve();
        } else if (string.equals("Set Object Category")) {
            this.Vb();
        }
    }

    private void UR() {
        int[] nArray = this.cKY.getSelectedRows();
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            n2 = nArray[i2];
            kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
            if (!(kof2 instanceof izh)) continue;
            izh izh2 = (izh)kof2;
            izh2.setVisible(false);
        }
    }

    private void US() {
    }

    private void UT() {
        gky gky2 = (gky)this.fx.g(4097);
        gky2.wu(38);
        this.fx.a(gky2);
    }

    private void UU() {
        int n2 = this.cKY.getSelectedRow();
        kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
        if (kof2 == null) {
            return;
        }
        int n3 = kof2.getObjectType();
        switch (n3) {
            case 5: 
            case 13: {
                this.fx.hm(kof2.getGUID());
                break;
            }
        }
    }

    private void UV() {
        int n2 = this.cKY.getSelectedRowCount();
        if (n2 > 0) {
            bkt bkt2 = new bkt((Frame)this.fx, true);
            bkt2.setLocationRelativeTo(this);
            bkt2.setVisible(true);
            String string = bkt2.Qt();
            if (string != null) {
                int[] nArray = this.cKY.getSelectedRows();
                int n3 = 0;
                block3: for (int i2 = 0; i2 < nArray.length; ++i2) {
                    n3 = nArray[i2];
                    kof kof2 = ((ayh)this.cKY.getModel()).gy(n3);
                    int n4 = kof2.getObjectType();
                    switch (n4) {
                        case 5: 
                        case 24: 
                        case 29: 
                        case 38: {
                            ahp ahp2 = (ahp)this.fx.g(6913);
                            ahp2.hD(kof2.getGUID());
                            ahp2.l(bvd.cUO);
                            ahp2.dJ(ahp.axx);
                            ahp2.p(0);
                            ahp2.dL(1);
                            ahp2.setShaderName(string);
                            this.fx.a(ahp2);
                            continue block3;
                        }
                    }
                }
            }
        } else {
            JOptionPane.showInternalMessageDialog(this, "No Object(s) or Selected!  Rowcount=" + n2, "Error", 0);
        }
    }

    private void UW() {
        int n2 = this.cKY.getSelectedRow();
        kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
        if (kof2 == null) {
            return;
        }
        int n3 = kof2.getObjectType();
        switch (n3) {
            case 5: 
            case 24: 
            case 29: 
            case 38: {
                this.fx.hl(kof2.getGUID());
                break;
            }
        }
    }

    private void UX() {
        if (act.agr != null) {
            hdk hdk2 = (hdk)this.fx.g(9476);
            hdk2.yZ(3);
            hdk2.hD(act.agr);
            hdk2.l(bvd.cUO);
            this.fx.a(hdk2);
        } else {
            JOptionPane.showInternalMessageDialog(this, "No Object Selected!", "Error", 0);
        }
    }

    private void PQ() {
        if (act.agr != null) {
            hdk hdk2 = (hdk)this.fx.g(9476);
            hdk2.yZ(1);
            hdk2.hD(act.agr);
            hdk2.l(bvd.cUO);
            this.fx.a(hdk2);
            this.fx.dD(null);
        } else {
            JOptionPane.showInternalMessageDialog(this, "No Collection Selected!", "Error", 0);
        }
    }

    private void UY() {
        if (act.agt == null) {
            return;
        }
        int[] nArray = this.cKY.getSelectedRows();
        int n2 = 0;
        block3: for (int i2 = 0; i2 < nArray.length; ++i2) {
            n2 = nArray[i2];
            kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
            int n3 = kof2.getObjectType();
            switch (n3) {
                case 5: 
                case 29: 
                case 38: {
                    iln iln2 = new iln();
                    iln2.ob(dkg.ets);
                    iln2.hD(kof2.getGUID());
                    iln2.l(bvd.cVT);
                    iln2.c(act.agt);
                    this.fx.a(iln2);
                    continue block3;
                }
            }
        }
    }

    private void UZ() {
        int[] nArray = this.cKY.getSelectedRows();
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            n2 = nArray[i2];
            kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
            lzc lzc2 = (lzc)this.fx.g(4101);
            lzc2.Me(2);
            lzc2.c(kof2.getGUID());
            this.fx.a(lzc2);
        }
        ((ayh)this.cKY.getModel()).fireTableDataChanged();
    }

    private void Va() {
        int n2 = this.cKY.getSelectedRow();
        kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
        bqa.a(kof2, this.fx);
    }

    private void Vb() {
        int[] nArray = this.cKY.getSelectedRows();
        String string = JOptionPane.showInputDialog("Please enter Category Text:");
        if (string != null) {
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                kof kof2 = ((ayh)this.cKY.getModel()).gy(nArray[i2]);
                if (string.equals("")) {
                    act.ahF.remove(kof2.getGUID());
                    continue;
                }
                act.ahF.put(kof2.getGUID(), string);
            }
            this.cKY.updateUI();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(kof kof2, frh frh2) {
        Object object;
        if (kof2 instanceof ibx && (object = ims.iXQ) != null) {
            ibx ibx2 = (ibx)kof2;
            ((ims)object).c(ibx2);
        }
        object = null;
        int n2 = 0;
        kof kof3 = kof2;
        synchronized (kof3) {
            if (kof2 == null) {
                return;
            }
            n2 = kof2.getObjectType();
            object = kof2.getGUID();
            object = new SFGUID(((SFGUID)object).getNodeID(), ((SFGUID)object).getObjectSpaceGUID(), ((SFGUID)object).getObjectGUID());
        }
        switch (n2) {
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
            case 144: {
                frh2.dD((SFGUID)object);
                if (!act.ahg) break;
                bqa.a(kof2, frh2, true);
                break;
            }
            default: {
                if (n2 <= kiv.kxa.length) break;
                dkh.c(4, "SFObjectSpaceDialog", "getValueAt() Invalid objectType =  " + n2);
            }
        }
    }

    private void dr(boolean bl2) {
        int n2 = this.cKY.getSelectedRow();
        kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
        bqa.a(kof2, this.fx, bl2);
    }

    public static void a(kof kof2, frh frh2, boolean bl2) {
        int n2 = kof2.getObjectType();
        gky gky2 = (gky)frh2.g(4097);
        gky2.wu(115);
        gky2.c(kof2.getGUID());
        gky2.hrC = bl2;
        frh2.a(gky2);
    }

    private void ds(boolean bl2) {
        int n2 = this.cKY.getSelectedRow();
        kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
        int n3 = kof2.getObjectType();
        switch (n3) {
            case 5: {
                azu azu2 = (azu)this.fx.g(6915);
                azu2.hD(kof2.getGUID());
                azu2.l(bvd.cUO);
                azu2.S(bl2);
                azu2.bE(azu.Ka);
                this.fx.a(azu2);
                break;
            }
        }
    }

    private void Vc() {
        int n2 = this.cKY.getSelectedRow();
        kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
        if (kof2 == null) {
            return;
        }
        int n3 = kof2.getObjectType();
        switch (n3) {
            case 13: {
                bkz bkz2 = new bkz((igg)kof2);
                bkz2.a(this.fx);
                this.getDesktopPane().add(bkz2);
                bkz2.setVisible(true);
                break;
            }
            case 5: {
                fdw fdw2 = new fdw((izh)kof2);
                fdw2.a(this.fx);
                this.getDesktopPane().add(fdw2);
                fdw2.setVisible(true);
                break;
            }
            case 33: {
                emu emu2 = new emu((izm)kof2);
                emu2.a(this.fx);
                this.getDesktopPane().add(emu2);
                emu2.setVisible(true);
                break;
            }
            case 50: {
                gtx gtx2 = new gtx((kbh)kof2);
                gtx2.a(this.fx);
                this.getDesktopPane().add(gtx2);
                gtx2.setVisible(true);
                break;
            }
            case 51: {
                jfw jfw2 = new jfw((drw)kof2);
                jfw2.a(this.fx);
                this.getDesktopPane().add(jfw2);
                jfw2.setVisible(true);
                break;
            }
            case 58: {
                irk irk2 = new irk((gbc)kof2);
                irk2.a(this.fx);
                this.getDesktopPane().add(irk2);
                irk2.setVisible(true);
                break;
            }
            case 59: {
                adu adu2 = new adu((dpe)kof2);
                adu2.a(this.fx);
                this.getDesktopPane().add(adu2);
                adu2.setVisible(true);
                break;
            }
            case 29: 
            case 38: {
                bjx bjx2 = new bjx((gqn)kof2);
                bjx2.a(this.fx);
                this.getDesktopPane().add(bjx2);
                bjx2.setVisible(true);
                break;
            }
            case 8: 
            case 9: 
            case 10: {
                dxd dxd2 = new dxd((uj)kof2);
                dxd2.a(this.fx);
                this.getDesktopPane().add(dxd2);
                dxd2.setVisible(true);
                break;
            }
            case 36: {
                drp drp2 = new drp((bjs)kof2);
                drp2.a(this.fx);
                this.getDesktopPane().add(drp2);
                drp2.setVisible(true);
                break;
            }
            case 47: {
                aiv aiv2 = new aiv((arf)kof2);
                aiv2.a(this.fx);
                this.getDesktopPane().add(aiv2);
                aiv2.setVisible(true);
                break;
            }
            case 53: {
                jak jak2 = new jak((cwp)kof2);
                jak2.a(this.fx);
                this.getDesktopPane().add(jak2);
                jak2.setVisible(true);
                break;
            }
            case 74: {
                bcf bcf2 = new bcf((lyr)kof2);
                bcf2.a(this.fx);
                this.getDesktopPane().add(bcf2);
                bcf2.setVisible(true);
                break;
            }
            case 69: {
                ayl ayl2 = new ayl((esk)kof2);
                ayl2.a(this.fx);
                this.getDesktopPane().add(ayl2);
                ayl2.setVisible(true);
                break;
            }
            case 23: {
                ivn ivn2 = new ivn();
                ivn2.a((dwv)kof2);
                ivn2.a(this.fx);
                this.getDesktopPane().add(ivn2);
                ivn2.setVisible(true);
                break;
            }
            case 106: {
                axg axg2 = new axg();
                axg2.a((jrm)kof2);
                this.getDesktopPane().add(axg2);
                axg2.setVisible(true);
                break;
            }
            case 121: {
                dpp dpp2 = new dpp();
                dpp2.a((gjn)kof2);
                dpp2.a(this.fx);
                this.getDesktopPane().add(dpp2);
                dpp2.setVisible(true);
                break;
            }
            case 140: {
                egh egh2 = new egh((jta)kof2);
                this.getDesktopPane().add(egh2);
                egh2.setVisible(true);
                break;
            }
            case 144: {
                ims ims2 = ims.iXQ;
                if (ims2 == null) {
                    ims2 = new ims();
                    ims2.it();
                    this.getDesktopPane().add(ims2);
                    ims2.setVisible(true);
                }
                ims2.c((ibx)kof2);
                ims2.getDesktopPane().getDesktopManager().activateFrame(ims2);
                try {
                    ims2.setSelected(true);
                }
                catch (Exception exception) {}
                break;
            }
            case 141: {
                iav iav2 = new iav(this.fx, (kzr)kof2);
                this.getDesktopPane().add(iav2);
                iav2.setVisible(true);
                break;
            }
            default: {
                if (!(kof2 instanceof esw)) break;
                yw yw2 = new yw((esw)kof2);
                yw2.a(this.fx);
                this.getDesktopPane().add(yw2);
                yw2.setVisible(true);
            }
        }
    }

    private void qQ() {
        if (this.cKY != null) {
            this.cLa.d(this.cKU);
            ((ayh)this.cKY.getModel()).bea();
            ((ayh)this.cKY.getModel()).fireTableDataChanged();
            this.cKY.invalidate();
            this.qR();
        }
    }

    private void qR() {
        int n2 = 0;
        n2 = this.cKU.size();
        this.setTitle(this.aaW + ", Objects = [" + n2 + "]");
    }

    private void Vd() {
        int n2 = this.cKY.getSelectedRow();
        kof kof2 = ((ayh)this.cKY.getModel()).gy(n2);
        if (kof2 == null) {
            return;
        }
        int n3 = kof2.getObjectType();
        if (n3 == 24 || n3 == 5) {
            fup fup2 = new fup(this.fx);
            this.getDesktopPane().add(fup2);
            fup2.h(kof2);
            fup2.setVisible(true);
        }
    }

    public void Ve() {
    }

    static /* synthetic */ boolean a(bqa bqa2, boolean bl2) {
        bqa2.cKZ = bl2;
        return bqa2.cKZ;
    }

    static /* synthetic */ void a(bqa bqa2) {
        bqa2.Va();
    }

    static /* synthetic */ hjn b(bqa bqa2) {
        return bqa2.cKW;
    }

    static /* synthetic */ jni c(bqa bqa2) {
        return bqa2.cKY;
    }

    static /* synthetic */ void d(bqa bqa2) {
        bqa2.Vc();
    }

    static /* synthetic */ boolean e(bqa bqa2) {
        return bqa2.cKZ;
    }

    static /* synthetic */ Collection f(bqa bqa2) {
        return bqa2.cKU;
    }

    static /* synthetic */ int g(bqa bqa2) {
        return bqa2.cLb;
    }

    static /* synthetic */ int a(bqa bqa2, int n2) {
        bqa2.cLb = n2;
        return bqa2.cLb;
    }

    static /* synthetic */ void h(bqa bqa2) {
        bqa2.qQ();
    }
}

