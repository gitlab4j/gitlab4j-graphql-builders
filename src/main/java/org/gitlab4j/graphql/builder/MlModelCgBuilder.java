package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Machine learning model in the model registry
 */
public class MlModelCgBuilder extends CgTypeBuilder<MlModelCgBuilder> {

    public MlModelCgBuilder() {
        super("MlModel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlModelCgBuilder $_addAllFields() {
        $_field("candidateCount");
        $_field("createdAt");
        $_field("defaultExperimentPath");
        $_field("description");
        $_field("descriptionHtml");
        $_field("id");
        $_field("name");
        $_field("versionCount");
        return this;
    }

    /**
     * Map of links to perform actions on the model.
     */
    public MlModelCgBuilder _links(Consumer<MLModelLinksCgBuilder> selection) {
        return $_field("_links", new MLModelLinksCgBuilder(), selection);
    }

    /**
     * Map of links to perform actions on the model.
     */
    public MlModelCgBuilder _links(MLModelLinksCgBuilder selection) {
        return $_field("_links", selection);
    }

    /**
     * Map of links to perform actions on the model.
     */
    public MlModelCgBuilder _links(Consumer<MLModelLinksCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", new MLModelLinksCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Map of links to perform actions on the model.
     */
    public MlModelCgBuilder _links(MLModelLinksCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the model.
     */
    public MlModelCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the model.
     */
    public MlModelCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the model.
     */
    public MlModelCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the model.
     */
    public MlModelCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of candidates in the model.
     */
    public MlModelCgBuilder candidateCount() {
        return $_field("candidateCount");
    }

    /**
     * Count of candidates in the model.
     */
    public MlModelCgBuilder candidateCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("candidateCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version candidates of the model.
     */
    public MlModelCgBuilder candidates(Consumer<MlCandidateConnectionCgBuilder> selection) {
        return $_field("candidates", new MlCandidateConnectionCgBuilder(), selection);
    }

    /**
     * Version candidates of the model.
     */
    public MlModelCgBuilder candidates(MlCandidateConnectionCgBuilder selection) {
        return $_field("candidates", selection);
    }

    /**
     * Version candidates of the model.
     */
    public MlModelCgBuilder candidates(Consumer<MlCandidateConnectionCgBuilder> selection, Consumer<CandidatesArgs> options) {
        return $_field("candidates", new MlCandidateConnectionCgBuilder(), selection, new CandidatesArgs(), options);
    }

    /**
     * Version candidates of the model.
     */
    public MlModelCgBuilder candidates(MlCandidateConnectionCgBuilder selection, Consumer<CandidatesArgs> options) {
        return $_field("candidates", selection, new CandidatesArgs(), options);
    }

    /**
     * Date of creation.
     */
    public MlModelCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public MlModelCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to default experiment page for the model.
     */
    public MlModelCgBuilder defaultExperimentPath() {
        return $_field("defaultExperimentPath");
    }

    /**
     * Path to default experiment page for the model.
     */
    public MlModelCgBuilder defaultExperimentPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultExperimentPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the model.
     */
    public MlModelCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the model.
     */
    public MlModelCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public MlModelCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public MlModelCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the model.
     */
    public MlModelCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the model.
     */
    public MlModelCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest version of the model.
     */
    public MlModelCgBuilder latestVersion(Consumer<MlModelVersionCgBuilder> selection) {
        return $_field("latestVersion", new MlModelVersionCgBuilder(), selection);
    }

    /**
     * Latest version of the model.
     */
    public MlModelCgBuilder latestVersion(MlModelVersionCgBuilder selection) {
        return $_field("latestVersion", selection);
    }

    /**
     * Latest version of the model.
     */
    public MlModelCgBuilder latestVersion(Consumer<MlModelVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestVersion", new MlModelVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest version of the model.
     */
    public MlModelCgBuilder latestVersion(MlModelVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestVersion", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the model.
     */
    public MlModelCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the model.
     */
    public MlModelCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the model.
     */
    public MlModelCgBuilder version(Consumer<MlModelVersionCgBuilder> selection) {
        return $_field("version", new MlModelVersionCgBuilder(), selection);
    }

    /**
     * Version of the model.
     */
    public MlModelCgBuilder version(MlModelVersionCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * Version of the model.
     */
    public MlModelCgBuilder version(Consumer<MlModelVersionCgBuilder> selection, Consumer<VersionArgs> options) {
        return $_field("version", new MlModelVersionCgBuilder(), selection, new VersionArgs(), options);
    }

    /**
     * Version of the model.
     */
    public MlModelCgBuilder version(MlModelVersionCgBuilder selection, Consumer<VersionArgs> options) {
        return $_field("version", selection, new VersionArgs(), options);
    }

    /**
     * Count of versions in the model.
     */
    public MlModelCgBuilder versionCount() {
        return $_field("versionCount");
    }

    /**
     * Count of versions in the model.
     */
    public MlModelCgBuilder versionCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the model.
     */
    public MlModelCgBuilder versions(Consumer<MlModelVersionConnectionCgBuilder> selection) {
        return $_field("versions", new MlModelVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the model.
     */
    public MlModelCgBuilder versions(MlModelVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Versions of the model.
     */
    public MlModelCgBuilder versions(Consumer<MlModelVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new MlModelVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Versions of the model.
     */
    public MlModelCgBuilder versions(MlModelVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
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

    /**
     * Arguments of <code>version</code>. The required ones are always parameters of the method.
     */
    public static class VersionArgs extends CgFieldBuilder<VersionArgs> {

        public VersionArgs $_addAllArgs() {
            $_arg("modelVersionId");
            return this;
        }

        /**
         * Id of the version to be fetched.
         */
        public VersionArgs modelVersionId() {
            return $_arg("modelVersionId");
        }

        /**
         * Id of the version to be fetched.
         */
        public VersionArgs modelVersionId(Consumer<CgArgBuilder> options) {
            return $_arg("modelVersionId", options);
        }
    }

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("version");
            $_arg("orderBy");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search for versions where the name includes the string.
         */
        public VersionsArgs version() {
            return $_arg("version");
        }

        /**
         * Search for versions where the name includes the string.
         */
        public VersionsArgs version(Consumer<CgArgBuilder> options) {
            return $_arg("version", options);
        }

        /**
         * Ordering column. Default is created_at.
         */
        public VersionsArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Ordering column. Default is created_at.
         */
        public VersionsArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Ordering column. Default is desc.
         */
        public VersionsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Ordering column. Default is desc.
         */
        public VersionsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
