// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;

public class bxc
extends bvy {
    private foo nnx = null;
    private aiq dxg = null;
    private List nny = new ArrayList();
    private css nnz;
    private int noa;
    private double nob = 60.0;
    private double noc = 10.0;
    private double nod = 45.0;
    private double noe = 60.0;
    private final double nof = 180.0;

    public bxc() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PERFORM_CAMPING_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        SFActiveSkill sFActiveSkill;
        this.nnx = foo2;
        this.nnz = (css)this.apq(foo2.TargetObjectGUID);
        if (this.nnz == null) {
            nhv.aav(5, "SFPerformCampingEffectFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        if (!(this.nnz instanceof cux)) {
            nhv.aav(5, "SFPerformCampingEffectFO", "doFunction() targetObject " + String.valueOf(foo2.TargetObjectGUID) + " is not a player object server.");
            this.fdb();
            return;
        }
        cux cux2 = (cux)this.nnz;
        this.dxg = cux2.bes();
        this.dxg.aaa(this);
        switch (this.dxg.ayx().adf()) {
            case CAPITAL_NPC: 
            case LAWFUL_NPC: {
                this.nob = this.noc;
                break;
            }
            case LAWLESS_DUNGEON: 
            case LAWFUL_DUNGEON: {
                this.nob = this.nod;
                break;
            }
            default: {
                this.nob = this.noe;
            }
        }
        if (this.dxg.axi().hfk().goy().gnk() == 2) {
            this.dxg.aad(1.0);
            return;
        }
        boolean bl = this.dxg.axp().ada(4102);
        if (this.dxg.axi().hfk().goy().gni() == 1) {
            nhv.aav(5, "SFPerformCampingEffectFO", "setCampingTimer() player logging out while falling, adding 3 minute to logout timer.");
            this.nob += 180.0;
        }
        if (bl) {
            double d = this.dxg.awl();
            this.nob += d;
            this.dxg.aaa("Logging out while in combat. Adding " + String.format("%.1f", d) + " seconds.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
        if (this.nob > 180.0) {
            this.nob = 180.0;
        }
        if ((sFActiveSkill = this.nnz.had().bzi(SFSkillConstants.vyq)) == null) {
            this.fdb();
            return;
        }
        this.noa = sFActiveSkill.ciu();
        this.aac(this.nnz, this.noa);
        this.dxg.aad(this.nob);
        if (foo2.lbw()) {
            this.aaa(foo2, true, this.nnz.getGUID());
        }
    }

    @Override
    protected void fda() {
        assert (this.nny != null);
        this.aqc(this.nnx.TargetObjectGUID);
        this.dxg.aaa(false);
        this.dxg.avo();
        this.dxg.aaa((bxc)null);
        this.fdb();
        css css2 = (css)this.apq(this.nnx.TargetObjectGUID);
        if (css2 != null) {
            css2.bes().add(false);
        }
    }

    public void agx(float f) {
        this.nob = f;
        this.aac(this.nnz, this.noa);
    }

    private void aac(SFPhysicalObject sFPhysicalObject, int n) {
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(this.nob);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aot(10640);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.ack(1.0f);
        azz2.acm(1.0f);
        azz2.aiv(this.nnx.hjk);
        azz2.aox(this.nnx.hjl);
        azz2.aoy(this.nnx.hjm);
        azz2.aoz(bsb.mqn);
        azz2.apa(n);
        azz2.aiw(this.GUID);
        this.nny.add(azz2.cik());
        sFPhysicalObject.aaa(azz2, sFPhysicalObject.gdz().gav());
    }

    private void aqc(SFGUID sFGUID) {
        gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.GUID, sFGUID);
        gbh2.acom = false;
        gbh2.airo = true;
        gbh2.nlw = this.nny.toArray(new SFGUID[0]);
        this.MessageDelegator.abd(gbh2);
    }
}

