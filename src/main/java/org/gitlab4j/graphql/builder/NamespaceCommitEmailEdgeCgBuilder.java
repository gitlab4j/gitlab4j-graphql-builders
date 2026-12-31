package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class NamespaceCommitEmailEdgeCgBuilder extends CgTypeBuilder<NamespaceCommitEmailEdgeCgBuilder> {

    public NamespaceCommitEmailEdgeCgBuilder() {
        super("NamespaceCommitEmailEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceCommitEmailEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public NamespaceCommitEmailEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public NamespaceCommitEmailEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public NamespaceCommitEmailEdgeCgBuilder node(Consumer<NamespaceCommitEmailCgBuilder> selection) {
        return $_field("node", new NamespaceCommitEmailCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public NamespaceCommitEmailEdgeCgBuilder node(NamespaceCommitEmailCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public NamespaceCommitEmailEdgeCgBuilder node(Consumer<NamespaceCommitEmailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new NamespaceCommitEmailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public NamespaceCommitEmailEdgeCgBuilder node(NamespaceCommitEmailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
