// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class ibi {
    private ObjectOutputStream iIF;
    private dkh Ua = dkh.aqz();

    public void e(guv guv2) {
        String string = null;
        if (guv2 == null) {
            return;
        }
        try {
            string = "ObjectSpace_" + guv2.getGUID().toOutString();
            this.iIF = new ObjectOutputStream(new FileOutputStream(string));
            this.iIF.writeObject(guv2);
            this.iIF.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void c(Object object, String string) {
        if (object == null || string == null) {
            return;
        }
        try {
            this.iIF = new ObjectOutputStream(new FileOutputStream(string));
            this.iIF.writeObject(object);
            this.iIF.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

