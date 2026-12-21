// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class lpo
extends kft {
    private Map lqs = kvs.cgz();
    private Map lqt = kvs.cgz();
    private Map lqu = kvs.cgz();
    private int C = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19457: {
                this.a((hyl)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 19459: {
                this.a((cjx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hyl hyl2) {
        assert (hyl2.br() > 0);
        if (hyl2.acQ() != null) assert (hyl2.acP());
        this.lqu.put(new Integer(this.C), hyl2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = hyl2.acQ() == null ? this.GUID : hyl2.acQ();
        gzg2.ResourceType = hyl2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(ejw ejw2) {
        hyl hyl2 = (hyl)this.lqu.remove(ejw2.ac());
        if (hyl2 == null) {
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            if (hyl2.acP()) {
                this.a(hyl2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof fwj);
        fwj fwj2 = (fwj)ejw2.aDe;
        this.a(fwj2, hyl2);
        if (hyl2.acP()) {
            this.a(hyl2, fwj2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = fwj2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(hyl hyl2, fwj fwj2) {
        hgk hgk2 = (hgk)this.MessageDelegator.a(19458, this.getGUID(), hyl2.cC());
        this.MessageDelegator.a(hyl2, hgk2);
        if (fwj2 != null) {
            hgk2.aw(fwj2.getGUID());
            hgk2.d(fwj2);
        } else {
            hgk2.d(null);
            hgk2.aw(null);
        }
        this.MessageDelegator.w(hgk2);
    }

    private void a(fwj fwj2, hyl hyl2) {
        bdf bdf2 = fwj2.bbb();
        fwj2.b(bdf2);
        bdf2.setPosition(hyl2.getPosition());
        bdf2.setRotation(hyl2.getRotation());
        fwj2.bu().setPosition(hyl2.getPosition());
        fwj2.bu().setRotation(hyl2.getRotation());
        if (hyl2.acQ() == null) {
            this.MessageDelegator.a(fwj2);
            fwj2.jo();
            this.lqs.put(fwj2.getGUID(), fwj2);
        } else {
            this.lqt.put(fwj2.getGUID(), fwj2);
        }
    }

    private void a(cjx cjx2) {
        assert (cjx2.pR() != null);
        fwj fwj2 = null;
        if (cjx2.aey()) {
            fwj2 = (fwj)this.lqt.remove(cjx2.pR());
            if (fwj2 == null) {
                return;
            }
        } else {
            fwj2 = (fwj)this.lqs.remove(cjx2.pR());
            if (fwj2 == null) {
                return;
            }
            this.MessageDelegator.bv(fwj2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = fwj2.br();
        this.MessageDelegator.w(dct2);
    }
}

