package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Branch protection details for a branch rule.
 */
public class BranchProtectionCgBuilder extends CgTypeBuilder<BranchProtectionCgBuilder> {

    public BranchProtectionCgBuilder() {
        super("BranchProtection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BranchProtectionCgBuilder $_addAllFields() {
        $_field("allowForcePush");
        $_field("codeOwnerApprovalRequired");
        $_field("modificationBlockedByPolicy");
        $_field("protectedFromPushBySecurityPolicy");
        $_field("warnModificationBlockedByPolicy");
        $_field("warnProtectedFromPushBySecurityPolicy");
        return this;
    }

    /**
     * Toggle force push to the branch for users with write access.
     */
    public BranchProtectionCgBuilder allowForcePush() {
        return $_field("allowForcePush");
    }

    /**
     * Toggle force push to the branch for users with write access.
     */
    public BranchProtectionCgBuilder allowForcePush(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowForcePush", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enforce code owner approvals before allowing a merge.
     */
    public BranchProtectionCgBuilder codeOwnerApprovalRequired() {
        return $_field("codeOwnerApprovalRequired");
    }

    /**
     * Enforce code owner approvals before allowing a merge.
     */
    public BranchProtectionCgBuilder codeOwnerApprovalRequired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeOwnerApprovalRequired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the branch protection rule was created at the group level. Introduced in GitLab 18.3: Status: Experiment.
     */
    public BranchProtectionCgBuilder isGroupLevel() {
        return $_field("isGroupLevel");
    }

    /**
     * Indicates whether the branch protection rule was created at the group level. Introduced in GitLab 18.3: Status: Experiment.
     */
    public BranchProtectionCgBuilder isGroupLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isGroupLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details about who can merge when the branch is the source branch.
     */
    public BranchProtectionCgBuilder mergeAccessLevels(Consumer<MergeAccessLevelConnectionCgBuilder> selection) {
        return $_field("mergeAccessLevels", new MergeAccessLevelConnectionCgBuilder(), selection);
    }

    /**
     * Details about who can merge when the branch is the source branch.
     */
    public BranchProtectionCgBuilder mergeAccessLevels(MergeAccessLevelConnectionCgBuilder selection) {
        return $_field("mergeAccessLevels", selection);
    }

    /**
     * Details about who can merge when the branch is the source branch.
     */
    public BranchProtectionCgBuilder mergeAccessLevels(Consumer<MergeAccessLevelConnectionCgBuilder> selection, Consumer<MergeAccessLevelsArgs> options) {
        return $_field("mergeAccessLevels", new MergeAccessLevelConnectionCgBuilder(), selection, new MergeAccessLevelsArgs(), options);
    }

    /**
     * Details about who can merge when the branch is the source branch.
     */
    public BranchProtectionCgBuilder mergeAccessLevels(MergeAccessLevelConnectionCgBuilder selection, Consumer<MergeAccessLevelsArgs> options) {
        return $_field("mergeAccessLevels", selection, new MergeAccessLevelsArgs(), options);
    }

    /**
     * Indicates if a security policy prevents modification.
     */
    public BranchProtectionCgBuilder modificationBlockedByPolicy() {
        return $_field("modificationBlockedByPolicy");
    }

    /**
     * Indicates if a security policy prevents modification.
     */
    public BranchProtectionCgBuilder modificationBlockedByPolicy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modificationBlockedByPolicy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a security policy prevents push or force push.
     */
    public BranchProtectionCgBuilder protectedFromPushBySecurityPolicy() {
        return $_field("protectedFromPushBySecurityPolicy");
    }

    /**
     * Indicates if a security policy prevents push or force push.
     */
    public BranchProtectionCgBuilder protectedFromPushBySecurityPolicy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectedFromPushBySecurityPolicy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details about who can push when the branch is the source branch.
     */
    public BranchProtectionCgBuilder pushAccessLevels(Consumer<PushAccessLevelConnectionCgBuilder> selection) {
        return $_field("pushAccessLevels", new PushAccessLevelConnectionCgBuilder(), selection);
    }

    /**
     * Details about who can push when the branch is the source branch.
     */
    public BranchProtectionCgBuilder pushAccessLevels(PushAccessLevelConnectionCgBuilder selection) {
        return $_field("pushAccessLevels", selection);
    }

    /**
     * Details about who can push when the branch is the source branch.
     */
    public BranchProtectionCgBuilder pushAccessLevels(Consumer<PushAccessLevelConnectionCgBuilder> selection, Consumer<PushAccessLevelsArgs> options) {
        return $_field("pushAccessLevels", new PushAccessLevelConnectionCgBuilder(), selection, new PushAccessLevelsArgs(), options);
    }

    /**
     * Details about who can push when the branch is the source branch.
     */
    public BranchProtectionCgBuilder pushAccessLevels(PushAccessLevelConnectionCgBuilder selection, Consumer<PushAccessLevelsArgs> options) {
        return $_field("pushAccessLevels", selection, new PushAccessLevelsArgs(), options);
    }

    /**
     * Details about who can unprotect the branch.
     */
    public BranchProtectionCgBuilder unprotectAccessLevels(Consumer<UnprotectAccessLevelConnectionCgBuilder> selection) {
        return $_field("unprotectAccessLevels", new UnprotectAccessLevelConnectionCgBuilder(), selection);
    }

    /**
     * Details about who can unprotect the branch.
     */
    public BranchProtectionCgBuilder unprotectAccessLevels(UnprotectAccessLevelConnectionCgBuilder selection) {
        return $_field("unprotectAccessLevels", selection);
    }

    /**
     * Details about who can unprotect the branch.
     */
    public BranchProtectionCgBuilder unprotectAccessLevels(Consumer<UnprotectAccessLevelConnectionCgBuilder> selection, Consumer<UnprotectAccessLevelsArgs> options) {
        return $_field("unprotectAccessLevels", new UnprotectAccessLevelConnectionCgBuilder(), selection, new UnprotectAccessLevelsArgs(), options);
    }

    /**
     * Details about who can unprotect the branch.
     */
    public BranchProtectionCgBuilder unprotectAccessLevels(UnprotectAccessLevelConnectionCgBuilder selection, Consumer<UnprotectAccessLevelsArgs> options) {
        return $_field("unprotectAccessLevels", selection, new UnprotectAccessLevelsArgs(), options);
    }

    /**
     * Indicates if a warn mode security policy would prevent modification.
     */
    public BranchProtectionCgBuilder warnModificationBlockedByPolicy() {
        return $_field("warnModificationBlockedByPolicy");
    }

    /**
     * Indicates if a warn mode security policy would prevent modification.
     */
    public BranchProtectionCgBuilder warnModificationBlockedByPolicy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnModificationBlockedByPolicy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a warn mode security policy would prevent push or force push.
     */
    public BranchProtectionCgBuilder warnProtectedFromPushBySecurityPolicy() {
        return $_field("warnProtectedFromPushBySecurityPolicy");
    }

    /**
     * Indicates if a warn mode security policy would prevent push or force push.
     */
    public BranchProtectionCgBuilder warnProtectedFromPushBySecurityPolicy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnProtectedFromPushBySecurityPolicy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>mergeAccessLevels</code>. The required ones are always parameters of the method.
     */
    public static class MergeAccessLevelsArgs extends CgFieldBuilder<MergeAccessLevelsArgs> {

        public MergeAccessLevelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeAccessLevelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeAccessLevelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeAccessLevelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeAccessLevelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeAccessLevelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeAccessLevelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeAccessLevelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeAccessLevelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pushAccessLevels</code>. The required ones are always parameters of the method.
     */
    public static class PushAccessLevelsArgs extends CgFieldBuilder<PushAccessLevelsArgs> {

        public PushAccessLevelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PushAccessLevelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PushAccessLevelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PushAccessLevelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PushAccessLevelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PushAccessLevelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PushAccessLevelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PushAccessLevelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PushAccessLevelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>unprotectAccessLevels</code>. The required ones are always parameters of the method.
     */
    public static class UnprotectAccessLevelsArgs extends CgFieldBuilder<UnprotectAccessLevelsArgs> {

        public UnprotectAccessLevelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UnprotectAccessLevelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UnprotectAccessLevelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UnprotectAccessLevelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UnprotectAccessLevelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UnprotectAccessLevelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UnprotectAccessLevelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UnprotectAccessLevelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UnprotectAccessLevelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
