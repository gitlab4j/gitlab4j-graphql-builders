package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiVectorizableFileUploadRegistryEdgeCgBuilder extends CgTypeBuilder<AiVectorizableFileUploadRegistryEdgeCgBuilder> {

    public AiVectorizableFileUploadRegistryEdgeCgBuilder() {
        super("AiVectorizableFileUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiVectorizableFileUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiVectorizableFileUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiVectorizableFileUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiVectorizableFileUploadRegistryEdgeCgBuilder node(Consumer<AiVectorizableFileUploadRegistryCgBuilder> selection) {
        return $_field("node", new AiVectorizableFileUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiVectorizableFileUploadRegistryEdgeCgBuilder node(AiVectorizableFileUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiVectorizableFileUploadRegistryEdgeCgBuilder node(Consumer<AiVectorizableFileUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiVectorizableFileUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiVectorizableFileUploadRegistryEdgeCgBuilder node(AiVectorizableFileUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
