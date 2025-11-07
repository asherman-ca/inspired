package com.yourname.yourmod;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.screens.select.GridCardSelectScreen;
import com.megacrit.cardcrawl.helpers.FontHelper;

public class CardRankingUI {
    private CardRankingResponse rankings;
    private BitmapFont font;
    
    public void renderRankings(SpriteBatch sb, GridCardSelectScreen screen) {
        if (rankings == null || screen.selectedCards == null) {
            return;
        }
        
        for (int i = 0; i < screen.selectedCards.size(); i++) {
            AbstractCard card = screen.selectedCards.get(i);
            CardRankingResponse.CardRanking ranking = findRanking(card.name);
            
            if (ranking != null) {
                float x = card.current_x;
                float y = card.current_y - 100f; // Position below card
                
                // Render rank number
                String rankText = "#" + ranking.rank;
                Color rankColor = getRankColor(ranking.rank);
                FontHelper.renderFontCentered(sb, FontHelper.cardTitleFont, 
                    rankText, x, y, rankColor);
                
                // Render explanation
                FontHelper.renderSmartText(sb, FontHelper.cardDescFont_N, 
                    ranking.explanation, x, y - 30f, 
                    card.hb.width, 20f, Color.WHITE);
            }
        }
    }
    
    private Color getRankColor(int rank) {
        switch (rank) {
            case 1: return Color.GREEN;
            case 2: return Color.YELLOW;
            case 3: return Color.RED;
            default: return Color.WHITE;
        }
    }
    
    private CardRankingResponse.CardRanking findRanking(String cardName) {
        for (CardRankingResponse.CardRanking r : rankings.rankings) {
            if (r.cardName.equals(cardName)) {
                return r;
            }
        }
        return null;
    }
    
    public void setRankings(CardRankingResponse rankings) {
        this.rankings = rankings;
    }
}