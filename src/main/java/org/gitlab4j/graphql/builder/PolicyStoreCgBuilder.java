package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Catalogs available when creating a policy in the policy store.
 */
public class PolicyStoreCgBuilder extends CgTypeBuilder<PolicyStoreCgBuilder> {

    public PolicyStoreCgBuilder() {
        super("PolicyStore");
    }

    /**
     * Actions available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder actions(Consumer<PolicyStoreActionCgBuilder> selection) {
        return $_field("actions", new PolicyStoreActionCgBuilder(), selection);
    }

    /**
     * Actions available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder actions(PolicyStoreActionCgBuilder selection) {
        return $_field("actions", selection);
    }

    /**
     * Actions available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder actions(Consumer<PolicyStoreActionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actions", new PolicyStoreActionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Actions available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder actions(PolicyStoreActionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policies stored in the policy store for the organization or group. For a group, organization-wide, ancestor, and descendant groups' policies are included. Only `first` and `after` are supported; page with `pageInfo.endCursor`. Cursor offsets are capped at 100000, so policies past that window cannot be paged. The `ids` argument cannot be combined with pagination arguments. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policies(Consumer<GovernPolicyConnectionCgBuilder> selection) {
        return $_field("policies", new GovernPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Policies stored in the policy store for the organization or group. For a group, organization-wide, ancestor, and descendant groups' policies are included. Only `first` and `after` are supported; page with `pageInfo.endCursor`. Cursor offsets are capped at 100000, so policies past that window cannot be paged. The `ids` argument cannot be combined with pagination arguments. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policies(GovernPolicyConnectionCgBuilder selection) {
        return $_field("policies", selection);
    }

    /**
     * Policies stored in the policy store for the organization or group. For a group, organization-wide, ancestor, and descendant groups' policies are included. Only `first` and `after` are supported; page with `pageInfo.endCursor`. Cursor offsets are capped at 100000, so policies past that window cannot be paged. The `ids` argument cannot be combined with pagination arguments. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policies(Consumer<GovernPolicyConnectionCgBuilder> selection, Consumer<PoliciesArgs> options) {
        return $_field("policies", new GovernPolicyConnectionCgBuilder(), selection, new PoliciesArgs(), options);
    }

    /**
     * Policies stored in the policy store for the organization or group. For a group, organization-wide, ancestor, and descendant groups' policies are included. Only `first` and `after` are supported; page with `pageInfo.endCursor`. Cursor offsets are capped at 100000, so policies past that window cannot be paged. The `ids` argument cannot be combined with pagination arguments. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policies(GovernPolicyConnectionCgBuilder selection, Consumer<PoliciesArgs> options) {
        return $_field("policies", selection, new PoliciesArgs(), options);
    }

    /**
     * Recorded evaluations of the policies stored in the policy store for the organization or group, newest first. For a group, only evaluations of the group's own policies are returned. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policyEvaluations(Consumer<GovernPolicyEvaluationConnectionCgBuilder> selection) {
        return $_field("policyEvaluations", new GovernPolicyEvaluationConnectionCgBuilder(), selection);
    }

    /**
     * Recorded evaluations of the policies stored in the policy store for the organization or group, newest first. For a group, only evaluations of the group's own policies are returned. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policyEvaluations(GovernPolicyEvaluationConnectionCgBuilder selection) {
        return $_field("policyEvaluations", selection);
    }

    /**
     * Recorded evaluations of the policies stored in the policy store for the organization or group, newest first. For a group, only evaluations of the group's own policies are returned. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policyEvaluations(Consumer<GovernPolicyEvaluationConnectionCgBuilder> selection, Consumer<PolicyEvaluationsArgs> options) {
        return $_field("policyEvaluations", new GovernPolicyEvaluationConnectionCgBuilder(), selection, new PolicyEvaluationsArgs(), options);
    }

    /**
     * Recorded evaluations of the policies stored in the policy store for the organization or group, newest first. For a group, only evaluations of the group's own policies are returned. Returns `null` when the current user cannot read the policies of the container. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder policyEvaluations(GovernPolicyEvaluationConnectionCgBuilder selection, Consumer<PolicyEvaluationsArgs> options) {
        return $_field("policyEvaluations", selection, new PolicyEvaluationsArgs(), options);
    }

    /**
     * Rule kinds available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder rules(Consumer<PolicyStoreRuleCgBuilder> selection) {
        return $_field("rules", new PolicyStoreRuleCgBuilder(), selection);
    }

    /**
     * Rule kinds available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder rules(PolicyStoreRuleCgBuilder selection) {
        return $_field("rules", selection);
    }

    /**
     * Rule kinds available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder rules(Consumer<PolicyStoreRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", new PolicyStoreRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rule kinds available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder rules(PolicyStoreRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triggers available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder triggers(Consumer<PolicyStoreTriggerCgBuilder> selection) {
        return $_field("triggers", new PolicyStoreTriggerCgBuilder(), selection);
    }

    /**
     * Triggers available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder triggers(PolicyStoreTriggerCgBuilder selection) {
        return $_field("triggers", selection);
    }

    /**
     * Triggers available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder triggers(Consumer<PolicyStoreTriggerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggers", new PolicyStoreTriggerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triggers available when creating a policy in the policy store. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreCgBuilder triggers(PolicyStoreTriggerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>policies</code>. The required ones are always parameters of the method.
     */
    public static class PoliciesArgs extends CgFieldBuilder<PoliciesArgs> {

        public PoliciesArgs $_addAllArgs() {
            $_arg("triggerType");
            $_arg("ids");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Return only the policies that respond to this trigger. Valid values are the ids in the policy store triggers catalog. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PoliciesArgs triggerType() {
            return $_arg("triggerType");
        }

        /**
         * Return only the policies that respond to this trigger. Valid values are the ids in the policy store triggers catalog. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PoliciesArgs triggerType(Consumer<CgArgBuilder> options) {
            return $_arg("triggerType", options);
        }

        /**
         * Return only the policies with these IDs. Unknown IDs are ignored; an empty list returns no policies. Maximum is 1000 IDs. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PoliciesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Return only the policies with these IDs. Unknown IDs are ignored; an empty list returns no policies. Maximum is 1000 IDs. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PoliciesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>policyEvaluations</code>. The required ones are always parameters of the method.
     */
    public static class PolicyEvaluationsArgs extends CgFieldBuilder<PolicyEvaluationsArgs> {

        public PolicyEvaluationsArgs $_addAllArgs() {
            $_arg("policyId");
            $_arg("mode");
            $_arg("verdict");
            $_arg("evaluatedAfter");
            $_arg("evaluatedBefore");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Return only the evaluations of the policy with the given ID. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs policyId() {
            return $_arg("policyId");
        }

        /**
         * Return only the evaluations of the policy with the given ID. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs policyId(Consumer<CgArgBuilder> options) {
            return $_arg("policyId", options);
        }

        /**
         * Return only the evaluations that ran in the given enforcement mode. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs mode() {
            return $_arg("mode");
        }

        /**
         * Return only the evaluations that ran in the given enforcement mode. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs mode(Consumer<CgArgBuilder> options) {
            return $_arg("mode", options);
        }

        /**
         * Return only the evaluations that produced the given verdict. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs verdict() {
            return $_arg("verdict");
        }

        /**
         * Return only the evaluations that produced the given verdict. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs verdict(Consumer<CgArgBuilder> options) {
            return $_arg("verdict", options);
        }

        /**
         * Return only the evaluations that ran at or after the given timestamp. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs evaluatedAfter() {
            return $_arg("evaluatedAfter");
        }

        /**
         * Return only the evaluations that ran at or after the given timestamp. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs evaluatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("evaluatedAfter", options);
        }

        /**
         * Return only the evaluations that ran at or before the given timestamp. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs evaluatedBefore() {
            return $_arg("evaluatedBefore");
        }

        /**
         * Return only the evaluations that ran at or before the given timestamp. Introduced in GitLab 19.4: Status: Experiment.
         */
        public PolicyEvaluationsArgs evaluatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("evaluatedBefore", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PolicyEvaluationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PolicyEvaluationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PolicyEvaluationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PolicyEvaluationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PolicyEvaluationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PolicyEvaluationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PolicyEvaluationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PolicyEvaluationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
