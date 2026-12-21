// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcl
extends dca {
    public int til;
    public int tim;
    public dcq tmf = new dcq();
    public dcq tmg = new dcq();
    public dcq tmh = new dcq();
    public dcq tmi = new dcq();

    @Override
    public Object clone() {
        dcl dcl2 = (dcl)super.clone();
        dcl2.tmf = (dcq)this.tmf.clone();
        dcl2.tmg = (dcq)this.tmg.clone();
        dcl2.tmh = (dcq)this.tmh.clone();
        dcl2.tmi = (dcq)this.tmi.clone();
        return dcl2;
    }

    public void aab(mfo mfo2) {
        this.til = 0;
        this.til += mfo2.bjtx;
        this.til += mfo2.bjub;
        this.til += mfo2.bjuf;
        this.til += mfo2.bjuj;
        this.til += mfo2.bjtz;
        this.til += mfo2.bjud;
        this.til += mfo2.bjuh;
        this.til += mfo2.bjul;
        this.tim = 0;
        this.tim += mfo2.bjty;
        this.tim += mfo2.bjuc;
        this.tim += mfo2.bjug;
        this.tim += mfo2.bjuk;
        this.tim += mfo2.bjua;
        this.tim += mfo2.bjue;
        this.tim += mfo2.bjui;
        this.tim += mfo2.bjum;
        this.tmf.bpc(mfo2.bjty);
        this.tmf.bpe(mfo2.bjua);
        this.tmf.bpb(mfo2.bjtx);
        this.tmf.bpd(mfo2.bjtz);
        this.tmg.bpc(mfo2.bjuc);
        this.tmg.bpe(mfo2.bjue);
        this.tmg.bpb(mfo2.bjub);
        this.tmg.bpd(mfo2.bjud);
        this.tmh.bpc(mfo2.bjug);
        this.tmh.bpe(mfo2.bjui);
        this.tmh.bpb(mfo2.bjuf);
        this.tmh.bpd(mfo2.bjuh);
        this.tmi.bpc(mfo2.bjuk);
        this.tmi.bpe(mfo2.bjum);
        this.tmi.bpb(mfo2.bjuj);
        this.tmi.bpd(mfo2.bjul);
    }
}

