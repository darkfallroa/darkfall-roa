// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dio
extends din {
    private aiq dxg;
    private dhj xbb = new dhj(true);
    private final int xbc = 1;
    private double qyp = 0.0;
    private double xbd = 0.0;
    private int xbe = 5;
    private double xbf = 60.0;
    private dhn xbg;
    private boolean xbh = true;
    private boolean xbi = false;
    private boolean xbj = false;
    long xbk = 0L;

    public dio(aiq aiq2) {
        this.dxg = aiq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.xba == null || this.xba.isEmpty() || this.xaz == null || this.xaz.isEmpty()) {
            return;
        }
        if (this.xbk > 0L && this.dxg.awu()) {
            while (this.xbk > 0L) {
                --this.xbk;
                if (this.xba.isEmpty()) {
                    this.xbk = 0L;
                    break;
                }
                this.isp();
            }
        }
        if (sFGameTime.TotalTime >= this.qyp) {
            this.qyp = sFGameTime.TotalTime + this.xbf;
            if (!this.dxg.isReadyToRun() || !this.dxg.awu()) {
                ++this.xbk;
                return;
            }
            this.isp();
        }
        if (this.xbi) {
            this.vzz();
        }
        if (this.xbj) {
            this.isr();
        }
    }

    private void isp() {
        Object object;
        if (this.xba.isEmpty()) {
            return;
        }
        dhn dhn2 = (dhn)this.xba.get(0);
        if (dhn2 == null) {
            return;
        }
        if (this.xbg != dhn2) {
            object = this.xba.iterator();
            while (object.hasNext()) {
                dhn dhn3 = (dhn)object.next();
                dhn3.setActive(false);
            }
            this.xbg = dhn2;
            this.xbg.setActive(true);
            this.xbi = true;
        }
        if ((object = (dhf)this.xaz.get(dhn2.aod())) != null) {
            if (((dhf)object).iox()) {
                this.aab(dhn2);
                this.xbj = false;
                if (this.dxg.awu()) {
                    this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_AT_CEILING, SFSkillConstants.bwp(((dhf)object).aod()), new nls((int)((dhf)object).iop()));
                }
            } else if (dhn2.fns() <= 0.0f) {
                this.aab(dhn2);
            } else {
                this.aaa(dhn2, 1);
            }
            if (dhn2.fns() <= 0.0f) {
                this.aab(dhn2);
            }
        }
    }

    private void aab(dhn dhn2) {
        this.xba.remove(dhn2);
        if (this.dxg.awu()) {
            this.xbi = true;
            this.xbj = true;
        }
    }

    private void aaa(dhn dhn2, int n) {
        dhf dhf2 = (dhf)this.xaz.get(dhn2.aod());
        boolean bl = dhc.eqs(dhf2.aod());
        float f = qzs.aaa(dhf2.cce(), bl, dhn2.iqk());
        if (f <= 0.0f) {
            this.aab(dhn2);
            this.xbj = false;
            return;
        }
        float f2 = qzs.bfu(dhn2.iql());
        float f3 = qzs.aac(dhf2.cce(), bl, dhn2.iqk()) * f2;
        if (this.dxg.axn() == null || dhf2.ioi() == null) {
            return;
        }
        f3 = this.dxg.axn().aad(dhf2, f3);
        if (f3 > 0.0f && dhf2 instanceof dhe) {
            ((dhe)dhf2).akt(f3);
        } else if (f3 > 0.0f && dhf2 instanceof djq) {
            ((djq)dhf2).amb(f3);
        }
        dol[] dolArray = dhf2.iom();
        if (dolArray == null || dolArray.length == 0) {
            return;
        }
        int n2 = dolArray.length;
        for (int i = 0; i < n2; ++i) {
            if (dolArray[i] instanceof dom) {
                this.dxg.axn().aaa((dom)dolArray[i], f / 60.0f);
                continue;
            }
            if (dolArray[i] instanceof don) {
                this.dxg.axn().aaa((don)dolArray[i], f / 60.0f, false, null);
                continue;
            }
            nhv.aav(5, "SFOfflineResearchManager", "tickSkillItem() Xp heir " + i + " for skill '" + dhf2.ioq() + "' has unknown type: " + String.valueOf(dolArray[i]));
        }
        dhn2.ale(1.0f / (float)n);
        if (dhn2.fns() <= 0.0f) {
            this.aab(dhn2);
        }
    }

    public void xgf() {
        this.fei(11328);
        this.fei(11344);
    }

    public int xgg() {
        return this.fej(11328);
    }

    public int xgh() {
        return this.fej(11344);
    }

    public boolean xgi() {
        return this.xgg() >= 5 && this.xgh() >= 1;
    }

    public void xgj() {
        this.aov(11328, Math.max(0, this.xgg() - 5));
        this.aov(11344, Math.max(0, this.xgh() - 1));
    }

    public int aot(int n, int n2) {
        if (n2 <= 0) {
            return 0;
        }
        boolean bl = this.dxg.bas();
        if (n == rnn.xfz()) {
            return Math.max(0, Math.min(n2, rnn.bxl(bl) - this.xgg()));
        }
        if (n == rnn.xga()) {
            int n3 = rnn.bxm(bl) - this.xgh();
            if (n3 <= 0) {
                return 0;
            }
            int n4 = (n3 + 10 - 1) / 10;
            return Math.min(n2, n4);
        }
        return 0;
    }

    public void aou(int n, int n2) {
        if (n2 <= 0) {
            return;
        }
        if (n == rnn.xfz()) {
            this.aov(11328, this.xgg() + n2);
        } else if (n == rnn.xga()) {
            this.aov(11344, this.xgh() + n2 * 10);
        }
    }

    private afo vjq() {
        if (this.dxg.axi() == null) {
            return null;
        }
        return this.dxg.axi().gvx();
    }

    private afx fei(int n) {
        afo afo2 = this.vjq();
        if (afo2 == null) {
            return null;
        }
        afx afx2 = afo2.adi(n);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(n);
            afo2.aab(afx2);
        }
        return afx2;
    }

    private int fej(int n) {
        afo afo2 = this.vjq();
        afx afx2 = afo2 == null ? null : afo2.adi(n);
        return afx2 == null ? 0 : afx2.aop();
    }

    private void aov(int n, int n2) {
        afx afx2 = this.fei(n);
        if (afx2 != null) {
            afx2.aet(n2);
        }
    }

    public void dwf() {
        if (!this.dxg.azx().isAdmin()) {
            nhv.acz("SFResearchManagerServer", "wipeAllResearch() only Admins can wipe their research queue");
            return;
        }
        this.xba.clear();
        this.xbi = true;
    }

    @Override
    public boolean aaa(dhn dhn2) {
        boolean bl = super.aaa(dhn2);
        if (bl) {
            this.xbi = true;
        }
        return bl;
    }

    public void aan(mbe mbe2) {
        Object object;
        int n;
        HashMap<Integer, dhf> hashMap = new HashMap<Integer, dhf>();
        for (int i = 0; i < mbe2.ajdd.xqc.length; ++i) {
            n = mbe2.ajdd.xqc[i];
            float f = mbe2.ajdd.bjbo[i];
            object = this.xbb.bxw(n);
            if (object == null) continue;
            ((dhf)object).aku(f);
            hashMap.put(n, (dhf)object);
        }
        this.xaz = new HashMap(hashMap);
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (n = 0; n < mbe2.bjbd.length; ++n) {
            mbh mbh2 = mbe2.bjbd[n];
            object = new dhn();
            ((dhn)object).aep(mbh2.wxh);
            ((dhn)object).aai(mbh2.ggx);
            ((dhn)object).bya(mbh2.wxi);
            ((dhn)object).alc(mbh2.wxj);
            ((dhn)object).ald(mbh2.wxk);
            ((dhn)object).aex((dhf)this.xaz.get(((dhn)object).aod()));
            arrayList.add(object);
        }
        this.xba = new ArrayList(arrayList);
        this.xbk = mbe2.bjba;
    }

    public void vzy() {
        if (this.xba == null || this.xba.isEmpty()) {
            return;
        }
        int n = 0;
        for (dhn dhn2 : this.xba) {
            if (dhn2 == null || dhn2.fns() <= 5.0f) continue;
            dhn2.ald(5.0f);
            ++n;
        }
        if (n > 0) {
            long l = this.xbk;
            this.xbk = 0L;
            nhv.aav(2, "SFResearchManagerServer", "retimeLegacyQueue() PSO " + String.valueOf(this.dxg.getGUID()) + " re-timed " + n + " legacy research item(s) to 5 ticks; discarded " + l + " banked offline tick(s).");
        }
    }

    public void aao(mbe mbe2) {
        if (this.xba == null) {
            mbe2.aaa(new mbh[0]);
            return;
        }
        mbh[] mbhArray = new mbh[this.xba.size()];
        mbe2.bjba = (int)this.xbk;
        for (int i = 0; i < this.xba.size(); ++i) {
            dhn dhn2 = (dhn)this.xba.get(i);
            mbhArray[i] = new mbh();
            mbhArray[i].wxh = dhn2.aod();
            mbhArray[i].ggx = dhn2.getResourceType();
            mbhArray[i].wxi = dhn2.iqk();
            mbhArray[i].wxj = dhn2.iql();
            mbhArray[i].wxk = dhn2.fns();
        }
        mbe2.aaa(mbhArray);
    }

    public void isq() {
        this.vzz();
    }

    private void isr() {
        this.xbj = false;
        this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_COMPLETED);
    }

    public void vzz() {
        Object object;
        int n;
        if (!this.dxg.awu()) {
            return;
        }
        this.xbi = false;
        int[] nArray = this.dxg.azn();
        int[] nArray2 = this.dxg.ifp();
        int[] nArray3 = this.dxg.vzo();
        ArrayList<dhn> arrayList = new ArrayList<dhn>();
        if (this.xba != null) {
            for (n = 0; n < this.xba.size(); ++n) {
                object = (dhn)this.xba.get(n);
                if (object == null || ((dhn)object).fns() <= 0.0f) continue;
                arrayList.add(((dhn)object).iqn());
            }
        }
        for (n = 0; n < nArray.length; ++n) {
            object = new dhn();
            ((dhn)object).aai(nArray[n]);
            ((dhn)object).aep(dhc.eqo(nArray[n]));
            ((dhn)object).bya(dhc.eqp(nArray[n]));
            arrayList.add((dhn)object);
        }
        for (n = 0; n < nArray2.length; ++n) {
            object = new dhn();
            ((dhn)object).aai(0);
            ((dhn)object).aep(nArray2[n]);
            ((dhn)object).bya(n < nArray3.length ? nArray3[n] : 1);
            arrayList.add((dhn)object);
        }
        SFGUID sFGUID = net.aal(net.bpct, this.dxg.axt(), this.dxg.getGUID().getObjectSpaceGUID());
        object = (gre)this.dxg.getMessageDelegator().aap(4637, this.dxg.getGUID(), sFGUID);
        ((gre)object).ajrj = arrayList.toArray(new dhn[arrayList.size()]);
        this.dxg.getMessageDelegator().abd((SFMessageBase)object);
    }

    private void aap(mbe mbe2) {
        if (this.xaz == null) {
            return;
        }
        Collection collection = this.xaz.values();
        int[] nArray = new int[collection.size()];
        float[] fArray = new float[collection.size()];
        int n = 0;
        for (dhf dhf2 : collection) {
            if (!(dhf2.getAdvancementRate() > 0.0f)) continue;
            nArray[n] = dhf2.aod();
            fArray[n] = dhf2.cce();
            ++n;
        }
        mbi mbi2 = new mbi();
        mbi2.bjbo = fArray;
        mbi2.xqc = nArray;
        mbe2.aab(mbi2);
    }

    public void aaq(mbe mbe2) {
        this.aao(mbe2);
        this.aap(mbe2);
    }
}

