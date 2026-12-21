// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintWriter;

public class vo {
    dkh Ua = dkh.aqz();

    public jtz[] a(jtz jtz2, FilenameFilter filenameFilter) {
        jtz[] jtzArray = jtz2.a(filenameFilter);
        dkh.c(0, this.getClass().getName(), "NrOfMathing Files: " + jtzArray.length);
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            if (jtzArray[i2].isDirectory()) continue;
            dkh.c(0, this.getClass().getName(), "FileName = " + jtzArray[i2].getName());
        }
        return jtzArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void c(jtz jtz2, String string) {
        dkh.c(0, this.getClass().getName(), "The NewFile to be saved: " + jtz2);
        PrintWriter printWriter = null;
        try {
            printWriter = new PrintWriter(new FileWriter(jtz2));
            printWriter.write(string);
        }
        catch (IOException iOException) {
            dkh.c(5, this.getClass().getName(), "Error saving to SFFile: " + jtz2.getName() + " , Exception: " + iOException);
        }
        finally {
            if (printWriter != null) {
                printWriter.close();
            }
        }
    }
}

