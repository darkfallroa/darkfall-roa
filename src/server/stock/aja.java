// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aja
extends eew {
    private SFVector3 aCl = new SFVector3();
    private SFGUID bp = null;
    private SFGUID aCm = null;
    public String aCn = null;
    private boolean aCo = false;
    private boolean aCp = false;

    public void l(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID2 == null) {
            this.cET = true;
            return;
        }
        super.B(sFGUID, sFGUID2);
        if (!this.aCp) {
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), sFGUID);
            ggn2.mP(true);
            ggn2.wb(66);
            this.MessageDelegator.w(ggn2);
        }
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        if (sFGUID2 == null) {
            this.cET = true;
            return;
        }
        super.b(sFGUID, sFGUID2, nArray, nArray2, list);
        if (!this.aCp) {
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), sFGUID);
            ggn2.mP(true);
            ggn2.wb(66);
            this.MessageDelegator.w(ggn2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                apm apm2 = (apm)sFMessageBase;
                this.bp = apm2.bp;
                this.aCm = apm2.aNP;
                this.aCp = true;
                if (this.bp == null) {
                    this.cET = true;
                    return;
                }
                djh djh2 = (djh)this.MessageDelegator.a(1028, this.getGUID(), this.bp);
                djh2.mP(true);
                this.MessageDelegator.w(djh2);
                break;
            }
            case 1028: {
                djh djh3 = (djh)sFMessageBase;
                this.aCl = djh3.Position;
                this.aCn = hip.cb(this.aCl);
                this.aCo = true;
                break;
            }
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                this.cET = true;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void a(eew eew2) {
        this.fhp = eew2.fhp;
        this.gQ = eew2.gQ;
        this.kV = eew2.kV;
        this.kW = eew2.kW;
        this.K = eew2.K;
        this.ank = eew2.ank;
        this.kS = eew2.kS;
        this.anl = eew2.anl;
        this.kX = eew2.anl;
        this.fhq = eew2.fhq;
        this.lv = eew2.lv;
        this.fhv = eew2.fhv;
        this.mz = eew2.mz;
        this.mB = eew2.mB;
        this.mA = eew2.mA;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public boolean xd() {
        return super.xd();
    }

    @Override
    public boolean xe() {
        return super.xe() && this.aCo && this.aCp;
    }

    public SFVector3 xf() {
        return this.aCl;
    }

    public void A(SFVector3 sFVector3) {
        this.aCl = sFVector3;
    }

    public SFGUID cp() {
        return this.bp;
    }

    public SFGUID xg() {
        return this.aCm;
    }
}

