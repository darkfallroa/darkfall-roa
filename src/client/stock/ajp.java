// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class ajp
extends cgf {
    private static final boolean efc = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8710: {
                assert (false);
                break;
            }
            case 22274: {
                this.aaa((fju)sFMessageBase);
                break;
            }
            case 22273: {
                this.aaa((fjy)sFMessageBase);
                break;
            }
            case 22275: {
                this.aaa((fjo)sFMessageBase);
                break;
            }
            case 22276: {
                this.aaa((fjs)sFMessageBase);
                break;
            }
            case 22277: {
                this.aaa((fjw)sFMessageBase);
                break;
            }
            case 22283: {
                this.aaa((fjr)sFMessageBase);
                break;
            }
            case 22278: {
                this.aaa((fjp)sFMessageBase);
                break;
            }
            case 22279: {
                this.aaa((fjv)sFMessageBase);
                break;
            }
            case 22280: {
                this.aaa((fjq)sFMessageBase);
                break;
            }
            case 22281: {
                this.aaa((fjx)sFMessageBase);
                break;
            }
            case 22282: {
                this.aaa((fjt)sFMessageBase);
                break;
            }
        }
    }

    private void aaa(fjp fjp2) {
        String string = "xml-files/server/city/" + fjp2.kxo;
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.GUID, net.bowh);
        fxx2.avo(string);
        fxx2.axg(false);
        fxx2.bem(fjp2.aej());
        this.MessageDelegator.abd(fxx2);
    }

    private void aaa(fjv fjv2) {
        gkw gkw2 = (gkw)this.MessageDelegator.aap(24321, this.getGUID(), net.bpar);
        gkw2.szn = fjv2.ahnl;
        this.MessageDelegator.abd(gkw2);
    }

    private void aaa(fjq fjq2) {
        fmx fmx2 = (fmx)this.MessageDelegator.aap(24833, this.getGUID(), net.bpat);
        fmx2.ahnk = fjq2.ahnk;
        this.MessageDelegator.abd(fmx2);
    }

    private void aaa(fjx fjx2) {
        hch hch2 = (hch)this.MessageDelegator.aap(25601, this.getGUID(), net.bpba);
        hch2.ywl = fjx2.ywl;
        this.MessageDelegator.abd(hch2);
    }

    private void aaa(fjt fjt2) {
        gcl gcl2 = (gcl)this.MessageDelegator.aap(28929, this.GUID, net.bpai);
        gcl2.Position = fjt2.Position;
        gcl2.Name = fjt2.gql;
        gcl2.Radius = fjt2.Radius;
        this.MessageDelegator.abd(gcl2);
    }

    private void aaa(fjs fjs2) {
        fpg fpg2 = (fpg)this.MessageDelegator.aap(19201, this.GUID, net.bpag);
        fpg2.setPosition(fjs2.Position);
        fpg2.setRotation(new nir(fjs2.Rotation));
        int n = SFGamelogicInfo.sby().arm(fjs2.Filename);
        assert (n != -1);
        fpg2.aai(n);
        this.MessageDelegator.abd(fpg2);
    }

    private void aaa(fjw fjw2) {
        glg glg2 = (glg)this.MessageDelegator.aap(23041, this.GUID, net.bpam);
        glg2.aggx = fjw2.Position;
        glg2.ajgx = new nir(fjw2.Rotation);
        glg2.ajgz = fjw2.DisplayName;
        glg2.ajha = fjw2.oup;
        glg2.ouo = fjw2.ouo;
        glg2.ajgy = fjw2.oun;
        int n = SFGamelogicInfo.sby().arm(fjw2.ResourceName);
        assert (n != -1);
        glg2.aggy = n;
        this.MessageDelegator.abd(glg2);
    }

    private void aaa(fjr fjr2) {
        int n = SFGamelogicInfo.sby().arm(fjr2.ResourceName);
        assert (n != -1);
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdt)) {
            grt grt2 = (grt)this.MessageDelegator.aap(26113, this.GUID, net.bpbc);
            grt2.Position = fjr2.Position;
            grt2.Rotation = new nir(fjr2.Rotation);
            grt2.ResourceType = n;
            this.MessageDelegator.abd(grt2);
        }
    }

    private void aaa(fjo fjo2) {
        int n = SFGamelogicInfo.sby().arm(fjo2.Filename);
        assert (n > 0);
        eoq eoq2 = (eoq)this.MessageDelegator.aap(17411, this.GUID, net.bpaa);
        eoq2.gao = fjo2.Name;
        eoq2.ResourceType = n;
        eoq2.Position = fjo2.Position;
        eoq2.Rotation = new nir(fjo2.Rotation);
        this.MessageDelegator.abd(eoq2);
    }

    private void aaa(fjy fjy2) {
        hex hex2 = (hex)this.MessageDelegator.aap(20225, this.GUID, net.bpak);
        hex2.aws(fjy2.Filename);
        hex2.setPosition(fjy2.Position);
        hex2.setRotation(new nir(fjy2.Rotation));
        hex2.azk(true);
        this.MessageDelegator.abd(hex2);
    }

    private void aaa(fju fju2) {
    }
}

