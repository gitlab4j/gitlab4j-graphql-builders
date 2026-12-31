package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Which group, user, or role is allowed to approve deployments to the environment.
 */
public class ProtectedEnvironmentApprovalRuleCgBuilder extends CgTypeBuilder<ProtectedEnvironmentApprovalRuleCgBuilder> {

    public ProtectedEnvironmentApprovalRuleCgBuilder() {
        super("ProtectedEnvironmentApprovalRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder $_addAllFields() {
        $_field("requiredApprovals");
        return this;
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder accessLevel(AccessLevelCgBuilder selection) {
        return $_field("accessLevel", selection);
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder accessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of required approvals.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder requiredApprovals() {
        return $_field("requiredApprovals");
    }

    /**
     * Number of required approvals.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder requiredApprovals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requiredApprovals", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
