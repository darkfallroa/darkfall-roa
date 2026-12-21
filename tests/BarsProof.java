import java.util.Properties;
class BarsProof {
    public static void main(String[] args)throws Exception{
        for(String name:new String[]{"LocalActionBars","LocalChatStyle$LegacyBarsToggle"}){
            Class.forName(name,false,BarsProof.class.getClassLoader()).getDeclaredMethods();
        }
        // Restore only the fallback instruction and authenticate the entire class,
        // including method bodies, constants, frames and debug attributes.
        byte[] bytes;
        try(var stream=BarsProof.class.getClassLoader().getResourceAsStream("LocalActionBars.class")){
            bytes=stream.readAllBytes();
        }
        int start=14995;
        if(bytes[start+78]!=4 || (bytes[start+79]&255)!=172)throw new AssertionError("Expected true return");
        // A null character preference enters the global fallback at byte 38.
        // Missing options, wrong type and false all jump to 78. True pushes 1 at 74.
        for(int pc:new int[]{14,24,42,59,71}){
            int target=pc+((bytes[start+pc+1]&255)<<8)+(bytes[start+pc+2]&255);
            if(target!=(pc<38?38:78))throw new AssertionError("Preference branch");
        }
        if(bytes[start+74]!=4||bytes[start+75]!=(byte)167||bytes[start+77]!=4)
            throw new AssertionError("Global true should also select legacy");
        bytes[start+78]=3;
        String hash=java.util.HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(bytes));
        if(!hash.equals("986cd36c7ba5ee2dfd86fe884aaaa56458252a2bb69b6908b13316b298729787"))
            throw new AssertionError("Unexpected change outside the default");
        LocalActionBarLayout first=LocalActionBarLayout.read(new Properties());
        if(first.legacy!=null)throw new AssertionError();
        first.legacy=false;
        if(LocalActionBarLayout.read(first.write()).legacy!=Boolean.FALSE)throw new AssertionError();
        if(LocalActionBarLayout.read(new Properties()).legacy!=null)throw new AssertionError();
        first.legacy=true;
        if(LocalActionBarLayout.read(first.write()).legacy!=Boolean.TRUE)throw new AssertionError();
        System.out.println("Bar classes verified and preferences round-tripped");
    }
}
