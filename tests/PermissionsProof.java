package dfhost.frontend;

public final class PermissionsProof {
    public static void main(String[] args){
        for(int level=0;level<=16;level++){
            boolean gm=level>=15;
            if((GmCommand.parse(level,"!gm kick 50001")==50001)!=gm ||
               (GmCommand.parse(level,"!gm online")==0)!=gm ||
               GmCommand.permits(level,50000,50001,0,50001)!=gm ||
               GmCommand.permits(level,50000,50001,16,50001) ||
               GmCommand.permits(level,50000,50001,0,50002) ||
               GmCommand.parse(level,"!gm kick 50001 trailing")!=-1)
               throw new AssertionError();
        }
    }
}
