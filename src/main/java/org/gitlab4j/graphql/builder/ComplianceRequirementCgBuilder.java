package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a ComplianceRequirement associated with a ComplianceFramework
 */
public class ComplianceRequirementCgBuilder extends CgTypeBuilder<ComplianceRequirementCgBuilder> {

    public ComplianceRequirementCgBuilder() {
        super("ComplianceRequirement");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceRequirementCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Compliance controls of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder complianceRequirementsControls(Consumer<ComplianceRequirementsControlConnectionCgBuilder> selection) {
        return $_field("complianceRequirementsControls", new ComplianceRequirementsControlConnectionCgBuilder(), selection);
    }

    /**
     * Compliance controls of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder complianceRequirementsControls(ComplianceRequirementsControlConnectionCgBuilder selection) {
        return $_field("complianceRequirementsControls", selection);
    }

    /**
     * Compliance controls of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder complianceRequirementsControls(Consumer<ComplianceRequirementsControlConnectionCgBuilder> selection, Consumer<ComplianceRequirementsControlsArgs> options) {
        return $_field("complianceRequirementsControls", new ComplianceRequirementsControlConnectionCgBuilder(), selection, new ComplianceRequirementsControlsArgs(), options);
    }

    /**
     * Compliance controls of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder complianceRequirementsControls(ComplianceRequirementsControlConnectionCgBuilder selection, Consumer<ComplianceRequirementsControlsArgs> options) {
        return $_field("complianceRequirementsControls", selection, new ComplianceRequirementsControlsArgs(), options);
    }

    /**
     * Description of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance framework associated with the requirement.
     */
    public ComplianceRequirementCgBuilder framework(Consumer<ComplianceFrameworkCgBuilder> selection) {
        return $_field("framework", new ComplianceFrameworkCgBuilder(), selection);
    }

    /**
     * Compliance framework associated with the requirement.
     */
    public ComplianceRequirementCgBuilder framework(ComplianceFrameworkCgBuilder selection) {
        return $_field("framework", selection);
    }

    /**
     * Compliance framework associated with the requirement.
     */
    public ComplianceRequirementCgBuilder framework(Consumer<ComplianceFrameworkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("framework", new ComplianceFrameworkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance framework associated with the requirement.
     */
    public ComplianceRequirementCgBuilder framework(ComplianceFrameworkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("framework", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance requirement ID.
     */
    public ComplianceRequirementCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance requirement ID.
     */
    public ComplianceRequirementCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the compliance requirement.
     */
    public ComplianceRequirementCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>complianceRequirementsControls</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceRequirementsControlsArgs extends CgFieldBuilder<ComplianceRequirementsControlsArgs> {

        public ComplianceRequirementsControlsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceRequirementsControlsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceRequirementsControlsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceRequirementsControlsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceRequirementsControlsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceRequirementsControlsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceRequirementsControlsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceRequirementsControlsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceRequirementsControlsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
