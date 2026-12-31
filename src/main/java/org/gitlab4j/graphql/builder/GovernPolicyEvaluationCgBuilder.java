package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Recorded evaluation of a policy stored in the policy store.
 */
public class GovernPolicyEvaluationCgBuilder extends CgTypeBuilder<GovernPolicyEvaluationCgBuilder> {

    public GovernPolicyEvaluationCgBuilder() {
        super("GovernPolicyEvaluation");
    }

    /**
     * ID of the environment the evaluation ran for. Null when the evaluation was not scoped to an environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder environmentId() {
        return $_field("environmentId");
    }

    /**
     * ID of the environment the evaluation ran for. Null when the evaluation was not scoped to an environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder environmentId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the policy was evaluated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder evaluatedAt() {
        return $_field("evaluatedAt");
    }

    /**
     * Timestamp of when the policy was evaluated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder evaluatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("evaluatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enforcement mode of the policy at the time of the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder mode() {
        return $_field("mode");
    }

    /**
     * Enforcement mode of the policy at the time of the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder mode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy that was evaluated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder policyId() {
        return $_field("policyId");
    }

    /**
     * ID of the policy that was evaluated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder policyId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the policy at the time of the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder policyVersion() {
        return $_field("policyVersion");
    }

    /**
     * Version of the policy at the time of the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder policyVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project the evaluation ran for. Null when the evaluation was not scoped to a project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the project the evaluation ran for. Null when the evaluation was not scoped to a project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger that started the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder triggerType() {
        return $_field("triggerType");
    }

    /**
     * Trigger that started the evaluation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder triggerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the user whose operation triggered the evaluation. Null when the evaluation was not triggered by a user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder userId() {
        return $_field("userId");
    }

    /**
     * ID of the user whose operation triggered the evaluation. Null when the evaluation was not triggered by a user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder userId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verdict the evaluation produced. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder verdict() {
        return $_field("verdict");
    }

    /**
     * Verdict the evaluation produced. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder verdict(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verdict", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Violations the evaluation produced. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder violations(Consumer<GovernPolicyViolationCgBuilder> selection) {
        return $_field("violations", new GovernPolicyViolationCgBuilder(), selection);
    }

    /**
     * Violations the evaluation produced. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder violations(GovernPolicyViolationCgBuilder selection) {
        return $_field("violations", selection);
    }

    /**
     * Violations the evaluation produced. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder violations(Consumer<GovernPolicyViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("violations", new GovernPolicyViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Violations the evaluation produced. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyEvaluationCgBuilder violations(GovernPolicyViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("violations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
