import basemod.interfaces.PostRenderSubscriber;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.screens.select.GridCardSelectScreen;
import java.util.concurrent.CompletableFuture;

public class Inspired implements PostRenderSubscriber {
    private OpenAIClient openAIClient;
    private CardRankingUI rankingUI;
    private boolean hasRequestedRankings = false;
    
    @Override
    public void receivePostInitialize() {
        openAIClient = new OpenAIClient();
        rankingUI = new CardRankingUI();
    }
    
    @Override
    public void receivePostRender(SpriteBatch sb) {
        if (AbstractDungeon.screen == AbstractDungeon.CurrentScreen.GRID_SELECT) {
            GridCardSelectScreen screen = AbstractDungeon.gridSelectScreen;
            
            // Request rankings once when screen appears
            if (!hasRequestedRankings && screen.selectedCards != null && 
                screen.selectedCards.size() > 0) {
                requestRankings(screen);
                hasRequestedRankings = true;
            }
            
            // Render rankings
            rankingUI.renderRankings(sb, screen);
        } else {
            hasRequestedRankings = false; // Reset when screen changes
        }
    }
    
    private void requestRankings(GridCardSelectScreen screen) {
        String deck = CardDataCollector.getDeckAsString();
        List<String> choices = CardDataCollector.getCardChoices();
        
        // Make async API call
        CompletableFuture.supplyAsync(() -> {
            return openAIClient.getCardRankings(deck, choices);
        }).thenAccept(rankings -> {
            if (rankings != null) {
                rankingUI.setRankings(rankings);
            }
        });
    }
}