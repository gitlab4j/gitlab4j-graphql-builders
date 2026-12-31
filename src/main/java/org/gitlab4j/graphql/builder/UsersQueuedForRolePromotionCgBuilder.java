package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Pending Member Approval Queued for Role Promotion
 */
public class UsersQueuedForRolePromotionCgBuilder extends CgTypeBuilder<UsersQueuedForRolePromotionCgBuilder> {

    public UsersQueuedForRolePromotionCgBuilder() {
        super("UsersQueuedForRolePromotion");
    }

    /**
     * Highest New GitLab::Access level requested for the member.
     */
    public UsersQueuedForRolePromotionCgBuilder newAccessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("newAccessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * Highest New GitLab::Access level requested for the member.
     */
    public UsersQueuedForRolePromotionCgBuilder newAccessLevel(AccessLevelCgBuilder selection) {
        return $_field("newAccessLevel", selection);
    }

    /**
     * Highest New GitLab::Access level requested for the member.
     */
    public UsersQueuedForRolePromotionCgBuilder newAccessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newAccessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Highest New GitLab::Access level requested for the member.
     */
    public UsersQueuedForRolePromotionCgBuilder newAccessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member approval object.
     */
    public UsersQueuedForRolePromotionCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that is associated with the member approval object.
     */
    public UsersQueuedForRolePromotionCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that is associated with the member approval object.
     */
    public UsersQueuedForRolePromotionCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member approval object.
     */
    public UsersQueuedForRolePromotionCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
