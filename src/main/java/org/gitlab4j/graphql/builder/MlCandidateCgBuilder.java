package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Candidate for a model version in the model registry
 */
public class MlCandidateCgBuilder extends CgTypeBuilder<MlCandidateCgBuilder> {

    public MlCandidateCgBuilder() {
        super("MlCandidate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlCandidateCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("eid");
        $_field("id");
        $_field("iid");
        $_field("name");
        $_field("status");
        return this;
    }

    /**
     * Map of links to perform actions on the candidate.
     */
    public MlCandidateCgBuilder _links(Consumer<MLCandidateLinksCgBuilder> selection) {
        return $_field("_links", new MLCandidateLinksCgBuilder(), selection);
    }

    /**
     * Map of links to perform actions on the candidate.
     */
    public MlCandidateCgBuilder _links(MLCandidateLinksCgBuilder selection) {
        return $_field("_links", selection);
    }

    /**
     * Map of links to perform actions on the candidate.
     */
    public MlCandidateCgBuilder _links(Consumer<MLCandidateLinksCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", new MLCandidateLinksCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Map of links to perform actions on the candidate.
     */
    public MlCandidateCgBuilder _links(MLCandidateLinksCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI information about the job that created the candidate.
     */
    public MlCandidateCgBuilder ciJob(Consumer<CiJobCgBuilder> selection) {
        return $_field("ciJob", new CiJobCgBuilder(), selection);
    }

    /**
     * CI information about the job that created the candidate.
     */
    public MlCandidateCgBuilder ciJob(CiJobCgBuilder selection) {
        return $_field("ciJob", selection);
    }

    /**
     * CI information about the job that created the candidate.
     */
    public MlCandidateCgBuilder ciJob(Consumer<CiJobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciJob", new CiJobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI information about the job that created the candidate.
     */
    public MlCandidateCgBuilder ciJob(CiJobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciJob", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public MlCandidateCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public MlCandidateCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the candidate.
     */
    public MlCandidateCgBuilder creator(Consumer<UserCoreCgBuilder> selection) {
        return $_field("creator", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the candidate.
     */
    public MlCandidateCgBuilder creator(UserCoreCgBuilder selection) {
        return $_field("creator", selection);
    }

    /**
     * User that created the candidate.
     */
    public MlCandidateCgBuilder creator(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creator", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the candidate.
     */
    public MlCandidateCgBuilder creator(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creator", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * MLflow uuid for the candidate.
     */
    public MlCandidateCgBuilder eid() {
        return $_field("eid");
    }

    /**
     * MLflow uuid for the candidate.
     */
    public MlCandidateCgBuilder eid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the candidate.
     */
    public MlCandidateCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the candidate.
     */
    public MlCandidateCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IID of the candidate scoped to project.
     */
    public MlCandidateCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * IID of the candidate scoped to project.
     */
    public MlCandidateCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata entries for the candidate.
     */
    public MlCandidateCgBuilder metadata(Consumer<MlCandidateMetadataConnectionCgBuilder> selection) {
        return $_field("metadata", new MlCandidateMetadataConnectionCgBuilder(), selection);
    }

    /**
     * Metadata entries for the candidate.
     */
    public MlCandidateCgBuilder metadata(MlCandidateMetadataConnectionCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Metadata entries for the candidate.
     */
    public MlCandidateCgBuilder metadata(Consumer<MlCandidateMetadataConnectionCgBuilder> selection, Consumer<MetadataArgs> options) {
        return $_field("metadata", new MlCandidateMetadataConnectionCgBuilder(), selection, new MetadataArgs(), options);
    }

    /**
     * Metadata entries for the candidate.
     */
    public MlCandidateCgBuilder metadata(MlCandidateMetadataConnectionCgBuilder selection, Consumer<MetadataArgs> options) {
        return $_field("metadata", selection, new MetadataArgs(), options);
    }

    /**
     * Metrics for the candidate.
     */
    public MlCandidateCgBuilder metrics(Consumer<MlCandidateMetricConnectionCgBuilder> selection) {
        return $_field("metrics", new MlCandidateMetricConnectionCgBuilder(), selection);
    }

    /**
     * Metrics for the candidate.
     */
    public MlCandidateCgBuilder metrics(MlCandidateMetricConnectionCgBuilder selection) {
        return $_field("metrics", selection);
    }

    /**
     * Metrics for the candidate.
     */
    public MlCandidateCgBuilder metrics(Consumer<MlCandidateMetricConnectionCgBuilder> selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", new MlCandidateMetricConnectionCgBuilder(), selection, new MetricsArgs(), options);
    }

    /**
     * Metrics for the candidate.
     */
    public MlCandidateCgBuilder metrics(MlCandidateMetricConnectionCgBuilder selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", selection, new MetricsArgs(), options);
    }

    /**
     * Name of the candidate.
     */
    public MlCandidateCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the candidate.
     */
    public MlCandidateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parameters for the candidate.
     */
    public MlCandidateCgBuilder params(Consumer<MlCandidateParamConnectionCgBuilder> selection) {
        return $_field("params", new MlCandidateParamConnectionCgBuilder(), selection);
    }

    /**
     * Parameters for the candidate.
     */
    public MlCandidateCgBuilder params(MlCandidateParamConnectionCgBuilder selection) {
        return $_field("params", selection);
    }

    /**
     * Parameters for the candidate.
     */
    public MlCandidateCgBuilder params(Consumer<MlCandidateParamConnectionCgBuilder> selection, Consumer<ParamsArgs> options) {
        return $_field("params", new MlCandidateParamConnectionCgBuilder(), selection, new ParamsArgs(), options);
    }

    /**
     * Parameters for the candidate.
     */
    public MlCandidateCgBuilder params(MlCandidateParamConnectionCgBuilder selection, Consumer<ParamsArgs> options) {
        return $_field("params", selection, new ParamsArgs(), options);
    }

    /**
     * Candidate status.
     */
    public MlCandidateCgBuilder status() {
        return $_field("status");
    }

    /**
     * Candidate status.
     */
    public MlCandidateCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>metadata</code>. The required ones are always parameters of the method.
     */
    public static class MetadataArgs extends CgFieldBuilder<MetadataArgs> {

        public MetadataArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MetadataArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MetadataArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MetadataArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MetadataArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MetadataArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MetadataArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MetadataArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MetadataArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>metrics</code>. The required ones are always parameters of the method.
     */
    public static class MetricsArgs extends CgFieldBuilder<MetricsArgs> {

        public MetricsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MetricsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MetricsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MetricsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MetricsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MetricsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MetricsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MetricsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MetricsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>params</code>. The required ones are always parameters of the method.
     */
    public static class ParamsArgs extends CgFieldBuilder<ParamsArgs> {

        public ParamsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParamsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParamsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParamsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParamsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParamsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParamsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParamsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParamsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
