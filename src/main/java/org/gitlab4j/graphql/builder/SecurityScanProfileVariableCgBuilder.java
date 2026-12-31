package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A configuration variable that a scan profile of a given type can set.
 */
public class SecurityScanProfileVariableCgBuilder extends CgTypeBuilder<SecurityScanProfileVariableCgBuilder> {

    public SecurityScanProfileVariableCgBuilder() {
        super("SecurityScanProfileVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityScanProfileVariableCgBuilder $_addAllFields() {
        $_field("envVar");
        $_field("key");
        return this;
    }

    /**
     * CI/CD variable the configuration field is passed to the scan as.
     */
    public SecurityScanProfileVariableCgBuilder envVar() {
        return $_field("envVar");
    }

    /**
     * CI/CD variable the configuration field is passed to the scan as.
     */
    public SecurityScanProfileVariableCgBuilder envVar(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("envVar", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the configuration field, as used in the scan profile configuration input.
     */
    public SecurityScanProfileVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the configuration field, as used in the scan profile configuration input.
     */
    public SecurityScanProfileVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }
}
