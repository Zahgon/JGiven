package com.tngtech.jgiven.impl;

import com.google.common.collect.ImmutableList;
import com.tngtech.jgiven.report.model.Word;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

class SentenceBuilder {

    private final Deque<Word> words = new ArrayDeque<>();

    private boolean joinNextWord;

    boolean hasWords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<Word> getWords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addIntroWord(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addWord(Word word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addWord(String value, boolean joinToPreviousWord, boolean joinToNextWord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addWord(Word word, boolean joinToPreviousWord, boolean joinToNextWord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
