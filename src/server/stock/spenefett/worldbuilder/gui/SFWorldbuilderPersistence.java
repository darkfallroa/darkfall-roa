// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.io.StreamException;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Vector;
import javax.swing.JComponent;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import org.w3c.dom.Document;
import spenefett.util.SFVector3;

@XStreamAlias(value="WorldbuilderPersistence")
public class SFWorldbuilderPersistence {
    private Point PositionRenderWindow;
    private Point PositionMainWindow;
    private Dimension MainWindowSize;
    private Dimension RenderWindowSize;
    private SFVector3 CameraPos;
    private Vector PersWindows = new Vector();
    private static final String Filename = "wbconf1_original.xml";

    public static synchronized void save(frh frh2) {
        String string = System.getProperty("user.home");
        SFWorldbuilderPersistence sFWorldbuilderPersistence = new SFWorldbuilderPersistence();
        sFWorldbuilderPersistence.PositionMainWindow = act.ahi;
        sFWorldbuilderPersistence.PositionRenderWindow = act.PositionRenderWindow;
        sFWorldbuilderPersistence.RenderWindowSize = new Dimension(hip.idk, hip.idl);
        sFWorldbuilderPersistence.MainWindowSize = act.MainWindowSize;
        sFWorldbuilderPersistence.CameraPos = act.agL;
        sFWorldbuilderPersistence.recordChildWindowsForDesktop(frh2);
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFWorldbuilderPersistence.class);
        String string2 = xStream.toXML(sFWorldbuilderPersistence);
        Document document = jqv.pM(string2);
        gbw.b(document, new jtz(string + File.separator + Filename));
    }

    public static synchronized void load(frh frh2) {
        String string = System.getProperty("user.home");
        jtz jtz2 = new jtz(string + File.separator + Filename);
        if (!jtz2.exists()) {
            return;
        }
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFWorldbuilderPersistence.class);
        String string2 = "";
        try {
            string2 = kqo.qH(string + File.separator + Filename);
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
        act.ahi = sFWorldbuilderPersistence.PositionMainWindow;
        act.PositionRenderWindow = sFWorldbuilderPersistence.PositionRenderWindow;
        act.MainWindowSize = sFWorldbuilderPersistence.MainWindowSize;
        act.agL = sFWorldbuilderPersistence.CameraPos;
        hip.idk = (int)sFWorldbuilderPersistence.RenderWindowSize.getWidth();
        hip.idl = (int)sFWorldbuilderPersistence.RenderWindowSize.getHeight();
        if (act.afX != null) {
            act.afX.oa();
        }
        if (frh2 != null) {
            sFWorldbuilderPersistence.restoreChildWindowsForDesktop(frh2);
        }
    }

    private uw createPersWindow(JInternalFrame jInternalFrame, frh frh2) {
        bqa bqa2;
        if (jInternalFrame instanceof dbg) {
            return new da(this, jInternalFrame);
        }
        if (jInternalFrame instanceof zv || jInternalFrame instanceof jcx || jInternalFrame instanceof fws || jInternalFrame instanceof awf || jInternalFrame instanceof lsg) {
            return new uw(this, jInternalFrame);
        }
        if (jInternalFrame instanceof bqa && (bqa2 = (bqa)jInternalFrame) == frh2.aTn()) {
            return new uw(this, jInternalFrame);
        }
        return null;
    }

    public void recordChildWindowsForDesktop(frh frh2) {
        JDesktopPane jDesktopPane = frh2.aVC();
        this.PersWindows.clear();
        for (int i2 = 0; i2 < jDesktopPane.getComponentCount(); ++i2) {
            uw uw2;
            Component component = jDesktopPane.getComponent(i2);
            if (!(component instanceof JInternalFrame) || (uw2 = this.createPersWindow((JInternalFrame)component, frh2)) == null) continue;
            this.PersWindows.add(uw2);
        }
    }

    public void restoreChildWindowsForDesktop(frh frh2) {
        JInternalFrame jInternalFrame;
        Object object;
        if (this.PersWindows == null) {
            return;
        }
        int n2 = 0;
        while (n2 < frh2.aVC().getComponentCount()) {
            object = frh2.aVC().getComponent(n2);
            if (object instanceof dbg) {
                jInternalFrame = (JInternalFrame)object;
                frh2.aVC().remove(n2);
                jInternalFrame.dispose();
                continue;
            }
            ++n2;
        }
        for (n2 = 0; n2 < this.PersWindows.size(); ++n2) {
            Component component;
            object = (uw)this.PersWindows.get(n2);
            jInternalFrame = null;
            if (object instanceof da) {
                da da2 = (da)object;
                component = new dbg(frh2.aVC(), da2.bE(), da.a(da2));
                ((dbg)component).a(frh2);
                frh2.aVC().add(component);
                ((JComponent)component).setVisible(true);
                jInternalFrame = component;
                if (da.b(da2) != null) {
                    ((dbg)component).anC().bg(da.b(da2));
                }
                ((dbg)component).anC().Bm();
            } else if (((uw)object).getClassName().contains("SFObjectFindDialog")) {
                jInternalFrame = frh2.aVE();
            } else if (((uw)object).getClassName().contains("SFResourceBrowserDialog")) {
                jInternalFrame = frh2.aVG();
            } else if (((uw)object).getClassName().contains("SFObjectSpaceDialog")) {
                jInternalFrame = frh2.aTn();
            } else {
                for (int i2 = 0; i2 < frh2.aVC().getComponentCount(); ++i2) {
                    component = frh2.aVC().getComponent(i2);
                    if (!component.getClass().getName().equals(((uw)object).getClassName()) || !(component instanceof JInternalFrame)) continue;
                    jInternalFrame = (JInternalFrame)component;
                    break;
                }
            }
            if (jInternalFrame == null) continue;
            ((uw)object).a(jInternalFrame);
        }
    }
}

