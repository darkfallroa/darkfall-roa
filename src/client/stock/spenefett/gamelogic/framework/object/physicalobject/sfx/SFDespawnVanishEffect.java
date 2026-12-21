// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.sfx;

import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.sfx.SFDespawnVanishEffect$Kinds;
import spenefett.gamelogic.framework.object.physicalobject.sfx.SFDespawnVanishEffect$Modes;
import spenefett.gamelogic.framework.object.physicalobject.sfx.SFDespawnVanishEffect$States;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFDespawnVanishEffect
extends cgf
implements cgj {
    private static final double cnyr = 0.2;
    private static final double cnys = 0.4;
    private static final double cnyt = 0.016666666666666666;
    private static final float cnyu = 0.05f;
    private static final double cnyv = 0.8;
    private static final float cnyw = 150.0f;
    private static final SFDespawnVanishEffect$Modes cnyx = SFDespawnVanishEffect.xbb();
    private cys cnyy = null;
    private cjc cnyz = null;
    private SFGUID izp = null;
    private SFDespawnVanishEffect$Kinds cnza = null;
    private boolean cnzb = false;
    private float StartScale = 1.0f;
    private Map cnzc = null;
    private SFDespawnVanishEffect$States cnzd = SFDespawnVanishEffect$States.CONFIRMING;
    private double cnze = 0.0;
    private double iwy = 0.0;
    private double cnzf = 0.0;

    private static SFDespawnVanishEffect$Modes xbb() {
        try {
            String string = System.getenv("DF_DESPAWN_VANISH");
            if (string != null) {
                if (string.trim().equalsIgnoreCase("off")) {
                    return SFDespawnVanishEffect$Modes.OFF;
                }
                if (string.trim().equalsIgnoreCase("log")) {
                    return SFDespawnVanishEffect$Modes.LOG;
                }
            }
        }
        catch (SecurityException securityException) {
            // empty catch block
        }
        return SFDespawnVanishEffect$Modes.ON;
    }

    public static void aaa(cys cys2, boolean bl) {
        SFDespawnVanishEffect.aaa(cys2, bl, null);
    }

    public static void aaa(cys cys2, boolean bl, Map map2) {
        cuv cuv2;
        if (cnyx == SFDespawnVanishEffect$Modes.OFF) {
            return;
        }
        if (cys2 == null) {
            return;
        }
        SFDespawnVanishEffect$Kinds sFDespawnVanishEffect$Kinds = SFDespawnVanishEffect.fad(cys2.getResourceType());
        if (sFDespawnVanishEffect$Kinds == null) {
            return;
        }
        cjc cjc2 = cys2.gdz();
        if (cjc2 == null || cjc2.getGUID() == null || cjc2.gau() == null || !cjc2.isReadyToRun()) {
            return;
        }
        if (cjc2.gbc() != cys2 || !SFDespawnVanishEffect.aai(cjc2)) {
            return;
        }
        if (sFDespawnVanishEffect$Kinds != SFDespawnVanishEffect$Kinds.MOUNT && SFDespawnVanishEffect.aal(cys2)) {
            return;
        }
        cuv cuv3 = cuv2 = SFGamelogicInfo.btdh == null ? null : SFGamelogicInfo.btdh.ktd;
        if (cuv2 == null || cuv2.getMessageDelegator() == null || cuv2.gdz() == null) {
            return;
        }
        ekm ekm2 = cuv2.getMessageDelegator();
        SFDespawnVanishEffect sFDespawnVanishEffect = new SFDespawnVanishEffect();
        sFDespawnVanishEffect.cnyy = cys2;
        sFDespawnVanishEffect.cnyz = cjc2;
        sFDespawnVanishEffect.izp = cjc2.getGUID();
        sFDespawnVanishEffect.cnza = sFDespawnVanishEffect$Kinds;
        sFDespawnVanishEffect.cnzb = bl;
        sFDespawnVanishEffect.StartScale = cjc2.gaz() > 0.0f ? cjc2.gaz() : 1.0f;
        sFDespawnVanishEffect.cnze = ekm2.fcs().TotalTime;
        if (sFDespawnVanishEffect$Kinds != SFDespawnVanishEffect$Kinds.MOUNT && map2 != null && !map2.isEmpty()) {
            sFDespawnVanishEffect.cnzc = ner.rzk();
            sFDespawnVanishEffect.cnzc.putAll(map2);
        }
        sFDespawnVanishEffect.setGUID(ekm2.kbu());
        ekm2.aaa(sFDespawnVanishEffect);
    }

    public static void aaa(Map map2, cys cys2) {
        if (map2 == null || cys2 == null || cys2.gdz() == null) {
            return;
        }
        Iterator iterator = map2.keySet().iterator();
        while (iterator.hasNext()) {
            if (!((cys)iterator.next()).isCleanedUp()) continue;
            iterator.remove();
        }
        map2.remove(cys2);
        map2.put(cys2, cys2.gdz());
    }

    private static SFDespawnVanishEffect$Kinds fad(int n) {
        if (n <= 0) {
            return null;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs)) {
            return null;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uco)) {
            return SFDespawnVanishEffect$Kinds.MOUNT;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uub)) {
            return SFDespawnVanishEffect$Kinds.WATER_VESSEL;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.utq)) {
            return SFDespawnVanishEffect$Kinds.LAND_VEHICLE;
        }
        return null;
    }

    private static boolean aai(cjc cjc2) {
        int n = cjc2.gba();
        return n <= 0 || SFDespawnVanishEffect.fad(n) != null;
    }

    private static boolean aal(cys cys2) {
        afo afo2 = cys2.gvx();
        if (afo2 == null || !afo2.acw(352)) {
            return false;
        }
        return afo2.adf(352) <= 0.0f;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.Active) {
            return;
        }
        double d = sFGameTime.TotalTime;
        if (d - this.cnze > 0.8 || !this.xbc()) {
            this.fdo();
            return;
        }
        switch (this.cnzd.ordinal()) {
            case 0: {
                if (d - this.cnze < 0.2) {
                    return;
                }
                if (!this.xbd() || this.cnzb || this.xbe()) {
                    if (cnyx == SFDespawnVanishEffect$Modes.LOG) {
                        nhv.aav(3, "SFDespawnVanishEffect", "doTick() [log only] leaving " + String.valueOf(this.izp) + " alone (out of range or something attached).");
                    }
                    this.fdo();
                    return;
                }
                if (cnyx == SFDespawnVanishEffect$Modes.LOG) {
                    nhv.aav(3, "SFDespawnVanishEffect", "doTick() [log only] despawn confirmed for " + String.valueOf(this.izp) + " kind=" + String.valueOf((Object)this.cnza) + " " + (d - this.cnze) + " s after cleanup");
                }
                if (this.cnza == SFDespawnVanishEffect$Kinds.MOUNT) {
                    this.cnzd = SFDespawnVanishEffect$States.SHRINKING;
                    this.cnzf = d;
                    this.iwy = d;
                    break;
                }
                this.xbf();
                this.xbg();
                this.fdo();
                break;
            }
            case 1: {
                double d2 = (d - this.cnzf) / 0.4;
                if (d2 >= 1.0) {
                    this.xbf();
                    this.fdo();
                    return;
                }
                if (d < this.iwy) {
                    return;
                }
                float f = (float)(d2 * d2);
                float f2 = this.StartScale * (1.0f - 0.95f * f);
                if (cnyx == SFDespawnVanishEffect$Modes.LOG) {
                    nhv.aav(3, "SFDespawnVanishEffect", "doTick() [log only] would scale " + String.valueOf(this.izp) + " to " + f2);
                } else {
                    this.cnyz.bct(f2);
                }
                this.iwy = d + 0.016666666666666666;
                break;
            }
        }
    }

    private boolean xbc() {
        if (this.cnyz == null || this.cnyy == null) {
            return false;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.kbs();
        if (sFObjectSpaceManager == null) {
            return false;
        }
        SFObject sFObject = sFObjectSpaceManager.aad(this.izp);
        return sFObject == this.cnyz && this.cnyz.isReadyToRun() && this.cnyz.gau() != null && this.cnyz.gbc() == this.cnyy && SFDespawnVanishEffect.aai(this.cnyz);
    }

    private SFObjectSpaceManager kbs() {
        if (this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            return null;
        }
        return this.MessageDelegator.kbw().kbs();
    }

    private boolean xbd() {
        cuv cuv2;
        cuv cuv3 = cuv2 = SFGamelogicInfo.btdh == null ? null : SFGamelogicInfo.btdh.ktd;
        if (cuv2 == null || cuv2.gdz() == null) {
            return false;
        }
        SFVector3 sFVector3 = cuv2.gdz().gav();
        SFVector3 sFVector32 = this.cnyz.gav();
        if (sFVector3 == null || sFVector32 == null) {
            return false;
        }
        return SFVector3.distance(sFVector3, sFVector32) <= 150.0f;
    }

    private boolean xbe() {
        return this.bwg(this.izp);
    }

    private boolean bwg(SFGUID sFGUID) {
        SFObjectSpaceManager sFObjectSpaceManager = this.kbs();
        if (sFObjectSpaceManager == null) {
            return true;
        }
        SFObject sFObject = SFDarkfallConfig.sah() ? sFObjectSpaceManager.aad(net.acu(net.bpbv, this.GUID.getNodeID())) : sFObjectSpaceManager.aad(net.bpbv);
        if (!(sFObject instanceof dxc)) {
            return true;
        }
        return ((dxc)sFObject).bwg(sFGUID);
    }

    private void xbf() {
        if (!this.xbc()) {
            return;
        }
        if (cnyx == SFDespawnVanishEffect$Modes.LOG) {
            nhv.aav(3, "SFDespawnVanishEffect", "hide() [log only] would hide " + String.valueOf(this.izp));
        } else {
            this.cnyz.ama(false);
        }
    }

    private void xbg() {
        if (this.cnzc == null) {
            return;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.kbs();
        if (sFObjectSpaceManager == null) {
            return;
        }
        for (Map.Entry entry : this.cnzc.entrySet()) {
            cjc cjc2;
            cys cys2 = (cys)entry.getKey();
            if (!this.aaa(sFObjectSpaceManager, cys2, cjc2 = (cjc)entry.getValue())) continue;
            if (cnyx == SFDespawnVanishEffect$Modes.LOG) {
                nhv.aav(3, "SFDespawnVanishEffect", "hideParts() [log only] would hide part " + String.valueOf(cjc2.getGUID()) + " '" + cys2.gwa() + "' of " + String.valueOf(this.izp));
                continue;
            }
            cjc2.ama(false);
        }
    }

    private boolean aaa(SFObjectSpaceManager sFObjectSpaceManager, cys cys2, cjc cjc2) {
        if (cys2 == null || cys2 == this.cnyy || cys2.getGUID() == null || cjc2 == null || cjc2.getGUID() == null) {
            return false;
        }
        if (sFObjectSpaceManager.aad(cys2.getGUID()) != null) {
            return false;
        }
        int n = cys2.getResourceType();
        if (n > 0 && SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs)) {
            return false;
        }
        int n2 = cjc2.gba();
        if (n2 > 0 && n2 != n) {
            return false;
        }
        if (sFObjectSpaceManager.aad(cjc2.getGUID()) != cjc2 || !cjc2.isReadyToRun() || cjc2.gau() == null || cjc2.gbc() != cys2) {
            return false;
        }
        return !this.bwg(cjc2.getGUID());
    }

    private void fdo() {
        if (!this.Active) {
            return;
        }
        this.Active = false;
        this.cnyy = null;
        this.cnyz = null;
        this.cnzc = null;
        this.selfDestruct();
    }
}

