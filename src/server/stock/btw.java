// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class btw
extends esw {
    public static final Comparator cQJ = new dqi();
    private static final int cQK = 255;
    public final int cQL = -2;
    public final int cQM = -1;
    private final SFGUID mu;
    private boolean WV;
    private final Map cQN = kvs.cgz();
    private final Map cQO = kvs.cgz();

    public btw(SFGUID sFGUID) {
        this.mu = sFGUID;
    }

    public boolean Wn() {
        return this.cQN.get(arc.aSL) != null;
    }

    public boolean b(SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes) {
        return this.cQN.get(arc.aSL) != null && ((Map)this.cQN.get(arc.aSL)).get(sFSkillConstants$MagicSkillModeTypes.ordinal()) != null;
    }

    public boolean Wo() {
        return this.cQN.get(arc.aRQ) != null || this.cQN.get(arc.aRR) != null && ((Map)this.cQN.get(arc.aRR)).get(arc.aRS) != null;
    }

    public boolean Wp() {
        return this.cQN.get(arc.aRW) != null || this.cQN.get(arc.aRR) != null && ((Map)this.cQN.get(arc.aRR)).get(arc.aRT) != null;
    }

    public boolean Wq() {
        return this.cQN.get(arc.aRW) != null && ((Map)this.cQN.get(arc.aRW)).get(arc.aRY) != null;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.cQN.clear();
        this.cQO.clear();
    }

    public SortedSet j(int n2, int n3, int n4) {
        try {
            return (SortedSet)((Map)((Map)this.cQN.get(n2)).get(n3)).get(n4);
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public Map S(int n2, int n3) {
        try {
            return (Map)((Map)this.cQN.get(n2)).get(n3);
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public kor jm(int n2) {
        kor kor2 = null;
        kor2 = (kor)this.cQO.get(n2);
        return kor2 == null ? this.a(this.cQO.values().iterator(), n2) : kor2;
    }

    public boolean jn(int n2) {
        return this.cQO.containsKey(n2) ? true : this.b(this.cQO.keySet().iterator(), n2);
    }

    @Override
    public void initialize() {
        super.initialize();
        baj baj2 = (baj)this.MessageDelegator.a(12289, this.GUID, this.mu);
        baj2.bsq = SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal();
        baj2.iW = 255;
        this.MessageDelegator.w(baj2);
        lqp lqp2 = (lqp)this.MessageDelegator.a(4613, this.GUID, this.mu);
        lqp2.kJR = 2;
        this.MessageDelegator.w(lqp2);
    }

    public boolean px() {
        return this.WV;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4614: {
                this.a((ksz)sFMessageBase);
                break;
            }
            case 12291: {
                this.a((ghz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void terminate() {
        csd csd2 = (csd)this.MessageDelegator.a(12290, this.GUID, this.mu);
        csd2.bsq = SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal();
        this.MessageDelegator.w(csd2);
        this.selfDestruct();
        this.MessageDelegator.gA(this.GUID);
    }

    private void a(int n2, int n3, int n4, kor kor2) {
        SortedSet sortedSet;
        Map map2;
        Map map3 = (Map)this.cQN.get(n2);
        if (map3 == null) {
            map3 = kvs.cgz();
            this.cQN.put(n2, map3);
        }
        if ((map2 = (Map)map3.get(n3)) == null) {
            map2 = kvs.cgz();
            map3.put(n3, map2);
        }
        if ((sortedSet = (SortedSet)map2.get(n4)) == null) {
            sortedSet = kvs.d(cQJ);
            map2.put(n4, sortedSet);
        }
        sortedSet.remove(kor2);
        sortedSet.add(kor2);
    }

    private kor a(Iterator iterator, int n2) {
        while (iterator.hasNext()) {
            kor kor2 = (kor)iterator.next();
            if (!hsj.bvK().isDescendant(kor2.gQ(), n2)) continue;
            return kor2;
        }
        return null;
    }

    private void a(ghz ghz2) {
        lqp lqp2 = (lqp)this.MessageDelegator.a(4613, this.GUID, this.mu);
        lqp2.kJR = 2;
        this.MessageDelegator.w(lqp2);
    }

    private void a(ksz ksz2) {
        kor[] korArray = ksz2.fUl;
        if (korArray != null) {
            block8: for (kor kor2 : korArray) {
                kor kor3 = (kor)this.cQO.get(kor2.gQ());
                if (kor3 != null && (!kor3.equals(kor2) || koz.E(kor3.NM(), kor2.NM()))) continue;
                this.cQO.put(kor2.gQ(), kor2);
                if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRZ)) {
                    if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRR)) {
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRS)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRv)) {
                                this.a(arc.aRR, arc.aRS, arc.aRv, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRw)) continue;
                            this.a(arc.aRR, arc.aRS, arc.aRw, kor2);
                            continue;
                        }
                        if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRT)) continue;
                        this.a(arc.aRR, arc.aRT, -1, kor2);
                        continue;
                    }
                    if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRQ)) {
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRF)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRj)) {
                                this.a(arc.aRQ, arc.aRF, arc.aRj, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRi)) continue;
                            this.a(arc.aRQ, arc.aRF, arc.aRi, kor2);
                            continue;
                        }
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRG)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRl)) {
                                this.a(arc.aRQ, arc.aRG, arc.aRl, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRk)) continue;
                            this.a(arc.aRQ, arc.aRG, arc.aRk, kor2);
                            continue;
                        }
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRH)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRo)) {
                                this.a(arc.aRQ, arc.aRH, arc.aRo, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRn)) continue;
                            this.a(arc.aRQ, arc.aRH, arc.aRn, kor2);
                            continue;
                        }
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRI)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRq)) {
                                this.a(arc.aRQ, arc.aRI, arc.aRq, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRp)) continue;
                            this.a(arc.aRQ, arc.aRI, arc.aRp, kor2);
                            continue;
                        }
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRJ)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRs)) {
                                this.a(arc.aRQ, arc.aRJ, arc.aRs, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRr)) continue;
                            this.a(arc.aRQ, arc.aRJ, arc.aRr, kor2);
                            continue;
                        }
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRK)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRu)) {
                                this.a(arc.aRQ, arc.aRK, arc.aRu, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRt)) continue;
                            this.a(arc.aRQ, arc.aRK, arc.aRt, kor2);
                            continue;
                        }
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRL)) {
                            if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRy)) {
                                this.a(arc.aRQ, arc.aRL, arc.aRy, kor2);
                                continue;
                            }
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRx)) continue;
                            this.a(arc.aRQ, arc.aRL, arc.aRx, kor2);
                            continue;
                        }
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRN)) {
                            if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRA)) continue;
                            this.a(arc.aRQ, arc.aRN, arc.aRA, kor2);
                            continue;
                        }
                        if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRX)) continue;
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRC)) {
                            this.a(arc.aRQ, arc.aRX, arc.aRC, kor2);
                            continue;
                        }
                        if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRB)) continue;
                        this.a(arc.aRQ, arc.aRX, arc.aRB, kor2);
                        continue;
                    }
                    if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRW)) continue;
                    if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRE)) {
                        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aRh)) {
                            this.a(arc.aRW, arc.aRE, arc.aRh, kor2);
                            continue;
                        }
                        if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRg)) continue;
                        this.a(arc.aRW, arc.aRE, arc.aRg, kor2);
                        continue;
                    }
                    if (!hsj.bvK().isDescendant(kor2.gQ(), arc.aRY) || !hsj.bvK().isDescendant(kor2.gQ(), arc.aRD)) continue;
                    this.a(arc.aRW, arc.aRY, arc.aRD, kor2);
                    continue;
                }
                if (hsj.bvK().isDescendant(kor2.gQ(), arc.aSJ) || !hsj.bvK().isDescendant(kor2.gQ(), arc.aSL)) continue;
                switch (kor2.cdC()) {
                    case MODE_NONE: {
                        continue block8;
                    }
                    case MODE_BUFF: 
                    case MODE_DEBUFF: 
                    case MODE_HEALING: 
                    case MODE_OFFENSIVE: {
                        switch (kor2.cdA()) {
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
                                this.a(arc.aSL, kor2.cdC().ordinal(), kor2.cdA().ordinal(), kor2);
                                continue block8;
                            }
                        }
                        continue block8;
                    }
                }
            }
        }
        this.WV = true;
    }

    private boolean b(Iterator iterator, int n2) {
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (!hsj.bvK().isDescendant(n3, n2)) continue;
            return true;
        }
        return false;
    }
}

