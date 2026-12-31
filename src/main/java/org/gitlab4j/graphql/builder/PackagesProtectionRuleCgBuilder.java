package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A packages protection rule designed to protect packages from being pushed by users with a certain access level.
 */
public class PackagesProtectionRuleCgBuilder extends CgTypeBuilder<PackagesProtectionRuleCgBuilder> {

    public PackagesProtectionRuleCgBuilder() {
        super("PackagesProtectionRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesProtectionRuleCgBuilder $_addAllFields() {
        $_field("id");
        $_field("minimumAccessLevelForPush");
        $_field("packageNamePattern");
        $_field("packageType");
        return this;
    }

    /**
     * Global ID of the package protection rule.
     */
    public PackagesProtectionRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the package protection rule.
     */
    public PackagesProtectionRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access required to delete packages from the package registry. Valid values include `OWNER` or `ADMIN`. If the value is `nil`, the default minimum access level is `MAINTAINER`. Available only when feature flag `packages_protected_packages_delete` is enabled. Introduced in GitLab 17.10: Status: Experiment.
     */
    public PackagesProtectionRuleCgBuilder minimumAccessLevelForDelete() {
        return $_field("minimumAccessLevelForDelete");
    }

    /**
     * Minimum GitLab access required to delete packages from the package registry. Valid values include `OWNER` or `ADMIN`. If the value is `nil`, the default minimum access level is `MAINTAINER`. Available only when feature flag `packages_protected_packages_delete` is enabled. Introduced in GitLab 17.10: Status: Experiment.
     */
    public PackagesProtectionRuleCgBuilder minimumAccessLevelForDelete(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForDelete", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access required to push packages to the package registry. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, the default minimum access level is `DEVELOPER`.
     */
    public PackagesProtectionRuleCgBuilder minimumAccessLevelForPush() {
        return $_field("minimumAccessLevelForPush");
    }

    /**
     * Minimum GitLab access required to push packages to the package registry. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, the default minimum access level is `DEVELOPER`.
     */
    public PackagesProtectionRuleCgBuilder minimumAccessLevelForPush(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForPush", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package name protected by the protection rule. For example, `@my-scope/my-package-*`. Wildcard character `*` allowed.
     */
    public PackagesProtectionRuleCgBuilder packageNamePattern() {
        return $_field("packageNamePattern");
    }

    /**
     * Package name protected by the protection rule. For example, `@my-scope/my-package-*`. Wildcard character `*` allowed.
     */
    public PackagesProtectionRuleCgBuilder packageNamePattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageNamePattern", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package type protected by the protection rule. For example, `NPM`, `PYPI`.
     */
    public PackagesProtectionRuleCgBuilder packageType() {
        return $_field("packageType");
    }

    /**
     * Package type protected by the protection rule. For example, `NPM`, `PYPI`.
     */
    public PackagesProtectionRuleCgBuilder packageType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
