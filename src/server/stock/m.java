// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class m
extends bdm {
    private Map v = kvs.cgz();
    private Map w = kvs.cgz();
    private Map A = kvs.cgz();
    private int C = 1;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24577: {
                this.a((hoa)sFMessageBase);
                break;
            }
            case 24579: {
                this.a((bcl)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hoa hoa2) {
        assert (hoa2.br() > 0);
        if (hoa2.acQ() != null) assert (hoa2.acP());
        this.A.put(new Integer(this.C), hoa2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = hoa2.acQ() == null ? this.GUID : hoa2.acQ();
        gzg2.ResourceType = hoa2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(bcl bcl2) {
        assert (bcl2.IP() != null);
        htk htk2 = null;
        if (bcl2.bxO) {
            htk2 = (htk)this.w.remove(bcl2.IP());
            if (htk2 == null) {
                assert (false);
                return;
            }
        } else {
            htk2 = (htk)this.v.remove(bcl2.IP());
            if (htk2 == null) {
                assert (false);
                return;
            }
            this.MessageDelegator.bv(htk2.getGUID());
        }
    }

    private void a(ejw ejw2) {
        hoa hoa2 = (hoa)this.A.remove(ejw2.ac());
        if (hoa2 == null) {
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            if (hoa2.acP()) {
                this.a(hoa2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof htk);
        htk htk2 = (htk)ejw2.aDe;
        this.a(htk2, hoa2);
        if (hoa2.acP()) {
            this.a(hoa2, htk2);
        }
    }

    private void a(hoa hoa2, htk htk2) {
        hvc hvc2 = (hvc)this.MessageDelegator.a(24578, this.getGUID(), hoa2.cC());
        this.MessageDelegator.a(hoa2, hvc2);
        if (htk2 != null) {
            hvc2.cF(htk2.getGUID());
            hvc2.a(htk2);
        } else {
            hvc2.cF(null);
            hvc2.a(null);
        }
        this.MessageDelegator.w(hvc2);
    }

    private void a(htk htk2, hoa hoa2) {
        bdf bdf2 = htk2.bbb();
        htk2.b(bdf2);
        bdf2.setPosition(hoa2.getPosition());
        bdf2.setRotation(hoa2.getRotation());
        htk2.bu().setPosition(hoa2.getPosition());
        htk2.bu().setRotation(hoa2.getRotation());
        if (hoa2.acQ() == null) {
            this.MessageDelegator.a(htk2);
            htk2.jo();
            this.v.put(htk2.getGUID(), htk2);
        } else {
            this.w.put(htk2.getGUID(), htk2);
        }
    }
}

