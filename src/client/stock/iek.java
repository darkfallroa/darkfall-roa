// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;

public class iek
extends kuh {
    private SFGuiDarkfall pxr = null;
    private SFComponentText apvs = null;
    private Map apvt = null;
    private ndk apnq = null;
    private idy[] apvu = null;

    public iek(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.annr.anam, sFGuiDarkfall.anqo);
        this.pxr = sFGuiDarkfall;
        this.apvs = new SFComponentText(this.pxr, null, SFPoint.ZERO, sFGuiDarkfall.annr.anam, this.pxr.awwe, nfb.bqty.fjh());
        this.apvt = ner.rzk();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.apnq = new iel(this);
        this.pxr.mfz().aohd.aaa(true, this.apnq);
        this.mxv();
    }

    @Override
    public void cne() {
        this.pxr.mfz().aohd.aaa(false, this.apnq);
        super.cne();
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        return sFDimension == SFDimension.VERTICAL ? 10 : 0;
    }

    private void mxo() {
        if (this.apvt.isEmpty()) {
            if (this.oxp().contains(this.apvs)) {
                this.apvs.ous();
            }
        } else {
            for (idy idy2 : this.apvt.values()) {
                if (!this.oxp().contains(idy2)) continue;
                idy2.ous();
            }
        }
    }

    void mxv() {
        this.mxo();
        Set set2 = this.pxr.mfz().aohd.ogg();
        if (set2.isEmpty()) {
            this.apvt.clear();
            this.aal(this.apvs);
            this.apvu = null;
            this.aak(this.pxr.annr.anam);
        } else {
            jms jms2;
            int n;
            Iterator iterator = this.apvt.entrySet().iterator();
            while (iterator.hasNext()) {
                if (set2.contains(iterator.next().getKey())) continue;
                iterator.remove();
            }
            jms[] jmsArray = new jms[set2.size()];
            int n2 = 0;
            for (jms jms3 : set2) {
                if (jms3.auxm == null) {
                    jms3.auxm = new jth(this.pxr, jms3);
                }
                jmsArray[n2++] = jms3;
            }
            int n3 = jmsArray.length - 1;
            boolean bl = false;
            while (!bl) {
                bl = true;
                for (n = 0; n < n3; ++n) {
                    if (!(jmsArray[n].ogl() > jmsArray[n + 1].ogl())) continue;
                    jms2 = jmsArray[n];
                    jmsArray[n] = jmsArray[n + 1];
                    jmsArray[n + 1] = jms2;
                    bl = false;
                }
                --n3;
            }
            n3 = jmsArray.length - 1;
            bl = false;
            while (!bl) {
                bl = true;
                for (n = 0; n < n3; ++n) {
                    if (!jmsArray[n].kyy()) continue;
                    jms2 = jmsArray[n];
                    jmsArray[n] = jmsArray[n + 1];
                    jmsArray[n + 1] = jms2;
                    bl = false;
                }
                --n3;
            }
            this.apvu = new idy[jmsArray.length];
            for (n = 0; n < jmsArray.length; ++n) {
                if (this.apvt.containsKey(jmsArray[n])) {
                    this.apvu[n] = (idy)this.apvt.get(jmsArray[n]);
                    continue;
                }
                this.apvu[n] = new idy(this.pxr, jmsArray[n], false);
                this.apvt.put(jmsArray[n], this.apvu[n]);
            }
            this.mxw();
        }
    }

    void mxw() {
        if (this.apvu == null) {
            return;
        }
        int n = 2;
        for (idy idy2 : this.apvu) {
            idy2.ahl(2, n);
            if (!this.oxp().contains(idy2)) {
                this.aal(idy2);
            }
            n += idy2.ovl().H + 2;
        }
        this.ahm(this.pxr.annr.anam.W, n);
    }
}

