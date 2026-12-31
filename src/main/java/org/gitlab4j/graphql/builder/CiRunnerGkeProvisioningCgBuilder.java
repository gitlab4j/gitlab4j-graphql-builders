package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information used for GKE runner provisioning.
 */
public class CiRunnerGkeProvisioningCgBuilder extends CgTypeBuilder<CiRunnerGkeProvisioningCgBuilder> {

    public CiRunnerGkeProvisioningCgBuilder() {
        super("CiRunnerGkeProvisioning");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerGkeProvisioningCgBuilder $_addAllFields() {
        $_field("projectSetupShellScript");
        return this;
    }

    /**
     * Instructions for setting up a Google Cloud project.
     */
    public CiRunnerGkeProvisioningCgBuilder projectSetupShellScript() {
        return $_field("projectSetupShellScript");
    }

    /**
     * Instructions for setting up a Google Cloud project.
     */
    public CiRunnerGkeProvisioningCgBuilder projectSetupShellScript(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectSetupShellScript", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Steps used to provision a runner in GKE.
     */
    public CiRunnerGkeProvisioningCgBuilder provisioningSteps(Consumer<CiRunnerGkeProvisioningStepCgBuilder> selection) {
        return $_field("provisioningSteps", new CiRunnerGkeProvisioningStepCgBuilder(), selection);
    }

    /**
     * Steps used to provision a runner in GKE.
     */
    public CiRunnerGkeProvisioningCgBuilder provisioningSteps(CiRunnerGkeProvisioningStepCgBuilder selection) {
        return $_field("provisioningSteps", selection);
    }

    /**
     * Steps used to provision a runner in GKE.
     */
    public CiRunnerGkeProvisioningCgBuilder provisioningSteps(Consumer<CiRunnerGkeProvisioningStepCgBuilder> selection, Consumer<ProvisioningStepsArgs> options) {
        return $_field("provisioningSteps", new CiRunnerGkeProvisioningStepCgBuilder(), selection, new ProvisioningStepsArgs(), options);
    }

    /**
     * Steps used to provision a runner in GKE.
     */
    public CiRunnerGkeProvisioningCgBuilder provisioningSteps(CiRunnerGkeProvisioningStepCgBuilder selection, Consumer<ProvisioningStepsArgs> options) {
        return $_field("provisioningSteps", selection, new ProvisioningStepsArgs(), options);
    }

    /**
     * Arguments of <code>provisioningSteps</code>. The required ones are always parameters of the method.
     */
    public static class ProvisioningStepsArgs extends CgFieldBuilder<ProvisioningStepsArgs> {

        public ProvisioningStepsArgs $_addAllArgs() {
            $_arg("nodePools");
            $_arg("region");
            $_arg("runnerToken");
            $_arg("zone");
            return this;
        }

        /**
         * Configuration for the node pools of the runner.
         */
        public ProvisioningStepsArgs nodePools() {
            return $_arg("nodePools");
        }

        /**
         * Configuration for the node pools of the runner.
         */
        public ProvisioningStepsArgs nodePools(Consumer<GoogleCloudNodePoolCgBuilder> selection) {
            return $_arg("nodePools", new GoogleCloudNodePoolCgBuilder(), selection);
        }

        /**
         * Configuration for the node pools of the runner.
         */
        public ProvisioningStepsArgs nodePools(Consumer<GoogleCloudNodePoolCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("nodePools", new GoogleCloudNodePoolCgBuilder(), selection, options);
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
