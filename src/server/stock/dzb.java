// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Iterator;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;

public class dzb
extends dqj
implements ActionListener {
    private frh fx = null;
    private Dimension dP = new Dimension(500, 350);
    private static int eKX = 1;
    private ldw eKY;
    private hsh eKZ;
    private cjt eLa;
    private JButton alM = new JButton("Save Palette");
    private JButton eLb = new JButton("Check file existance");
    private String eLc;
    private List akp;

    public dzb(List list, String string) {
        super(false);
        this.akp = list;
        this.eLc = string;
        this.setClosable(true);
        this.axS();
        ++eKX;
        this.setPreferredSize(this.dP);
        this.eLa = new cjt(this);
        this.eKZ = new hsh(this);
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        iu iu2 = new iu(this, new BorderLayout());
        this.c(iu2);
        this.eLb.addActionListener(new iac(this));
        jPanel.add(this.eLb);
        this.alM.addActionListener(new iad(this));
        jPanel.add(this.alM);
        this.ezQ.add((Component)iu2, "Center");
        this.ezQ.add((Component)jPanel, "South");
    }

    private void axS() {
        this.setTitle("Object Palette Nr [" + eKX + "], Filename [" + this.eLc + "]");
    }

    private void axT() {
        Iterator iterator = this.akp.iterator();
        while (iterator.hasNext()) {
            jtz jtz2 = (jtz)iterator.next();
            if (!jtz2.exists()) {
                dkh.c(4, "", "SFFile [" + jtz2 + "] does not exist! Removing it from palette.");
                iterator.remove();
            }
            ((hvv)this.eKY.getModel()).fireTableDataChanged();
        }
    }

    private void axU() {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "worldbuilder/palette-configs/");
            krn2.addChoosableFileFilter(new fez("xml", "Palette Files"));
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz jtz2 = krn2.lR();
        if (jtz2 != null) {
            if (n2 == 0) {
                String string = jtz2.toString();
                String string2 = string.substring(0, hip.igT.length());
                string = string.substring(hip.igT.length() - 1);
                if (string2.equalsIgnoreCase(hip.igT)) {
                    gfm gfm2 = new gfm();
                    gfm2.a(this.akp, jtz2);
                } else {
                    JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
                }
            }
            this.eLc = jtz2.getName();
            this.axS();
        }
    }

    private void c(JPanel jPanel) {
        hvv hvv2 = new hvv(this.akp);
        this.eKY = new ldw(hvv2);
        this.eKY.addMouseListener(this.eLa);
        this.eKY.setSelectionMode(2);
        this.eKY.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        JTableHeader jTableHeader = this.eKY.getTableHeader();
        this.eKY.setShowVerticalLines(true);
        this.eKY.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.eKY.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.eKY);
        jPanel.add(jScrollPane);
        jPanel.setDropTarget(new DropTarget(this, 1, new fxe(), true));
    }

    private void v(jtz jtz2) {
        dkh.c(0, this.getClass().getName(), "Gonna load file = " + jtz2);
        if (this.fx != null && jtz2 != null && jtz2.isFile()) {
            gky gky2 = (gky)this.fx.g(4097);
            gky2.hD(bvd.cVT);
            gky2.l(bvd.cUO);
            gky2.wu(1);
            gky2.setFileName(jtz2.getAbsolutePath());
            this.fx.a(gky2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Update Table")) {
            ((hvv)this.eKY.getModel()).fireTableDataChanged();
        } else if (actionEvent.getActionCommand().equals("Delete")) {
            int[] nArray = this.eKY.getSelectedRows();
            int n2 = 0;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                n2 = nArray[i2];
                ((hvv)this.eKY.getModel()).dl(n2);
            }
            ((hvv)this.eKY.getModel()).fireTableDataChanged();
        }
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(dzb dzb2) {
        dzb2.axT();
    }

    static /* synthetic */ void b(dzb dzb2) {
        dzb2.axU();
    }

    static /* synthetic */ ldw c(dzb dzb2) {
        return dzb2.eKY;
    }

    static /* synthetic */ hsh d(dzb dzb2) {
        return dzb2.eKZ;
    }

    static /* synthetic */ void a(dzb dzb2, jtz jtz2) {
        dzb2.v(jtz2);
    }
}

