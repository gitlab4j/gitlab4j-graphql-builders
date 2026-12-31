package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SeverityOverrideEdgeCgBuilder extends CgTypeBuilder<SeverityOverrideEdgeCgBuilder> {

    public SeverityOverrideEdgeCgBuilder() {
        super("SeverityOverrideEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SeverityOverrideEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SeverityOverrideEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SeverityOverrideEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SeverityOverrideEdgeCgBuilder node(Consumer<SeverityOverrideCgBuilder> selection) {
        return $_field("node", new SeverityOverrideCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SeverityOverrideEdgeCgBuilder node(SeverityOverrideCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SeverityOverrideEdgeCgBuilder node(Consumer<SeverityOverrideCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SeverityOverrideCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SeverityOverrideEdgeCgBuilder node(SeverityOverrideCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
