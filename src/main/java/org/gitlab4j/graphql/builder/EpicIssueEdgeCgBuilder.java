package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class EpicIssueEdgeCgBuilder extends CgTypeBuilder<EpicIssueEdgeCgBuilder> {

    public EpicIssueEdgeCgBuilder() {
        super("EpicIssueEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicIssueEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public EpicIssueEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public EpicIssueEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EpicIssueEdgeCgBuilder node(Consumer<EpicIssueCgBuilder> selection) {
        return $_field("node", new EpicIssueCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EpicIssueEdgeCgBuilder node(EpicIssueCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EpicIssueEdgeCgBuilder node(Consumer<EpicIssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new EpicIssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EpicIssueEdgeCgBuilder node(EpicIssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
