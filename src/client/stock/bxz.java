// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bxz
extends bvy {
    private fon nqs = null;
    private SFVector3 aak = null;
    private SFGUID dgi = null;
    private SFGUID den = null;

    public bxz() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CREATURE_SPAWNER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9237) {
            this.fdb();
            return;
        }
        this.nqs = (fon)foo2;
        if (this.nqs.ResourceType <= 0) {
            this.fdb();
            return;
        }
        if (!ResourceTree.adz(this.nqs.ResourceType, SFResourceConstants.ucl)) {
            this.fdb();
            return;
        }
        this.aak = this.nqs.aak == null ? this.aqe(foo2.SourceObjectGUID) : this.nqs.aak;
        this.fff();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13315: {
                this.aaa((eld)sFMessageBase);
                break;
            }
            case 2305: {
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 11017: {
                this.aaa((gxc)sFMessageBase);
                break;
            }
            case 11019: {
                this.aaa((gxg)sFMessageBase);
                break;
            }
            case 11027: {
                this.aaa((gvo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFVector3 aqe(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(sFGUID);
        if (sFObject == null) {
            return null;
        }
        return ((css)sFObject).gdz().gav();
    }

    private void aaa(eld eld2) {
        this.fdb();
    }

    private void aaa(euj euj2) {
    }

    private void aaa(gxc gxc2) {
        if (!gxc2.airk) {
            this.fdb();
            return;
        }
        this.dgi = gxc2.dgi;
        this.alf(this.nqs.DisplayName);
    }

    private void aaa(gvo gvo2) {
        assert (this.dgi.equals(gvo2.aej()));
        this.den = gvo2.ajyq;
        this.ffe();
    }

    private void aaa(gxg gxg2) {
        if (!gxg2.akau) {
            this.fdb();
            return;
        }
        this.ffd();
    }

    private void alf(String string) {
        assert (this.aak != null);
        assert (this.dgi != null);
        gwx gwx2 = (gwx)this.MessageDelegator.aap(11015, this.GUID, this.dgi);
        gwx2.akag = false;
        gwx2.dny = this.GUID;
        gwx2.drp = this.nqs.ResourceType;
        gwx2.aai = string;
        gwx2.ajra = this.aak;
        gwx2.akah = new nir();
        this.MessageDelegator.abd(gwx2);
    }

    private void ffd() {
        assert (this.dgi == null);
        gxb gxb2 = (gxb)this.MessageDelegator.aap(11016, this.GUID, net.boyx);
        gxb2.akar = 1;
        gxb2.akas = this.GUID;
        gxb2.dny = this.GUID;
        this.MessageDelegator.abd(gxb2);
    }

    private void ffe() {
        assert (this.dgi != null);
        gvp gvp2 = (gvp)this.MessageDelegator.aap(11028, this.GUID, this.dgi);
        this.MessageDelegator.abd(gvp2);
    }

    private void fff() {
        gxf gxf2 = (gxf)this.MessageDelegator.aap(11018, this.GUID, net.bozn);
        gxf2.eeq = this.GUID;
        gxf2.eeu = true;
        this.MessageDelegator.abc(gxf2);
    }

    private void abi(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        gzd gzd2 = (gzd)this.MessageDelegator.aap(11049, this.GUID, net.bozn);
        gzd2.afnn = 4;
        gzd2.eeq = sFGUID;
        gzd2.pdx = sFGUID2;
        this.MessageDelegator.abd(gzd2);
    }
}

