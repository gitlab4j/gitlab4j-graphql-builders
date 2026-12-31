package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on site profile
 */
public class DastSiteProfilePermissionsCgBuilder extends CgTypeBuilder<DastSiteProfilePermissionsCgBuilder> {

    public DastSiteProfilePermissionsCgBuilder() {
        super("DastSiteProfilePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastSiteProfilePermissionsCgBuilder $_addAllFields() {
        $_field("createOnDemandDastScan");
        return this;
    }

    /**
     * If `true`, the user can perform `create_on_demand_dast_scan` on this resource
     */
    public DastSiteProfilePermissionsCgBuilder createOnDemandDastScan() {
        return $_field("createOnDemandDastScan");
    }

    /**
     * If `true`, the user can perform `create_on_demand_dast_scan` on this resource
     */
    public DastSiteProfilePermissionsCgBuilder createOnDemandDastScan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createOnDemandDastScan", new CgFieldBuilder.WithoutArgs(), options);
    }
}
