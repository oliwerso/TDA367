package game.model.checkItems;

/// TODO EJ KLAR, kolla gentemot fil innehållande alla anomymakoder om finns
public class CheckAnonymousCode extends AbstractCheckList {
    @Override
    public boolean check() {
        return false;
    }

    @Override
    public String getName() {
        return "Anonymous code";
    }
}
