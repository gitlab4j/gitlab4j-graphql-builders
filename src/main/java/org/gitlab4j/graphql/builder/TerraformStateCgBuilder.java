package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TerraformStateCgBuilder extends CgTypeBuilder<TerraformStateCgBuilder> {

    public TerraformStateCgBuilder() {
        super("TerraformState");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("deletedAt");
        $_field("id");
        $_field("lockedAt");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp the Terraform state was created.
     */
    public TerraformStateCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the Terraform state was created.
     */
    public TerraformStateCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the Terraform state was deleted.
     */
    public TerraformStateCgBuilder deletedAt() {
        return $_field("deletedAt");
    }

    /**
     * Timestamp the Terraform state was deleted.
     */
    public TerraformStateCgBuilder deletedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Terraform state.
     */
    public TerraformStateCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the Terraform state.
     */
    public TerraformStateCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest version of the Terraform state.
     */
    public TerraformStateCgBuilder latestVersion(Consumer<TerraformStateVersionCgBuilder> selection) {
        return $_field("latestVersion", new TerraformStateVersionCgBuilder(), selection);
    }

    /**
     * Latest version of the Terraform state.
     */
    public TerraformStateCgBuilder latestVersion(TerraformStateVersionCgBuilder selection) {
        return $_field("latestVersion", selection);
    }

    /**
     * Latest version of the Terraform state.
     */
    public TerraformStateCgBuilder latestVersion(Consumer<TerraformStateVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestVersion", new TerraformStateVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest version of the Terraform state.
     */
    public TerraformStateCgBuilder latestVersion(TerraformStateVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestVersion", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the Terraform state was locked.
     */
    public TerraformStateCgBuilder lockedAt() {
        return $_field("lockedAt");
    }

    /**
     * Timestamp the Terraform state was locked.
     */
    public TerraformStateCgBuilder lockedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User currently holding a lock on the Terraform state.
     */
    public TerraformStateCgBuilder lockedByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("lockedByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User currently holding a lock on the Terraform state.
     */
    public TerraformStateCgBuilder lockedByUser(UserCoreCgBuilder selection) {
        return $_field("lockedByUser", selection);
    }

    /**
     * User currently holding a lock on the Terraform state.
     */
    public TerraformStateCgBuilder lockedByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockedByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User currently holding a lock on the Terraform state.
     */
    public TerraformStateCgBuilder lockedByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockedByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the Terraform state.
     */
    public TerraformStateCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the Terraform state.
     */
    public TerraformStateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the state will be permanently deleted, if it is scheduled for deletion. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TerraformStateCgBuilder permanentDeletionAt() {
        return $_field("permanentDeletionAt");
    }

    /**
     * Timestamp of when the state will be permanently deleted, if it is scheduled for deletion. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TerraformStateCgBuilder permanentDeletionAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permanentDeletionAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether a protection rule exists for the Terraform state. Introduced in GitLab 19.0: Status: Experiment.
     */
    public TerraformStateCgBuilder protectionRuleExists() {
        return $_field("protectionRuleExists");
    }

    /**
     * Whether a protection rule exists for the Terraform state. Introduced in GitLab 19.0: Status: Experiment.
     */
    public TerraformStateCgBuilder protectionRuleExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectionRuleExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the Terraform state was updated.
     */
    public TerraformStateCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the Terraform state was updated.
     */
    public TerraformStateCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the Terraform state, most recent first.
     */
    public TerraformStateCgBuilder versions(Consumer<TerraformStateVersionConnectionCgBuilder> selection) {
        return $_field("versions", new TerraformStateVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the Terraform state, most recent first.
     */
    public TerraformStateCgBuilder versions(TerraformStateVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Versions of the Terraform state, most recent first.
     */
    public TerraformStateCgBuilder versions(Consumer<TerraformStateVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new TerraformStateVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Versions of the Terraform state, most recent first.
     */
    public TerraformStateCgBuilder versions(TerraformStateVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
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
