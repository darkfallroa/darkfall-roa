// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;

public class djh {
    private final SFActiveSkill xei;
    private dmd[] xej = null;
    private dnp[] xek = null;

    public djh(SFActiveSkill sFActiveSkill) {
        this.xei = sFActiveSkill;
    }

    public final dmd[] iud() {
        return this.xej;
    }

    public final void aab(dmd[] dmdArray) {
        this.xej = dmdArray;
    }

    public final dnp[] iue() {
        return this.xek;
    }

    public final void aab(dnp[] dnpArray) {
        this.xek = dnpArray;
    }

    public final void aan(SFActiveSkill sFActiveSkill) {
        int n;
        int n2;
        Object[] objectArray;
        if (this.xej != null) {
            objectArray = new dmd[this.xej.length];
            n2 = objectArray.length;
            for (n = 0; n < n2; ++n) {
                objectArray[n] = this.xej[n].iyu();
            }
            sFActiveSkill.aaa((dmd[])objectArray);
        }
        if (this.xek != null) {
            objectArray = new dnp[this.xek.length];
            n2 = objectArray.length;
            for (n = 0; n < n2; ++n) {
                objectArray[n] = this.xek[n].jas();
            }
            sFActiveSkill.aaa((dnp[])objectArray);
        }
    }

    public final void aaf(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.aag(sFSkillConstants$SkillPartTypes);
        this.aaj(sFSkillConstants$SkillPartTypes);
    }

    public final void aab(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, dnq dnq2) {
        this.aag(sFSkillConstants$SkillPartTypes);
        this.aac(sFSkillConstants$SkillPartTypes, dnq2);
    }

    public final void aab(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, boolean bl) {
        this.aah(sFSkillConstants$SkillPartTypes);
        if (bl) {
            this.aak(sFSkillConstants$SkillPartTypes);
        }
    }

    private void aag(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        if (this.xej == null) {
            return;
        }
        int n = this.xej.length;
        for (int i = 0; i < n; ++i) {
            if (this.xej[i].iyq() != sFSkillConstants$SkillPartTypes) continue;
            this.xei.aab(this.xej[i]);
        }
    }

    private void aah(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        if (this.xej == null) {
            return;
        }
        this.xei.ioi().isy().hah().gme().glb();
        int n = this.xej.length;
        for (int i = 0; i < n; ++i) {
            if (this.xej[i].iyq() != sFSkillConstants$SkillPartTypes || this.xej[i].iys() == SFSkillConstants$OperationOnSkillPartExitTypes.DO_NOTHING) continue;
            this.xei.aac(this.xej[i]);
        }
    }

    private boolean aai(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (this.xek == null) {
            return false;
        }
        int n = this.xek.length;
        for (int i = 0; i < n; ++i) {
            if (this.xek[i].iyq() != sFSkillConstants$SkillPartTypes) continue;
            return true;
        }
        return false;
    }

    private void aaj(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        if (this.xek == null) {
            return;
        }
        int n = this.xek.length;
        block4: for (int i = 0; i < n; ++i) {
            if (this.xek[i].iyq() != sFSkillConstants$SkillPartTypes) continue;
            switch (sFSkillConstants$SkillPartTypes) {
                case SKILLPART_CHARGING: {
                    this.xei.ioi().ita().aaa(this.xei.aod(), this.xei.aaa(this.xek[i], null), null, this.xei);
                    continue block4;
                }
                case SKILLPART_PERFORMING: {
                    if (this.xei.ino()) {
                        this.xei.ioi().ita().aaa(this.xei.aod(), this.xei.aaa(this.xek[i], null), null, this.xei);
                        continue block4;
                    }
                    this.xei.ioi().ita().aaa(this.xei.aod(), this.xei.aaa(this.xek[i], null));
                    continue block4;
                }
                default: {
                    this.xei.ioi().ita().aaa(this.xei.aod(), this.xei.aaa(this.xek[i], null));
                }
            }
        }
    }

    private void aac(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, dnq dnq2) {
        assert (sFSkillConstants$SkillPartTypes != null);
        assert (dnq2 != null);
        if (this.xek == null) {
            return;
        }
        int n = this.xek.length;
        block5: for (int i = 0; i < n; ++i) {
            if (this.xek[i].iyq() != sFSkillConstants$SkillPartTypes) continue;
            switch (sFSkillConstants$SkillPartTypes) {
                case SKILLPART_CHARGING: {
                    this.xei.ioi().ita().aaa(this.xei.aod(), this.xei.aaa(this.xek[i], dnq2), dnq2, this.xei);
                    continue block5;
                }
                case SKILLPART_PERFORMING: {
                    if (dnq2.Duration == -2.0f || this.xei.aod() == SFSkillConstants.vyr) {
                        this.xei.ioi().ita().aaa(this.xei.aod(), this.xei.aaa(this.xek[i], dnq2), dnq2, this.xei);
                        continue block5;
                    }
                    this.xei.ioi().ita().aaa(this.xei.aaa(this.xek[i], dnq2), dnq2, this.xei);
                    continue block5;
                }
                case SKILLPART_FUNCTION_COMPLETED: 
                case SKILLPART_TARGETOBJECT_ANY_FOUND: 
                case SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND: {
                    this.xei.ioi().ita().aaa(this.xei.aaa(this.xek[i], dnq2), dnq2, this.xei);
                    continue block5;
                }
                default: {
                    nhv.aav(5, "SFSkillObjectManager", "startSpecialEffectsUsingParams() Invalid skillparttype provided: " + String.valueOf((Object)sFSkillConstants$SkillPartTypes));
                }
            }
        }
    }

    private void aak(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        switch (sFSkillConstants$SkillPartTypes) {
            case SKILLPART_CHARGING: {
                assert (this.xei.ima() != null);
                if (this.xei.ima() instanceof dne) {
                    if (this.aai(sFSkillConstants$SkillPartTypes)) break;
                    return;
                }
                nhv.aav(5, "SFSkillObjectManager", "stopSpecialEffects() SkillController is not a charging skillcontroller.");
                return;
            }
            case SKILLPART_PERFORMING: {
                if (!this.xei.iok() && !this.xei.ino()) {
                    nhv.aav(5, "SFSkillObjectManager", "stopSpecialEffects() Performing skilltimer has not infinite duration.");
                    return;
                }
                if (this.aai(sFSkillConstants$SkillPartTypes)) break;
                return;
            }
            default: {
                nhv.aav(5, "SFSkillObjectManager", "stopSpecialEffects() SpecialEffects for skillpart '" + sFSkillConstants$SkillPartTypes.name() + "' can't be stopped.");
                return;
            }
        }
        this.xei.ioi().ita().caj(this.xei.aod());
    }
}

