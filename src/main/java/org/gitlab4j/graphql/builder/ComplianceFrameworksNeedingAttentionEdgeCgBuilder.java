package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceFrameworksNeedingAttentionEdgeCgBuilder extends CgTypeBuilder<ComplianceFrameworksNeedingAttentionEdgeCgBuilder> {

    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder() {
        super("ComplianceFrameworksNeedingAttentionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder node(Consumer<ComplianceFrameworksNeedingAttentionCgBuilder> selection) {
        return $_field("node", new ComplianceFrameworksNeedingAttentionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder node(ComplianceFrameworksNeedingAttentionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder node(Consumer<ComplianceFrameworksNeedingAttentionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceFrameworksNeedingAttentionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworksNeedingAttentionEdgeCgBuilder node(ComplianceFrameworksNeedingAttentionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
