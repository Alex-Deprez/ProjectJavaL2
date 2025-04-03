package action;
import util.Board;
import java.util.List; 
import gameUtil.item.*;

public class ExchangeWithHarbor extends Exchange{
    
    /**
     * Create the Exchange action
     * @param name the name of the action
     * @param board the board on which we
     */
    public ExchangeWithHarbor(String name, Board board, List<Resource> resources) {
        super(name, board, resources);
        ExchangeWithHarbor.ressourceneeded = 2;
    }

    
}
