package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceFrameworkEdgeCgBuilder extends CgTypeBuilder<ComplianceFrameworkEdgeCgBuilder> {

    public ComplianceFrameworkEdgeCgBuilder() {
        super("ComplianceFrameworkEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworkEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworkEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkEdgeCgBuilder node(Consumer<ComplianceFrameworkCgBuilder> selection) {
        return $_field("node", new ComplianceFrameworkCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkEdgeCgBuilder node(ComplianceFrameworkCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkEdgeCgBuilder node(Consumer<ComplianceFrameworkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceFrameworkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkEdgeCgBuilder node(ComplianceFrameworkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
