// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class cnx
extends cgf {
    protected cop qjj = null;
    protected Map qjk = new EnumMap(SFObjectStateConstants$EventTypes.class);
    protected boolean[] qjl = new boolean[6];
    protected int qjm = 0;
    private SFMovementSpeedInfo pyh = null;
    protected cnv qjn = null;
    public static boolean qjo = false;

    public cnx() {
        this.qjj = new cop();
        this.qjj.aac(this);
    }

    public final cop gos() {
        return this.qjj;
    }

    public final Map got() {
        return this.qjk;
    }

    public final boolean[] gou() {
        return this.qjl;
    }

    public void aad(boolean[] blArray) {
        assert (this.qjl != null);
        assert (blArray != null);
        if (this.ano()) {
            // empty if block
        }
        int n = this.qjl.length;
        for (int i = 0; i < n; ++i) {
            this.qjl[i] = blArray[i];
        }
        if (this.ano()) {
            // empty if block
        }
        if (this.gme() != null) {
            this.gme().glb();
        }
    }

    public final int gov() {
        return this.qjm;
    }

    public void gmy() {
    }

    public final float gow() {
        assert (!this.ano());
        assert (this.gmj() != null);
        assert (this.pyh != null);
        float f = this.dmi();
        if (f <= 0.0f) {
            nhv.aav(5, "SFObjectStateManager", "computeMaxContactVelocity() MaxContactVelocity is invalid.");
            return 0.0f;
        }
        css css2 = (css)this.gmj();
        if (css2.hab()) {
            f = 1.5f;
            if (css2.dph()) {
                f = cuq.aab((cuv)css2, f);
            }
        }
        return f;
    }

    public void aab(cnx cnx2) {
        for (List list : this.qjk.values()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                coo coo2 = (coo)list.get(i);
                cnx2.aaa(coo2.gqe());
            }
        }
        this.qjj.aaa(cnx2.gos());
    }

    public abstract clz gme();

    public final float gox() {
        assert (!this.ano());
        assert (this.qjn != null);
        return this.qjn.gne();
    }

    public final cnw goy() {
        return this.qjj.goy();
    }

    public abstract SFPhysicalObject gmj();

    public cod gmk() {
        return null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qjm = 0;
        int n = this.gmj().getResourceType();
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uco)) {
            return;
        }
        if (!this.ano()) {
            this.pyh = dho.bye(n);
            if (this.pyh == null) {
                nhv.aav(5, "SFObjectStateManager", "initialize() No movementspeedinfo defined for resource '" + this.gmj().gwa() + "'");
                this.pyh = this.gpa();
            }
        }
    }

    public final boolean goz() {
        assert (!this.ano());
        assert (this.qjn != null);
        return this.qjn.gnb();
    }

    public boolean gmz() {
        if (this.qjn != null) {
            assert (!this.ano());
            return this.qjn.gmz();
        }
        return false;
    }

    public abstract boolean ano();

    public void etv() {
        if (!this.ano()) {
            assert (this.qjn != null);
            this.qjn.etv();
        }
    }

    public abstract void aaa(cnw var1, boolean var2);

    public final void aab(cnw cnw2) {
        if (cnw2 == null) {
            return;
        }
        this.qjj.aaa(cnw2, this.ano(), false);
    }

    public void aab(cod cod2) {
        assert (!this.ano());
    }

    public void gmn() {
        this.qjj.goy().setDefaultValues();
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + ": ServerObject=" + this.ano();
    }

    private SFMovementSpeedInfo gpa() {
        SFMovementSpeedInfo sFMovementSpeedInfo = new SFMovementSpeedInfo();
        sFMovementSpeedInfo.ContactVelocityClimbing = 2.0f;
        sFMovementSpeedInfo.ContactVelocityCrouchWalk = 1.5f;
        sFMovementSpeedInfo.ContactVelocityWalk = 1.75f;
        sFMovementSpeedInfo.ContactVelocityRun = 3.5f;
        sFMovementSpeedInfo.ContactVelocityRunStrafe = 2.6f;
        sFMovementSpeedInfo.ContactVelocitySprint = 6.0f;
        sFMovementSpeedInfo.ContactVelocitySwim = 2.0f;
        sFMovementSpeedInfo.ContactVelocitySwimFast = 4.0f;
        return sFMovementSpeedInfo;
    }

    private float dmi() {
        assert (!this.ano());
        assert (this.pyh != null);
        cnw cnw2 = this.goy();
        switch (cnw2.gnm()) {
            case 1: {
                return 10.0f;
            }
            case 2: {
                return this.pyh.ContactVelocityClimbing;
            }
            case 3: {
                float f = this.pyh.ContactVelocityCrouchWalk;
                if (this.gmj() instanceof cuv) {
                    f = cuq.aaa((cuv)this.gmj(), f);
                }
                return f;
            }
            case 4: {
                if (this.gmj() instanceof cyp && this.gmj() != null) {
                    return SFSkillConstants.bxn(((cyp)this.gmj()).getResourceType());
                }
                return 7.7f;
            }
            case 5: {
                return 1.75f;
            }
            case 6: {
                switch (cnw2.gnl()) {
                    case 1: {
                        return this.pyh.ContactVelocityRun;
                    }
                    case 2: {
                        return this.pyh.ContactVelocityWalk;
                    }
                    case 3: {
                        float f = 0.0f;
                        f = this.qjl[2] || this.qjl[3] ? this.pyh.ContactVelocityRunStrafe : this.pyh.ContactVelocityRun;
                        if (this.gmj() instanceof cuv) {
                            f = cuq.aaa((cuu)((cuv)this.gmj()), f);
                        }
                        return f;
                    }
                    case 4: {
                        if (qjo) {
                            return 25.0f;
                        }
                        return this.pyh.ContactVelocitySprint;
                    }
                }
                nhv.aav(5, "SFObjectStateManager", "getMaxContactVelocity() Unhandled movementmode found: '" + cnw2.gnt() + "'");
                return 0.0f;
            }
            case 7: {
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return this.pyh.ContactVelocitySwim;
                    }
                    case 4: {
                        if (qjo) {
                            return 60.0f;
                        }
                        return this.pyh.ContactVelocitySwimFast;
                    }
                }
                nhv.aav(5, "SFObjectStateManager", "getMaxContactVelocity() Unhandled movementmode while swimming found: '" + cnw2.gnt() + "'");
                return 0.0f;
            }
        }
        nhv.aav(5, "SFObjectStateManager", "getMaxContactVelocity() Unhandled posturemode provided: '" + cnw2.gnu() + "'");
        assert (false);
        return 0.0f;
    }

    public final void aae(boolean[] blArray) {
        if (this.qjl == null) {
            return;
        }
        boolean bl = false;
        int n = blArray.length;
        for (int i = 0; i < n; ++i) {
            if (!blArray[i]) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return;
        }
        assert (this.qjl.length == blArray.length);
        this.aad(blArray);
    }

    public final void aaa(SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes) {
        aiq aiq2;
        if ((sFObjectStateConstants$EventTypes == SFObjectStateConstants$EventTypes.EVENT_OBJECT_STANDING || sFObjectStateConstants$EventTypes == SFObjectStateConstants$EventTypes.EVENT_OBJECT_CROUCHING || sFObjectStateConstants$EventTypes == SFObjectStateConstants$EventTypes.EVENT_OBJECT_GETTING_UP) && this.gmj() instanceof cux && (aiq2 = ((cux)this.gmj()).bes()) != null && aiq2.vyk().wkb()) {
            return;
        }
        if (sFObjectStateConstants$EventTypes == null) {
            return;
        }
        this.aab(sFObjectStateConstants$EventTypes);
    }

    public void aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
    }

    public final void aaa(coo coo2) {
        if (coo2 == null) {
            return;
        }
        List list = (List)this.qjk.get((Object)coo2.gqb());
        if (list == null) {
            list = ner.dwb(5);
            this.qjk.put(coo2.gqb(), list);
        }
        if (list.contains(coo2)) {
            return;
        }
        list.add(coo2);
    }

    protected final void aab(SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes) {
        if (sFObjectStateConstants$EventTypes == null) {
            nhv.aav(5, "SFObjectStateManager", "handleEventOccured() EventType is null.");
            return;
        }
        List list = (List)this.qjk.get((Object)sFObjectStateConstants$EventTypes);
        if (list == null) {
            return;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            coo coo2 = (coo)list.get(i);
            if (!coo2.aaa(this)) continue;
            com[] comArray = coo2.gqd();
            int n2 = comArray.length;
            for (int j = 0; j < n2; ++j) {
                this.qjj.ade(comArray[j].cfp(), comArray[j].gpf());
            }
        }
    }

    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            default: 
        }
    }

    protected abstract void aah(int var1, String var2, String var3);

    protected final String aaf(boolean[] blArray) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        int n = this.qjl.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(blArray[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    protected final void bgj(int n) {
        SFGUID sFGUID = ((css)this.gmj()).hbf().itt();
        gjo gjo2 = (gjo)this.MessageDelegator.aap(6403, this.GUID, sFGUID);
        gjo2.qkm = n;
        this.MessageDelegator.abd(gjo2);
    }

    public void bfk(int n) {
    }

    public void bfl(int n) {
    }

    public void aaa(int n, boolean[] blArray) {
    }

    public void bfn(int n) {
    }

    public void aaa(dmd dmd2, float f) {
        assert (!this.ano());
    }

    public void aaa(dmd dmd2) {
        assert (!this.ano());
    }

    protected void gna() {
    }
}

