import spenefett.util.SFVector3;
import dfhost.services.TestMobProjectileLock;


public final class DfMobProjectileLock {
    public static void note(lzi actor,kfz target,loa skill) {
        if(actor.cts()==null || !TestMobProjectileLock.enabledFor(actor.cts().br())
                || actor.dfAttackType()!=spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC
                || DfMobAim.kind(actor.dfAttackType(),actor.csJ())!=DfMobAim.Kind.SPELL
                || !DfMobAim.useGameNodeLead(DfMobAim.forMob(actor.cts().br(),DfMobAim.Kind.SPELL)))return;
        TestMobProjectileLock.note(skill.getGUID(),skill.gQ(),skill.BO(),target.cp(),target.bZG());
    }

    public static void bind(ddg missile,bhl skill) {
        if (dfhost.services.ArrowReplay.ENABLED && skill.HM != null) {
            drx actor = skill.HM.bWI();
            if (actor instanceof beo) {
                dfhost.services.ArrowReplay.tagSpell(missile.getGUID(), actor.getGUID(), skill.BO(), missile.qg());
                return;
            }
        }
        if(!TestMobProjectileLock.bind(missile.getGUID(),skill.getGUID(),skill.gQ(),skill.BO()))return;
        aod info=(aod)hsj.bvT().get(new htv(skill.gQ(),0));
        SFVector3 direction=TestMobProjectileLock.launchDirection(missile.getGUID(),missile.getPosition(),
                info==null?70f:info.Au());
        if(direction!=null) {
            missile.setRotation(jei.cy(direction));
            missile.setStartDirection(new SFVector3(0,0,1));
        }
    }

    private DfMobProjectileLock() {}
}
