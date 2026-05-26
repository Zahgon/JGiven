package com.tngtech.jgiven.impl.tag;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

class TagCollector implements Collector<ResolvedTags.ResolvedTag, ResolvedTags, ResolvedTags> {

    @Override
    public Supplier<ResolvedTags> supplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BiConsumer<ResolvedTags, ResolvedTags.ResolvedTag> accumulator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BinaryOperator<ResolvedTags> combiner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Function<ResolvedTags, ResolvedTags> finisher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Characteristics> characteristics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
