// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cub
extends fpw {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 22785: {
                this.a((cfw)sFMessageBase);
                break;
            }
            case 22786: {
                this.a((fky)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fky fky2) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFAnnotationManagerServer", "handleAnnotationRemoveMessage() MessageDelegator == null");
            return;
        }
        fnn fnn2 = (fnn)this.MessageDelegator.a(22788, fky2.alC(), fky2.cC());
        fnn2.bu = fky2.bu;
        fnn2.gjr = new igf[1];
        fnn2.gjr[0] = this.ue(fky2.ggu);
        if (fnn2.gjr[0] != null) {
            fnn2.TQ = 3;
        } else {
            fnn2.gjr = null;
            fnn2.TQ = 5;
        }
        this.MessageDelegator.w(fnn2);
    }

    private void a(cfw cfw2) {
        boolean bl2 = true;
        if (cfw2.bD == null) {
            bl2 = false;
        } else if (cfw2.ResourceType <= 0) {
            bl2 = false;
        } else if (cfw2.Position == null) {
            bl2 = false;
        } else if (cfw2.dCB && this.aSS() >= 60) {
            bl2 = false;
        }
        fnn fnn2 = (fnn)this.MessageDelegator.a(22788, cfw2.alC(), cfw2.cC());
        fnn2.bu = cfw2.bu;
        if (bl2) {
            int n2 = this.a(0, cfw2.bD, cfw2.ResourceType, cfw2.Position, cfw2.dCB);
            if (n2 != 0) {
                fnn2.TQ = 2;
                igf igf2 = (igf)this.gmG.get(n2);
                fnn2.gjr = new igf[]{igf2};
                jis jis2 = (jis)this.MessageDelegator.br(new SFGUID(this.getGUID().getNodeID(), this.getGUID().getObjectSpaceGUID(), 50));
                if (jis2 == null) {
                    assert (false);
                } else {
                    jis2.b(this.aSR());
                }
            } else {
                fnn2.TQ = 4;
            }
        } else {
            fnn2.TQ = 4;
        }
        this.MessageDelegator.w(fnn2);
    }

    public void a(igf[] igfArray) {
        assert (this.gmG == null);
        if (igfArray == null) {
            return;
        }
        int n2 = igfArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(igfArray[i2].ID, igfArray[i2].bD, igfArray[i2].ResourceType, igfArray[i2].Position, igfArray[i2].dCB);
        }
    }

    private void e(igf igf2) {
        gsy gsy2 = (gsy)this.MessageDelegator.a(12052, this.GUID, bvd.cVY);
        gsy2.aGI = 1;
        gsy2.ggu = igf2.ID;
        gsy2.Position = igf2.Position;
        gsy2.ResourceType = igf2.ResourceType;
        gsy2.bD = igf2.bD;
        gsy2.dCB = igf2.dCB;
        this.MessageDelegator.w(gsy2);
    }

    private void mo(int n2) {
        gsy gsy2 = (gsy)this.MessageDelegator.a(12052, this.GUID, bvd.cVY);
        gsy2.aGI = 4;
        gsy2.ggu = n2;
        gsy2.Position = new SFVector3(0.0f, 0.0f, 0.0f);
        gsy2.bD = "";
        this.MessageDelegator.w(gsy2);
    }

    @Override
    protected void a(igf igf2) {
        this.e(igf2);
    }

    @Override
    protected void b(igf igf2) {
        this.mo(igf2.ID);
    }
}

