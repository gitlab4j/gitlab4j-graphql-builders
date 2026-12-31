package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information used in runner cloud provisioning.
 */
public class CiRunnerCloudProvisioningCgBuilder extends CgTypeBuilder<CiRunnerCloudProvisioningCgBuilder> {

    public CiRunnerCloudProvisioningCgBuilder() {
        super("CiRunnerCloudProvisioning");
    }

    public CiRunnerCloudProvisioningCgBuilder $_onCiRunnerGkeProvisioning(Consumer<CiRunnerGkeProvisioningCgBuilder> selection) {
        return $_on(new CiRunnerGkeProvisioningCgBuilder(), selection);
    }

    public CiRunnerCloudProvisioningCgBuilder $_onCiRunnerGkeProvisioning(CiRunnerGkeProvisioningCgBuilder selection) {
        return $_on(selection);
    }

    public CiRunnerCloudProvisioningCgBuilder $_onCiRunnerGoogleCloudProvisioning(Consumer<CiRunnerGoogleCloudProvisioningCgBuilder> selection) {
        return $_on(new CiRunnerGoogleCloudProvisioningCgBuilder(), selection);
    }

    public CiRunnerCloudProvisioningCgBuilder $_onCiRunnerGoogleCloudProvisioning(CiRunnerGoogleCloudProvisioningCgBuilder selection) {
        return $_on(selection);
    }
}
