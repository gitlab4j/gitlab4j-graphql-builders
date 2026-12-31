package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MemberApprovalEdgeCgBuilder extends CgTypeBuilder<MemberApprovalEdgeCgBuilder> {

    public MemberApprovalEdgeCgBuilder() {
        super("MemberApprovalEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MemberApprovalEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MemberApprovalEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MemberApprovalEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberApprovalEdgeCgBuilder node(Consumer<MemberApprovalCgBuilder> selection) {
        return $_field("node", new MemberApprovalCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberApprovalEdgeCgBuilder node(MemberApprovalCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberApprovalEdgeCgBuilder node(Consumer<MemberApprovalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MemberApprovalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MemberApprovalEdgeCgBuilder node(MemberApprovalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
