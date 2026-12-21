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

public class bbs
extends dqj {
    private frh fx = null;
    Dimension dP = new Dimension(450, 300);
    List lI = null;
    List bvY = null;
    JButton bvZ = new JButton("Convert Meshes");
    JButton bwa = new JButton("Convert X POWAH Meshes");
    dwq bwb = new dwq("Auto-Replace names in XML Files", true);
    JButton bwc = new JButton("Process XML Files");
    private gzz bwd = new gzz("Nr. of LOD Levels: ", "0");
    String[] bwe = new String[]{"-- Choose Type---", "Convert to SFM", "Convert to SFMLOD", "Convert to X"};
    private JList bwf = new JList<String>(this.bwe);

    public bbs() {
        this.setTitle("Mesh Convert Dialog");
        this.bX();
        this.setPreferredSize(this.dP);
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel();
        BoxLayout boxLayout = new BoxLayout(jPanel, 1);
        jPanel.add(this.bwf);
        jPanel.add(this.bwd);
        jPanel.add(this.bwb);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        if (act.agK) {
            jPanel2.add(this.bwa);
            this.bwa.addActionListener(new elc(this));
        }
        jPanel2.add(this.bvZ);
        this.bvZ.addActionListener(new ele(this));
        jPanel2.add(this.bwc);
        this.bwc.addActionListener(new eld(this));
        jPanel.add(jPanel2);
        this.ezQ.add(jPanel);
    }

    protected void If() {
        this.fx.aUK();
    }

    protected void Ig() {
        assert (this.fx != null);
        String string = hip.igT + "mesh/";
        this.bvY = this.fx.D(string, "Convert");
        Object object = kvs.cgy();
        Iterator iterator = this.bvY.iterator();
        while (iterator.hasNext()) {
            jtz jtz2 = (jtz)iterator.next();
            if (jtz2.isDirectory()) {
                iterator.remove();
            }
            kqo.a(jtz2, (FileFilter)new fyp(".x"), (List)object, true);
        }
        this.bvY.addAll(object);
        object = hip.igT + "mesh/";
        if (this.bwf.getSelectedIndex() != -1 && !this.bvY.isEmpty()) {
            if (this.bwf.getSelectedIndex() == 1) {
                dkh.c(0, this.getClass().getName(), "OkButton_actionPerformed() : Converting to SFM!");
            }
            for (jtz jtz2 : this.bvY) {
                int n2 = this.bwf.getSelectedIndex();
                String string2 = jtz2.getAbsolutePath();
                String string3 = null;
                if (n2 == 1) {
                    string3 = (String)object + kqo.qR(string2) + ".sfm";
                } else if (n2 == 2) {
                    string3 = (String)object + kqo.qR(string2) + ".sfmlod";
                } else if (n2 == 3) {
                    string3 = (String)object + kqo.qR(string2) + ".x";
                }
                if (string3 == null) {
                    dkh.c(5, this.getClass().getName(), "OkButton_actionPerformed() : Unknown ConverType = " + n2);
                    return;
                }
                awg awg2 = (awg)this.fx.g(4119);
                awg2.hD(bvd.cVT);
                awg2.l(bvd.cUO);
                awg2.z(n2);
                awg2.o(string2);
                awg2.p(string3);
                awg2.y(Integer.parseInt(this.bwd.ait()));
                this.fx.a(awg2);
                dkh.c(0, this.getClass().getName(), "OkButton_actionPerformed() : Sendt message!");
            }
        }
    }

    protected void Ih() {
        Object object;
        Object object2;
        assert (this.fx != null);
        String string = hip.igT + "xml/";
        this.lI = this.fx.C(string, "Convert");
        Object object3 = kvs.cgy();
        Object object4 = this.lI.iterator();
        while (object4.hasNext()) {
            jtz jtz2 = (jtz)object4.next();
            if (jtz2.isDirectory()) {
                object4.remove();
            }
            kqo.a(jtz2, (FileFilter)new fyp(".xml"), (List)object3, true);
        }
        this.lI.addAll(object3);
        object3 = new rq();
        object4 = hip.igT + "mesh/";
        this.bvY = kvs.cgy();
        for (jtz jtz3 : this.lI) {
            String string2 = (String)object4 + ((rq)object3).m(jtz3);
            object2 = new jtz(string2);
            if (((File)object2).exists()) {
                this.bvY.add(object2);
                continue;
            }
            dkh.c(5, this.getClass().getName(), "OkButton_actionPerformed() : MeshFile Does not exist! ->" + object2);
        }
        if (this.bwf.getSelectedIndex() != -1 && !this.bvY.isEmpty()) {
            if (this.bwf.getSelectedIndex() == 1) {
                dkh.c(0, this.getClass().getName(), "OkButton_actionPerformed() : Converting to SFM!");
            }
            for (jtz jtz3 : this.bvY) {
                int n2 = this.bwf.getSelectedIndex();
                object2 = jtz3.getAbsolutePath();
                String string3 = null;
                if (n2 == 1) {
                    string3 = (String)object4 + kqo.qR((String)object2) + ".sfm";
                } else if (n2 == 2) {
                    string3 = (String)object4 + kqo.qR((String)object2) + ".sfmlod";
                } else if (n2 == 3) {
                    string3 = (String)object4 + kqo.qR((String)object2) + ".x";
                }
                if (string3 == null) {
                    dkh.c(5, this.getClass().getName(), "OkButton_actionPerformed() : Unknown ConverType = " + n2);
                    return;
                }
                object = (awg)this.fx.g(4119);
                ((SFMessageBase)object).hD(bvd.cVT);
                ((SFMessageBase)object).l(bvd.cUO);
                ((awg)object).z(n2);
                ((awg)object).o((String)object2);
                ((awg)object).p(string3);
                ((awg)object).y(Integer.parseInt(this.bwd.ait()));
                this.fx.a((SFMessageBase)object);
                dkh.c(0, this.getClass().getName(), "OkButton_actionPerformed() : Sendt message!");
            }
        }
        if (this.bwb.awL()) {
            object4 = hip.igT + "mesh/";
            for (jtz jtz3 : this.lI) {
                String string4 = (String)object4 + ((rq)object3).m(jtz3);
                object2 = new jtz(string4);
                if (((File)object2).exists()) {
                    int n3 = this.bwf.getSelectedIndex();
                    object = null;
                    if (n3 == 1) {
                        object = kqo.qR(string4) + ".sfm";
                    } else if (n3 == 2) {
                        object = kqo.qR(string4) + ".sfmlod";
                    } else if (n3 == 3) {
                        object = kqo.qR(string4) + ".x";
                    }
                    if (object == null) {
                        dkh.c(5, this.getClass().getName(), "OkButton_actionPerformed() : Unknown ConverType = " + n3);
                        return;
                    }
                    ((rq)object3).a(jtz3, (String)object);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "OkButton_actionPerformed() : MeshFile Does not exist! ->" + object2);
            }
        }
    }

    public final void a(frh frh2) {
        this.fx = frh2;
    }
}

