package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PendingMemberInterfaceEdgeCgBuilder extends CgTypeBuilder<PendingMemberInterfaceEdgeCgBuilder> {

    public PendingMemberInterfaceEdgeCgBuilder() {
        super("PendingMemberInterfaceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PendingMemberInterfaceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PendingMemberInterfaceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PendingMemberInterfaceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PendingMemberInterfaceEdgeCgBuilder node(Consumer<PendingMemberInterfaceCgBuilder> selection) {
        return $_field("node", new PendingMemberInterfaceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PendingMemberInterfaceEdgeCgBuilder node(PendingMemberInterfaceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PendingMemberInterfaceEdgeCgBuilder node(Consumer<PendingMemberInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PendingMemberInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PendingMemberInterfaceEdgeCgBuilder node(PendingMemberInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
