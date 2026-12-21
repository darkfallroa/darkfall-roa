// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bxx
extends bvy {
    private fon nqs = null;
    private SFVector3 aak = null;
    private cxf nmz = null;

    public bxx() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CORPSE_SPAWNER;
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
        if (!ResourceTree.adz(this.nqs.ResourceType, SFResourceConstants.ucs) && !ResourceTree.adz(this.nqs.ResourceType, SFResourceConstants.ucn)) {
            this.fdb();
            return;
        }
        this.aak = this.nqs.aak == null ? this.aqe(foo2.SourceObjectGUID) : this.nqs.aak;
        boolean bl = ResourceTree.adz(this.nqs.ResourceType, SFResourceConstants.ucs);
        String string = this.nqs.DisplayName;
        this.nmz = ajr.aaa(bl, this.MessageDelegator, string, this.nqs.ResourceType, !this.nqs.cihq);
        this.nmz.gdz().ado(this.aak);
        float f = (float)(Math.PI * 2 * Math.random());
        this.nmz.gdz().aag(new nir(0.0f, f, 0.0f));
        this.nmz.bli(this.nqs.ResourceType);
        if (this.nqs.hjk != null) {
            this.nmz.axy(this.nqs.hjk);
        }
        if (bl) {
            this.MessageDelegator.aaa(this.nmz);
            this.ajt(false);
            this.fdb();
        } else {
            this.azk(this.nmz.hnk());
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6151: {
                this.aaa((goi)sFMessageBase);
                break;
            }
            case 6161: {
                this.aaa((gnu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gnu gnu2) {
        Object[] objectArray;
        ddr[] ddrArray = this.nqs.nra;
        if (ddrArray == null) {
            ddrArray = dds.bpz(this.nmz.hnk());
        }
        ArrayList arrayList = ner.rzj();
        if (gnu2 != null && (objectArray = gnu2.ajme) != null && objectArray.length != 0) {
            for (Object object : objectArray) {
                dds.aaa((dea)object, arrayList);
            }
        }
        if (ddrArray != null) {
            objectArray = this.aac(ddrArray);
            arrayList.addAll(Arrays.asList(objectArray));
        }
        this.nmz.aad(arrayList.toArray(new ddr[0]));
        this.MessageDelegator.aaa(this.nmz);
    }

    private ddr[] aac(ddr[] ddrArray) {
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        for (ddr ddr2 : ddrArray) {
            ddr ddr3 = new ddr();
            ddr3.ResourceType = ddr2.ResourceType;
            ddr3.gjm = ddr2.gjm;
            if (ddr3.ResourceType == SFResourceConstants.ukv) {
                ddr3.gjm = dec.bqi(ddr3.gjm);
            }
            afm[] afmArray = ddr2.caq;
            boolean bl = false;
            if (SFResourceConstants.bqr(ddr2.ResourceType)) {
                int n;
                dem dem2;
                if (afmArray == null && (dem2 = SFResourceConstants.bsp(ddr2.ResourceType)) != null) {
                    afmArray = dem2.bpj();
                }
                if (dec.aon(ddr2.ResourceType, n = dec.ifx())) continue;
                if (afmArray != null) {
                    afm[] afmArray2 = new afm[afmArray.length];
                    for (int i = 0; i < afmArray.length; ++i) {
                        afmArray2[i] = afmArray[i] != null ? afmArray[i].anj() : null;
                    }
                    afmArray = afmArray2;
                }
                afmArray = dec.aab(afmArray, n);
            }
            afm[] afmArray3 = null;
            if (afmArray != null && afmArray.length > 0) {
                afmArray3 = new afm[afmArray.length];
                for (int i = 0; i < afmArray.length; ++i) {
                    afmArray3[i] = afmArray[i];
                }
            }
            ddr3.caq = afmArray3;
            arrayList.add(ddr3);
        }
        return arrayList.toArray(new ddr[0]);
    }

    private void ajt(boolean bl) {
        assert (this.nqs != null);
        assert (this.nmz != null);
        ddr[] ddrArray = this.nqs.nra;
        if (ddrArray == null && bl && (ddrArray = dds.bpz(this.nmz.hnk())) == null) {
            return;
        }
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.nmz.getGUID();
        fnr2.TargetObjectGUID = this.nmz.getGUID();
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        this.MessageDelegator.abd(fnr2);
    }

    private SFVector3 aqe(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            return null;
        }
        return ((css)sFObject).gdz().gav();
    }

    private void aaa(goi goi2) {
        if (goi2.ajms) {
            gnt gnt2 = (gnt)this.MessageDelegator.aap(6160, this.GUID, net.bozr);
            gnt2.ajmc = SFResourceConstants.brt(goi2.ResourceType);
            gnt2.ResourceType = goi2.ResourceType;
            gnt2.ajmd = this.MessageDelegator.kbz().getTimeInMillis();
            gnt2.flz = SFDarkfallConfig.ajj(this.nmz.gdz().gaw());
            this.MessageDelegator.abd(gnt2);
        } else {
            this.fdb();
        }
    }

    private void azk(int n) {
        assert (n > 0);
        goh goh2 = (goh)this.MessageDelegator.aap(6150, this.GUID, net.bpch);
        goh2.nhn = 1;
        goh2.ResourceType = n;
        this.MessageDelegator.abd(goh2);
    }
}

