package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Metadata for a candidate in the model registry
 */
public class MlCandidateMetadataCgBuilder extends CgTypeBuilder<MlCandidateMetadataCgBuilder> {

    public MlCandidateMetadataCgBuilder() {
        super("MlCandidateMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlCandidateMetadataCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("value");
        return this;
    }

    /**
     * ID of the metadata.
     */
    public MlCandidateMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadata.
     */
    public MlCandidateMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the metadata entry.
     */
    public MlCandidateMetadataCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the metadata entry.
     */
    public MlCandidateMetadataCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value set for the metadata entry.
     */
    public MlCandidateMetadataCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value set for the metadata entry.
     */
    public MlCandidateMetadataCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
