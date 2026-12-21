// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.util.SFGameTime;

public class lu
extends awl {
    private int so = 0;

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        TreeMap treeMap;
        if (this.so == 0) {
            this.so = sFGameTime.TickCount + 500;
            treeMap = kvs.cgJ();
            treeMap.put("StartTick", "" + sFGameTime.TickCount);
            treeMap.put("EndOfLifeTick", "" + this.so);
            this.c(treeMap);
        }
        if (this.so == sFGameTime.TickCount + 250) {
            treeMap = kvs.cgJ();
            treeMap.put("CurrentTick", "" + sFGameTime.TickCount);
            treeMap.put("EndOfLifeTick", "" + this.so);
            this.c(treeMap);
        }
        if (this.so == sFGameTime.TickCount) {
            treeMap = kvs.cgJ();
            treeMap.put("EndOfLifeTick", "" + this.so);
            this.c(treeMap);
            this.FS();
        }
    }
}

