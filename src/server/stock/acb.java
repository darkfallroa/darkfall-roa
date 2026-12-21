// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;

public class acb
extends iyg {
    String Filename;
    String NodeType;
    Map aey;

    public acb(String string, String string2, Map map2, Throwable throwable) {
        super(null, throwable);
        this.Filename = string;
        this.NodeType = string2;
        this.aey = map2;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Filename='" + this.Filename + "' NodeType='" + this.NodeType + "' Keyset={" + this.sa() + "}";
    }

    private String sa() {
        StringBuilder stringBuilder = new StringBuilder(8192);
        Iterator iterator = this.aey.keySet().iterator();
        while (iterator.hasNext()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",");
            }
            Object k2 = iterator.next();
            Object v2 = this.aey.get(k2);
            stringBuilder.append(k2);
            stringBuilder.append("=");
            stringBuilder.append(v2);
        }
        return stringBuilder.toString();
    }
}

