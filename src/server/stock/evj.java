// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;

public class evj
extends fvq
implements arh {
    private SFObjectSpaceManager epH = null;
    private List fDr = kvs.cgy();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11029: {
                break;
            }
            case 11032: {
                this.a((jdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void xc() {
        if (this.fDr.isEmpty()) {
            return;
        }
        SFMessageBase sFMessageBase = null;
        int n2 = this.fDr.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            sFMessageBase = (SFMessageBase)this.fDr.get(i2);
            this.epH.d(sFMessageBase);
        }
        this.fDr.clear();
    }

    @Override
    protected void a(jdk jdk2) {
        super.a(jdk2);
        if ((jdk2.bOF() & 4) > 0) {
            // empty if block
        }
    }

    private SFMessageBase v(SFMessageBase sFMessageBase) {
        if (sFMessageBase.alC().getNodeID() == this.GUID.getNodeID()) {
            return sFMessageBase;
        }
        switch (sFMessageBase.caC()) {
            case 1042: 
            case 4617: 
            case 4618: 
            case 4620: 
            case 4627: 
            case 4873: 
            case 4874: 
            case 4879: 
            case 5122: 
            case 6403: 
            case 7959: 
            case 7960: 
            case 7969: 
            case 7985: 
            case 7999: 
            case 8195: 
            case 11521: 
            case 12805: 
            case 12821: 
            case 16643: 
            case 18440: 
            case 23553: 
            case 23562: {
                return sFMessageBase;
            }
            case 4619: {
                return sFMessageBase;
            }
            case 20482: 
            case 20483: {
                return sFMessageBase;
            }
            case 11010: {
                return sFMessageBase;
            }
        }
        return sFMessageBase;
    }

    private int rE(int n2) {
        int n3 = -1;
        int n4 = this.fDr.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            SFMessageBase sFMessageBase = (SFMessageBase)this.fDr.get(i2);
            if (sFMessageBase.caC() != n2) continue;
            return i2;
        }
        return n3;
    }

    @Override
    public SFMessageBase l(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public SFMessageBase m(SFMessageBase sFMessageBase) {
        return this.v(sFMessageBase);
    }

    @Override
    public boolean b(kof kof2) {
        return true;
    }

    @Override
    public void c(kof kof2) {
    }

    @Override
    public void d(kof kof2) {
    }

    @Override
    public boolean e(kof kof2) {
        return true;
    }

    @Override
    public void c(guv guv2) {
        this.epH = guv2.bkz();
    }
}

