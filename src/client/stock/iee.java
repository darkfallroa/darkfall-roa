// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iee
extends kuh {
    private boolean apue = false;
    private SFGuiDarkfall pxr = null;
    private jms apug = null;
    private kvo[] apuz = null;
    private SFComponentText apup = null;
    private kyv apuq = null;
    private kvp[] apva = null;
    private kyv[] apvb = null;
    private kvp[][] apvc = null;

    public iee(SFGuiDarkfall sFGuiDarkfall, jms jms2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFGuiDarkfall.annr.anae.btxx.W, sFGuiDarkfall.annr.anae.btxx.H + 1), sFGuiDarkfall.anqp);
        this.pxr = sFGuiDarkfall;
        this.apug = jms2;
        this.apuz = new kvo[0];
        this.apup = new SFComponentText(this.pxr, null, this.pxr.annr.anbb.getLocation(), this.pxr.annr.anbb.getSize(), this.pxr.awxk, nfb.bque.fjh());
        this.apuq = new kyv(this.pxr, null, this.pxr.annr.anbc.getLocation(), this.pxr.annr.anbc.getSize(), this.pxr.awxl, "", new String[]{"The number of walls surrounding the challenged city", "Standing (Protecting)"}, sFGuiDarkfall.axbv);
        this.apva = new kvp[0];
        this.apvb = new kyv[0];
        this.apvc = new kvp[0][0];
    }

    private void mxo() {
        for (kvo kuo2 : this.apuz) {
            if (!this.oxp().contains(kuo2)) continue;
            kuo2.ous();
        }
        this.apuz = new kvo[0];
        if (this.oxp().contains(this.apup)) {
            this.apup.ous();
        }
        if (this.oxp().contains(this.apuq)) {
            this.apuq.ous();
        }
        for (kvo kvo2 : this.apva) {
            if (!this.oxp().contains(kvo2)) continue;
            kvo2.ous();
        }
        this.apva = new kvp[0];
        kuo[] kuoArray = this.apvb;
        int n = kuoArray.length;
        for (int i = 0; i < n; ++i) {
            kuo kuo2 = kuoArray[i];
            if (!this.oxp().contains(kuo2)) continue;
            kuo2.ous();
        }
        this.apvb = new kyv[0];
        for (int i = 0; i < this.apvc.length; ++i) {
            for (n = 0; n < this.apvc[i].length; ++n) {
                if (this.apvc[i][n] == null || !this.oxp().contains(this.apvc[i][n])) continue;
                this.apvc[i][n].ous();
            }
        }
        this.apvc = new kvp[0][0];
    }

    /*
     * WARNING - void declaration
     */
    private void mxp() {
        void var9_16;
        int n;
        String[] stringArray2;
        int n2;
        this.mxo();
        int n3 = 2 + this.apug.eln().length;
        this.apuz = new kvo[n3];
        this.apuz[0] = new kvo((kbr)this.pxr, null, new SFPoint(0, 1), this.pxr.annr.anae.btxx, this.pxr.annr.anae);
        int n4 = this.apuz.length - 1;
        int n5 = this.apuz[0].ovl().H + 1;
        int n6 = this.apug.eln().length;
        Objects.requireNonNull(this.pxr.annr);
        this.apuz[n4] = new kvo((kbr)this.pxr, null, new SFPoint(0, n5 + n6 * 20), this.pxr.annr.anag.btxx, this.pxr.annr.anag);
        for (int i = 1; i < this.apuz.length - 1; ++i) {
            int n7 = this.apuz[0].ovl().H + 1;
            Objects.requireNonNull(this.pxr.annr);
            SFPoint sFPoint = new SFPoint(0, n7 + (i - 1) * 20);
            int n8 = this.pxr.annr.anaf.btxx.W;
            Objects.requireNonNull(this.pxr.annr);
            this.apuz[i] = new kvo((kbr)this.pxr, null, sFPoint, new SFSize(n8, 20), this.pxr.annr.anaf);
        }
        LinkedList linkedList = ner.rzo();
        for (int i = 0; i < this.apug.eln().length; ++i) {
            linkedList.add(new nlc(this.apug.ogy()[i], this.apug.eln()[i], new int[]{this.apug.ogw()[i], this.apug.ogx()[i]}));
        }
        LinkedList linkedList2 = ner.rzo();
        Iterator iterator = linkedList.iterator();
        while (iterator.hasNext()) {
            nlc nlc2 = (nlc)iterator.next();
            if (((Boolean)nlc2.bszv).booleanValue()) continue;
            iterator.remove();
            linkedList2.add(nlc2);
        }
        linkedList.addAll(linkedList2);
        int n9 = linkedList2.size();
        linkedList2.clear();
        this.apvb = new kyv[linkedList.size()];
        this.apvc = new kvp[this.apvb.length][5];
        this.apva = new kvp[n9];
        int n10 = 0;
        for (n2 = 0; n2 < this.apvb.length; ++n2) {
            stringArray2 = (String[])linkedList.get(n2);
            int n11 = this.pxr.annr.anbo;
            Objects.requireNonNull(this.pxr.annr);
            int n12 = n11 + n2 * 20;
            this.apvb[n2] = new kyv(this.pxr, null, new SFPoint(this.pxr.annr.anbq, n12), this.pxr.annr.anbu, (Boolean)stringArray2.bszv != false ? this.pxr.awxy : this.pxr.awxz, (String)stringArray2.bszw, "The name of an attacker clan", this.pxr.axbv);
            for (n = 0; n < ((int[])stringArray2.bszx)[1]; ++n) {
                String[] stringArray;
                nkh nkh2;
                nkh nkh3 = n < ((int[])stringArray2.bszx)[0] ? (this.apug.ogp() ? this.pxr.annr.anak : this.pxr.annr.anal) : (nkh2 = this.pxr.annr.anaj);
                if (n < ((int[])stringArray2.bszx)[0]) {
                    String[] stringArray3 = new String[2];
                    stringArray3[0] = "A siege-stone that the attacker has placed in the challenge";
                    stringArray = stringArray3;
                    stringArray3[1] = "The attacker's siege-stones are " + (this.apug.ogp() ? "vulnerable" : "invulnerable") + " to attack!";
                } else {
                    String[] stringArray4 = new String[2];
                    stringArray4[0] = "A siege-stone that the attacker had placed in the challenge";
                    stringArray = stringArray4;
                    stringArray4[1] = "This siege-stone has been destroyed!";
                }
                String[] stringArray5 = stringArray;
                int n13 = this.pxr.annr.anbn;
                Objects.requireNonNull(this.pxr.annr);
                int n14 = n13 - 20 * (n + 1);
                kvp[] kvpArray = this.apvc[n2];
                SFPoint sFPoint = new SFPoint(n14, n12 - 2);
                Objects.requireNonNull(this.pxr.annr);
                Objects.requireNonNull(this.pxr.annr);
                kvpArray[n] = new kvp(this.pxr, null, sFPoint, new SFSize(20, 20), nkh2, stringArray5, this.pxr.axbv);
            }
            if (((Boolean)stringArray2.bszv).booleanValue()) continue;
            int n15 = n10++;
            int n16 = this.pxr.annr.anbp;
            Objects.requireNonNull(this.pxr.annr);
            this.apva[n15] = new kvp(this.pxr, null, new SFPoint(n16, n12 + 5), this.pxr.annr.amzx.btxx, this.pxr.annr.amzx, "This attacker has been removed from the challenge!", this.pxr.axbv);
        }
        n2 = this.apug.ogm() - this.apug.ogn();
        if (n2 < 0) {
            n2 = 0;
        }
        this.apuq.bdx(Integer.toString(n2));
        stringArray2 = new String[this.apug.ogk() == SFManagerForConquest$ChallengePhase.PhaseTwo ? 2 : 1];
        stringArray2[0] = "The number of walls protecting the challenged holding";
        if (this.apug.ogk() == SFManagerForConquest$ChallengePhase.PhaseTwo) {
            stringArray2[1] = "The holding's bind-stone is " + (n2 > 0 ? "invulnerable" : "vulnerable") + " to attack!";
        }
        this.apuq.abq(stringArray2);
        for (kvo kvo2 : this.apuz) {
            this.aal(kvo2);
        }
        this.aal(this.apup);
        this.aal(this.apuq);
        kyv[] i = this.apvb;
        n = i.length;
        for (int j = 0; j < n; ++j) {
            kyv kyv2 = i[j];
            this.aal(kyv2);
        }
        boolean object = false;
        while (var9_16 < this.apvc.length) {
            for (n = 0; n < this.apvc[var9_16].length; ++n) {
                if (this.apvc[var9_16][n] == null) continue;
                this.aal(this.apvc[var9_16][n]);
            }
            ++var9_16;
        }
        for (kvp kvp2 : this.apva) {
            this.aal(kvp2);
        }
        kwy kwy3 = this.pxr.awxl;
        kwy3 = n2 > 0 ? this.pxr.awxo : this.pxr.awxn;
        this.apuq.aab(kwy3);
        this.ahm(this.pxr.annr.anaf.btxx.W, this.apuz[this.apuz.length - 1].ovm().Y + this.apuz[this.apuz.length - 1].ovl().H);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.mxp();
    }

    @Override
    public void cne() {
        this.mxo();
        super.cne();
    }
}

