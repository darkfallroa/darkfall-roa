// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class amn
extends ayp {
    public static final int aIT = 1;
    public static final int aIU = 2;
    public static final int aIV = 3;
    private int Type;
    private String aIW;
    private String aIX;
    private boolean aIY = false;

    public boolean zN() {
        return this.aIY;
    }

    public void bk(boolean bl2) {
        this.aIY = bl2;
    }

    public amn() {
        this.ia = 2;
    }

    public String getDirectory() {
        return this.aIW;
    }

    public void setDirectory(String string) {
        this.aIW = string;
    }

    public String getPrefix() {
        return this.aIX;
    }

    public void setPrefix(String string) {
        this.aIX = string;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }
}

