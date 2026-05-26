package com.tngtech.jgiven.report.model;

public class AttachmentModel {

    private String title;

    private String value;

    private String fileName;

    private String mediaType;

    private boolean binary;

    /**
     * Shows the attachment showDirectly in the scenario
     * Can be {@code null} to save bytes in the JSON file
     * @since 0.8.2
     */
    private Boolean showDirectly;

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMediaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMediaType(String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFileName(String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsBinary(boolean isBinary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShowDirectly(boolean showDirectly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isShowDirectly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
