// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;

public class cet
implements IPersistable {
    public int ResourceType;
    public int gjm;
    public int oru;
    public int orv = -1;
    public float orw = 0.0f;
    public float orx = 0.0f;
    public int ory = -1;
    public float orz = 0.0f;
    public float osa = 0.0f;
    public float osb = 0.0f;
    public float osc = 0.0f;
    public boolean osd = false;
    public static final IPersistor ose = new ceu();

    public cet() {
        this(0, 0, 0);
    }

    public cet(int n, int n2, int n3) {
        this.ResourceType = n;
        this.gjm = n2;
        this.oru = n3;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public int ftb() {
        return this.oru;
    }

    public void bcv(int n) {
        this.oru = n;
    }

    public int ftc() {
        return this.orv;
    }

    public void bcw(int n) {
        this.orv = n;
    }

    public float ftd() {
        return this.orw;
    }

    public void aho(float f) {
        this.orw = f;
    }

    public float fte() {
        return this.orx;
    }

    public void ahp(float f) {
        this.orx = f;
    }

    public int ftf() {
        return this.ory;
    }

    public void bcx(int n) {
        this.ory = n;
    }

    public float ftg() {
        return this.orz;
    }

    public void ahq(float f) {
        this.orz = f;
    }

    public float fth() {
        return this.osa;
    }

    public void ahr(float f) {
        this.osa = f;
    }

    public float fti() {
        return this.osb;
    }

    public void ahs(float f) {
        this.osb = f;
    }

    public float ftj() {
        return this.osc;
    }

    public void aht(float f) {
        this.osc = f;
    }

    public boolean ftk() {
        return this.osd;
    }

    public void alq(boolean bl) {
        this.osd = bl;
    }

    public cet utr() {
        cet cet2 = new cet(this.ResourceType, this.gjm, this.oru);
        cet2.orv = this.orv;
        cet2.orw = this.orw;
        cet2.orx = this.orx;
        cet2.ory = this.ory;
        cet2.orz = this.orz;
        cet2.osa = this.osa;
        cet2.osb = this.osb;
        cet2.osc = this.osc;
        cet2.osd = this.osd;
        return cet2;
    }
}

