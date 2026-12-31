package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the YAML definitions for audit events defined in `ee/config/audit_events/types/&lt;event-type-name&gt;.yml` and `config/audit_events/types/&lt;event-type-name&gt;.yml`.
 */
public class AuditEventDefinitionCgBuilder extends CgTypeBuilder<AuditEventDefinitionCgBuilder> {

    public AuditEventDefinitionCgBuilder() {
        super("AuditEventDefinition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventDefinitionCgBuilder $_addAllFields() {
        $_field("description");
        $_field("featureCategory");
        $_field("introducedByIssue");
        $_field("introducedByMr");
        $_field("milestone");
        $_field("name");
        $_field("savedToDatabase");
        $_field("streamed");
        return this;
    }

    /**
     * Description of what action the audit event tracks.
     */
    public AuditEventDefinitionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of what action the audit event tracks.
     */
    public AuditEventDefinitionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Feature category associated with the event.
     */
    public AuditEventDefinitionCgBuilder featureCategory() {
        return $_field("featureCategory");
    }

    /**
     * Feature category associated with the event.
     */
    public AuditEventDefinitionCgBuilder featureCategory(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featureCategory", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Link to the issue introducing the event. For olderaudit events, it can be a commit URL rather than amerge request URL.
     */
    public AuditEventDefinitionCgBuilder introducedByIssue() {
        return $_field("introducedByIssue");
    }

    /**
     * Link to the issue introducing the event. For olderaudit events, it can be a commit URL rather than amerge request URL.
     */
    public AuditEventDefinitionCgBuilder introducedByIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("introducedByIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Link to the merge request introducing the event. Forolder audit events, it can be a commit URL rather thana merge request URL.
     */
    public AuditEventDefinitionCgBuilder introducedByMr() {
        return $_field("introducedByMr");
    }

    /**
     * Link to the merge request introducing the event. Forolder audit events, it can be a commit URL rather thana merge request URL.
     */
    public AuditEventDefinitionCgBuilder introducedByMr(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("introducedByMr", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone the event was introduced in.
     */
    public AuditEventDefinitionCgBuilder milestone() {
        return $_field("milestone");
    }

    /**
     * Milestone the event was introduced in.
     */
    public AuditEventDefinitionCgBuilder milestone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Key name of the audit event.
     */
    public AuditEventDefinitionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Key name of the audit event.
     */
    public AuditEventDefinitionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the event is saved to PostgreSQL database.
     */
    public AuditEventDefinitionCgBuilder savedToDatabase() {
        return $_field("savedToDatabase");
    }

    /**
     * Indicates if the event is saved to PostgreSQL database.
     */
    public AuditEventDefinitionCgBuilder savedToDatabase(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("savedToDatabase", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the event is streamed to an external destination.
     */
    public AuditEventDefinitionCgBuilder streamed() {
        return $_field("streamed");
    }

    /**
     * Indicates if the event is streamed to an external destination.
     */
    public AuditEventDefinitionCgBuilder streamed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("streamed", new CgFieldBuilder.WithoutArgs(), options);
    }
}
