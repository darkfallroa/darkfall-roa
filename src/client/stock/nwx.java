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
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import sun.swing.FilePane;

public class nwx
extends JFileChooser
implements ActionListener {
    lqm bwdi = new lqm();
    lqo bwdj = null;
    nvt bwdk = null;
    nxv bwdl = null;
    lrv belq = new lrv();
    private String bwdm = null;
    private boolean bwdn = true;
    nxt bwdo;
    nxr bwdp = null;
    JComboBox bwdq = null;
    private static Map bwdr = ner.rzk();
    List bwbl = ner.rzj();
    private nxb bwds = null;
    List bwdt = ner.rzj();
    static Map bwdu = ner.rzk();
    static Font bwdv = new Font("Tahoma", 0, 11);
    int Size = 96;

    public List tet() {
        return this.bwbl;
    }

    public void afx(List list) {
        this.bwbl = list;
    }

    public int teu() {
        return this.bwdq.getSelectedIndex();
    }

    public void ebv(int n) {
        this.bwdq.setSelectedIndex(n);
    }

    private static Component aaa(Container container, Class clazz) {
        for (int i = 0; i < container.getComponentCount(); ++i) {
            Component component;
            Component component2 = container.getComponent(i);
            if (component2.getClass() == clazz) {
                return component2;
            }
            if (!(component2 instanceof Container) || (component = nwx.aaa((Container)component2, clazz)) == null) continue;
            return component;
        }
        return null;
    }

    public nwx(String string, boolean bl) {
        this(string, bl, 5);
    }

    @Override
    public void updateUI() {
        super.updateUI();
        this.tev();
    }

    public nwx(String string, boolean bl, int n) {
        super(string);
        this.bwdn = bl;
        if (this.bwdn) {
            this.bwds = new nxb(this, this, n);
            this.setAccessory(this.bwds);
        }
        this.setDragEnabled(true);
        this.setFileSelectionMode(2);
        this.bwdl = new nxv(this);
        this.bwdp = new nxr(this);
        if (n != 5) {
            this.setFileView(this.bwdp);
        }
        this.tex();
        this.tev();
    }

    private void tev() {
        FilePane filePane = (FilePane)nwx.aaa(this, FilePane.class);
        JScrollPane jScrollPane = (JScrollPane)nwx.aaa(filePane, JScrollPane.class);
        Component component = jScrollPane.getViewport().getView();
        component.addKeyListener(new nwy(this));
        component.setDropTarget(new DropTarget(this, new nwz(this)));
    }

    public void tew() {
        this.bwds.tew();
    }

    void tex() {
        FilePane filePane = (FilePane)nwx.aaa(this, FilePane.class);
        JScrollPane jScrollPane = (JScrollPane)nwx.aaa(filePane, JScrollPane.class);
        Component component = jScrollPane.getViewport().getView();
        if (this.bwdq != null && this.bwdq.getSelectedIndex() != 5) {
            component.setForeground(Color.white);
        } else {
            component.setForeground(Color.black);
        }
    }

    private void bvc(String string) {
        TreeMap treeMap = (TreeMap)bwdr.get(this.tfb().getAbsolutePath());
        if (treeMap == null) {
            return;
        }
        for (File file : treeMap.values()) {
            if (!file.getName().toLowerCase().startsWith(string.toLowerCase())) continue;
            this.setSelectedFile(file);
            break;
        }
    }

    public nwx(String string) {
        this(string, true, 5);
    }

    public nwx(lqo lqo2) {
        super(lqo2);
    }

    public nwx() {
        this(null, false, 5);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    @Override
    protected void setUI(ComponentUI componentUI) {
        super.setUI(new nxp(this, this));
    }

    @Override
    public void approveSelection() {
        int n;
        lqo lqo2 = this.tfa();
        if (lqo2 == null) {
            return;
        }
        lqo2 = new lqo(this.bvd(lqo2.getAbsolutePath()));
        this.setSelectedFile(lqo2);
        if (lqo2.exists() && this.getDialogType() == 1 && (n = JOptionPane.showConfirmDialog(this, "Overwrite existing file?", "File save Dialog", 0)) == 1) {
            this.repaint();
            return;
        }
        SFWorldbuilderGlobals.bvye = this.tfb();
        super.approveSelection();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Edit")) {
            nhv.aav(0, this.getClass().getName(), "Edit file. Check if file is XML file");
            lqo lqo2 = this.tfa();
            String string = lqq.bfg(lqo2.getAbsolutePath());
            if (this.belq.bgc(string)) {
                pvq pvq2 = new pvq(lqo2);
                if (this.bwdk != null) {
                    this.bwdk.tdt().add(pvq2);
                    pvq2.setVisible(true);
                } else {
                    nhv.aav(5, this.getClass().getName(), "ContentPane is null!");
                }
            }
        }
    }

    private String bvd(String object) {
        if (this.bwdm != null) {
            int n = ((String)object).lastIndexOf(".");
            if (n != -1) {
                if (!((String)object).substring(n).equalsIgnoreCase(this.bwdm)) {
                    object = (String)object + this.bwdm;
                }
            } else {
                object = (String)object + this.bwdm;
            }
        }
        return object;
    }

    public String tey() {
        return this.bwdm;
    }

    public void bve(String string) {
        this.bwdm = string;
    }

    public boolean tez() {
        return this.bwdn;
    }

    public void bqq(boolean bl) {
        this.bwdn = bl;
    }

    public lqo tfa() {
        File file = super.getSelectedFile();
        if (file == null) {
            return null;
        }
        return new lqo(file.getAbsolutePath());
    }

    public lqo tfb() {
        File file = super.getCurrentDirectory();
        if (file == null) {
            return null;
        }
        return new lqo(file.getAbsolutePath());
    }

    public lqo[] tfc() {
        File[] fileArray = super.getSelectedFiles();
        lqo[] lqoArray = new lqo[fileArray.length];
        for (int i = 0; i < fileArray.length; ++i) {
            lqoArray[i] = new lqo(fileArray[i].getAbsolutePath());
        }
        return lqoArray;
    }

    public void aaa(nxt nxt2) {
        this.bwdo = nxt2;
    }

    @Override
    public /* synthetic */ File getCurrentDirectory() {
        return this.tfb();
    }

    @Override
    public /* synthetic */ File[] getSelectedFiles() {
        return this.tfc();
    }

    @Override
    public /* synthetic */ File getSelectedFile() {
        return this.tfa();
    }
}

