// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui;

import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.io.StreamException;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.Vector;
import javax.swing.JComponent;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import org.w3c.dom.Document;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

@XStreamAlias(value="WorldbuilderPersistence")
public class SFWorldbuilderPersistence {
    private Point PositionRenderWindow;
    private Point PositionMainWindow;
    private Dimension MainWindowSize;
    private Dimension RenderWindowSize;
    private SFVector3 CameraPos;
    private Vector PersWindows = new Vector();
    private static final String Filename = "wbconf1_original.xml";

    public static synchronized void save(nvt nvt2) {
        String string = System.getProperty("user.home");
        SFWorldbuilderPersistence sFWorldbuilderPersistence = new SFWorldbuilderPersistence();
        sFWorldbuilderPersistence.PositionMainWindow = SFWorldbuilderGlobals.bvyb;
        sFWorldbuilderPersistence.PositionRenderWindow = SFWorldbuilderGlobals.PositionRenderWindow;
        sFWorldbuilderPersistence.RenderWindowSize = new Dimension(SFDarkfallConfig.bpja, SFDarkfallConfig.bpjb);
        sFWorldbuilderPersistence.MainWindowSize = SFWorldbuilderGlobals.MainWindowSize;
        sFWorldbuilderPersistence.CameraPos = SFWorldbuilderGlobals.bvxf;
        sFWorldbuilderPersistence.recordChildWindowsForDesktop(nvt2);
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFWorldbuilderPersistence.class});
        xStream.processAnnotations(SFWorldbuilderPersistence.class);
        String string2 = xStream.toXML(sFWorldbuilderPersistence);
        Document document = lrq.bfy(string2);
        lrr.aaa(document, new lqo(string + File.separator + Filename));
    }

    public static synchronized void load(nvt nvt2) {
        String string = System.getProperty("user.home");
        lqo lqo2 = new lqo(string + File.separator + Filename);
        if (!lqo2.exists()) {
            return;
        }
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFWorldbuilderPersistence.class});
        xStream.processAnnotations(SFWorldbuilderPersistence.class);
        String string2 = "";
        try {
            string2 = lqq.bez(string + File.separator + Filename);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        SFWorldbuilderPersistence sFWorldbuilderPersistence = null;
        try {
            sFWorldbuilderPersistence = (SFWorldbuilderPersistence)xStream.fromXML(string2);
        }
        catch (StreamException streamException) {
            streamException.printStackTrace();
            return;
        }
        SFWorldbuilderGlobals.bvyb = sFWorldbuilderPersistence.PositionMainWindow;
        SFWorldbuilderGlobals.PositionRenderWindow = sFWorldbuilderPersistence.PositionRenderWindow;
        SFWorldbuilderGlobals.MainWindowSize = sFWorldbuilderPersistence.MainWindowSize;
        SFWorldbuilderGlobals.bvxf = sFWorldbuilderPersistence.CameraPos;
        SFDarkfallConfig.bpja = (int)sFWorldbuilderPersistence.RenderWindowSize.getWidth();
        SFDarkfallConfig.bpjb = (int)sFWorldbuilderPersistence.RenderWindowSize.getHeight();
        if (SFWorldbuilderGlobals.bvvr != null) {
            SFWorldbuilderGlobals.bvvr.aag();
        }
        if (nvt2 != null) {
            sFWorldbuilderPersistence.restoreChildWindowsForDesktop(nvt2);
        }
    }

    private nwa createPersWindow(JInternalFrame jInternalFrame, nvt nvt2) {
        prf prf2;
        if (jInternalFrame instanceof ooe) {
            return new nwb(this, jInternalFrame);
        }
        if (jInternalFrame instanceof pvh || jInternalFrame instanceof omo || jInternalFrame instanceof ojj || jInternalFrame instanceof oqq || jInternalFrame instanceof orx) {
            return new nwa(this, jInternalFrame);
        }
        if (jInternalFrame instanceof prf && (prf2 = (prf)jInternalFrame) == nvt2.szb()) {
            return new nwa(this, jInternalFrame);
        }
        return null;
    }

    public void recordChildWindowsForDesktop(nvt nvt2) {
        JDesktopPane jDesktopPane = nvt2.tdt();
        this.PersWindows.clear();
        for (int i = 0; i < jDesktopPane.getComponentCount(); ++i) {
            nwa nwa2;
            Component component = jDesktopPane.getComponent(i);
            if (!(component instanceof JInternalFrame) || (nwa2 = this.createPersWindow((JInternalFrame)component, nvt2)) == null) continue;
            this.PersWindows.add(nwa2);
        }
    }

    public void restoreChildWindowsForDesktop(nvt nvt2) {
        JInternalFrame jInternalFrame;
        Serializable serializable;
        if (this.PersWindows == null) {
            return;
        }
        int n = 0;
        while (n < nvt2.tdt().getComponentCount()) {
            serializable = nvt2.tdt().getComponent(n);
            if (serializable instanceof ooe) {
                jInternalFrame = (JInternalFrame)serializable;
                nvt2.tdt().remove(n);
                jInternalFrame.dispose();
                continue;
            }
            ++n;
        }
        for (n = 0; n < this.PersWindows.size(); ++n) {
            serializable = (nwa)this.PersWindows.get(n);
            jInternalFrame = null;
            if (serializable instanceof nwb) {
                nwb nwb2 = (nwb)serializable;
                var6_7 = new ooe(nvt2.tdt(), nwb2.rsq(), nwb2.bwbm);
                ((ooe)var6_7).aaa(nvt2);
                nvt2.tdt().add(var6_7);
                ((JComponent)var6_7).setVisible(true);
                jInternalFrame = var6_7;
                if (nwb2.bwbl != null) {
                    ((ooe)var6_7).too().afx(nwb2.bwbl);
                }
                ((ooe)var6_7).too().tew();
            } else if (((nwa)serializable).acj().contains("SFObjectFindDialog")) {
                jInternalFrame = nvt2.tdw();
            } else if (((nwa)serializable).acj().contains("SFResourceBrowserDialog")) {
                jInternalFrame = nvt2.tdy();
            } else if (((nwa)serializable).acj().contains("SFObjectSpaceDialog")) {
                jInternalFrame = nvt2.szb();
            } else {
                for (int i = 0; i < nvt2.tdt().getComponentCount(); ++i) {
                    var6_7 = nvt2.tdt().getComponent(i);
                    if (!var6_7.getClass().getName().equals(((nwa)serializable).acj()) || !(var6_7 instanceof JInternalFrame)) continue;
                    jInternalFrame = (JInternalFrame)var6_7;
                    break;
                }
            }
            if (jInternalFrame == null) continue;
            ((nwa)serializable).aab(jInternalFrame);
        }
    }
}

