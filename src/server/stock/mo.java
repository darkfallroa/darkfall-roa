// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class mo
extends hxy {
    private Set vb;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFChatFilterPropertyString[Name=");
        stringBuilder.append((Object)this.iFz.fY);
        stringBuilder.append(", Values=");
        if (this.vb == null) {
            stringBuilder.append("null");
        } else {
            boolean bl2 = true;
            stringBuilder.append("[");
            for (String string : this.vb) {
                if (!bl2) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(string);
                bl2 = false;
            }
            stringBuilder.append("]");
        }
        stringBuilder.append(", ReadOnly=");
        stringBuilder.append(this.iFz.ga);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public mo(dq dq2, Collection collection) {
        super(dq2);
        assert (dq2.fZ == SFChatFilterPropertyType.StringSet);
        if (collection == null) {
            this.vb = null;
        } else {
            this.vb = kvs.cgK();
            this.vb.addAll(collection);
        }
    }

    public mo(dq dq2, String string) {
        super(dq2);
        assert (dq2.fZ == SFChatFilterPropertyType.StringSet);
        if (string == null) {
            this.vb = null;
        } else {
            this.vb = kvs.cgK();
            this.vb.add(string);
        }
    }

    public mo(dq dq2) {
        super(dq2);
        assert (dq2.fZ == SFChatFilterPropertyType.StringSet);
        this.vb = null;
    }

    @Override
    public boolean iA() {
        return this.vb != null;
    }

    public boolean contains(String string) {
        return this.vb != null && this.vb.contains(string);
    }

    public Set iB() {
        if (this.vb == null) {
            return null;
        }
        TreeSet treeSet = kvs.cgK();
        treeSet.addAll(this.vb);
        return treeSet;
    }

    public void af(String string) {
        if (this.vb == null) {
            this.vb = kvs.cgK();
        }
        this.vb.add(string);
    }

    public void ag(String string) {
        if (this.vb == null) {
            return;
        }
        this.vb.remove(string);
    }

    public void clear() {
        this.vb.clear();
    }

    public void remove() {
        this.vb = null;
    }

    @Override
    public void set(Object object) {
        assert (object instanceof String);
        this.clear();
        this.af((String)object);
    }

    @Override
    public Object get() {
        return this.iB();
    }
}

