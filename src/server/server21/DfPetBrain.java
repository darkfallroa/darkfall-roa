import dfhost.pets.PetMotion;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;


public final class DfPetBrain extends ggh {
    private static final java.util.Set<Long> petActors=new java.util.HashSet<Long>();
    public static boolean emptyInventory(spenefett.util.SFGUID actor,java.util.Map items){
        return "roa64".equals(System.getProperty("dfhost.clientProfile")) && actor!=null
            && items!=null && items.isEmpty() && petActors.contains(actor.getGUID());
    }
    public static boolean emptyEquipment(ft[] equipment) {
        return "roa64".equals(System.getProperty("dfhost.clientProfile"))
            && equipment != null && equipment.length == 0;
    }
    private final DfPetSpawnpoint point;
    private final PetMotion.Ground motion = new PetMotion.Ground();
    private double previous = -1;
    private final long actor;
    DfPetBrain(lzi monster, DfPetSpawnpoint point) {
        super(monster); this.point = point;actor=monster.ctj().getGUID();petActors.add(actor);
    }
    @Override public void terminate(){petActors.remove(actor);super.terminate();}
    public static ggh attach(ggh original, lzi monster, eal spawnpoint) {
        if (!(spawnpoint instanceof DfPetSpawnpoint)) return original;
        if (monster.lDf == null) throw new IllegalStateException("Ground pet needs an engine movement controller");
        if (original != null) original.terminate();
        return new DfPetBrain(monster, (DfPetSpawnpoint)spawnpoint);
    }
    @Override protected SFAITactic$SFAITacticType vs() { return SFAITactic$SFAITacticType.TACTIC_FOLLOW; }
    @Override public void P(SFGameTime time) { }
    @Override public void z(SFGameTime time) {
        if (time.TotalTime == previous) return;
        if (time.TotalTime < previous) { WU.stop(); return; }
        previous = time.TotalTime;
        kfz owner = point.ownerTarget();
        if (owner == null || !owner.px()) { WU.stop(); return; }

        WU.ctl().d(owner);
        PetMotion.GroundStep step = motion.step(position(owner.getPosition()), owner.bZC(), position(WU.getPosition()), time.TotalTime);
        switch (step.action) {
            case REMOVE: point.retire("Repeated terrain fall"); return;
            case CATCH_UP:
                WU.a("pet catch-up", vector(step.destination), -1, false); return;
            case STOP: WU.stop(); return;
            default:
                WU.lDf.dl(owner.getPosition());
                if (step.action == PetMotion.Action.SPRINT) WU.lDf.pT(true);
                else if (step.action == PetMotion.Action.RUN) WU.lDf.pT(false);
                else WU.lDf.cvq();
        }
    }
    private static PetMotion.Position position(SFVector3 value) { return new PetMotion.Position(value.x,value.y,value.z); }
    private static SFVector3 vector(PetMotion.Position value) { return new SFVector3(value.x,value.y,value.z); }
}
