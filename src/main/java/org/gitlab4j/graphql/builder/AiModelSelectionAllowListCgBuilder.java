package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Model selection allowlist for an AI feature
 */
public class AiModelSelectionAllowListCgBuilder extends CgTypeBuilder<AiModelSelectionAllowListCgBuilder> {

    public AiModelSelectionAllowListCgBuilder() {
        super("AiModelSelectionAllowList");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiModelSelectionAllowListCgBuilder $_addAllFields() {
        $_field("enabled");
        return this;
    }

    /**
     * Whether the model selection allowlist is enabled for the feature.
     */
    public AiModelSelectionAllowListCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether the model selection allowlist is enabled for the feature.
     */
    public AiModelSelectionAllowListCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All GitLab-managed models offered for the feature with their effective allowlist state. Includes both allowed and disallowed models so callers can render a complete allowlist UI.
     */
    public AiModelSelectionAllowListCgBuilder models(Consumer<AiModelSelectionAllowListModelConnectionCgBuilder> selection) {
        return $_field("models", new AiModelSelectionAllowListModelConnectionCgBuilder(), selection);
    }

    /**
     * All GitLab-managed models offered for the feature with their effective allowlist state. Includes both allowed and disallowed models so callers can render a complete allowlist UI.
     */
    public AiModelSelectionAllowListCgBuilder models(AiModelSelectionAllowListModelConnectionCgBuilder selection) {
        return $_field("models", selection);
    }

    /**
     * All GitLab-managed models offered for the feature with their effective allowlist state. Includes both allowed and disallowed models so callers can render a complete allowlist UI.
     */
    public AiModelSelectionAllowListCgBuilder models(Consumer<AiModelSelectionAllowListModelConnectionCgBuilder> selection, Consumer<ModelsArgs> options) {
        return $_field("models", new AiModelSelectionAllowListModelConnectionCgBuilder(), selection, new ModelsArgs(), options);
    }

    /**
     * All GitLab-managed models offered for the feature with their effective allowlist state. Includes both allowed and disallowed models so callers can render a complete allowlist UI.
     */
    public AiModelSelectionAllowListCgBuilder models(AiModelSelectionAllowListModelConnectionCgBuilder selection, Consumer<ModelsArgs> options) {
        return $_field("models", selection, new ModelsArgs(), options);
    }

    /**
     * Arguments of <code>models</code>. The required ones are always parameters of the method.
     */
    public static class ModelsArgs extends CgFieldBuilder<ModelsArgs> {

        public ModelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ModelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ModelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ModelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ModelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ModelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ModelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ModelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ModelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
