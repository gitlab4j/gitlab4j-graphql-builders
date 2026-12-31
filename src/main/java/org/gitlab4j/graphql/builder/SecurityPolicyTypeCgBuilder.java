package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the security policy
 */
public class SecurityPolicyTypeCgBuilder extends CgTypeBuilder<SecurityPolicyTypeCgBuilder> {

    public SecurityPolicyTypeCgBuilder() {
        super("SecurityPolicyType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityPolicyTypeCgBuilder $_addAllFields() {
        $_field("description");
        $_field("editPath");
        $_field("enabled");
        $_field("name");
        $_field("type");
        $_field("updatedAt");
        $_field("yaml");
        return this;
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder csp() {
        return $_field("csp");
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder csp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("csp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the policy.
     */
    public SecurityPolicyTypeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the policy.
     */
    public SecurityPolicyTypeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of policy edit page.
     */
    public SecurityPolicyTypeCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * URL of policy edit page.
     */
    public SecurityPolicyTypeCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public SecurityPolicyTypeCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public SecurityPolicyTypeCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects linked to this policy. Does not account for policy_scope filtering. Introduced in GitLab 19.1: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder linkedProjectsCount() {
        return $_field("linkedProjectsCount");
    }

    /**
     * Number of projects linked to this policy. Does not account for policy_scope filtering. Introduced in GitLab 19.1: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder linkedProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the policy.
     */
    public SecurityPolicyTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the policy.
     */
    public SecurityPolicyTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Attributes specific to the policy type.
     */
    public SecurityPolicyTypeCgBuilder policyAttributes(Consumer<PolicyAttributesUnionCgBuilder> selection) {
        return $_field("policyAttributes", new PolicyAttributesUnionCgBuilder(), selection);
    }

    /**
     * Attributes specific to the policy type.
     */
    public SecurityPolicyTypeCgBuilder policyAttributes(PolicyAttributesUnionCgBuilder selection) {
        return $_field("policyAttributes", selection);
    }

    /**
     * Attributes specific to the policy type.
     */
    public SecurityPolicyTypeCgBuilder policyAttributes(Consumer<PolicyAttributesUnionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyAttributes", new PolicyAttributesUnionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Attributes specific to the policy type.
     */
    public SecurityPolicyTypeCgBuilder policyAttributes(PolicyAttributesUnionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyAttributes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder policyConfigurationId() {
        return $_field("policyConfigurationId");
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder policyConfigurationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyConfigurationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public SecurityPolicyTypeCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection);
    }

    /**
     * Scope of the policy.
     */
    public SecurityPolicyTypeCgBuilder policyScope(PolicyScopeCgBuilder selection) {
        return $_field("policyScope", selection);
    }

    /**
     * Scope of the policy.
     */
    public SecurityPolicyTypeCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public SecurityPolicyTypeCgBuilder policyScope(PolicyScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test runs for this security policy. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder testRuns(Consumer<PolicyScheduleTestRunConnectionCgBuilder> selection) {
        return $_field("testRuns", new PolicyScheduleTestRunConnectionCgBuilder(), selection);
    }

    /**
     * Test runs for this security policy. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder testRuns(PolicyScheduleTestRunConnectionCgBuilder selection) {
        return $_field("testRuns", selection);
    }

    /**
     * Test runs for this security policy. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder testRuns(Consumer<PolicyScheduleTestRunConnectionCgBuilder> selection, Consumer<TestRunsArgs> options) {
        return $_field("testRuns", new PolicyScheduleTestRunConnectionCgBuilder(), selection, new TestRunsArgs(), options);
    }

    /**
     * Test runs for this security policy. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityPolicyTypeCgBuilder testRuns(PolicyScheduleTestRunConnectionCgBuilder selection, Consumer<TestRunsArgs> options) {
        return $_field("testRuns", selection, new TestRunsArgs(), options);
    }

    /**
     * Description of the policy type.
     */
    public SecurityPolicyTypeCgBuilder type() {
        return $_field("type");
    }

    /**
     * Description of the policy type.
     */
    public SecurityPolicyTypeCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public SecurityPolicyTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public SecurityPolicyTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * YAML definition of the policy.
     */
    public SecurityPolicyTypeCgBuilder yaml() {
        return $_field("yaml");
    }

    /**
     * YAML definition of the policy.
     */
    public SecurityPolicyTypeCgBuilder yaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yaml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>testRuns</code>. The required ones are always parameters of the method.
     */
    public static class TestRunsArgs extends CgFieldBuilder<TestRunsArgs> {

        public TestRunsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestRunsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestRunsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestRunsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestRunsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestRunsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestRunsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestRunsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestRunsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
