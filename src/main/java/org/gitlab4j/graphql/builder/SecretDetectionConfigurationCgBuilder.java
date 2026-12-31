package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Configuration for a secret detection scan profile.
 */
public class SecretDetectionConfigurationCgBuilder extends CgTypeBuilder<SecretDetectionConfigurationCgBuilder> {

    public SecretDetectionConfigurationCgBuilder() {
        super("SecretDetectionConfiguration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecretDetectionConfigurationCgBuilder $_addAllFields() {
        $_field("excludedPaths");
        $_field("historicScan");
        $_field("imageSuffix");
        $_field("logOptions");
        $_field("rulesetGitReference");
        $_field("secureAnalyzersPrefix");
        return this;
    }

    /**
     * Glob paths excluded from the scan.
     */
    public SecretDetectionConfigurationCgBuilder excludedPaths() {
        return $_field("excludedPaths");
    }

    /**
     * Glob paths excluded from the scan.
     */
    public SecretDetectionConfigurationCgBuilder excludedPaths(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludedPaths", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether to scan the full Git history instead of only the current state.
     */
    public SecretDetectionConfigurationCgBuilder historicScan() {
        return $_field("historicScan");
    }

    /**
     * Indicates whether to scan the full Git history instead of only the current state.
     */
    public SecretDetectionConfigurationCgBuilder historicScan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("historicScan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suffix appended to the analyzer image name.
     */
    public SecretDetectionConfigurationCgBuilder imageSuffix() {
        return $_field("imageSuffix");
    }

    /**
     * Suffix appended to the analyzer image name.
     */
    public SecretDetectionConfigurationCgBuilder imageSuffix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imageSuffix", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Options passed to git log to control the commit range scanned.
     */
    public SecretDetectionConfigurationCgBuilder logOptions() {
        return $_field("logOptions");
    }

    /**
     * Options passed to git log to control the commit range scanned.
     */
    public SecretDetectionConfigurationCgBuilder logOptions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("logOptions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git reference of the remote ruleset configuration to use.
     */
    public SecretDetectionConfigurationCgBuilder rulesetGitReference() {
        return $_field("rulesetGitReference");
    }

    /**
     * Git reference of the remote ruleset configuration to use.
     */
    public SecretDetectionConfigurationCgBuilder rulesetGitReference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rulesetGitReference", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled.
     */
    public SecretDetectionConfigurationCgBuilder secureAnalyzersPrefix() {
        return $_field("secureAnalyzersPrefix");
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled.
     */
    public SecretDetectionConfigurationCgBuilder secureAnalyzersPrefix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secureAnalyzersPrefix", new CgFieldBuilder.WithoutArgs(), options);
    }
}
