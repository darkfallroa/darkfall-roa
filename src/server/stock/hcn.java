// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hcn
extends esw {
    private Map hTk = kvs.cgz();
    private Map hTl = kvs.cgz();
    private Map hTm = kvs.cgz();
    private Map hTn = kvs.cgz();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public boolean c(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.hTl.containsKey(sFGUID)) {
            return false;
        }
        eew eew2 = new eew();
        eew2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(eew2);
        eew2.b(sFGUID, sFGUID2, nArray, nArray2, list);
        this.hTl.put(sFGUID, eew2);
        return true;
    }

    public boolean d(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.hTk.containsKey(sFGUID)) {
            return false;
        }
        eew eew2 = new eew();
        eew2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(eew2);
        eew2.b(sFGUID, sFGUID2, nArray, nArray2, list);
        this.hTk.put(sFGUID, eew2);
        return true;
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, int n2, aja aja2) {
        assert (sFGUID != null);
        if (sFGUID2 == null) {
            // empty if block
        }
        if (aja2 == null) {
            aja2 = new aja();
        }
        aja2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(aja2);
        aja2.l(sFGUID, sFGUID2);
        this.hTm.put(n2, aja2);
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, int n2, aja aja2, int[] nArray, int[] nArray2, List list) {
        assert (sFGUID != null);
        if (sFGUID2 == null) {
            // empty if block
        }
        if (aja2 == null) {
            aja2 = new aja();
        }
        aja2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(aja2);
        aja2.a(sFGUID, sFGUID2, nArray, nArray2, list);
        this.hTm.put(n2, aja2);
    }

    public void a(String string, int n2, SFGUID sFGUID, boolean bl2, boolean bl3) {
        assert (string != null);
        jcr jcr2 = new jcr();
        jcr2.cP(sFGUID);
        jcr2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(jcr2);
        jcr2.b(string, bl2, bl3);
        this.hTn.put(n2, jcr2);
    }

    public boolean iD(SFGUID sFGUID) {
        eew eew2 = (eew)this.hTk.get(sFGUID);
        if (eew2 == null) {
            return true;
        }
        return eew2.xe();
    }

    public boolean iE(SFGUID sFGUID) {
        eew eew2 = (eew)this.hTk.get(sFGUID);
        if (eew2 == null) {
            return true;
        }
        return eew2.xd();
    }

    public eew iF(SFGUID sFGUID) {
        eew eew2 = (eew)this.hTk.remove(sFGUID);
        if (eew2 != null) {
            this.MessageDelegator.bv(eew2.getGUID());
        }
        return eew2;
    }

    public boolean iG(SFGUID sFGUID) {
        eew eew2 = (eew)this.hTl.get(sFGUID);
        if (eew2 == null) {
            return true;
        }
        return eew2.xe();
    }

    public boolean iH(SFGUID sFGUID) {
        eew eew2 = (eew)this.hTl.get(sFGUID);
        if (eew2 == null) {
            return true;
        }
        return eew2.xd();
    }

    public eew iI(SFGUID sFGUID) {
        eew eew2 = (eew)this.hTl.remove(sFGUID);
        if (eew2 != null) {
            this.MessageDelegator.bv(eew2.getGUID());
        }
        return eew2;
    }

    public boolean yF(int n2) {
        ktx ktx2 = (ktx)this.hTn.get(n2);
        if (ktx2 == null) {
            return true;
        }
        return ktx2.xe();
    }

    public boolean yG(int n2) {
        ktx ktx2 = (ktx)this.hTn.get(n2);
        if (ktx2 == null) {
            return true;
        }
        return ktx2.xd();
    }

    public ktx yH(int n2) {
        ktx ktx2 = (ktx)this.hTn.get(n2);
        if (ktx2 != null) {
            this.MessageDelegator.bv(ktx2.getGUID());
        }
        return ktx2;
    }

    public boolean yI(int n2) {
        aja aja2 = (aja)this.hTm.get(n2);
        if (aja2 == null) {
            return true;
        }
        return aja2.xe();
    }

    public boolean yJ(int n2) {
        aja aja2 = (aja)this.hTm.get(n2);
        if (aja2 == null) {
            return true;
        }
        return aja2.xd();
    }

    public aja yK(int n2) {
        aja aja2 = (aja)this.hTm.remove(n2);
        if (aja2 != null) {
            this.MessageDelegator.bv(aja2.getGUID());
        }
        return aja2;
    }
}

