// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class acx {
    private ObjectInputStream air;

    public dxg aak(String string) {
        if (string == null) {
            return null;
        }
        Object object = this.aal(string);
        if (object == null) {
            return null;
        }
        if (object instanceof dxg) {
            return (dxg)object;
        }
        return null;
    }

    public Object aal(String string) {
        if (string == null) {
            return null;
        }
        try {
            this.air = new ObjectInputStream(new FileInputStream(string));
            Object object = this.air.readObject();
            this.air.close();
            return object;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

