// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class ada {
    private ObjectOutputStream aje;
    private nhv ajf = nhv.sgx();

    public void aaa(dxg dxg2) {
        String string = null;
        if (dxg2 == null) {
            return;
        }
        try {
            string = "ObjectSpace_" + dxg2.getGUID().toOutString();
            this.aje = new ObjectOutputStream(new FileOutputStream(string));
            this.aje.writeObject(dxg2);
            this.aje.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aaa(Object object, String string) {
        if (object == null || string == null) {
            return;
        }
        try {
            this.aje = new ObjectOutputStream(new FileOutputStream(string));
            this.aje.writeObject(object);
            this.aje.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

