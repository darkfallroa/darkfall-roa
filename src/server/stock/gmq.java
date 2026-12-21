// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.SortedMap;
import spenefett.util.SFGameTime;

public class gmq {
    private int hsX = -1;
    private SortedMap hsY = kvs.cgG();
    private boolean hsZ = false;
    int hta = 0;

    public void clear() {
        this.hsY.clear();
    }

    public void start() {
        this.hsZ = false;
        this.clear();
    }

    public void stop() {
        this.hsZ = true;
        this.hta = 25;
    }

    public void l(mq mq2) {
        assert (!this.hsY.containsKey(mq2.vS));
        this.hsY.put(mq2.vS, mq2);
    }

    public mq Q(SFGameTime sFGameTime) {
        if (this.hsZ && this.hta <= 0) {
            return null;
        }
        int n2 = sFGameTime.getCurrentPhysicsStep();
        assert (n2 >= this.hsX);
        if (n2 <= this.hsX) {
            return null;
        }
        if (this.hsY.containsKey(n2)) {
            this.hsY.headMap(n2).clear();
            this.hsX = n2;
            mq mq2 = new mq((mq)this.hsY.get(n2), n2, this.hsZ);
            if (this.hsZ) {
                --this.hta;
            }
            return mq2;
        }
        SortedMap sortedMap = this.hsY.headMap(n2);
        if (sortedMap.size() == 0) {
            return null;
        }
        this.hsX = sortedMap.lastKey();
        this.hsY.headMap(this.hsX).clear();
        mq mq3 = new mq((mq)this.hsY.get(this.hsX), n2, this.hsZ);
        if (this.hsZ) {
            --this.hta;
        }
        return mq3;
    }
}

