package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Security context for an ASCP component
 */
public class AscpSecurityContextCgBuilder extends CgTypeBuilder<AscpSecurityContextCgBuilder> {

    public AscpSecurityContextCgBuilder() {
        super("AscpSecurityContext");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AscpSecurityContextCgBuilder $_addAllFields() {
        $_field("authenticationModel");
        $_field("authorizationModel");
        $_field("dataSensitivity");
        $_field("id");
        $_field("securityBoundary");
        $_field("summary");
        return this;
    }

    /**
     * How users authenticate to the component.
     */
    public AscpSecurityContextCgBuilder authenticationModel() {
        return $_field("authenticationModel");
    }

    /**
     * How users authenticate to the component.
     */
    public AscpSecurityContextCgBuilder authenticationModel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authenticationModel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How access is controlled for the component.
     */
    public AscpSecurityContextCgBuilder authorizationModel() {
        return $_field("authorizationModel");
    }

    /**
     * How access is controlled for the component.
     */
    public AscpSecurityContextCgBuilder authorizationModel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorizationModel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Types of sensitive data handled by the component.
     */
    public AscpSecurityContextCgBuilder dataSensitivity() {
        return $_field("dataSensitivity");
    }

    /**
     * Types of sensitive data handled by the component.
     */
    public AscpSecurityContextCgBuilder dataSensitivity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataSensitivity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the security context.
     */
    public AscpSecurityContextCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the security context.
     */
    public AscpSecurityContextCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan when the security context was generated.
     */
    public AscpSecurityContextCgBuilder scan(Consumer<AscpScanCgBuilder> selection) {
        return $_field("scan", new AscpScanCgBuilder(), selection);
    }

    /**
     * Scan when the security context was generated.
     */
    public AscpSecurityContextCgBuilder scan(AscpScanCgBuilder selection) {
        return $_field("scan", selection);
    }

    /**
     * Scan when the security context was generated.
     */
    public AscpSecurityContextCgBuilder scan(Consumer<AscpScanCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scan", new AscpScanCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan when the security context was generated.
     */
    public AscpSecurityContextCgBuilder scan(AscpScanCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scan", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security boundaries the component sits on.
     */
    public AscpSecurityContextCgBuilder securityBoundary() {
        return $_field("securityBoundary");
    }

    /**
     * Security boundaries the component sits on.
     */
    public AscpSecurityContextCgBuilder securityBoundary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityBoundary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security guidelines for the context.
     */
    public AscpSecurityContextCgBuilder securityGuidelines(Consumer<AscpSecurityGuidelineConnectionCgBuilder> selection) {
        return $_field("securityGuidelines", new AscpSecurityGuidelineConnectionCgBuilder(), selection);
    }

    /**
     * Security guidelines for the context.
     */
    public AscpSecurityContextCgBuilder securityGuidelines(AscpSecurityGuidelineConnectionCgBuilder selection) {
        return $_field("securityGuidelines", selection);
    }

    /**
     * Security guidelines for the context.
     */
    public AscpSecurityContextCgBuilder securityGuidelines(Consumer<AscpSecurityGuidelineConnectionCgBuilder> selection, Consumer<SecurityGuidelinesArgs> options) {
        return $_field("securityGuidelines", new AscpSecurityGuidelineConnectionCgBuilder(), selection, new SecurityGuidelinesArgs(), options);
    }

    /**
     * Security guidelines for the context.
     */
    public AscpSecurityContextCgBuilder securityGuidelines(AscpSecurityGuidelineConnectionCgBuilder selection, Consumer<SecurityGuidelinesArgs> options) {
        return $_field("securityGuidelines", selection, new SecurityGuidelinesArgs(), options);
    }

    /**
     * High-level threat model summary.
     */
    public AscpSecurityContextCgBuilder summary() {
        return $_field("summary");
    }

    /**
     * High-level threat model summary.
     */
    public AscpSecurityContextCgBuilder summary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>securityGuidelines</code>. The required ones are always parameters of the method.
     */
    public static class SecurityGuidelinesArgs extends CgFieldBuilder<SecurityGuidelinesArgs> {

        public SecurityGuidelinesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityGuidelinesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityGuidelinesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityGuidelinesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityGuidelinesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityGuidelinesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityGuidelinesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityGuidelinesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityGuidelinesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
