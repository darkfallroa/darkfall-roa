// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAILocalTargetManagerComplex$SFAIVisibilityLines;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFAILocalTargetManagerComplex
extends bda {
    public static final float ill = 0.33f;
    private static final float ilm = 90.0f;
    private final LinkedHashSet iln = new LinkedHashSet();
    private final Map ilo = ner.rzk();
    private SFAIMonsterTarget ilp = null;
    private boolean chry = false;
    private float ilq = 0.0f;
    private final Map ilr = ner.rzk();
    private final Map ils = ner.rzk();
    private final SFVector3 ilt = new SFVector3();
    private final SFVector3 ilu = new SFVector3();
    private final SFVector3 ilv = new SFVector3();
    private final SFVector3 ilw = new SFVector3();
    private final SFVector3 ilx = new SFVector3();
    private float ily = 0.0f;
    private final SFVector3 ilz = new SFVector3();
    private double ima = 0.0;
    private double imb = 0.0;
    private final qdo cdxr = new qdo();
    private double auw;
    private final qdp cdxs = new qdn(this);
    private final rfc cmin = new rfc();

    public qdo utl() {
        return this.cdxr;
    }

    public void aac(SFAIMonsterTarget sFAIMonsterTarget, float f) {
        if (sFAIMonsterTarget == null) {
            return;
        }
        if (!sFAIMonsterTarget.dph() && !this.aar(sFAIMonsterTarget)) {
            return;
        }
        this.cdxr.aaa(sFAIMonsterTarget.cwn(), sFAIMonsterTarget, f * SFAIConstants.cdyr, this.auw);
    }

    public void abe(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget == null) {
            return;
        }
        this.cdxr.aab(sFAIMonsterTarget.cwn(), sFAIMonsterTarget, this.auw);
    }

    public SFAILocalTargetManagerComplex(SFAIMonster sFAIMonster) {
        super(sFAIMonster);
    }

    public boolean aaa(float f, boolean bl) {
        float f2 = this.ikg.ctq().dof();
        float f3 = f2 * f2;
        this.ilu.copyFrom(this.ikg.getPosition());
        this.ilu.y += f2;
        this.aac(f, 2.0f * f2);
        this.ilz.add(this.ilu);
        if (!bl) {
            for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
                if (sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.equals(this.imh) || !(sFAIMonsterTarget.getPosition().distanceLengthSquared(this.ikg.getPosition()) > f3) || !this.aaa(this.ilu, this.ilz, sFAIMonsterTarget, true)) continue;
                return false;
            }
        }
        this.ilz.y -= f2;
        return !this.aad(this.ikg.getPosition(), this.ilz);
    }

    @Override
    public boolean agf(boolean bl) {
        return this.aaa(this.ikg.cta() + (float)Math.PI, bl);
    }

    @Override
    public boolean agg(boolean bl) {
        return this.aaa(this.ikg.cta(), bl);
    }

    @Override
    public boolean agh(boolean bl) {
        return this.aaa(this.ikg.cta() - 1.5707964f, bl);
    }

    @Override
    public boolean agi(boolean bl) {
        return this.aaa(this.ikg.cta() + 1.5707964f, bl);
    }

    @Override
    public boolean cxi() {
        if (this.imh == null) {
            return true;
        }
        float f = SFVector3.distance(this.ikg.getPosition(), this.imh.getPosition());
        if (f < 0.1f + this.ikg.ctq().dof() + this.imh.dof()) {
            return false;
        }
        return !this.ikg.aab(this.imh, 0.9f);
    }

    @Override
    public boolean cxj() {
        return this.agh(false);
    }

    @Override
    public boolean cxk() {
        return this.agi(false);
    }

    @Override
    public boolean cxl() {
        return this.agg(false);
    }

    @Override
    public boolean cxm() {
        return this.agf(false);
    }

    @Override
    public void aaw(SFGameTime sFGameTime) {
        super.aaw(sFGameTime);
        this.auw = sFGameTime.TotalTime;
        if (SFAIConstants.cdyo) {
            float f = SFVector3.distance(this.ikg.getPosition(), this.ikg.ctd());
            if (f > SFAIConstants.cdyu) {
                if (!this.chry) {
                    this.cdxr.clear();
                    this.chry = true;
                } else {
                    this.cdxr.aaa(sFGameTime.TotalTime, this.cdxs);
                }
            } else {
                this.chry = false;
                this.cdxr.aaa(sFGameTime.TotalTime, this.cdxs);
            }
            return;
        }
        if (this.ilp != null) {
            boolean bl = false;
            if (!this.ikg.aab(this.ilp)) {
                bl = true;
            } else if (this.ilp.doz()) {
                bl = true;
            } else if ((float)sFGameTime.TotalTime - this.ily > 90.0f) {
                bl = true;
            }
            if (bl) {
                this.ilp = null;
                this.ilq = 0.0f;
                this.ily = 0.0f;
            }
        }
    }

    @Override
    public boolean cxn() {
        if (this.imh == null) {
            return false;
        }
        if (!this.cxp()) {
            return false;
        }
        return this.aaf(this.imh);
    }

    @Override
    public boolean aaf(SFAIMonsterTarget sFAIMonsterTarget) {
        SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
        SFVector3 sFVector32 = this.ikg.getPosition();
        for (SFAIMonsterTarget sFAIMonsterTarget2 : this.ikg.csy()) {
            if (sFAIMonsterTarget2.equals(this.ikg.ctq()) || sFAIMonsterTarget2.equals(sFAIMonsterTarget) || this.aar(sFAIMonsterTarget) || !this.aaa(sFVector32, sFVector3, sFAIMonsterTarget2, false)) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean cxo() {
        if (this.imh == null) {
            return false;
        }
        return this.iln.contains(this.imh);
    }

    @Override
    public boolean cxp() {
        return this.agj(true);
    }

    @Override
    public boolean agj(boolean bl) {
        return this.aaa(this.imh, bl);
    }

    @Override
    public boolean aag(SFAIMonsterTarget sFAIMonsterTarget) {
        if (!super.aag(sFAIMonsterTarget)) {
            return false;
        }
        if (sFAIMonsterTarget.dpt()) {
            return true;
        }
        if (sFAIMonsterTarget.equals(this.ilp)) {
            return true;
        }
        if (SFAIConstants.cdyo && this.cdxr.aaa(sFAIMonsterTarget.cwn(), this.auw, SFAIConstants.chsb)) {
            return true;
        }
        if (this.aai(sFAIMonsterTarget)) {
            return true;
        }
        if (this.aah(sFAIMonsterTarget)) {
            return true;
        }
        return this.aaa(sFAIMonsterTarget, false);
    }

    public void aab(mro mro2) {
        SFVector3 sFVector3 = (SFVector3)this.ils.remove(mro2.qvs());
        if (sFVector3 != null) {
            this.aaa(sFVector3, mro2.roh());
            return;
        }
        SFAIMonsterTarget sFAIMonsterTarget = (SFAIMonsterTarget)this.ilr.remove(mro2.qvs());
        this.aaa(sFAIMonsterTarget, mro2.roh());
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, float f, SFGameTime sFGameTime) {
        SFAIMonsterTarget sFAIMonsterTarget2;
        if (sFAIMonsterTarget == null) {
            return;
        }
        this.iln.remove(sFAIMonsterTarget);
        SFAIMonsterTarget sFAIMonsterTarget3 = sFAIMonsterTarget;
        if (sFAIMonsterTarget.dph() && sFAIMonsterTarget.dpb() && (sFAIMonsterTarget2 = sFAIMonsterTarget.vle()) != null && this.ikg.aab(sFAIMonsterTarget2) && this.aar(sFAIMonsterTarget2)) {
            sFAIMonsterTarget3 = sFAIMonsterTarget2;
        }
        if (SFAIConstants.cdyo && (sFAIMonsterTarget3.dph() || this.aar(sFAIMonsterTarget3))) {
            this.cdxr.aaa(sFAIMonsterTarget3.cwn(), sFAIMonsterTarget3, f, sFGameTime.TotalTime);
            return;
        }
        float f2 = ((float)sFGameTime.TotalTime - this.ily) / 90.0f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f2 * f < this.ilq) {
            return;
        }
        this.ilq = f;
        this.ily = (float)sFGameTime.TotalTime;
        this.ilp = sFAIMonsterTarget3;
    }

    @Override
    public void cxq() {
        SFAIMonsterTarget sFAIMonsterTarget = this.imh;
        this.wol();
        if (SFAIConstants.cmjk) {
            this.abg(sFAIMonsterTarget);
        }
    }

    private void abg(SFAIMonsterTarget sFAIMonsterTarget) {
        try {
            if (sFAIMonsterTarget != null && this.cmin.aaa(sFAIMonsterTarget.dpe(), this.imh != sFAIMonsterTarget, sFAIMonsterTarget.cto(), this.auw)) {
                this.aaa("dropped", sFAIMonsterTarget);
                return;
            }
            if (this.imh != null) {
                return;
            }
            SFAIMonsterTarget sFAIMonsterTarget2 = this.wok();
            if (this.cmin.aaa(false, sFAIMonsterTarget2 != null, this.auw)) {
                this.aaa("idle near", sFAIMonsterTarget2);
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private SFAIMonsterTarget wok() {
        float f = this.ikg.cth().dml();
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (sFAIMonsterTarget == null || !sFAIMonsterTarget.dpe() || !(sFAIMonsterTarget.cto() > 0.0f) || !this.aar(sFAIMonsterTarget) || !(SFVector3.distance(this.ikg.getPosition(), sFAIMonsterTarget.getPosition()) < f)) continue;
            return sFAIMonsterTarget;
        }
        return null;
    }

    private static String abh(SFAIMonsterTarget sFAIMonsterTarget) {
        return sFAIMonsterTarget == null ? "none" : SFGamelogicInfo.sby().dww(sFAIMonsterTarget.getResourceType());
    }

    private void aaa(String string, SFAIMonsterTarget sFAIMonsterTarget) {
        float f = SFVector3.distance(this.ikg.getPosition(), sFAIMonsterTarget.getPosition());
        StringBuilder stringBuilder = new StringBuilder(400);
        stringBuilder.append("mount target ").append(string).append(": ").append(SFGamelogicInfo.sby().dww(this.ikg.getResourceType())).append(' ').append(this.ikg.ctc()).append(" home=").append(this.ikg.ctd()).append(" mount=").append(SFAILocalTargetManagerComplex.abh(sFAIMonsterTarget)).append(' ').append(sFAIMonsterTarget.cwn()).append(" now=").append(SFAILocalTargetManagerComplex.abh(this.imh)).append(" d=").append(String.format("%.1f", Float.valueOf(f))).append(" tracked=").append(this.ikg.aab(sFAIMonsterTarget)).append(" enemy=").append(this.aar(sFAIMonsterTarget)).append(" hasThreat=").append(this.cdxr.bpp(sFAIMonsterTarget.cwn())).append(" hitWithin").append((int)SFAIConstants.chsb).append("s=").append(this.cdxr.aaa(sFAIMonsterTarget.cwn(), this.auw, SFAIConstants.chsb)).append(" smell=").append(this.aai(sFAIMonsterTarget)).append(" hear=").append(this.aah(sFAIMonsterTarget)).append('/').append(this.ikg.cth().dml()).append(" fov=").append(this.ikg.cth().dmk().isInFOV(f, this.aaq(sFAIMonsterTarget))).append(" blocked=").append(this.iln.contains(sFAIMonsterTarget)).append(" closest=").append(this.imk == sFAIMonsterTarget ? "this mount" : SFAILocalTargetManagerComplex.abh(this.imk)).append(" homeDist=").append(String.format("%.1f", Float.valueOf(SFVector3.distance(this.ikg.getPosition(), this.ikg.ctd())))).append(" leashWiped=").append(this.chry).append(' ').append(sFAIMonsterTarget.amc(this.auw));
        nhv.aav(3, "SFAIMountTarget", stringBuilder.toString());
    }

    private void wol() {
        if (SFAIConstants.cdyo) {
            this.utm();
            return;
        }
        if (SFAIConstants.dkw() < 0.5f && this.aao(this.ilp) < 4.0f) {
            this.imh = this.ilp;
            return;
        }
        if (SFAIConstants.dkw() < 0.6f && this.aao(this.imk) < 4.0f) {
            this.imh = this.imk;
            return;
        }
        if (SFAIConstants.dkw() < 0.7f && this.aao(this.ilp) < 7.5f) {
            this.imh = this.ilp;
            return;
        }
        if (SFAIConstants.dkw() < 0.8f && this.aao(this.imj) < 7.5f) {
            this.imh = this.imj;
            return;
        }
        if (SFAIConstants.dkw() < 0.9f && this.aao(this.imk) < 7.5f) {
            this.imh = this.imk;
            return;
        }
        this.imh = this.ilp != null ? this.ilp : this.imk;
    }

    @Override
    public void vig() {
        SFAIMonsterTarget sFAIMonsterTarget = this.imh;
        if (sFAIMonsterTarget == null) {
            return;
        }
        if (SFAIConstants.cdyo) {
            this.cdxr.bqx(sFAIMonsterTarget.cwn());
        }
        if (sFAIMonsterTarget.equals(this.ilp)) {
            this.ilp = null;
            this.ilq = 0.0f;
            this.ily = 0.0f;
        }
        this.imh = null;
    }

    private void utm() {
        SFGUID sFGUID = this.imh != null ? this.imh.cwn() : null;
        qdq qdq2 = this.cdxr.aaa(this.auw, sFGUID, this.cdxs);
        if (qdq2 != null && qdq2.cdxz != null) {
            this.imh = qdq2.cdxz;
            return;
        }
        this.imh = this.imk;
    }

    @Override
    public void cww() {
        this.iln.clear();
        this.ilo.clear();
    }

    public void aax(SFGameTime sFGameTime) {
        if (this.cye()) {
            if (sFGameTime.TotalTime > this.imb) {
                this.imb = sFGameTime.TotalTime + 1.0 + SFAIConstants.dkv() / 2.0;
                this.aaj(this.imh);
            }
        } else {
            this.imb = 0.0;
        }
        if (sFGameTime.TotalTime > this.ima) {
            this.ima = sFGameTime.TotalTime + 1.0 + (1.0 + SFAIConstants.dkv()) * Math.sqrt(Math.max(1, this.ikg.csy().size() - this.ikg.cti()));
            for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
                if (sFAIMonsterTarget.equals(this.ikg.ctq()) || !this.aar(sFAIMonsterTarget)) continue;
                this.aaj(sFAIMonsterTarget);
            }
        }
    }

    private void aaa(SFVector3 sFVector3, neu[] neuArray) {
        if (neuArray.length > 0) {
            return;
        }
        this.ikg.ctl().aae(sFVector3, this.ikg.ctq().getPosition());
    }

    private void aaa(SFAIMonsterTarget sFAIMonsterTarget, neu[] neuArray) {
        if (sFAIMonsterTarget == null) {
            return;
        }
        boolean[] blArray = new boolean[SFAILocalTargetManagerComplex$SFAIVisibilityLines.Values.size()];
        Arrays.fill(blArray, false);
        for (neu neu2 : neuArray) {
            SFAILocalTargetManagerComplex$SFAIVisibilityLines sFAILocalTargetManagerComplex$SFAIVisibilityLines = (SFAILocalTargetManagerComplex$SFAIVisibilityLines)((Object)SFAILocalTargetManagerComplex$SFAIVisibilityLines.Values.get(neu2.bpgz));
            if (sFAILocalTargetManagerComplex$SFAIVisibilityLines != SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_EYE && sFAILocalTargetManagerComplex$SFAIVisibilityLines != SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_LEG && sFAILocalTargetManagerComplex$SFAIVisibilityLines != SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_PELVIS) {
                return;
            }
            if (SFDarkfallConfig.sah() && (neu2.njy.getObjectSpaceGUID() != 5000 ? neu2.njy.getNodeID() != 7000 : neu2.njy.getNodeID() == 3)) continue;
            if (SFGamelogicInfo.sby().adz(neu2.ResourceType, SFResourceConstants.ucl) || sFAIMonsterTarget.dow() && SFGamelogicInfo.sby().adz(neu2.ResourceType, SFResourceConstants.unj) || sFAILocalTargetManagerComplex$SFAIVisibilityLines == SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_EYE && SFResourceConstants.bui(neu2.ResourceType)) continue;
            blArray[SFAILocalTargetManagerComplex$SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex$SFAIVisibilityLines)sFAILocalTargetManagerComplex$SFAIVisibilityLines)] = true;
        }
        this.ilo.remove(sFAIMonsterTarget);
        this.iln.remove(sFAIMonsterTarget);
        if (blArray[SFAILocalTargetManagerComplex$SFAIVisibilityLines.getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_PELVIS)] && blArray[SFAILocalTargetManagerComplex$SFAIVisibilityLines.getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_LEG)] && blArray[SFAILocalTargetManagerComplex$SFAIVisibilityLines.getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_EYE)]) {
            this.iln.add(sFAIMonsterTarget);
            return;
        }
        if (blArray[SFAILocalTargetManagerComplex$SFAIVisibilityLines.getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_EYE)]) {
            this.ilo.put(sFAIMonsterTarget, SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_EYE);
        } else if (blArray[SFAILocalTargetManagerComplex$SFAIVisibilityLines.getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_PELVIS)]) {
            this.ilo.put(sFAIMonsterTarget, SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_PELVIS);
        } else if (blArray[SFAILocalTargetManagerComplex$SFAIVisibilityLines.getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_LEG)]) {
            this.ilo.put(sFAIMonsterTarget, SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_LEG);
        }
    }

    private boolean aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f) {
        float f2 = (sFVector33.x - sFVector3.x) * (sFVector32.x - sFVector3.x) + (sFVector33.y - sFVector3.y) * (sFVector32.y - sFVector3.y) + (sFVector33.z - sFVector3.z) * (sFVector32.z - sFVector3.z);
        float f3 = (sFVector32.x - sFVector3.x) * (sFVector32.x - sFVector3.x) + (sFVector32.y - sFVector3.y) * (sFVector32.y - sFVector3.y) + (sFVector32.z - sFVector3.z) * (sFVector32.z - sFVector3.z);
        float f4 = f2 / f3;
        if (f4 < 0.0f) {
            return false;
        }
        if (f4 > 1.0f) {
            return false;
        }
        SFVector3.subtract(sFVector32, sFVector3, this.ilt);
        this.ilt.multiply(f4);
        this.ilt.add(sFVector3);
        float f5 = this.ilt.distanceLengthSquared(sFVector33);
        return f5 < f * f;
    }

    private boolean aad(SFVector3 sFVector3, SFVector3 sFVector32) {
        float f = 0.33f;
        SFVector3[] sFVector3Array = this.ikg.ctl().cyv();
        for (int i = 0; i < this.ikg.ctl().cyw(); ++i) {
            if (sFVector3Array[i] == null || !this.aaa(sFVector3, sFVector32, sFVector3Array[i], 0.33f)) continue;
            float f2 = SFVector3.distance(sFVector3, sFVector3Array[i]);
            if (f2 < 0.33f) {
                SFVector3.subtract(sFVector3Array[i], sFVector3, this.ilw);
                this.ilw.normalize();
                SFVector3.subtract(sFVector32, sFVector3, this.ilx);
                this.ilx.normalize();
                if (SFVector3.dot(this.ilw, this.ilx) < 0.0f) continue;
            }
            return true;
        }
        return false;
    }

    private boolean aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFAIMonsterTarget sFAIMonsterTarget, boolean bl) {
        if (sFAIMonsterTarget == null) {
            return false;
        }
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector32 == null) {
            return false;
        }
        float f = sFAIMonsterTarget.dof();
        this.ilv.copyFrom(sFAIMonsterTarget.getPosition());
        if (bl) {
            this.ilv.y += f;
        }
        return this.aaa(sFVector3, sFVector32, this.ilv, f);
    }

    private boolean aah(SFAIMonsterTarget sFAIMonsterTarget) {
        float f = this.ikg.cth().dml() * sFAIMonsterTarget.doo();
        float f2 = SFVector3.distanceSquared(sFAIMonsterTarget.getPosition(), this.ikg.getPosition());
        return f2 < f * f;
    }

    private boolean aai(SFAIMonsterTarget sFAIMonsterTarget) {
        if (!this.ikg.cth().dmt()) {
            return false;
        }
        float f = SFVector3.distanceSquared(sFAIMonsterTarget.getPosition(), this.ikg.getPosition());
        return f < 2500.0f;
    }

    private boolean aaa(SFAIMonsterTarget sFAIMonsterTarget, boolean bl) {
        if (sFAIMonsterTarget == null) {
            return false;
        }
        float f = this.ikg.getPosition().distanceLength(sFAIMonsterTarget.getPosition());
        if (!this.ikg.cth().dmk().isInFOV(f, this.aaq(sFAIMonsterTarget))) {
            return false;
        }
        if (!bl && !this.ikg.cth().dmp().isSpotted(f, this.ikg.ctu().getDayPeriod(), sFAIMonsterTarget.doo())) {
            return false;
        }
        if (bl && f < 4.0f) {
            return true;
        }
        return !this.iln.contains(sFAIMonsterTarget);
    }

    public void aah(SFVector3 sFVector3, float f) {
        int n;
        Object object;
        SFGUID[] sFGUIDArray = null;
        Collection collection = this.ikg.csy();
        if (collection.size() > 0) {
            sFGUIDArray = new SFGUID[collection.size()];
            object = collection.iterator();
            n = 0;
            while (object.hasNext()) {
                sFGUIDArray[n] = ((SFAIMonsterTarget)object.next()).cwn();
                ++n;
            }
        }
        object = (mhq)this.ikg.getMessageDelegator().aae(2823);
        n = 0xD | (this.ikg.ctq().dod() ? 0 : 16);
        ngy[] ngyArray = new ngy[]{new ngy()};
        ngyArray[0].avv = new SFVector3(sFVector3);
        ngyArray[0].avv.y += f;
        ngyArray[0].Direction = new SFVector3(0.0f, -1.0f, 0.0f);
        ngyArray[0].Length = 2.0f * f;
        ((mhq)object).aay(sFGUIDArray);
        ((mhq)object).aaa(ngyArray);
        ((mhq)object).dpp(n);
        ((mfr)object).blu(this.ikg.getGUID());
        ((mhj)object).dpl(0);
        this.ikg.getMessageDelegator().aaa((mfr)object);
        this.ils.put(((mhq)object).GUID, sFVector3);
    }

    private void aaj(SFAIMonsterTarget sFAIMonsterTarget) {
        SFGUID[] sFGUIDArray;
        SFGUID sFGUID = this.ikg.getGUID();
        float f = this.ikg.ctq().dok();
        if (sFAIMonsterTarget.doz()) {
            return;
        }
        SFVector3 sFVector3 = this.ikg.getPosition().createCopy();
        sFVector3.y += f;
        SFVector3.subtract(sFAIMonsterTarget.getPosition(), sFVector3, this.ilt);
        ngy[] ngyArray = new ngy[SFAILocalTargetManagerComplex$SFAIVisibilityLines.Values.size()];
        for (SFAILocalTargetManagerComplex$SFAIVisibilityLines sFAILocalTargetManagerComplex$SFAIVisibilityLines : SFAILocalTargetManagerComplex$SFAIVisibilityLines.Values) {
            sFGUIDArray = new ngy();
            sFGUIDArray.avv = sFVector3;
            boolean bl = false;
            switch (sFAILocalTargetManagerComplex$SFAIVisibilityLines.ordinal()) {
                case 0: {
                    sFGUIDArray.Direction = this.ilt.createCopy();
                    sFGUIDArray.Direction.y += sFAIMonsterTarget.dok() * 0.95f;
                    sFGUIDArray.Length = sFGUIDArray.Direction.length();
                    if (sFGUIDArray.Length < 0.001f) {
                        bl = true;
                        break;
                    }
                    sFGUIDArray.Direction.multiply(1.0f / sFGUIDArray.Length);
                    break;
                }
                case 2: {
                    sFGUIDArray.Direction = this.ilt.createCopy();
                    sFGUIDArray.Direction.y += sFAIMonsterTarget.dok() * 0.6f;
                    sFGUIDArray.Length = sFGUIDArray.Direction.length();
                    if (sFGUIDArray.Length < 0.001f) {
                        bl = true;
                        break;
                    }
                    sFGUIDArray.Direction.multiply(1.0f / sFGUIDArray.Length);
                    break;
                }
                case 1: {
                    sFGUIDArray.Direction = this.ilt.createCopy();
                    sFGUIDArray.Direction.y += sFAIMonsterTarget.dok() * 0.15f;
                    sFGUIDArray.Length = sFGUIDArray.Direction.length();
                    if (sFGUIDArray.Length < 0.001f) {
                        bl = true;
                        break;
                    }
                    sFGUIDArray.Direction.multiply(1.0f / sFGUIDArray.Length);
                }
            }
            ngyArray[sFAILocalTargetManagerComplex$SFAIVisibilityLines.ordinal()] = sFGUIDArray;
            if (!bl) continue;
            this.iln.remove(sFAIMonsterTarget);
            this.ilo.remove(sFAIMonsterTarget);
            return;
        }
        mhq mhq2 = (mhq)this.ikg.getMessageDelegator().aae(2823);
        int n = 13;
        sFGUIDArray = new SFGUID[]{this.ikg.ctc(), sFAIMonsterTarget.cwn()};
        mhq2.aay(sFGUIDArray);
        mhq2.aaa(ngyArray);
        mhq2.dpp(13);
        mhq2.blu(sFGUID);
        mhq2.dpl(0);
        this.ilr.put(mhq2.GUID, sFAIMonsterTarget);
        this.ikg.getMessageDelegator().aaa(mhq2);
    }

    private void aac(float f, float f2) {
        if ((double)f > Math.PI) {
            f -= (float)Math.PI * 2;
        } else if ((double)f < -Math.PI) {
            f += (float)Math.PI * 2;
        }
        SFAIConstants.aaa(f2, f, this.ilz);
    }

    public SFVector3 cxr() {
        SFVector3 sFVector3 = this.ikg.getPosition().createCopy();
        float f = (float)(Math.PI * 2 * SFAIConstants.dkv());
        float f2 = 0.33f * (2.0f + SFAIConstants.dkw());
        sFVector3.x = (float)((double)sFVector3.x + (double)f2 * Math.cos(f));
        sFVector3.z = (float)((double)sFVector3.z + (double)f2 * Math.sin(f));
        return sFVector3;
    }

    @Override
    public float aak(SFAIMonsterTarget sFAIMonsterTarget) {
        SFAILocalTargetManagerComplex$SFAIVisibilityLines sFAILocalTargetManagerComplex$SFAIVisibilityLines = (SFAILocalTargetManagerComplex$SFAIVisibilityLines)((Object)this.ilo.get(sFAIMonsterTarget));
        if (sFAILocalTargetManagerComplex$SFAIVisibilityLines == SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_PELVIS) {
            return 0.95f;
        }
        return 0.6f;
    }

    @Override
    public float aal(SFAIMonsterTarget sFAIMonsterTarget) {
        SFAILocalTargetManagerComplex$SFAIVisibilityLines sFAILocalTargetManagerComplex$SFAIVisibilityLines = (SFAILocalTargetManagerComplex$SFAIVisibilityLines)((Object)this.ilo.get(sFAIMonsterTarget));
        if (sFAIMonsterTarget.dpc() || sFAILocalTargetManagerComplex$SFAIVisibilityLines == SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_PELVIS) {
            return 0.95f;
        }
        if (sFAILocalTargetManagerComplex$SFAIVisibilityLines == SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_LEG || sFAILocalTargetManagerComplex$SFAIVisibilityLines == SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_EYE) {
            return 0.6f;
        }
        return 0.15f;
    }
}

