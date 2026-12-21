// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.PrintWriter;

public class pxk {
    nhv ajf = nhv.sgx();

    public lqo[] aaa(lqo lqo2, FilenameFilter filenameFilter) {
        lqo[] lqoArray = lqo2.aaa(filenameFilter);
        nhv.aav(0, this.getClass().getName(), "NrOfMathing Files: " + lqoArray.length);
        for (int i = 0; i < lqoArray.length; ++i) {
            if (lqoArray[i].isDirectory()) continue;
            nhv.aav(0, this.getClass().getName(), "FileName = " + lqoArray[i].getName());
        }
        return lqoArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void aab(lqo lqo2, String string) {
        nhv.aav(0, this.getClass().getName(), "The NewFile to be saved: " + String.valueOf(lqo2));
        try (PrintWriter printWriter = null;){
            printWriter = new PrintWriter(new FileWriter(lqo2));
            printWriter.write(string);
        }
    }
}

