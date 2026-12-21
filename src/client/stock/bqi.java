// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class bqi
extends bqg {
    public static final float mgt = 30.0f;
    public static final float mgu = 10.0f;
    public static final float mgv = 0.7853982f;
    public static final float mgw = 1.0471976f;
    private final cni mgx = (cni)this.etk().hah();
    private nfj[] mfo = null;

    public bqi(css css2) {
        super(7, css2);
    }

    public boolean aam(int n, float f) {
        if (!this.etm()) {
            return false;
        }
        mjw mjw2 = (mjw)this.MessageDelegator.aae(3350);
        mjw2.afs = this.GUID;
        mjw2.eer = this.eto();
        mjw2.blhz = n;
        switch (n) {
            case 16: {
                mjw2.mhj = f;
                break;
            }
            case 32: {
                mjw2.blif = f;
                break;
            }
            case 64: {
                mjw2.blig = f;
                break;
            }
            case 128: {
                mjw2.blic = f;
                break;
            }
            case 256: {
                mjw2.blid = f;
                break;
            }
            case 512: {
                mjw2.blie = f;
                break;
            }
            default: {
                return false;
            }
        }
        this.MessageDelegator.aaa(mjw2);
        return true;
    }

    @Override
    public void etd() {
        assert (this.Initialized);
        mjw mjw2 = (mjw)this.MessageDelegator.aae(3350);
        mjw2.ajnu = true;
        mjw2.afs = this.GUID;
        mjw2.eer = this.GUID;
        mjw2.blhz = 145;
        mjw2.njs = true;
        mjw2.mhj = 30.0f;
        mjw2.blic = 0.7853982f;
        this.MessageDelegator.aaa(mjw2);
        this.aoj(mjw2.getGUID());
    }

    @Override
    public void acw(SFVector3 sFVector3) {
    }

    @Override
    public void aaa(nfj[] nfjArray) {
        assert (this.eto() != null);
        assert (nfjArray != null);
        assert (nfjArray.length > 0);
        if (!this.ilc) {
            return;
        }
        this.mfo = nfjArray;
        mjw mjw2 = (mjw)this.MessageDelegator.aae(3350);
        mjw2.ajnu = false;
        mjw2.afs = this.GUID;
        mjw2.eer = this.eto();
        mjw2.blhz = 8;
        mjw2.blia = this.mfo;
        this.MessageDelegator.aaa(mjw2);
        this.mgx.aab(this.mfo[0]);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5383: {
                this.aaa((msf)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void ete() {
        mjw mjw2 = (mjw)this.MessageDelegator.aae(3350);
        mjw2.ajnu = false;
        mjw2.afs = this.GUID;
        mjw2.eer = this.eto();
        mjw2.blhz = 2;
        this.MessageDelegator.aaa(mjw2);
    }

    private nfj axc(int n) {
        assert (this.mfo != null);
        int n2 = this.mfo.length;
        for (int i = 0; i < n2; ++i) {
            if (this.mfo[i].jrv != n) continue;
            return this.mfo[i];
        }
        return null;
    }

    private void aaa(msf msf2) {
        int n = msf2.bndu;
        switch (n) {
            case 1: {
                nfj nfj2 = this.axc(msf2.bndv);
                if (nfj2 == null) {
                    return;
                }
                this.mgx.aab(this.axc(nfj2.jrv + 1));
                break;
            }
            case 2: {
                break;
            }
            case 4: {
                break;
            }
            default: {
                return;
            }
        }
    }
}

