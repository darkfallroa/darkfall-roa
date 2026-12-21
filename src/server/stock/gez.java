// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gez
extends fhc
implements hbm {
    private int bu = -1;
    private SFGUID[] hhl = null;
    private String[] hhm = null;
    private boolean[] hhn = null;
    private boolean[] hho = null;
    private int YW = -1;
    private int YX = -1;

    gez() {
        super(12833);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID[] bcA() {
        return this.hhl;
    }

    public void j(SFGUID[] sFGUIDArray) {
        this.hhl = sFGUIDArray;
    }

    public String[] bcB() {
        return this.hhm;
    }

    public void q(String[] stringArray) {
        this.hhm = stringArray;
    }

    public boolean[] bcC() {
        return this.hhn;
    }

    public void g(boolean[] blArray) {
        this.hhn = blArray;
    }

    public int bcD() {
        return this.YW;
    }

    public void vM(int n2) {
        this.YW = n2;
    }

    public int bcE() {
        return this.YX;
    }

    public void vN(int n2) {
        this.YX = n2;
    }

    public boolean[] bcF() {
        return this.hho;
    }

    public void h(boolean[] blArray) {
        this.hho = blArray;
    }
}

