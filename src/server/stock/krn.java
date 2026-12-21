// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.plaf.ComponentUI;
import sun.swing.FilePane;

public class krn
extends JFileChooser
implements ActionListener {
    hpg kIJ = new hpg();
    jtz cAm = null;
    private frh fx = null;
    private dmw kIK = null;
    private pu bbH = new pu();
    private String cAn = null;
    private boolean kIL = true;
    private cfj kIM;
    private dxs kIN = null;
    private JComboBox kIO = null;
    private static Map kIP = kvs.cgz();
    private List eN = kvs.cgy();
    private apt kIQ = null;
    List kIR = kvs.cgy();
    private static Map kIS = kvs.cgz();
    private static Font kIT = new Font("Tahoma", 0, 11);
    private int Size = 96;

    public List cfn() {
        return this.eN;
    }

    public void bg(List list) {
        this.eN = list;
    }

    public int cfo() {
        return this.kIO.getSelectedIndex();
    }

    public void HR(int n2) {
        this.kIO.setSelectedIndex(n2);
    }

    private static Component a(Container container, Class clazz) {
        for (int i2 = 0; i2 < container.getComponentCount(); ++i2) {
            Component component;
            Component component2 = container.getComponent(i2);
            if (component2.getClass() == clazz) {
                return component2;
            }
            if (!(component2 instanceof Container) || (component = krn.a((Container)component2, clazz)) == null) continue;
            return component;
        }
        return null;
    }

    public krn(String string, boolean bl2) {
        this(string, bl2, 5);
    }

    @Override
    public void updateUI() {
        super.updateUI();
        this.cfp();
    }

    public krn(String string, boolean bl2, int n2) {
        super(string);
        this.kIL = bl2;
        if (this.kIL) {
            this.kIQ = new apt(this, this, n2);
            this.setAccessory(this.kIQ);
        }
        this.setDragEnabled(true);
        this.setFileSelectionMode(2);
        this.kIK = new dmw(this);
        this.kIN = new dxs(this);
        if (n2 != 5) {
            this.setFileView(this.kIN);
        }
        this.cfq();
        this.cfp();
    }

    private void cfp() {
        FilePane filePane = (FilePane)krn.a((Container)this, FilePane.class);
        JScrollPane jScrollPane = (JScrollPane)krn.a(filePane, JScrollPane.class);
        Component component = jScrollPane.getViewport().getView();
        component.addKeyListener(new boc(this));
        component.setDropTarget(new DropTarget(this, new bob(this)));
    }

    public void Bm() {
        this.kIQ.Bm();
    }

    private void cfq() {
        FilePane filePane = (FilePane)krn.a((Container)this, FilePane.class);
        JScrollPane jScrollPane = (JScrollPane)krn.a(filePane, JScrollPane.class);
        Component component = jScrollPane.getViewport().getView();
        if (this.kIO != null && this.kIO.getSelectedIndex() != 5) {
            component.setForeground(Color.white);
        } else {
            component.setForeground(Color.black);
        }
    }

    private void qU(String string) {
        TreeMap treeMap = (TreeMap)kIP.get(this.cfs().getAbsolutePath());
        if (treeMap == null) {
            return;
        }
        for (File file : treeMap.values()) {
            if (!file.getName().toLowerCase().startsWith(string.toLowerCase())) continue;
            this.setSelectedFile(file);
            break;
        }
    }

    public krn(String string) {
        this(string, true, 5);
    }

    public krn(jtz jtz2) {
        super(jtz2);
    }

    public krn() {
        this(null, false, 5);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    @Override
    protected void setUI(ComponentUI componentUI) {
        super.setUI(new hqc(this, this));
    }

    @Override
    public void approveSelection() {
        int n2;
        jtz jtz2 = this.lR();
        if (jtz2 == null) {
            return;
        }
        jtz2 = new jtz(this.qV(jtz2.getAbsolutePath()));
        this.setSelectedFile(jtz2);
        if (jtz2.exists() && this.getDialogType() == 1 && (n2 = JOptionPane.showConfirmDialog(this, "Overwrite existing file?", "File save Dialog", 0)) == 1) {
            this.repaint();
            return;
        }
        act.ahl = this.cfs();
        super.approveSelection();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Edit")) {
            dkh.c(0, this.getClass().getName(), "Edit file. Check if file is XML file");
            jtz jtz2 = this.lR();
            String string = kqo.qO(jtz2.getAbsolutePath());
            if (this.bbH.aA(string)) {
                ahg ahg2 = new ahg(jtz2);
                if (this.fx != null) {
                    this.fx.aVC().add(ahg2);
                    ahg2.setVisible(true);
                } else {
                    dkh.c(5, this.getClass().getName(), "ContentPane is null!");
                }
            }
        }
    }

    private String qV(String string) {
        if (this.cAn != null) {
            int n2 = string.lastIndexOf(".");
            if (n2 != -1) {
                if (!string.substring(n2).equalsIgnoreCase(this.cAn)) {
                    string = string + this.cAn;
                }
            } else {
                string = string + this.cAn;
            }
        }
        return string;
    }

    public String Ql() {
        return this.cAn;
    }

    public void ec(String string) {
        this.cAn = string;
    }

    public boolean cfr() {
        return this.kIL;
    }

    public void oa(boolean bl2) {
        this.kIL = bl2;
    }

    public jtz lR() {
        File file = super.getSelectedFile();
        if (file == null) {
            return null;
        }
        return new jtz(file.getAbsolutePath());
    }

    public jtz cfs() {
        File file = super.getCurrentDirectory();
        if (file == null) {
            return null;
        }
        return new jtz(file.getAbsolutePath());
    }

    public jtz[] cft() {
        File[] fileArray = super.getSelectedFiles();
        jtz[] jtzArray = new jtz[fileArray.length];
        for (int i2 = 0; i2 < fileArray.length; ++i2) {
            jtzArray[i2] = new jtz(fileArray[i2].getAbsolutePath());
        }
        return jtzArray;
    }

    public void a(cfj cfj2) {
        this.kIM = cfj2;
    }

    static /* synthetic */ cfj a(krn krn2) {
        return krn2.kIM;
    }

    static /* synthetic */ frh b(krn krn2) {
        return krn2.fx;
    }

    static /* synthetic */ dmw c(krn krn2) {
        return krn2.kIK;
    }

    static /* synthetic */ JComboBox a(krn krn2, JComboBox jComboBox) {
        krn2.kIO = jComboBox;
        return krn2.kIO;
    }

    static /* synthetic */ int d(krn krn2) {
        return krn2.Size;
    }

    static /* synthetic */ int a(krn krn2, int n2) {
        krn2.Size = n2;
        return krn2.Size;
    }

    static /* synthetic */ void e(krn krn2) {
        krn2.cfq();
    }

    static /* synthetic */ dxs f(krn krn2) {
        return krn2.kIN;
    }

    static /* synthetic */ List g(krn krn2) {
        return krn2.eN;
    }

    static /* synthetic */ pu h(krn krn2) {
        return krn2.bbH;
    }

    static /* synthetic */ Map cfu() {
        return kIS;
    }

    static /* synthetic */ Font cfv() {
        return kIT;
    }
}

