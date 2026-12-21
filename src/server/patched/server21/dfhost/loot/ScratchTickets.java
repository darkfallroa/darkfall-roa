package dfhost.loot;

import java.util.Random;

public final class ScratchTickets {
    public static final String[] TICKETS={"r_Agon Scratch-Off","r_Agon Scratch-Off Blue","r_Agon Scratch-Off Purple"};
    private static final int[] WEIGHTS={700,40,120,1500,40};
    private static final int[] QUANTITY={12000,40000,3,8000,1};
    private static final String[] RESOURCE={"r_Gold","r_Gold",LootBoxTable.BASE,"r_Gold","r_Skin Voucher"};

    public static int tier(String resource) {
        for(int i=0;i<TICKETS.length;i++)if(TICKETS[i].equals(resource))return i;
        return -1;
    }
    public static int price(int tier) {return 8000<<tier;}
    public static LootBoxTable.Reward[] reward(int prize,int tier) {
        return prize<0?new LootBoxTable.Reward[0]:new LootBoxTable.Reward[]{
            new LootBoxTable.Reward(RESOURCE[prize],QUANTITY[prize]<<tier)
        };
    }
    public static int winner(int roll) {
        if(roll<0||roll>=10000)throw new IllegalArgumentException("Invalid scratch roll");
        for(int i=0;i<WEIGHTS.length;i++){roll-=WEIGHTS[i];if(roll<0)return i;}
        return -1;
    }
    public static String board(int prize, Random random) {
        int[] counts=new int[8];char[] cells=new char[9];int at=0;
        if(prize>=0){counts[prize]=3;while(at<3)cells[at++]=(char)('0'+prize);}
        while(at<9){
            int symbol=random.nextInt(8);

            if(counts[symbol]>=(symbol<5?2:3))continue;
            counts[symbol]++;cells[at++]=(char)('0'+symbol);
        }
        for(int i=8;i>0;i--){int j=random.nextInt(i+1);char a=cells[i];cells[i]=cells[j];cells[j]=a;}
        return new String(cells);
    }
    private ScratchTickets() {}
}
