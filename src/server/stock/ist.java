// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class ist
extends ahs {
    private Map jfG = kvs.cgz();
    private Map jfH = kvs.cgz();
    private Map jfI = kvs.cgz();
    private int C = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23809: {
                this.a((don)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 23811: {
                this.a((djc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(don don2) {
        assert (don2.br() > 0);
        if (don2.acQ() != null) assert (don2.acP());
        this.jfI.put(new Integer(this.C), don2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = don2.acQ() == null ? this.GUID : don2.acQ();
        gzg2.ResourceType = don2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(ejw ejw2) {
        don don2 = (don)this.jfI.remove(ejw2.ac());
        if (don2 == null) {
            dkh.c(5, "SFHouseManagerServer", "handleResourceCreateResponse() Could not find housecreatemessage");
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            if (don2.acP()) {
                this.a(don2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof fxj);
        fxj fxj2 = (fxj)ejw2.aDe;
        this.a(fxj2, don2);
        if (don2.acP()) {
            this.a(don2, fxj2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = fxj2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(djc djc2) {
        assert (djc2.aqk() != null);
        fxj fxj2 = null;
        if (djc2.dGZ) {
            fxj2 = (fxj)this.jfH.remove(djc2.aqk());
            if (fxj2 == null) {
                assert (false);
                return;
            }
        } else {
            fxj2 = (fxj)this.jfG.remove(djc2.aqk());
            if (fxj2 == null) {
                return;
            }
            this.MessageDelegator.bv(fxj2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = fxj2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(don don2, fxj fxj2) {
        fyw fyw2 = (fyw)this.MessageDelegator.a(23810, this.getGUID(), don2.cC());
        this.MessageDelegator.a(don2, fyw2);
        if (fxj2 != null) {
            fyw2.fu(fxj2.getGUID());
            fyw2.a(fxj2);
        } else {
            fyw2.fu(null);
            fyw2.a(null);
        }
        this.MessageDelegator.w(fyw2);
    }

    private void a(fxj fxj2, don don2) {
        bdf bdf2 = fxj2.bbb();
        fxj2.b(bdf2);
        bdf2.setPosition(don2.getPosition());
        bdf2.setRotation(don2.getRotation());
        fxj2.bu().setPosition(don2.getPosition());
        fxj2.bu().setRotation(don2.getRotation());
        if (don2.acQ() == null) {
            this.MessageDelegator.a(fxj2);
            this.jfG.put(fxj2.getGUID(), fxj2);
        } else {
            this.jfH.put(fxj2.getGUID(), fxj2);
        }
    }
}

