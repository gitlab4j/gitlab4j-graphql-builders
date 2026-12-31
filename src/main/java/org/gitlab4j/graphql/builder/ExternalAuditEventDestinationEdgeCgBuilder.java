package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ExternalAuditEventDestinationEdgeCgBuilder extends CgTypeBuilder<ExternalAuditEventDestinationEdgeCgBuilder> {

    public ExternalAuditEventDestinationEdgeCgBuilder() {
        super("ExternalAuditEventDestinationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ExternalAuditEventDestinationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ExternalAuditEventDestinationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ExternalAuditEventDestinationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ExternalAuditEventDestinationEdgeCgBuilder node(Consumer<ExternalAuditEventDestinationCgBuilder> selection) {
        return $_field("node", new ExternalAuditEventDestinationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ExternalAuditEventDestinationEdgeCgBuilder node(ExternalAuditEventDestinationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ExternalAuditEventDestinationEdgeCgBuilder node(Consumer<ExternalAuditEventDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ExternalAuditEventDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ExternalAuditEventDestinationEdgeCgBuilder node(ExternalAuditEventDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
