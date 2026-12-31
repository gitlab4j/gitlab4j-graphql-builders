package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the most restrictive permissions for a container image tag
 */
public class ContainerProtectionAccessLevelCgBuilder extends CgTypeBuilder<ContainerProtectionAccessLevelCgBuilder> {

    public ContainerProtectionAccessLevelCgBuilder() {
        super("ContainerProtectionAccessLevel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerProtectionAccessLevelCgBuilder $_addAllFields() {
        $_field("immutable");
        $_field("minimumAccessLevelForDelete");
        $_field("minimumAccessLevelForPush");
        return this;
    }

    /**
     * Returns true when tag rule is for tag immutability. Otherwise, false.
     */
    public ContainerProtectionAccessLevelCgBuilder immutable() {
        return $_field("immutable");
    }

    /**
     * Returns true when tag rule is for tag immutability. Otherwise, false.
     */
    public ContainerProtectionAccessLevelCgBuilder immutable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("immutable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to delete container image tags from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can delete tags.
     */
    public ContainerProtectionAccessLevelCgBuilder minimumAccessLevelForDelete() {
        return $_field("minimumAccessLevelForDelete");
    }

    /**
     * Minimum GitLab access level required to delete container image tags from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can delete tags.
     */
    public ContainerProtectionAccessLevelCgBuilder minimumAccessLevelForDelete(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForDelete", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to push container image tags to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can push tags.
     */
    public ContainerProtectionAccessLevelCgBuilder minimumAccessLevelForPush() {
        return $_field("minimumAccessLevelForPush");
    }

    /**
     * Minimum GitLab access level required to push container image tags to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can push tags.
     */
    public ContainerProtectionAccessLevelCgBuilder minimumAccessLevelForPush(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForPush", new CgFieldBuilder.WithoutArgs(), options);
    }
}
