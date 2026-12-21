// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class exq {
    private ObjectInputStream fHa;

    public guv iz(String string) {
        if (string == null) {
            return null;
        }
        Object object = this.iA(string);
        if (object == null) {
            return null;
        }
        if (object instanceof guv) {
            return (guv)object;
        }
        return null;
    }

    public Object iA(String string) {
        if (string == null) {
            return null;
        }
        try {
            this.fHa = new ObjectInputStream(new FileInputStream(string));
            Object object = this.fHa.readObject();
            this.fHa.close();
            return object;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

