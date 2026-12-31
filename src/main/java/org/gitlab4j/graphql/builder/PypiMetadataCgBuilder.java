package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Pypi metadata
 */
public class PypiMetadataCgBuilder extends CgTypeBuilder<PypiMetadataCgBuilder> {

    public PypiMetadataCgBuilder() {
        super("PypiMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PypiMetadataCgBuilder $_addAllFields() {
        $_field("authorEmail");
        $_field("description");
        $_field("descriptionContentType");
        $_field("id");
        $_field("keywords");
        $_field("metadataVersion");
        $_field("requiredPython");
        $_field("summary");
        return this;
    }

    /**
     * Author email address(es) in RFC-822 format.
     */
    public PypiMetadataCgBuilder authorEmail() {
        return $_field("authorEmail");
    }

    /**
     * Author email address(es) in RFC-822 format.
     */
    public PypiMetadataCgBuilder authorEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Longer description that can run to several paragraphs.
     */
    public PypiMetadataCgBuilder description() {
        return $_field("description");
    }

    /**
     * Longer description that can run to several paragraphs.
     */
    public PypiMetadataCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Markup syntax used in the description field.
     */
    public PypiMetadataCgBuilder descriptionContentType() {
        return $_field("descriptionContentType");
    }

    /**
     * Markup syntax used in the description field.
     */
    public PypiMetadataCgBuilder descriptionContentType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionContentType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the metadatum.
     */
    public PypiMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadatum.
     */
    public PypiMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of keywords, separated by commas.
     */
    public PypiMetadataCgBuilder keywords() {
        return $_field("keywords");
    }

    /**
     * List of keywords, separated by commas.
     */
    public PypiMetadataCgBuilder keywords(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keywords", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata version.
     */
    public PypiMetadataCgBuilder metadataVersion() {
        return $_field("metadataVersion");
    }

    /**
     * Metadata version.
     */
    public PypiMetadataCgBuilder metadataVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadataVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Required Python version of the Pypi package.
     */
    public PypiMetadataCgBuilder requiredPython() {
        return $_field("requiredPython");
    }

    /**
     * Required Python version of the Pypi package.
     */
    public PypiMetadataCgBuilder requiredPython(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requiredPython", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * One-line summary of the description.
     */
    public PypiMetadataCgBuilder summary() {
        return $_field("summary");
    }

    /**
     * One-line summary of the description.
     */
    public PypiMetadataCgBuilder summary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summary", new CgFieldBuilder.WithoutArgs(), options);
    }
}
