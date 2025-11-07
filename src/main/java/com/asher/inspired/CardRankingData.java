package com.yourname.yourmod;

import java.util.List;

public class CardRankingResponse {
    public List<CardRanking> rankings;
    
    public static class CardRanking {
        public String cardName;
        public int rank;
        public String explanation;
    }
}