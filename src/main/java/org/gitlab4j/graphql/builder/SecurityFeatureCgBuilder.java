package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Security feature information for a scan type.
 */
public class SecurityFeatureCgBuilder extends CgTypeBuilder<SecurityFeatureCgBuilder> {

    public SecurityFeatureCgBuilder() {
        super("SecurityFeature");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityFeatureCgBuilder $_addAllFields() {
        $_field("anchor");
        $_field("configurationHelpPath");
        $_field("description");
        $_field("helpPath");
        $_field("name");
        $_field("shortName");
        $_field("type");
        return this;
    }

    /**
     * Anchor link for the security feature.
     */
    public SecurityFeatureCgBuilder anchor() {
        return $_field("anchor");
    }

    /**
     * Anchor link for the security feature.
     */
    public SecurityFeatureCgBuilder anchor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("anchor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to configuration help documentation.
     */
    public SecurityFeatureCgBuilder configurationHelpPath() {
        return $_field("configurationHelpPath");
    }

    /**
     * Path to configuration help documentation.
     */
    public SecurityFeatureCgBuilder configurationHelpPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configurationHelpPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of what the security feature does.
     */
    public SecurityFeatureCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of what the security feature does.
     */
    public SecurityFeatureCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to help documentation for the security feature.
     */
    public SecurityFeatureCgBuilder helpPath() {
        return $_field("helpPath");
    }

    /**
     * Path to help documentation for the security feature.
     */
    public SecurityFeatureCgBuilder helpPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("helpPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full name of the security feature.
     */
    public SecurityFeatureCgBuilder name() {
        return $_field("name");
    }

    /**
     * Full name of the security feature.
     */
    public SecurityFeatureCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Secondary feature information.
     */
    public SecurityFeatureCgBuilder secondary(Consumer<SecondarySecurityFeatureCgBuilder> selection) {
        return $_field("secondary", new SecondarySecurityFeatureCgBuilder(), selection);
    }

    /**
     * Secondary feature information.
     */
    public SecurityFeatureCgBuilder secondary(SecondarySecurityFeatureCgBuilder selection) {
        return $_field("secondary", selection);
    }

    /**
     * Secondary feature information.
     */
    public SecurityFeatureCgBuilder secondary(Consumer<SecondarySecurityFeatureCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secondary", new SecondarySecurityFeatureCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Secondary feature information.
     */
    public SecurityFeatureCgBuilder secondary(SecondarySecurityFeatureCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secondary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Short name of the security feature.
     */
    public SecurityFeatureCgBuilder shortName() {
        return $_field("shortName");
    }

    /**
     * Short name of the security feature.
     */
    public SecurityFeatureCgBuilder shortName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shortName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type identifier for the security feature.
     */
    public SecurityFeatureCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type identifier for the security feature.
     */
    public SecurityFeatureCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
