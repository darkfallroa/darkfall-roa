// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import java.io.Serializable;
import javax.swing.JInternalFrame;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

public class nwa
implements Serializable {
    private Point bwbi = null;
    private Dimension bwbj = null;
    private String aaob = null;
    final /* synthetic */ SFWorldbuilderPersistence bwbk;

    private nwa(SFWorldbuilderPersistence sFWorldbuilderPersistence) {
        this.bwbk = sFWorldbuilderPersistence;
    }

    public nwa(SFWorldbuilderPersistence sFWorldbuilderPersistence, JInternalFrame jInternalFrame) {
        this.bwbk = sFWorldbuilderPersistence;
        this.bwbi = jInternalFrame.getLocation();
        this.bwbj = jInternalFrame.getSize();
        this.aaob = jInternalFrame.getClass().getName();
    }

    public String acj() {
        return this.aaob;
    }

    public void aab(JInternalFrame jInternalFrame) {
        jInternalFrame.setLocation(this.bwbi);
        jInternalFrame.setSize(this.bwbj);
    }
}

