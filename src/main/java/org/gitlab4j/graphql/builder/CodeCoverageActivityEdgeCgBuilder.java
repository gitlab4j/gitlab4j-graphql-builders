package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CodeCoverageActivityEdgeCgBuilder extends CgTypeBuilder<CodeCoverageActivityEdgeCgBuilder> {

    public CodeCoverageActivityEdgeCgBuilder() {
        super("CodeCoverageActivityEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodeCoverageActivityEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CodeCoverageActivityEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CodeCoverageActivityEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeCoverageActivityEdgeCgBuilder node(Consumer<CodeCoverageActivityCgBuilder> selection) {
        return $_field("node", new CodeCoverageActivityCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeCoverageActivityEdgeCgBuilder node(CodeCoverageActivityCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeCoverageActivityEdgeCgBuilder node(Consumer<CodeCoverageActivityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CodeCoverageActivityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeCoverageActivityEdgeCgBuilder node(CodeCoverageActivityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
