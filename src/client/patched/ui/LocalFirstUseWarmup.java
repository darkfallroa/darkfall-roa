/** Resolve and verify common effect classes during loading, without creating or firing effects. */
public final class LocalFirstUseWarmup {
    private static boolean complete;
    static final String PREFIX="spenefett.gamelogic.framework.object.specialeffect.effects.";
    static final String[] TYPES={
        "SFSpecialEffectFactory","SFSpecialEffectMainObject","SFSpecialEffectSingleParticleSystem",
        "SFSpecialEffectParticleExplosion","SFSpecialEffectParticleTrail","SFSpecialEffectParticleSphere",
        "SFSpecialEffectMissileParticle","SFSpecialEffectMissileParticleTrajectory",
        "SFSpecialEffectMeshMissile","SFSpecialEffectMeshSimple","SFSpecialEffectMeshSpell",
        "SFSpecialEffectSingleLightFlash","SFSpecialEffectLightningStorm","SFSpecialEffectLightningBeam",
        "SFSpecialEffectLightningGun","SFSpecialEffectSingle3DAudio","SFSpecialEffectRandom3DAudio",
        "SFSpecialEffectSingleSphericalLight","SFSpecialEffectPhysicsSphereForce",
        "SFSpecialEffectPhysicsSourceTargetForce","SFSpecialEffectPhysicsCylinderForce"
    };
    static int link(ClassLoader loader,String... names) throws ClassNotFoundException {
        int count=0;
        for(String name:names) {
            Class<?> type=Class.forName(name,false,loader);
            type.getDeclaredConstructors();type.getDeclaredMethods();count++;
        }
        return count;
    }
    public static void loading() {
        if(complete)return;
        complete=true;
        long start=System.nanoTime();int count=0;
        for(String type:TYPES) {
            try{count+=link(LocalFirstUseWarmup.class.getClassLoader(),PREFIX+type);}
            catch(ClassNotFoundException|LinkageError error){System.err.println("Spell class preload skipped "+type+": "+error);}
        }
        System.out.println("Spell class preload: verified "+count+" types in "+((System.nanoTime()-start)/1_000_000)+" ms during loading; no effects instantiated");
    }
    private LocalFirstUseWarmup(){}
}
