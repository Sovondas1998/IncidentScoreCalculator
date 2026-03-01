package org.sovon;

// Immutable DTO holding WHAT and HOW scores
public record ScoreResult(int whatScore, int howScore) {

public int finalScore() {
        return whatScore + howScore;
        }
        }