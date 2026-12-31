package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog built-in tool
 */
public class AiCatalogBuiltInToolCgBuilder extends CgTypeBuilder<AiCatalogBuiltInToolCgBuilder> {

    public AiCatalogBuiltInToolCgBuilder() {
        super("AiCatalogBuiltInTool");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogBuiltInToolCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("title");
        return this;
    }

    /**
     * Description of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the built-in tool.
     */
    public AiCatalogBuiltInToolCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
