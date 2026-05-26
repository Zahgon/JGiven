package com.tngtech.jgiven.report.model;

import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.tngtech.jgiven.attachment.Attachment;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StepModel {

    /**
     * The original name of this step as it appeared in the Java code.
     */
    private String name;

    /**
     * All words of this step including the introduction word.
     */
    private List<Word> words = Lists.newArrayList();

    /**
     * An optional list of nested steps
     * Can be {@code null}
     */
    private List<StepModel> nestedSteps;

    /**
     * The execution status of this step.
     */
    private StepStatus status = StepStatus.PASSED;

    /**
     * The total execution time of the step in nano seconds.
     */
    private long durationInNanos;

    /**
     * An optional extended description of this step.
     * Can be {@code null}
     */
    private String extendedDescription;

    /**
     * Attachments of the step.
     * Is {@code null} if there are no attachments
     */
    private List<AttachmentModel> attachments;

    /**
     * Whether this step is a section title.
     * Section titles look differently in the generated report.
     * Can be {@code null} which is equivalent to {@code false}
     *
     * @since 0.10.2
     */
    private Boolean isSectionTitle;

    /**
     * An optional comment for this step.
     * Can be {@code null}.
     *
     * @since 0.12.0
     */
    private String comment;

    /**
     * The depth of the step.
     */
    private int depth;

    /**
     * Indicates if the parent step has failed.
     */
    private boolean parentFailed;

    public StepModel() {
    }

    public StepModel(String name, List<Word> words) {
        this.setName(name);
        this.setWords(Lists.newArrayList(words));
    }

    public void accept(ReportModelVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCompleteSentence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StepModel addWords(Word... words) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPending() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSkipped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StepStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatus(StepStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDurationInNanos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDurationInNanos(long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Word getWord(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExtendedDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasExtendedDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExtendedDescription(String extendedDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setComment(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Word> getWords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Word getLastWord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAttachment(Attachment attachment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AttachmentModel> getAttachments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNestedStep(StepModel stepModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<StepModel> getNestedSteps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNestedSteps(List<StepModel> nestedSteps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean isSectionTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsSectionTitle(boolean isSectionTitle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWords(List<Word> words) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIntroWord(Word introWord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasInlineAttachment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAttachment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDepth(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isParentFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentFailed(boolean parentFailed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
