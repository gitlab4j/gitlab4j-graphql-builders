package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Protected Environments of the environment.
 */
public class ProtectedEnvironmentCgBuilder extends CgTypeBuilder<ProtectedEnvironmentCgBuilder> {

    public ProtectedEnvironmentCgBuilder() {
        super("ProtectedEnvironment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProtectedEnvironmentCgBuilder $_addAllFields() {
        $_field("name");
        $_field("requiredApprovalCount");
        return this;
    }

    /**
     * Which group, user, or role is allowed to approve deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder approvalRules(Consumer<ProtectedEnvironmentApprovalRuleConnectionCgBuilder> selection) {
        return $_field("approvalRules", new ProtectedEnvironmentApprovalRuleConnectionCgBuilder(), selection);
    }

    /**
     * Which group, user, or role is allowed to approve deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder approvalRules(ProtectedEnvironmentApprovalRuleConnectionCgBuilder selection) {
        return $_field("approvalRules", selection);
    }

    /**
     * Which group, user, or role is allowed to approve deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder approvalRules(Consumer<ProtectedEnvironmentApprovalRuleConnectionCgBuilder> selection, Consumer<ApprovalRulesArgs> options) {
        return $_field("approvalRules", new ProtectedEnvironmentApprovalRuleConnectionCgBuilder(), selection, new ApprovalRulesArgs(), options);
    }

    /**
     * Which group, user, or role is allowed to approve deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder approvalRules(ProtectedEnvironmentApprovalRuleConnectionCgBuilder selection, Consumer<ApprovalRulesArgs> options) {
        return $_field("approvalRules", selection, new ApprovalRulesArgs(), options);
    }

    /**
     * Which group, user, or role is allowed to execute deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder deployAccessLevels(Consumer<ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder> selection) {
        return $_field("deployAccessLevels", new ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder(), selection);
    }

    /**
     * Which group, user, or role is allowed to execute deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder deployAccessLevels(ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder selection) {
        return $_field("deployAccessLevels", selection);
    }

    /**
     * Which group, user, or role is allowed to execute deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder deployAccessLevels(Consumer<ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder> selection, Consumer<DeployAccessLevelsArgs> options) {
        return $_field("deployAccessLevels", new ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder(), selection, new DeployAccessLevelsArgs(), options);
    }

    /**
     * Which group, user, or role is allowed to execute deployments to the environment.
     */
    public ProtectedEnvironmentCgBuilder deployAccessLevels(ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder selection, Consumer<DeployAccessLevelsArgs> options) {
        return $_field("deployAccessLevels", selection, new DeployAccessLevelsArgs(), options);
    }

    /**
     * Group details. Present if it's group-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group details. Present if it's group-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group details. Present if it's group-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group details. Present if it's group-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the environment if it's a project-level protected environment. Tier of the environment if it's a group-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the environment if it's a project-level protected environment. Tier of the environment if it's a group-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project details. Present if it's project-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project details. Present if it's project-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project details. Present if it's project-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project details. Present if it's project-level protected environment.
     */
    public ProtectedEnvironmentCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Required approval count for Unified Approval Setting.
     */
    public ProtectedEnvironmentCgBuilder requiredApprovalCount() {
        return $_field("requiredApprovalCount");
    }

    /**
     * Required approval count for Unified Approval Setting.
     */
    public ProtectedEnvironmentCgBuilder requiredApprovalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requiredApprovalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>approvalRules</code>. The required ones are always parameters of the method.
     */
    public static class ApprovalRulesArgs extends CgFieldBuilder<ApprovalRulesArgs> {

        public ApprovalRulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>deployAccessLevels</code>. The required ones are always parameters of the method.
     */
    public static class DeployAccessLevelsArgs extends CgFieldBuilder<DeployAccessLevelsArgs> {

        public DeployAccessLevelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeployAccessLevelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeployAccessLevelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeployAccessLevelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeployAccessLevelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeployAccessLevelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeployAccessLevelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeployAccessLevelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeployAccessLevelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
