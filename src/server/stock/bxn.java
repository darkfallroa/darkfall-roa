// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

public class bxn
extends esw {
    private final Map dei = new EnumMap(SFSkillConstants$ProgressTypes.class);
    private final List dej = kvs.cgy();
    private dll iL = null;
    private SFGUID dek = null;

    public bxn(dll dll2) {
        this.iL = dll2;
    }

    public SFGUID YB() {
        return this.dek;
    }

    public void dT(SFGUID sFGUID) {
        this.dek = sFGUID;
    }

    public boolean a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "SFProgressbarManager", "containsProgressbar() ProgressType is null.");
            return false;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFProgressbarManager", "containsProgressbar() ObjectGUID is null.");
            return false;
        }
        return this.d(sFSkillConstants$ProgressTypes, sFGUID) != null;
    }

    public void YC() {
        if (this.dej.isEmpty()) {
            return;
        }
        int n2 = this.dej.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            crj crj2 = (crj)this.dej.get(i2);
            this.a(crj2.dWn, crj2.bT, crj2.anS, crj2.btc, crj2.btd, crj2.dWp);
        }
        this.dej.clear();
    }

    public void a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d2, double d3) {
        crj crj2 = new crj();
        crj2.dWn = sFSkillConstants$ProgressTypes;
        crj2.bT = sFGUID;
        crj2.dWo = false;
        crj2.dWp = false;
        crj2.anS = d2;
        crj2.btc = d3;
        crj2.btd = d3;
        this.dej.add(crj2);
    }

    public void b(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d2, double d3) {
        this.a(sFSkillConstants$ProgressTypes, sFGUID, d2, d3, d3, false);
    }

    public void a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d2, double d3, boolean bl2) {
        this.a(sFSkillConstants$ProgressTypes, sFGUID, d2, d3, d3, bl2);
    }

    public void a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d2, double d3, double d4, boolean bl2) {
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() ProgressType is null.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() ObjectGUID is null.");
            return;
        }
        if (d2 < 0.0) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() TimeStart is invalid.");
            return;
        }
        if (d3 <= 0.0) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() TimeRequired is invalid.");
            return;
        }
        if (d4 <= 0.0) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() TimeEnd is invalid.");
            return;
        }
        if (d3 < d2) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() TimeRequired < TimeStart.");
            return;
        }
        if (d4 < d3) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() TimeEnd < TimeRequired.");
            return;
        }
        crj crj2 = new crj();
        crj2.dWn = sFSkillConstants$ProgressTypes;
        crj2.bT = sFGUID;
        crj2.anS = d2;
        crj2.btc = d3;
        crj2.btd = d4;
        crj2.dWo = false;
        crj2.dWp = bl2;
        List list = (List)this.dei.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            list = kvs.Il(2);
            this.dei.put(sFSkillConstants$ProgressTypes, list);
        } else if (this.a(sFSkillConstants$ProgressTypes, sFGUID, list) >= 0) {
            dkh.c(5, "SFProgressbarManager", "createProgressbar() Progressbar already exists.");
            dkh.c(5, "SFProgressbarManager", "createProgressbar() ProgressType='" + (Object)((Object)sFSkillConstants$ProgressTypes) + "' ObjectGUID=" + sFGUID);
            return;
        }
        list.add(crj2);
        this.a(crj2);
        if (sFSkillConstants$ProgressTypes == SFSkillConstants$ProgressTypes.PROGRESS_BREATH) {
            this.b(sFSkillConstants$ProgressTypes, sFGUID);
        }
    }

    public boolean a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        if (this.dei == null) {
            return false;
        }
        if (this.dei.isEmpty()) {
            return false;
        }
        List list = (List)this.dei.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            return false;
        }
        return !list.isEmpty();
    }

    public void b(double d2, double d3, double d4) {
        this.a(SFSkillConstants$ProgressTypes.PROGRESS_RESPAWN, this.GUID, d2, d3, d4, false);
    }

    public crj[] YD() {
        ArrayList arrayList = kvs.Il(2);
        for (List list : this.dei.values()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                arrayList.add(((crj)list.get(i2)).aiU());
            }
        }
        crj[] crjArray = new crj[arrayList.size()];
        arrayList.toArray(crjArray);
        return crjArray;
    }

    public void YE() {
        if (this.a(SFSkillConstants$ProgressTypes.PROGRESS_BREATH, this.iL.getGUID())) {
            this.e(SFSkillConstants$ProgressTypes.PROGRESS_BREATH, this.iL.getGUID());
        }
    }

    public void kc(int n2) {
        SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes = SFSkillConstants$ProgressTypes.getProgressTypeFromMessage(n2);
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarCanceled() Invalid ProgressTypeOrdinal provided: " + n2);
            return;
        }
        List list = (List)this.dei.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarCanceled() Could not find a progressbarinfo with progresstype " + (Object)((Object)sFSkillConstants$ProgressTypes));
            return;
        }
        if (list.isEmpty()) {
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarCanceled() InfoList is empty.");
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarCanceled() Could not find a progressbarinfo with progresstype " + (Object)((Object)sFSkillConstants$ProgressTypes));
            this.dei.remove((Object)sFSkillConstants$ProgressTypes);
            return;
        }
        if (list.size() > 1) {
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarCanceled() InfoList contains more than one progressbarinfo.");
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarCanceled() Unable to find the progressbarinfo to remove.");
            int n3 = list.size();
            for (int i2 = 0; i2 < n3; ++i2) {
            }
            return;
        }
        crj crj2 = (crj)list.get(0);
        this.iL.aty().lz(crj2.bT);
    }

    public void b(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarChanged() ProgressType is null.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFProgressbarManager", "notifyProgressbarChanged() ObjectGUID is null.");
            return;
        }
        switch (sFSkillConstants$ProgressTypes) {
            case PROGRESS_BREATH: {
                efr efr2 = this.iL.aup().jt(1504);
                if (efr2 == null) {
                    dkh.c(5, "SFProgressbarManager", "notifyProgressbarChanged() Could not find attribute 'Breath'");
                    return;
                }
                efr efr3 = this.iL.aup().jt(nc.k(1504, 2));
                if (efr3 == null) {
                    dkh.c(5, "SFProgressbarManager", "notifyProgressbarChanged() Could not find attribute 'Breath Max'");
                    return;
                }
                if (efr2.OX() >= efr3.OX()) {
                    if (!this.a(sFSkillConstants$ProgressTypes, sFGUID)) break;
                    this.c(sFSkillConstants$ProgressTypes, sFGUID);
                    break;
                }
                if (this.a(sFSkillConstants$ProgressTypes, sFGUID)) {
                    this.a(sFSkillConstants$ProgressTypes, efr2.OX());
                    break;
                }
                efr efr4 = this.iL.aup().jt(nc.k(1504, 1));
                if (efr4 == null) {
                    dkh.c(5, "SFProgressbarManager", "notifyProgressbarChanged() Could not find attribute 'Breath Min'");
                    return;
                }
                this.b(sFSkillConstants$ProgressTypes, sFGUID, efr4.OX(), efr3.OX());
                break;
            }
            default: {
                dkh.c(5, "SFProgressbarManager", "notifyProgressbarChanged() Invalid progresstype provided: " + (Object)((Object)sFSkillConstants$ProgressTypes));
                return;
            }
        }
    }

    public void c(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$ProgressTypes != SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART);
        this.a(sFSkillConstants$ProgressTypes, sFGUID, 0.0);
    }

    public void a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d2) {
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "SFProgressbarManager", "removeProgressbar() ProgressType is null.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFProgressbarManager", "removeProgressbar() ObjectGUID is null.");
            return;
        }
        if (sFSkillConstants$ProgressTypes == SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART && d2 <= 0.0) {
            dkh.c(5, "SFProgressbarManager", "removeProgressbar() TimeEnd is invalid.");
            return;
        }
        List list = (List)this.dei.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            if (this.b(sFSkillConstants$ProgressTypes, sFGUID, d2)) {
                return;
            }
            dkh.c(5, "SFProgressbarManager", "removeProgressbar(1) Could not find progressbarlist.");
            dkh.c(5, "SFProgressbarManager", "removeProgressbar(1) ProgressType='" + (Object)((Object)sFSkillConstants$ProgressTypes) + "' ObjectGUID=" + sFGUID);
            return;
        }
        int n2 = -1;
        if (d2 > 0.0) {
            n2 = this.a(sFSkillConstants$ProgressTypes, sFGUID, d2, list);
            if (n2 < 0) {
                if (this.b(sFSkillConstants$ProgressTypes, sFGUID, d2)) {
                    return;
                }
                return;
            }
        } else {
            n2 = this.a(sFSkillConstants$ProgressTypes, sFGUID, list);
            if (n2 < 0) {
                if (this.b(sFSkillConstants$ProgressTypes, sFGUID, d2)) {
                    return;
                }
                dkh.c(5, "SFProgressbarManager", "removeProgressbar() Could not find progressbar in list.");
                dkh.c(5, "SFProgressbarManager", "removeProgressbar() ProgressType='" + (Object)((Object)sFSkillConstants$ProgressTypes) + "' ObjectGUID=" + sFGUID);
                return;
            }
        }
        crj crj2 = (crj)list.remove(n2);
        if (!crj2.dWo) {
            // empty if block
        }
        this.e(sFSkillConstants$ProgressTypes, sFGUID);
    }

    public void YF() {
        this.c(SFSkillConstants$ProgressTypes.PROGRESS_RESPAWN, this.GUID);
    }

    public void YG() {
        if (this.dek == null) {
            dkh.c(5, "SFProgressbarManager", "startAllProgressbars() ProgressListenerGUID is not set for " + this.iL);
            return;
        }
        if (this.dei.isEmpty()) {
            return;
        }
        for (List list : this.dei.values()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                crj crj2 = (crj)list.get(i2);
                if (crj2.dWo) continue;
                this.a(crj2);
            }
        }
    }

    private void BL() {
        if (this.dei.isEmpty()) {
            return;
        }
        for (List list : this.dei.values()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                crj crj2 = (crj)list.get(i2);
            }
        }
    }

    private int a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, List list) {
        assert (sFSkillConstants$ProgressTypes != null);
        assert (sFGUID != null);
        assert (list != null);
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            crj crj2 = (crj)list.get(i2);
            assert (crj2.dWn == sFSkillConstants$ProgressTypes);
            if (!crj2.bT.equals(sFGUID)) continue;
            return i2;
        }
        return -1;
    }

    private int a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d2, List list) {
        assert (sFSkillConstants$ProgressTypes != null);
        assert (sFGUID != null);
        assert (list != null);
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            crj crj2 = (crj)list.get(i2);
            assert (crj2.dWn == sFSkillConstants$ProgressTypes);
            if (!crj2.bT.equals(sFGUID) || crj2.btd != d2) continue;
            return i2;
        }
        return -1;
    }

    private crj d(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$ProgressTypes != null);
        assert (sFGUID != null);
        List list = (List)this.dei.get((Object)sFSkillConstants$ProgressTypes);
        if (list == null) {
            return null;
        }
        int n2 = this.a(sFSkillConstants$ProgressTypes, sFGUID, list);
        if (n2 < 0) {
            return null;
        }
        return (crj)list.get(n2);
    }

    private boolean b(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID, double d2) {
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "SFProgressbarManager", "removeDelayedProgressbar() ProgressType is null.");
            return false;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFProgressbarManager", "removeDelayedProgressbar() ObjectGUID is null.");
            return false;
        }
        if (sFSkillConstants$ProgressTypes == SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART && d2 <= 0.0) {
            dkh.c(5, "SFProgressbarManager", "removeDelayedProgressbar() TimeEnd is invalid.");
            return false;
        }
        Iterator iterator = this.dej.iterator();
        while (iterator.hasNext()) {
            crj crj2 = (crj)iterator.next();
            if (crj2.dWn != sFSkillConstants$ProgressTypes || !crj2.bT.equals(sFGUID) || crj2.btd != d2) continue;
            iterator.remove();
            return true;
        }
        return false;
    }

    private void a(crj crj2) {
        assert (crj2 != null);
        assert (!crj2.dWo);
        assert (!this.iL.isServerObject());
        if (this.dek == null) {
            return;
        }
        bas bas2 = (bas)this.MessageDelegator.a(12808, this.GUID, this.dek);
        bas2.bta = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(crj2.dWn);
        bas2.Mb = crj2.bT;
        bas2.btb = crj2.dWp;
        bas2.anS = crj2.anS;
        bas2.btc = crj2.btc;
        bas2.btd = crj2.btd;
        this.MessageDelegator.d(bas2);
        crj2.dWo = true;
    }

    private void e(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, SFGUID sFGUID) {
        assert (!this.iL.isServerObject());
        if (this.dek == null) {
            return;
        }
        bas bas2 = (bas)this.MessageDelegator.a(12808, this.GUID, this.dek);
        bas2.bta = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(sFSkillConstants$ProgressTypes);
        bas2.Mb = sFGUID;
        bas2.btd = 0.0;
        this.MessageDelegator.d(bas2);
    }

    private void a(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes, double d2) {
        assert (!this.iL.isServerObject());
        if (this.dek == null) {
            return;
        }
        jyl jyl2 = (jyl)this.MessageDelegator.a(12813, this.GUID, this.dek);
        jyl2.bta = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(sFSkillConstants$ProgressTypes);
        jyl2.jVH = d2;
        this.MessageDelegator.d(jyl2);
    }
}

