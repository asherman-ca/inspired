package com.asher.inspired;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.screens.select.GridCardSelectScreen;
import java.util.ArrayList;
import java.util.List;

public class CardDataCollector {
    
    public static String getDeckAsString() {
        List<String> deckCards = new ArrayList<>();
        for (AbstractCard card : AbstractDungeon.player.masterDeck.group) {
            deckCards.add(card.name);
        }
        return String.join(", ", deckCards);
    }
    
    public static List<String> getCardChoices() {
        List<String> choices = new ArrayList<>();
        GridCardSelectScreen screen = AbstractDungeon.gridSelectScreen;
        if (screen != null && screen.selectedCards != null) {
            for (AbstractCard card : screen.selectedCards) {
                choices.add(card.name);
            }
        }
        return choices;
    }
}