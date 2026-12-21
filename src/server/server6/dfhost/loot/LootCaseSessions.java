package dfhost.loot;

import java.util.*;
import java.security.SecureRandom;


public final class LootCaseSessions {
    public static final long ANIMATION_MS=10000,TTL=600000;
    public static final class Session {
        public final int owner,tier; public final long box; public final String token;
        public final LootCaseTable.Prize[] prizes;
        public final long opened;
        public int choice=-1; public boolean completed,rolling; public long completedAt,finishAt;
        Session(int owner,long box,int tier,LootCaseTable.Prize[] prizes,long now,String token){
            this.owner=owner;this.box=box;this.tier=tier;this.prizes=prizes.clone();opened=now;this.token=token;
        }
    }
    private final LinkedHashMap<String,Session> sessions=new LinkedHashMap<String,Session>();
    private final SecureRandom random=new SecureRandom();
    private void prune(long now){for(Iterator<Session> i=sessions.values().iterator();i.hasNext();)if(now-i.next().opened>=TTL)i.remove();}
    public Session open(int owner,long box,int tier,LootCaseTable.Prize[] prizes,long now){
        prune(now);
        for(Session s:sessions.values())if(s.owner==owner){
            if(s.box==box && !s.completed)return s;
            if(s.rolling)throw new IllegalStateException("Finish the current case roll first");
        }
        if(sessions.size()>=2048)throw new IllegalStateException("Case opener is busy; try later");

        for(Iterator<Session> i=sessions.values().iterator();i.hasNext();){Session s=i.next();if(s.owner==owner && !s.completed)i.remove();}
        byte[] bytes=new byte[16];random.nextBytes(bytes);StringBuilder token=new StringBuilder();
        for(byte b:bytes)token.append(String.format(Locale.ROOT,"%02x",b&255));
        Session s=new Session(owner,box,tier,prizes,now,token.toString());sessions.put(s.token,s);return s;
    }
    public Session get(int owner,String token,long now){
        prune(now);Session s=sessions.get(token);
        if(s==null || s.owner!=owner)throw new IllegalArgumentException("Case preview expired. Reopen the case.");
        return s;
    }
    public int choose(Session s){if(s.choice<0)s.choice=LootCaseTable.choose(s.prizes,random.nextInt(10000));return s.choice;}
    public void start(Session s,long now){if(s.completed || s.rolling)throw new IllegalStateException("Case already started");choose(s);s.rolling=true;s.finishAt=now+ANIMATION_MS+200;}
    public void cancel(Session s){if(!s.completed)s.rolling=false;}
    public void complete(Session s,long now){if(s.completed || !s.rolling || now<s.finishAt)throw new IllegalStateException("Receipt cannot be committed yet");s.completed=true;s.rolling=false;s.completedAt=now;}
}
