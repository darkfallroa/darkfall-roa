// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class epa
extends esw {
    protected SFFunctionConstants$FunctionObjectTypes fuB = null;
    protected bgm fuC = null;
    protected static dux Oz = hsj.bvH();
    protected static dux Xl = hsj.bvK();
    protected static dux ResourceTree = hsj.bvJ();

    public void a(bgm bgm2) {
        this.fuC = bgm2;
    }

    public void a(int n2, ayz ayz2) {
    }

    public final String ajl() {
        return this.fuB.name();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9218: {
                this.aec();
                break;
            }
            case 9220: {
                this.a((afs)sFMessageBase);
                break;
            }
            case 11034: {
                this.d((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void a(afs afs2) {
    }

    protected void aec() {
    }

    protected void b(int n2, int n3, SFGUID sFGUID, SFGUID sFGUID2) {
        dkh.c(5, "SFFunctionObject", "handleSendingErrorMessage() ErrorType='" + lpv.LD(n2) + "'");
        dkh.c(5, "SFFunctionObject", "handleSendingErrorMessage() MsgType=" + n3 + " FailedFromGUID=" + sFGUID + " FailedToGUID=" + sFGUID2);
    }

    private void d(lpv lpv2) {
        if (lpv2.aXI <= 0) {
            return;
        }
        if (lpv2.lqO <= 0) {
            return;
        }
        if (lpv2.lqQ == null) {
            return;
        }
        if (lpv2.lqR == null) {
            return;
        }
        this.b(lpv2.aXI, lpv2.lqO, lpv2.lqQ, lpv2.lqR);
    }

    protected final String a(SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes, int n2) {
        return "xml-files/server/functionobject/" + sFFunctionConstants$FunctionObjectTypes.name() + "_" + Oz.getName(n2) + ".xml";
    }

    protected final buk g(SFGUID sFGUID, int n2) {
        cex cex2 = (cex)hsj.bvJ().pi(n2);
        assert (cex2 != null);
        int n3 = lft.Jm(n2);
        float f2 = lft.yb(n2);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL((float)n3 * f2);
        buk buk2 = new buk();
        buk2.setGUID(sFGUID);
        buk2.S(n2);
        buk2.aa(n3);
        buk2.a(cex2.zr());
        buk2.c((dsy)efr2);
        return buk2;
    }

    protected final buk g(gcu gcu2) {
        cex cex2 = (cex)hsj.bvJ().pi(gcu2.br());
        assert (cex2 != null);
        efr efr2 = gcu2.aup().jt(1104);
        if (efr2 == null) {
            dkh.c(5, "SFFunctionObject", "createInventoryItem() Resource '" + cex2.getName() + "' has no defined 'Weight' attribute.");
            return null;
        }
        buk buk2 = new buk();
        buk2.setGUID(gcu2.getGUID());
        buk2.S(gcu2.br());
        buk2.aa(gcu2.eo());
        buk2.a(cex2.zr());
        buk2.c(efr2.FF());
        return buk2;
    }

    protected final efr c(int n2, dsy[] dsyArray) {
        dsy dsy2 = null;
        for (int i2 = 0; i2 < dsyArray.length; ++i2) {
            dsy2 = dsyArray[i2];
            if (dsy2 == null || dsy2.getType() != n2) continue;
            if (dsy2.getDataType() != 2) {
                return null;
            }
            return (efr)dsy2;
        }
        return null;
    }

    protected final SFGUID gi(SFGUID sFGUID) {
        kof kof2 = this.MessageDelegator.br(sFGUID);
        if (kof2 instanceof kna) {
            return sFGUID;
        }
        if (kof2 instanceof asd) {
            asd asd2 = (asd)kof2;
            return asd2.CP().eR().rK().getGUID();
        }
        if (kof2 instanceof drx) {
            drx drx2 = (drx)kof2;
            return drx2.eR().rK().getGUID();
        }
        if (kof2 instanceof hty) {
            hty hty2 = (hty)kof2;
            return hty2.eR().rK().getGUID();
        }
        dkh.c(5, "SFFunctionObject", "getInventoryGUID() Invalid objectype found: " + kof2.getClass().getName());
        return null;
    }

    protected final kof br(SFGUID sFGUID) {
        return ((guv)this.MessageDelegator).br(sFGUID);
    }

    protected final int gj(SFGUID sFGUID) {
        kof kof2 = this.MessageDelegator.br(sFGUID);
        if (kof2 instanceof kna) {
            return ((kna)kof2).aKg().br();
        }
        if (kof2 instanceof drx) {
            drx drx2 = (drx)kof2;
            return drx2.br();
        }
        if (kof2 instanceof hty) {
            hty hty2 = (hty)kof2;
            return hty2.br();
        }
        return -1;
    }

    protected final jis gk(SFGUID sFGUID) {
        kof kof2 = this.MessageDelegator.br(sFGUID);
        if (kof2 instanceof drx) {
            drx drx2 = (drx)kof2;
            return drx2.Kw();
        }
        return null;
    }

    protected final String u(int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append("'");
            stringBuilder.append(ResourceTree.getName(nArray[i2]));
            stringBuilder.append("'");
            if (i2 >= nArray.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    protected final boolean c(int n2, int[] nArray) {
        assert (n2 >= 0);
        assert (nArray != null);
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(n2, nArray[i2])) continue;
            return true;
        }
        return false;
    }

    protected final boolean bw(float f2) {
        float f3 = lbh.ckg().nextFloat();
        return f3 <= f2;
    }

    protected final void aAC() {
        this.fuC.a(this);
    }

    protected final float fI(float f2) {
        int n2 = (int)(f2 * 2.0f);
        return (float)n2 / 2.0f;
    }

    protected final boolean a(SFGUID sFGUID, int n2, int[] nArray) {
        assert (sFGUID != null);
        assert (nArray != null);
        if (n2 <= 0) {
            return true;
        }
        if (sFGUID.equals(bvd.cVR)) {
            return true;
        }
        if (!this.c(n2, nArray)) {
            return true;
        }
        if (hip.bqA()) {
            if (sFGUID.getNodeID() == 7000) {
                return true;
            }
            if (sFGUID.getNodeID() == 1024) {
                return true;
            }
        }
        return false;
    }

    protected final void e(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = bvd.dO(sFGUID);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID2);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray != null && hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    protected final void a(ayz ayz2, boolean bl2) {
        assert (ayz2 != null);
        aw aw2 = (aw)this.MessageDelegator.a(9219, this.GUID, ayz2.cC());
        aw2.bu = ayz2.bu;
        aw2.bt = ayz2.bt;
        aw2.bs = bl2;
        this.MessageDelegator.w(aw2);
    }

    protected final void a(ayz ayz2, boolean bl2, SFGUID sFGUID) {
        assert (ayz2 != null);
        aw aw2 = (aw)this.MessageDelegator.a(9219, this.GUID, ayz2.cC());
        aw2.bu = ayz2.bu;
        aw2.bt = ayz2.bt;
        aw2.bs = bl2;
        aw2.TargetObjectGUID = sFGUID;
        this.MessageDelegator.w(aw2);
    }

    protected final void a(SFGUID sFGUID, ayz ayz2, boolean bl2, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (ayz2 != null);
        aw aw2 = (aw)this.MessageDelegator.a(9219, this.GUID, sFGUID);
        aw2.bu = ayz2.bu;
        aw2.bt = ayz2.bt;
        aw2.bs = bl2;
        aw2.TargetObjectGUID = sFGUID2;
        this.MessageDelegator.w(aw2);
    }

    protected final void a(SFGUID sFGUID, bxz bxz2) {
        this.a(sFGUID, true, new igd[]{bxz2});
    }

    protected final void a(SFGUID sFGUID, boolean bl2, igd[] igdArray) {
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, sFGUID);
        knr2.hXf = bl2;
        knr2.kCX = igdArray;
        this.MessageDelegator.w(knr2);
    }

    protected final void a(SFGUID sFGUID, int[] nArray) {
        this.b(sFGUID, -1, nArray);
    }

    protected final void a(SFGUID sFGUID, dsr dsr2, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (dsr2 != null);
        brq brq2 = (brq)this.MessageDelegator.a(1041, this.GUID, sFGUID);
        brq2.cNN = dsr2;
        brq2.SourcePosition = sFVector3;
        this.MessageDelegator.w(brq2);
    }

    protected final void b(SFGUID sFGUID, int n2, int[] nArray) {
        klv klv2 = (klv)this.MessageDelegator.a(5633, this.GUID, sFGUID);
        klv2.j(n2);
        klv2.kxj = 2;
        klv2.baa = nArray;
        this.MessageDelegator.w(klv2);
    }

    protected final void g(int n2, SFGUID sFGUID) {
        assert (n2 > 0);
        assert (sFGUID != null);
        this.b(-1, n2, sFGUID, 0);
    }

    protected final void c(int n2, int n3, SFGUID sFGUID) {
        assert (n2 > 0);
        assert (n3 > 0);
        assert (sFGUID != null);
        this.b(n2, n3, sFGUID, 0);
    }

    protected final void b(int n2, int n3, SFGUID sFGUID, int n4) {
        assert (n3 > 0);
        assert (sFGUID != null);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.GUID, bvd.cXv);
        gzg2.bu = n2;
        gzg2.ResourceType = n3;
        gzg2.aJF = 1;
        gzg2.UG = sFGUID;
        gzg2.jW = n4;
        this.MessageDelegator.w(gzg2);
    }

    protected final void cN(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = bvd.dO(sFGUID);
        dvs dvs2 = (dvs)this.MessageDelegator.a(11050, this.GUID, sFGUID2);
        this.MessageDelegator.w(dvs2);
    }

    protected final void b(gkl gkl2) {
        assert (gkl2 != null);
        jef jef2 = (jef)this.MessageDelegator.a(11265, this.GUID, bvd.cZk);
        jef2.cFw = gkl2;
        this.MessageDelegator.d(jef2);
    }
}

