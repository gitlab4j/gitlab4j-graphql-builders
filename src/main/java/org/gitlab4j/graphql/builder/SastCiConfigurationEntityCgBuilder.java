package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an entity in SAST CI configuration
 */
public class SastCiConfigurationEntityCgBuilder extends CgTypeBuilder<SastCiConfigurationEntityCgBuilder> {

    public SastCiConfigurationEntityCgBuilder() {
        super("SastCiConfigurationEntity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SastCiConfigurationEntityCgBuilder $_addAllFields() {
        $_field("defaultValue");
        $_field("description");
        $_field("field");
        $_field("label");
        $_field("size");
        $_field("type");
        $_field("value");
        return this;
    }

    /**
     * Default value that is used if value is empty.
     */
    public SastCiConfigurationEntityCgBuilder defaultValue() {
        return $_field("defaultValue");
    }

    /**
     * Default value that is used if value is empty.
     */
    public SastCiConfigurationEntityCgBuilder defaultValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Entity description that is displayed on the form.
     */
    public SastCiConfigurationEntityCgBuilder description() {
        return $_field("description");
    }

    /**
     * Entity description that is displayed on the form.
     */
    public SastCiConfigurationEntityCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI keyword of entity.
     */
    public SastCiConfigurationEntityCgBuilder field() {
        return $_field("field");
    }

    /**
     * CI keyword of entity.
     */
    public SastCiConfigurationEntityCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label for entity used in the form.
     */
    public SastCiConfigurationEntityCgBuilder label() {
        return $_field("label");
    }

    /**
     * Label for entity used in the form.
     */
    public SastCiConfigurationEntityCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Different possible values of the field.
     */
    public SastCiConfigurationEntityCgBuilder options(Consumer<SastCiConfigurationOptionsEntityConnectionCgBuilder> selection) {
        return $_field("options", new SastCiConfigurationOptionsEntityConnectionCgBuilder(), selection);
    }

    /**
     * Different possible values of the field.
     */
    public SastCiConfigurationEntityCgBuilder options(SastCiConfigurationOptionsEntityConnectionCgBuilder selection) {
        return $_field("options", selection);
    }

    /**
     * Different possible values of the field.
     */
    public SastCiConfigurationEntityCgBuilder options(Consumer<SastCiConfigurationOptionsEntityConnectionCgBuilder> selection, Consumer<OptionsArgs> options) {
        return $_field("options", new SastCiConfigurationOptionsEntityConnectionCgBuilder(), selection, new OptionsArgs(), options);
    }

    /**
     * Different possible values of the field.
     */
    public SastCiConfigurationEntityCgBuilder options(SastCiConfigurationOptionsEntityConnectionCgBuilder selection, Consumer<OptionsArgs> options) {
        return $_field("options", selection, new OptionsArgs(), options);
    }

    /**
     * Size of the UI component.
     */
    public SastCiConfigurationEntityCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the UI component.
     */
    public SastCiConfigurationEntityCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the field value.
     */
    public SastCiConfigurationEntityCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the field value.
     */
    public SastCiConfigurationEntityCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current value of the entity.
     */
    public SastCiConfigurationEntityCgBuilder value() {
        return $_field("value");
    }

    /**
     * Current value of the entity.
     */
    public SastCiConfigurationEntityCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>options</code>. The required ones are always parameters of the method.
     */
    public static class OptionsArgs extends CgFieldBuilder<OptionsArgs> {

        public OptionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OptionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OptionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OptionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OptionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OptionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OptionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OptionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OptionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
