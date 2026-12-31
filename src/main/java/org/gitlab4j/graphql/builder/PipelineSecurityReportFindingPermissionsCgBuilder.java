package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a vulnerability finding.
 */
public class PipelineSecurityReportFindingPermissionsCgBuilder extends CgTypeBuilder<PipelineSecurityReportFindingPermissionsCgBuilder> {

    public PipelineSecurityReportFindingPermissionsCgBuilder() {
        super("PipelineSecurityReportFindingPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineSecurityReportFindingPermissionsCgBuilder $_addAllFields() {
        $_field("adminVulnerability");
        $_field("createIssue");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_vulnerability` on this resource
     */
    public PipelineSecurityReportFindingPermissionsCgBuilder adminVulnerability() {
        return $_field("adminVulnerability");
    }

    /**
     * If `true`, the user can perform `admin_vulnerability` on this resource
     */
    public PipelineSecurityReportFindingPermissionsCgBuilder adminVulnerability(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminVulnerability", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_issue` on this resource
     */
    public PipelineSecurityReportFindingPermissionsCgBuilder createIssue() {
        return $_field("createIssue");
    }

    /**
     * If `true`, the user can perform `create_issue` on this resource
     */
    public PipelineSecurityReportFindingPermissionsCgBuilder createIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createIssue", new CgFieldBuilder.WithoutArgs(), options);
    }
}
