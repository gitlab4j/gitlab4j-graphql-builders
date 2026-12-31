package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Machine learning experiment in model experiments
 */
public class MlExperimentCgBuilder extends CgTypeBuilder<MlExperimentCgBuilder> {

    public MlExperimentCgBuilder() {
        super("MlExperiment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlExperimentCgBuilder $_addAllFields() {
        $_field("candidateCount");
        $_field("createdAt");
        $_field("id");
        $_field("modelId");
        $_field("name");
        $_field("path");
        $_field("updatedAt");
        return this;
    }

    /**
     * Number of candidates in the experiment.
     */
    public MlExperimentCgBuilder candidateCount() {
        return $_field("candidateCount");
    }

    /**
     * Number of candidates in the experiment.
     */
    public MlExperimentCgBuilder candidateCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("candidateCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Candidates of the experiment.
     */
    public MlExperimentCgBuilder candidates(Consumer<MlCandidateConnectionCgBuilder> selection) {
        return $_field("candidates", new MlCandidateConnectionCgBuilder(), selection);
    }

    /**
     * Candidates of the experiment.
     */
    public MlExperimentCgBuilder candidates(MlCandidateConnectionCgBuilder selection) {
        return $_field("candidates", selection);
    }

    /**
     * Candidates of the experiment.
     */
    public MlExperimentCgBuilder candidates(Consumer<MlCandidateConnectionCgBuilder> selection, Consumer<CandidatesArgs> options) {
        return $_field("candidates", new MlCandidateConnectionCgBuilder(), selection, new CandidatesArgs(), options);
    }

    /**
     * Candidates of the experiment.
     */
    public MlExperimentCgBuilder candidates(MlCandidateConnectionCgBuilder selection, Consumer<CandidatesArgs> options) {
        return $_field("candidates", selection, new CandidatesArgs(), options);
    }

    /**
     * Timestamp of when the experiment was created.
     */
    public MlExperimentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the experiment was created.
     */
    public MlExperimentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the experiment.
     */
    public MlExperimentCgBuilder creator(Consumer<UserCoreCgBuilder> selection) {
        return $_field("creator", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the experiment.
     */
    public MlExperimentCgBuilder creator(UserCoreCgBuilder selection) {
        return $_field("creator", selection);
    }

    /**
     * User who created the experiment.
     */
    public MlExperimentCgBuilder creator(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creator", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the experiment.
     */
    public MlExperimentCgBuilder creator(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creator", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the experiment.
     */
    public MlExperimentCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the experiment.
     */
    public MlExperimentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the model.
     */
    public MlExperimentCgBuilder modelId() {
        return $_field("modelId");
    }

    /**
     * ID of the model.
     */
    public MlExperimentCgBuilder modelId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the experiment.
     */
    public MlExperimentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the experiment.
     */
    public MlExperimentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the experiment.
     */
    public MlExperimentCgBuilder path() {
        return $_field("path");
    }

    /**
     * Web URL of the experiment.
     */
    public MlExperimentCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the experiment was updated.
     */
    public MlExperimentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the experiment was updated.
     */
    public MlExperimentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>candidates</code>. The required ones are always parameters of the method.
     */
    public static class CandidatesArgs extends CgFieldBuilder<CandidatesArgs> {

        public CandidatesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CandidatesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CandidatesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CandidatesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CandidatesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CandidatesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CandidatesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CandidatesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CandidatesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
