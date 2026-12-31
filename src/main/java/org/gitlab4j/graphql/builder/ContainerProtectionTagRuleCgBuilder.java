package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A container repository tag protection rule designed to prevent users with a certain access level or lower from altering the container registry.
 */
public class ContainerProtectionTagRuleCgBuilder extends CgTypeBuilder<ContainerProtectionTagRuleCgBuilder> {

    public ContainerProtectionTagRuleCgBuilder() {
        super("ContainerProtectionTagRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerProtectionTagRuleCgBuilder $_addAllFields() {
        $_field("id");
        $_field("immutable");
        $_field("minimumAccessLevelForDelete");
        $_field("minimumAccessLevelForPush");
        $_field("tagNamePattern");
        return this;
    }

    /**
     * ID of the container repository tag protection rule.
     */
    public ContainerProtectionTagRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the container repository tag protection rule.
     */
    public ContainerProtectionTagRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Returns true when tag rule is for tag immutability. Otherwise, false.
     */
    public ContainerProtectionTagRuleCgBuilder immutable() {
        return $_field("immutable");
    }

    /**
     * Returns true when tag rule is for tag immutability. Otherwise, false.
     */
    public ContainerProtectionTagRuleCgBuilder immutable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("immutable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to delete container image tags from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can delete tags.
     */
    public ContainerProtectionTagRuleCgBuilder minimumAccessLevelForDelete() {
        return $_field("minimumAccessLevelForDelete");
    }

    /**
     * Minimum GitLab access level required to delete container image tags from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can delete tags.
     */
    public ContainerProtectionTagRuleCgBuilder minimumAccessLevelForDelete(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForDelete", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to push container image tags to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can push tags.
     */
    public ContainerProtectionTagRuleCgBuilder minimumAccessLevelForPush() {
        return $_field("minimumAccessLevelForPush");
    }

    /**
     * Minimum GitLab access level required to push container image tags to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can push tags.
     */
    public ContainerProtectionTagRuleCgBuilder minimumAccessLevelForPush(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForPush", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The pattern that matches container image tags to protect. For example, `v1.*`. Wildcard character `*` allowed.
     */
    public ContainerProtectionTagRuleCgBuilder tagNamePattern() {
        return $_field("tagNamePattern");
    }

    /**
     * The pattern that matches container image tags to protect. For example, `v1.*`. Wildcard character `*` allowed.
     */
    public ContainerProtectionTagRuleCgBuilder tagNamePattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagNamePattern", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerProtectionTagRuleCgBuilder userPermissions(Consumer<ContainerRegistryProtectionTagRulePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ContainerRegistryProtectionTagRulePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerProtectionTagRuleCgBuilder userPermissions(ContainerRegistryProtectionTagRulePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerProtectionTagRuleCgBuilder userPermissions(Consumer<ContainerRegistryProtectionTagRulePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ContainerRegistryProtectionTagRulePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerProtectionTagRuleCgBuilder userPermissions(ContainerRegistryProtectionTagRulePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
