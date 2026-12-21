// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfImpulsePhysics {
    static boolean selfPropulsion(int n) {
        return n == 332895358 || n == 482468349 || n == 839921179 || n == 415557403;
    }

    static SFVector3 force(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2) {
        if (sFVector3 == null || sFVector32 == null || !Float.isFinite(f) || !Float.isFinite(f2) || f2 <= 0.0f) {
            return null;
        }
        float f3 = sFVector3.x - sFVector32.x;
        float f4 = sFVector3.y + 0.2f - sFVector32.y;
        float f5 = sFVector3.z - sFVector32.z;
        float f6 = (float)Math.sqrt(f3 * f3 + f4 * f4 + f5 * f5);
        if (!Float.isFinite(f6) || f6 < 1.0E-5f) {
            return null;
        }
        float f7 = Math.max(0.0f, 1.0f - f6 / f2) * f * 4.0f / f6;
        return new SFVector3(f3 * f7, f4 * f7, f5 * f7);
    }

    public static void send(exv exv2, SFMessageBase sFMessageBase, jic jic2) {
        if ("roa64".equals(System.getProperty("dfhost.clientProfile")) && sFMessageBase instanceof gfx && jic2 != null && DfImpulsePhysics.selfPropulsion(jic2.IY) && jic2.IW != null) {
            gfx gfx2 = (gfx)sFMessageBase;
            kof kof2 = exv2.br(jic2.IW);
            if (kof2 instanceof beo) {
                SFVector3 sFVector3;
                SFGUID sFGUID;
                beo beo2 = (beo)kof2;
                bdf bdf2 = beo2.bu();
                jis jis2 = beo2.Kw();
                SFGUID sFGUID2 = sFGUID = beo2.atU() == null ? null : beo2.atU().boz();
                if (bdf2 != null && jis2 != null && sFGUID != null && gfx2.gQ != null && gfx2.gQ.equalsObjectSpace(bdf2.getGUID()) && (sFVector3 = DfImpulsePhysics.force(gfx2.ecX, gfx2.Center, gfx2.cCz, gfx2.Radius)) != null) {
                    SFGUID sFGUID3 = bvd.f((SFGUID)bvd.cXz, (int)jis2.uD(), (int)jis2.getGUID().getObjectSpaceGUID());
                    kzk kzk2 = (kzk)exv2.a(4623, sFGUID, sFGUID3);
                    kzk2.gQ = sFGUID;
                    kzk2.kQW = sFVector3;
                    exv2.w((SFMessageBase)kzk2);
                    return;
                }
            }
        }
        exv2.w(sFMessageBase);
    }

    private DfImpulsePhysics() {
    }
}

