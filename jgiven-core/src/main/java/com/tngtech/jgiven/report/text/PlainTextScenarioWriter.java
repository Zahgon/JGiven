package com.tngtech.jgiven.report.text;

import java.io.PrintWriter;
import java.util.List;
import com.tngtech.jgiven.impl.params.DefaultCaseAsProvider;
import org.fusesource.jansi.Ansi.Attribute;
import org.fusesource.jansi.Ansi.Color;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.Iterables;
import com.tngtech.jgiven.impl.util.WordUtil;
import com.tngtech.jgiven.report.model.*;

public class PlainTextScenarioWriter extends PlainTextWriter {

    protected static final String INDENT = "   ";

    public static final String NESTED_HEADING = "  ";

    public static final String NESTED_INDENT = "  ";

    protected ScenarioModel currentScenarioModel;

    protected ScenarioCaseModel currentCaseModel;

    private int maxFillWordLength;

    private boolean firstStep;

    public PlainTextScenarioWriter(PrintWriter printWriter, boolean withColor) {
        super(printWriter, withColor);
    }

    @Override
    public void visit(ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visitEnd(ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printCaseLine(ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescriptionOrDefault(ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class MaxFillWordLengthGetter extends ReportModelVisitor {

        private int maxLength = 1;

        public int getLength(ScenarioCaseModel scenarioCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void visit(StepModel stepModel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public void visit(StepModel stepModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void printStep(StepModel stepModel, boolean showPassed) {
        List<Word> words = stepModel.getWords();
        if (stepModel.isSectionTitle()) {
            printSectionTitle(stepModel);
            return;
        }
        String introString = getIntroString(words, stepModel.getDepth());
        int restSize = words.size();
        boolean printDataTable = false;
        if (words.size() > 1) {
            Word lastWord = words.get(words.size() - 1);
            if (lastWord.isArg() && lastWord.getArgumentInfo().isDataTable()) {
                restSize = restSize - 1;
                printDataTable = true;
            }
        }
        int introWordIndex = words.get(0).isIntroWord() ? 1 : 0;
        String line = introString + joinWords(words.subList(introWordIndex, restSize));
        if (stepModel.isPending()) {
            line = gray(line + " (pending)");
        } else if (stepModel.isSkipped()) {
            line = gray(line + " (skipped)");
        } else if (stepModel.isFailed()) {
            line = boldRed(line + " (failed)");
        } else if (showPassed || stepModel.getDepth() > 0 && stepModel.isParentFailed()) {
            line = green(line + " (passed)");
        }
        if (!Strings.isNullOrEmpty(stepModel.getComment())) {
            line = line + gray(String.format(" [%s]", stepModel.getComment()));
        }
        writer.println(line);
        if (printDataTable) {
            writer.println();
            printDataTable(words.get(words.size() - 1));
        }
    }

    private void printSectionTitle(StepModel stepModel) {
        if (!firstStep) {
            writer.println();
        }
        writer.println(INDENT + bold(joinWords(stepModel.getWords())));
        writer.println();
    }

    private String getIntroString(List<Word> words, int depth) {
        String intro;
        if (depth > 0) {
            intro = INDENT + String.format("%" + maxFillWordLength + "s ", " ") + Strings.repeat(NESTED_INDENT, depth - 1) + NESTED_HEADING;
            if (words.get(0).isIntroWord()) {
                intro = intro + WordUtil.capitalize(words.get(0).getValue()) + " ";
            }
        } else {
            if (words.get(0).isIntroWord()) {
                intro = INDENT + String.format("%" + maxFillWordLength + "s ", WordUtil.capitalize(words.get(0).getValue()));
            } else {
                intro = INDENT + String.format("%" + maxFillWordLength + "s ", " ");
            }
        }
        return intro;
    }

    private void printDataTable(Word word) {
        PlainTextTableWriter plainTextTableWriter = new PlainTextTableWriter(writer, withColor);
        plainTextTableWriter.writeDataTable(word.getArgumentInfo().getDataTable(), INDENT + "  ");
        writer.println();
    }

    private String joinWords(List<Word> words) {
        return Joiner.on(" ").join(Iterables.transform(words, new Function<Word, String>() {

            @Override
            public String apply(Word input) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    protected String wordToString(Word word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isInt(Word word) {
        try {
            Integer.valueOf(word.getFormattedValue());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
