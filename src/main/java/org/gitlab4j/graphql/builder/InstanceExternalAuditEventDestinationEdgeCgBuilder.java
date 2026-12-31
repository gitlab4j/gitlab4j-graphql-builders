package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class InstanceExternalAuditEventDestinationEdgeCgBuilder extends CgTypeBuilder<InstanceExternalAuditEventDestinationEdgeCgBuilder> {

    public InstanceExternalAuditEventDestinationEdgeCgBuilder() {
        super("InstanceExternalAuditEventDestinationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceExternalAuditEventDestinationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public InstanceExternalAuditEventDestinationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public InstanceExternalAuditEventDestinationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceExternalAuditEventDestinationEdgeCgBuilder node(Consumer<InstanceExternalAuditEventDestinationCgBuilder> selection) {
        return $_field("node", new InstanceExternalAuditEventDestinationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceExternalAuditEventDestinationEdgeCgBuilder node(InstanceExternalAuditEventDestinationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceExternalAuditEventDestinationEdgeCgBuilder node(Consumer<InstanceExternalAuditEventDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new InstanceExternalAuditEventDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceExternalAuditEventDestinationEdgeCgBuilder node(InstanceExternalAuditEventDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
