// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileFilter;
import java.util.ArrayList;

public class pxe {
    private boolean cbsr = false;
    private String cbss = "bkp-texture";

    public static void main(String[] stringArray) {
        String string = "";
        pxe pxe2 = new pxe();
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].equals("-path")) {
                if (stringArray.length >= i && !stringArray[i + 1].equals("")) {
                    string = stringArray[i + 1];
                    System.out.println("Path [" + string + "] set.");
                    continue;
                }
                System.out.println("Usage: SFDataConsistancyChecker -path <Path to data>");
                System.exit(0);
                continue;
            }
            if (!stringArray[i].equals("-delete")) continue;
            pxe2.bsk(true);
        }
        if (string != null && new lqo(string).exists()) {
            pxe2.bym(string);
            System.exit(0);
        } else {
            System.out.println("Invalid Path [" + string + "]!\nUsage: SFDataConsistancyChecker -path <Path to data>");
            System.exit(-1);
        }
    }

    private void bym(String string) {
        String string2 = string + "texture/";
        String string3 = string + "texture/dds/";
        ArrayList arrayList = ner.rzj();
        lqq.aaa(new lqo(string2), null, arrayList, false);
        ArrayList arrayList2 = ner.rzj();
        lqq.aaa(new lqo(string3), (FileFilter)new lrb("dds"), arrayList2, false);
        ArrayList arrayList3 = ner.rzj();
        ArrayList arrayList4 = ner.rzj();
        nhv.aav(0, this.getClass().getName(), "synchronizeTextures() : Number of bmp textures = " + arrayList.size());
        String string4 = null;
        String string5 = null;
        for (lqo lqo2 : arrayList) {
            string4 = lqo2.getName();
            string4 = this.byn(string4);
            boolean bl = false;
            for (lqo lqo3 : arrayList2) {
                string5 = lqo3.getName();
                if (!string4.equals(string5 = this.byn(string5))) continue;
                arrayList3.add(lqo2);
                bl = true;
            }
            if (!bl) {
                arrayList4.add(lqo2);
            }
            bl = false;
        }
        for (lqo lqo2 : arrayList3) {
            lqo lqo4;
            boolean bl = lqo2.renameTo(lqo4 = new lqo(lqo2.getParent() + "/" + this.cbss + "/" + lqo2.getName()));
            if (!bl) {
                nhv.aav(5, this.getClass().getName(), "synchronizeTextures() : Error Renaming SFFile [" + String.valueOf(lqo2) + "] to [" + String.valueOf(lqo4) + "]");
            }
            nhv.aav(0, "", "SFFile [" + String.valueOf(lqo2) + "] marked for Deleting!");
        }
        nhv.aav(0, this.getClass().getName(), "synchronizeTextures() : Files Marked for Deletion = " + arrayList3.size() + ", Files missing DDS = " + arrayList4.size());
        System.out.println("### MISSING DDS -BEGIN- ###");
        for (lqo lqo2 : arrayList4) {
            System.out.println(lqo2.getName());
        }
        System.out.println("### MISSING DDS -END- ###");
        nhv.aav(0, this.getClass().getName(), "synchronizeTextures() : DeleteList Size = " + arrayList3.size());
    }

    private String byn(String string) {
        String string2 = string;
        int n = string2.lastIndexOf("/");
        if (n != -1) {
            string2 = string2.substring(n);
        }
        if ((n = string2.lastIndexOf(".")) != -1) {
            string2 = string2.substring(0, n);
        }
        return string2;
    }

    public boolean ugf() {
        return this.cbsr;
    }

    public void bsk(boolean bl) {
        this.cbsr = bl;
    }
}

