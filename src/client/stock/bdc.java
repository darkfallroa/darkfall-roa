// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public final class bdc
extends cgf {
    public static final Comparator imr = new bdd();
    private static final int ims = 255;
    public final int imt = -2;
    public final int imu = -1;
    private final SFGUID imv;
    private boolean ilc;
    private final Map imw = ner.rzk();
    private final Map imx = ner.rzk();

    public bdc(SFGUID sFGUID) {
        this.imv = sFGUID;
    }

    public boolean cyy() {
        return this.imw.get(SFSkillConstants.wdl) != null;
    }

    public boolean aaa(SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes) {
        return this.imw.get(SFSkillConstants.wdl) != null && ((Map)this.imw.get(SFSkillConstants.wdl)).get(sFSkillConstants$MagicSkillModeTypes.ordinal()) != null;
    }

    public boolean cyz() {
        return this.imw.get(SFSkillConstants.wap) != null || this.imw.get(SFSkillConstants.waq) != null && ((Map)this.imw.get(SFSkillConstants.waq)).get(SFSkillConstants.war) != null;
    }

    public boolean cza() {
        return this.imw.get(SFSkillConstants.wav) != null || this.imw.get(SFSkillConstants.waq) != null && ((Map)this.imw.get(SFSkillConstants.waq)).get(SFSkillConstants.was) != null;
    }

    public boolean czb() {
        return this.imw.get(SFSkillConstants.wav) != null && ((Map)this.imw.get(SFSkillConstants.wav)).get(SFSkillConstants.wax) != null;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.imw.clear();
        this.imx.clear();
    }

    public SortedSet aac(int n, int n2, int n3) {
        try {
            return (SortedSet)((Map)((Map)this.imw.get(n)).get(n2)).get(n3);
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public Map abq(int n, int n2) {
        try {
            return (Map)((Map)this.imw.get(n)).get(n2);
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public dhf ahd(int n) {
        dhf dhf2 = null;
        dhf2 = (dhf)this.imx.get(n);
        return dhf2 == null ? this.aaa(this.imx.values().iterator(), n) : dhf2;
    }

    public boolean art(int n) {
        return this.imx.containsKey(n) ? true : this.aab(this.imx.keySet().iterator(), n);
    }

    @Override
    public void initialize() {
        super.initialize();
        geo geo2 = (geo)this.MessageDelegator.aap(12289, this.GUID, this.imv);
        geo2.aiph = SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal();
        geo2.pnz = 255;
        this.MessageDelegator.abd(geo2);
        gqu gqu2 = (gqu)this.MessageDelegator.aap(4613, this.GUID, this.imv);
        gqu2.ajre = 2;
        this.MessageDelegator.abd(gqu2);
    }

    public boolean cqx() {
        return this.ilc;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4614: {
                this.aaa((gqv)sFMessageBase);
                break;
            }
            case 12291: {
                this.aaa((ges)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void cww() {
        geu geu2 = (geu)this.MessageDelegator.aap(12290, this.GUID, this.imv);
        geu2.aiph = SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal();
        this.MessageDelegator.abd(geu2);
        this.selfDestruct();
        this.MessageDelegator.bel(this.GUID);
    }

    private void aaa(int n, int n2, int n3, dhf dhf2) {
        SortedSet sortedSet;
        Map map2;
        Map map3 = (Map)this.imw.get(n);
        if (map3 == null) {
            map3 = ner.rzk();
            this.imw.put(n, map3);
        }
        if ((map2 = (Map)map3.get(n2)) == null) {
            map2 = ner.rzk();
            map3.put(n2, map2);
        }
        if ((sortedSet = (SortedSet)map2.get(n3)) == null) {
            sortedSet = ner.aad(imr);
            map2.put(n3, sortedSet);
        }
        sortedSet.remove(dhf2);
        sortedSet.add(dhf2);
    }

    private dhf aaa(Iterator iterator, int n) {
        while (iterator.hasNext()) {
            dhf dhf2 = (dhf)iterator.next();
            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), n)) continue;
            return dhf2;
        }
        return null;
    }

    private void aaa(ges ges2) {
        gqu gqu2 = (gqu)this.MessageDelegator.aap(4613, this.GUID, this.imv);
        gqu2.ajre = 2;
        this.MessageDelegator.abd(gqu2);
    }

    private void aaa(gqv gqv2) {
        dhf[] dhfArray = gqv2.ajqd;
        if (dhfArray != null) {
            block8: for (dhf dhf2 : dhfArray) {
                dhf dhf3 = (dhf)this.imx.get(dhf2.aod());
                if (dhf3 != null && (!dhf3.equals(dhf2) || nfu.abs(dhf3.cce(), dhf2.cce()))) continue;
                this.imx.put(dhf2.aod(), dhf2);
                if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.way)) {
                    if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.waq)) {
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.war)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzu)) {
                                this.aaa(SFSkillConstants.waq, SFSkillConstants.war, SFSkillConstants.vzu, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzv)) continue;
                            this.aaa(SFSkillConstants.waq, SFSkillConstants.war, SFSkillConstants.vzv, dhf2);
                            continue;
                        }
                        if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.was)) continue;
                        this.aaa(SFSkillConstants.waq, SFSkillConstants.was, -1, dhf2);
                        continue;
                    }
                    if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wap)) {
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wae)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzh)) {
                                this.aaa(SFSkillConstants.wap, SFSkillConstants.wae, SFSkillConstants.vzh, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzg)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.wae, SFSkillConstants.vzg, dhf2);
                            continue;
                        }
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.waf)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzj)) {
                                this.aaa(SFSkillConstants.wap, SFSkillConstants.waf, SFSkillConstants.vzj, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzi)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.waf, SFSkillConstants.vzi, dhf2);
                            continue;
                        }
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wag)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzn)) {
                                this.aaa(SFSkillConstants.wap, SFSkillConstants.wag, SFSkillConstants.vzn, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzm)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.wag, SFSkillConstants.vzm, dhf2);
                            continue;
                        }
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wah)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzp)) {
                                this.aaa(SFSkillConstants.wap, SFSkillConstants.wah, SFSkillConstants.vzp, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzo)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.wah, SFSkillConstants.vzo, dhf2);
                            continue;
                        }
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wai)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzr)) {
                                this.aaa(SFSkillConstants.wap, SFSkillConstants.wai, SFSkillConstants.vzr, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzq)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.wai, SFSkillConstants.vzq, dhf2);
                            continue;
                        }
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.waj)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzt)) {
                                this.aaa(SFSkillConstants.wap, SFSkillConstants.waj, SFSkillConstants.vzt, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzs)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.waj, SFSkillConstants.vzs, dhf2);
                            continue;
                        }
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wak)) {
                            if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzx)) {
                                this.aaa(SFSkillConstants.wap, SFSkillConstants.wak, SFSkillConstants.vzx, dhf2);
                                continue;
                            }
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzw)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.wak, SFSkillConstants.vzw, dhf2);
                            continue;
                        }
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wam)) {
                            if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzz)) continue;
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.wam, SFSkillConstants.vzz, dhf2);
                            continue;
                        }
                        if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.waw)) continue;
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wab)) {
                            this.aaa(SFSkillConstants.wap, SFSkillConstants.waw, SFSkillConstants.wab, dhf2);
                            continue;
                        }
                        if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.waa)) continue;
                        this.aaa(SFSkillConstants.wap, SFSkillConstants.waw, SFSkillConstants.waa, dhf2);
                        continue;
                    }
                    if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wav)) continue;
                    if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wad)) {
                        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vzf)) {
                            this.aaa(SFSkillConstants.wav, SFSkillConstants.wad, SFSkillConstants.vzf, dhf2);
                            continue;
                        }
                        if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.vze)) continue;
                        this.aaa(SFSkillConstants.wav, SFSkillConstants.wad, SFSkillConstants.vze, dhf2);
                        continue;
                    }
                    if (!SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wax) || !SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wac)) continue;
                    this.aaa(SFSkillConstants.wav, SFSkillConstants.wax, SFSkillConstants.wac, dhf2);
                    continue;
                }
                if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdj) || !SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdl)) continue;
                switch (dhf2.iow()) {
                    case MODE_NONE: {
                        continue block8;
                    }
                    case MODE_BUFF: 
                    case MODE_DEBUFF: 
                    case MODE_HEALING: 
                    case MODE_OFFENSIVE: {
                        switch (dhf2.iot()) {
                            case CATEGORY_UNDEFINED: {
                                continue block8;
                            }
                            case CATEGORY_AREA_OF_EFFECT: 
                            case CATEGORY_AREA_OF_EFFECT_ITSELF: 
                            case CATEGORY_FRONT_MULTIHIT: 
                            case CATEGORY_FRONT_SINGLEHIT: 
                            case CATEGORY_MISSILE_AREA_OF_EFFECT: 
                            case CATEGORY_MISSILE_SINGLEHIT: 
                            case CATEGORY_SELF: 
                            case CATEGORY_SPECIAL: {
                                this.aaa(SFSkillConstants.wdl, dhf2.iow().ordinal(), dhf2.iot().ordinal(), dhf2);
                                continue block8;
                            }
                        }
                        continue block8;
                    }
                }
            }
        }
        this.ilc = true;
    }

    private boolean aab(Iterator iterator, int n) {
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (!SFGamelogicInfo.sbz().adz(n2, n)) continue;
            return true;
        }
        return false;
    }
}

