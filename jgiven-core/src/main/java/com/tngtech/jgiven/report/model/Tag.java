package com.tngtech.jgiven.report.model;

import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;

/**
 * A tag represents a Java annotation of a scenario-test.
 */
public class Tag {

    /**
     * The full type of the annotation of the tag
     */
    private final String fullType;

    /**
     * The simple type of the annotation of the tag
     */
    private String type;

    /**
     * An optional name of the tag. If not set, the type is the name
     */
    private String name;

    /**
     * An optional value
     * Guaranteed to be either of type {@code String} or of type {@code List<String>}
     */
    private Object value;

    /**
     * An optional description.
     */
    private String description;

    /**
     * Whether the type should be prepended in the report.
     * <p>
     * Is either {@code true} or {@code null}
     */
    private Boolean prependType;

    /**
     * An optional color that is used in reports
     */
    private String color;

    /**
     * An optional cssClass used in the HTML report.
     * Can be {@code null}.
     */
    private String cssClass;

    /**
     * An optional style used in the HTML report.
     * Can be {@code null}.
     */
    private String style;

    /**
     * An optional (maybe null) list of tags that this tag is tagged with.
     * The tags are normalized as follows: <name>[-value].
     */
    private List<String> tags;

    /**
     * An optional href used in the HTML report.
     * Can be {@code null}.
     */
    private String href;

    /**
     * Whether the tag should appear in the navigation part of the report
     * <p>
     * Is either {@code true} or {@code null}
     */
    private Boolean hideInNav;

    public Tag(String fullType) {
        this.fullType = fullType;
    }

    public Tag(String fullType, Object value) {
        this(fullType);
        this.value = value;
    }

    public Tag(String fullType, String name, Object value) {
        this(fullType, value);
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrependType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColor(String color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCssClass(String cssClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCssClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCssClassOrDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStyle(String style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHref() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHref(String href) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public List<String> getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(List<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tag setPrependType(boolean prependType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShowInNavigation(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValueString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toIdString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a string representation where all non-alphanumeric characters are replaced with an underline (_).
     * In addition, the result is cut-off at a length of 255 characters.
     *
     * @return a string representation without special characters
     */
    public String toEscapedString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String escape(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getShownInNavigation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTags(List<String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tag copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
