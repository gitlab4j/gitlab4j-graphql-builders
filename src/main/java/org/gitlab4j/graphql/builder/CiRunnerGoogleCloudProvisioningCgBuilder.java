package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information used for runner Google Cloud provisioning.
 */
public class CiRunnerGoogleCloudProvisioningCgBuilder extends CgTypeBuilder<CiRunnerGoogleCloudProvisioningCgBuilder> {

    public CiRunnerGoogleCloudProvisioningCgBuilder() {
        super("CiRunnerGoogleCloudProvisioning");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerGoogleCloudProvisioningCgBuilder $_addAllFields() {
        $_field("projectSetupShellScript");
        return this;
    }

    /**
     * Instructions for setting up a Google Cloud project.
     */
    public CiRunnerGoogleCloudProvisioningCgBuilder projectSetupShellScript() {
        return $_field("projectSetupShellScript");
    }

    /**
     * Instructions for setting up a Google Cloud project.
     */
    public CiRunnerGoogleCloudProvisioningCgBuilder projectSetupShellScript(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectSetupShellScript", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Steps used to provision a runner in the cloud.
     */
    public CiRunnerGoogleCloudProvisioningCgBuilder provisioningSteps(Consumer<CiRunnerCloudProvisioningStepCgBuilder> selection) {
        return $_field("provisioningSteps", new CiRunnerCloudProvisioningStepCgBuilder(), selection);
    }

    /**
     * Steps used to provision a runner in the cloud.
     */
    public CiRunnerGoogleCloudProvisioningCgBuilder provisioningSteps(CiRunnerCloudProvisioningStepCgBuilder selection) {
        return $_field("provisioningSteps", selection);
    }

    /**
     * Steps used to provision a runner in the cloud.
     */
    public CiRunnerGoogleCloudProvisioningCgBuilder provisioningSteps(Consumer<CiRunnerCloudProvisioningStepCgBuilder> selection, Consumer<ProvisioningStepsArgs> options) {
        return $_field("provisioningSteps", new CiRunnerCloudProvisioningStepCgBuilder(), selection, new ProvisioningStepsArgs(), options);
    }

    /**
     * Steps used to provision a runner in the cloud.
     */
    public CiRunnerGoogleCloudProvisioningCgBuilder provisioningSteps(CiRunnerCloudProvisioningStepCgBuilder selection, Consumer<ProvisioningStepsArgs> options) {
        return $_field("provisioningSteps", selection, new ProvisioningStepsArgs(), options);
    }

    /**
     * Arguments of <code>provisioningSteps</code>. The required ones are always parameters of the method.
     */
    public static class ProvisioningStepsArgs extends CgFieldBuilder<ProvisioningStepsArgs> {

        public ProvisioningStepsArgs $_addAllArgs() {
            $_arg("ephemeralMachineType");
            $_arg("region");
            $_arg("runnerToken");
            $_arg("zone");
            return this;
        }

        /**
         * Name of the machine type to use for running jobs.
         */
        public ProvisioningStepsArgs ephemeralMachineType() {
            return $_arg("ephemeralMachineType");
        }

        /**
         * Name of the machine type to use for running jobs.
         */
        public ProvisioningStepsArgs ephemeralMachineType(Consumer<CgArgBuilder> options) {
            return $_arg("ephemeralMachineType", options);
        }

        /**
         * Name of the region to provision the runner in.
         */
        public ProvisioningStepsArgs region() {
            return $_arg("region");
        }

        /**
         * Name of the region to provision the runner in.
         */
        public ProvisioningStepsArgs region(Consumer<CgArgBuilder> options) {
            return $_arg("region", options);
        }

        /**
         * Authentication token of the runner.
         */
        public ProvisioningStepsArgs runnerToken() {
            return $_arg("runnerToken");
        }

        /**
         * Authentication token of the runner.
         */
        public ProvisioningStepsArgs runnerToken(Consumer<CgArgBuilder> options) {
            return $_arg("runnerToken", options);
        }

        /**
         * Name of the zone to provision the runner in.
         */
        public ProvisioningStepsArgs zone() {
            return $_arg("zone");
        }

        /**
         * Name of the zone to provision the runner in.
         */
        public ProvisioningStepsArgs zone(Consumer<CgArgBuilder> options) {
            return $_arg("zone", options);
        }
    }
}
