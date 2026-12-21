// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nq {
    public nq() {
        System.out.println("Creating Files..");
        egs egs2 = new egs();
        egs2.aCB();
        System.out.println("Done");
    }

    public static void main(String[] stringArray) {
        if (stringArray != null) {
            System.out.print("The Args are:  ");
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                System.out.print("Arg(" + i2 + ") =" + stringArray[i2] + ", ");
            }
            System.out.println("");
        }
        nq nq2 = new nq();
    }
}

