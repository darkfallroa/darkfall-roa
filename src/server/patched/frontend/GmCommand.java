package dfhost.frontend;

final class GmCommand {
    static int parse(int level,String line){
        if(level<15)return -1;
        String input=line.trim().toLowerCase(java.util.Locale.ROOT);
        if(input.equals("!gm online"))return 0;
        if(!input.matches("!gm kick [0-9]{5,7}"))return -1;
        int id=Integer.parseInt(input.substring(9));
        return id>=50000 && id<=1048575?id:-1;
    }
    static boolean permits(int level,int actor,int requested,int otherLevel,int other){
        return level>=15 && actor>=50000 && actor!=other && requested>=50000 &&
               requested==other && otherLevel<level;
    }
}
