package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Risk assessment for a merge request.
 */
public class MergeRequestRiskAssessmentCgBuilder extends CgTypeBuilder<MergeRequestRiskAssessmentCgBuilder> {

    public MergeRequestRiskAssessmentCgBuilder() {
        super("MergeRequestRiskAssessment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestRiskAssessmentCgBuilder $_addAllFields() {
        $_field("assessedAt");
        $_field("confidence");
        $_field("confidenceTier");
        $_field("domainTags");
        $_field("duoWorkflowId");
        $_field("rationale");
        $_field("risk");
        $_field("riskTier");
        $_field("stale");
        $_field("status");
        return this;
    }

    /**
     * When the assessment completed.
     */
    public MergeRequestRiskAssessmentCgBuilder assessedAt() {
        return $_field("assessedAt");
    }

    /**
     * When the assessment completed.
     */
    public MergeRequestRiskAssessmentCgBuilder assessedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assessedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Confidence in the score, from 0 to 100. Derived from how much of the change could be measured and whether the signals agreed.
     */
    public MergeRequestRiskAssessmentCgBuilder confidence() {
        return $_field("confidence");
    }

    /**
     * Confidence in the score, from 0 to 100. Derived from how much of the change could be measured and whether the signals agreed.
     */
    public MergeRequestRiskAssessmentCgBuilder confidence(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidence", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tier derived from the confidence score.
     */
    public MergeRequestRiskAssessmentCgBuilder confidenceTier() {
        return $_field("confidenceTier");
    }

    /**
     * Tier derived from the confidence score.
     */
    public MergeRequestRiskAssessmentCgBuilder confidenceTier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidenceTier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * What each signal contributed to the score.
     */
    public MergeRequestRiskAssessmentCgBuilder contributingSignals(Consumer<MergeRequestRiskContributingSignalCgBuilder> selection) {
        return $_field("contributingSignals", new MergeRequestRiskContributingSignalCgBuilder(), selection);
    }

    /**
     * What each signal contributed to the score.
     */
    public MergeRequestRiskAssessmentCgBuilder contributingSignals(MergeRequestRiskContributingSignalCgBuilder selection) {
        return $_field("contributingSignals", selection);
    }

    /**
     * What each signal contributed to the score.
     */
    public MergeRequestRiskAssessmentCgBuilder contributingSignals(Consumer<MergeRequestRiskContributingSignalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributingSignals", new MergeRequestRiskContributingSignalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * What each signal contributed to the score.
     */
    public MergeRequestRiskAssessmentCgBuilder contributingSignals(MergeRequestRiskContributingSignalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributingSignals", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk domains the change touches, used to route specialist review.
     */
    public MergeRequestRiskAssessmentCgBuilder domainTags() {
        return $_field("domainTags");
    }

    /**
     * Risk domains the change touches, used to route specialist review.
     */
    public MergeRequestRiskAssessmentCgBuilder domainTags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("domainTags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Duo workflow session that produced the assessment.
     */
    public MergeRequestRiskAssessmentCgBuilder duoWorkflowId() {
        return $_field("duoWorkflowId");
    }

    /**
     * ID of the Duo workflow session that produced the assessment.
     */
    public MergeRequestRiskAssessmentCgBuilder duoWorkflowId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Signals that could not be measured, which is why confidence may be low.
     */
    public MergeRequestRiskAssessmentCgBuilder missingSignals(Consumer<MergeRequestRiskMissingSignalCgBuilder> selection) {
        return $_field("missingSignals", new MergeRequestRiskMissingSignalCgBuilder(), selection);
    }

    /**
     * Signals that could not be measured, which is why confidence may be low.
     */
    public MergeRequestRiskAssessmentCgBuilder missingSignals(MergeRequestRiskMissingSignalCgBuilder selection) {
        return $_field("missingSignals", selection);
    }

    /**
     * Signals that could not be measured, which is why confidence may be low.
     */
    public MergeRequestRiskAssessmentCgBuilder missingSignals(Consumer<MergeRequestRiskMissingSignalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingSignals", new MergeRequestRiskMissingSignalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Signals that could not be measured, which is why confidence may be low.
     */
    public MergeRequestRiskAssessmentCgBuilder missingSignals(MergeRequestRiskMissingSignalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingSignals", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Plain-language explanation of the assessment.
     */
    public MergeRequestRiskAssessmentCgBuilder rationale() {
        return $_field("rationale");
    }

    /**
     * Plain-language explanation of the assessment.
     */
    public MergeRequestRiskAssessmentCgBuilder rationale(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rationale", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk score from 0 to 100.
     */
    public MergeRequestRiskAssessmentCgBuilder risk() {
        return $_field("risk");
    }

    /**
     * Risk score from 0 to 100.
     */
    public MergeRequestRiskAssessmentCgBuilder risk(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("risk", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tier derived from the risk score.
     */
    public MergeRequestRiskAssessmentCgBuilder riskTier() {
        return $_field("riskTier");
    }

    /**
     * Tier derived from the risk score.
     */
    public MergeRequestRiskAssessmentCgBuilder riskTier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("riskTier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the merge request has changed since it was assessed. Assessment runs once, so this is a notice rather than a trigger to re-run.
     */
    public MergeRequestRiskAssessmentCgBuilder stale() {
        return $_field("stale");
    }

    /**
     * Whether the merge request has changed since it was assessed. Assessment runs once, so this is a notice rather than a trigger to re-run.
     */
    public MergeRequestRiskAssessmentCgBuilder stale(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stale", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the assessment.
     */
    public MergeRequestRiskAssessmentCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the assessment.
     */
    public MergeRequestRiskAssessmentCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
