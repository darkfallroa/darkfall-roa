// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class dtq
extends cgf {
    public static final int zez = 1;
    public static final int zfa = 2;
    protected drh zfb = null;
    protected drn zfc = null;
    protected int State = 0;
    protected boolean zfd = false;
    protected boolean zfe = false;

    public final void aaa(drh drh2) {
        this.zfb = drh2;
    }

    public final drn jns() {
        return this.zfc;
    }

    public final void aab(drn drn2) {
        this.zfc = drn2;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
        this.zfe = false;
        if (this.State == 2) {
            this.jnn();
        } else {
            this.jnm();
        }
    }

    @Override
    public final void initialize() {
        assert (this.zfb != null);
        assert (this.zfc != null);
        super.initialize();
        this.State = 1;
        this.zfd = this.zfc.jnb();
        this.jno();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aab((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final String toString() {
        assert (this.zfc != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(this.zfc.jna());
        stringBuilder.append("' GUID=");
        stringBuilder.append(this.GUID);
        return stringBuilder.toString();
    }

    protected abstract void jnm();

    protected abstract void jnn();

    protected final cei[] aaa(ceo ceo2, boolean bl) {
        ArrayList arrayList = ner.rzj();
        this.aaa(ceo2, bl, arrayList);
        return arrayList.toArray(new cei[arrayList.size()]);
    }

    protected void aad(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.zfb.aab(this, this.zfc);
    }

    protected abstract void jno();

    protected final void aaa(SFGUID sFGUID, dsi dsi2) {
        assert (sFGUID != null);
        assert (dsi2.GUID != null);
        assert (dsi2.odl != null);
        assert (dsi2.ork >= 0);
        if (drg.yzd && this.zfe) {
            this.aax(7984, sFGUID);
            return;
        }
        fva fva2 = (fva)this.MessageDelegator.aap(7984, this.GUID, sFGUID);
        fva2.acom = true;
        fva2.ili = dsi2.GUID;
        fva2.ord = dsi2.odl;
        fva2.ork = dsi2.ork;
        this.MessageDelegator.abd(fva2);
    }

    protected final void aaa(SFGUID sFGUID, dsd dsd2, int n) {
        assert (sFGUID != null);
        assert (dsd2 != null);
        assert (dsd2.GUID != null);
        assert (dsd2.odl != null);
        assert (n != 0);
        if (drg.yzd && this.zfe) {
            this.aax(7939, sFGUID);
            return;
        }
        fvf fvf2 = (fvf)this.MessageDelegator.aap(7939, this.GUID, sFGUID);
        fvf2.acom = true;
        fvf2.ili = dsd2.GUID;
        fvf2.ord = dsd2.odl;
        fvf2.aihh = n;
        this.MessageDelegator.abd(fvf2);
    }

    protected final void aaa(SFGUID sFGUID, ddr ddr2) {
        assert (sFGUID != null);
        assert (ddr2 != null);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, sFGUID.getOSGUID());
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = sFGUID;
        fnr2.nra = new ddr[]{ddr2};
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
    }

    protected final void aab(SFGUID sFGUID, dsd dsd2) {
        assert (sFGUID != null);
        assert (dsd2 != null);
        this.aaa(sFGUID, new SFGUID[]{dsd2.GUID}, new ngg[]{dsd2.odl});
    }

    protected final void aaa(SFGUID sFGUID, drl drl2) {
        this.aaa(sFGUID, drl2.fux, drl2.yzn);
    }

    protected final void aaa(SFGUID sFGUID, SFGUID[] sFGUIDArray, ngg[] nggArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (nggArray != null);
        fvt fvt2 = (fvt)this.MessageDelegator.aap(7952, this.GUID, sFGUID);
        fvt2.aihv = sFGUIDArray;
        fvt2.osj = nggArray;
        this.MessageDelegator.abd(fvt2);
    }

    protected final void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, int n) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (sFGUID4 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7973, sFGUID);
            return;
        }
        fwf fwf2 = (fwf)this.MessageDelegator.aap(7973, this.GUID, sFGUID);
        fwf2.acom = true;
        fwf2.zbe = sFGUID2;
        fwf2.zbf = sFGUID3;
        fwf2.ili = sFGUID4;
        fwf2.ork = n;
        this.MessageDelegator.abd(fwf2);
    }

    protected final void aaa(SFGUID sFGUID, SFGUID sFGUID2, ceh ceh2) {
        ceo ceo2 = new ceo();
        ceo2.orf = ceh2;
        this.aaa(sFGUID, sFGUID2, new ceo[]{ceo2});
    }

    protected final void aaa(SFGUID sFGUID, SFGUID sFGUID2, ceo[] ceoArray) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (ceoArray != null);
        if (drg.yzd && this.zfe) {
            this.aax(7974, sFGUID);
            return;
        }
        fwg fwg2 = (fwg)this.MessageDelegator.aap(7974, this.GUID, sFGUID);
        fwg2.acom = true;
        fwg2.gpb = sFGUID2;
        fwg2.yzv = ceoArray;
        this.MessageDelegator.abd(fwg2);
    }

    protected final void aaa(SFGUID sFGUID, int n, dse dse2, boolean bl) {
        assert (sFGUID != null);
        assert (dse2 != null);
        if (drg.yzd && this.zfe) {
            this.aac(n, 7953, sFGUID);
            return;
        }
        fvy fvy2 = (fvy)this.MessageDelegator.aap(7953, this.GUID, sFGUID);
        fvy2.acom = true;
        fvy2.nhn = n;
        fvy2.ili = dse2.GUID;
        fvy2.ord = dse2.odl;
        fvy2.aiic = dse2.gjm;
        fvy2.aiid = bl;
        this.MessageDelegator.abd(fvy2);
    }

    protected final void aaa(SFGUID sFGUID, dsf dsf2, int n, boolean bl) {
        assert (sFGUID != null);
        assert (dsf2 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7953, sFGUID);
            return;
        }
        fvy fvy2 = (fvy)this.MessageDelegator.aap(7953, this.GUID, sFGUID);
        fvy2.acom = true;
        fvy2.ili = dsf2.GUID;
        fvy2.ord = dsf2.odl;
        fvy2.aiic = n;
        fvy2.aiid = bl;
        this.MessageDelegator.abd(fvy2);
    }

    protected final void aaa(SFGUID sFGUID, dse dse2) {
        assert (sFGUID != null);
        assert (dse2 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7995, sFGUID);
            return;
        }
        fwa fwa2 = (fwa)this.MessageDelegator.aap(7995, this.GUID, sFGUID);
        fwa2.ili = dse2.GUID;
        fwa2.ord = dse2.odl;
        fwa2.aiie = dse2.gjm;
        this.MessageDelegator.abd(fwa2);
    }

    protected final void aaa(SFGUID sFGUID, dsd dsd2, dsd dsd3) {
        assert (sFGUID != null);
        assert (dsd2 != null);
        assert (dsd3 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7990, sFGUID);
            return;
        }
        fwh fwh2 = (fwh)this.MessageDelegator.aap(7990, this.GUID, sFGUID);
        fwh2.acom = true;
        fwh2.aiiz = dsd2.GUID;
        fwh2.aija = dsd2.odl;
        fwh2.ili = dsd3.GUID;
        fwh2.ord = dsd3.odl;
        this.MessageDelegator.abd(fwh2);
    }

    protected final void aaa(SFGUID sFGUID, cdi cdi2, dsd dsd2) {
        assert (sFGUID != null);
        assert (cdi2 != null);
        assert (dsd2 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7966, sFGUID);
            return;
        }
        fwi fwi2 = (fwi)this.MessageDelegator.aap(7966, this.GUID, sFGUID);
        fwi2.acom = true;
        fwi2.zdt = cdi2;
        fwi2.ili = dsd2.GUID;
        fwi2.ord = dsd2.odl;
        this.MessageDelegator.abd(fwi2);
    }

    final void aaa(SFGUID sFGUID, List list, dsd dsd2) {
        for (cdi cdi2 : list) {
            fwi fwi2 = (fwi)this.MessageDelegator.aap(7966, this.GUID, sFGUID);
            fwi2.acom = true;
            fwi2.zdt = cdi2;
            fwi2.ili = dsd2.GUID;
            fwi2.ord = dsd2.odl;
            this.MessageDelegator.abd(fwi2);
        }
    }

    protected final void bcv(SFGUID sFGUID) {
        gdg gdg2 = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID);
        this.MessageDelegator.abd(gdg2);
    }

    protected final void aaa(SFGUID sFGUID, dsd dsd2, boolean bl, boolean bl2) {
        this.aaa(sFGUID, dsd2, bl, false, bl2, false);
    }

    protected final void aaa(SFGUID sFGUID, drl drl2, boolean bl, boolean bl2) {
        this.aaa(sFGUID, drl2, true, false, true, true);
    }

    protected final void aaa(SFGUID sFGUID, dsd dsd2, boolean bl, boolean bl2, boolean bl3) {
        this.aaa(sFGUID, dsd2, bl, bl2, bl3, false);
    }

    protected final void aaa(SFGUID sFGUID, dsd dsd2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this.aaa(sFGUID, dsd2, bl, bl2, bl3, bl4, false);
    }

    protected final void aaa(SFGUID sFGUID, dsd dsd2, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        assert (sFGUID != null);
        assert (dsd2 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7940, sFGUID);
            return;
        }
        fws fws2 = (fws)this.MessageDelegator.aap(7940, this.GUID, sFGUID);
        fws2.acom = true;
        fws2.ili = dsd2.GUID;
        fws2.ord = dsd2.odl;
        fws2.aikh = bl;
        fws2.aiki = bl2;
        fws2.aikj = bl3;
        fws2.yzp = bl4;
        fws2.cqut = bl5;
        this.MessageDelegator.abd(fws2);
    }

    protected final void aaa(SFGUID sFGUID, drl drl2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (drg.yzd && this.zfe) {
            this.aax(7940, sFGUID);
            return;
        }
        for (int i = 0; i < drl2.fux.length; ++i) {
            fws fws2 = (fws)this.MessageDelegator.aap(7940, this.GUID, sFGUID);
            fws2.acom = true;
            fws2.ili = drl2.fux[i];
            fws2.ord = drl2.yzn[i];
            fws2.aikh = bl;
            fws2.aiki = bl2;
            fws2.aikj = bl3;
            fws2.yzp = bl4;
            this.MessageDelegator.abd(fws2);
        }
    }

    protected final void aah(SFGUID sFGUID, int n, int n2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (n2 > 0);
        if (drg.yzd && this.zfe) {
            this.aax(7993, sFGUID);
            return;
        }
        fwu fwu2 = (fwu)this.MessageDelegator.aap(7993, this.GUID, sFGUID);
        fwu2.acom = true;
        fwu2.ResourceType = n;
        fwu2.gjm = n2;
        fwu2.gpb = null;
        this.MessageDelegator.abd(fwu2);
    }

    protected final void aaa(SFGUID sFGUID, int n, int n2, SFGUID sFGUID2, int n3, boolean bl) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (n2 > 0);
        assert (sFGUID2 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7993, sFGUID);
            return;
        }
        fwu fwu2 = (fwu)this.MessageDelegator.aap(7993, this.GUID, sFGUID);
        fwu2.acom = true;
        fwu2.ResourceType = n;
        fwu2.gjm = n2;
        fwu2.gpb = sFGUID2;
        fwu2.orh = n3;
        fwu2.aikl = bl;
        this.MessageDelegator.abd(fwu2);
    }

    protected final void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        assert (n > 0);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.acom = true;
        gnx2.ResourceType = n;
        gnx2.aino = 1;
        gnx2.dpj = sFGUID == null ? this.GUID.getOSGUID() : sFGUID;
        gnx2.ajg = sFGUID2;
        gnx2.gjm = n2;
        this.MessageDelegator.abd(gnx2);
    }

    protected final void aaa(SFGUID sFGUID, dsg dsg2, dsd dsd2) {
        assert (sFGUID != null);
        assert (dsg2 != null);
        assert (dsd2 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7991, sFGUID);
            return;
        }
        fxh fxh2 = (fxh)this.MessageDelegator.aap(7991, this.GUID, sFGUID);
        fxh2.acom = true;
        fxh2.ailj = dsg2.GUID;
        fxh2.ailk = dsg2.odl;
        fxh2.zbi = dsg2.zbi;
        fxh2.ili = dsd2.GUID;
        fxh2.ord = dsd2.odl;
        this.MessageDelegator.abd(fxh2);
    }

    protected final void aaa(SFGUID sFGUID, dsh dsh2, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (sFGUID != null);
        assert (dsh2 != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7992, sFGUID);
            return;
        }
        fxi fxi2 = (fxi)this.MessageDelegator.aap(7992, this.GUID, sFGUID);
        fxi2.acom = true;
        fxi2.ili = dsh2.GUID;
        fxi2.ord = dsh2.odl;
        fxi2.gpb = sFGUID2;
        fxi2.aill = sFGUID3;
        fxi2.zbi = dsh2.zbi;
        fxi2.ailm = dsh2.ork;
        this.MessageDelegator.abd(fxi2);
    }

    protected final void aaa(SFGUID sFGUID, dsg dsg2, boolean bl) {
        this.aaa(sFGUID, dsg2, bl, false);
    }

    protected final void aaa(SFGUID sFGUID, dsg dsg2, boolean bl, boolean bl2) {
        assert (sFGUID != null);
        assert (dsg2 != null);
        if (drg.yzd && this.zfe) {
            this.aax(7967, sFGUID);
            return;
        }
        fxj fxj2 = (fxj)this.MessageDelegator.aap(7967, this.GUID, sFGUID);
        fxj2.acom = true;
        fxj2.ili = dsg2.GUID;
        fxj2.ord = dsg2.odl;
        fxj2.zbi = dsg2.zbi;
        fxj2.ailn = bl;
        fxj2.ailo = bl2;
        this.MessageDelegator.abd(fxj2);
    }

    protected final void aaa(SFGUID sFGUID, cei[] ceiArray) {
        assert (sFGUID != null);
        assert (ceiArray != null);
        assert (ceiArray.length > 0);
        gta gta2 = (gta)this.MessageDelegator.aap(3585, this.GUID, sFGUID);
        gta2.zdi = ceiArray;
        this.MessageDelegator.abd(gta2);
    }

    private void aaa(ceo ceo2, boolean bl, List list) {
        cei cei2 = ((cdi)ceo2.orf).akz(bl);
        list.add(cei2);
        if (ceo2 instanceof ccp) {
            ccp ccp2 = (ccp)ceo2;
            if (ccp2.ogr == null) {
                return;
            }
            int n = ccp2.ogr.length;
            for (int i = 0; i < n; ++i) {
                this.aaa(ccp2.ogr[i], bl, list);
            }
        }
    }

    private void aab(gxy gxy2) {
        nhv.aav(5, "SFTransactionPerformer", "handleMessageSendingErrorMessage() Failed to deliver a message with MessagType=" + gxy2.akci);
        nhv.aav(5, "SFTransactionPerformer", "handleMessageSendingErrorMessage() FromGUID=" + String.valueOf(gxy2.akck) + " ToGUID=" + String.valueOf(gxy2.akcl));
        nhv.aav(5, "SFTransactionPerformer", "handleMessageSendingErrorMessage() TransactionObject " + String.valueOf(this.GUID) + " is in state " + this.State);
        this.aad(gxy2.akcj, gxy2.akci, gxy2.akck, gxy2.akcl);
    }

    private void aax(int n, SFGUID sFGUID) {
        this.aac(-1, n, sFGUID);
    }

    private void aac(int n, int n2, SFGUID sFGUID) {
        gxy gxy2 = (gxy)this.MessageDelegator.aap(11034, this.GUID, this.GUID);
        gxy2.ahrv = 1;
        gxy2.akcj = n;
        gxy2.akci = n2;
        gxy2.akck = this.GUID;
        gxy2.akcl = sFGUID;
        this.MessageDelegator.abd(gxy2);
    }
}

