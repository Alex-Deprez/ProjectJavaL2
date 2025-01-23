package ares;

import util.*;

    public class Army extends Building{
        
        private int soldierIn;
        private Cell cell;
        public Army(Player player,Cell cell){
            super(player, 1);
            this.soldierIn = 0;
            this.cell = cell;
        }

        public void addSoldier(int nb){
            this.soldierIn +=nb;
            if (this.soldierIn >5){
                this.cell.setBuilding(new Camp(this.player, this.soldierIn));
            }
        }
        
}
