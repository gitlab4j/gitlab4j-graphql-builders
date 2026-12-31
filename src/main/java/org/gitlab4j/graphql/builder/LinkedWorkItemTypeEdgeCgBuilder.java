package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class LinkedWorkItemTypeEdgeCgBuilder extends CgTypeBuilder<LinkedWorkItemTypeEdgeCgBuilder> {

    public LinkedWorkItemTypeEdgeCgBuilder() {
        super("LinkedWorkItemTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LinkedWorkItemTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public LinkedWorkItemTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public LinkedWorkItemTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public LinkedWorkItemTypeEdgeCgBuilder node(Consumer<LinkedWorkItemTypeCgBuilder> selection) {
        return $_field("node", new LinkedWorkItemTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public LinkedWorkItemTypeEdgeCgBuilder node(LinkedWorkItemTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public LinkedWorkItemTypeEdgeCgBuilder node(Consumer<LinkedWorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new LinkedWorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public LinkedWorkItemTypeEdgeCgBuilder node(LinkedWorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
