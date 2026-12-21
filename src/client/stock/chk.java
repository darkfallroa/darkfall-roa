// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

public class chk
extends cgf {
    private final Map pcq = new EnumMap(SFSkillConstants$ProgressTypes.class);
    private final List pcr = ner.rzj();
    private cuv oxy = null;
    private SFGUID onq = null;

    public chk(cuv cuv2) {
        this.oxy = cuv2;
    }

    public SFGUID fwu() {
        return this.onq;
    }

    public void aur(SFGUID sFGUID) {
        this.onq = sFGUID;
    }

    public boolean aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "SFProgressbarManager", "containsProgressbar() ProgressType is null.");
            return false;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFProgressbarManager", "containsProgressbar() ObjectGUID is null.");
            return false;
        }
        return this.aad(sFSkillConstants$ProgressTypes, sFGUID) != null;
    }

    public void fwv() {
        if (this.pcr.isEmpty()) {
            return;
        }
        int n = this.pcr.size();
        for (int i = 0; i < n; ++i) {
            chj chj2 = (chj)this.pcr.get(i);
            this.aaa(chj2.ogl, chj2.eer, chj2.gnu, chj2.ogn, chj2.ogo, chj2.pcp);
        }
        this.pcr.clear();
    }

    public void aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d, double d2) {
        chj chj2 = new chj();
        chj2.ogl = sFSkillConstants$ProgressTypes;
        chj2.eer = sFGUID;
        chj2.ogm = false;
        chj2.pcp = false;
        chj2.gnu = d;
        chj2.ogn = d2;
        chj2.ogo = d2;
        this.pcr.add(chj2);
    }

    public void aab(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d, double d2) {
        this.aaa(sFSkillConstants$ProgressTypes, sFGUID, d, d2, d2, false);
    }

    public void aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d, double d2, boolean bl) {
        this.aaa(sFSkillConstants$ProgressTypes, sFGUID, d, d2, d2, bl);
    }

    public void aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d, double d2, double d3, boolean bl) {
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() ProgressType is null.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() ObjectGUID is null.");
            return;
        }
        if (d < 0.0) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() TimeStart is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() TimeRequired is invalid.");
            return;
        }
        if (d3 <= 0.0) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() TimeEnd is invalid.");
            return;
        }
        if (d2 < d) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() TimeRequired < TimeStart.");
            return;
        }
        if (d3 < d2) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() TimeEnd < TimeRequired.");
            return;
        }
        chj chj2 = new chj();
        chj2.ogl = sFSkillConstants$ProgressTypes;
        chj2.eer = sFGUID;
        chj2.gnu = d;
        chj2.ogn = d2;
        chj2.ogo = d3;
        chj2.ogm = false;
        chj2.pcp = bl;
        List list = (List)this.pcq.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            list = ner.dwb(2);
            this.pcq.put(sFSkillConstants$ProgressTypes, list);
        } else if (this.aaa(sFSkillConstants$ProgressTypes, sFGUID, list) >= 0) {
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() Progressbar already exists.");
            nhv.aav(5, "SFProgressbarManager", "createProgressbar() ProgressType='" + String.valueOf((Object)sFSkillConstants$ProgressTypes) + "' ObjectGUID=" + String.valueOf(sFGUID));
            return;
        }
        list.add(chj2);
        this.aaa(chj2);
        if (sFSkillConstants$ProgressTypes == SFSkillConstants$ProgressTypes.PROGRESS_BREATH) {
            this.aab(sFSkillConstants$ProgressTypes, sFGUID);
        }
    }

    public boolean aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        if (this.pcq == null) {
            return false;
        }
        if (this.pcq.isEmpty()) {
            return false;
        }
        List list = (List)this.pcq.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            return false;
        }
        return !list.isEmpty();
    }

    public void aaa(double d, double d2, double d3) {
        this.aaa(SFSkillConstants$ProgressTypes.PROGRESS_RESPAWN, this.GUID, d, d2, d3, false);
    }

    public chj[] fww() {
        ArrayList arrayList = ner.dwb(2);
        for (List list : this.pcq.values()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                arrayList.add(((chj)list.get(i)).fwt());
            }
        }
        chj[] chjArray = new chj[arrayList.size()];
        arrayList.toArray(chjArray);
        return chjArray;
    }

    public void fwx() {
        if (this.aaa(SFSkillConstants$ProgressTypes.PROGRESS_BREATH, this.oxy.getGUID())) {
            this.aae(SFSkillConstants$ProgressTypes.PROGRESS_BREATH, this.oxy.getGUID());
        }
    }

    public void bdu(int n) {
        SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes = SFSkillConstants$ProgressTypes.getProgressTypeFromMessage(n);
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarCanceled() Invalid ProgressTypeOrdinal provided: " + n);
            return;
        }
        List list = (List)this.pcq.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarCanceled() Could not find a progressbarinfo with progresstype " + String.valueOf((Object)sFSkillConstants$ProgressTypes));
            return;
        }
        if (list.isEmpty()) {
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarCanceled() InfoList is empty.");
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarCanceled() Could not find a progressbarinfo with progresstype " + String.valueOf((Object)sFSkillConstants$ProgressTypes));
            this.pcq.remove((Object)sFSkillConstants$ProgressTypes);
            return;
        }
        if (list.size() > 1) {
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarCanceled() InfoList contains more than one progressbarinfo.");
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarCanceled() Unable to find the progressbarinfo to remove.");
            int n2 = list.size();
            for (int i = 0; i < n2; ++i) {
            }
            return;
        }
        chj chj2 = (chj)list.get(0);
        this.oxy.had().bbc(chj2.eer);
    }

    public void aab(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarChanged() ProgressType is null.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFProgressbarManager", "notifyProgressbarChanged() ObjectGUID is null.");
            return;
        }
        switch (sFSkillConstants$ProgressTypes) {
            case PROGRESS_BREATH: {
                afu afu2 = this.oxy.gvx().adb(1504);
                if (afu2 == null) {
                    nhv.aav(5, "SFProgressbarManager", "notifyProgressbarChanged() Could not find attribute 'Breath'");
                    return;
                }
                afu afu3 = this.oxy.gvx().adb(SFAttributeTypes.aan(1504, 2));
                if (afu3 == null) {
                    nhv.aav(5, "SFProgressbarManager", "notifyProgressbarChanged() Could not find attribute 'Breath Max'");
                    return;
                }
                if (afu2.aom() >= afu3.aom()) {
                    if (!this.aaa(sFSkillConstants$ProgressTypes, sFGUID)) break;
                    this.aac(sFSkillConstants$ProgressTypes, sFGUID);
                    break;
                }
                if (this.aaa(sFSkillConstants$ProgressTypes, sFGUID)) {
                    this.aaa(sFSkillConstants$ProgressTypes, afu2.aom());
                    break;
                }
                afu afu4 = this.oxy.gvx().adb(SFAttributeTypes.aan(1504, 1));
                if (afu4 == null) {
                    nhv.aav(5, "SFProgressbarManager", "notifyProgressbarChanged() Could not find attribute 'Breath Min'");
                    return;
                }
                this.aab(sFSkillConstants$ProgressTypes, sFGUID, afu4.aom(), afu3.aom());
                break;
            }
            default: {
                nhv.aav(5, "SFProgressbarManager", "notifyProgressbarChanged() Invalid progresstype provided: " + String.valueOf((Object)sFSkillConstants$ProgressTypes));
                return;
            }
        }
    }

    public void aac(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$ProgressTypes != SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART);
        this.aaa(sFSkillConstants$ProgressTypes, sFGUID, 0.0);
    }

    public void aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d) {
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "SFProgressbarManager", "removeProgressbar() ProgressType is null.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFProgressbarManager", "removeProgressbar() ObjectGUID is null.");
            return;
        }
        if (sFSkillConstants$ProgressTypes == SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART && d <= 0.0) {
            nhv.aav(5, "SFProgressbarManager", "removeProgressbar() TimeEnd is invalid.");
            return;
        }
        List list = (List)this.pcq.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            if (this.aab(sFSkillConstants$ProgressTypes, sFGUID, d)) {
                return;
            }
            nhv.aav(5, "SFProgressbarManager", "removeProgressbar(1) Could not find progressbarlist.");
            nhv.aav(5, "SFProgressbarManager", "removeProgressbar(1) ProgressType='" + String.valueOf((Object)sFSkillConstants$ProgressTypes) + "' ObjectGUID=" + String.valueOf(sFGUID));
            return;
        }
        int n = -1;
        if (d > 0.0) {
            n = this.aaa(sFSkillConstants$ProgressTypes, sFGUID, d, list);
            if (n < 0) {
                if (this.aab(sFSkillConstants$ProgressTypes, sFGUID, d)) {
                    return;
                }
                return;
            }
        } else {
            n = this.aaa(sFSkillConstants$ProgressTypes, sFGUID, list);
            if (n < 0) {
                if (this.aab(sFSkillConstants$ProgressTypes, sFGUID, d)) {
                    return;
                }
                return;
            }
        }
        chj chj2 = (chj)list.remove(n);
        if (!chj2.ogm) {
            // empty if block
        }
        this.aae(sFSkillConstants$ProgressTypes, sFGUID);
    }

    public void fwy() {
        this.aac(SFSkillConstants$ProgressTypes.PROGRESS_RESPAWN, this.GUID);
    }

    public void fwz() {
        if (this.onq == null) {
            nhv.aav(5, "SFProgressbarManager", "startAllProgressbars() ProgressListenerGUID is not set for " + String.valueOf(this.oxy));
            return;
        }
        if (this.pcq.isEmpty()) {
            return;
        }
        for (List list : this.pcq.values()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                chj chj2 = (chj)list.get(i);
                if (chj2.ogm) continue;
                this.aaa(chj2);
            }
        }
    }

    private void apu() {
        if (this.pcq.isEmpty()) {
            return;
        }
        for (List list : this.pcq.values()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                chj chj2 = (chj)list.get(i);
            }
        }
    }

    private int aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, List list) {
        assert (sFSkillConstants$ProgressTypes != null);
        assert (sFGUID != null);
        assert (list != null);
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            chj chj2 = (chj)list.get(i);
            assert (chj2.ogl == sFSkillConstants$ProgressTypes);
            if (!chj2.eer.equals(sFGUID)) continue;
            return i;
        }
        return -1;
    }

    private int aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d, List list) {
        assert (sFSkillConstants$ProgressTypes != null);
        assert (sFGUID != null);
        assert (list != null);
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            chj chj2 = (chj)list.get(i);
            assert (chj2.ogl == sFSkillConstants$ProgressTypes);
            if (!chj2.eer.equals(sFGUID) || chj2.ogo != d) continue;
            return i;
        }
        return -1;
    }

    private chj aad(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$ProgressTypes != null);
        assert (sFGUID != null);
        List list = (List)this.pcq.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            return null;
        }
        int n = this.aaa(sFSkillConstants$ProgressTypes, sFGUID, list);
        if (n < 0) {
            return null;
        }
        return (chj)list.get(n);
    }

    private boolean aab(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d) {
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "SFProgressbarManager", "removeDelayedProgressbar() ProgressType is null.");
            return false;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFProgressbarManager", "removeDelayedProgressbar() ObjectGUID is null.");
            return false;
        }
        if (sFSkillConstants$ProgressTypes == SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART && d <= 0.0) {
            nhv.aav(5, "SFProgressbarManager", "removeDelayedProgressbar() TimeEnd is invalid.");
            return false;
        }
        Iterator iterator = this.pcr.iterator();
        while (iterator.hasNext()) {
            chj chj2 = (chj)iterator.next();
            if (chj2.ogl != sFSkillConstants$ProgressTypes || !chj2.eer.equals(sFGUID) || chj2.ogo != d) continue;
            iterator.remove();
            return true;
        }
        return false;
    }

    private void aaa(chj chj2) {
        assert (chj2 != null);
        assert (!chj2.ogm);
        assert (!this.oxy.gvu());
        if (this.onq == null) {
            return;
        }
        esh esh2 = (esh)this.MessageDelegator.aap(12809, this.GUID, this.onq);
        esh2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(chj2.ogl);
        esh2.ili = chj2.eer;
        esh2.afyd = chj2.pcp;
        esh2.gnu = chj2.gnu;
        esh2.ogn = chj2.ogn;
        esh2.ogo = chj2.ogo;
        this.MessageDelegator.abc(esh2);
        chj2.ogm = true;
    }

    private void aae(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        assert (!this.oxy.gvu());
        if (this.onq == null) {
            return;
        }
        esh esh2 = (esh)this.MessageDelegator.aap(12809, this.GUID, this.onq);
        esh2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(sFSkillConstants$ProgressTypes);
        esh2.ili = sFGUID;
        esh2.ogo = 0.0;
        this.MessageDelegator.abc(esh2);
    }

    private void aaa(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, double d) {
        assert (!this.oxy.gvu());
        if (this.onq == null) {
            return;
        }
        esi esi2 = (esi)this.MessageDelegator.aap(12814, this.GUID, this.onq);
        esi2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(sFSkillConstants$ProgressTypes);
        esi2.afye = d;
        this.MessageDelegator.abc(esi2);
    }
}

