// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.windowresponse.SFWindowResponse;

public class hjl
extends SFWindowResponse {
    public static final int img = 0;
    public static final int imh = 1;
    public static final int imi = 2;
    public static final int SFCURSORTYPE_APPSTARTING = 0;
    public static final int SFCURSORTYPE_ARROW = 1;
    public static final int SFCURSORTYPE_CROSS = 2;
    public static final int SFCURSORTYPE_HAND = 3;
    public static final int SFCURSORTYPE_HELP = 4;
    public static final int SFCURSORTYPE_IBEAM = 5;
    public static final int SFCURSORTYPE_NO = 6;
    public static final int SFCURSORTYPE_SIZEALL = 7;
    public static final int SFCURSORTYPE_SIZENESW = 8;
    public static final int SFCURSORTYPE_SIZENS = 9;
    public static final int SFCURSORTYPE_SIZENWSE = 10;
    public static final int SFCURSORTYPE_SIZEWE = 11;
    public static final int SFCURSORTYPE_UPARROW = 12;
    public static final int SFCURSORTYPE_WAIT = 13;
    private int hvt;
    private int imj;
    private int imk;
    private int dpR;
    private int dpS;
    private int iml;
    private int imm;
    private int imn;
    private int imo;
    private boolean imp;
    private int State;
    private String Title;
    private boolean dXS;
    private boolean dXR;
    int NC;

    public boolean aiZ() {
        return this.dXS;
    }

    public void eN(boolean bl2) {
        this.dXS = bl2;
    }

    public int getCursorType() {
        return this.NC;
    }

    public void setCursorType(int n2) {
        this.NC = n2;
    }

    public boolean ajb() {
        return this.dXR;
    }

    public void setCursorVisible(boolean bl2) {
        this.dXR = bl2;
    }

    public int Zf() {
        return this.imo;
    }

    public void zu(int n2) {
        this.imo = n2;
    }

    public int brf() {
        return this.iml;
    }

    public void zv(int n2) {
        this.iml = n2;
    }

    public int brg() {
        return this.imm;
    }

    public void zw(int n2) {
        this.imm = n2;
    }

    public int Ze() {
        return this.imn;
    }

    public void zx(int n2) {
        this.imn = n2;
    }

    public boolean brh() {
        return this.imp;
    }

    public void lj(boolean bl2) {
        this.imp = bl2;
    }

    public int getState() {
        return this.State;
    }

    public void setState(int n2) {
        this.State = n2;
    }

    public int bri() {
        return this.dpS;
    }

    public void zy(int n2) {
        this.dpS = n2;
    }

    public int brj() {
        return this.imj;
    }

    public void zz(int n2) {
        this.imj = n2;
    }

    public int brk() {
        return this.imk;
    }

    public void zA(int n2) {
        this.imk = n2;
    }

    public int brl() {
        return this.dpR;
    }

    public void zB(int n2) {
        this.dpR = n2;
    }

    public int bgU() {
        return this.hvt;
    }

    public String getTitle() {
        return this.Title;
    }

    public void setTitle(String string) {
        this.Title = string;
    }
}

