package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab CI/CD configuration template.
 */
public class CiTemplateCgBuilder extends CgTypeBuilder<CiTemplateCgBuilder> {

    public CiTemplateCgBuilder() {
        super("CiTemplate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiTemplateCgBuilder $_addAllFields() {
        $_field("content");
        $_field("name");
        return this;
    }

    /**
     * Contents of the CI template.
     */
    public CiTemplateCgBuilder content() {
        return $_field("content");
    }

    /**
     * Contents of the CI template.
     */
    public CiTemplateCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the CI template.
     */
    public CiTemplateCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the CI template.
     */
    public CiTemplateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
