// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFDarkfallConfig;

public class nno
implements Cloneable {
    private Map bvcn = ner.rzk();
    private List bvco = ner.rzj();
    private String Name = "";
    private String bvcp;
    private boolean abf;

    public void aab(nnn nnn2) {
        nnn nnn3;
        Integer n = new Integer(nnn2.spm());
        Integer n2 = new Integer(nnn2.spn());
        Map map2 = (Map)this.bvcn.get(n);
        if (map2 == null) {
            map2 = ner.rzk();
            this.bvcn.put(n, map2);
        }
        if ((nnn3 = (nnn)map2.get(n2)) != null) {
            nhv.aav(4, "spenefett.util.animation.SFAnimationTransitionList", "addTransition() : Transition from StateID[" + nnn2.spm() + "] to StateID[" + nnn2.spn() + "] already exists. Overwriting it!");
        }
        map2.put(n2, nnn2);
        if (SFDarkfallConfig.bpli) {
            this.bvco.add(nnn2);
        }
    }

    public void aac(nnn nnn2) {
        Integer n = new Integer(nnn2.spm());
        Integer n2 = new Integer(nnn2.spn());
        Map map2 = (Map)this.bvcn.get(n);
        if (map2 != null) {
            map2.remove(n2);
        } else {
            nhv.aav(5, "spenefett.gamelogic.framework.object.worldobject.SFWorldAnimatedMeshObject", "removeTransition() : Could not Remove AnimationTransition [" + String.valueOf(nnn2) + "]");
        }
        if (SFDarkfallConfig.bpli) {
            this.bvco.remove(nnn2);
        }
    }

    public void spx() {
        if (SFDarkfallConfig.bpli) {
            this.bvco.clear();
        }
        this.bvcn.clear();
    }

    public List spy() {
        return this.bvco;
    }

    public nnn akb(int n, int n2) {
        nnn nnn2 = null;
        Integer n3 = new Integer(n);
        Integer n4 = new Integer(n2);
        Map map2 = (Map)this.bvcn.get(n3);
        if (map2 != null) {
            nnn2 = (nnn)map2.get(n4);
        }
        if (nnn2 == null && (map2 = (Map)this.bvcn.get(n4)) != null && (nnn2 = (nnn)map2.get(n3)) != null && !nnn2.spo()) {
            nnn2 = null;
        }
        return nnn2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String spz() {
        return this.bvcp;
    }

    public void btu(String string) {
        this.bvcp = string;
    }

    public final Object clone() {
        nno nno2 = (nno)super.clone();
        if (SFDarkfallConfig.bpli) {
            nno2.bvco = this.afk(this.bvco);
        }
        nno2.bvcn = ner.rzk();
        return nno2;
    }

    private List afk(List list) {
        ArrayList arrayList = ner.rzj();
        nnn nnn2 = null;
        for (nnn nnn3 : list) {
            try {
                nnn2 = (nnn)nnn3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nnn3) + "]");
            }
            arrayList.add(nnn2);
        }
        return arrayList;
    }

    private Map abj(Map map2) {
        Map map3 = ner.rzk();
        nnn nnn2 = null;
        for (nnn nnn3 : map2.values()) {
            try {
                nnn2 = (nnn)nnn3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nnn3) + "]");
                throw new acr(cloneNotSupportedException);
            }
            map3.put(new Integer(nnn2.spn()), nnn2);
        }
        return map3;
    }

    public nnn aaa(boolean bl, nnh nnh2, neg neg2) {
        nnn nnn2;
        if (neg2.booy.soi() == nnh2.soi() && !bl && neg2.booz != null) {
            if (this.abf) {
                nhv.aav(0, this.getClass().getSimpleName(), "Getting CurrentExtraAnimationState.getAnimationStateID() = " + neg2.booz.soi());
            }
            nnn2 = this.akb(nnh2.soi(), neg2.booz.soi());
        } else {
            nnn2 = this.akb(nnh2.soi(), neg2.booy.soi());
        }
        if (nnn2 == null) {
            nnn2 = nnn.spk();
        }
        return nnn2;
    }
}

