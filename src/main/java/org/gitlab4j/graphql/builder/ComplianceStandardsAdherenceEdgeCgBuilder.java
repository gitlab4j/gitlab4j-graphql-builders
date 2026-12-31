package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceStandardsAdherenceEdgeCgBuilder extends CgTypeBuilder<ComplianceStandardsAdherenceEdgeCgBuilder> {

    public ComplianceStandardsAdherenceEdgeCgBuilder() {
        super("ComplianceStandardsAdherenceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceStandardsAdherenceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceStandardsAdherenceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceStandardsAdherenceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceStandardsAdherenceEdgeCgBuilder node(Consumer<ComplianceStandardsAdherenceCgBuilder> selection) {
        return $_field("node", new ComplianceStandardsAdherenceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceStandardsAdherenceEdgeCgBuilder node(ComplianceStandardsAdherenceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceStandardsAdherenceEdgeCgBuilder node(Consumer<ComplianceStandardsAdherenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceStandardsAdherenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceStandardsAdherenceEdgeCgBuilder node(ComplianceStandardsAdherenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
