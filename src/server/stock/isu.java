// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;

class isu
extends gyr {
    private final Map jfJ = new HashMap();
    private final hvb QU;
    private hou[] Ingredients;
    static final /* synthetic */ boolean s;

    public isu() {
        this(new hvb());
    }

    private isu(hvb hvb2) {
        super(3, hvb2);
        this.QU = hvb2;
    }

    public final void a(hou[] houArray, int[] nArray) {
        if (!s && houArray.length != nArray.length) {
            throw new AssertionError();
        }
        this.Ingredients = houArray;
        this.jfJ.clear();
        for (int i2 = 0; i2 < houArray.length; ++i2) {
            this.jfJ.put(houArray[i2], new Integer(nArray[i2]));
        }
        this.QU.AX(this.Ingredients.length);
        this.pw.aKM();
    }

    public hou DJ(int n2) {
        return this.Ingredients[n2];
    }

    public boolean a(int n2, hou hou2) {
        int n3;
        if (!s && !kax.Gm(n2)) {
            throw new AssertionError();
        }
        int n4 = (Integer)this.jfJ.get(hou2);
        return n4 < (n3 = hou2.jW);
    }

    public String a(hou hou2, int n2) {
        String string;
        switch (n2) {
            case 0: {
                int n3 = hou2.ResourceType;
                aur aur2 = aur.gb(n3);
                string = aur2.aDl().h();
                break;
            }
            case 1: {
                string = Integer.toString(hou2.jW);
                break;
            }
            case 2: {
                string = ((Integer)this.jfJ.get(hou2)).toString();
                break;
            }
            default: {
                if (!s) {
                    throw new AssertionError();
                }
                string = "";
            }
        }
        return string;
    }

    static {
        s = !aut.class.desiredAssertionStatus();
    }
}

