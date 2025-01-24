package util;
//import util.player;

public class Army extends Building{
        
        private int soldierIn;
        public Army(Player player,Cell cell){
            super(player, 1);
            this.soldierIn = 0;
            
        }
        public int getNulberofSoldier(){
            return this.soldierIn;
        }
        public void addSoldier(int nb){
            this.soldierIn +=nb;
        }
        public Camp upgrade(){
            return new Camp(this.player, this.soldierIn);
        }        
}
