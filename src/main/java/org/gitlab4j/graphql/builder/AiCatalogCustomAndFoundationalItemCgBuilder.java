package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog item, which is either a custom or foundational item
 */
public class AiCatalogCustomAndFoundationalItemCgBuilder extends CgTypeBuilder<AiCatalogCustomAndFoundationalItemCgBuilder> {

    public AiCatalogCustomAndFoundationalItemCgBuilder() {
        super("AiCatalogCustomAndFoundationalItem");
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogAgent(Consumer<AiCatalogAgentCgBuilder> selection) {
        return $_on(new AiCatalogAgentCgBuilder(), selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogAgent(AiCatalogAgentCgBuilder selection) {
        return $_on(selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogFlow(Consumer<AiCatalogFlowCgBuilder> selection) {
        return $_on(new AiCatalogFlowCgBuilder(), selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogFlow(AiCatalogFlowCgBuilder selection) {
        return $_on(selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogSkill(Consumer<AiCatalogSkillCgBuilder> selection) {
        return $_on(new AiCatalogSkillCgBuilder(), selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogSkill(AiCatalogSkillCgBuilder selection) {
        return $_on(selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogThirdPartyFlow(Consumer<AiCatalogThirdPartyFlowCgBuilder> selection) {
        return $_on(new AiCatalogThirdPartyFlowCgBuilder(), selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiCatalogThirdPartyFlow(AiCatalogThirdPartyFlowCgBuilder selection) {
        return $_on(selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiFoundationalChatAgent(Consumer<AiFoundationalChatAgentCgBuilder> selection) {
        return $_on(new AiFoundationalChatAgentCgBuilder(), selection);
    }

    public AiCatalogCustomAndFoundationalItemCgBuilder $_onAiFoundationalChatAgent(AiFoundationalChatAgentCgBuilder selection) {
        return $_on(selection);
    }
}
