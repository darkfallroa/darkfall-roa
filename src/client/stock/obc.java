// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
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
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class obc
extends nzd {
    private nvt bwdk = null;
    ocd bwnw;
    private String[] bwnx;
    private Dimension bwny = new Dimension(600, 400);
    nxx bwnz;
    private obh bwoa;
    private JButton bwob = new JButton("Load Bone Config");
    private JButton bwoc = new JButton("Save Bone Config");
    private JButton bwod = new JButton("Reset Bone Config");
    private JButton bwoe = new JButton("Rebuild Bone list");
    private String akuz;

    public obc(nvt nvt2, String string) {
        super(false);
        assert (string != null) : "PSAFile is null!";
        this.bwdk = nvt2;
        this.akuz = string;
        this.thb();
        this.bwoa = new obh(this);
        this.setClosable(true);
        this.setPreferredSize(this.bwny);
        this.tge();
        this.setTitle("Bone Picker Dialog");
        this.pack();
        try {
            Thread.sleep(1000L);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "sendBoneInfoMessage() : Exception. Could not sleep. \n" + String.valueOf(exception));
        }
        this.aax(null);
    }

    private void tge() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        this.aab(jPanel3);
        this.aaa(jPanel3);
        this.bwob.setToolTipText("Loads a previous bone configuration");
        this.bwoc.setToolTipText("Saved the bone configuration");
        this.bwod.setToolTipText("Reset the bone configuration");
        this.bwoe.setToolTipText("Press this button to get Bone List");
        jPanel2.add(this.bwod);
        jPanel2.add(this.bwob);
        jPanel2.add(this.bwoc);
        jPanel2.add(this.bwoe);
        this.bwob.addActionListener(new obd(this));
        this.bwoc.addActionListener(new obe(this));
        this.bwod.addActionListener(new obf(this));
        this.bwoe.addActionListener(new obg(this));
        this.bwhv.add((Component)jPanel, "North");
        this.bwhv.add((Component)jPanel3, "Center");
        this.bwhv.add((Component)jPanel2, "South");
    }

    private void aaa(JPanel jPanel) {
        obi obi2 = new obi(new ArrayList());
        this.bwnw = new ocd(obi2);
        this.bwnw.setSelectionMode(2);
        this.bwnw.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        try {
            this.bwnw.setDefaultRenderer(Class.forName("java.lang.Object"), this.bwnw.ths());
        }
        catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
        }
        this.bwnw.setShowVerticalLines(true);
        this.bwnw.setShowHorizontalLines(true);
        JScrollPane jScrollPane = new JScrollPane(this.bwnw);
        jPanel.add((Component)jScrollPane, "Center");
    }

    private void aab(JPanel jPanel) {
        Object[] objectArray = new String[]{"lalala", "1", "chop d", "eat bread"};
        this.bwnz = new nxx(objectArray, "Animation Sets", true);
        this.bwnz.aaa(this.bwoa);
        jPanel.add((Component)this.bwnz, "West");
    }

    void aat(ActionEvent actionEvent) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "worldbuilder/bone-configs/");
            object = new pxa("xml", "Bone cofigurations");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            String string = "";
            try {
                string = lqq.bez(((File)object).getAbsolutePath());
            }
            catch (FileNotFoundException fileNotFoundException) {
                fileNotFoundException.printStackTrace();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                return;
            }
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(NativeClassLoader.Instance);
            Object object2 = xStream.fromXML(string);
            assert (object2 instanceof njh[]);
            njh[] njhArray = (njh[])object2;
            for (int i = 0; i < njhArray.length; ++i) {
                njh njh2 = njhArray[i];
                if (!SFWorldbuilderGlobals.bvxr.containsKey(njh2.sjp())) {
                    nhv.aav(5, this.getClass().getSimpleName(), "receiveResourceResponseForObject() : Cannot load config for non-existing AnimSet [" + njh2.sjp() + "]. Skipping.");
                    continue;
                }
                List list = (List)SFWorldbuilderGlobals.bvxr.get(njh2.sjp());
                String[] stringArray = njh2.sjq();
                block6: for (int j = 0; j < stringArray.length; ++j) {
                    String string2 = stringArray[j];
                    for (nee nee2 : list) {
                        if (!nee2.rzg().equals(string2)) continue;
                        nee2.boy(false);
                        continue block6;
                    }
                }
            }
        }
    }

    void aau(ActionEvent actionEvent) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "worldbuilder/bone-configs/");
            nwx2.addChoosableFileFilter(new pxa("xml", "XML Files"));
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        lqo lqo2 = nwx2.tfa();
        if (lqo2 != null && n == 0) {
            String string = lqo2.toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                njh[] njhArray = this.the();
                XStream xStream = new XStream(new DomDriver());
                xStream.setClassLoader(NativeClassLoader.Instance);
                String string3 = xStream.toXML(njhArray);
                Document document = lrq.bfy(string3);
                lrr.aaa(document, lqo2);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    private void aav(ActionEvent actionEvent) {
        this.dispose();
    }

    void aaw(ActionEvent actionEvent) {
        int n = JOptionPane.showInternalConfirmDialog(this, "Reset Bone Configuration for all Sets?", "Reset", 0);
        if (n == 0) {
            for (List list : SFWorldbuilderGlobals.bvxr.values()) {
                for (nee nee2 : list) {
                    nee2.boy(true);
                }
            }
            this.bwnw.revalidate();
            this.bwnw.repaint();
        }
    }

    void aax(ActionEvent actionEvent) {
        Map map2 = SFWorldbuilderGlobals.bvxr;
        this.bwnx = new String[map2.size()];
        this.bwnx = map2.keySet().toArray(this.bwnx);
        this.bwnz.ahp(this.bwnx);
        this.bwnz.revalidate();
    }

    private void thb() {
        hgz hgz2 = (hgz)this.bwdk.aac(4114);
        hgz2.ayc(this.akuz);
        hgz2.cwe(1);
        this.bwdk.aaa(hgz2);
    }

    private List ace(String[] stringArray) {
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < stringArray.length; ++i) {
            String string = stringArray[i];
            nee nee2 = new nee();
            nee2.bqi(string);
            nee2.boy(true);
            arrayList.add(nee2);
        }
        return arrayList;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public nvt thc() {
        return this.bwdk;
    }

    public String[] thd() {
        return this.bwnx;
    }

    public njh[] the() {
        njh[] njhArray = null;
        ArrayList arrayList = ner.rzj();
        int n = 0;
        njh njh2 = null;
        boolean bl = false;
        ArrayList arrayList2 = null;
        Iterator iterator = SFWorldbuilderGlobals.bvxr.keySet().iterator();
        while (iterator.hasNext()) {
            bl = false;
            String string = (String)iterator.next();
            List list = (List)SFWorldbuilderGlobals.bvxr.get(string);
            arrayList2 = ner.rzj();
            for (nee nee2 : list) {
                njh2 = new njh();
                njh2.bsv(string);
                if (nee2 == null || nee2.rzf()) continue;
                bl = true;
                nhv.aav(0, this.getClass().getName(), "buildExcludeList() : Adding Bone [" + String.valueOf(nee2) + "] to List for Set [" + njh2.sjp() + "]");
                arrayList2.add(nee2.rzg());
            }
            if (bl) {
                String[] stringArray = arrayList2.toArray(new String[arrayList2.size()]);
                assert (njh2 != null);
                njh2.aca(stringArray);
                arrayList.add(njh2);
            }
            arrayList2 = null;
            ++n;
        }
        if (!arrayList.isEmpty()) {
            njhArray = new njh[arrayList.size()];
            int n2 = arrayList.size();
            for (int i = 0; i < n2; ++i) {
                njhArray[i] = (njh)arrayList.get(i);
            }
        }
        return njhArray;
    }
}

