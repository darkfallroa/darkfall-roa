package dfhost.frontend;
public final class LoginProof {
    public static void main(String[] args) throws Exception {
        System.setProperty("dfhost.selfTest.appVersion","41");
        String ticket=new java.io.BufferedReader(new java.io.InputStreamReader(System.in,"US-ASCII")).readLine();
        int id=args.length==2?0:Integer.parseInt(args[2]);
        Simulator.Login login=Simulator.login(Integer.parseInt(args[1]),args[0],ticket,id);
        try {
            if (login.resp==null) System.exit(3);
            if(args.length>2){
                try{WorldProof.run(login,args[0],id);}
                catch(Exception e){java.nio.file.Files.write(java.nio.file.Paths.get("proof-"+args[1]+".txt"),e.getClass().getSimpleName().getBytes("US-ASCII"));System.exit(16);}
            }
        } finally { login.c.close(); }
    }
}
