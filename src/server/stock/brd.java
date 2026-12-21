// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class brd
extends eyg {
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
            case 25857: {
                this.a((eyy)sFMessageBase);
                break;
            }
            case 25859: {
                this.a((bxo)sFMessageBase);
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

    private void a(eyy eyy2) {
        assert (eyy2.br() > 0);
        if (eyy2.acQ() != null) assert (eyy2.acP());
        this.cMX.put(this.C, eyy2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = eyy2.acQ() == null ? this.GUID : eyy2.acQ();
        gzg2.ResourceType = eyy2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(bxo bxo2) {
        assert (bxo2.blE != null);
        enx enx2 = null;
        if (bxo2.isExternal()) {
            enx2 = (enx)this.cMW.remove(bxo2.FH());
            if (enx2 == null) {
                return;
            }
        } else {
            enx2 = (enx)this.cMV.remove(bxo2.FH());
            if (enx2 == null) {
                return;
            }
            this.MessageDelegator.bv(enx2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = enx2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(ejw ejw2) {
        eyy eyy2 = (eyy)this.cMX.remove(ejw2.ac());
        if (eyy2 == null) {
            dkh.c(5, "SFLocalStorageObjectManagerServer", "handleResourceCreateResponse() Could not find CreateMessage");
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            dkh.c(5, "SFLocalStorageObjectManagerServer", "handleResourceCreateResponse() Could not create LSO");
            if (eyy2.acP()) {
                this.a(eyy2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof jvb);
        jvb jvb2 = (jvb)ejw2.aDe;
        this.a(jvb2, eyy2);
        if (eyy2.acP()) {
            this.a(eyy2, jvb2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = jvb2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(eyy eyy2, jvb jvb2) {
        avy avy2 = (avy)this.MessageDelegator.a(25858, this.getGUID(), eyy2.cC());
        this.MessageDelegator.a(eyy2, avy2);
        if (jvb2 != null) {
            avy2.ca(jvb2.getGUID());
            avy2.a(jvb2);
        } else {
            avy2.ca(null);
            avy2.a(null);
        }
        this.MessageDelegator.w(avy2);
    }

    private void a(jvb jvb2, eyy eyy2) {
        bdf bdf2 = jvb2.bbb();
        jvb2.b(bdf2);
        bdf2.setPosition(eyy2.getPosition());
        bdf2.setRotation(eyy2.getRotation());
        jvb2.bu().setPosition(eyy2.getPosition());
        jvb2.bu().setRotation(eyy2.getRotation());
        if (eyy2.acQ() == null) {
            this.MessageDelegator.a(jvb2);
            this.cMV.put(jvb2.getGUID(), jvb2);
        } else {
            this.cMW.put(jvb2.getGUID(), jvb2);
        }
        if (lft.JS(jvb2.br())) {
            ieb ieb2 = (ieb)jvb2;
            ieb2.bBS();
        }
    }
}

