import spenefett.util.SFVector3;


public final class DfAiPerception {
    static float movingNoise(float original, boolean player, boolean crouched, boolean unavailable, SFVector3 velocity) {
        if (!player || crouched || unavailable || velocity == null) return original;
        float speed2 = velocity.x*velocity.x + velocity.z*velocity.z;
        return Float.isNaN(speed2) || speed2 < .25f ? original : Math.max(original,.5f);
    }
    public static float noise(float original, kfz target) {
        return movingNoise(original,target.bbg(),target.bZU(),target.bZV(),target.getVelocity());
    }
    static boolean within(SFVector3 self, SFVector3 target, float selfRadius, float targetRadius) {
        if (self == null || target == null || Math.abs(self.y-target.y)>3f) return false;
        float reach=2f+Math.min(3f,Math.max(0,selfRadius))+Math.min(1f,Math.max(0,targetRadius));
        double dx=self.x-target.x,dz=self.z-target.z;
        return dx*dx+dz*dz<=reach*reach;
    }
    public static boolean close(lzi monster, kfz target, boolean knownBlocked) {
        if (knownBlocked || target==null || !target.bbg() || target.bZV() || target.bZU()) return false;
        return within(monster.getPosition(),target.getPosition(),monster.cts().bZA(),target.bZA());
    }
    private DfAiPerception() { }
}
