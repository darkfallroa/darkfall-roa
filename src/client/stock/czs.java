// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;

public class czs
extends cgf
implements cgi,
cqp {
    private czz sws;
    private List sza;
    private Map szb = ner.rzk();
    private Map szc = ner.rzk();
    private Map swy = ner.rzk();
    private Map szd = ner.rzk();
    private Map sze = ner.rzk();
    private static final int szf = 1;
    private static final int szg = 10000;
    private static final int szh = 500000;
    private static final int szi = 1000000;
    private int szj = 1000000;
    private int sxe = 1;
    private int szk = 500000;
    private czy szl = null;

    public czs(czz czz2) {
        this.sws = czz2;
    }

    public boolean hxf() {
        return this.szb.size() == this.sza.size();
    }

    public boolean hxg() {
        if (this.szl == null) {
            return true;
        }
        if (this.szl.tad == null) {
            return true;
        }
        if (this.szl.tad.length == 0) {
            return true;
        }
        return this.szc.size() == this.szl.tad.length;
    }

    public int hvv() {
        return this.szc.size();
    }

    public int hxh() {
        return this.szb.size();
    }

    public void aaa(czy czy2) {
        czy2.tad = new cvt[this.szc.size()];
        int n = 0;
        for (cvu cvu2 : this.szc.values()) {
            if (czy2.tad[n] == null) {
                czy2.tad[n] = new cvt();
            }
            cvu2.aab(czy2.tad[n]);
            ++n;
        }
    }

    public void aab(czy czy2) {
        assert (this.hxf());
        assert (this.sza != null);
        this.szl = czy2;
        if (this.szl.tad == null) {
            return;
        }
        for (int i = 0; i < czy2.tad.length; ++i) {
            cvt cvt2 = czy2.tad[i];
            if (cvt2 == null) {
                assert (false);
                continue;
            }
            for (cvu cvu2 : this.szb.values()) {
                if (!cvu2.hjk().hxa().equals(cvt2.rwz)) continue;
                fqt fqt2 = (fqt)this.MessageDelegator.aap(23809, this.getGUID(), net.bpao);
                fqt2.blt(this.szk);
                fqt2.Position = cvu2.gdz().gav();
                fqt2.Rotation = cvu2.gdz().gax();
                fqt2.ResourceType = cvu2.hjk().hxb();
                fqt2.afsg = true;
                fqt2.afuh = this.getGUID();
                this.MessageDelegator.abd(fqt2);
                this.sze.put(this.szk, new nhz(cvt2, cvu2));
                ++this.szk;
            }
        }
    }

    public int hvu() {
        return this.hvv() + this.hxh();
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        switch (sFMessageBase.kor()) {
            default: 
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23810: {
                this.aaa((fqu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aco(List list) {
        this.sza = list;
        for (czr czr2 : this.sza) {
            assert (czr2.hwy());
            int n = czr2.hwz();
            assert (n > 0);
            if (n <= 0) continue;
            fqt fqt2 = (fqt)this.MessageDelegator.aap(23809, this.getGUID(), net.bpao);
            fqt2.blt(this.sxe);
            fqt2.Position = czr2.hxc();
            fqt2.Rotation = czr2.hxd();
            fqt2.ResourceType = n;
            fqt2.afsg = true;
            fqt2.afuh = this.getGUID();
            this.MessageDelegator.abd(fqt2);
            this.swy.put(this.sxe, czr2);
            ++this.sxe;
        }
    }

    private void aaa(fqu fqu2) {
        assert (fqu2.acko != null);
        assert (fqu2.ahyu != null);
        if (fqu2.acko == null || fqu2.ahyu == null) {
            return;
        }
        cvu cvu2 = fqu2.ldi();
        cvu2.aaa((cgi)this);
        cvu2.aaa((cqp)this);
        cvu2.aaa(this);
        assert (czz.hyf() != null);
        if (fqu2.hqo() >= 1 && fqu2.hqo() < 10000) {
            czr czr2 = (czr)this.swy.remove(fqu2.hqo());
            assert (czr2 != null);
            cvu2.aab(czr2);
            cvu2.ape(true);
            cvu2.aaa(czz.hyf());
            cvu2.gxe();
            this.szb.put(cvu2.getGUID(), cvu2);
            this.MessageDelegator.aaa(cvu2);
        } else if (fqu2.hqo() > 10000 && fqu2.hqo() < 1000000) {
            nhz nhz2 = (nhz)this.sze.remove(fqu2.hqo());
            assert (nhz2 != null);
            cvt cvt2 = (cvt)nhz2.bszv;
            cvu cvu3 = (cvu)nhz2.bszw;
            assert (this.szb.containsKey(cvu3.getGUID()));
            this.szb.remove(cvu3.getGUID());
            frk frk2 = (frk)this.MessageDelegator.aap(23811, this.getGUID(), net.bpao);
            frk2.afum = true;
            frk2.acko = cvu3.getGUID();
            this.MessageDelegator.abd(frk2);
            this.MessageDelegator.aoi(cvu3.getGUID());
            cvu cvu4 = cvu2;
            cvu4.aab(cvu3.hjk());
            cvu4.ape(false);
            cvu4.aaa(czz.hyf());
            cvu4.gxe();
            this.MessageDelegator.aaa(cvu2);
            this.szc.put(cvu4.getGUID(), cvu4);
            cvu4.aaa(cvt2);
        } else {
            assert (fqu2.hqo() >= 1000000);
            nhz nhz3 = (nhz)this.szd.remove(fqu2.hqo());
            assert (nhz3 != null);
            fqy fqy2 = (fqy)nhz3.bszv;
            cvu cvu5 = (cvu)nhz3.bszw;
            assert (this.szb.containsKey(cvu5.getGUID()));
            this.szb.remove(cvu5.getGUID());
            frk frk3 = (frk)this.MessageDelegator.aap(23811, this.getGUID(), net.bpao);
            frk3.afum = true;
            frk3.acko = cvu5.getGUID();
            this.MessageDelegator.abd(frk3);
            this.MessageDelegator.aoi(cvu5.getGUID());
            cvu cvu6 = cvu2;
            cvu6.aab(cvu5.hjk());
            cvu6.ape(false);
            cvu6.aaa(czz.hyf());
            cvu6.gxe();
            this.MessageDelegator.aaa(cvu2);
            this.szc.put(cvu6.getGUID(), cvu6);
            cvu6.aab(fqy2);
        }
    }

    public void aaa(fqy fqy2, cvu cvu2) {
        assert (cvu2.gdz() != null);
        fqt fqt2 = (fqt)this.MessageDelegator.aap(23809, this.getGUID(), net.bpao);
        fqt2.blt(this.szj);
        fqt2.Position = cvu2.gdz().gav();
        fqt2.Rotation = cvu2.gdz().gax();
        fqt2.ResourceType = cvu2.hjk().hxb();
        fqt2.afsg = true;
        fqt2.afuh = this.getGUID();
        this.MessageDelegator.abd(fqt2);
        this.szd.put(this.szj, new nhz(fqy2, cvu2));
        ++this.szj;
    }

    protected void aad(SFPhysicalObject sFPhysicalObject, boolean bl) {
        aga aga2 = (aga)sFPhysicalObject.gvx().acx(352);
        assert (aga2 != null);
        if (bl) {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void aab(cru cru2) {
    }

    private void aac(cru cru2) {
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpao);
        eqp2.avq(true);
        eqp2.awm(cru2.getGUID());
        this.MessageDelegator.abd(eqp2);
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
    }
}

