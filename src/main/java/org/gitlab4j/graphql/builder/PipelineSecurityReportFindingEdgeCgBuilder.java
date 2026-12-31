package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineSecurityReportFindingEdgeCgBuilder extends CgTypeBuilder<PipelineSecurityReportFindingEdgeCgBuilder> {

    public PipelineSecurityReportFindingEdgeCgBuilder() {
        super("PipelineSecurityReportFindingEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineSecurityReportFindingEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineSecurityReportFindingEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineSecurityReportFindingEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineSecurityReportFindingEdgeCgBuilder node(Consumer<PipelineSecurityReportFindingCgBuilder> selection) {
        return $_field("node", new PipelineSecurityReportFindingCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineSecurityReportFindingEdgeCgBuilder node(PipelineSecurityReportFindingCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineSecurityReportFindingEdgeCgBuilder node(Consumer<PipelineSecurityReportFindingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineSecurityReportFindingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineSecurityReportFindingEdgeCgBuilder node(PipelineSecurityReportFindingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
