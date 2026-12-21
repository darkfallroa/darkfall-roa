// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class efe
extends esw {
    private final kqj bhI;
    private final kjr bhJ;
    private final Map bhK = kvs.cgz();
    private int bhL = 0;
    private final Map bhM = kvs.cgz();
    private final Map bhN = kvs.cgz();

    public efe(kjr kjr2, kqj kqj2) {
        this.bhJ = kjr2;
        this.bhI = kqj2;
    }

    public void a(fkx fkx2, SFGUID sFGUID, int[] nArray, int[] nArray2, csy csy2) {
        assert (nArray != null && nArray2 != null && nArray.length == nArray2.length);
        assert (sFGUID != null);
        fuk fuk2 = (fuk)this.MessageDelegator.a(7964, this.getGUID(), fkx2.aQD());
        fuk2.ResourceTypes = nArray;
        fuk2.aMt = nArray2;
        fuk2.gUu = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fuk2.gUv = true;
        fuk2.jse = true;
        fuk2.j(this.bhL);
        this.MessageDelegator.w(fuk2);
        hir hir2 = new hir(csy2, fkx2, sFGUID);
        this.bhK.put(this.bhL, hir2);
        ++this.bhL;
    }

    private void b(csc csc2) {
        int n2;
        Object object;
        int n3 = csc2.ac();
        hir hir2 = (hir)this.bhK.get(n3);
        if (hir2 == null) {
            assert (false);
            return;
        }
        fkx fkx2 = (fkx)hir2.bfS();
        if (csc2.dYw) {
            this.bhI.g((SFGUID)hir2.fGK, this.bhJ.a(fkx2), fkx2.aQG());
            this.bhK.remove(n3);
            this.bhJ.lP(fkx2.aQA());
            return;
        }
        kss kss2 = fkx2.tG(fkx2.aQC());
        if (!(kss2 instanceof fac)) {
            this.bhK.remove(n3);
            this.bhJ.lP(fkx2.aQA());
            assert (false) : "Invalid QuestType [" + kss2.IF() + "]";
            return;
        }
        fac fac2 = (fac)kss2;
        fac2.hZ(true);
        iup[] iupArray = csc2.dYx;
        Map map2 = kvs.cgz();
        block0: for (iup iup2 : iupArray) {
            int n4 = iup2.br();
            int n5 = iup2.eo();
            object = iup2.apb();
            ajo[] ajoArray = iup2.bKv();
            boolean bl2 = false;
            n2 = 0;
            for (int i2 = 0; i2 < ((gkw[])object).length; ++i2) {
                gkw gkw2 = object[i2];
                int n6 = gkw2.jW;
                int n7 = gkw2.ResourceType;
                SFGUID sFGUID = gkw2.GUID;
                if (n2 < n5) {
                    int n8 = n5 - n2;
                    int n9 = 0;
                    n9 = n6 <= n8 ? n6 : n8;
                    map2.put(sFGUID, new hir(n7, ajoArray[i2], n9));
                    if ((n2 += n9) >= n5) {
                        bl2 = true;
                    }
                }
                if (bl2) continue block0;
            }
        }
        Object[] objectArray = new SFGUID[map2.size()];
        ajo[] ajoArray = new ajo[map2.size()];
        int n10 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            jnu jnu2;
            SFGUID sFGUID = (SFGUID)entry.getKey();
            object = (hir)entry.getValue();
            int n11 = (Integer)((hir)object).getFirst();
            ajo ajo2 = (ajo)((hir)object).fGJ;
            n2 = (Integer)((hir)object).fGK;
            cex cex2 = (cex)hsj.bvJ().pi(n11);
            boolean bl3 = cex2.zu();
            SFGUID sFGUID2 = fkx2.aQD();
            if (bl3) {
                jnu2 = (gyo)this.MessageDelegator.a(7953, this.getGUID(), sFGUID2);
                ((gyo)jnu2).Mb = sFGUID;
                ((gyo)jnu2).ahZ = ajo2;
                ((gyo)jnu2).hNM = n2;
                ((gyo)jnu2).hNN = true;
                ((gyo)jnu2).jse = true;
                jnu2.j(n3);
                this.MessageDelegator.w(jnu2);
                objectArray[n10] = sFGUID;
                ajoArray[n10] = ajo2;
                ++n10;
                continue;
            }
            jnu2 = (acy)this.MessageDelegator.a(7940, this.getGUID(), sFGUID2);
            ((acy)jnu2).Mb = sFGUID;
            ((acy)jnu2).ahZ = ajo2;
            ((acy)jnu2).aia = true;
            ((acy)jnu2).aic = true;
            ((acy)jnu2).jse = true;
            jnu2.j(n3);
            this.MessageDelegator.w(jnu2);
            objectArray[n10] = sFGUID;
            ajoArray[n10] = ajo2;
            ++n10;
        }
        this.bhN.put(n3, n10);
        this.bhM.put(n3, new hir(hir2.fGK, objectArray, ajoArray));
    }

    private void o(SFMessageBase sFMessageBase) {
        Object object;
        jyq jyq2 = null;
        int n2 = -1;
        if (sFMessageBase instanceof fad) {
            object = (fad)sFMessageBase;
            jyq2 = ((fad)object).GT;
            n2 = ((jnu)object).ac();
        }
        if (sFMessageBase instanceof iyi) {
            object = (iyi)sFMessageBase;
            jyq2 = ((iyi)object).jlX.GT;
            n2 = ((jnu)object).ac();
        }
        assert (jyq2 != null && n2 != -1) : "ItemBase Null Or MessageTag = -1";
        object = (hir)this.bhK.get(n2);
        if (object == null) {
            assert (false);
            return;
        }
        fkx fkx2 = (fkx)((hir)object).bfS();
        kss kss2 = fkx2.tG(fkx2.aQC());
        if (!(kss2 instanceof fac)) {
            this.bhK.remove(n2);
            this.bhN.remove(n2);
            this.bhJ.lP(fkx2.aQA());
            assert (false) : "Invalid QuestType [" + kss2.IF() + "]";
            return;
        }
        fac fac2 = (fac)kss2;
        Integer n3 = (Integer)this.bhN.get(n2);
        assert (n3 != null);
        n3 = n3 - 1;
        this.bhN.put(n2, n3);
        if (n3 == 0) {
            SFMessageBase sFMessageBase2;
            this.bhN.remove(n2);
            Iterator iterator = fac2.aLy().keySet().iterator();
            while (iterator.hasNext()) {
                int n4 = (Integer)iterator.next();
                sFMessageBase2 = (laa)this.MessageDelegator.a(10254, this.getGUID(), fkx2.aQD());
                ((laa)sFMessageBase2).hH(2);
                ((laa)sFMessageBase2).ID(n4);
                ((laa)sFMessageBase2).cQ(fkx2.aQE());
                ((laa)sFMessageBase2).cP(fkx2.aQA());
                this.MessageDelegator.w(sFMessageBase2);
            }
            hir hir2 = (hir)this.bhM.remove(n2);
            assert (hir2 != null);
            sFMessageBase2 = (fnm)this.MessageDelegator.a(7952, this.getGUID(), fkx2.aQD());
            ((fnm)sFMessageBase2).ie = (SFGUID[])hir2.fGJ;
            ((fnm)sFMessageBase2).eJx = (ajo[])hir2.fGK;
            ((fnm)sFMessageBase2).jse = true;
            this.MessageDelegator.w(sFMessageBase2);
            this.bhJ.lP(fkx2.aQA());
            this.bhK.remove(n2);
            this.bhJ.lO(fkx2.aQA());
            this.bhJ.d(fkx2, fac2.bCK());
            this.bhI.a(fkx2, (eye)((hir)object).fGI);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7965: {
                this.b((csc)sFMessageBase);
                break;
            }
            case 7954: {
                this.o(sFMessageBase);
                break;
            }
            case 7941: {
                this.o(sFMessageBase);
                break;
            }
            case 7946: {
                kvq kvq2 = (kvq)sFMessageBase;
                assert (kvq2.fm);
                break;
            }
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n2 = lpv2.cpb();
                int n3 = lpv2.cpa();
                int n4 = lpv2.bkN();
                switch (n3) {
                    case 7964: {
                        hir hir2 = (hir)this.bhK.remove(n2);
                        if (hir2 == null) break;
                        fkx fkx2 = (fkx)hir2.fGJ;
                        SFGUID sFGUID = (SFGUID)hir2.fGK;
                        SFGUID sFGUID2 = bvd.dO(sFGUID);
                        this.bhJ.lP(fkx2.aQA());
                        break;
                    }
                    case 7940: 
                    case 7953: {
                        this.bhN.remove(n2);
                        hir hir3 = (hir)this.bhM.remove(n2);
                        hir hir4 = (hir)this.bhK.remove(n2);
                        if (hir4 == null || hir3 == null) break;
                        SFGUID sFGUID = (SFGUID)hir3.fGI;
                        SFGUID sFGUID3 = bvd.dO(sFGUID);
                        fkx fkx3 = (fkx)hir4.fGJ;
                        this.bhJ.lP(fkx3.aQA());
                        break;
                    }
                    case 7952: {
                        hir hir5 = (hir)this.bhK.remove(n2);
                        if (hir5 == null) break;
                        fkx fkx4 = (fkx)hir5.fGJ;
                        kss kss2 = fkx4.tG(fkx4.aQC());
                        this.bhJ.lP(fkx4.aQA());
                        this.bhJ.lO(fkx4.aQA());
                        this.bhJ.d(fkx4, kss2.bCK());
                        this.bhI.a(fkx4, (eye)hir5.fGI);
                        break;
                    }
                }
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

