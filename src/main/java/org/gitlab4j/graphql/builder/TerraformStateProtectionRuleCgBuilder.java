package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A protection rule for Terraform state backends, controlling who can write to a state based on project role and request source.
 */
public class TerraformStateProtectionRuleCgBuilder extends CgTypeBuilder<TerraformStateProtectionRuleCgBuilder> {

    public TerraformStateProtectionRuleCgBuilder() {
        super("TerraformStateProtectionRule");
    }

    /**
     * Restriction on the source of write requests. `ANYWHERE` allows all sources, `CI_ONLY` requires a CI job token, `CI_ON_PROTECTED_BRANCH_ONLY` requires a CI job on a protected branch. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder allowedFrom() {
        return $_field("allowedFrom");
    }

    /**
     * Restriction on the source of write requests. `ANYWHERE` allows all sources, `CI_ONLY` requires a CI job token, `CI_ON_PROTECTED_BRANCH_ONLY` requires a CI job on a protected branch. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder allowedFrom(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowedFrom", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the Terraform state protection rule. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the Terraform state protection rule. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to perform write operations on the Terraform state. Valid values include `DEVELOPER`, `MAINTAINER`, `OWNER`, or `ADMIN`. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder minimumAccessLevelForWrite() {
        return $_field("minimumAccessLevelForWrite");
    }

    /**
     * Minimum GitLab access level required to perform write operations on the Terraform state. Valid values include `DEVELOPER`, `MAINTAINER`, `OWNER`, or `ADMIN`. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder minimumAccessLevelForWrite(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelForWrite", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Terraform state name protected by the rule. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder stateName() {
        return $_field("stateName");
    }

    /**
     * Terraform state name protected by the rule. Introduced in GitLab 18.11: Status: Experiment.
     */
    public TerraformStateProtectionRuleCgBuilder stateName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stateName", new CgFieldBuilder.WithoutArgs(), options);
    }
}
