// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.filechooser.FileFilter;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public class plq
extends nzy
implements ActionListener {
    private bps caom = null;
    private nvt bwdk = null;
    pnh cafu = null;
    private nym caon = null;
    private JPanel cafz = null;
    nxx caga = null;
    private JPanel cagb = null;
    private JButton caoo = null;
    private nyo cagd = null;
    private nyo bxee = null;
    private nyl caop = null;
    private nyl caoq = null;
    private nyf caor = null;
    plp caos = null;

    public plq(bps bps2) {
        this.setTitle("ObjectCollection  properties");
        this.setPreferredSize(new Dimension(450, 300));
        this.caom = bps2;
        this.tyt();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.caos.aaa(nvt2);
    }

    private void tyt() {
        this.cafu = new pnh(this);
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aaj(jPanel);
        this.aaa("General", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aak(jPanel);
        this.aaa("Coordinates", jPanel);
        pls pls2 = new pls(this, new BorderLayout());
        this.aaa(pls2);
        this.aaa("Contents", pls2);
    }

    private void aaj(JPanel jPanel) {
        nyf nyf2 = null;
        nyf2 = new nyf("GUID", this.caom.getGUID().toString());
        jPanel.add(nyf2);
        nyf2 = new nyf("XML SFFile:", this.caom.esl());
        jPanel.add(nyf2);
        this.caon = new nym("Scale", Float.toString(this.caom.getScale()));
        jPanel.add(this.caon);
        this.caoo = new JButton("Save As Template");
        this.caoo.addActionListener(new plr(this));
        jPanel.add(this.caoo);
    }

    private void aak(JPanel jPanel) {
        this.cagd = new nyo("Position", this.caom.getPosition());
        jPanel.add(this.cagd);
        this.bxee = new nyo("Rotation", this.caom.cob());
        jPanel.add(this.bxee);
        if (this.caom instanceof bpv) {
            bpv bpv2 = (bpv)this.caom;
            this.caoq = new nyl(this, "Grid Dimension", bpv2.esx());
            jPanel.add(this.caoq);
            this.caop = new nyl(this, "PivotPoint Cell:", bpv2.eta().kww());
            jPanel.add(this.caop);
            this.caor = new nyf("Size of each Cell in the Grid: ", Double.toString(bpv2.eta().sfi()));
            jPanel.add(this.caor);
            nyf nyf2 = new nyf("No of Objects", Integer.toString(bpv2.eta().sfc()).toString());
            jPanel.add(nyf2);
        }
    }

    private void aaa(pls pls2) {
        plu plu2 = new plu(this.caom);
        this.caos = new plp(plu2);
        this.caos.bns(this.caom.getGUID());
        this.caos.setSelectionMode(2);
        JTableHeader jTableHeader = this.caos.getTableHeader();
        this.caos.setShowVerticalLines(true);
        this.caos.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.caos.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.caos);
        pls2.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        pls2.add(jScrollPane);
    }

    @Override
    protected void tgg() {
        Object object;
        if (this.cagd.nbh()) {
            object = (gda)this.bwdk.aac(1025);
            ((SFMessageBase)object).bfa(this.caom.getGUID());
            ((gda)object).setPosition(this.cagd.lhw());
            ((gda)object).cqj(8);
            this.bwdk.aaa((SFMessageBase)object);
        }
        if (this.bxee.nbh()) {
            object = (gda)this.bwdk.aac(1025);
            ((SFMessageBase)object).bfa(this.caom.getGUID());
            ((gda)object).setRotation(new nir(this.bxee.lhw()));
            ((gda)object).cqj(32);
            this.bwdk.aaa((SFMessageBase)object);
        }
        if (this.caom instanceof bpv) {
            Object object2;
            if (this.caoq != null && this.caoq.nbh()) {
                object = ((bpv)this.caom).eta().esx();
                object2 = this.caoq.tfs();
                if (((ngl)object2).X < ((ngl)object).X || ((ngl)object2).Y < ((ngl)object).Y || ((ngl)object2).btfs < ((ngl)object).btfs) {
                    int n = JOptionPane.showConfirmDialog(this, "New Grid dimension is smaller than old Grid dimension! Objects will be deleted. Continue?", "New Dimension is smaller", 0);
                    if (n == 0) {
                        fdt fdt2 = (fdt)this.bwdk.aac(9474);
                        fdt2.bfa(this.caom.getGUID());
                        fdt2.aal(net.bowf);
                        fdt2.clz(5);
                        fdt2.aac(this.caoq.tfs());
                        this.bwdk.aaa(fdt2);
                    }
                } else {
                    fdt fdt3 = (fdt)this.bwdk.aac(9474);
                    fdt3.bfa(this.caom.getGUID());
                    fdt3.aal(net.bowf);
                    fdt3.clz(5);
                    fdt3.aac(this.caoq.tfs());
                    this.bwdk.aaa(fdt3);
                }
            }
            if (this.caop != null && this.caop.nbh()) {
                object = this.caop.tfs();
                object2 = (fdt)this.bwdk.aac(9474);
                ((SFMessageBase)object2).bfa(this.caom.getGUID());
                ((SFMessageBase)object2).aal(net.bowf);
                ((fdt)object2).clz(6);
                ((fdt)object2).aae((ngl)object);
                this.bwdk.aaa((SFMessageBase)object2);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    void agn(ActionEvent actionEvent) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/collection/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            String string = ((File)object).toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                hge hge2 = (hge)this.bwdk.aac(4097);
                hge2.cvj(16);
                try {
                    hge2.setFileName(((File)object).getAbsolutePath());
                }
                catch (Exception exception) {
                    // empty catch block
                }
                hge2.ahm(this.caom.getGUID());
                this.bwdk.aaa(hge2);
                String string3 = "Saving ObjectModuleTemplate [" + String.valueOf(object) + "]";
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }
}

