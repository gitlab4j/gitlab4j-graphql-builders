package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a policy source. Its fields depend on the source type.
 */
public class SecurityPolicySourceCgBuilder extends CgTypeBuilder<SecurityPolicySourceCgBuilder> {

    public SecurityPolicySourceCgBuilder() {
        super("SecurityPolicySource");
    }

    public SecurityPolicySourceCgBuilder $_onGroupSecurityPolicySource(Consumer<GroupSecurityPolicySourceCgBuilder> selection) {
        return $_on(new GroupSecurityPolicySourceCgBuilder(), selection);
    }

    public SecurityPolicySourceCgBuilder $_onGroupSecurityPolicySource(GroupSecurityPolicySourceCgBuilder selection) {
        return $_on(selection);
    }

    public SecurityPolicySourceCgBuilder $_onProjectSecurityPolicySource(Consumer<ProjectSecurityPolicySourceCgBuilder> selection) {
        return $_on(new ProjectSecurityPolicySourceCgBuilder(), selection);
    }

    public SecurityPolicySourceCgBuilder $_onProjectSecurityPolicySource(ProjectSecurityPolicySourceCgBuilder selection) {
        return $_on(selection);
    }
}
