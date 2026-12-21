// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;

public class dql {
    private final loa ezX;
    private cyu[] ezY = null;
    private epi[] ezZ = null;

    public dql(loa loa2) {
        this.ezX = loa2;
    }

    public final cyu[] asL() {
        return this.ezY;
    }

    public final void a(cyu[] cyuArray) {
        this.ezY = cyuArray;
    }

    public final epi[] asM() {
        return this.ezZ;
    }

    public final void a(epi[] epiArray) {
        this.ezZ = epiArray;
    }

    public final void f(loa loa2) {
        int n2;
        int n3;
        Object[] objectArray;
        if (this.ezY != null) {
            objectArray = new cyu[this.ezY.length];
            n3 = objectArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                objectArray[n2] = this.ezY[n2].ama();
            }
            loa2.a((cyu[])objectArray);
        }
        if (this.ezZ != null) {
            objectArray = new epi[this.ezZ.length];
            n3 = objectArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                objectArray[n2] = this.ezZ[n2].aFx();
            }
            loa2.a((epi[])objectArray);
        }
    }

    public final void b(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.c(sFSkillConstants$SkillPartTypes);
        this.f(sFSkillConstants$SkillPartTypes);
    }

    public final void a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, oe oe2) {
        this.c(sFSkillConstants$SkillPartTypes);
        this.b(sFSkillConstants$SkillPartTypes, oe2);
    }

    public final void a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, boolean bl2) {
        this.d(sFSkillConstants$SkillPartTypes);
        if (bl2) {
            this.g(sFSkillConstants$SkillPartTypes);
        }
    }

    private void c(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        if (this.ezY == null) {
            return;
        }
        int n2 = this.ezY.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.ezY[i2].alW() != sFSkillConstants$SkillPartTypes) continue;
            this.ezX.d(this.ezY[i2]);
        }
    }

    private void d(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        if (this.ezY == null) {
            return;
        }
        this.ezX.aty().bWI().iH().pW().bOy();
        int n2 = this.ezY.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.ezY[i2].alW() != sFSkillConstants$SkillPartTypes || this.ezY[i2].alY() == SFSkillConstants$OperationOnSkillPartExitTypes.DO_NOTHING) continue;
            this.ezX.e(this.ezY[i2]);
        }
    }

    private boolean e(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (this.ezZ == null) {
            return false;
        }
        int n2 = this.ezZ.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.ezZ[i2].alW() != sFSkillConstants$SkillPartTypes) continue;
            return true;
        }
        return false;
    }

    private void f(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        if (this.ezZ == null) {
            return;
        }
        int n2 = this.ezZ.length;
        block4: for (int i2 = 0; i2 < n2; ++i2) {
            if (this.ezZ[i2].alW() != sFSkillConstants$SkillPartTypes) continue;
            switch (sFSkillConstants$SkillPartTypes) {
                case SKILLPART_CHARGING: {
                    this.ezX.aty().bWK().a(this.ezX.gQ(), this.ezZ[i2], null, this.ezX);
                    continue block4;
                }
                case SKILLPART_PERFORMING: {
                    if (this.ezX.cop()) {
                        this.ezX.aty().bWK().a(this.ezX.gQ(), this.ezZ[i2], null, this.ezX);
                        continue block4;
                    }
                    this.ezX.aty().bWK().a(this.ezX.gQ(), this.ezZ[i2]);
                    continue block4;
                }
                default: {
                    this.ezX.aty().bWK().a(this.ezX.gQ(), this.ezZ[i2]);
                }
            }
        }
    }

    private void b(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, oe oe2) {
        assert (sFSkillConstants$SkillPartTypes != null);
        assert (oe2 != null);
        if (this.ezZ == null) {
            return;
        }
        int n2 = this.ezZ.length;
        block5: for (int i2 = 0; i2 < n2; ++i2) {
            if (this.ezZ[i2].alW() != sFSkillConstants$SkillPartTypes) continue;
            switch (sFSkillConstants$SkillPartTypes) {
                case SKILLPART_CHARGING: {
                    this.ezX.aty().bWK().a(this.ezX.gQ(), this.ezZ[i2], oe2, this.ezX);
                    continue block5;
                }
                case SKILLPART_PERFORMING: {
                    if (oe2.Duration == -2.0f) {
                        this.ezX.aty().bWK().a(this.ezX.gQ(), this.ezZ[i2], oe2, this.ezX);
                        continue block5;
                    }
                    this.ezX.aty().bWK().a(this.ezZ[i2], oe2, this.ezX);
                    continue block5;
                }
                case SKILLPART_FUNCTION_COMPLETED: 
                case SKILLPART_TARGETOBJECT_ANY_FOUND: 
                case SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND: {
                    this.ezX.aty().bWK().a(this.ezZ[i2], oe2, this.ezX);
                    continue block5;
                }
                default: {
                    dkh.c(5, "SFSkillObjectManager", "startSpecialEffectsUsingParams() Invalid skillparttype provided: " + (Object)((Object)sFSkillConstants$SkillPartTypes));
                }
            }
        }
    }

    private void g(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (sFSkillConstants$SkillPartTypes != null);
        switch (sFSkillConstants$SkillPartTypes) {
            case SKILLPART_CHARGING: {
                assert (this.ezX.cnU() != null);
                if (this.ezX.cnU() instanceof jvp) {
                    if (this.e(sFSkillConstants$SkillPartTypes)) break;
                    return;
                }
                dkh.c(5, "SFSkillObjectManager", "stopSpecialEffects() SkillController is not a charging skillcontroller.");
                return;
            }
            case SKILLPART_PERFORMING: {
                if (!this.ezX.bzF() && !this.ezX.cop()) {
                    dkh.c(5, "SFSkillObjectManager", "stopSpecialEffects() Performing skilltimer has not infinite duration.");
                    return;
                }
                if (this.e(sFSkillConstants$SkillPartTypes)) break;
                return;
            }
            default: {
                dkh.c(5, "SFSkillObjectManager", "stopSpecialEffects() SpecialEffects for skillpart '" + sFSkillConstants$SkillPartTypes.name() + "' can't be stopped.");
                return;
            }
        }
        this.ezX.aty().bWK().xY(this.ezX.gQ());
    }
}

