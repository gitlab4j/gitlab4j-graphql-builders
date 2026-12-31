package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an object that is the target of a CI_JOB_TOKEN allowlist entry
 */
public class CiJobTokenScopeTargetCgBuilder extends CgTypeBuilder<CiJobTokenScopeTargetCgBuilder> {

    public CiJobTokenScopeTargetCgBuilder() {
        super("CiJobTokenScopeTarget");
    }

    public CiJobTokenScopeTargetCgBuilder $_onCiJobTokenAccessibleGroup(Consumer<CiJobTokenAccessibleGroupCgBuilder> selection) {
        return $_on(new CiJobTokenAccessibleGroupCgBuilder(), selection);
    }

    public CiJobTokenScopeTargetCgBuilder $_onCiJobTokenAccessibleGroup(CiJobTokenAccessibleGroupCgBuilder selection) {
        return $_on(selection);
    }

    public CiJobTokenScopeTargetCgBuilder $_onCiJobTokenAccessibleProject(Consumer<CiJobTokenAccessibleProjectCgBuilder> selection) {
        return $_on(new CiJobTokenAccessibleProjectCgBuilder(), selection);
    }

    public CiJobTokenScopeTargetCgBuilder $_onCiJobTokenAccessibleProject(CiJobTokenAccessibleProjectCgBuilder selection) {
        return $_on(selection);
    }
}
