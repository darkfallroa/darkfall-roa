// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class nmv
implements Cloneable {
    private static final boolean bufh = false;
    private Map bufi = ner.rzk();
    private List bufj;
    private ekm MessageDelegator;
    private SFGUID bufk;
    private SFGUID bufl;
    private nmu bufm;
    private String Filename = null;
    private SFAnimatedMeshObjectClient bufn = null;

    public nmv() {
        if (SFDarkfallConfig.bpli) {
            this.bufj = ner.rzj();
        }
        nmw.snj().aac(this);
    }

    public void aaa(nmu nmu2) {
        if (this.bufi.containsKey(nmu2.ral())) {
            nhv.aav(4, this.getClass().getName(), "DistanceTimer for this AnimationSet already registered. Overwriting!");
            if (SFDarkfallConfig.bpli) {
                nmu nmu3 = (nmu)this.bufi.get(nmu2.ral());
                this.bufj.remove(nmu3);
            }
        }
        this.bufi.put(nmu2.ral(), nmu2);
        if (SFDarkfallConfig.bpli) {
            this.bufj.add(nmu2);
        }
    }

    public void aab(nmu nmu2) {
        Object v = this.bufi.remove(nmu2.ral());
        if (SFDarkfallConfig.bpli) {
            this.bufj.remove(nmu2);
        }
        if (v == null) {
            nhv.aav(4, "SFAnimationDistanceTimerManager.unregisterDistanceTimer()", "DistanceTimer not found! Could not unregister DistanceTimer: " + String.valueOf(nmu2));
        }
    }

    public boolean btn(String string) {
        assert (this.MessageDelegator != null) : "No MessageDelegator!";
        assert (this.bufk != null) : "No AnimationGUID!";
        boolean bl = false;
        if (this.bufm != null && string.equals(this.bufm.ral())) {
            return true;
        }
        nmu nmu2 = (nmu)this.bufi.get(string);
        int n = 0;
        if (nmu2 != null) {
            if (this.bufl == null) {
                this.bufl = this.MessageDelegator.kbu();
                n = 1;
            } else {
                n = 312;
            }
            try {
                this.bufm = (nmu)nmu2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "activateDistanceTimer() : Omg. Could not clone DistanceTimer ->\n");
                cloneNotSupportedException.printStackTrace();
            }
            mfz mfz2 = (mfz)this.MessageDelegator.aae(3079);
            mfz2.doc(n);
            mfz2.dod(nmu2.qzr());
            mfz2.ahm(this.bufk);
            mfz2.blu(this.bufk);
            mfz2.bbw(this.bufl);
            mfz2.aif(nmu2.qzs());
            mfz2.setSetName(nmu2.ral());
            mfz2.setActive(true);
            mfz2.blu(true);
            mfz2.avf(true);
            this.MessageDelegator.aaa(mfz2);
            bl = true;
        } else if (this.bufl != null) {
            this.snd();
        }
        return bl;
    }

    public void snd() {
        if (this.bufl != null) {
            int n = 8;
            mfz mfz2 = (mfz)this.MessageDelegator.aae(3079);
            mfz2.doc(n);
            mfz2.ahm(this.bufk);
            mfz2.blu(this.bufk);
            mfz2.bbw(this.bufl);
            mfz2.setActive(false);
            mfz2.avf(true);
            this.MessageDelegator.aaa(mfz2);
            this.bufm = null;
        }
    }

    private void sne() {
        if (this.bufl != null) {
            int n = 4;
            mfz mfz2 = (mfz)this.MessageDelegator.aae(3079);
            mfz2.doc(n);
            mfz2.ahm(this.bufk);
            mfz2.blu(this.bufk);
            mfz2.bbw(this.bufl);
            mfz2.setActive(false);
            mfz2.avf(true);
            this.MessageDelegator.aaa(mfz2);
            this.bufm = null;
        }
    }

    public boolean snf() {
        return this.bufm != null;
    }

    public String toString() {
        return "SFAnimationDistanceTimerManager: NrOf Registered Timers: " + this.bufi.size();
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public void bnl(SFGUID sFGUID) {
        this.bufk = sFGUID;
    }

    public String lfj() {
        return this.Filename;
    }

    public void avo(String string) {
        this.Filename = string;
    }

    public List sng() {
        return this.bufj;
    }

    public final Object clone() {
        nmv nmv2 = (nmv)super.clone();
        if (SFDarkfallConfig.bpli) {
            nmv2.bufj = this.afk(this.bufj);
        }
        nmv2.bufi = this.abj(this.bufi);
        if (this.bufm != null) {
            nmv2.bufm = (nmu)this.bufm.clone();
        }
        return nmv2;
    }

    private List afk(List list) {
        ArrayList arrayList = ner.rzj();
        nmu nmu2 = null;
        for (nmu nmu3 : list) {
            try {
                nmu2 = (nmu)nmu3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nmu3) + "]");
            }
            arrayList.add(nmu2);
        }
        return arrayList;
    }

    private Map abj(Map map2) {
        Map map3 = ner.rzk();
        nmu nmu2 = null;
        for (nmu nmu3 : map2.values()) {
            try {
                nmu2 = (nmu)nmu3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nmu3) + "]");
                throw new acr(cloneNotSupportedException);
            }
            map3.put(nmu2.ral(), nmu2);
        }
        return map3;
    }

    public SFAnimatedMeshObjectClient snh() {
        return this.bufn;
    }

    public Map sni() {
        return this.bufi;
    }

    public void aac(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        this.bufn = sFAnimatedMeshObjectClient;
    }

    public void cleanUp() {
        this.sne();
        nmw.snj().aad(this);
        this.bufn = null;
    }
}

