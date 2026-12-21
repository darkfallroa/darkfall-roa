package dfhost.dbgate;

import java.util.List;





public final class StoreCharacterChanges {
    public static final int NAME=1, RACE=2;
    private StoreCharacterChanges(){}
    public static void register(SqlEngine engine){
        engine.register("roaCharacterService",new SqlEngine.Procedure(){
            public SqlEngine.Result call(SqlEngine e,List<Object> a){return apply(e,a);}
        });
    }
    private static long number(Object value){
        try{return Long.parseLong(String.valueOf(value));}
        catch(RuntimeException bad){throw new SqlEngine.Unsupported("Invalid character service integer");}
    }
    private static String text(Object value){return value==null?"":String.valueOf(value);}
    private static SqlEngine.Result refused(String reason){
        SqlEngine.Result r=new SqlEngine.Result();r.errorCode=1105;r.summary=reason;return r;
    }
    private static String quote(String value){return "'"+value.replace("\\","\\\\").replace("'","\\'")+"'";}
    static SqlEngine.Result apply(SqlEngine e,List<Object> a){
        if(a==null||a.size()!=11)return refused("Invalid character service argument count");
        long game=number(a.get(0)),world=number(a.get(1)),account=number(a.get(2)),character=number(a.get(3));
        long tokenSpace=number(a.get(4)),tokenObject=number(a.get(5));int kind=(int)number(a.get(6));
        String first=text(a.get(7)),last=text(a.get(8));int race=(int)number(a.get(9)),gender=(int)number(a.get(10));
        if(game<0||world<0||account<=0||character<=0||tokenSpace<=0||tokenObject<=0||(kind!=NAME&&kind!=RACE))
            return refused("Invalid character service identity");
        String where=" WHERE GameID="+game+" AND WorldID="+world+" AND AccountID="+account+" AND CharacterID="+character;
        SqlEngine.Result found=e.execute("SELECT FirstName,LastName,Race,Gender,StoreServiceReceipts FROM login_characters"+where);
        if(found.errorCode!=0||found.rows.size()!=1)return refused("Character is not owned by this account");
        Object[] row=found.rows.get(0);String receipts=text(row[4]);
        String receipt=";"+tokenSpace+"."+tokenObject+":";
        if(receipts.contains(receipt))return answer(row,true);
        SqlEngine.Result otherReceipts=e.execute("SELECT StoreServiceReceipts FROM login_characters WHERE GameID="+game+" AND WorldID="+world);
        if(otherReceipts.errorCode!=0)return refused("Token receipt check failed");
        for(Object[] other:otherReceipts.rows)if(text(other[0]).contains(receipt))return refused("This token has already been redeemed");
        if(receipts.length()>64000)return refused("Character service receipt storage requires maintenance");
        String changes;
        if(kind==NAME){

            if(!first.matches("[A-Za-z0-9]{3,20}")||!last.matches("[A-Za-z0-9]{3,20}")
                    ||first.replaceAll("[^0-9]","").length()>2||last.replaceAll("[^0-9]","").length()>2)
                return refused("Use 3 to 20 letters with at most two digits in each name");
            if(first.equalsIgnoreCase(text(row[0]))&&last.equalsIgnoreCase(text(row[1])))return refused("Choose a different name");
            SqlEngine.Result names=e.execute("SELECT CharacterID,FirstName,LastName FROM login_characters WHERE GameID="+game+" AND WorldID="+world);
            if(names.errorCode!=0)return refused("Name availability check failed");
            for(Object[] other:names.rows)
                if(number(other[0])!=character&&first.equalsIgnoreCase(text(other[1]))&&last.equalsIgnoreCase(text(other[2])))
                    return refused("That character name is already in use");
            changes="FirstName="+quote(first)+",LastName="+quote(last);
        }else{
            if(race<1||race>6||gender<1||gender>2)return refused("Choose a valid race and gender");
            if(race==number(row[2])&&gender==number(row[3]))return refused("Choose a different race or gender");
            changes="Race="+race+",Gender="+gender;
        }
        String stamp=receipt+kind+":"+first+":"+last+":"+race+":"+gender+";";
        SqlEngine.Result saved=e.execute("UPDATE login_characters SET "+changes+",StoreServiceReceipts="+quote(receipts+stamp)+where);
        if(saved.errorCode!=0||saved.rowsAffected!=1)return saved.errorCode!=0?saved:refused("Character service was not saved");
        Object[] changed=row.clone();if(kind==NAME){changed[0]=first;changed[1]=last;}else{changed[2]=race;changed[3]=gender;}
        return answer(changed,false);
    }
    private static SqlEngine.Result answer(Object[] row,boolean replay){
        SqlEngine.Result r=new SqlEngine.Result();
        r.names=new String[]{"Replay","FirstName","LastName","Race","Gender"};
        r.types=new SqlEngine.Type[]{SqlEngine.Type.INT,SqlEngine.Type.STRING,SqlEngine.Type.STRING,SqlEngine.Type.INT,SqlEngine.Type.INT};
        r.rows.add(new Object[]{replay?1:0,row[0],row[1],row[2],row[3]});r.summary=replay?"Character service already committed":"Character service committed";
        return r;
    }
}
