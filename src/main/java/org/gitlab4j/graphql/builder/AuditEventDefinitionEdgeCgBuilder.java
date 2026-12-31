package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AuditEventDefinitionEdgeCgBuilder extends CgTypeBuilder<AuditEventDefinitionEdgeCgBuilder> {

    public AuditEventDefinitionEdgeCgBuilder() {
        super("AuditEventDefinitionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventDefinitionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AuditEventDefinitionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AuditEventDefinitionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventDefinitionEdgeCgBuilder node(Consumer<AuditEventDefinitionCgBuilder> selection) {
        return $_field("node", new AuditEventDefinitionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventDefinitionEdgeCgBuilder node(AuditEventDefinitionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventDefinitionEdgeCgBuilder node(Consumer<AuditEventDefinitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AuditEventDefinitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventDefinitionEdgeCgBuilder node(AuditEventDefinitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
