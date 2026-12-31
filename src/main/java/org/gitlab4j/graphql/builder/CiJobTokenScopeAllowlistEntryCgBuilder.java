package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an allowlist entry for the CI_JOB_TOKEN
 */
public class CiJobTokenScopeAllowlistEntryCgBuilder extends CgTypeBuilder<CiJobTokenScopeAllowlistEntryCgBuilder> {

    public CiJobTokenScopeAllowlistEntryCgBuilder() {
        super("CiJobTokenScopeAllowlistEntry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder $_addAllFields() {
        $_field("autopopulated");
        $_field("createdAt");
        $_field("defaultPermissions");
        return this;
    }

    /**
     * User that added the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder addedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("addedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that added the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder addedBy(UserCoreCgBuilder selection) {
        return $_field("addedBy", selection);
    }

    /**
     * User that added the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder addedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("addedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that added the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder addedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("addedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the entry is created by the autopopulation process.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder autopopulated() {
        return $_field("autopopulated");
    }

    /**
     * Indicates whether the entry is created by the autopopulation process.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder autopopulated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autopopulated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the entry was created.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the entry was created.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether default permissions are enabled (true) or fine-grained permissions are enabled (false).
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder defaultPermissions() {
        return $_field("defaultPermissions");
    }

    /**
     * Indicates whether default permissions are enabled (true) or fine-grained permissions are enabled (false).
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder defaultPermissions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultPermissions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Direction of access. Defaults to INBOUND. Deprecated in GitLab 18.0: Outbound job token scope is being removed. This field can only be INBOUND.
     *
     * @deprecated Outbound job token scope is being removed. This field can only be INBOUND. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public CiJobTokenScopeAllowlistEntryCgBuilder direction() {
        return $_field("direction");
    }

    /**
     * Direction of access. Defaults to INBOUND. Deprecated in GitLab 18.0: Outbound job token scope is being removed. This field can only be INBOUND.
     *
     * @deprecated Outbound job token scope is being removed. This field can only be INBOUND. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public CiJobTokenScopeAllowlistEntryCgBuilder direction(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("direction", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of policies for the entry. Introduced in GitLab 17.5: Status: Experiment.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder jobTokenPolicies() {
        return $_field("jobTokenPolicies");
    }

    /**
     * List of policies for the entry. Introduced in GitLab 17.5: Status: Experiment.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder jobTokenPolicies(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobTokenPolicies", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that owns the allowlist entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder sourceProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("sourceProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Project that owns the allowlist entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder sourceProject(ProjectCgBuilder selection) {
        return $_field("sourceProject", selection);
    }

    /**
     * Project that owns the allowlist entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder sourceProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that owns the allowlist entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder sourceProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project allowed by the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder target(Consumer<CiJobTokenScopeTargetCgBuilder> selection) {
        return $_field("target", new CiJobTokenScopeTargetCgBuilder(), selection);
    }

    /**
     * Group or project allowed by the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder target(CiJobTokenScopeTargetCgBuilder selection) {
        return $_field("target", selection);
    }

    /**
     * Group or project allowed by the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder target(Consumer<CiJobTokenScopeTargetCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", new CiJobTokenScopeTargetCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project allowed by the entry.
     */
    public CiJobTokenScopeAllowlistEntryCgBuilder target(CiJobTokenScopeTargetCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
