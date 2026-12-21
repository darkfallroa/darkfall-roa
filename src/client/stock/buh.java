// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.util.SFGameTime;

public class buh
extends bte {
    private int ncl = 0;

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        TreeMap treeMap;
        if (this.ncl == 0) {
            this.ncl = sFGameTime.TickCount + 500;
            treeMap = ner.rzt();
            treeMap.put("StartTick", "" + sFGameTime.TickCount);
            treeMap.put("EndOfLifeTick", "" + this.ncl);
            this.aal(treeMap);
        }
        if (this.ncl == sFGameTime.TickCount + 250) {
            treeMap = ner.rzt();
            treeMap.put("CurrentTick", "" + sFGameTime.TickCount);
            treeMap.put("EndOfLifeTick", "" + this.ncl);
            this.aal(treeMap);
        }
        if (this.ncl == sFGameTime.TickCount) {
            treeMap = ner.rzt();
            treeMap.put("EndOfLifeTick", "" + this.ncl);
            this.aal(treeMap);
            this.ezk();
        }
    }
}

