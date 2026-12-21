// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGamelogicInfo;

public class avx
extends aws {
    private int ResourceType = -1;
    private int gjm = 0;
    private List gtc = ner.dwb(5);

    public avx() {
        super(3);
        this.gyt = SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT;
    }

    public avx(int n) {
        super(n);
        this.gyt = SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT;
    }

    public final void ams(int n) {
        this.ResourceType = n;
    }

    public final void amt(int n) {
        this.gjm = n;
    }

    public final boolean aaa(afm afm2, int n) {
        if (afm2 == null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "addAttribute() Attribute is null.");
            return false;
        }
        aug aug2 = (aug)this.ane(afm2.getType());
        if (aug2 != null) {
            aug2.aaj(afm2);
            aug2.abn(2, this.cco());
            this.aaa(afm2.getType(), (Integer)n);
            if (this.dfl.aah(this.cci(), aug2.caz())) {
                this.dfl.aaa(this, aug2.caz());
            } else {
                nhv.aav(5, "SFPhysicalObjectStateObject", "addAttribute() Could not find eventpropertytimer for attribute '" + aug2.bzx().anh() + "'");
                assert (false);
            }
            return true;
        }
        aug2 = new aug();
        aug2.aly(afm2.getType());
        aug2.aaj(afm2);
        aug2.abn(1, this.cco());
        this.aaa(aug2);
        this.aaa(afm2.getType(), (Integer)n);
        return true;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    private boolean aab(afm afm2, int n) {
        if (afm2 == null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "removeAttribute() Attribute is null.");
            return false;
        }
        aug aug2 = (aug)this.ane(afm2.getType());
        if (aug2 == null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "removeAttribute() Attribute '" + afm2.anh() + "' was not found.");
            return false;
        }
        aug2.abn(4, this.cco());
        this.aaa(afm2.getType(), (Integer)n);
        this.dfl.aab(this, afm2.getType());
        return true;
    }

    private boolean aac(afm afm2, int n) {
        if (afm2 == null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "updateAttribute() Attribute is null.");
            return false;
        }
        auw auw2 = this.ane(afm2.getType());
        if (!(auw2 instanceof aug)) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "updateAttribute() Attribute '" + afm2.anh() + "' WRONG EVENT PROPERTY TYPE!!");
            return false;
        }
        aug aug2 = (aug)this.ane(afm2.getType());
        if (aug2 == null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "updateAttribute() Attribute '" + afm2.anh() + "' was not found for object '" + String.valueOf(this.GUID) + "'.");
            return false;
        }
        aug2.aaj(afm2);
        aug2.abn(8, this.cco());
        this.aaa(afm2.getType(), (Integer)n);
        return true;
    }

    private boolean aaa(bab bab2, int n) {
        assert (bab2 != null);
        avq avq2 = this.aad(bab2);
        if (avq2 != null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "addModifierInfo() A property for the modifierinfo already exists.");
            nhv.aav(5, "SFPhysicalObjectStateObject", "addModifierInfo() " + String.valueOf(bab2));
            return false;
        }
        avq2 = new avq();
        avq2.aly(this.cdb());
        avq2.aac(bab2);
        avq2.abn(1, this.cco());
        this.aaa(avq2);
        this.aaa(avq2.cba(), (Integer)n);
        this.gtc.add(avq2);
        return true;
    }

    private avq aad(bab bab2) {
        int n = this.gtc.size();
        for (int i = 0; i < n; ++i) {
            avq avq2 = (avq)this.gtc.get(i);
            if (!avq2.cbz().equals(bab2)) continue;
            return avq2;
        }
        return null;
    }

    private boolean aab(bab bab2, int n) {
        assert (bab2 != null);
        avq avq2 = this.aad(bab2);
        if (avq2 == null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "removeModifierInfo() The property for the modifierinfo was not found.");
            return false;
        }
        avq2.abn(4, this.cco());
        this.aaa(avq2.cba(), (Integer)n);
        this.dfl.aab(this, avq2.caz());
        return true;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "ResourceType";
            }
            case 2: {
                return "Quantity";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        int n2;
        int n3;
        boolean bl;
        Object[] objectArray;
        int[] nArray;
        if (hec2.kor() != 12045) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        hej hej2 = (hej)hec2;
        boolean bl2 = false;
        if ((hej2.afnn & 1) > 0) {
            if (hej2.gjm < 0) {
                nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Quantity is invalid.");
                return;
            }
            this.gjm = hej2.gjm;
            this.abo(2, n);
            bl2 = true;
        }
        if ((hej2.afnn & 2) > 0) {
            nArray = hej2.msu;
            objectArray = hej2.caq;
            if (nArray == null) {
                nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventTypes array is null.");
                return;
            }
            if (objectArray == null) {
                nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Attributes array is null.");
                return;
            }
            bl = false;
            n3 = nArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                bl = false;
                switch (nArray[n2]) {
                    case 1: {
                        bl = this.aaa((afm)objectArray[n2], n);
                        break;
                    }
                    case 2: {
                        bl = this.aac((afm)objectArray[n2], n);
                        break;
                    }
                    case 3: {
                        bl = this.aab((afm)objectArray[n2], n);
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Invalid EventType provided at index " + n2);
                        nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventType=" + nArray[n2] + " Attribute='" + ((afm)objectArray[n2]).anh() + "'");
                    }
                }
                if (!bl) continue;
                bl2 = true;
            }
        }
        if ((hej2.afnn & 4) > 0) {
            nArray = hej2.msu;
            objectArray = hej2.aklk;
            if (nArray == null) {
                nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventTypes array is null.");
                return;
            }
            if (objectArray == null) {
                nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() ModifierInfos array is null.");
                return;
            }
            bl = false;
            n3 = nArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                switch (nArray[n2]) {
                    case 4: {
                        bl = this.aaa((bab)objectArray[n2], n);
                        break;
                    }
                    case 5: {
                        bl = this.aab((bab)objectArray[n2], n);
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Invalid EventType provided at index " + n2);
                        nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventType=" + nArray[n2] + " " + String.valueOf(objectArray[n2]));
                    }
                }
                if (!bl) continue;
                bl2 = true;
            }
        }
        if (bl2) {
            this.ccr();
        } else {
            nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
        }
    }

    @Override
    public void alg(int n) {
        auw auw2 = this.ane(n);
        if (auw2 == null) {
            nhv.aav(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() Invalid PropertyID provided: " + n);
            return;
        }
        if (auw2 instanceof aug) {
            aug aug2 = (aug)auw2;
            this.aab(aug2);
            this.aaj(aug2.cba());
        } else if (auw2 instanceof avq) {
            avq avq2 = (avq)auw2;
            this.aab(avq2);
            this.aaj(avq2.cba());
            boolean bl = this.gtc.remove(avq2);
            if (!bl) {
                nhv.aav(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() ModifierInfoEventProperty not found.");
                nhv.aav(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() " + String.valueOf(avq2));
            }
        } else {
            this.aab(auw2);
            this.aaj(auw2.cba());
            nhv.aav(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() Unknown eventproperty removed: " + auw2.getClass().getName());
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.ResourceType;
                return asn2;
            }
            case 2: {
                asn asn3 = new asn();
                asn3.dhv = n;
                asn3.Value = this.gjm;
                return asn3;
            }
        }
        return super.abi(n, n2);
    }
}

