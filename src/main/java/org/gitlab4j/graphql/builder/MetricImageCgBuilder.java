package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a metric image upload
 */
public class MetricImageCgBuilder extends CgTypeBuilder<MetricImageCgBuilder> {

    public MetricImageCgBuilder() {
        super("MetricImage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MetricImageCgBuilder $_addAllFields() {
        $_field("fileName");
        $_field("filePath");
        $_field("id");
        $_field("iid");
        $_field("url");
        return this;
    }

    /**
     * File name of the metric image.
     */
    public MetricImageCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * File name of the metric image.
     */
    public MetricImageCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File path of the metric image.
     */
    public MetricImageCgBuilder filePath() {
        return $_field("filePath");
    }

    /**
     * File path of the metric image.
     */
    public MetricImageCgBuilder filePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the metric upload.
     */
    public MetricImageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metric upload.
     */
    public MetricImageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the metric upload.
     */
    public MetricImageCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the metric upload.
     */
    public MetricImageCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the metric source.
     */
    public MetricImageCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the metric source.
     */
    public MetricImageCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
