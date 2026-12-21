// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cas
extends cgf {
    private Map nzc = ner.rzk();
    private Map nzd = ner.rzk();
    private Map nze = ner.rzk();
    private Map nzf = ner.rzk();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public boolean aaa(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.nzd.containsKey(sFGUID)) {
            return false;
        }
        cbe cbe2 = new cbe();
        cbe2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(cbe2);
        cbe2.aac(sFGUID, sFGUID2, nArray, nArray2, list);
        this.nzd.put(sFGUID, cbe2);
        return true;
    }

    public boolean aab(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.nzc.containsKey(sFGUID)) {
            return false;
        }
        cbe cbe2 = new cbe();
        cbe2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(cbe2);
        cbe2.aac(sFGUID, sFGUID2, nArray, nArray2, list);
        this.nzc.put(sFGUID, cbe2);
        return true;
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, cbf cbf2) {
        assert (sFGUID != null);
        if (sFGUID2 == null) {
            // empty if block
        }
        if (cbf2 == null) {
            cbf2 = new cbf();
        }
        cbf2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(cbf2);
        cbf2.abo(sFGUID, sFGUID2);
        this.nze.put(n, cbf2);
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, cbf cbf2, int[] nArray, int[] nArray2, List list) {
        assert (sFGUID != null);
        if (sFGUID2 == null) {
            // empty if block
        }
        if (cbf2 == null) {
            cbf2 = new cbf();
        }
        cbf2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(cbf2);
        cbf2.aad(sFGUID, sFGUID2, nArray, nArray2, list);
        this.nze.put(n, cbf2);
    }

    public void aaa(String string, int n, SFGUID sFGUID, boolean bl, boolean bl2) {
        assert (string != null);
        cbd cbd2 = new cbd();
        cbd2.arp(sFGUID);
        cbd2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(cbd2);
        cbd2.aaa(string, bl, bl2);
        this.nzf.put(n, cbd2);
    }

    public boolean aqz(SFGUID sFGUID) {
        cbe cbe2 = (cbe)this.nzc.get(sFGUID);
        if (cbe2 == null) {
            return true;
        }
        return cbe2.fim();
    }

    public boolean ara(SFGUID sFGUID) {
        cbe cbe2 = (cbe)this.nzc.get(sFGUID);
        if (cbe2 == null) {
            return true;
        }
        return cbe2.fil();
    }

    public cbe arb(SFGUID sFGUID) {
        cbe cbe2 = (cbe)this.nzc.remove(sFGUID);
        if (cbe2 != null) {
            this.MessageDelegator.aoi(cbe2.getGUID());
        }
        return cbe2;
    }

    public boolean arc(SFGUID sFGUID) {
        cbe cbe2 = (cbe)this.nzd.get(sFGUID);
        if (cbe2 == null) {
            return true;
        }
        return cbe2.fim();
    }

    public boolean ard(SFGUID sFGUID) {
        cbe cbe2 = (cbe)this.nzd.get(sFGUID);
        if (cbe2 == null) {
            return true;
        }
        return cbe2.fil();
    }

    public cbe are(SFGUID sFGUID) {
        cbe cbe2 = (cbe)this.nzd.remove(sFGUID);
        if (cbe2 != null) {
            this.MessageDelegator.aoi(cbe2.getGUID());
        }
        return cbe2;
    }

    public boolean bak(int n) {
        cbc cbc2 = (cbc)this.nzf.get(n);
        if (cbc2 == null) {
            return true;
        }
        return cbc2.fim();
    }

    public boolean bal(int n) {
        cbc cbc2 = (cbc)this.nzf.get(n);
        if (cbc2 == null) {
            return true;
        }
        return cbc2.fil();
    }

    public cbc bam(int n) {
        cbc cbc2 = (cbc)this.nzf.get(n);
        if (cbc2 != null) {
            this.MessageDelegator.aoi(cbc2.getGUID());
        }
        return cbc2;
    }

    public boolean ban(int n) {
        cbf cbf2 = (cbf)this.nze.get(n);
        if (cbf2 == null) {
            return true;
        }
        return cbf2.fim();
    }

    public boolean bao(int n) {
        cbf cbf2 = (cbf)this.nze.get(n);
        if (cbf2 == null) {
            return true;
        }
        return cbf2.fil();
    }

    public cbf bap(int n) {
        cbf cbf2 = (cbf)this.nze.remove(n);
        if (cbf2 != null) {
            this.MessageDelegator.aoi(cbf2.getGUID());
        }
        return cbf2;
    }
}

