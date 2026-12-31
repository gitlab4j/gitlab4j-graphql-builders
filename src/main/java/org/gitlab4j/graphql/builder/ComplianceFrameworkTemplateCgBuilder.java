package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a compliance framework template that can be used to create a compliance framework.
 */
public class ComplianceFrameworkTemplateCgBuilder extends CgTypeBuilder<ComplianceFrameworkTemplateCgBuilder> {

    public ComplianceFrameworkTemplateCgBuilder() {
        super("ComplianceFrameworkTemplate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkTemplateCgBuilder $_addAllFields() {
        $_field("color");
        $_field("description");
        $_field("id");
        $_field("json");
        $_field("name");
        $_field("templateVersion");
        return this;
    }

    /**
     * Hexadecimal representation of the template's label color.
     */
    public ComplianceFrameworkTemplateCgBuilder color() {
        return $_field("color");
    }

    /**
     * Hexadecimal representation of the template's label color.
     */
    public ComplianceFrameworkTemplateCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the compliance framework template.
     */
    public ComplianceFrameworkTemplateCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the compliance framework template.
     */
    public ComplianceFrameworkTemplateCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique identifier of the template.
     */
    public ComplianceFrameworkTemplateCgBuilder id() {
        return $_field("id");
    }

    /**
     * Unique identifier of the template.
     */
    public ComplianceFrameworkTemplateCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full JSON representation of the compliance framework template.
     */
    public ComplianceFrameworkTemplateCgBuilder json() {
        return $_field("json");
    }

    /**
     * Full JSON representation of the compliance framework template.
     */
    public ComplianceFrameworkTemplateCgBuilder json(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("json", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the compliance framework template.
     */
    public ComplianceFrameworkTemplateCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the compliance framework template.
     */
    public ComplianceFrameworkTemplateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the template.
     */
    public ComplianceFrameworkTemplateCgBuilder templateVersion() {
        return $_field("templateVersion");
    }

    /**
     * Version of the template.
     */
    public ComplianceFrameworkTemplateCgBuilder templateVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("templateVersion", new CgFieldBuilder.WithoutArgs(), options);
    }
}
