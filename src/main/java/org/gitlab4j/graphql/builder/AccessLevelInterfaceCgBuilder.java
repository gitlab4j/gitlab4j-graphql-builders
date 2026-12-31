package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AccessLevelInterfaceCgBuilder extends CgTypeBuilder<AccessLevelInterfaceCgBuilder> {

    public AccessLevelInterfaceCgBuilder() {
        super("AccessLevelInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessLevelInterfaceCgBuilder $_addAllFields() {
        $_field("immutable");
        $_field("minimumAccessLevelForDelete");
        $_field("minimumAccessLevelForPush");
        return this;
    }

    /**
     * Returns true when tag rule is for tag immutability. Otherwise, false.
     */
    public AccessLevelInterfaceCgBuilder immutable() {
        return $_field("immutable");
    }

    /**
     * Returns true when tag rule is for tag immutability. Otherwise, false.
     */
    public AccessLevelInterfaceCgBuilder immutable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("immutable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to delete container image tags from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can delete tags.
     */
    public AccessLevelInterfaceCgBuilder minimumAccessLevelForDelete() {
        return $_field("minimumAccessLevelForDelete");
    }

    /**
     * Minimum GitLab access level required to delete container image tags from the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can delete tags.
     */
    public AccessLevelInterfaceCgBuilder minimumAccessLevelForDelete(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForDelete", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to push container image tags to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can push tags.
     */
    public AccessLevelInterfaceCgBuilder minimumAccessLevelForPush() {
        return $_field("minimumAccessLevelForPush");
    }

    /**
     * Minimum GitLab access level required to push container image tags to the container repository. Valid values include `MAINTAINER`, `OWNER`, or `ADMIN`. If the value is `nil`, no access level can push tags.
     */
    public AccessLevelInterfaceCgBuilder minimumAccessLevelForPush(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForPush", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AccessLevelInterfaceCgBuilder $_onContainerProtectionAccessLevel(Consumer<ContainerProtectionAccessLevelCgBuilder> selection) {
        return $_on(new ContainerProtectionAccessLevelCgBuilder(), selection);
    }

    public AccessLevelInterfaceCgBuilder $_onContainerProtectionAccessLevel(ContainerProtectionAccessLevelCgBuilder selection) {
        return $_on(selection);
    }

    public AccessLevelInterfaceCgBuilder $_onContainerProtectionTagRule(Consumer<ContainerProtectionTagRuleCgBuilder> selection) {
        return $_on(new ContainerProtectionTagRuleCgBuilder(), selection);
    }

    public AccessLevelInterfaceCgBuilder $_onContainerProtectionTagRule(ContainerProtectionTagRuleCgBuilder selection) {
        return $_on(selection);
    }
}
