package dfhost.services;






public final class GmSpawnSupport {
    private GmSpawnSupport() { }

    public static long[] flightProgress(int type){
        NativeServices services=NativeServices.instance();
        return services==null?new long[3]:services.air.progress(type);
    }






    public static String navMeshAt(float x, float y, float z, float maxDist) {
        NativeServices s = NativeServices.instance();
        if (s == null) return null;
        return s.ai.navMeshNameAt(x, y, z, maxDist);
    }


    public static String[] authoringGround(float x,float y,float z) {
        NativeServices services=NativeServices.instance();
        return services==null?null:services.ai.authoringGround(x,y,z);
    }


    public static void prepareAuthoring(float x,float y,float z,float radius,float[][] candidates)throws Exception{
        NativeServices services=NativeServices.instance();
        if(services==null)throw new IllegalStateException("AI navigation service is not ready");
        boolean covered=true;
        for(float[] p:candidates)if(services.ai.authoringGround(p[0],p[1],p[2])==null){covered=false;break;}
        if(covered)return;
        String state=System.getProperty("dfhost.worldEdit.file");
        if(state==null)throw new IllegalStateException("World editor storage is not configured");
        java.io.File directory=new java.io.File(new java.io.File(state).getAbsoluteFile().getParentFile(),"world_edit_navigation");
        java.io.File mesh=dfhost.terrain.WorldEditNavigation.prepare(services.data.root,directory,x,y,z,radius);
        services.ai.loadAuthoringMesh(mesh);
    }


    public static String prepareAir(float x,float y,float z,float radius)throws Exception{
        NativeServices services=NativeServices.instance();
        if(services==null)throw new IllegalStateException("AI navigation service is not ready");
        String state=System.getProperty("dfhost.worldEdit.file");
        if(state==null)throw new IllegalStateException("World editor storage is not configured");
        java.io.File directory=new java.io.File(new java.io.File(state).getAbsoluteFile().getParentFile(),"world_edit_navigation");
        java.io.File mesh=dfhost.terrain.WorldEditNavigation.prepare(services.data.root,directory,x,y,z,radius,true);
        if(!new java.io.File(directory,mesh.getName()+"_hmp").isFile())throw new IllegalStateException("Aerial height map is not ready");
        services.ai.loadAuthoringMesh(mesh);return mesh.getName();
    }


    public static float[] objectPositions() {
        NativeServices s = NativeServices.instance();
        return s == null || s.sensors == null ? null : s.sensors.typedPositions();
    }
}
