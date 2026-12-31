package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AmazonS3ConfigurationTypeEdgeCgBuilder extends CgTypeBuilder<AmazonS3ConfigurationTypeEdgeCgBuilder> {

    public AmazonS3ConfigurationTypeEdgeCgBuilder() {
        super("AmazonS3ConfigurationTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AmazonS3ConfigurationTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AmazonS3ConfigurationTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AmazonS3ConfigurationTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AmazonS3ConfigurationTypeEdgeCgBuilder node(Consumer<AmazonS3ConfigurationTypeCgBuilder> selection) {
        return $_field("node", new AmazonS3ConfigurationTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AmazonS3ConfigurationTypeEdgeCgBuilder node(AmazonS3ConfigurationTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AmazonS3ConfigurationTypeEdgeCgBuilder node(Consumer<AmazonS3ConfigurationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AmazonS3ConfigurationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AmazonS3ConfigurationTypeEdgeCgBuilder node(AmazonS3ConfigurationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
