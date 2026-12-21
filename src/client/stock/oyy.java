// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.File;
import java.io.FileFilter;
import java.util.Iterator;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class oyy
extends nzd {
    private nvt bwdk = null;
    Dimension bwny = new Dimension(450, 300);
    List bzdp = null;
    List bzdq = null;
    JButton bzdr = new JButton("Convert Meshes");
    JButton bzds = new JButton("Convert X POWAH Meshes");
    nyc bzdt = new nyc("Auto-Replace names in XML Files", true);
    JButton bzdu = new JButton("Process XML Files");
    private nym bzdv = new nym("Nr. of LOD Levels: ", "0");
    String[] bzdw = new String[]{"-- Choose Type---", "Convert to SFM", "Convert to SFMLOD", "Convert to X"};
    private JList bzdx = new JList<String>(this.bzdw);

    public oyy() {
        this.setTitle("Mesh Convert Dialog");
        this.tge();
        this.setPreferredSize(this.bwny);
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel();
        BoxLayout boxLayout = new BoxLayout(jPanel, 1);
        jPanel.add(this.bzdx);
        jPanel.add(this.bzdv);
        jPanel.add(this.bzdt);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        if (SFWorldbuilderGlobals.bvxe) {
            jPanel2.add(this.bzds);
            this.bzds.addActionListener(new oyz(this));
        }
        jPanel2.add(this.bzdr);
        this.bzdr.addActionListener(new oza(this));
        jPanel2.add(this.bzdu);
        this.bzdu.addActionListener(new ozb(this));
        jPanel.add(jPanel2);
        this.bwhv.add(jPanel);
    }

    protected void tut() {
        this.bwdk.tcb();
    }

    protected void tuu() {
        assert (this.bwdk != null);
        String string = SFDarkfallConfig.bprh + "mesh/";
        this.bzdq = this.bwdk.ade(string, "Convert");
        Object object = ner.rzj();
        Iterator iterator = this.bzdq.iterator();
        while (iterator.hasNext()) {
            lqo lqo2 = (lqo)iterator.next();
            if (lqo2.isDirectory()) {
                iterator.remove();
            }
            lqq.aaa(lqo2, (FileFilter)new lrb(".x"), (List)object, true);
        }
        this.bzdq.addAll(object);
        object = SFDarkfallConfig.bprh + "mesh/";
        if (this.bzdx.getSelectedIndex() != -1 && !this.bzdq.isEmpty()) {
            if (this.bzdx.getSelectedIndex() == 1) {
                nhv.aav(0, this.getClass().getName(), "OkButton_actionPerformed() : Converting to SFM!");
            }
            for (lqo lqo2 : this.bzdq) {
                int n = this.bzdx.getSelectedIndex();
                String string2 = lqo2.getAbsolutePath();
                String string3 = null;
                if (n == 1) {
                    string3 = (String)object + lqq.bfj(string2) + ".sfm";
                } else if (n == 2) {
                    string3 = (String)object + lqq.bfj(string2) + ".sfmlod";
                } else if (n == 3) {
                    string3 = (String)object + lqq.bfj(string2) + ".x";
                }
                if (string3 == null) {
                    nhv.aav(5, this.getClass().getName(), "OkButton_actionPerformed() : Unknown ConverType = " + n);
                    return;
                }
                hgu hgu2 = (hgu)this.bwdk.aac(4119);
                hgu2.bfa(net.boyu);
                hgu2.aal(net.bowf);
                hgu2.cwa(n);
                hgu2.axi(string2);
                hgu2.axj(string3);
                hgu2.cvz(Integer.parseInt(this.bzdv.ter()));
                this.bwdk.aaa(hgu2);
                nhv.aav(0, this.getClass().getName(), "OkButton_actionPerformed() : Sendt message!");
            }
        }
    }

    protected void tuv() {
        Object object;
        Object object2;
        assert (this.bwdk != null);
        String string = SFDarkfallConfig.bprh + "xml/";
        this.bzdp = this.bwdk.add(string, "Convert");
        Object object3 = ner.rzj();
        Object object4 = this.bzdp.iterator();
        while (object4.hasNext()) {
            lqo lqo2 = (lqo)object4.next();
            if (lqo2.isDirectory()) {
                object4.remove();
            }
            lqq.aaa(lqo2, (FileFilter)new lrb(".xml"), (List)object3, true);
        }
        this.bzdp.addAll(object3);
        object3 = new lul();
        object4 = SFDarkfallConfig.bprh + "mesh/";
        this.bzdq = ner.rzj();
        for (lqo lqo3 : this.bzdp) {
            String string2 = (String)object4 + ((lul)object3).aas(lqo3);
            object2 = new lqo(string2);
            if (((File)object2).exists()) {
                this.bzdq.add(object2);
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "OkButton_actionPerformed() : MeshFile Does not exist! ->" + String.valueOf(object2));
        }
        if (this.bzdx.getSelectedIndex() != -1 && !this.bzdq.isEmpty()) {
            if (this.bzdx.getSelectedIndex() == 1) {
                nhv.aav(0, this.getClass().getName(), "OkButton_actionPerformed() : Converting to SFM!");
            }
            for (lqo lqo3 : this.bzdq) {
                int n = this.bzdx.getSelectedIndex();
                object2 = lqo3.getAbsolutePath();
                String string3 = null;
                if (n == 1) {
                    string3 = (String)object4 + lqq.bfj((String)object2) + ".sfm";
                } else if (n == 2) {
                    string3 = (String)object4 + lqq.bfj((String)object2) + ".sfmlod";
                } else if (n == 3) {
                    string3 = (String)object4 + lqq.bfj((String)object2) + ".x";
                }
                if (string3 == null) {
                    nhv.aav(5, this.getClass().getName(), "OkButton_actionPerformed() : Unknown ConverType = " + n);
                    return;
                }
                object = (hgu)this.bwdk.aac(4119);
                ((SFMessageBase)object).bfa(net.boyu);
                ((SFMessageBase)object).aal(net.bowf);
                ((hgu)object).cwa(n);
                ((hgu)object).axi((String)object2);
                ((hgu)object).axj(string3);
                ((hgu)object).cvz(Integer.parseInt(this.bzdv.ter()));
                this.bwdk.aaa((SFMessageBase)object);
                nhv.aav(0, this.getClass().getName(), "OkButton_actionPerformed() : Sendt message!");
            }
        }
        if (this.bzdt.tfp()) {
            object4 = SFDarkfallConfig.bprh + "mesh/";
            for (lqo lqo3 : this.bzdp) {
                String string4 = (String)object4 + ((lul)object3).aas(lqo3);
                object2 = new lqo(string4);
                if (((File)object2).exists()) {
                    int n = this.bzdx.getSelectedIndex();
                    object = null;
                    if (n == 1) {
                        object = lqq.bfj(string4) + ".sfm";
                    } else if (n == 2) {
                        object = lqq.bfj(string4) + ".sfmlod";
                    } else if (n == 3) {
                        object = lqq.bfj(string4) + ".x";
                    }
                    if (object == null) {
                        nhv.aav(5, this.getClass().getName(), "OkButton_actionPerformed() : Unknown ConverType = " + n);
                        return;
                    }
                    ((lul)object3).aae(lqo3, (String)object);
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "OkButton_actionPerformed() : MeshFile Does not exist! ->" + String.valueOf(object2));
            }
        }
    }

    public final void aae(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

