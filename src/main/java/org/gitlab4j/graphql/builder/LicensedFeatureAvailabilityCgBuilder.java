package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the availability of a licensed feature for a namespace or project.
 */
public class LicensedFeatureAvailabilityCgBuilder extends CgTypeBuilder<LicensedFeatureAvailabilityCgBuilder> {

    public LicensedFeatureAvailabilityCgBuilder() {
        super("LicensedFeatureAvailability");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LicensedFeatureAvailabilityCgBuilder $_addAllFields() {
        $_field("available");
        $_field("requiredPlan");
        return this;
    }

    /**
     * Whether the feature is available on the current plan.
     */
    public LicensedFeatureAvailabilityCgBuilder available() {
        return $_field("available");
    }

    /**
     * Whether the feature is available on the current plan.
     */
    public LicensedFeatureAvailabilityCgBuilder available(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("available", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The minimum plan required to access this feature. Returns null if the required plan cannot be determined.
     */
    public LicensedFeatureAvailabilityCgBuilder requiredPlan() {
        return $_field("requiredPlan");
    }

    /**
     * The minimum plan required to access this feature. Returns null if the required plan cannot be determined.
     */
    public LicensedFeatureAvailabilityCgBuilder requiredPlan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requiredPlan", new CgFieldBuilder.WithoutArgs(), options);
    }
}
