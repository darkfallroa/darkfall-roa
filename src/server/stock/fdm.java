// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fdm {
    public static final int fXF = 1;
    public static final int fXG = 2;
    private SFGUID GUID = null;
    private exv MessageDelegator = null;
    private SFGUID fXH = null;
    private int[] baa = null;
    private boolean fXI = false;
    private boolean fXJ = false;
    private boolean fXK = false;
    private SFGUID aau = null;

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public final void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public final SFGUID aNr() {
        assert (this.fXH != null);
        return this.fXH;
    }

    public final void gI(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.fXH == null) : this.fXH;
        this.fXH = sFGUID;
    }

    public final int[] aNs() {
        assert (this.fXH != null);
        return this.baa;
    }

    public final void x(int[] nArray) {
        this.baa = nArray;
    }

    public final boolean aNt() {
        return this.fXI;
    }

    public final void iB(boolean bl2) {
        this.fXI = bl2;
    }

    public final boolean aNu() {
        return this.fXJ;
    }

    public final void iC(boolean bl2) {
        this.fXJ = bl2;
    }

    public final boolean aNv() {
        return this.fXK;
    }

    public final void iD(boolean bl2) {
        this.fXK = bl2;
    }

    public final void gJ(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.aau == null) : this.aau;
        this.aau = sFGUID;
    }

    public final void sE(int n2) {
        int[] nArray = new int[this.baa.length + 1];
        System.arraycopy(this.baa, 0, nArray, 0, this.baa.length);
        nArray[this.baa.length] = n2;
        this.baa = nArray;
    }

    public final boolean jr(int n2) {
        int n3 = this.baa.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.baa[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public void d(int n2, dsy dsy2) {
        assert (this.fXH != null);
        assert (this.aau != null);
        assert (n2 == 1 || n2 == 2) : n2;
        assert (this.jr(dsy2.getType())) : dsy2.getType();
        cqa cqa2 = (cqa)this.MessageDelegator.a(8195, this.GUID, this.fXH);
        cqa2.aGI = n2;
        cqa2.dF = dsy2;
        cqa2.aau = this.aau;
        this.MessageDelegator.w(cqa2);
    }

    public final void sF(int n2) {
        assert (this.fXH != null);
        assert (this.aau != null);
        assert (n2 > 0);
        jbs jbs2 = (jbs)this.MessageDelegator.a(8197, this.GUID, this.fXH);
        jbs2.juD = 1;
        jbs2.AttributeType = n2;
        jbs2.aau = this.aau;
        this.MessageDelegator.w(jbs2);
    }

    public final void sG(int n2) {
        assert (this.fXH != null);
        assert (this.aau != null);
        assert (n2 > 0);
        jbs jbs2 = (jbs)this.MessageDelegator.a(8197, this.GUID, this.fXH);
        jbs2.juD = 2;
        jbs2.AttributeType = n2;
        jbs2.aau = this.aau;
        this.MessageDelegator.w(jbs2);
    }

    public final void e(dsy[] dsyArray) {
        assert (this.fXH != null);
        assert (this.aau != null);
        assert (dsyArray != null);
        bii bii2 = (bii)this.MessageDelegator.a(8196, this.GUID, this.fXH);
        bii2.jZ = dsyArray;
        bii2.aau = this.aau;
        this.MessageDelegator.w(bii2);
    }

    public final void aNw() {
        assert (this.GUID != null);
        assert (this.MessageDelegator != null);
        this.MessageDelegator.gA(this.GUID);
    }

    public final void sH(int n2) {
        int[] nArray = new int[this.baa.length - 1];
        int n3 = 0;
        int n4 = this.baa.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            if (this.baa[i2] == n2) continue;
            nArray[n3] = this.baa[i2];
            ++n3;
        }
        this.baa = nArray;
    }
}

