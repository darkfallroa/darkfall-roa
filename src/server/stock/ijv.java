// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ijv
implements Cloneable {
    private Map iUq = kvs.cgz();
    private List iUr = kvs.cgy();
    private String Name = "";
    private String iUs;
    private boolean bX;

    public void b(hsb hsb2) {
        hsb hsb3;
        Integer n2 = new Integer(hsb2.bux());
        Integer n3 = new Integer(hsb2.buy());
        Map map2 = (Map)this.iUq.get(n2);
        if (map2 == null) {
            map2 = kvs.cgz();
            this.iUq.put(n2, map2);
        }
        if ((hsb3 = (hsb)map2.get(n3)) != null) {
            dkh.c(4, "spenefett.util.animation.SFAnimationTransitionList", "addTransition() : Transition from StateID[" + hsb2.bux() + "] to StateID[" + hsb2.buy() + "] already exists. Overwriting it!");
        }
        map2.put(n3, hsb2);
        if (hip.iep) {
            this.iUr.add(hsb2);
        }
    }

    public void c(hsb hsb2) {
        Integer n2 = new Integer(hsb2.bux());
        Integer n3 = new Integer(hsb2.buy());
        Map map2 = (Map)this.iUq.get(n2);
        if (map2 != null) {
            map2.remove(n3);
        } else {
            dkh.c(5, "spenefett.gamelogic.framework.object.worldobject.SFWorldAnimatedMeshObject", "removeTransition() : Could not Remove AnimationTransition [" + hsb2 + "]");
        }
        if (hip.iep) {
            this.iUr.remove(hsb2);
        }
    }

    public void bFz() {
        if (hip.iep) {
            this.iUr.clear();
        }
        this.iUq.clear();
    }

    public List bFA() {
        return this.iUr;
    }

    public hsb bF(int n2, int n3) {
        hsb hsb2 = null;
        Integer n4 = new Integer(n2);
        Integer n5 = new Integer(n3);
        Map map2 = (Map)this.iUq.get(n4);
        if (map2 != null) {
            hsb2 = (hsb)map2.get(n5);
        }
        if (hsb2 == null && (map2 = (Map)this.iUq.get(n5)) != null && (hsb2 = (hsb)map2.get(n4)) != null && !hsb2.buz()) {
            hsb2 = null;
        }
        return hsb2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String bFB() {
        return this.iUs;
    }

    public void nL(String string) {
        this.iUs = string;
    }

    public final Object clone() {
        ijv ijv2 = (ijv)super.clone();
        if (hip.iep) {
            ijv2.iUr = this.n(this.iUr);
        }
        ijv2.iUq = kvs.cgz();
        return ijv2;
    }

    private List n(List list) {
        ArrayList arrayList = kvs.cgy();
        hsb hsb2 = null;
        for (hsb hsb3 : list) {
            try {
                hsb2 = (hsb)hsb3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + hsb3 + "]");
            }
            arrayList.add(hsb2);
        }
        return arrayList;
    }

    private Map b(Map map2) {
        Map map3 = kvs.cgz();
        hsb hsb2 = null;
        for (hsb hsb3 : map2.values()) {
            try {
                hsb2 = (hsb)hsb3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + hsb3 + "]");
                throw new haf(cloneNotSupportedException);
            }
            map3.put(new Integer(hsb2.buy()), hsb2);
        }
        return map3;
    }

    public hsb a(boolean bl2, hb hb2, igo igo2) {
        hsb hsb2;
        if (igo2.iQE.fk() == hb2.fk() && !bl2 && igo2.iQF != null) {
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "Getting CurrentExtraAnimationState.getAnimationStateID() = " + igo2.iQF.fk());
            }
            hsb2 = this.bF(hb2.fk(), igo2.iQF.fk());
        } else {
            hsb2 = this.bF(hb2.fk(), igo2.iQE.fk());
        }
        if (hsb2 == null) {
            hsb2 = hsb.buv();
        }
        return hsb2;
    }
}

