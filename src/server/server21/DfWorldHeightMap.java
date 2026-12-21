import java.io.File;


public final class DfWorldHeightMap {
    public static File file(String name) {
        if(name.matches("worldedit_[0-9a-f]{24}_hmp")) {
            String state=System.getProperty("dfhost.worldEdit.file");
            if(state==null)throw new IllegalStateException("World editor storage is not configured");
            return new File(new File(new File(state).getAbsoluteFile().getParentFile(),"world_edit_navigation"),name);
        }
        return new File(hip.igT+"pathgraphs/"+name);
    }
    private DfWorldHeightMap(){}
}
