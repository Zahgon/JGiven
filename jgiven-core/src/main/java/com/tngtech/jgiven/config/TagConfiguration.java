package com.tngtech.jgiven.config;

import com.google.common.collect.Lists;
import com.tngtech.jgiven.annotation.TagDescriptionGenerator;
import com.tngtech.jgiven.annotation.TagHrefGenerator;
import com.tngtech.jgiven.impl.tag.DefaultTagDescriptionGenerator;
import com.tngtech.jgiven.impl.tag.DefaultTagHrefGenerator;
import java.lang.annotation.Annotation;
import java.util.List;

/**
 * Represents the configuration of a tag.
 *
 * @see com.tngtech.jgiven.annotation.IsTag for a documentation of the different values.
 */
public class TagConfiguration {

    private final String annotationType;

    private final String annotationFullType;

    private boolean ignoreValue;

    private boolean explodeArray = true;

    private boolean prependType;

    private String defaultValue = "";

    private String description = "";

    private String color = "";

    private String cssClass = "";

    private String style = "";

    private Class<? extends TagDescriptionGenerator> descriptionGenerator = DefaultTagDescriptionGenerator.class;

    private String name = "";

    private List<String> tags = Lists.newArrayList();

    private String href = "";

    private Class<? extends TagHrefGenerator> hrefGenerator = DefaultTagHrefGenerator.class;

    private boolean showInNavigation = true;

    public TagConfiguration(Class<? extends Annotation> tagAnnotation) {
        this.annotationType = tagAnnotation.getSimpleName();
        this.annotationFullType = tagAnnotation.getName();
    }

    public static Builder builder(Class<? extends Annotation> tagAnnotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        final TagConfiguration configuration;

        Builder(TagConfiguration configuration) {
            this.configuration = configuration;
        }

        public Builder ignoreValue(boolean b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder explodeArray(boolean b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder defaultValue(String s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder description(String s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder descriptionGenerator(Class<? extends TagDescriptionGenerator> descriptionGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder name(String s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder prependType(boolean b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder cssClass(String cssClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder color(String color) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder style(String style) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tags(List<String> tags) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder href(String s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder hrefGenerator(Class<? extends TagHrefGenerator> hrefGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder showInNavigation(boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TagConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#value
     */
    public String getDefaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#description
     */
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#descriptionGenerator
     */
    public Class<? extends TagDescriptionGenerator> getDescriptionGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#name
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#explodeArray
     */
    public boolean isExplodeArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#ignoreValue
     */
    public boolean isIgnoreValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#prependType
     */
    public boolean isPrependType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#color
     */
    public String getColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#style
     */
    public String getStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#cssClass
     */
    public String getCssClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAnnotationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAnnotationFullType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#href
     */
    public String getHref() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#hrefGenerator
     */
    public Class<? extends TagHrefGenerator> getHrefGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see com.tngtech.jgiven.annotation.IsTag#showInNavigation
     */
    public boolean showInNavigation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
