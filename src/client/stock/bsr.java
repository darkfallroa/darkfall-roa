// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bsr
extends cgf {
    private static final double mug = 60.0;
    private SFGUID eer = null;
    private Map muh = null;
    private Map mui = null;
    private Map muj = null;
    private Map muk = null;
    private Queue mul = null;
    private boolean mum = false;
    private boolean mun = false;
    private float muo = 0.0f;
    private float mup = 0.0f;
    private Set muq = null;
    private Queue mur = null;

    public bsr(SFGUID sFGUID) {
        this.eer = sFGUID;
        this.mui = ner.rzk();
        this.muh = ner.rzk();
        this.muj = ner.rzk();
        this.muk = ner.rzk();
        this.mul = ner.rzo();
        this.muq = ner.rzl();
        this.mur = ner.rzo();
    }

    public void aak(float f, float f2) {
        this.mup = f;
        this.muo = f2;
    }

    public void eyf() {
        if (!this.mul.isEmpty()) {
            this.mum = true;
            return;
        }
        this.muq.clear();
        this.mui.clear();
        this.muh.clear();
        this.mup = this.muo;
        this.mun = false;
    }

    public void eyg() {
        if (this.mun) {
            for (bst bst2 : this.muh.values()) {
                if (!bst2.eyi()) continue;
                bst2.ajl(false);
                break;
            }
            for (bst bst2 : this.mui.values()) {
                if (!bst2.eyi()) continue;
                for (bst bst3 : ((bsu)bst2).eyl()) {
                    if (!bst3.eyi()) continue;
                    bst3.ajl(false);
                    break;
                }
                bst2.ajl(false);
                break;
            }
            this.mun = false;
        }
    }

    public void aaa(bsu bsu2) {
        if (bsu2 == null) {
            return;
        }
        bsu bsu3 = (bsu)this.mui.remove(bsu2.getGUID());
        if (bsu3 != null) {
            for (bst bst2 : bsu3.eyl()) {
                this.muh.remove(bst2.getGUID());
            }
            if (bsu3.eyi()) {
                this.eyg();
            }
        }
    }

    public void aaa(float f, SFGUID sFGUID, boolean bl, float f2, float f3) {
        this.muo = f2;
        this.mup = f3;
        this.mup += f;
        this.aae(f, sFGUID, bl);
    }

    public void aae(float f, SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        if (this.mun && bl) {
            return;
        }
        float f2 = Math.abs(f);
        SFGUID sFGUID2 = net.bmt(sFGUID);
        nhz nhz2 = (nhz)this.muj.get(sFGUID2);
        if (nhz2 == null) {
            nhz nhz3 = (nhz)this.muk.get(sFGUID2);
            if (nhz3 == null) {
                nhz3 = new nhz(Float.valueOf(f2), bl);
                this.muk.put(sFGUID2, nhz3);
                this.amw(sFGUID2);
            } else {
                nhz3.bszv = Float.valueOf(((Float)nhz3.bszv).floatValue() + f2);
                nhz3.bszw = (Boolean)nhz3.bszw | bl;
            }
        } else {
            double d = this.MessageDelegator.fcs().TotalTime;
            double d2 = d - (Double)nhz2.bszw;
            if (d2 >= 60.0) {
                var11_11 = (nhz)this.muk.get(sFGUID2);
                if (var11_11 == null) {
                    var11_11 = new nhz(Float.valueOf(f2), bl);
                    this.muk.put(sFGUID2, var11_11);
                    this.amw(sFGUID2);
                } else {
                    ((nhz)var11_11).bszv = Float.valueOf(((Float)((nhz)var11_11).bszv).floatValue() + f2);
                    ((nhz)var11_11).bszw = (Boolean)((nhz)var11_11).bszw | bl;
                }
            } else {
                var11_11 = (bst)this.muh.get(sFGUID2);
                if (var11_11 == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "countDamage() : Player values cached, but no player damage found!!!");
                    assert (false);
                    return;
                }
                ((bst)var11_11).aaa(f2, ((bst)var11_11).getGUID(), ((bst)var11_11).getName(), bl);
                bsu bsu2 = (bsu)this.mui.get(((erz)nhz2.bszv).auz());
                if (bsu2 != null) {
                    bsu2.aaa(f2, sFGUID2, ((bst)var11_11).getName(), bl);
                }
            }
        }
        for (nlc nlc2 : this.muq) {
            nlc2.bszx = Float.valueOf(((Float)nlc2.bszx).floatValue() + f2);
            if (!(((Float)nlc2.bszx).floatValue() >= ((Float)nlc2.bszw).floatValue())) continue;
            if (!this.muk.isEmpty()) {
                this.mur.add((SFGUID)nlc2.bszv);
            } else {
                this.aos((SFGUID)nlc2.bszv);
            }
            nlc2.bszx = Float.valueOf(0.0f);
        }
        if (bl) {
            this.mun = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 12549: {
                this.aab((fly)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void amw(SFGUID sFGUID) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        this.MessageDelegator.abd(ery2);
    }

    private void aos(SFGUID sFGUID) {
        bst bst2;
        int n;
        int n2 = 0;
        bst[] bstArray = new bst[this.muh.size()];
        for (Object object : this.muh.values()) {
            bstArray[n2++] = ((bst)object).eyk();
        }
        n2 = 0;
        bsu[] bsuArray = new bsu[this.mui.size()];
        for (bsu bsu2 : this.mui.values()) {
            bsuArray[n2++] = bsu2.eyn();
        }
        int n3 = bstArray.length - 1;
        boolean bl = false;
        while (!bl) {
            bl = true;
            for (n = 0; n < n3; ++n) {
                if (!(bstArray[n].eyh() < bstArray[n + 1].eyh())) continue;
                bst2 = bstArray[n + 1];
                bstArray[n + 1] = bstArray[n];
                bstArray[n] = bst2;
                bl = false;
            }
            --n3;
        }
        n3 = bsuArray.length - 1;
        bl = false;
        while (!bl) {
            bl = true;
            for (n = 0; n < n3; ++n) {
                if (!(bsuArray[n].eyh() < bsuArray[n + 1].eyh())) continue;
                bst2 = bsuArray[n + 1];
                bsuArray[n + 1] = bsuArray[n];
                bsuArray[n] = bst2;
                bl = false;
            }
            --n3;
        }
        flz flz2 = (flz)this.MessageDelegator.aap(12550, this.eer, sFGUID);
        flz2.ahm(this.eer);
        flz2.arq(this.mup);
        flz2.arr(this.muo);
        flz2.aaa(bsuArray);
        flz2.aab(bstArray);
        this.MessageDelegator.abd(flz2);
    }

    private void aaa(erz erz2) {
        Object object;
        nhz nhz2 = (nhz)this.muk.remove(erz2.aej());
        if (nhz2 == null) {
            return;
        }
        nhz nhz3 = (nhz)this.muj.get(erz2.aej());
        if (nhz3 == null) {
            nhz3 = new nhz(erz2, 0.0);
            this.muj.put(erz2.aej(), nhz3);
        }
        nhz3.bszv = erz2;
        nhz3.bszw = this.MessageDelegator.fcs().TotalTime;
        bst bst2 = (bst)this.muh.get(erz2.aej());
        if (bst2 == null) {
            bst2 = new bst(erz2.aej(), erz2.avw() + " " + erz2.avy(), 0.0f, false);
            this.muh.put(erz2.aej(), bst2);
        }
        bst2.ajm(erz2.bas());
        bst2.aaa(((Float)nhz2.bszv).floatValue(), bst2.getGUID(), bst2.getName(), (Boolean)nhz2.bszw);
        if (erz2.auz() != null) {
            object = (bsu)this.mui.get(erz2.auz());
            if (object == null) {
                object = new bsu(erz2.auz(), erz2.awc(), new bst[0]);
                this.mui.put(erz2.auz(), object);
            }
            ((bsu)object).aaa(((Float)nhz2.bszv).floatValue(), erz2.aej(), erz2.avw() + " " + erz2.avy(), (Boolean)nhz2.bszw);
        }
        if (!(this.mul.isEmpty() && this.mur.isEmpty() || !this.muk.isEmpty())) {
            while (!this.mur.isEmpty()) {
                this.aos((SFGUID)this.mur.poll());
            }
            while (!this.mul.isEmpty()) {
                object = (fly)this.mul.poll();
                this.aos(((SFMessageBase)object).aej());
                if (!((fly)object).lbl()) continue;
                this.eyf();
            }
            if (this.mum) {
                this.eyf();
            }
            this.mum = false;
        }
    }

    private void aab(fly fly2) {
        if (!this.muk.isEmpty()) {
            this.mul.add(fly2);
        } else {
            this.aos(fly2.aej());
            if (fly2.lbl()) {
                this.eyf();
            }
        }
        if (fly2.lbm() > 0.0f) {
            for (nlc nlc2 : this.muq) {
                if (!((SFGUID)nlc2.bszv).equals(fly2.aej())) continue;
                return;
            }
            this.muq.add(new nlc(fly2.aej(), Float.valueOf(fly2.lbm()), Float.valueOf(0.0f)));
        }
    }
}

