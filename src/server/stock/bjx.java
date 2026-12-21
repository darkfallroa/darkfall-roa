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

public class bjx
extends kxu
implements ActionListener {
    private gqn cwO = null;
    private frh fx = null;
    private djd Za = null;
    private gzz cwP = null;
    private JPanel Zf = null;
    private lpf Zg = null;
    private JPanel Zh = null;
    private JButton aBZ = null;
    private jzu Zj = null;
    private jzu Zk = null;
    private ewz cwQ = null;
    private ewz cwR = null;
    private cj cwS = null;
    private hzy cwT = null;

    public bjx(gqn gqn2) {
        this.setTitle("ObjectCollection  properties");
        this.setPreferredSize(new Dimension(450, 300));
        this.cwO = gqn2;
        this.qw();
        this.pack();
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.cwT.a(frh2);
    }

    private void qw() {
        this.Za = new djd(this);
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.b(jPanel);
        this.addTab("General", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.l(jPanel);
        this.addTab("Coordinates", jPanel);
        afh afh2 = new afh(this, new BorderLayout());
        this.a(afh2);
        this.addTab("Contents", afh2);
    }

    private void b(JPanel jPanel) {
        cj cj2 = null;
        cj2 = new cj("GUID", this.cwO.getGUID().toString());
        jPanel.add(cj2);
        cj2 = new cj("XML SFFile:", this.cwO.big());
        jPanel.add(cj2);
        this.cwP = new gzz("Scale", Float.toString(this.cwO.getScale()));
        jPanel.add(this.cwP);
        this.aBZ = new JButton("Save As Template");
        this.aBZ.addActionListener(new lql(this));
        jPanel.add(this.aBZ);
    }

    private void l(JPanel jPanel) {
        this.Zj = new jzu("Position", this.cwO.getPosition());
        jPanel.add(this.Zj);
        this.Zk = new jzu("Rotation", this.cwO.uX());
        jPanel.add(this.Zk);
        if (this.cwO instanceof jxm) {
            jxm jxm2 = (jxm)this.cwO;
            this.cwR = new ewz(this, "Grid Dimension", jxm2.aCK());
            jPanel.add(this.cwR);
            this.cwQ = new ewz(this, "PivotPoint Cell:", jxm2.bVH().aCL());
            jPanel.add(this.cwQ);
            this.cwS = new cj("Size of each Cell in the Grid: ", Double.toString(jxm2.bVH().aRL()));
            jPanel.add(this.cwS);
            cj cj2 = new cj("No of Objects", Integer.toString(jxm2.bVH().aRF()).toString());
            jPanel.add(cj2);
        }
    }

    private void a(afh afh2) {
        bxq bxq2 = new bxq(this.cwO);
        this.cwT = new hzy(bxq2);
        this.cwT.jw(this.cwO.getGUID());
        this.cwT.setSelectionMode(2);
        JTableHeader jTableHeader = this.cwT.getTableHeader();
        this.cwT.setShowVerticalLines(true);
        this.cwT.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.cwT.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cwT);
        afh2.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        afh2.add(jScrollPane);
    }

    @Override
    protected void qx() {
        Object object;
        if (this.Zj.hasChanged()) {
            object = (enl)this.fx.g(1025);
            ((SFMessageBase)object).hD(this.cwO.getGUID());
            ((enl)object).setPosition(this.Zj.aaq());
            ((enl)object).qT(8);
            this.fx.a((SFMessageBase)object);
        }
        if (this.Zk.hasChanged()) {
            object = (enl)this.fx.g(1025);
            ((SFMessageBase)object).hD(this.cwO.getGUID());
            ((enl)object).setRotation(new jei(this.Zk.aaq()));
            ((enl)object).qT(32);
            this.fx.a((SFMessageBase)object);
        }
        if (this.cwO instanceof jxm) {
            Object object2;
            if (this.cwR != null && this.cwR.hasChanged()) {
                object = ((jxm)this.cwO).bVH().aCK();
                object2 = this.cwR.aKb();
                if (((n)object2).X < ((n)object).X || ((n)object2).Y < ((n)object).Y || ((n)object2).D < ((n)object).D) {
                    int n2 = JOptionPane.showConfirmDialog(this, "New Grid dimension is smaller than old Grid dimension! Objects will be deleted. Continue?", "New Dimension is smaller", 0);
                    if (n2 == 0) {
                        ehc ehc2 = (ehc)this.fx.g(9474);
                        ehc2.hD(this.cwO.getGUID());
                        ehc2.l(bvd.cUO);
                        ehc2.qu(5);
                        ehc2.d(this.cwR.aKb());
                        this.fx.a(ehc2);
                    }
                } else {
                    ehc ehc3 = (ehc)this.fx.g(9474);
                    ehc3.hD(this.cwO.getGUID());
                    ehc3.l(bvd.cUO);
                    ehc3.qu(5);
                    ehc3.d(this.cwR.aKb());
                    this.fx.a(ehc3);
                }
            }
            if (this.cwQ != null && this.cwQ.hasChanged()) {
                object = this.cwQ.aKb();
                object2 = (ehc)this.fx.g(9474);
                ((SFMessageBase)object2).hD(this.cwO.getGUID());
                ((SFMessageBase)object2).l(bvd.cUO);
                ((ehc)object2).qu(6);
                ((ehc)object2).e((n)object);
                this.fx.a((SFMessageBase)object2);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    private void w(ActionEvent actionEvent) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/collection/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            String string = ((File)object).toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                gky gky2 = (gky)this.fx.g(4097);
                gky2.wu(16);
                try {
                    gky2.setFileName(((File)object).getAbsolutePath());
                }
                catch (Exception exception) {
                    // empty catch block
                }
                gky2.c(this.cwO.getGUID());
                this.fx.a(gky2);
                String string3 = "Saving ObjectModuleTemplate [" + object + "]";
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    static /* synthetic */ void a(bjx bjx2, ActionEvent actionEvent) {
        bjx2.w(actionEvent);
    }

    static /* synthetic */ hzy a(bjx bjx2) {
        return bjx2.cwT;
    }

    static /* synthetic */ djd b(bjx bjx2) {
        return bjx2.Za;
    }

    static /* synthetic */ lpf c(bjx bjx2) {
        return bjx2.Zg;
    }
}

