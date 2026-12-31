package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A logical component of a project identified by ASCP security scanning
 */
public class AscpComponentCgBuilder extends CgTypeBuilder<AscpComponentCgBuilder> {

    public AscpComponentCgBuilder() {
        super("AscpComponent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AscpComponentCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("expectedUserBehavior");
        $_field("id");
        $_field("subDirectory");
        $_field("title");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp when the component was created.
     */
    public AscpComponentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the component was created.
     */
    public AscpComponentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Components the component depends on.
     */
    public AscpComponentCgBuilder dependencies(Consumer<AscpComponentConnectionCgBuilder> selection) {
        return $_field("dependencies", new AscpComponentConnectionCgBuilder(), selection);
    }

    /**
     * Components the component depends on.
     */
    public AscpComponentCgBuilder dependencies(AscpComponentConnectionCgBuilder selection) {
        return $_field("dependencies", selection);
    }

    /**
     * Components the component depends on.
     */
    public AscpComponentCgBuilder dependencies(Consumer<AscpComponentConnectionCgBuilder> selection, Consumer<DependenciesArgs> options) {
        return $_field("dependencies", new AscpComponentConnectionCgBuilder(), selection, new DependenciesArgs(), options);
    }

    /**
     * Components the component depends on.
     */
    public AscpComponentCgBuilder dependencies(AscpComponentConnectionCgBuilder selection, Consumer<DependenciesArgs> options) {
        return $_field("dependencies", selection, new DependenciesArgs(), options);
    }

    /**
     * Description of the component.
     */
    public AscpComponentCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the component.
     */
    public AscpComponentCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expected user behavior for the component.
     */
    public AscpComponentCgBuilder expectedUserBehavior() {
        return $_field("expectedUserBehavior");
    }

    /**
     * Expected user behavior for the component.
     */
    public AscpComponentCgBuilder expectedUserBehavior(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expectedUserBehavior", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the component.
     */
    public AscpComponentCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the component.
     */
    public AscpComponentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan when the component was identified.
     */
    public AscpComponentCgBuilder scan(Consumer<AscpScanCgBuilder> selection) {
        return $_field("scan", new AscpScanCgBuilder(), selection);
    }

    /**
     * Scan when the component was identified.
     */
    public AscpComponentCgBuilder scan(AscpScanCgBuilder selection) {
        return $_field("scan", selection);
    }

    /**
     * Scan when the component was identified.
     */
    public AscpComponentCgBuilder scan(Consumer<AscpScanCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scan", new AscpScanCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan when the component was identified.
     */
    public AscpComponentCgBuilder scan(AscpScanCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scan", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security context for the component.
     */
    public AscpComponentCgBuilder securityContext(Consumer<AscpSecurityContextCgBuilder> selection) {
        return $_field("securityContext", new AscpSecurityContextCgBuilder(), selection);
    }

    /**
     * Security context for the component.
     */
    public AscpComponentCgBuilder securityContext(AscpSecurityContextCgBuilder selection) {
        return $_field("securityContext", selection);
    }

    /**
     * Security context for the component.
     */
    public AscpComponentCgBuilder securityContext(Consumer<AscpSecurityContextCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityContext", new AscpSecurityContextCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security context for the component.
     */
    public AscpComponentCgBuilder securityContext(AscpSecurityContextCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityContext", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sub-directory containing the component.
     */
    public AscpComponentCgBuilder subDirectory() {
        return $_field("subDirectory");
    }

    /**
     * Sub-directory containing the component.
     */
    public AscpComponentCgBuilder subDirectory(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subDirectory", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the component.
     */
    public AscpComponentCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the component.
     */
    public AscpComponentCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the component was last updated.
     */
    public AscpComponentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the component was last updated.
     */
    public AscpComponentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>dependencies</code>. The required ones are always parameters of the method.
     */
    public static class DependenciesArgs extends CgFieldBuilder<DependenciesArgs> {

        public DependenciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependenciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependenciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependenciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependenciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependenciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependenciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependenciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependenciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
