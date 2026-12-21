// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class bli
extends blc {
    private Set kun;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFChatFilterPropertyString[Name=");
        stringBuilder.append((Object)this.kty.kuc);
        stringBuilder.append(", Values=");
        if (this.kun == null) {
            stringBuilder.append("null");
        } else {
            boolean bl = true;
            stringBuilder.append("[");
            for (String string : this.kun) {
                if (!bl) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(string);
                bl = false;
            }
            stringBuilder.append("]");
        }
        stringBuilder.append(", ReadOnly=");
        stringBuilder.append(this.kty.kue);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public bli(ble ble2, Collection collection) {
        super(ble2);
        assert (ble2.kud == SFChatFilterPropertyType.StringSet);
        if (collection == null) {
            this.kun = null;
        } else {
            this.kun = ner.rzu();
            this.kun.addAll(collection);
        }
    }

    public bli(ble ble2, String string) {
        super(ble2);
        assert (ble2.kud == SFChatFilterPropertyType.StringSet);
        if (string == null) {
            this.kun = null;
        } else {
            this.kun = ner.rzu();
            this.kun.add(string);
        }
    }

    public bli(ble ble2) {
        super(ble2);
        assert (ble2.kud == SFChatFilterPropertyType.StringSet);
        this.kun = null;
    }

    @Override
    public boolean dws() {
        return this.kun != null;
    }

    public boolean aje(String string) {
        return this.kun != null && this.kun.contains(string);
    }

    public Set dwv() {
        if (this.kun == null) {
            return null;
        }
        TreeSet treeSet = ner.rzu();
        treeSet.addAll(this.kun);
        return treeSet;
    }

    public void ajf(String string) {
        if (this.kun == null) {
            this.kun = ner.rzu();
        }
        this.kun.add(string);
    }

    public void ajg(String string) {
        if (this.kun == null) {
            return;
        }
        this.kun.remove(string);
    }

    public void clear() {
        this.kun.clear();
    }

    public void remove() {
        this.kun = null;
    }

    @Override
    public void set(Object object) {
        assert (object instanceof String);
        this.clear();
        this.ajf((String)object);
    }

    @Override
    public Object dwt() {
        return this.dwv();
    }
}

