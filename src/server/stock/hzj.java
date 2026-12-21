// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class hzj
extends klo {
    private Map cKb = kvs.cgz();
    private Map iGR = kvs.cgz();
    private Map iGS = kvs.cgz();
    private int C = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24065: {
                this.a((isj)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 24067: {
                this.a((euy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(isj isj2) {
        assert (isj2.br() > 0);
        if (isj2.acQ() != null) assert (isj2.acP());
        this.iGS.put(new Integer(this.C), isj2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = isj2.acQ() == null ? this.GUID : isj2.acQ();
        gzg2.ResourceType = isj2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(ejw ejw2) {
        isj isj2 = (isj)this.iGS.remove(ejw2.ac());
        if (isj2 == null) {
            dkh.c(5, "SFControlPointManagerServer", "handleResourceCreateResponse() Could not find controlpointcreatemssage");
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            dkh.c(5, "SFControlPointManagerServer", "handleResourceCreateResponse() Could not create controlpoint");
            if (isj2.acP()) {
                this.a(isj2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof mar);
        mar mar2 = (mar)ejw2.aDe;
        this.a(mar2, isj2);
        if (isj2.acP()) {
            this.a(isj2, mar2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = mar2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(isj isj2, mar mar2) {
        krl krl2 = (krl)this.MessageDelegator.a(24066, this.getGUID(), isj2.cC());
        this.MessageDelegator.a(isj2, krl2);
        if (mar2 != null) {
            krl2.gq(mar2.getGUID());
            krl2.a(mar2);
        } else {
            krl2.gq(null);
            krl2.a(null);
        }
        this.MessageDelegator.w(krl2);
    }

    private void a(mar mar2, isj isj2) {
        bdf bdf2 = mar2.bbb();
        mar2.b(bdf2);
        bdf2.setPosition(isj2.getPosition());
        bdf2.setRotation(isj2.getRotation());
        mar2.bu().setPosition(isj2.getPosition());
        mar2.bu().setRotation(isj2.getRotation());
        if (isj2.acQ() == null) {
            this.MessageDelegator.a(mar2);
            this.cKb.put(mar2.getGUID(), mar2);
        } else {
            this.iGR.put(mar2.getGUID(), mar2);
        }
    }

    private void a(euy euy2) {
        assert (euy2.aIA() != null);
        mar mar2 = null;
        if (euy2.isExternal()) {
            mar2 = (mar)this.iGR.remove(euy2.aIA());
            if (mar2 == null) {
                return;
            }
        } else {
            mar2 = (mar)this.cKb.remove(euy2.aIA());
            if (mar2 == null) {
                return;
            }
            this.MessageDelegator.bv(mar2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = mar2.br();
        this.MessageDelegator.w(dct2);
    }
}

