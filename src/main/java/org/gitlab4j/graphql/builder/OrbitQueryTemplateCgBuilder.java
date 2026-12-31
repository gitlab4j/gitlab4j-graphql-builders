package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Named query that Orbit defines, rendered for the current user.
 */
public class OrbitQueryTemplateCgBuilder extends CgTypeBuilder<OrbitQueryTemplateCgBuilder> {

    public OrbitQueryTemplateCgBuilder() {
        super("OrbitQueryTemplate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitQueryTemplateCgBuilder $_addAllFields() {
        $_field("description");
        $_field("name");
        $_field("query");
        return this;
    }

    /**
     * Description of the query.
     */
    public OrbitQueryTemplateCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the query.
     */
    public OrbitQueryTemplateCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the query. Run it with `POST /api/v4/orbit/query/:name`.
     */
    public OrbitQueryTemplateCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the query. Run it with `POST /api/v4/orbit/query/:name`.
     */
    public OrbitQueryTemplateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GQL query text.
     */
    public OrbitQueryTemplateCgBuilder query() {
        return $_field("query");
    }

    /**
     * GQL query text.
     */
    public OrbitQueryTemplateCgBuilder query(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("query", new CgFieldBuilder.WithoutArgs(), options);
    }
}
