package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Policy stored in the policy store.
 */
public class GovernPolicyCgBuilder extends CgTypeBuilder<GovernPolicyCgBuilder> {

    public GovernPolicyCgBuilder() {
        super("GovernPolicy");
    }

    /**
     * Actions of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder actions() {
        return $_field("actions");
    }

    /**
     * Actions of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder actions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the policy was created. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the policy was created. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lifecycle state of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder lifecycleState() {
        return $_field("lifecycleState");
    }

    /**
     * Lifecycle state of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder lifecycleState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lifecycleState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enforcement mode of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder mode() {
        return $_field("mode");
    }

    /**
     * Enforcement mode of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder mode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the namespace the policy is scoped to. Null for organization-wide policies. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * ID of the namespace the policy is scoped to. Null for organization-wide policies. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder namespaceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the organization the policy belongs to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder organizationId() {
        return $_field("organizationId");
    }

    /**
     * ID of the organization the policy belongs to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder organizationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organizationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rego program merged from the compiled rules. Null when the rules cannot be merged. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder policyRego() {
        return $_field("policyRego");
    }

    /**
     * Rego program merged from the compiled rules. Null when the rules cannot be merged. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder policyRego(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyRego", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder policyScope() {
        return $_field("policyScope");
    }

    /**
     * Scope of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder policyScope(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rules of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder rules() {
        return $_field("rules");
    }

    /**
     * Rules of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder rules(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dotted context paths scopeRego reads to decide whether the policy applies. Null when scopeRego was authored directly instead of compiled from policyScope. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder scopeDimensions() {
        return $_field("scopeDimensions");
    }

    /**
     * Dotted context paths scopeRego reads to decide whether the policy applies. Null when scopeRego was authored directly instead of compiled from policyScope. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder scopeDimensions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopeDimensions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rego expression scoping the policy. Mutually exclusive with policyScope. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder scopeRego() {
        return $_field("scopeRego");
    }

    /**
     * Rego expression scoping the policy. Mutually exclusive with policyScope. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder scopeRego(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopeRego", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger the policy responds to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder triggerType() {
        return $_field("triggerType");
    }

    /**
     * Trigger the policy responds to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder triggerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the policy was last updated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the policy was last updated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the policy. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
