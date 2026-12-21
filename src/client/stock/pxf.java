// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class pxf {
    public pxf() {
        System.out.println("Creating Files..");
        pxh pxh2 = new pxh();
        pxh2.ugl();
        System.out.println("Done");
    }

    public static void main(String[] stringArray) {
        if (stringArray != null) {
            System.out.print("The Args are:  ");
            for (int i = 0; i < stringArray.length; ++i) {
                System.out.print("Arg(" + i + ") =" + stringArray[i] + ", ");
            }
            System.out.println("");
        }
        pxf pxf2 = new pxf();
    }
}

