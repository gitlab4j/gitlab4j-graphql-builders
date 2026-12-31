package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class UsersQueuedForRolePromotionEdgeCgBuilder extends CgTypeBuilder<UsersQueuedForRolePromotionEdgeCgBuilder> {

    public UsersQueuedForRolePromotionEdgeCgBuilder() {
        super("UsersQueuedForRolePromotionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UsersQueuedForRolePromotionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public UsersQueuedForRolePromotionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public UsersQueuedForRolePromotionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UsersQueuedForRolePromotionEdgeCgBuilder node(Consumer<UsersQueuedForRolePromotionCgBuilder> selection) {
        return $_field("node", new UsersQueuedForRolePromotionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UsersQueuedForRolePromotionEdgeCgBuilder node(UsersQueuedForRolePromotionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UsersQueuedForRolePromotionEdgeCgBuilder node(Consumer<UsersQueuedForRolePromotionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new UsersQueuedForRolePromotionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UsersQueuedForRolePromotionEdgeCgBuilder node(UsersQueuedForRolePromotionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
