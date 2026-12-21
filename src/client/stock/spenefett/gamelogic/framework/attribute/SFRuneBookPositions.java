// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.attribute;

import spenefett.gamelogic.framework.attribute.SFRuneBookPositions$RuneBookMessage;
import spenefett.util.SFVector3;

public class SFRuneBookPositions
extends afm {
    private agh[] cze;
    private int czf = 6;

    public SFRuneBookPositions() {
        super(8);
    }

    public SFRuneBookPositions(int n) {
        super(8);
        this.czf = n;
        this.cze = new agh[n];
        for (int i = 0; i < this.czf; ++i) {
            this.cze[i] = new agh();
        }
    }

    @Override
    public String ang() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.cze.length; ++i) {
            stringBuilder.append(this.cze[i].toString());
            if (i >= this.cze.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    @Override
    public boolean acd(String string) {
        String string2 = string;
        String[] stringArray = string.split(" ");
        this.cze = new agh[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            String string3;
            int n;
            this.cze[i] = new agh();
            string = stringArray[i];
            int n2 = string.length() - string.replace(":", "").length();
            if (n2 >= 2) {
                n = string.indexOf(":");
                int n3 = string.indexOf(":", n + 1);
                if (n < 0) {
                    nhv.aav(5, "SFRuneBookPositions", "setDataAsString() Data '" + string2 + "' missing first colon");
                    return false;
                }
                string3 = string.substring(0, n).replace("_", " ");
                String string4 = string.substring(n + 1, n3).replace("_", " ");
                String string5 = string.substring(n3 + 1);
                this.cze[i].amo = string3;
                this.cze[i].czc = string4;
                this.cze[i].czd = SFVector3.fromString(string5);
                continue;
            }
            n = string.indexOf(":");
            if (n < 0) {
                nhv.aav(5, "SFRuneBookPositions", "setDataAsString() Data '" + string2 + "' missing first colon");
                return false;
            }
            String string6 = string.substring(0, n).replace("_", " ");
            string3 = string.substring(n + 1);
            this.cze[i].amo = string6;
            this.cze[i].czd = SFVector3.fromString(string3);
        }
        return true;
    }

    @Override
    public afm anj() {
        SFRuneBookPositions sFRuneBookPositions = new SFRuneBookPositions(this.czf);
        this.aaa(sFRuneBookPositions);
        return sFRuneBookPositions;
    }

    @Override
    public void aaa(afm afm2) {
        super.aaa(afm2);
        SFRuneBookPositions sFRuneBookPositions = (SFRuneBookPositions)afm2;
        if (this.cze != null) {
            agh[] aghArray = new agh[this.cze.length];
            for (int i = 0; i < this.cze.length; ++i) {
                aghArray[i] = this.cze[i] != null ? this.cze[i].apy() : new agh();
            }
            sFRuneBookPositions.aaa(aghArray);
        } else {
            sFRuneBookPositions.aaa((agh[])null);
        }
    }

    @Override
    public afm ank() {
        return this.anj();
    }

    @Override
    public Object anl() {
        return this.cze;
    }

    @Override
    public void aae(Object object) {
        if (object == null) {
            this.aaa((agh[])null);
        } else if (object instanceof agh[]) {
            this.aaa((agh[])object);
        } else {
            nhv.aav(5, "SFStringAttribute", "setValue() Value is not a String, it is: " + object.getClass().getName());
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRuneBookPositions");
        stringBuilder.append(" maxPositions= ");
        stringBuilder.append(this.czf);
        stringBuilder.append(" filled positions= ");
        stringBuilder.append(this.apz());
        stringBuilder.append(" ");
        for (agh agh2 : this.cze) {
            stringBuilder.append(" Name=");
            stringBuilder.append(agh2.amo);
            stringBuilder.append(" Label=");
            stringBuilder.append(agh2.czc);
            stringBuilder.append(" Location");
            stringBuilder.append(agh2.czd);
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public int apz() {
        int n = 0;
        for (int i = 0; i < this.cze.length; ++i) {
            if (this.cze[i].czd == null || this.cze[i].czd.equals(SFVector3.ZERO)) continue;
            ++n;
        }
        return n;
    }

    public SFRuneBookPositions$RuneBookMessage aaa(SFVector3 sFVector3, String string) {
        int n = -1;
        for (int i = 0; i < this.czf; ++i) {
            if (sFVector3.equals(this.cze[i].czd)) {
                return SFRuneBookPositions$RuneBookMessage.locationAlreadyMarked;
            }
            if (n >= 0 || this.cze[i].czd != null && !this.cze[i].czd.equals(SFVector3.ZERO)) continue;
            n = i;
        }
        if (n < 0) {
            return SFRuneBookPositions$RuneBookMessage.bookIsFull;
        }
        this.cze[n].amo = string;
        this.cze[n].czc = string;
        this.cze[n].czd = sFVector3;
        if (this.cap != null) {
            this.cap.aae(this);
        }
        return SFRuneBookPositions$RuneBookMessage.success;
    }

    public SFRuneBookPositions$RuneBookMessage aez(int n) {
        if (n < 0 || n > this.cze.length) {
            nhv.aav(5, "SFRuneBookPositions", "deletePosition() index is out of bounds.");
            return SFRuneBookPositions$RuneBookMessage.outOfIndex;
        }
        this.cze[n].amo = "";
        this.cze[n].czc = "";
        this.cze[n].czd = null;
        if (this.cap != null) {
            this.cap.aae(this);
        }
        return SFRuneBookPositions$RuneBookMessage.success;
    }

    public void aaa(agh[] aghArray) {
        this.cze = aghArray;
        if (this.cap != null) {
            this.cap.aae(this);
        }
    }

    public agh[] aqa() {
        return this.cze;
    }
}

