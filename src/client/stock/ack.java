// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;

public class ack
extends acf {
    String Filename;
    String NodeType;
    Map ahi;

    public ack(String string, String string2, Map map2, Throwable throwable) {
        super(null, throwable);
        this.Filename = string;
        this.NodeType = string2;
        this.ahi = map2;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Filename='" + this.Filename + "' NodeType='" + this.NodeType + "' Keyset={" + this.abl() + "}";
    }

    private String abl() {
        StringBuilder stringBuilder = new StringBuilder(8192);
        Iterator iterator = this.ahi.keySet().iterator();
        while (iterator.hasNext()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",");
            }
            Object k = iterator.next();
            Object v = this.ahi.get(k);
            stringBuilder.append(k);
            stringBuilder.append("=");
            stringBuilder.append(v);
        }
        return stringBuilder.toString();
    }
}

