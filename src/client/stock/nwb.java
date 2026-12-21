// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import javax.swing.JInternalFrame;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

public class nwb
extends nwa {
    private String bntg;
    public List bwbl;
    public int bwbm;
    final /* synthetic */ SFWorldbuilderPersistence bwbn;

    public String rsq() {
        return this.bntg;
    }

    public nwb(SFWorldbuilderPersistence sFWorldbuilderPersistence, JInternalFrame jInternalFrame) {
        this.bwbn = sFWorldbuilderPersistence;
        super(sFWorldbuilderPersistence, jInternalFrame);
        this.bntg = null;
        this.bwbl = null;
        this.bwbm = 0;
        ooe ooe2 = (ooe)jInternalFrame;
        this.bntg = ooe2.rsq();
        this.bwbl = ooe2.too().tet();
        this.bwbm = ooe2.too().teu();
        boolean bl = false;
    }
}

