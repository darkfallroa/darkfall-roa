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
import spenefett.util.SFDarkfallConfig;

public class pqx
extends nzd
implements ActionListener {
    private nvt bwdk = null;
    private Dimension bwny = new Dimension(500, 350);
    private static int cbcs = 1;
    pqw cbct;
    prc cbcu;
    private prb cbcv;
    private JButton bxfs = new JButton("Save Palette");
    private JButton cbcw = new JButton("Check file existance");
    private String cbcx;
    private List ahy;

    public pqx(List list, String string) {
        super(false);
        this.ahy = list;
        this.cbcx = string;
        this.setClosable(true);
        this.ubj();
        ++cbcs;
        this.setPreferredSize(this.bwny);
        this.cbcv = new prb(this);
        this.cbcu = new prc(this);
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        pra pra2 = new pra(this, new BorderLayout());
        this.aac(pra2);
        this.cbcw.addActionListener(new pqy(this));
        jPanel.add(this.cbcw);
        this.bxfs.addActionListener(new pqz(this));
        jPanel.add(this.bxfs);
        this.bwhv.add((Component)pra2, "Center");
        this.bwhv.add((Component)jPanel, "South");
    }

    private void ubj() {
        this.setTitle("Object Palette Nr [" + cbcs + "], Filename [" + this.cbcx + "]");
    }

    void ubk() {
        Iterator iterator = this.ahy.iterator();
        while (iterator.hasNext()) {
            lqo lqo2 = (lqo)iterator.next();
            if (!lqo2.exists()) {
                nhv.aav(4, "", "SFFile [" + String.valueOf(lqo2) + "] does not exist! Removing it from palette.");
                iterator.remove();
            }
            ((prd)this.cbct.getModel()).fireTableDataChanged();
        }
    }

    void ubl() {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "worldbuilder/palette-configs/");
            nwx2.addChoosableFileFilter(new pxa("xml", "Palette Files"));
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo lqo2 = nwx2.tfa();
        if (lqo2 != null) {
            if (n == 0) {
                String string = lqo2.toString();
                String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
                string = string.substring(SFDarkfallConfig.bprh.length() - 1);
                if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                    lwc lwc2 = new lwc();
                    lwc2.aaa(this.ahy, lqo2);
                } else {
                    JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
                }
            }
            this.cbcx = lqo2.getName();
            this.ubj();
        }
    }

    private void aac(JPanel jPanel) {
        prd prd2 = new prd(this.ahy);
        this.cbct = new pqw(prd2);
        this.cbct.addMouseListener(this.cbcv);
        this.cbct.setSelectionMode(2);
        this.cbct.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        JTableHeader jTableHeader = this.cbct.getTableHeader();
        this.cbct.setShowVerticalLines(true);
        this.cbct.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.cbct.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cbct);
        jPanel.add(jScrollPane);
        jPanel.setDropTarget(new DropTarget(this, 1, new pwj(), true));
    }

    void abq(lqo lqo2) {
        nhv.aav(0, this.getClass().getName(), "Gonna load file = " + String.valueOf(lqo2));
        if (this.bwdk != null && lqo2 != null && lqo2.isFile()) {
            hge hge2 = (hge)this.bwdk.aac(4097);
            hge2.bfa(net.boyu);
            hge2.aal(net.bowf);
            hge2.cvj(1);
            hge2.setFileName(lqo2.getAbsolutePath());
            this.bwdk.aaa(hge2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Update Table")) {
            ((prd)this.cbct.getModel()).fireTableDataChanged();
        } else if (actionEvent.getActionCommand().equals("Delete")) {
            int[] nArray = this.cbct.getSelectedRows();
            int n = 0;
            for (int i = 0; i < nArray.length; ++i) {
                n = nArray[i];
                ((prd)this.cbct.getModel()).ecd(n);
            }
            ((prd)this.cbct.getModel()).fireTableDataChanged();
        }
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

