package com.tngtech.jgiven;

import com.tngtech.jgiven.annotation.IntroWord;
import com.tngtech.jgiven.annotation.StepComment;
import com.tngtech.jgiven.base.StageBase;

/**
 * Base class for Stages.
 * Defines some introduction words.
 * Follows the fluent interface pattern.
 *
 * @param <SELF> the type of the extending class to realize the fluent interface
 */
public class Stage<SELF extends Stage<?>> extends StageBase<SELF> {

    @IntroWord
    public SELF given() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @IntroWord
    public SELF when() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @IntroWord
    public SELF then() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @IntroWord
    public SELF and() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @IntroWord
    public SELF with() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @IntroWord
    public SELF but() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @StepComment
    public SELF comment(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
