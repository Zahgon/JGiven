package com.tngtech.jgiven.attachment;

import static com.tngtech.jgiven.attachment.MediaType.Type.*;
import java.nio.charset.Charset;
import com.tngtech.jgiven.impl.util.ApiUtil;

/**
 * Represents a (simplified) <a href="http://www.iana.org/assignments/media-types/media-types.xhtml">Media Type</a>.
 *
 * @since 0.7.0
 */
public class MediaType {

    private static final Charset UTF_8 = Charset.forName("utf8");

    /**
     * Represents the type of a Media Type
     */
    public static enum Type {

        APPLICATION("application"), AUDIO("audio"), IMAGE("image"), TEXT("text"), VIDEO("video");

        private final String value;

        Type(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Get the type from a given string
         */
        public static Type fromString(String string) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * image/gif
     */
    public static final MediaType GIF = image("gif");

    /**
     * image/png
     */
    public static final MediaType PNG = image("png");

    /**
     * image/jpeg
     */
    public static final MediaType JPEG = image("jpeg");

    /**
     * image/svg+xml
     */
    public static final MediaType SVG_UTF_8 = imageUtf8("svg+xml; charset=utf-8");

    /**
     * text/plain
     */
    public static final MediaType PLAIN_TEXT_UTF_8 = textUtf8("plain");

    /**
     * application/json
     */
    public static final MediaType JSON_UTF_8 = applicationUtf8("json");

    /**
     * application/xml
     */
    public static final MediaType APPLICATION_XML_UTF_8 = applicationUtf8("xml");

    /**
     * text/xml
     */
    public static final MediaType XML_UTF_8 = textUtf8("xml");

    private final Type type;

    private final String subType;

    private final boolean binary;

    /**
     * An optional charset, can be {@code null}
     */
    private final Charset charset;

    /**
     * Creates a new MediaType
     * @param type the type
     * @param subType the subtype
     * @param binary whether or not content of this media type is binary. If {@code true}, the
     *                 content will be encoded as Base64 when stored in the JSON model.
     * @throws com.tngtech.jgiven.exception.JGivenWrongUsageException if any of the parameters is {@code null}
     */
    private MediaType(Type type, String subType, boolean binary) {
        this.type = ApiUtil.notNull(type, "type must not be null");
        this.subType = ApiUtil.notNull(subType, "subType must not be null");
        this.binary = binary;
        this.charset = null;
    }

    private MediaType(Type type, String subType, Charset charset) {
        this.type = ApiUtil.notNull(type, "type must not be null");
        this.subType = ApiUtil.notNull(subType, "subType must not be null");
        this.charset = ApiUtil.notNull(charset, "charset must not be null");
        this.binary = false;
    }

    /**
     * The type of the Media Type.
     */
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The subtype of the Media Type.
     */
    public String getSubType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Whether this media type is binary or not.
     */
    public boolean isBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isImage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the charset of this media type if one is specified
     * @throws java.lang.IllegalArgumentException if no charset is specified
     */
    public Charset getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a binary media type with the given type and subtype
     * @throws com.tngtech.jgiven.exception.JGivenWrongUsageException if any of the given arguments is {@code null}
     */
    public static MediaType binary(MediaType.Type type, String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a non-binary media type with the given type, subtype, and charSet
     * @throws com.tngtech.jgiven.exception.JGivenWrongUsageException if any of the given arguments is {@code null}
     */
    public static MediaType nonBinary(MediaType.Type type, String subType, Charset charSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a non-binary media type with the given type, subtype, and UTF-8 encoding
     * @throws com.tngtech.jgiven.exception.JGivenWrongUsageException if any of the given arguments is {@code null}
     */
    public static MediaType nonBinaryUtf8(MediaType.Type type, String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a binary image media type with the given subtype.
     */
    public static MediaType image(String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a textual image media type with the given subtype and UTF-8 encoding
     */
    public static MediaType imageUtf8(String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a binary application media type with the given subtype.
     */
    public static MediaType application(String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a textual application media type with the given subtype and UTF-8 encoding
     */
    public static MediaType applicationUtf8(String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a binary video media type with the given subtype.
     */
    public static MediaType video(String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a binary audio media type with the given subtype.
     */
    public static MediaType audio(String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a non-binary text media type with the given subtype and a specified encoding
     */
    public static MediaType text(String subType, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a non-binary text media type with the given subtype.
     */
    public static MediaType textUtf8(String subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
