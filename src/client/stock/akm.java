// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;

public class akm
extends akl
implements dxe {
    private SFObjectSpaceManager ekq = null;
    private List ekr = ner.rzj();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11029: {
                break;
            }
            case 11032: {
                this.aaa((gzf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void bgf() {
        if (this.ekr.isEmpty()) {
            return;
        }
        SFMessageBase sFMessageBase = null;
        int n = this.ekr.size();
        for (int i = 0; i < n; ++i) {
            sFMessageBase = (SFMessageBase)this.ekr.get(i);
            this.ekq.abc(sFMessageBase);
        }
        this.ekr.clear();
    }

    @Override
    protected void aaa(gzf gzf2) {
        super.aaa(gzf2);
        if ((gzf2.lpi() & 4) > 0) {
            // empty if block
        }
    }

    private SFMessageBase aae(SFMessageBase sFMessageBase) {
        if (sFMessageBase.ess().getNodeID() == this.GUID.getNodeID()) {
            return sFMessageBase;
        }
        switch (sFMessageBase.kor()) {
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
            case 8010: 
            case 8011: 
            case 8195: 
            case 8199: 
            case 8200: 
            case 11521: 
            case 12806: 
            case 12822: 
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

    private int ahv(int n) {
        int n2 = -1;
        int n3 = this.ekr.size();
        for (int i = 0; i < n3; ++i) {
            SFMessageBase sFMessageBase = (SFMessageBase)this.ekr.get(i);
            if (sFMessageBase.kor() != n) continue;
            return i;
        }
        return n2;
    }

    @Override
    public SFMessageBase aaf(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public SFMessageBase aag(SFMessageBase sFMessageBase) {
        return this.aae(sFMessageBase);
    }

    @Override
    public boolean aab(SFObject sFObject) {
        return true;
    }

    @Override
    public void aac(SFObject sFObject) {
    }

    @Override
    public void aad(SFObject sFObject) {
    }

    @Override
    public boolean aae(SFObject sFObject) {
        return true;
    }

    @Override
    public void aab(dxg dxg2) {
        this.ekq = dxg2.kbs();
    }
}

