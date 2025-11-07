package com.asher.inspired;

import basemod.BaseMod;
import basemod.interfaces.*;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.localization.UIStrings;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.screens.select.GridCardSelectScreen;

public class Inspired implements PostInitializeSubscriber, 
                                PostUpdateSubscriber {
    
    public static final String MOD_ID = "inspired";
    
    public Inspired() {
        BaseMod.subscribe(this);
    }
    
    @Override
    public void receivePostInitialize() {
        // Initialize your mod here
        Settings.isModded = true;
    }

    @Override
    public void receivePostUpdate() {
        // Update logic if needed
    }

    @Override
    public void receivePostRender(SpriteBatch sb) {
        if (AbstractDungeon.screen == AbstractDungeon.CurrentScreen.GRID_SELECT) {
            GridCardSelectScreen screen = AbstractDungeon.gridSelectScreen;
            // Your UI rendering code will go here later
        }
    }
}