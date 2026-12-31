package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Secondary security feature information.
 */
public class SecondarySecurityFeatureCgBuilder extends CgTypeBuilder<SecondarySecurityFeatureCgBuilder> {

    public SecondarySecurityFeatureCgBuilder() {
        super("SecondarySecurityFeature");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecondarySecurityFeatureCgBuilder $_addAllFields() {
        $_field("configurationText");
        $_field("description");
        $_field("name");
        $_field("type");
        return this;
    }

    /**
     * Display text for configuring the secondary feature.
     */
    public SecondarySecurityFeatureCgBuilder configurationText() {
        return $_field("configurationText");
    }

    /**
     * Display text for configuring the secondary feature.
     */
    public SecondarySecurityFeatureCgBuilder configurationText(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configurationText", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of what the secondary feature does.
     */
    public SecondarySecurityFeatureCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of what the secondary feature does.
     */
    public SecondarySecurityFeatureCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the secondary feature.
     */
    public SecondarySecurityFeatureCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the secondary feature.
     */
    public SecondarySecurityFeatureCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type identifier for the secondary feature.
     */
    public SecondarySecurityFeatureCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type identifier for the secondary feature.
     */
    public SecondarySecurityFeatureCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
