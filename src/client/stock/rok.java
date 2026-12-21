// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public final class rok
extends cgf {
    private static final float cpbh = 0.2f;
    private static final float cpbi = 30.0f;
    private final Map cpbj = new HashMap();
    private final Map cpbk = new HashMap();
    private final Map cpbl = new HashMap();
    private static final double cpbm = 10.0;

    public Float fgw(int n) {
        return (Float)this.cpbj.get(n);
    }

    public void abe(SFPhysicalObject sFPhysicalObject) {
        try {
            if (sFPhysicalObject == null) {
                return;
            }
            Integer n = sFPhysicalObject.getResourceType();
            if (this.cpbj.containsKey(n)) {
                return;
            }
            double d = (double)System.currentTimeMillis() / 1000.0;
            Double d2 = (Double)this.cpbl.get(n);
            if (d2 != null && d - d2 < 10.0) {
                return;
            }
            cjc cjc2 = sFPhysicalObject.gdz();
            if (cjc2 == null || cjc2.getGUID() == null) {
                return;
            }
            SFGUID sFGUID = cjc2.getGUID();
            this.cpbl.put(n, d);
            this.cpbk.put(sFGUID, n);
            miu miu2 = (miu)this.MessageDelegator.aae(1044);
            miu2.blu(this.GUID);
            miu2.bjk(false);
            miu2.ahm(sFGUID);
            this.MessageDelegator.aaa(miu2);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFMonsterHeightProbe", "measure() failed: " + String.valueOf(throwable));
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase != null && sFResponseBase.roa() == 1032) {
            this.aaa((mru)sFResponseBase);
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    private void aaa(mru mru2) {
        try {
            Integer n;
            SFGUID sFGUID = mru2.ple;
            Integer n2 = n = sFGUID == null ? null : (Integer)this.cpbk.remove(sFGUID);
            if (n == null) {
                return;
            }
            nem nem2 = mru2.rom();
            if (nem2 == null || nem2.bopt == null || nem2.bopu == null) {
                this.cpbl.remove(n);
                nhv.aav(5, "SFMonsterHeightProbe", "resourceType=" + n + " came back with no bounding box - will retry on the next one of these");
                return;
            }
            float f = nem2.bopu.y - nem2.bopt.y;
            if (f < 0.2f || f > 30.0f || Float.isNaN(f)) {
                this.cpbl.remove(n);
                nhv.aav(5, "SFMonsterHeightProbe", "resourceType=" + n + " measured an implausible height " + f + " (minY=" + nem2.bopt.y + " maxY=" + nem2.bopu.y + ") - will retry on the next one of these");
                return;
            }
            this.cpbj.put(n, Float.valueOf(f));
            nhv.aav(2, "SFMonsterHeightProbe", "resourceType=" + n + " measured height=" + f + " (minY=" + nem2.bopt.y + " maxY=" + nem2.bopu.y + " sphereRadius=" + mru2.roo() + ")");
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFMonsterHeightProbe", "handleBoundingInfo() failed: " + String.valueOf(throwable));
        }
    }
}

