// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class beq
extends esw {
    private static final boolean bX = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8710: {
                assert (false);
                break;
            }
            case 22274: {
                this.a((fvl)sFMessageBase);
                break;
            }
            case 22273: {
                this.a((edu)sFMessageBase);
                break;
            }
            case 22275: {
                this.a((bzz)sFMessageBase);
                break;
            }
            case 22276: {
                this.a((jfo)sFMessageBase);
                break;
            }
            case 22277: {
                this.a((bz)sFMessageBase);
                break;
            }
            case 22278: {
                this.a((dup)sFMessageBase);
                break;
            }
            case 22279: {
                this.a((pq)sFMessageBase);
                break;
            }
            case 22280: {
                this.a((ltq)sFMessageBase);
                break;
            }
            case 22281: {
                this.a((fed)sFMessageBase);
                break;
            }
        }
    }

    private void a(dup dup2) {
        String string = "xml-files/server/city/" + dup2.aHa;
        iqx iqx2 = (iqx)this.MessageDelegator.a(11521, this.GUID, bvd.cUQ);
        iqx2.aL(string);
        iqx2.mo(false);
        iqx2.ip(dup2.cC());
        this.MessageDelegator.w(iqx2);
    }

    private void a(pq pq2) {
        iwz iwz2 = (iwz)this.MessageDelegator.a(24321, this.getGUID(), bvd.cWL);
        iwz2.ezq = pq2.KJ;
        this.MessageDelegator.w(iwz2);
    }

    private void a(ltq ltq2) {
        hss hss2 = (hss)this.MessageDelegator.a(24833, this.getGUID(), bvd.cWN);
        hss2.iyy = ltq2.iyy;
        this.MessageDelegator.w(hss2);
    }

    private void a(fed fed2) {
        fdf fdf2 = (fdf)this.MessageDelegator.a(25601, this.getGUID(), bvd.cWQ);
        fdf2.eHW = fed2.eHW;
        this.MessageDelegator.w(fdf2);
    }

    private void a(jfo jfo2) {
        glq glq2 = (glq)this.MessageDelegator.a(19201, this.GUID, bvd.cWD);
        glq2.setPosition(jfo2.Position);
        glq2.setRotation(new jei(jfo2.Rotation));
        int n2 = hsj.bvJ().getType(jfo2.Filename);
        assert (n2 != -1);
        glq2.S(n2);
        this.MessageDelegator.w(glq2);
    }

    private void a(bz bz2) {
        fyj fyj2 = (fyj)this.MessageDelegator.a(23041, this.GUID, bvd.cWH);
        fyj2.gZv = bz2.Position;
        fyj2.gZw = new jei(bz2.Rotation);
        fyj2.gZy = bz2.DisplayName;
        fyj2.gZz = bz2.dc;
        fyj2.db = bz2.db;
        fyj2.gZx = bz2.da;
        int n2 = hsj.bvJ().getType(bz2.ResourceName);
        assert (n2 != -1);
        fyj2.gZA = n2;
        this.MessageDelegator.w(fyj2);
    }

    private void a(bzz bzz2) {
        int n2 = hsj.bvJ().getType(bzz2.Filename);
        assert (n2 > 0);
        jjb jjb2 = (jjb)this.MessageDelegator.a(17411, this.GUID, bvd.cWz);
        jjb2.qo = bzz2.Name;
        jjb2.ResourceType = n2;
        jjb2.Position = bzz2.Position;
        jjb2.Rotation = new jei(bzz2.Rotation);
        this.MessageDelegator.w(jjb2);
    }

    private void a(edu edu2) {
        lnk lnk2 = (lnk)this.MessageDelegator.a(20225, this.GUID, bvd.cWF);
        lnk2.rR(edu2.Filename);
        lnk2.setPosition(edu2.Position);
        lnk2.setRotation(new jei(edu2.Rotation));
        lnk2.pa(true);
        this.MessageDelegator.w(lnk2);
    }

    private void a(fvl fvl2) {
    }
}

