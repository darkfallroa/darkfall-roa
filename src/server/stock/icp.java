// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class icp
extends jcm {
    private Map gbC = kvs.cgz();
    private Map iKw = kvs.cgz();
    private Map iKx = kvs.cgz();
    private int C = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 27137: {
                this.a((dfn)sFMessageBase);
                break;
            }
            case 27139: {
                this.a((hjf)sFMessageBase);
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

    private void a(dfn dfn2) {
        assert (dfn2.br() > 0);
        if (dfn2.acQ() != null) assert (dfn2.acP());
        this.iKx.put(this.C, dfn2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = dfn2.acQ() == null ? this.GUID : dfn2.acQ();
        gzg2.ResourceType = dfn2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(hjf hjf2) {
        assert (hjf2.bT != null);
        jft jft2 = null;
        if (hjf2.isExternal()) {
            jft2 = (jft)this.iKw.remove(hjf2.aj());
            if (jft2 == null) {
                assert (false);
                return;
            }
        } else {
            jft2 = (jft)this.gbC.remove(hjf2.aj());
            if (jft2 == null) {
                assert (false);
                return;
            }
            this.MessageDelegator.bv(jft2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = jft2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(ejw ejw2) {
        dfn dfn2 = (dfn)this.iKx.remove(ejw2.ac());
        if (dfn2 == null) {
            dkh.c(5, "SFTrackFlagManagerServer", "handleTrackFlagRemoveMessage() Could not find SFTrackFlagCreateRequestMessage");
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            dkh.c(5, "SFTrackFlagManagerServer", "handleResourceCreateResponse() Could not create TrackFlag: " + hsj.bvJ().getName(dfn2.ResourceType));
            if (dfn2.acP()) {
                this.a(dfn2, null);
            }
            return;
        }
        if (!(ejw2.aDe instanceof jft)) {
            // empty if block
        }
        assert (ejw2.aDe instanceof jft);
        jft jft2 = (jft)ejw2.aDe;
        this.a(jft2, dfn2);
        if (dfn2.acP()) {
            this.a(dfn2, jft2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = jft2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(dfn dfn2, jft jft2) {
        hwd hwd2 = (hwd)this.MessageDelegator.a(27138, this.getGUID(), dfn2.cC());
        this.MessageDelegator.a(dfn2, hwd2);
        if (jft2 != null) {
            hwd2.c(jft2.getGUID());
            hwd2.d(jft2);
        } else {
            hwd2.c(null);
            hwd2.d(null);
        }
        this.MessageDelegator.w(hwd2);
    }

    private void a(jft jft2, dfn dfn2) {
        bdf bdf2 = jft2.bu();
        if (bdf2 == null) {
            bdf2 = jft2.bbb();
            jft2.b(bdf2);
        }
        bdf2.setPosition(dfn2.getPosition());
        bdf2.setRotation(dfn2.getRotation());
        jft2.bu().setPosition(dfn2.getPosition());
        jft2.bu().setRotation(dfn2.getRotation());
        if (dfn2.acQ() == null) {
            this.MessageDelegator.a(jft2);
            jft2.jo();
            this.gbC.put(jft2.getGUID(), jft2);
        } else {
            this.iKw.put(jft2.getGUID(), jft2);
        }
    }
}

