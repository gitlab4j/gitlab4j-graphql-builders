package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SecurityAttributeEdgeCgBuilder extends CgTypeBuilder<SecurityAttributeEdgeCgBuilder> {

    public SecurityAttributeEdgeCgBuilder() {
        super("SecurityAttributeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityAttributeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SecurityAttributeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SecurityAttributeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityAttributeEdgeCgBuilder node(Consumer<SecurityAttributeCgBuilder> selection) {
        return $_field("node", new SecurityAttributeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityAttributeEdgeCgBuilder node(SecurityAttributeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityAttributeEdgeCgBuilder node(Consumer<SecurityAttributeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SecurityAttributeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityAttributeEdgeCgBuilder node(SecurityAttributeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
