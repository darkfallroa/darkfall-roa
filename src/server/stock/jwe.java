// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class jwe
extends icg {
    private Map jSZ = kvs.cgz();
    private Map jTa = kvs.cgz();
    private Map jTb = kvs.cgz();
    private int C = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 20225: {
                this.a((lnk)sFMessageBase);
                break;
            }
            case 20227: {
                this.a((bzv)sFMessageBase);
                break;
            }
            case 11527: {
                this.a((fmo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lnk lnk2) {
        String string = "xml-files/server/vendor/vendors/";
        String string2 = string + lnk2.cnG();
        if (lnk2.acP()) assert (lnk2.acQ() != null);
        iqx iqx2 = (iqx)this.MessageDelegator.a(11521, this.getGUID(), bvd.cUQ);
        iqx2.aL(string2);
        iqx2.setPosition(lnk2.getPosition());
        iqx2.setRotation(lnk2.getRotation().bPb());
        iqx2.kh(this.getGUID());
        iqx2.j(this.C);
        iqx2.mp(lnk2.cnH());
        if (lnk2.acP()) {
            iqx2.aH(this.MessageDelegator.bk(lnk2.acQ()));
        } else {
            iqx2.aH(this.MessageDelegator.DT());
        }
        this.MessageDelegator.w(iqx2);
        this.jTb.put(new Integer(this.C), lnk2);
        ++this.C;
    }

    private void a(bzv bzv2) {
        assert (bzv2.aad() != null);
        jlu jlu2 = null;
        jlu2 = bzv2.aac() ? (jlu)this.jTa.remove(bzv2.aad()) : (jlu)this.jSZ.remove(bzv2.aad());
        if (jlu2 == null) {
            return;
        }
        this.c(jlu2);
    }

    private void a(fmo fmo2) {
        lnk lnk2 = (lnk)this.jTb.get(fmo2.bu);
        if (lnk2 == null) {
            return;
        }
        if (fmo2.ghI == null) {
            this.a(lnk2, null);
            return;
        }
        assert (fmo2.ghI instanceof jlu);
        jlu jlu2 = (jlu)fmo2.ghI;
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = jlu2.br();
        this.MessageDelegator.w(dct2);
        if (!lnk2.acP()) {
            this.jSZ.put(jlu2.getGUID(), jlu2);
        } else {
            this.jTa.put(jlu2.getGUID(), jlu2);
            this.a(lnk2, jlu2);
        }
    }

    private void a(lnk lnk2, jlu jlu2) {
        ebp ebp2 = (ebp)this.MessageDelegator.a(20226, this.getGUID(), lnk2.cC());
        this.MessageDelegator.a(lnk2, ebp2);
        if (jlu2 != null) {
            ebp2.dW(jlu2.getGUID());
            ebp2.a(jlu2);
        } else {
            ebp2.dW(null);
            ebp2.a(null);
        }
        this.MessageDelegator.w(ebp2);
    }

    private void c(jlu jlu2) {
        assert (jlu2 != null);
        if (jlu2.getGUID().getNodeID() != this.GUID.getNodeID()) {
            return;
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = jlu2.br();
        this.MessageDelegator.w(dct2);
        if (jlu2.getGUID().getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
            this.MessageDelegator.bv(jlu2.getGUID());
            return;
        }
        aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, jlu2.getGUID());
        this.MessageDelegator.w(aon2);
    }
}

