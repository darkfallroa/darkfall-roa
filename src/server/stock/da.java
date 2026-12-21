// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import javax.swing.JInternalFrame;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

public class da
extends uw {
    private String eM;
    private List eN;
    private int eO;
    final /* synthetic */ SFWorldbuilderPersistence eP;

    public String bE() {
        return this.eM;
    }

    public da(SFWorldbuilderPersistence sFWorldbuilderPersistence, JInternalFrame jInternalFrame) {
        this.eP = sFWorldbuilderPersistence;
        super(sFWorldbuilderPersistence, jInternalFrame);
        this.eM = null;
        this.eN = null;
        this.eO = 0;
        dbg dbg2 = (dbg)jInternalFrame;
        this.eM = dbg2.bE();
        this.eN = dbg2.anC().cfn();
        this.eO = dbg2.anC().cfo();
        boolean bl2 = false;
    }

    public static /* synthetic */ int a(da da2) {
        return da2.eO;
    }

    public static /* synthetic */ List b(da da2) {
        return da2.eN;
    }
}

