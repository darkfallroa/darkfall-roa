// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.filechooser.FileFilter;
import org.w3c.dom.Document;

public class boy
extends dqj {
    private frh fx = null;
    private lmw cJT;
    private String[] cJU;
    private Dimension dP = new Dimension(600, 400);
    private lpf cJV;
    private gza cJW;
    private JButton cJX = new JButton("Load Bone Config");
    private JButton cJY = new JButton("Save Bone Config");
    private JButton cJZ = new JButton("Reset Bone Config");
    private JButton cKa = new JButton("Rebuild Bone list");
    private String pu;

    public boy(frh frh2, String string) {
        super(false);
        assert (string != null) : "PSAFile is null!";
        this.fx = frh2;
        this.pu = string;
        this.Uu();
        this.cJW = new gza(this);
        this.setClosable(true);
        this.setPreferredSize(this.dP);
        this.bX();
        this.setTitle("Bone Picker Dialog");
        this.pack();
        try {
            Thread.sleep(1000L);
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "sendBoneInfoMessage() : Exception. Could not sleep. \n" + exception);
        }
        this.ak(null);
    }

    private void bX() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        this.a(jPanel3);
        this.p(jPanel3);
        this.cJX.setToolTipText("Loads a previous bone configuration");
        this.cJY.setToolTipText("Saved the bone configuration");
        this.cJZ.setToolTipText("Reset the bone configuration");
        this.cKa.setToolTipText("Press this button to get Bone List");
        jPanel2.add(this.cJZ);
        jPanel2.add(this.cJX);
        jPanel2.add(this.cJY);
        jPanel2.add(this.cKa);
        this.cJX.addActionListener(new leu(this));
        this.cJY.addActionListener(new lev(this));
        this.cJZ.addActionListener(new lep(this));
        this.cKa.addActionListener(new leq(this));
        this.ezQ.add((Component)jPanel, "North");
        this.ezQ.add((Component)jPanel3, "Center");
        this.ezQ.add((Component)jPanel2, "South");
    }

    private void p(JPanel jPanel) {
        ica ica2 = new ica(new ArrayList());
        this.cJT = new lmw(ica2);
        this.cJT.setSelectionMode(2);
        this.cJT.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        try {
            this.cJT.setDefaultRenderer(Class.forName("java.lang.Object"), this.cJT.cnE());
        }
        catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
        }
        this.cJT.setShowVerticalLines(true);
        this.cJT.setShowHorizontalLines(true);
        JScrollPane jScrollPane = new JScrollPane(this.cJT);
        jPanel.add((Component)jScrollPane, "Center");
    }

    private void a(JPanel jPanel) {
        Object[] objectArray = new String[]{"lalala", "1", "chop d", "eat bread"};
        this.cJV = new lpf(objectArray, "Animation Sets", true);
        this.cJV.b(this.cJW);
        jPanel.add((Component)this.cJV, "West");
    }

    private void ag(ActionEvent actionEvent) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "worldbuilder/bone-configs/");
            object = new fez("xml", "Bone cofigurations");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            String string = "";
            try {
                string = kqo.qH(((File)object).getAbsolutePath());
            }
            catch (FileNotFoundException fileNotFoundException) {
                fileNotFoundException.printStackTrace();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                return;
            }
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(igi.iQm);
            Object object2 = xStream.fromXML(string);
            assert (object2 instanceof jzf[]);
            jzf[] jzfArray = (jzf[])object2;
            for (int i2 = 0; i2 < jzfArray.length; ++i2) {
                jzf jzf2 = jzfArray[i2];
                if (!act.agY.containsKey(jzf2.bWa())) {
                    dkh.c(5, this.getClass().getSimpleName(), "receiveResourceResponseForObject() : Cannot load config for non-existing AnimSet [" + jzf2.bWa() + "]. Skipping.");
                    continue;
                }
                List list = (List)act.agY.get(jzf2.bWa());
                String[] stringArray = jzf2.ly();
                block6: for (int i3 = 0; i3 < stringArray.length; ++i3) {
                    String string2 = stringArray[i3];
                    for (fnu fnu2 : list) {
                        if (!fnu2.aKr().equals(string2)) continue;
                        fnu2.iS(false);
                        continue block6;
                    }
                }
            }
        }
    }

    private void ah(ActionEvent actionEvent) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "worldbuilder/bone-configs/");
            krn2.addChoosableFileFilter(new fez("xml", "XML Files"));
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        jtz jtz2 = krn2.lR();
        if (jtz2 != null && n2 == 0) {
            String string = jtz2.toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                jzf[] jzfArray = this.wy();
                XStream xStream = new XStream(new DomDriver());
                xStream.setClassLoader(igi.iQm);
                String string3 = xStream.toXML(jzfArray);
                Document document = jqv.pM(string3);
                gbw.b(document, jtz2);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    private void ai(ActionEvent actionEvent) {
        this.dispose();
    }

    private void aj(ActionEvent actionEvent) {
        int n2 = JOptionPane.showInternalConfirmDialog(this, "Reset Bone Configuration for all Sets?", "Reset", 0);
        if (n2 == 0) {
            for (List list : act.agY.values()) {
                for (fnu fnu2 : list) {
                    fnu2.iS(true);
                }
            }
            this.cJT.revalidate();
            this.cJT.repaint();
        }
    }

    private void ak(ActionEvent actionEvent) {
        Map map2 = act.agY;
        this.cJU = new String[map2.size()];
        this.cJU = map2.keySet().toArray(this.cJU);
        this.cJV.setListData(this.cJU);
        this.cJV.revalidate();
    }

    private void Uu() {
        end end2 = (end)this.fx.g(4114);
        end2.K(this.pu);
        end2.at(1);
        this.fx.a(end2);
    }

    private List k(String[] stringArray) {
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string = stringArray[i2];
            fnu fnu2 = new fnu();
            fnu2.iB(string);
            fnu2.iS(true);
            arrayList.add(fnu2);
        }
        return arrayList;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public frh ca() {
        return this.fx;
    }

    public String[] Uv() {
        return this.cJU;
    }

    public jzf[] wy() {
        jzf[] jzfArray = null;
        ArrayList arrayList = kvs.cgy();
        int n2 = 0;
        jzf jzf2 = null;
        boolean bl2 = false;
        ArrayList arrayList2 = null;
        Iterator iterator = act.agY.keySet().iterator();
        while (iterator.hasNext()) {
            bl2 = false;
            String string = (String)iterator.next();
            List list = (List)act.agY.get(string);
            arrayList2 = kvs.cgy();
            for (fnu fnu2 : list) {
                jzf2 = new jzf();
                jzf2.pX(string);
                if (fnu2 == null || fnu2.aRB()) continue;
                bl2 = true;
                dkh.c(0, this.getClass().getName(), "buildExcludeList() : Adding Bone [" + fnu2 + "] to List for Set [" + jzf2.bWa() + "]");
                arrayList2.add(fnu2.aKr());
            }
            if (bl2) {
                String[] stringArray = arrayList2.toArray(new String[arrayList2.size()]);
                assert (jzf2 != null);
                jzf2.d(stringArray);
                arrayList.add(jzf2);
            }
            arrayList2 = null;
            ++n2;
        }
        if (!arrayList.isEmpty()) {
            jzfArray = new jzf[arrayList.size()];
            int n3 = arrayList.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                jzfArray[i2] = (jzf)arrayList.get(i2);
            }
        }
        return jzfArray;
    }

    static /* synthetic */ void a(boy boy2, ActionEvent actionEvent) {
        boy2.ag(actionEvent);
    }

    static /* synthetic */ void b(boy boy2, ActionEvent actionEvent) {
        boy2.ah(actionEvent);
    }

    static /* synthetic */ void c(boy boy2, ActionEvent actionEvent) {
        boy2.aj(actionEvent);
    }

    static /* synthetic */ void d(boy boy2, ActionEvent actionEvent) {
        boy2.ak(actionEvent);
    }

    static /* synthetic */ lpf a(boy boy2) {
        return boy2.cJV;
    }

    static /* synthetic */ lmw b(boy boy2) {
        return boy2.cJT;
    }
}

