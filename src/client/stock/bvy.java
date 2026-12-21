// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class bvy
extends cgf {
    protected SFFunctionConstants$FunctionObjectTypes njf = null;
    protected bvw njg = null;
    protected static SFListItemTree nht = SFGamelogicInfo.sbw();
    protected static SFListItemTree kps = SFGamelogicInfo.sbz();
    protected static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void aaa(bvw bvw2) {
        this.njg = bvw2;
    }

    public void aaa(int n, foo foo2) {
    }

    public final String fcz() {
        return this.njf.name();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9218: {
                this.fda();
                break;
            }
            case 9220: {
                this.aaa((foa)sFMessageBase);
                break;
            }
            case 11034: {
                this.aai((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void aaa(foa foa2) {
    }

    protected void fda() {
    }

    protected void aac(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        nhv.aav(5, "SFFunctionObject", "handleSendingErrorMessage() ErrorType='" + gxy.cuf(n) + "'");
        nhv.aav(5, "SFFunctionObject", "handleSendingErrorMessage() MsgType=" + n2 + " FailedFromGUID=" + String.valueOf(sFGUID) + " FailedToGUID=" + String.valueOf(sFGUID2));
    }

    private void aai(gxy gxy2) {
        if (gxy2.ahrv <= 0) {
            return;
        }
        if (gxy2.akci <= 0) {
            return;
        }
        if (gxy2.akck == null) {
            return;
        }
        if (gxy2.akcl == null) {
            return;
        }
        this.aac(gxy2.ahrv, gxy2.akci, gxy2.akck, gxy2.akcl);
    }

    protected final String aaa(SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes, int n) {
        return "xml-files/server/functionobject/" + sFFunctionConstants$FunctionObjectTypes.name() + "_" + nht.dww(n) + ".xml";
    }

    protected final cdi abf(SFGUID sFGUID, int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        assert (njb2 != null);
        int n2 = SFResourceConstants.brr(n);
        float f = SFResourceConstants.bcp(n);
        afu afu2 = new afu();
        afu2.setType(1104);
        afu2.aak((float)n2 * f);
        cdi cdi2 = new cdi();
        cdi2.ath(sFGUID);
        cdi2.aai(n);
        cdi2.akx(n2);
        cdi2.aac(njb2.fnn());
        cdi2.aag(afu2);
        return cdi2;
    }

    protected final cdi aag(SFPhysicalObject sFPhysicalObject) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(sFPhysicalObject.getResourceType());
        assert (njb2 != null);
        afu afu2 = sFPhysicalObject.gvx().adb(1104);
        if (afu2 == null) {
            nhv.aav(5, "SFFunctionObject", "createInventoryItem() Resource '" + njb2.getName() + "' has no defined 'Weight' attribute.");
            return null;
        }
        cdi cdi2 = new cdi();
        cdi2.ath(sFPhysicalObject.getGUID());
        cdi2.aai(sFPhysicalObject.getResourceType());
        cdi2.akx(sFPhysicalObject.gvv());
        cdi2.aac(njb2.fnn());
        cdi2.aag(afu2.ank());
        return cdi2;
    }

    protected final afu aaa(int n, afm[] afmArray) {
        afm afm2 = null;
        for (int i = 0; i < afmArray.length; ++i) {
            afm2 = afmArray[i];
            if (afm2 == null || afm2.getType() != n) continue;
            if (afm2.ane() != 2) {
                return null;
            }
            return (afu)afm2;
        }
        return null;
    }

    protected final SFGUID app(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.aad(sFGUID);
        if (sFObject instanceof cdb) {
            return sFGUID;
        }
        if (sFObject instanceof bnl) {
            bnl bnl2 = (bnl)sFObject;
            return bnl2.eek().hag().fgb().getGUID();
        }
        if (sFObject instanceof css) {
            css css2 = (css)sFObject;
            return css2.hag().fgb().getGUID();
        }
        if (sFObject instanceof cxj) {
            cxj cxj2 = (cxj)sFObject;
            return cxj2.hag().fgb().getGUID();
        }
        nhv.aav(5, "SFFunctionObject", "getInventoryGUID() Invalid objectype found: " + sFObject.getClass().getName());
        return null;
    }

    protected final SFObject apq(SFGUID sFGUID) {
        return ((dxg)this.MessageDelegator).aad(sFGUID);
    }

    protected final boolean aab(SFPhysicalObject sFPhysicalObject, fnp fnp2) {
        return this.aaa(sFPhysicalObject, fnp2, true);
    }

    protected final boolean aaa(SFPhysicalObject sFPhysicalObject, fnp fnp2, boolean bl) {
        boolean bl2;
        if (sFPhysicalObject != null && qsz.etr(sFPhysicalObject.getResourceType())) {
            return true;
        }
        if (!(sFPhysicalObject instanceof cux)) {
            return false;
        }
        aiq aiq2 = ((cux)sFPhysicalObject).bes();
        if (aiq2 == null) {
            return false;
        }
        if (bl && aiq2.vin() != null && aiq2.vin().wiz()) {
            return false;
        }
        boolean bl3 = bl2 = fnp2.hjk != null && fnp2.hjk.equals(fnp2.TargetObjectGUID);
        if (bl2) {
            return true;
        }
        boolean bl4 = fnp2.xsz != null && fnp2.xsz.equals(aiq2.azj());
        return qsz.aaa(bl4, fnp2.CauseObjectLawful, fnp2.CauseObjectAlignmentSuspicious, aiq2.isLawful(), aiq2.ayv(), fnp2.hjl, sFPhysicalObject.getResourceType());
    }

    protected final int adi(SFGUID sFGUID, int n) {
        if (sFGUID == null || !qsz.wis() || this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            return n;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        int n2 = 0;
        if (sFObject instanceof cjc) {
            cjc cjc2 = (cjc)sFObject;
            n2 = cjc2.gbc() != null ? cjc2.gbc().getResourceType() : cjc2.gba();
        } else if (sFObject instanceof SFPhysicalObject) {
            n2 = ((SFPhysicalObject)sFObject).getResourceType();
        }
        if (n2 > 0 && n2 != n && qsz.etr(n2)) {
            return n2;
        }
        return n;
    }

    protected final int apr(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.aad(sFGUID);
        if (sFObject instanceof cdb) {
            return ((cdb)sFObject).fmd().getResourceType();
        }
        if (sFObject instanceof css) {
            css css2 = (css)sFObject;
            return css2.getResourceType();
        }
        if (sFObject instanceof cxj) {
            cxj cxj2 = (cxj)sFObject;
            return cxj2.getResourceType();
        }
        return -1;
    }

    protected final aiq aps(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.aad(sFGUID);
        if (sFObject instanceof css) {
            css css2 = (css)sFObject;
            return css2.bes();
        }
        return null;
    }

    protected final String aaw(int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("'");
            stringBuilder.append(ResourceTree.dww(nArray[i]));
            stringBuilder.append("'");
            if (i >= nArray.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    protected final boolean aab(int n, int[] nArray) {
        assert (n >= 0);
        assert (nArray != null);
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(n, nArray[i])) continue;
            return true;
        }
        return false;
    }

    protected final boolean agu(float f) {
        float f2 = niu.six().siy();
        return f2 <= f;
    }

    protected final void fdb() {
        this.njg.aaa(this);
    }

    protected final float agv(float f) {
        int n = (int)(f * 2.0f);
        return (float)n / 2.0f;
    }

    protected final boolean aaa(SFGUID sFGUID, int n, int[] nArray) {
        assert (sFGUID != null);
        assert (nArray != null);
        if (n <= 0) {
            return true;
        }
        if (sFGUID.equals(net.boys)) {
            return true;
        }
        if (!this.aab(n, nArray)) {
            return true;
        }
        if (SFDarkfallConfig.sah()) {
            if (sFGUID.getNodeID() == 7000) {
                return true;
            }
            if (sFGUID.getNodeID() == 1024) {
                return true;
            }
        }
        return false;
    }

    protected final void aae(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = net.bmt(sFGUID);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID2);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray != null && nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    protected final void aaa(foo foo2, boolean bl) {
        assert (foo2 != null);
        fnl fnl2 = (fnl)this.MessageDelegator.aap(9219, this.GUID, foo2.aej());
        fnl2.nhn = foo2.nhn;
        fnl2.hig = foo2.hig;
        fnl2.ahuc = bl;
        this.MessageDelegator.abd(fnl2);
    }

    protected final void aaa(foo foo2, boolean bl, SFGUID sFGUID) {
        assert (foo2 != null);
        fnl fnl2 = (fnl)this.MessageDelegator.aap(9219, this.GUID, foo2.aej());
        fnl2.nhn = foo2.nhn;
        fnl2.hig = foo2.hig;
        fnl2.ahuc = bl;
        fnl2.TargetObjectGUID = sFGUID;
        this.MessageDelegator.abd(fnl2);
    }

    protected final void aaa(SFGUID sFGUID, foo foo2, boolean bl, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (foo2 != null);
        fnl fnl2 = (fnl)this.MessageDelegator.aap(9219, this.GUID, sFGUID);
        fnl2.nhn = foo2.nhn;
        fnl2.hig = foo2.hig;
        fnl2.ahuc = bl;
        fnl2.TargetObjectGUID = sFGUID2;
        this.MessageDelegator.abd(fnl2);
    }

    protected final void aaa(SFGUID sFGUID, azx azx2) {
        this.aaa(sFGUID, true, new baa[]{azx2});
    }

    protected final void aaa(SFGUID sFGUID, boolean bl, baa[] baaArray) {
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, sFGUID);
        gbd2.airo = bl;
        gbd2.airp = baaArray;
        this.MessageDelegator.abd(gbd2);
    }

    protected final void aad(SFGUID sFGUID, int[] nArray) {
        this.aab(sFGUID, -1, nArray);
    }

    protected final void aaa(SFGUID sFGUID, azz azz2, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (azz2 != null);
        gdc gdc2 = (gdc)this.MessageDelegator.aap(1041, this.GUID, sFGUID);
        gdc2.aiur = azz2;
        gdc2.SourcePosition = sFVector3;
        this.MessageDelegator.abd(gdc2);
    }

    protected final void aab(SFGUID sFGUID, int n, int[] nArray) {
        gdq gdq2 = (gdq)this.MessageDelegator.aap(5633, this.GUID, sFGUID);
        gdq2.blt(n);
        gdq2.aiwd = 2;
        gdq2.nok = nArray;
        this.MessageDelegator.abd(gdq2);
    }

    protected final void aak(int n, SFGUID sFGUID) {
        assert (n > 0);
        assert (sFGUID != null);
        this.aaa(-1, n, sFGUID, 0);
    }

    protected final void aaa(int n, int n2, SFGUID sFGUID) {
        assert (n > 0);
        assert (n2 > 0);
        assert (sFGUID != null);
        this.aaa(n, n2, sFGUID, 0);
    }

    protected final void aaa(int n, int n2, SFGUID sFGUID, int n3) {
        assert (n2 > 0);
        assert (sFGUID != null);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.nhn = n;
        gnx2.ResourceType = n2;
        gnx2.aino = 1;
        gnx2.dpj = sFGUID;
        gnx2.gjm = n3;
        this.MessageDelegator.abd(gnx2);
    }

    protected final void apt(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = net.bmt(sFGUID);
        gzp gzp2 = (gzp)this.MessageDelegator.aap(11050, this.GUID, sFGUID2);
        this.MessageDelegator.abd(gzp2);
    }

    protected final void aaa(drn drn2) {
        assert (drn2 != null);
        hdj hdj2 = (hdj)this.MessageDelegator.aap(11265, this.GUID, net.bpgi);
        hdj2.zfc = drn2;
        this.MessageDelegator.abc(hdj2);
    }
}

