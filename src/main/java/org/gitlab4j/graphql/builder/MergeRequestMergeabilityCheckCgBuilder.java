package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Mergeability check of the merge request.
 */
public class MergeRequestMergeabilityCheckCgBuilder extends CgTypeBuilder<MergeRequestMergeabilityCheckCgBuilder> {

    public MergeRequestMergeabilityCheckCgBuilder() {
        super("MergeRequestMergeabilityCheck");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestMergeabilityCheckCgBuilder $_addAllFields() {
        $_field("identifier");
        $_field("status");
        return this;
    }

    /**
     * Identifier of the mergeability check.
     */
    public MergeRequestMergeabilityCheckCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Identifier of the mergeability check.
     */
    public MergeRequestMergeabilityCheckCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the mergeability check.
     */
    public MergeRequestMergeabilityCheckCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the mergeability check.
     */
    public MergeRequestMergeabilityCheckCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
