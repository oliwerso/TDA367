package game.model.checkItems;


/// TODO EJ KLAR, vad klassar vi som fusk?
public class CheckCheating extends AbstractCheckList {
    @Override
    public boolean check() {
        return false;
    }

    @Override
    public String getName() {
        return "Cheating";
    }
}
