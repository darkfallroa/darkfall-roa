// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dun {
    public static final int zij = 1;
    public static final int zik = 2;
    private SFGUID GUID = null;
    private ekm MessageDelegator = null;
    private SFGUID zil = null;
    private int[] nok = null;
    private boolean oss = false;
    private boolean ost = false;
    private boolean zim = false;
    private SFGUID nla = null;

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final ekm jop() {
        return this.MessageDelegator;
    }

    public final void aac(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public final SFGUID joq() {
        assert (this.zil != null);
        return this.zil;
    }

    public final void bdd(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.zil == null) : this.zil;
        this.zil = sFGUID;
    }

    public final int[] jor() {
        assert (this.zil != null);
        return this.nok;
    }

    public final void abi(int[] nArray) {
        this.nok = nArray;
    }

    public final boolean jos() {
        return this.oss;
    }

    public final void asr(boolean bl) {
        this.oss = bl;
    }

    public final boolean jot() {
        return this.ost;
    }

    public final void ass(boolean bl) {
        this.ost = bl;
    }

    public final boolean jou() {
        return this.zim;
    }

    public final void ast(boolean bl) {
        this.zim = bl;
    }

    public final void bde(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.nla == null) : this.nla;
        this.nla = sFGUID;
    }

    public final void cea(int n) {
        int[] nArray = new int[this.nok.length + 1];
        System.arraycopy(this.nok, 0, nArray, 0, this.nok.length);
        nArray[this.nok.length] = n;
        this.nok = nArray;
    }

    public final boolean ceb(int n) {
        int n2 = this.nok.length;
        for (int i = 0; i < n2; ++i) {
            if (this.nok[i] != n) continue;
            return true;
        }
        return false;
    }

    public void aae(int n, afm afm2) {
        assert (this.zil != null);
        assert (this.nla != null);
        assert (n == 1 || n == 2) : n;
        assert (this.ceb(afm2.getType())) : afm2.getType();
        hfq hfq2 = (hfq)this.MessageDelegator.aap(8195, this.GUID, this.zil);
        hfq2.goz = n;
        hfq2.gqd = afm2;
        hfq2.nla = this.nla;
        this.MessageDelegator.abd(hfq2);
    }

    public final void cec(int n) {
        assert (this.zil != null);
        assert (this.nla != null);
        assert (n > 0);
        hfw hfw2 = (hfw)this.MessageDelegator.aap(8197, this.GUID, this.zil);
        hfw2.akmy = 1;
        hfw2.AttributeType = n;
        hfw2.nla = this.nla;
        this.MessageDelegator.abd(hfw2);
    }

    public final void ced(int n) {
        assert (this.zil != null);
        assert (this.nla != null);
        assert (n > 0);
        hfw hfw2 = (hfw)this.MessageDelegator.aap(8197, this.GUID, this.zil);
        hfw2.akmy = 2;
        hfw2.AttributeType = n;
        hfw2.nla = this.nla;
        this.MessageDelegator.abd(hfw2);
    }

    public final void aaj(afm[] afmArray) {
        assert (this.zil != null);
        assert (this.nla != null);
        assert (afmArray != null);
        hfr hfr2 = (hfr)this.MessageDelegator.aap(8196, this.GUID, this.zil);
        hfr2.caq = afmArray;
        hfr2.nla = this.nla;
        this.MessageDelegator.abd(hfr2);
    }

    public final void jov() {
        assert (this.GUID != null);
        assert (this.MessageDelegator != null);
        this.MessageDelegator.bel(this.GUID);
    }

    public final void cee(int n) {
        int[] nArray = new int[this.nok.length - 1];
        int n2 = 0;
        int n3 = this.nok.length;
        for (int i = 0; i < n3; ++i) {
            if (this.nok[i] == n) continue;
            nArray[n2] = this.nok[i];
            ++n2;
        }
        this.nok = nArray;
    }
}

