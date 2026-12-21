// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ewo {
    public static String[] fFX;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aJR() {
        jtz jtz2 = new jtz(hip.igT + "xml-files/worldbuilder/no_collission_textures.txt");
        ArrayList arrayList = kvs.cgy();
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(jtz2));
            String string = null;
            while ((string = bufferedReader.readLine()) != null) {
                if (string.equals("")) continue;
                arrayList.add(string);
            }
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        finally {
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        if (arrayList.isEmpty()) {
            fFX = new String[]{""};
            return;
        }
        fFX = arrayList.toArray(new String[arrayList.size()]);
    }
}

