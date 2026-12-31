package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Evidence for a release
 */
public class ReleaseEvidenceCgBuilder extends CgTypeBuilder<ReleaseEvidenceCgBuilder> {

    public ReleaseEvidenceCgBuilder() {
        super("ReleaseEvidence");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseEvidenceCgBuilder $_addAllFields() {
        $_field("collectedAt");
        $_field("filepath");
        $_field("id");
        $_field("sha");
        return this;
    }

    /**
     * Timestamp when the evidence was collected.
     */
    public ReleaseEvidenceCgBuilder collectedAt() {
        return $_field("collectedAt");
    }

    /**
     * Timestamp when the evidence was collected.
     */
    public ReleaseEvidenceCgBuilder collectedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("collectedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL from where the evidence can be downloaded.
     */
    public ReleaseEvidenceCgBuilder filepath() {
        return $_field("filepath");
    }

    /**
     * URL from where the evidence can be downloaded.
     */
    public ReleaseEvidenceCgBuilder filepath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filepath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the evidence.
     */
    public ReleaseEvidenceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the evidence.
     */
    public ReleaseEvidenceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA1 ID of the evidence hash.
     */
    public ReleaseEvidenceCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA1 ID of the evidence hash.
     */
    public ReleaseEvidenceCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }
}
