package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class JiraProjectEdgeCgBuilder extends CgTypeBuilder<JiraProjectEdgeCgBuilder> {

    public JiraProjectEdgeCgBuilder() {
        super("JiraProjectEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JiraProjectEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public JiraProjectEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public JiraProjectEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public JiraProjectEdgeCgBuilder node(Consumer<JiraProjectCgBuilder> selection) {
        return $_field("node", new JiraProjectCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public JiraProjectEdgeCgBuilder node(JiraProjectCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public JiraProjectEdgeCgBuilder node(Consumer<JiraProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new JiraProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public JiraProjectEdgeCgBuilder node(JiraProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
