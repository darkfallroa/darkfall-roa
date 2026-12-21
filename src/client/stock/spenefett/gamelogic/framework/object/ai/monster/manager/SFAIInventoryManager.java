// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager$SFAIInventoryRequestType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public final class SFAIInventoryManager
extends cgf {
    private static final int iku = 255;
    private cfl ikv;
    private final SFGUID ikw;
    private final SFGUID ikx;
    private final SFGUID iky;
    private Map ikz = ner.rzk();
    private boolean ila;
    private final bfx ilb;
    private boolean ilc;
    private final Set ild = ner.rzl();
    private final Map ile = ner.rzk();
    private cfl ilf;

    public SFAIInventoryManager(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, bfx bfx2) {
        this.ikx = sFGUID;
        this.ikw = sFGUID2;
        this.iky = sFGUID3;
        this.ilb = bfx2;
    }

    public boolean ajh(SFGUID sFGUID) {
        if (!this.ikz.containsKey(sFGUID)) {
            return false;
        }
        cfl cfl2 = (cfl)this.ikz.get(sFGUID);
        if (cfl2 == null) {
            return false;
        }
        if (cfl2.dpb()) {
            return false;
        }
        return cfl2.ftx();
    }

    public boolean aji(SFGUID sFGUID) {
        if (!this.ikz.containsKey(sFGUID)) {
            return false;
        }
        cfl cfl2 = (cfl)this.ikz.get(sFGUID);
        if (cfl2 == null) {
            return false;
        }
        return cfl2.dpb();
    }

    public boolean ajj(SFGUID sFGUID) {
        if (!this.ikz.containsKey(sFGUID)) {
            return false;
        }
        cfl cfl2 = (cfl)this.ikz.get(sFGUID);
        if (cfl2 == null) {
            return false;
        }
        if (!cfl2.dpb()) {
            return false;
        }
        return !cfl2.cbl();
    }

    public boolean ajk(SFGUID sFGUID) {
        if (!this.ikz.containsKey(sFGUID)) {
            return false;
        }
        cfl cfl2 = (cfl)this.ikz.get(sFGUID);
        if (cfl2 == null) {
            return false;
        }
        if (!cfl2.dpb()) {
            return false;
        }
        return cfl2.cbl();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.ild.clear();
        this.ile.clear();
        this.ikz.clear();
    }

    public void ace(int[] nArray) {
        gwy gwy2 = (gwy)this.MessageDelegator.aap(11038, this.GUID, this.ikw);
        gwy2.acb(nArray);
        this.MessageDelegator.abd(gwy2);
    }

    public void aam(int[] nArray) {
        gwy gwy2 = (gwy)this.MessageDelegator.aap(11038, this.GUID, this.ikw);
        gwy2.acb(nArray);
        this.MessageDelegator.abd(gwy2);
        this.ila = true;
    }

    public cfl ajl(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (cfl)this.ikz.get(sFGUID);
    }

    public List ars(int n) {
        return (List)this.ile.get(n);
    }

    public float ahg(String string) {
        dex dex2 = (dex)SFGamelogicInfo.scr().get(string);
        if (dex2 != null) {
            return dex2.ikd;
        }
        return 0.0f;
    }

    public boolean ajm(SFGUID sFGUID) {
        return this.ilf != null && this.ilf.getGUID().equals(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
        geo geo2 = (geo)this.MessageDelegator.aap(12289, this.GUID, this.iky);
        geo2.aiph = 1;
        geo2.pnz = 255;
        this.MessageDelegator.abd(geo2);
        fvm fvm2 = (fvm)this.MessageDelegator.aap(7944, this.GUID, this.iky);
        this.MessageDelegator.abd(fvm2);
    }

    public boolean aaa(SFGUID sFGUID, SFAIInventoryManager$SFAIInventoryRequestType sFAIInventoryManager$SFAIInventoryRequestType) {
        if (!this.ikz.containsKey(sFGUID)) {
            return false;
        }
        cfl cfl2 = (cfl)this.ikz.get(sFGUID);
        bcz bcz2 = new bcz(sFGUID, sFAIInventoryManager$SFAIInventoryRequestType);
        if (this.ild.contains(bcz2)) {
            return false;
        }
        switch (sFAIInventoryManager$SFAIInventoryRequestType.ordinal()) {
            case 0: {
                if (!cfl2.ftx()) {
                    return false;
                }
                if (cfl2.dpb()) {
                    return false;
                }
                if (this.ajn(sFGUID)) break;
                return false;
            }
            case 2: {
                if (!cfl2.dpb()) {
                    return false;
                }
                if (this.ajn(sFGUID)) break;
                return false;
            }
            case 1: 
            case 6: {
                return this.ajn(sFGUID);
            }
            case 4: 
            case 5: {
                if (this.ilf == null) {
                    return false;
                }
                if (!SFGUID.equal(sFGUID, this.ilf.getGUID())) {
                    return false;
                }
                if (this.aaa(sFAIInventoryManager$SFAIInventoryRequestType)) break;
                return false;
            }
        }
        this.ild.add(bcz2);
        return true;
    }

    public boolean cqx() {
        return this.ilc;
    }

    public boolean cxe() {
        if (this.ilf == null) {
            return false;
        }
        if (!this.ilf.dpb()) {
            return false;
        }
        return this.ilf.cbl();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7945: {
                this.aaa((fvn)sFMessageBase);
                break;
            }
            case 12291: {
                this.cxf();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void cww() {
        this.ild.clear();
        this.ikz.clear();
        this.ile.clear();
        geu geu2 = (geu)this.MessageDelegator.aap(12290, this.GUID, this.iky);
        geu2.aiph = 1;
        this.MessageDelegator.abd(geu2);
        this.selfDestruct();
        this.MessageDelegator.bel(this.GUID);
    }

    private boolean ajn(SFGUID sFGUID) {
        if (!this.ilb.ass(SFSkillConstants.vye)) {
            return false;
        }
        fvo fvo2 = (fvo)this.MessageDelegator.aap(7959, this.GUID, this.ikx);
        fvo2.ili = sFGUID;
        this.MessageDelegator.abd(fvo2);
        return true;
    }

    private void aaa(cfl cfl2) {
        if (this.ikv != null && cfl2.getGUID().equals(this.ikv.getGUID())) {
            if (!this.ila) {
                this.ikv = cfl2;
            }
            if (this.ikv.byd() < 5) {
                if (!this.ila) {
                    return;
                }
                this.aaa(this.ikv, cfl2);
            }
        }
    }

    private void aaa(fvn fvn2) {
        if (fvn2.aihl.size() == 0) {
            this.ilc = true;
            return;
        }
        this.ikz = fvn2.aihl;
        this.cxg();
        ArrayList arrayList = ner.rzj();
        Iterator iterator = this.ild.iterator();
        while (iterator.hasNext()) {
            Object object;
            bcz bcz2 = (bcz)iterator.next();
            iterator.remove();
            if (bcz2 == null || (object = (cfl)this.ikz.get(bcz2.ili)) == null) continue;
            switch (bcz2.ilj.ordinal()) {
                case 0: {
                    if (((cfl)object).dpb()) {
                        if (SFGamelogicInfo.sby().adz(((cfl)object).getResourceType(), SFResourceConstants.ugx)) {
                            this.ilf = object;
                            break;
                        }
                        if (!SFGamelogicInfo.sby().adz(((cfl)object).getResourceType(), SFResourceConstants.uiz)) break;
                        this.ikv = object;
                        break;
                    }
                    arrayList.add(bcz2);
                    break;
                }
                case 2: {
                    if (!((cfl)object).dpb()) {
                        if (SFGamelogicInfo.sby().adz(((cfl)object).getResourceType(), SFResourceConstants.ugx)) {
                            if (this.ilf == null || !((cfl)object).aac(this.ilf)) break;
                            this.ilf = null;
                            break;
                        }
                        if (!SFGamelogicInfo.sby().adz(((cfl)object).getResourceType(), SFResourceConstants.uiz) || this.ikv == null || !((cfl)object).aac(this.ikv)) break;
                        this.ikv = null;
                        break;
                    }
                    arrayList.add(bcz2);
                    break;
                }
                case 4: 
                case 5: {
                    if (!((cfl)object).aac(this.ilf)) break;
                    this.ilf = object;
                    break;
                }
            }
        }
        for (Object object : arrayList) {
            this.aaa(((bcz)object).ili, ((bcz)object).ilj);
        }
        if (this.ikv != null) {
            this.ikv = (cfl)this.ikz.get(this.ikv.getGUID());
        }
        this.ilc = true;
    }

    private void cxf() {
        fvm fvm2 = (fvm)this.MessageDelegator.aap(7944, this.GUID, this.iky);
        this.MessageDelegator.abd(fvm2);
    }

    private void aaa(cfl cfl2, cfl cfl3) {
        fwb fwb2 = (fwb)this.MessageDelegator.aap(7969, this.GUID, cfl3.fqq());
        fwb2.rjq = 1;
        fwb2.zbe = cfl3.cbp();
        fwb2.ahxo = cfl3.getGUID();
        fwb2.zbi = cfl2.byd();
        fwb2.aigv = cfl2.fqq();
        fwb2.zbf = cfl2.cbp();
        fwb2.aiip = cfl2.getGUID();
        this.MessageDelegator.abd(fwb2);
        this.ila = false;
    }

    private boolean aaa(SFAIInventoryManager$SFAIInventoryRequestType sFAIInventoryManager$SFAIInventoryRequestType) {
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.ikx);
        switch (sFAIInventoryManager$SFAIInventoryRequestType.ordinal()) {
            case 4: {
                if (this.ilf.cbl()) {
                    return false;
                }
                grh2.SkillType = SFSkillConstants.vya;
                break;
            }
            case 5: {
                if (!this.ilf.cbl()) {
                    return false;
                }
                grh2.SkillType = SFSkillConstants.vyd;
                break;
            }
            default: {
                assert (false) : "Wrong request [" + String.valueOf((Object)sFAIInventoryManager$SFAIInventoryRequestType) + "] for sheathe/unsheathe";
                return false;
            }
        }
        if (this.ilb.ass(grh2.SkillType)) {
            this.MessageDelegator.abd(grh2);
            return true;
        }
        return false;
    }

    private void cxg() {
        this.ile.clear();
        for (cfl cfl2 : this.ikz.values()) {
            int n;
            int n2 = cfl2.getResourceType();
            if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ugp)) {
                n = SFResourceConstants.ugp;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ugq)) {
                n = SFResourceConstants.ugq;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ugr)) {
                n = SFResourceConstants.ugr;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ugn)) {
                n = SFResourceConstants.ugn;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ujp)) {
                n = SFResourceConstants.ujp;
                this.aaa(cfl2);
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ulg)) {
                n = SFResourceConstants.ulg;
                this.aaa(cfl2);
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ugo)) {
                n = SFResourceConstants.ugo;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uge)) {
                n = SFResourceConstants.uge;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ugw)) {
                n = SFResourceConstants.ugw;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ulo)) {
                n = SFResourceConstants.ulo;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ujb)) {
                n = SFResourceConstants.ujb;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uka)) {
                n = SFResourceConstants.uka;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uro)) {
                n = SFResourceConstants.uro;
            } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uli)) {
                n = SFResourceConstants.uli;
            } else {
                if (!SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ukq)) continue;
                n = SFResourceConstants.ukq;
            }
            Integer n3 = n;
            if (this.ile.containsKey(n3)) {
                ((List)this.ile.get(n3)).add(cfl2);
            } else {
                ArrayList arrayList = ner.rzj();
                arrayList.add(cfl2);
                this.ile.put(n3, arrayList);
            }
            if (this.ilf == null || !cfl2.getGUID().equals(this.ilf.getGUID())) continue;
            this.ilf = cfl2;
        }
    }
}

