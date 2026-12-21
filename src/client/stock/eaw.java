// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class eaw
extends cgf {
    private HashMap aaww = (HashMap)ner.rzk();
    private nkt cym = new nkt();
    private nga aafr = null;

    public void doTick(SFGameTime sFGameTime) {
        if (this.cym.isEmpty()) {
            return;
        }
        List list = this.cym.aiz(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        for (eau eau2 : list) {
            eau2.chf(eau2.kip() + 1);
            if (eau2.kio()) {
                this.aaa(eau2);
                continue;
            }
            if (eau2.jah() == 0) {
                this.aaww.remove(eau2.getGUID());
                this.aal(eau2.bsf(), eau2.getGUID(), eau2.kip());
                continue;
            }
            this.aaa(eau2);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aafr = ngb.sbn().ajt(this.MessageDelegator.getGUID().getNodeID(), 15);
        this.aafr.bpf(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4353: {
                this.aaa((hbm)sFMessageBase);
                break;
            }
            case 4355: {
                this.aaa((hbr)sFMessageBase);
                break;
            }
            case 4356: {
                this.aaa((hbs)sFMessageBase);
                break;
            }
            case 11034: {
                this.aab((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFGUID kbu() {
        return this.aafr.kbu();
    }

    private void aab(gxy gxy2) {
        if (this.aaww.isEmpty()) {
            return;
        }
        SFGUID sFGUID = gxy2.akcl;
        ArrayList arrayList = ner.dwb(2);
        for (eau eau2 : this.aaww.values()) {
            if (!eau2.bsf().equals(sFGUID)) continue;
            arrayList.add(eau2);
        }
        if (!arrayList.isEmpty()) {
            int n = arrayList.size();
            for (int i = 0; i < n; ++i) {
                eau eau3 = (eau)arrayList.get(i);
                this.abi(eau3.getGUID(), false);
            }
        }
    }

    private void aaa(hbm hbm2) {
        boolean bl = false;
        if (hbm2.eer == null) {
            bl = true;
        } else if (hbm2.StartTime < 0.0) {
            bl = true;
        } else if (hbm2.shd <= 0.0) {
            bl = true;
        } else if (hbm2.xsc < 0) {
            bl = true;
        }
        if (bl) {
            this.ack(hbm2.eer, null);
            return;
        }
        SFGUID sFGUID = null;
        switch (hbm2.xsa) {
            case 1: {
                sFGUID = this.aaa(hbm2.xsa, hbm2.eer, hbm2.StartTime, hbm2.shd, 0, false);
                break;
            }
            case 2: {
                sFGUID = this.aaa(hbm2.xsa, hbm2.eer, hbm2.StartTime, hbm2.shd, 0, true);
                break;
            }
            case 3: {
                sFGUID = this.aaa(hbm2.xsa, hbm2.eer, hbm2.StartTime, hbm2.shd, 1, true);
                break;
            }
            case 4: {
                sFGUID = this.aaa(hbm2.xsa, hbm2.eer, hbm2.StartTime, hbm2.shd, hbm2.xsc, false);
                break;
            }
            default: {
                return;
            }
        }
        if (sFGUID == null) {
            // empty if block
        }
        this.ack(hbm2.eer, sFGUID);
    }

    private void aaa(hbr hbr2) {
        if (hbr2.xsa <= 0) {
            return;
        }
        if (hbr2.evk == null) {
            return;
        }
        this.abi(hbr2.evk, hbr2.akgb);
    }

    private void aaa(hbs hbs2) {
        boolean bl = false;
        if (hbs2.evk == null) {
            bl = true;
        } else if (hbs2.eer == null) {
            bl = true;
        } else if (hbs2.StartTime < 0.0) {
            bl = true;
        } else if (hbs2.shd <= 0.0) {
            bl = true;
        } else if (hbs2.xsc < 0) {
            bl = true;
        }
        if (bl) {
            this.ack(hbs2.eer, null);
            return;
        }
        eau eau2 = (eau)this.aaww.get(hbs2.evk);
        if (eau2 == null) {
            this.ack(hbs2.eer, null);
            return;
        }
        SFGUID sFGUID = null;
        switch (eau2.getType()) {
            case 1: {
                sFGUID = this.aaa(eau2, hbs2.eer, hbs2.StartTime, hbs2.shd, 0);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                sFGUID = this.aaa(eau2, hbs2.eer, hbs2.StartTime, hbs2.shd, hbs2.xsc);
                break;
            }
            case 4: {
                sFGUID = this.aaa(eau2, hbs2.eer, hbs2.StartTime, hbs2.shd, hbs2.xsc);
                break;
            }
            default: {
                return;
            }
        }
        if (sFGUID == null) {
            // empty if block
        }
        this.ack(hbs2.eer, sFGUID);
    }

    private SFGUID aaa(int n, SFGUID sFGUID, double d, double d2, int n2, boolean bl) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (d >= 0.0);
        assert (d2 > 0.0);
        assert (n2 >= 0);
        eau eau2 = new eau();
        eau2.setType(n);
        eau2.setGUID(this.kbu());
        eau2.ahm(sFGUID);
        eau2.setStartTime(this.MessageDelegator.fcs().TotalTime + d);
        eau2.ady(d2);
        eau2.age(eau2.getStartTime() + eau2.jak());
        eau2.cbo(n2);
        eau2.avb(bl);
        if (eau2.kio() && eau2.jah() == 0) {
            this.aaww.put(eau2.getGUID(), eau2);
        } else {
            this.aaww.put(eau2.getGUID(), eau2);
            this.cym.aaa(eau2.kiq(), eau2);
        }
        return eau2.getGUID();
    }

    private void abi(SFGUID sFGUID, boolean bl) {
        eau eau2;
        assert (sFGUID != null);
        eau eau3 = (eau)this.aaww.remove(sFGUID);
        if (eau3 == null) {
            return;
        }
        if (eau3.getType() == 2 || (eau2 = (eau)this.cym.aab(eau3.kiq(), eau3)) == null) {
            // empty if block
        }
        if (bl) {
            double d = this.MessageDelegator.fcs().TotalTime - eau3.getStartTime();
            this.aaa(eau3.bsf(), eau3.getGUID(), d);
        }
    }

    private SFGUID aaa(eau eau2, SFGUID sFGUID, double d, double d2, int n) {
        assert (eau2 != null);
        assert (sFGUID != null);
        assert (d >= 0.0);
        assert (d2 > 0.0);
        assert (n >= 0);
        this.cym.aab(eau2.kiq(), eau2);
        eau2.ahm(sFGUID);
        eau2.setStartTime(this.MessageDelegator.fcs().TotalTime + d);
        eau2.ady(d2);
        eau2.age(eau2.getStartTime() + eau2.jak());
        eau2.cbo(n);
        this.cym.aaa(eau2.kiq(), eau2);
        return eau2.getGUID();
    }

    private void aaa(eau eau2) {
        assert (eau2 != null);
        if (eau2.kio()) {
            eau2.age(this.MessageDelegator.fcs().TotalTime + eau2.jak());
        } else {
            eau2.age(this.MessageDelegator.fcs().TotalTime + eau2.jak());
            eau2.cbo(eau2.jah() - 1);
        }
        this.cym.aaa(eau2.kiq(), eau2);
        if (eau2.jah() > 0) {
            this.aal(eau2.bsf(), eau2.getGUID(), eau2.kip());
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, double d) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (d >= 0.0);
        hbo hbo2 = (hbo)this.MessageDelegator.aap(4358, this.GUID, sFGUID);
        hbo2.evk = sFGUID2;
        hbo2.akga = d;
        this.MessageDelegator.abf(hbo2);
    }

    private void ack(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        hbn hbn2 = (hbn)this.MessageDelegator.aap(4354, this.GUID, sFGUID);
        hbn2.avf(true);
        hbn2.evk = sFGUID2;
        this.MessageDelegator.abf(hbn2);
    }

    private void aal(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        hbt hbt2 = (hbt)this.MessageDelegator.aap(4357, this.GUID, sFGUID);
        hbt2.avf(true);
        hbt2.evk = sFGUID2;
        hbt2.aawt = n;
        this.MessageDelegator.abf(hbt2);
    }
}

