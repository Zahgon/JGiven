package com.tngtech.jgiven.report.analysis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.tngtech.jgiven.report.model.*;

public class CaseDifferenceAnalyzer {

    public void analyze(ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Sequence {

        List<Word> input;

        List<Integer> elements = new ArrayList<Integer>();

        int getLastIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isAtEnd() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDifferenceToWords() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static List<Sequence> findCommonSequence(List<List<Word>> input) {
        List<Sequence> result = new ArrayList<Sequence>();
        for (List<Word> s : input) {
            Sequence seq = new Sequence();
            seq.input = s;
            result.add(seq);
        }
        int[] startIndices = new int[input.size()];
        while (!someAtEnd(result)) {
            Searcher searcher = new Searcher(input, startIndices);
            int[] nextMatching = searcher.findNextMatching();
            if (nextMatching == null) {
                break;
            }
            for (int i = 0; i < result.size(); i++) {
                result.get(i).elements.add(nextMatching[i]);
            }
            startIndices = incAllByOne(nextMatching);
        }
        return result;
    }

    private static int[] incAllByOne(int[] matching) {
        int[] result = new int[matching.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = matching[i] + 1;
        }
        return result;
    }

    private static boolean someAtEnd(List<Sequence> result) {
        for (Sequence s : result) {
            if (s.isAtEnd()) {
                return true;
            }
        }
        return false;
    }

    static class Searcher {

        List<List<Word>> input;

        int[] currentIndices;

        int currentRow;

        Word value;

        int[] startIndices;

        Searcher(List<List<Word>> input, int[] startIndices) {
            this.input = input;
            this.startIndices = startIndices;
            currentIndices = Arrays.copyOf(startIndices, startIndices.length);
            initSearch();
        }

        private void initSearch() {
            value = input.get(0).get(currentIndices[0]);
            currentRow = 1;
        }

        public int[] findNextMatching() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private int[] findNext() {
            while (currentRow < input.size()) {
                if (currentRowAtEnd()) {
                    if (!backTrack()) {
                        return null;
                    }
                    continue;
                }
                if (getCurrentValue().equals(value)) {
                    currentRow++;
                } else {
                    currentIndices[currentRow] = getCurrentIndex() + 1;
                }
            }
            return currentIndices;
        }

        private boolean backTrack() {
            if (currentRow == 0) {
                currentIndices[currentRow] = getCurrentIndex() + 1;
                if (currentRowAtEnd()) {
                    return false;
                }
                value = getCurrentValue();
                currentRow++;
                return true;
            }
            currentIndices[currentRow] = startIndices[currentRow];
            currentRow--;
            return backTrack();
        }

        private Word getCurrentValue() {
            return input.get(currentRow).get(getCurrentIndex());
        }

        private int getCurrentIndex() {
            return currentIndices[currentRow];
        }

        private boolean currentRowAtEnd() {
            return getCurrentIndex() == input.get(currentRow).size();
        }
    }

    private static final class CaseArguments {

        final List<ArgumentHolder> arguments;

        private CaseArguments(List<ArgumentHolder> arguments) {
            this.arguments = arguments;
        }

        public ArgumentHolder get(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ParameterMatch {

        String parameter;

        int index;
    }

    static class ArgumentHolder {

        Word word;

        Set<ParameterMatch> params;
    }

    /**
     * Collect all possible argument matches.
     * This results in a set of possible case arguments for each step argument
     */
    static class CollectPhase extends ReportModelVisitor {

        List<CaseArguments> argumentMatrix = Lists.newArrayList();

        List<ArgumentHolder> argumentsOfCurrentCase;

        List<List<Word>> allWords = Lists.newArrayList();

        List<Word> allWordsOfCurrentCase;

        ScenarioCaseModel currentCase;

        final ScenarioModel scenarioModel;

        boolean noDataTablePossible;

        public CollectPhase(ScenarioModel model) {
            this.scenarioModel = model;
        }

        @Override
        public void visit(ScenarioCaseModel scenarioCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void visit(StepModel stepModel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Set<ParameterMatch> getMatchingParameters(Word word) {
            Set<ParameterMatch> matchingParameters = Sets.newLinkedHashSet();
            for (int i = 0; i < currentCase.getExplicitArguments().size(); i++) {
                String argumentValue = currentCase.getExplicitArguments().get(i);
                if (Objects.equal(word.getValue(), argumentValue)) {
                    if (i < scenarioModel.getExplicitParameters().size()) {
                        ParameterMatch match = new ParameterMatch();
                        match.index = i;
                        match.parameter = scenarioModel.getExplicitParameters().get(i);
                        if (Objects.equal(word.getFormattedValue(), argumentValue)) {
                            matchingParameters.add(match);
                        }
                    }
                }
            }
            return matchingParameters;
        }
    }
}
