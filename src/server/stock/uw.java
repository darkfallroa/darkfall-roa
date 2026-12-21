// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import javax.swing.JInternalFrame;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

public class uw {
    private Point Tc = null;
    private Dimension Td = null;
    private String Te = null;
    final /* synthetic */ SFWorldbuilderPersistence eP;

    private uw(SFWorldbuilderPersistence sFWorldbuilderPersistence) {
        this.eP = sFWorldbuilderPersistence;
    }

    public uw(SFWorldbuilderPersistence sFWorldbuilderPersistence, JInternalFrame jInternalFrame) {
        this.eP = sFWorldbuilderPersistence;
        this.Tc = jInternalFrame.getLocation();
        this.Td = jInternalFrame.getSize();
        this.Te = jInternalFrame.getClass().getName();
    }

    public String getClassName() {
        return this.Te;
    }

    public void a(JInternalFrame jInternalFrame) {
        jInternalFrame.setLocation(this.Tc);
        jInternalFrame.setSize(this.Td);
    }
}

