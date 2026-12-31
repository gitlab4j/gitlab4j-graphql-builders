package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents generic policy violation information.
 */
public class PolicyViolationInfoCgBuilder extends CgTypeBuilder<PolicyViolationInfoCgBuilder> {

    public PolicyViolationInfoCgBuilder() {
        super("PolicyViolationInfo");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyViolationInfoCgBuilder $_addAllFields() {
        $_field("dismissed");
        $_field("enforcementType");
        $_field("name");
        $_field("reportType");
        $_field("securityPolicyId");
        $_field("status");
        return this;
    }

    /**
     * Represents if a warn mode policy violation was dismissed.
     */
    public PolicyViolationInfoCgBuilder dismissed() {
        return $_field("dismissed");
    }

    /**
     * Represents if a warn mode policy violation was dismissed.
     */
    public PolicyViolationInfoCgBuilder dismissed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dismissed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the enforcement type of the violated policy.
     */
    public PolicyViolationInfoCgBuilder enforcementType() {
        return $_field("enforcementType");
    }

    /**
     * Represents the enforcement type of the violated policy.
     */
    public PolicyViolationInfoCgBuilder enforcementType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enforcementType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the name of the violated policy.
     */
    public PolicyViolationInfoCgBuilder name() {
        return $_field("name");
    }

    /**
     * Represents the name of the violated policy.
     */
    public PolicyViolationInfoCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the report type.
     */
    public PolicyViolationInfoCgBuilder reportType() {
        return $_field("reportType");
    }

    /**
     * Represents the report type.
     */
    public PolicyViolationInfoCgBuilder reportType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the violated security policy id.
     */
    public PolicyViolationInfoCgBuilder securityPolicyId() {
        return $_field("securityPolicyId");
    }

    /**
     * Represents the violated security policy id.
     */
    public PolicyViolationInfoCgBuilder securityPolicyId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the status of the violated policy.
     */
    public PolicyViolationInfoCgBuilder status() {
        return $_field("status");
    }

    /**
     * Represents the status of the violated policy.
     */
    public PolicyViolationInfoCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
