package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A container repository protection rule designed to prevent users with a certain access level or lower from altering the container registry.
 */
public class ContainerProtectionRepositoryRuleCgBuilder extends CgTypeBuilder<ContainerProtectionRepositoryRuleCgBuilder> {

    public ContainerProtectionRepositoryRuleCgBuilder() {
        super("ContainerProtectionRepositoryRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerProtectionRepositoryRuleCgBuilder $_addAllFields() {
        $_field("id");
        $_field("minimumAccessLevelForPush");
        $_field("repositoryPathPattern");
        return this;
    }

    /**
     * ID of the container repository protection rule.
     */
    public ContainerProtectionRepositoryRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the container repository protection rule.
     */
    public ContainerProtectionRepositoryRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to delete container images from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, the default minimum access level is `DEVELOPER`. Valid only when feature flag `container_registry_protected_containers_delete` is enabled. Introduced in GitLab 17.11: Status: Experiment.
     */
    public ContainerProtectionRepositoryRuleCgBuilder minimumAccessLevelForDelete() {
        return $_field("minimumAccessLevelForDelete");
    }

    /**
     * Minimum GitLab access level required to delete container images from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, the default minimum access level is `DEVELOPER`. Valid only when feature flag `container_registry_protected_containers_delete` is enabled. Introduced in GitLab 17.11: Status: Experiment.
     */
    public ContainerProtectionRepositoryRuleCgBuilder minimumAccessLevelForDelete(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForDelete", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to push container images to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, the default minimum access level is `DEVELOPER`.
     */
    public ContainerProtectionRepositoryRuleCgBuilder minimumAccessLevelForPush() {
        return $_field("minimumAccessLevelForPush");
    }

    /**
     * Minimum GitLab access level required to push container images to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, the default minimum access level is `DEVELOPER`.
     */
    public ContainerProtectionRepositoryRuleCgBuilder minimumAccessLevelForPush(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForPush", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container repository path pattern protected by the protection rule. Must start with the project's full path. For example: `my-project/*-prod-*`. Wildcard character `*` is allowed anywhere after the project's full path.
     */
    public ContainerProtectionRepositoryRuleCgBuilder repositoryPathPattern() {
        return $_field("repositoryPathPattern");
    }

    /**
     * Container repository path pattern protected by the protection rule. Must start with the project's full path. For example: `my-project/*-prod-*`. Wildcard character `*` is allowed anywhere after the project's full path.
     */
    public ContainerProtectionRepositoryRuleCgBuilder repositoryPathPattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositoryPathPattern", new CgFieldBuilder.WithoutArgs(), options);
    }
}
