package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class BranchProtectionInputCgBuilder extends CgInputBuilder<BranchProtectionInputCgBuilder> {

    public BranchProtectionInputCgBuilder() {
        super("BranchProtectionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public BranchProtectionInputCgBuilder $_addAllFields() {
        $_field("mergeAccessLevels");
        $_field("pushAccessLevels");
        $_field("allowForcePush");
        $_field("codeOwnerApprovalRequired");
        return this;
    }

    /**
     * Details about who can merge into the branch rule target.
     */
    public BranchProtectionInputCgBuilder mergeAccessLevels() {
        return $_field("mergeAccessLevels");
    }

    /**
     * Details about who can merge into the branch rule target.
     */
    public BranchProtectionInputCgBuilder mergeAccessLevels(Consumer<MergeAccessLevelInputCgBuilder> selection) {
        return $_field("mergeAccessLevels", new MergeAccessLevelInputCgBuilder(), selection);
    }

    /**
     * Details about who can merge into the branch rule target.
     */
    public BranchProtectionInputCgBuilder mergeAccessLevels(Consumer<MergeAccessLevelInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("mergeAccessLevels", new MergeAccessLevelInputCgBuilder(), selection, options);
    }

    /**
     * Details about who can push to the branch rule target.
     */
    public BranchProtectionInputCgBuilder pushAccessLevels() {
        return $_field("pushAccessLevels");
    }

    /**
     * Details about who can push to the branch rule target.
     */
    public BranchProtectionInputCgBuilder pushAccessLevels(Consumer<PushAccessLevelInputCgBuilder> selection) {
        return $_field("pushAccessLevels", new PushAccessLevelInputCgBuilder(), selection);
    }

    /**
     * Details about who can push to the branch rule target.
     */
    public BranchProtectionInputCgBuilder pushAccessLevels(Consumer<PushAccessLevelInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("pushAccessLevels", new PushAccessLevelInputCgBuilder(), selection, options);
    }

    /**
     * Allows users with write access to the branch rule target to force push changes.
     */
    public BranchProtectionInputCgBuilder allowForcePush() {
        return $_field("allowForcePush");
    }

    /**
     * Allows users with write access to the branch rule target to force push changes.
     */
    public BranchProtectionInputCgBuilder allowForcePush(Consumer<CgInputFieldBuilder> options) {
        return $_field("allowForcePush", options);
    }

    /**
     * Enforce code owner approvals before allowing a merge.
     */
    public BranchProtectionInputCgBuilder codeOwnerApprovalRequired() {
        return $_field("codeOwnerApprovalRequired");
    }

    /**
     * Enforce code owner approvals before allowing a merge.
     */
    public BranchProtectionInputCgBuilder codeOwnerApprovalRequired(Consumer<CgInputFieldBuilder> options) {
        return $_field("codeOwnerApprovalRequired", options);
    }
}
