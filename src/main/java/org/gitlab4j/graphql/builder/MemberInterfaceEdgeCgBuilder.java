package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MemberInterfaceEdgeCgBuilder extends CgTypeBuilder<MemberInterfaceEdgeCgBuilder> {

    public MemberInterfaceEdgeCgBuilder() {
        super("MemberInterfaceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MemberInterfaceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MemberInterfaceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MemberInterfaceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberInterfaceEdgeCgBuilder node(Consumer<MemberInterfaceCgBuilder> selection) {
        return $_field("node", new MemberInterfaceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberInterfaceEdgeCgBuilder node(MemberInterfaceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberInterfaceEdgeCgBuilder node(Consumer<MemberInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MemberInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberInterfaceEdgeCgBuilder node(MemberInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
