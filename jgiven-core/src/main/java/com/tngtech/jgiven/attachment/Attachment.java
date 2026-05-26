package com.tngtech.jgiven.attachment;

import com.google.common.io.BaseEncoding;
import com.google.common.io.ByteStreams;
import com.google.common.io.CharStreams;
import com.google.common.io.Files;
import com.tngtech.jgiven.exception.JGivenWrongUsageException;
import com.tngtech.jgiven.impl.util.ResourceUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/**
 * Represents an attachment of a step.
 * Attachments must be representable as a String so that it can be stored as JSON.
 * For binary attachments this means that they have to be encoded with Base64.
 * In addition, attachments must have a media type so that reporters know
 * how to present an attachment.
 *
 * @since 0.7.0
 */
public class Attachment {

    /**
     * An optional title.
     * Can be {@code null}.
     */
    private String title;

    /**
     * An optional filename.
     * Can be {@code null}.
     */
    private String fileName;

    /**
     * The content of the attachment.
     * In case the media type is binary, this is a Base64 encoded string
     * Is never {@code null}
     */
    private final String content;

    /**
     * The media type of the attachment
     * Is never {@code null}
     */
    private final MediaType mediaType;

    /**
     * Whether this attachment should be directly shown showDirectly in the scenario.
     * Can be {@code null} to save bytes in JSON file
     */
    private Boolean showDirectly;

    /**
     * Convenience constructor, where title is set to {@code null}
     */
    protected Attachment(String content, MediaType mediaType) {
        this(content, mediaType, null);
    }

    /**
     * Creates a new instance of this Attachment
     * @param content the content of this attachment. In case of a binary attachment, this must be
     *                Base64 encoded. Must not be {@code null}
     * @param mediaType the mediaType. Must not be {@code null}
     * @param title an optional title, may be {@code null}
     */
    protected Attachment(String content, MediaType mediaType, String title) {
        if (mediaType == null) {
            throw new IllegalArgumentException("MediaType must not be null");
        }
        if (content == null) {
            throw new IllegalArgumentException("Content must not be null");
        }
        this.content = content;
        this.mediaType = mediaType;
        this.title = title;
    }

    /**
     * The content of the attachment represented as a string.
     * Binary attachments must be encoded in Base64 format.
     */
    public String getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The type of the attachment.
     * It depends on the reporter how this information is used.
     */
    public MediaType getMediaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An optional title of the attachment.
     * The title can be used by reporters, e.g. as a tooltip.
     * Can be {@code null}.
     */
    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An optional filename for the attachment.
     * Can be {@code null}.
     */
    public String getFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An optional filename for the attachment without the file type suffix.
     * The name can be used by reporters.
     *
     * @since 0.9.3
     */
    public Attachment withFileName(String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the title and returns {@code this}
     */
    public Attachment withTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Directly shows this attachment in the report.
     * By default, the attachment is not directly shown in the scenario,
     * but referenced by a link.
     * <p>
     * Note: This currently works only for images!
     * </p>
     * @throws com.tngtech.jgiven.exception.JGivenWrongUsageException if the attachment is not an image
     * @return {@code this}
     * @since 0.8.2
     */
    public Attachment showDirectly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an attachment from a given array of bytes.
     * The bytes will be Base64 encoded.
     * @throws java.lang.IllegalArgumentException if mediaType is not binary
     */
    public static Attachment fromBinaryBytes(byte[] bytes, MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an attachment from a binary input stream.
     * The content of the stream will be transformed into a Base64 encoded string
     * @throws IOException if an I/O error occurs
     * @throws java.lang.IllegalArgumentException if mediaType is not binary
     */
    public static Attachment fromBinaryInputStream(InputStream inputStream, MediaType mediaType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an attachment from the given binary file {@code file}.
     * The content of the file will be transformed into a Base64 encoded string.
     * @throws IOException if an I/O error occurs
     * @throws java.lang.IllegalArgumentException if mediaType is not binary
     */
    public static Attachment fromBinaryFile(File file, MediaType mediaType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a non-binary attachment from the given file.
     * @throws IOException if an I/O error occurs
     * @throws java.lang.IllegalArgumentException if mediaType is either binary or has no specified charset
     */
    public static Attachment fromTextFile(File file, MediaType mediaType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a non-binary attachment from the given file.
     * @throws IOException if an I/O error occurs
     * @throws java.lang.IllegalArgumentException if mediaType is either binary or has no specified charset
     */
    public static Attachment fromTextInputStream(InputStream inputStream, MediaType mediaType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Equivalent to {@link com.tngtech.jgiven.attachment.Attachment#Attachment(String, MediaType)}
     * @throws java.lang.IllegalArgumentException if mediaType is binary
     */
    public static Attachment fromText(String content, MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a text attachment with the given content with media type text/plain.
     *
     * @param content the content of the attachment
     */
    public static Attachment plainText(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a text attachment with the given content with media type text/xml.
     *
     * @param content the content of the attachment
     */
    public static Attachment xml(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a text attachment with the given content with media type application/json.
     *
     * @param content the content of the attachment
     */
    public static Attachment json(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Equivalent to {@link com.tngtech.jgiven.attachment.Attachment#Attachment(String, MediaType)}
     * @throws java.lang.IllegalArgumentException if mediaType is not binary
     */
    public static Attachment fromBase64(String base64encodedContent, MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Whether this attachment is shown showDirectly or not
     * @see com.tngtech.jgiven.attachment.Attachment#showDirectly
     * @since 0.8.2
     */
    public boolean getShowDirectly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
