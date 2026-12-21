// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public class avb
extends AbstractCollection {
    private final Collection bjU;
    private final avu bjV;

    public avb(Collection collection, avu avu2) {
        this.bjU = collection;
        this.bjV = avu2;
    }

    @Override
    public Iterator iterator() {
        return new emg(this);
    }

    @Override
    public int size() {
        int n2 = 0;
        for (Object e2 : this.bjU) {
            if (!this.bjV.z(e2)) continue;
            ++n2;
        }
        return n2;
    }

    static /* synthetic */ Collection a(avb avb2) {
        return avb2.bjU;
    }

    static /* synthetic */ avu b(avb avb2) {
        return avb2.bjV;
    }
}

