// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class dge
extends cfk {
    private Map cMV = kvs.cgz();
    private Map cMW = kvs.cgz();
    private Map cMX = kvs.cgz();
    private int C = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26113: {
                this.a((dkw)sFMessageBase);
                break;
            }
            case 26115: {
                this.a((eby)sFMessageBase);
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

    private void a(dkw dkw2) {
        assert (dkw2.br() > 0);
        if (dkw2.acQ() != null) assert (dkw2.acP());
        this.cMX.put(this.C, dkw2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = dkw2.acQ() == null ? this.GUID : dkw2.acQ();
        gzg2.ResourceType = dkw2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(eby eby2) {
        assert (eby2.kp != null);
        gfp gfp2 = null;
        if (eby2.isExternal()) {
            gfp2 = (gfp)this.cMW.remove(eby2.ahS());
            if (gfp2 == null) {
                return;
            }
        } else {
            gfp2 = (gfp)this.cMV.remove(eby2.ahS());
            if (gfp2 == null) {
                return;
            }
            this.MessageDelegator.bv(gfp2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = gfp2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(ejw ejw2) {
        dkw dkw2 = (dkw)this.cMX.remove(ejw2.ac());
        if (dkw2 == null) {
            dkh.c(5, "SFSlotMachineManagerServer", "handleResourceCreateResponse() Could not find CreateMessage");
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            dkh.c(5, "SFSlotMachineManagerServer", "handleResourceCreateResponse() Could not create Obj");
            if (dkw2.acP()) {
                this.a(dkw2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof gfp);
        gfp gfp2 = (gfp)ejw2.aDe;
        this.a(gfp2, dkw2);
        if (dkw2.acP()) {
            this.a(dkw2, gfp2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = gfp2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(dkw dkw2, gfp gfp2) {
        cne cne2 = (cne)this.MessageDelegator.a(26114, this.getGUID(), dkw2.cC());
        this.MessageDelegator.a(dkw2, cne2);
        if (gfp2 != null) {
            cne2.eF(gfp2.getGUID());
            cne2.a(gfp2);
        } else {
            cne2.eF(null);
            cne2.a(null);
        }
        this.MessageDelegator.w(cne2);
    }

    private void a(gfp gfp2, dkw dkw2) {
        bdf bdf2 = gfp2.bbb();
        gfp2.b(bdf2);
        bdf2.setPosition(dkw2.getPosition());
        bdf2.setRotation(dkw2.getRotation());
        gfp2.bu().setPosition(dkw2.getPosition());
        gfp2.bu().setRotation(dkw2.getRotation());
        if (dkw2.acQ() == null) {
            this.MessageDelegator.a(gfp2);
            this.cMV.put(gfp2.getGUID(), gfp2);
        } else {
            this.cMW.put(gfp2.getGUID(), gfp2);
        }
    }
}

