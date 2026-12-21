// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileFilter;
import java.util.ArrayList;

public class hvm {
    private boolean iBY = false;
    private String iBZ = "bkp-texture";

    public static void main(String[] stringArray) {
        String string = "";
        hvm hvm2 = new hvm();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].equals("-path")) {
                if (stringArray.length >= i2 && !stringArray[i2 + 1].equals("")) {
                    string = stringArray[i2 + 1];
                    System.out.println("Path [" + string + "] set.");
                    continue;
                }
                System.out.println("Usage: SFDataConsistancyChecker -path <Path to data>");
                System.exit(0);
                continue;
            }
            if (!stringArray[i2].equals("-delete")) continue;
            hvm2.lC(true);
        }
        if (string != null && new jtz(string).exists()) {
            hvm2.mM(string);
            System.exit(0);
        } else {
            System.out.println("Invalid Path [" + string + "]!\nUsage: SFDataConsistancyChecker -path <Path to data>");
            System.exit(-1);
        }
    }

    private void mM(String string) {
        String string2 = string + "texture/";
        String string3 = string + "texture/dds/";
        ArrayList arrayList = kvs.cgy();
        kqo.a(new jtz(string2), null, arrayList, false);
        ArrayList arrayList2 = kvs.cgy();
        kqo.a(new jtz(string3), (FileFilter)new fyp("dds"), arrayList2, false);
        ArrayList arrayList3 = kvs.cgy();
        ArrayList arrayList4 = kvs.cgy();
        dkh.c(0, this.getClass().getName(), "synchronizeTextures() : Number of bmp textures = " + arrayList.size());
        String string4 = null;
        String string5 = null;
        for (jtz jtz2 : arrayList) {
            string4 = jtz2.getName();
            string4 = this.mN(string4);
            boolean bl2 = false;
            for (jtz jtz3 : arrayList2) {
                string5 = jtz3.getName();
                if (!string4.equals(string5 = this.mN(string5))) continue;
                arrayList3.add(jtz2);
                bl2 = true;
            }
            if (!bl2) {
                arrayList4.add(jtz2);
            }
            bl2 = false;
        }
        for (jtz jtz2 : arrayList3) {
            jtz jtz4;
            boolean bl3 = jtz2.renameTo(jtz4 = new jtz(jtz2.getParent() + "/" + this.iBZ + "/" + jtz2.getName()));
            if (!bl3) {
                dkh.c(5, this.getClass().getName(), "synchronizeTextures() : Error Renaming SFFile [" + jtz2 + "] to [" + jtz4 + "]");
            }
            dkh.c(0, "", "SFFile [" + jtz2 + "] marked for Deleting!");
        }
        dkh.c(0, this.getClass().getName(), "synchronizeTextures() : Files Marked for Deletion = " + arrayList3.size() + ", Files missing DDS = " + arrayList4.size());
        System.out.println("### MISSING DDS -BEGIN- ###");
        for (jtz jtz2 : arrayList4) {
            System.out.println(jtz2.getName());
        }
        System.out.println("### MISSING DDS -END- ###");
        dkh.c(0, this.getClass().getName(), "synchronizeTextures() : DeleteList Size = " + arrayList3.size());
    }

    private String mN(String string) {
        String string2 = string;
        int n2 = string2.lastIndexOf("/");
        if (n2 != -1) {
            string2 = string2.substring(n2);
        }
        if ((n2 = string2.lastIndexOf(".")) != -1) {
            string2 = string2.substring(0, n2);
        }
        return string2;
    }

    public boolean byi() {
        return this.iBY;
    }

    public void lC(boolean bl2) {
        this.iBY = bl2;
    }
}

