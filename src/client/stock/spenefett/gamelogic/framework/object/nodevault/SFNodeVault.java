// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.nodevault;

import java.util.List;
import spenefett.gamelogic.framework.object.nodevault.SFNodeVault$VaultState;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFNodeVault {
    private final pzw ccmp;
    private double ccmq = 0.0;
    private SFNodeVault$VaultState ccmr = SFNodeVault$VaultState.IDLE;
    private boolean ccms = false;
    private SFGUID ccmt;
    private SFGUID rax;
    private String gqh;
    private SFVector3 ccmu;
    private SFVector3 gqn;
    private List zoj = ner.rzj();
    private double ccmv = -1.0;
    private int ccmw = 0;
    private List ccmx = ner.rzj();
    private List ccmy = ner.rzj();
    private double ccmz = -1.0;
    private double ccna = -1.0;
    private double ccnb = 0.0;

    public SFNodeVault(pzw pzw2) {
        this.ccmp = pzw2;
    }

    public pzw upm() {
        return this.ccmp;
    }

    public double upn() {
        return this.ccmq;
    }

    public void akf(double d) {
        this.ccmq = d;
    }

    public SFNodeVault$VaultState upo() {
        return this.ccmr;
    }

    public void aaa(SFNodeVault$VaultState sFNodeVault$VaultState) {
        this.ccmr = sFNodeVault$VaultState;
    }

    public boolean upp() {
        return this.ccms;
    }

    public void btj(boolean bl) {
        this.ccms = bl;
    }

    public SFGUID upq() {
        return this.ccmt;
    }

    public void bor(SFGUID sFGUID) {
        this.ccmt = sFGUID;
    }

    public SFGUID hcz() {
        return this.rax;
    }

    public void bos(SFGUID sFGUID) {
        this.rax = sFGUID;
    }

    public SFVector3 upr() {
        return this.ccmu;
    }

    public void alp(SFVector3 sFVector3) {
        this.ccmu = sFVector3;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public List ups() {
        return this.zoj;
    }

    public void ahk(List list) {
        this.zoj = list;
    }

    public String upt() {
        return this.gqh;
    }

    public void aeu(String string) {
        this.gqh = string;
    }

    public double upu() {
        return this.ccmv;
    }

    public void akg(double d) {
        this.ccmv = d;
    }

    public int upv() {
        return this.ccmw;
    }

    public void efr(int n) {
        this.ccmw = n;
    }

    public List upw() {
        return this.ccmx;
    }

    public void ahl(List list) {
        this.ccmx = list != null ? list : ner.rzj();
    }

    public double upx() {
        return this.ccna;
    }

    public void akh(double d) {
        this.ccna = d;
    }

    public List upy() {
        return this.ccmy;
    }

    public void ahm(List list) {
        this.ccmy = list != null ? list : ner.rzj();
    }

    public double upz() {
        return this.ccmz;
    }

    public void aki(double d) {
        this.ccmz = d;
    }

    public double uqa() {
        return this.ccnb;
    }

    public void akj(double d) {
        this.ccnb = d;
    }

    public boolean uqb() {
        return (double)System.currentTimeMillis() < this.ccnb;
    }
}

