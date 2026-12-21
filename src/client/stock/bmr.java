// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bmr
extends cgf
implements dua {
    private duc laf;
    private static final int lag = 0;
    private static final int chky = 1;
    private static final double chkz = 60.0;
    private static final double chla = 300.0;
    private final List lah = ner.rzj();
    private final Map lai = ner.rzk();
    private boolean chlb = false;
    private final Map chlc = ner.rzk();
    private long chld = 0L;
    private long chle = 0L;
    private long chlf = 0L;
    private long chlg = 0L;
    private long chlh = 0L;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 18757: {
                this.aaa((evl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.laf = new duc(1.0, this, 0);
        this.laf.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.laf);
        duc duc2 = new duc(60.0, this, 1);
        duc2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(duc2);
    }

    @Override
    public void aha(int n) {
        if (n == 1) {
            this.vib();
            return;
        }
        if (n != 0) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.getGUID(), net.aagg);
        this.MessageDelegator.abd(ewp2);
    }

    private void aaa(ewq ewq2) {
        if (ewq2.aght == null || ewq2.aght.length == 0) {
            return;
        }
        this.lah.clear();
        this.lai.clear();
        this.chlc.clear();
        int[] nArray = ewq2.cdqs;
        if (!(nArray != null && nArray.length >= ewq2.aght.length || this.chlb)) {
            this.chlb = true;
            nhv.aav(4, "SFNearestCityForwarderServer", "handleCityListResponseMessage: OwningRaceAllianceOrdinals is " + (String)(nArray == null ? "null" : "short (" + nArray.length + " of " + ewq2.aght.length + ")") + " -- every holding without an ordinal reads as unowned and can never be selected, so prosperity from harvesting and monster kills will not be awarded.");
        }
        for (int i = 0; i < ewq2.aght.length; ++i) {
            int n = nArray != null && i < nArray.length ? nArray[i] : SFRaceAlliance.UNKNOWN.ordinal();
            this.lah.add(new bnj(ewq2.aghs[i], ewq2.aghr[i], ewq2.aght[i], SFCityType.getValueByOrdinal(ewq2.aghq[i]), n));
        }
        if (!this.lah.isEmpty() && this.laf != null) {
            this.laf.afw(300.0);
        }
    }

    private void aaa(evl evl2) {
        boolean bl;
        bnj bnj2 = this.aaf(evl2);
        boolean bl2 = bl = bnj2 != null;
        if (bnj2 == null && (bnj2 = this.aab(evl2)) == null) {
            bnj2 = bnj.aaa(this.lah, evl2.ageo, this.aun(evl2.goz), this.aum(evl2.goz));
            this.aaa(evl2, bnj2);
        }
        if (bl) {
            ++this.chld;
        } else if (bnj2 != null) {
            ++this.chle;
        } else {
            ++this.chlf;
        }
        if (bnj2 == null) {
            return;
        }
        nhv.acv("SFNearestCityForwarderServer", "Delegating AOI message to " + bnj2.lcx);
        evl2.bfa(bnj2.lcy);
        this.MessageDelegator.abd(evl2);
    }

    private bnj aaf(evl evl2) {
        if (evl2.goz == 2) {
            return null;
        }
        if (evl2.bbgd == null) {
            this.aag(evl2);
            return null;
        }
        int n = this.lah.size();
        for (int i = 0; i < n; ++i) {
            bnj bnj2 = (bnj)this.lah.get(i);
            if (!bnj2.lcy.equals(evl2.bbgd)) continue;
            if (!bnj2.lcz.isFaction()) {
                ++this.chlh;
                return null;
            }
            if (bnj2.afsf == SFRaceAlliance.UNKNOWN.ordinal()) {
                ++this.chlh;
                this.aab(evl2, bnj2);
                return null;
            }
            if (bnj2.afsf != evl2.agek) {
                ++this.chlh;
                this.aab(evl2, bnj2);
                return null;
            }
            this.aag(evl2);
            SFVector3 sFVector3 = new SFVector3(evl2.ageo.x, 0.0f, evl2.ageo.z);
            if (bnj2.lcw.distanceLength(sFVector3) > this.aum(evl2.goz)) {
                ++this.chlg;
                return null;
            }
            return bnj2;
        }
        ++this.chlh;
        return null;
    }

    private void aab(evl evl2, bnj bnj2) {
        if (evl2.agej == null) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.chlc.get(evl2.agej);
        if (sFGUID != null && sFGUID.equals(bnj2.lcy)) {
            return;
        }
        this.chlc.put(evl2.agej, bnj2.lcy);
        qsk qsk2 = (qsk)this.MessageDelegator.aap(18768, this.getGUID(), evl2.agej);
        qsk2.lbi = bnj2.lcx;
        this.MessageDelegator.abd(qsk2);
    }

    private void aag(evl evl2) {
        if (evl2.agej == null) {
            return;
        }
        this.chlc.remove(evl2.agej);
    }

    private void vib() {
        int n = 0;
        int n2 = 0;
        int n3 = this.lah.size();
        for (int i = 0; i < n3; ++i) {
            bnj bnj2 = (bnj)this.lah.get(i);
            if (bnj2.lcz == null || !bnj2.lcz.isFaction()) continue;
            ++n;
            if (bnj2.afsf == SFRaceAlliance.UNKNOWN.ordinal()) continue;
            ++n2;
        }
        nhv.aav(2, "SFNearestCityForwarderServer", "reportRoutingCounters: 60s window -- declared=" + this.chld + " nearest=" + this.chle + " discarded=" + this.chlf + " | declarationFellThrough: outOfRange=" + this.chlg + " notInForce=" + this.chlh + " | holdings=" + n + " owned=" + n2);
        this.chld = 0L;
        this.chle = 0L;
        this.chlf = 0L;
        this.chlg = 0L;
        this.chlh = 0L;
    }

    private bnj aab(evl evl2) {
        if (!this.aac(evl2)) {
            return null;
        }
        return (bnj)this.lai.get(evl2.ageo);
    }

    private void aaa(evl evl2, bnj bnj2) {
        if (bnj2 == null) {
            return;
        }
        if (!this.aac(evl2)) {
            return;
        }
        this.lai.put(evl2.ageo, bnj2);
    }

    private boolean aac(evl evl2) {
        return evl2.goz == 0 && evl2.agen != SFResourceConstants.vbm;
    }

    private float aum(int n) {
        return SFGamelogicInfo.sdx().getProsperityRange();
    }

    private float aun(int n) {
        return -1.0f;
    }
}

