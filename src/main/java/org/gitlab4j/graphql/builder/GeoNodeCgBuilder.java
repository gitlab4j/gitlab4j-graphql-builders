package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GeoNodeCgBuilder extends CgTypeBuilder<GeoNodeCgBuilder> {

    public GeoNodeCgBuilder() {
        super("GeoNode");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GeoNodeCgBuilder $_addAllFields() {
        $_field("checksumMismatchReportThreshold");
        $_field("checksumMismatchSelfHealCooldownMinutes");
        $_field("containerRepositoriesMaxCapacity");
        $_field("enabled");
        $_field("filesMaxCapacity");
        $_field("id");
        $_field("internalUrl");
        $_field("minimumReverificationInterval");
        $_field("name");
        $_field("primary");
        $_field("reposMaxCapacity");
        $_field("selectiveSyncShards");
        $_field("selectiveSyncType");
        $_field("syncObjectStorage");
        $_field("url");
        $_field("verificationMaxCapacity");
        return this;
    }

    /**
     * Find Abuse Report Upload registries on this Geo node. Ignored if `geo_abuse_report_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder abuseReportUploadRegistries(Consumer<AbuseReportUploadRegistryConnectionCgBuilder> selection) {
        return $_field("abuseReportUploadRegistries", new AbuseReportUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Abuse Report Upload registries on this Geo node. Ignored if `geo_abuse_report_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder abuseReportUploadRegistries(AbuseReportUploadRegistryConnectionCgBuilder selection) {
        return $_field("abuseReportUploadRegistries", selection);
    }

    /**
     * Find Abuse Report Upload registries on this Geo node. Ignored if `geo_abuse_report_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder abuseReportUploadRegistries(Consumer<AbuseReportUploadRegistryConnectionCgBuilder> selection, Consumer<AbuseReportUploadRegistriesArgs> options) {
        return $_field("abuseReportUploadRegistries", new AbuseReportUploadRegistryConnectionCgBuilder(), selection, new AbuseReportUploadRegistriesArgs(), options);
    }

    /**
     * Find Abuse Report Upload registries on this Geo node. Ignored if `geo_abuse_report_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder abuseReportUploadRegistries(AbuseReportUploadRegistryConnectionCgBuilder selection, Consumer<AbuseReportUploadRegistriesArgs> options) {
        return $_field("abuseReportUploadRegistries", selection, new AbuseReportUploadRegistriesArgs(), options);
    }

    /**
     * Find Achievement Upload registries on this Geo node. Ignored if `geo_achievement_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder achievementUploadRegistries(Consumer<AchievementUploadRegistryConnectionCgBuilder> selection) {
        return $_field("achievementUploadRegistries", new AchievementUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Achievement Upload registries on this Geo node. Ignored if `geo_achievement_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder achievementUploadRegistries(AchievementUploadRegistryConnectionCgBuilder selection) {
        return $_field("achievementUploadRegistries", selection);
    }

    /**
     * Find Achievement Upload registries on this Geo node. Ignored if `geo_achievement_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder achievementUploadRegistries(Consumer<AchievementUploadRegistryConnectionCgBuilder> selection, Consumer<AchievementUploadRegistriesArgs> options) {
        return $_field("achievementUploadRegistries", new AchievementUploadRegistryConnectionCgBuilder(), selection, new AchievementUploadRegistriesArgs(), options);
    }

    /**
     * Find Achievement Upload registries on this Geo node. Ignored if `geo_achievement_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder achievementUploadRegistries(AchievementUploadRegistryConnectionCgBuilder selection, Consumer<AchievementUploadRegistriesArgs> options) {
        return $_field("achievementUploadRegistries", selection, new AchievementUploadRegistriesArgs(), options);
    }

    /**
     * Find AI Vectorizable File Upload registries on this Geo node. Ignored if `geo_ai_vectorizable_file_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder aiVectorizableFileUploadRegistries(Consumer<AiVectorizableFileUploadRegistryConnectionCgBuilder> selection) {
        return $_field("aiVectorizableFileUploadRegistries", new AiVectorizableFileUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find AI Vectorizable File Upload registries on this Geo node. Ignored if `geo_ai_vectorizable_file_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder aiVectorizableFileUploadRegistries(AiVectorizableFileUploadRegistryConnectionCgBuilder selection) {
        return $_field("aiVectorizableFileUploadRegistries", selection);
    }

    /**
     * Find AI Vectorizable File Upload registries on this Geo node. Ignored if `geo_ai_vectorizable_file_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder aiVectorizableFileUploadRegistries(Consumer<AiVectorizableFileUploadRegistryConnectionCgBuilder> selection, Consumer<AiVectorizableFileUploadRegistriesArgs> options) {
        return $_field("aiVectorizableFileUploadRegistries", new AiVectorizableFileUploadRegistryConnectionCgBuilder(), selection, new AiVectorizableFileUploadRegistriesArgs(), options);
    }

    /**
     * Find AI Vectorizable File Upload registries on this Geo node. Ignored if `geo_ai_vectorizable_file_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder aiVectorizableFileUploadRegistries(AiVectorizableFileUploadRegistryConnectionCgBuilder selection, Consumer<AiVectorizableFileUploadRegistriesArgs> options) {
        return $_field("aiVectorizableFileUploadRegistries", selection, new AiVectorizableFileUploadRegistriesArgs(), options);
    }

    /**
     * Find Alert Management Metric Image Upload registries on this Geo node. Ignored if `geo_alert_management_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder alertManagementMetricImageUploadRegistries(Consumer<AlertManagementMetricImageUploadRegistryConnectionCgBuilder> selection) {
        return $_field("alertManagementMetricImageUploadRegistries", new AlertManagementMetricImageUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Alert Management Metric Image Upload registries on this Geo node. Ignored if `geo_alert_management_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder alertManagementMetricImageUploadRegistries(AlertManagementMetricImageUploadRegistryConnectionCgBuilder selection) {
        return $_field("alertManagementMetricImageUploadRegistries", selection);
    }

    /**
     * Find Alert Management Metric Image Upload registries on this Geo node. Ignored if `geo_alert_management_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder alertManagementMetricImageUploadRegistries(Consumer<AlertManagementMetricImageUploadRegistryConnectionCgBuilder> selection, Consumer<AlertManagementMetricImageUploadRegistriesArgs> options) {
        return $_field("alertManagementMetricImageUploadRegistries", new AlertManagementMetricImageUploadRegistryConnectionCgBuilder(), selection, new AlertManagementMetricImageUploadRegistriesArgs(), options);
    }

    /**
     * Find Alert Management Metric Image Upload registries on this Geo node. Ignored if `geo_alert_management_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder alertManagementMetricImageUploadRegistries(AlertManagementMetricImageUploadRegistryConnectionCgBuilder selection, Consumer<AlertManagementMetricImageUploadRegistriesArgs> options) {
        return $_field("alertManagementMetricImageUploadRegistries", selection, new AlertManagementMetricImageUploadRegistriesArgs(), options);
    }

    /**
     * Find Appearance Upload registries on this Geo node. Ignored if `geo_appearance_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder appearanceUploadRegistries(Consumer<AppearanceUploadRegistryConnectionCgBuilder> selection) {
        return $_field("appearanceUploadRegistries", new AppearanceUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Appearance Upload registries on this Geo node. Ignored if `geo_appearance_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder appearanceUploadRegistries(AppearanceUploadRegistryConnectionCgBuilder selection) {
        return $_field("appearanceUploadRegistries", selection);
    }

    /**
     * Find Appearance Upload registries on this Geo node. Ignored if `geo_appearance_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder appearanceUploadRegistries(Consumer<AppearanceUploadRegistryConnectionCgBuilder> selection, Consumer<AppearanceUploadRegistriesArgs> options) {
        return $_field("appearanceUploadRegistries", new AppearanceUploadRegistryConnectionCgBuilder(), selection, new AppearanceUploadRegistriesArgs(), options);
    }

    /**
     * Find Appearance Upload registries on this Geo node. Ignored if `geo_appearance_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder appearanceUploadRegistries(AppearanceUploadRegistryConnectionCgBuilder selection, Consumer<AppearanceUploadRegistriesArgs> options) {
        return $_field("appearanceUploadRegistries", selection, new AppearanceUploadRegistriesArgs(), options);
    }

    /**
     * Find bulk import/export archive upload registries on this Geo node. Ignored if `geo_bulk_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder bulkImportExportUploadUploadRegistries(Consumer<BulkImportExportUploadUploadRegistryConnectionCgBuilder> selection) {
        return $_field("bulkImportExportUploadUploadRegistries", new BulkImportExportUploadUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find bulk import/export archive upload registries on this Geo node. Ignored if `geo_bulk_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder bulkImportExportUploadUploadRegistries(BulkImportExportUploadUploadRegistryConnectionCgBuilder selection) {
        return $_field("bulkImportExportUploadUploadRegistries", selection);
    }

    /**
     * Find bulk import/export archive upload registries on this Geo node. Ignored if `geo_bulk_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder bulkImportExportUploadUploadRegistries(Consumer<BulkImportExportUploadUploadRegistryConnectionCgBuilder> selection, Consumer<BulkImportExportUploadUploadRegistriesArgs> options) {
        return $_field("bulkImportExportUploadUploadRegistries", new BulkImportExportUploadUploadRegistryConnectionCgBuilder(), selection, new BulkImportExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * Find bulk import/export archive upload registries on this Geo node. Ignored if `geo_bulk_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder bulkImportExportUploadUploadRegistries(BulkImportExportUploadUploadRegistryConnectionCgBuilder selection, Consumer<BulkImportExportUploadUploadRegistriesArgs> options) {
        return $_field("bulkImportExportUploadUploadRegistries", selection, new BulkImportExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * Number of consecutive checksum mismatches on a secondary before it reports the resource to the primary for self-heal re-verification.
     */
    public GeoNodeCgBuilder checksumMismatchReportThreshold() {
        return $_field("checksumMismatchReportThreshold");
    }

    /**
     * Number of consecutive checksum mismatches on a secondary before it reports the resource to the primary for self-heal re-verification.
     */
    public GeoNodeCgBuilder checksumMismatchReportThreshold(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatchReportThreshold", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum time (in minutes) between self-heal re-verification triggers for the same resource on the primary.
     */
    public GeoNodeCgBuilder checksumMismatchSelfHealCooldownMinutes() {
        return $_field("checksumMismatchSelfHealCooldownMinutes");
    }

    /**
     * Minimum time (in minutes) between self-heal re-verification triggers for the same resource on the primary.
     */
    public GeoNodeCgBuilder checksumMismatchSelfHealCooldownMinutes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatchSelfHealCooldownMinutes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find Ci Secure File registries on this Geo node
     */
    public GeoNodeCgBuilder ciSecureFileRegistries(Consumer<CiSecureFileRegistryConnectionCgBuilder> selection) {
        return $_field("ciSecureFileRegistries", new CiSecureFileRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Ci Secure File registries on this Geo node
     */
    public GeoNodeCgBuilder ciSecureFileRegistries(CiSecureFileRegistryConnectionCgBuilder selection) {
        return $_field("ciSecureFileRegistries", selection);
    }

    /**
     * Find Ci Secure File registries on this Geo node
     */
    public GeoNodeCgBuilder ciSecureFileRegistries(Consumer<CiSecureFileRegistryConnectionCgBuilder> selection, Consumer<CiSecureFileRegistriesArgs> options) {
        return $_field("ciSecureFileRegistries", new CiSecureFileRegistryConnectionCgBuilder(), selection, new CiSecureFileRegistriesArgs(), options);
    }

    /**
     * Find Ci Secure File registries on this Geo node
     */
    public GeoNodeCgBuilder ciSecureFileRegistries(CiSecureFileRegistryConnectionCgBuilder selection, Consumer<CiSecureFileRegistriesArgs> options) {
        return $_field("ciSecureFileRegistries", selection, new CiSecureFileRegistriesArgs(), options);
    }

    /**
     * Maximum concurrency of container repository sync for the secondary node.
     */
    public GeoNodeCgBuilder containerRepositoriesMaxCapacity() {
        return $_field("containerRepositoriesMaxCapacity");
    }

    /**
     * Maximum concurrency of container repository sync for the secondary node.
     */
    public GeoNodeCgBuilder containerRepositoriesMaxCapacity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRepositoriesMaxCapacity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find Container Repository registries on this Geo node.
     */
    public GeoNodeCgBuilder containerRepositoryRegistries(Consumer<ContainerRepositoryRegistryConnectionCgBuilder> selection) {
        return $_field("containerRepositoryRegistries", new ContainerRepositoryRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Container Repository registries on this Geo node.
     */
    public GeoNodeCgBuilder containerRepositoryRegistries(ContainerRepositoryRegistryConnectionCgBuilder selection) {
        return $_field("containerRepositoryRegistries", selection);
    }

    /**
     * Find Container Repository registries on this Geo node.
     */
    public GeoNodeCgBuilder containerRepositoryRegistries(Consumer<ContainerRepositoryRegistryConnectionCgBuilder> selection, Consumer<ContainerRepositoryRegistriesArgs> options) {
        return $_field("containerRepositoryRegistries", new ContainerRepositoryRegistryConnectionCgBuilder(), selection, new ContainerRepositoryRegistriesArgs(), options);
    }

    /**
     * Find Container Repository registries on this Geo node.
     */
    public GeoNodeCgBuilder containerRepositoryRegistries(ContainerRepositoryRegistryConnectionCgBuilder selection, Consumer<ContainerRepositoryRegistriesArgs> options) {
        return $_field("containerRepositoryRegistries", selection, new ContainerRepositoryRegistriesArgs(), options);
    }

    /**
     * Find Dependency List Export Part Upload registries on this Geo node. Ignored if `geo_dependency_list_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportPartUploadRegistries(Consumer<DependencyListExportPartUploadRegistryConnectionCgBuilder> selection) {
        return $_field("dependencyListExportPartUploadRegistries", new DependencyListExportPartUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Dependency List Export Part Upload registries on this Geo node. Ignored if `geo_dependency_list_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportPartUploadRegistries(DependencyListExportPartUploadRegistryConnectionCgBuilder selection) {
        return $_field("dependencyListExportPartUploadRegistries", selection);
    }

    /**
     * Find Dependency List Export Part Upload registries on this Geo node. Ignored if `geo_dependency_list_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportPartUploadRegistries(Consumer<DependencyListExportPartUploadRegistryConnectionCgBuilder> selection, Consumer<DependencyListExportPartUploadRegistriesArgs> options) {
        return $_field("dependencyListExportPartUploadRegistries", new DependencyListExportPartUploadRegistryConnectionCgBuilder(), selection, new DependencyListExportPartUploadRegistriesArgs(), options);
    }

    /**
     * Find Dependency List Export Part Upload registries on this Geo node. Ignored if `geo_dependency_list_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportPartUploadRegistries(DependencyListExportPartUploadRegistryConnectionCgBuilder selection, Consumer<DependencyListExportPartUploadRegistriesArgs> options) {
        return $_field("dependencyListExportPartUploadRegistries", selection, new DependencyListExportPartUploadRegistriesArgs(), options);
    }

    /**
     * Find Dependency List Export Upload registries on this Geo node. Ignored if `geo_dependency_list_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportUploadRegistries(Consumer<DependencyListExportUploadRegistryConnectionCgBuilder> selection) {
        return $_field("dependencyListExportUploadRegistries", new DependencyListExportUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Dependency List Export Upload registries on this Geo node. Ignored if `geo_dependency_list_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportUploadRegistries(DependencyListExportUploadRegistryConnectionCgBuilder selection) {
        return $_field("dependencyListExportUploadRegistries", selection);
    }

    /**
     * Find Dependency List Export Upload registries on this Geo node. Ignored if `geo_dependency_list_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportUploadRegistries(Consumer<DependencyListExportUploadRegistryConnectionCgBuilder> selection, Consumer<DependencyListExportUploadRegistriesArgs> options) {
        return $_field("dependencyListExportUploadRegistries", new DependencyListExportUploadRegistryConnectionCgBuilder(), selection, new DependencyListExportUploadRegistriesArgs(), options);
    }

    /**
     * Find Dependency List Export Upload registries on this Geo node. Ignored if `geo_dependency_list_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyListExportUploadRegistries(DependencyListExportUploadRegistryConnectionCgBuilder selection, Consumer<DependencyListExportUploadRegistriesArgs> options) {
        return $_field("dependencyListExportUploadRegistries", selection, new DependencyListExportUploadRegistriesArgs(), options);
    }

    /**
     * Find Dependency Proxy Blob registries on this Geo node. Introduced in GitLab 15.6: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyProxyBlobRegistries(Consumer<DependencyProxyBlobRegistryConnectionCgBuilder> selection) {
        return $_field("dependencyProxyBlobRegistries", new DependencyProxyBlobRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Dependency Proxy Blob registries on this Geo node. Introduced in GitLab 15.6: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyProxyBlobRegistries(DependencyProxyBlobRegistryConnectionCgBuilder selection) {
        return $_field("dependencyProxyBlobRegistries", selection);
    }

    /**
     * Find Dependency Proxy Blob registries on this Geo node. Introduced in GitLab 15.6: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyProxyBlobRegistries(Consumer<DependencyProxyBlobRegistryConnectionCgBuilder> selection, Consumer<DependencyProxyBlobRegistriesArgs> options) {
        return $_field("dependencyProxyBlobRegistries", new DependencyProxyBlobRegistryConnectionCgBuilder(), selection, new DependencyProxyBlobRegistriesArgs(), options);
    }

    /**
     * Find Dependency Proxy Blob registries on this Geo node. Introduced in GitLab 15.6: Status: Experiment.
     */
    public GeoNodeCgBuilder dependencyProxyBlobRegistries(DependencyProxyBlobRegistryConnectionCgBuilder selection, Consumer<DependencyProxyBlobRegistriesArgs> options) {
        return $_field("dependencyProxyBlobRegistries", selection, new DependencyProxyBlobRegistriesArgs(), options);
    }

    /**
     * Find Dependency Proxy Manifest registries on this Geo node.
     */
    public GeoNodeCgBuilder dependencyProxyManifestRegistries(Consumer<DependencyProxyManifestRegistryConnectionCgBuilder> selection) {
        return $_field("dependencyProxyManifestRegistries", new DependencyProxyManifestRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Dependency Proxy Manifest registries on this Geo node.
     */
    public GeoNodeCgBuilder dependencyProxyManifestRegistries(DependencyProxyManifestRegistryConnectionCgBuilder selection) {
        return $_field("dependencyProxyManifestRegistries", selection);
    }

    /**
     * Find Dependency Proxy Manifest registries on this Geo node.
     */
    public GeoNodeCgBuilder dependencyProxyManifestRegistries(Consumer<DependencyProxyManifestRegistryConnectionCgBuilder> selection, Consumer<DependencyProxyManifestRegistriesArgs> options) {
        return $_field("dependencyProxyManifestRegistries", new DependencyProxyManifestRegistryConnectionCgBuilder(), selection, new DependencyProxyManifestRegistriesArgs(), options);
    }

    /**
     * Find Dependency Proxy Manifest registries on this Geo node.
     */
    public GeoNodeCgBuilder dependencyProxyManifestRegistries(DependencyProxyManifestRegistryConnectionCgBuilder selection, Consumer<DependencyProxyManifestRegistriesArgs> options) {
        return $_field("dependencyProxyManifestRegistries", selection, new DependencyProxyManifestRegistriesArgs(), options);
    }

    /**
     * Find Design Management Action Upload registries on this Geo node. Ignored if `geo_design_management_action_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementActionUploadRegistries(Consumer<DesignManagementActionUploadRegistryConnectionCgBuilder> selection) {
        return $_field("designManagementActionUploadRegistries", new DesignManagementActionUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Design Management Action Upload registries on this Geo node. Ignored if `geo_design_management_action_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementActionUploadRegistries(DesignManagementActionUploadRegistryConnectionCgBuilder selection) {
        return $_field("designManagementActionUploadRegistries", selection);
    }

    /**
     * Find Design Management Action Upload registries on this Geo node. Ignored if `geo_design_management_action_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementActionUploadRegistries(Consumer<DesignManagementActionUploadRegistryConnectionCgBuilder> selection, Consumer<DesignManagementActionUploadRegistriesArgs> options) {
        return $_field("designManagementActionUploadRegistries", new DesignManagementActionUploadRegistryConnectionCgBuilder(), selection, new DesignManagementActionUploadRegistriesArgs(), options);
    }

    /**
     * Find Design Management Action Upload registries on this Geo node. Ignored if `geo_design_management_action_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementActionUploadRegistries(DesignManagementActionUploadRegistryConnectionCgBuilder selection, Consumer<DesignManagementActionUploadRegistriesArgs> options) {
        return $_field("designManagementActionUploadRegistries", selection, new DesignManagementActionUploadRegistriesArgs(), options);
    }

    /**
     * Find Design Management Repository registries on this Geo node. Introduced in GitLab 16.1: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementRepositoryRegistries(Consumer<DesignManagementRepositoryRegistryConnectionCgBuilder> selection) {
        return $_field("designManagementRepositoryRegistries", new DesignManagementRepositoryRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Design Management Repository registries on this Geo node. Introduced in GitLab 16.1: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementRepositoryRegistries(DesignManagementRepositoryRegistryConnectionCgBuilder selection) {
        return $_field("designManagementRepositoryRegistries", selection);
    }

    /**
     * Find Design Management Repository registries on this Geo node. Introduced in GitLab 16.1: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementRepositoryRegistries(Consumer<DesignManagementRepositoryRegistryConnectionCgBuilder> selection, Consumer<DesignManagementRepositoryRegistriesArgs> options) {
        return $_field("designManagementRepositoryRegistries", new DesignManagementRepositoryRegistryConnectionCgBuilder(), selection, new DesignManagementRepositoryRegistriesArgs(), options);
    }

    /**
     * Find Design Management Repository registries on this Geo node. Introduced in GitLab 16.1: Status: Experiment.
     */
    public GeoNodeCgBuilder designManagementRepositoryRegistries(DesignManagementRepositoryRegistryConnectionCgBuilder selection, Consumer<DesignManagementRepositoryRegistriesArgs> options) {
        return $_field("designManagementRepositoryRegistries", selection, new DesignManagementRepositoryRegistriesArgs(), options);
    }

    /**
     * Indicates whether the Geo node is enabled.
     */
    public GeoNodeCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the Geo node is enabled.
     */
    public GeoNodeCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum concurrency of LFS/attachment backfill for the secondary node.
     */
    public GeoNodeCgBuilder filesMaxCapacity() {
        return $_field("filesMaxCapacity");
    }

    /**
     * Maximum concurrency of LFS/attachment backfill for the secondary node.
     */
    public GeoNodeCgBuilder filesMaxCapacity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filesMaxCapacity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find Group Upload registries on this Geo node. Ignored if `geo_group_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder groupUploadRegistries(Consumer<GroupUploadRegistryConnectionCgBuilder> selection) {
        return $_field("groupUploadRegistries", new GroupUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Group Upload registries on this Geo node. Ignored if `geo_group_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder groupUploadRegistries(GroupUploadRegistryConnectionCgBuilder selection) {
        return $_field("groupUploadRegistries", selection);
    }

    /**
     * Find Group Upload registries on this Geo node. Ignored if `geo_group_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder groupUploadRegistries(Consumer<GroupUploadRegistryConnectionCgBuilder> selection, Consumer<GroupUploadRegistriesArgs> options) {
        return $_field("groupUploadRegistries", new GroupUploadRegistryConnectionCgBuilder(), selection, new GroupUploadRegistriesArgs(), options);
    }

    /**
     * Find Group Upload registries on this Geo node. Ignored if `geo_group_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder groupUploadRegistries(GroupUploadRegistryConnectionCgBuilder selection, Consumer<GroupUploadRegistriesArgs> options) {
        return $_field("groupUploadRegistries", selection, new GroupUploadRegistriesArgs(), options);
    }

    /**
     * Find group wiki repository registries on this Geo node.
     */
    public GeoNodeCgBuilder groupWikiRepositoryRegistries(Consumer<GroupWikiRepositoryRegistryConnectionCgBuilder> selection) {
        return $_field("groupWikiRepositoryRegistries", new GroupWikiRepositoryRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find group wiki repository registries on this Geo node.
     */
    public GeoNodeCgBuilder groupWikiRepositoryRegistries(GroupWikiRepositoryRegistryConnectionCgBuilder selection) {
        return $_field("groupWikiRepositoryRegistries", selection);
    }

    /**
     * Find group wiki repository registries on this Geo node.
     */
    public GeoNodeCgBuilder groupWikiRepositoryRegistries(Consumer<GroupWikiRepositoryRegistryConnectionCgBuilder> selection, Consumer<GroupWikiRepositoryRegistriesArgs> options) {
        return $_field("groupWikiRepositoryRegistries", new GroupWikiRepositoryRegistryConnectionCgBuilder(), selection, new GroupWikiRepositoryRegistriesArgs(), options);
    }

    /**
     * Find group wiki repository registries on this Geo node.
     */
    public GeoNodeCgBuilder groupWikiRepositoryRegistries(GroupWikiRepositoryRegistryConnectionCgBuilder selection, Consumer<GroupWikiRepositoryRegistriesArgs> options) {
        return $_field("groupWikiRepositoryRegistries", selection, new GroupWikiRepositoryRegistriesArgs(), options);
    }

    /**
     * ID of the GeoNode.
     */
    public GeoNodeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the GeoNode.
     */
    public GeoNodeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find import/export archive upload registries on this Geo node. Ignored if `geo_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder importExportUploadUploadRegistries(Consumer<ImportExportUploadUploadRegistryConnectionCgBuilder> selection) {
        return $_field("importExportUploadUploadRegistries", new ImportExportUploadUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find import/export archive upload registries on this Geo node. Ignored if `geo_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder importExportUploadUploadRegistries(ImportExportUploadUploadRegistryConnectionCgBuilder selection) {
        return $_field("importExportUploadUploadRegistries", selection);
    }

    /**
     * Find import/export archive upload registries on this Geo node. Ignored if `geo_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder importExportUploadUploadRegistries(Consumer<ImportExportUploadUploadRegistryConnectionCgBuilder> selection, Consumer<ImportExportUploadUploadRegistriesArgs> options) {
        return $_field("importExportUploadUploadRegistries", new ImportExportUploadUploadRegistryConnectionCgBuilder(), selection, new ImportExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * Find import/export archive upload registries on this Geo node. Ignored if `geo_import_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder importExportUploadUploadRegistries(ImportExportUploadUploadRegistryConnectionCgBuilder selection, Consumer<ImportExportUploadUploadRegistriesArgs> options) {
        return $_field("importExportUploadUploadRegistries", selection, new ImportExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * URL defined on the primary node secondary nodes should use to contact it.
     */
    public GeoNodeCgBuilder internalUrl() {
        return $_field("internalUrl");
    }

    /**
     * URL defined on the primary node secondary nodes should use to contact it.
     */
    public GeoNodeCgBuilder internalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("internalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find Issuable Metric Image Upload registries on this Geo node. Ignored if `geo_issuable_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder issuableMetricImageUploadRegistries(Consumer<IssuableMetricImageUploadRegistryConnectionCgBuilder> selection) {
        return $_field("issuableMetricImageUploadRegistries", new IssuableMetricImageUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Issuable Metric Image Upload registries on this Geo node. Ignored if `geo_issuable_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder issuableMetricImageUploadRegistries(IssuableMetricImageUploadRegistryConnectionCgBuilder selection) {
        return $_field("issuableMetricImageUploadRegistries", selection);
    }

    /**
     * Find Issuable Metric Image Upload registries on this Geo node. Ignored if `geo_issuable_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder issuableMetricImageUploadRegistries(Consumer<IssuableMetricImageUploadRegistryConnectionCgBuilder> selection, Consumer<IssuableMetricImageUploadRegistriesArgs> options) {
        return $_field("issuableMetricImageUploadRegistries", new IssuableMetricImageUploadRegistryConnectionCgBuilder(), selection, new IssuableMetricImageUploadRegistriesArgs(), options);
    }

    /**
     * Find Issuable Metric Image Upload registries on this Geo node. Ignored if `geo_issuable_metric_image_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder issuableMetricImageUploadRegistries(IssuableMetricImageUploadRegistryConnectionCgBuilder selection, Consumer<IssuableMetricImageUploadRegistriesArgs> options) {
        return $_field("issuableMetricImageUploadRegistries", selection, new IssuableMetricImageUploadRegistriesArgs(), options);
    }

    /**
     * Find Job Artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder jobArtifactRegistries(Consumer<JobArtifactRegistryConnectionCgBuilder> selection) {
        return $_field("jobArtifactRegistries", new JobArtifactRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Job Artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder jobArtifactRegistries(JobArtifactRegistryConnectionCgBuilder selection) {
        return $_field("jobArtifactRegistries", selection);
    }

    /**
     * Find Job Artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder jobArtifactRegistries(Consumer<JobArtifactRegistryConnectionCgBuilder> selection, Consumer<JobArtifactRegistriesArgs> options) {
        return $_field("jobArtifactRegistries", new JobArtifactRegistryConnectionCgBuilder(), selection, new JobArtifactRegistriesArgs(), options);
    }

    /**
     * Find Job Artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder jobArtifactRegistries(JobArtifactRegistryConnectionCgBuilder selection, Consumer<JobArtifactRegistriesArgs> options) {
        return $_field("jobArtifactRegistries", selection, new JobArtifactRegistriesArgs(), options);
    }

    /**
     * Find LFS object registries on this Geo node.
     */
    public GeoNodeCgBuilder lfsObjectRegistries(Consumer<LfsObjectRegistryConnectionCgBuilder> selection) {
        return $_field("lfsObjectRegistries", new LfsObjectRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find LFS object registries on this Geo node.
     */
    public GeoNodeCgBuilder lfsObjectRegistries(LfsObjectRegistryConnectionCgBuilder selection) {
        return $_field("lfsObjectRegistries", selection);
    }

    /**
     * Find LFS object registries on this Geo node.
     */
    public GeoNodeCgBuilder lfsObjectRegistries(Consumer<LfsObjectRegistryConnectionCgBuilder> selection, Consumer<LfsObjectRegistriesArgs> options) {
        return $_field("lfsObjectRegistries", new LfsObjectRegistryConnectionCgBuilder(), selection, new LfsObjectRegistriesArgs(), options);
    }

    /**
     * Find LFS object registries on this Geo node.
     */
    public GeoNodeCgBuilder lfsObjectRegistries(LfsObjectRegistryConnectionCgBuilder selection, Consumer<LfsObjectRegistriesArgs> options) {
        return $_field("lfsObjectRegistries", selection, new LfsObjectRegistriesArgs(), options);
    }

    /**
     * Find merge request diff registries on this Geo node.
     */
    public GeoNodeCgBuilder mergeRequestDiffRegistries(Consumer<MergeRequestDiffRegistryConnectionCgBuilder> selection) {
        return $_field("mergeRequestDiffRegistries", new MergeRequestDiffRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find merge request diff registries on this Geo node.
     */
    public GeoNodeCgBuilder mergeRequestDiffRegistries(MergeRequestDiffRegistryConnectionCgBuilder selection) {
        return $_field("mergeRequestDiffRegistries", selection);
    }

    /**
     * Find merge request diff registries on this Geo node.
     */
    public GeoNodeCgBuilder mergeRequestDiffRegistries(Consumer<MergeRequestDiffRegistryConnectionCgBuilder> selection, Consumer<MergeRequestDiffRegistriesArgs> options) {
        return $_field("mergeRequestDiffRegistries", new MergeRequestDiffRegistryConnectionCgBuilder(), selection, new MergeRequestDiffRegistriesArgs(), options);
    }

    /**
     * Find merge request diff registries on this Geo node.
     */
    public GeoNodeCgBuilder mergeRequestDiffRegistries(MergeRequestDiffRegistryConnectionCgBuilder selection, Consumer<MergeRequestDiffRegistriesArgs> options) {
        return $_field("mergeRequestDiffRegistries", selection, new MergeRequestDiffRegistriesArgs(), options);
    }

    /**
     * Interval (in days) in which the repository verification is valid. After expiry, it is reverted.
     */
    public GeoNodeCgBuilder minimumReverificationInterval() {
        return $_field("minimumReverificationInterval");
    }

    /**
     * Interval (in days) in which the repository verification is valid. After expiry, it is reverted.
     */
    public GeoNodeCgBuilder minimumReverificationInterval(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumReverificationInterval", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique identifier for the Geo node.
     */
    public GeoNodeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Unique identifier for the Geo node.
     */
    public GeoNodeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find Organization Detail Upload registries on this Geo node. Ignored if `geo_organization_detail_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder organizationDetailUploadRegistries(Consumer<OrganizationDetailUploadRegistryConnectionCgBuilder> selection) {
        return $_field("organizationDetailUploadRegistries", new OrganizationDetailUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Organization Detail Upload registries on this Geo node. Ignored if `geo_organization_detail_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder organizationDetailUploadRegistries(OrganizationDetailUploadRegistryConnectionCgBuilder selection) {
        return $_field("organizationDetailUploadRegistries", selection);
    }

    /**
     * Find Organization Detail Upload registries on this Geo node. Ignored if `geo_organization_detail_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder organizationDetailUploadRegistries(Consumer<OrganizationDetailUploadRegistryConnectionCgBuilder> selection, Consumer<OrganizationDetailUploadRegistriesArgs> options) {
        return $_field("organizationDetailUploadRegistries", new OrganizationDetailUploadRegistryConnectionCgBuilder(), selection, new OrganizationDetailUploadRegistriesArgs(), options);
    }

    /**
     * Find Organization Detail Upload registries on this Geo node. Ignored if `geo_organization_detail_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder organizationDetailUploadRegistries(OrganizationDetailUploadRegistryConnectionCgBuilder selection, Consumer<OrganizationDetailUploadRegistriesArgs> options) {
        return $_field("organizationDetailUploadRegistries", selection, new OrganizationDetailUploadRegistriesArgs(), options);
    }

    /**
     * Package file registries of the GeoNode.
     */
    public GeoNodeCgBuilder packageFileRegistries(Consumer<PackageFileRegistryConnectionCgBuilder> selection) {
        return $_field("packageFileRegistries", new PackageFileRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Package file registries of the GeoNode.
     */
    public GeoNodeCgBuilder packageFileRegistries(PackageFileRegistryConnectionCgBuilder selection) {
        return $_field("packageFileRegistries", selection);
    }

    /**
     * Package file registries of the GeoNode.
     */
    public GeoNodeCgBuilder packageFileRegistries(Consumer<PackageFileRegistryConnectionCgBuilder> selection, Consumer<PackageFileRegistriesArgs> options) {
        return $_field("packageFileRegistries", new PackageFileRegistryConnectionCgBuilder(), selection, new PackageFileRegistriesArgs(), options);
    }

    /**
     * Package file registries of the GeoNode.
     */
    public GeoNodeCgBuilder packageFileRegistries(PackageFileRegistryConnectionCgBuilder selection, Consumer<PackageFileRegistriesArgs> options) {
        return $_field("packageFileRegistries", selection, new PackageFileRegistriesArgs(), options);
    }

    /**
     * Find Debian Project Component File registries on this Geo node. Ignored if `geo_packages_debian_project_component_file_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder packagesDebianProjectComponentFileRegistries(Consumer<PackagesDebianProjectComponentFileRegistryConnectionCgBuilder> selection) {
        return $_field("packagesDebianProjectComponentFileRegistries", new PackagesDebianProjectComponentFileRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Debian Project Component File registries on this Geo node. Ignored if `geo_packages_debian_project_component_file_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder packagesDebianProjectComponentFileRegistries(PackagesDebianProjectComponentFileRegistryConnectionCgBuilder selection) {
        return $_field("packagesDebianProjectComponentFileRegistries", selection);
    }

    /**
     * Find Debian Project Component File registries on this Geo node. Ignored if `geo_packages_debian_project_component_file_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder packagesDebianProjectComponentFileRegistries(Consumer<PackagesDebianProjectComponentFileRegistryConnectionCgBuilder> selection, Consumer<PackagesDebianProjectComponentFileRegistriesArgs> options) {
        return $_field("packagesDebianProjectComponentFileRegistries", new PackagesDebianProjectComponentFileRegistryConnectionCgBuilder(), selection, new PackagesDebianProjectComponentFileRegistriesArgs(), options);
    }

    /**
     * Find Debian Project Component File registries on this Geo node. Ignored if `geo_packages_debian_project_component_file_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder packagesDebianProjectComponentFileRegistries(PackagesDebianProjectComponentFileRegistryConnectionCgBuilder selection, Consumer<PackagesDebianProjectComponentFileRegistriesArgs> options) {
        return $_field("packagesDebianProjectComponentFileRegistries", selection, new PackagesDebianProjectComponentFileRegistriesArgs(), options);
    }

    /**
     * Find Helm Metadata Cache registries on this Geo node. Ignored if `geo_packages_helm_metadata_cache_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesHelmMetadataCacheRegistries(Consumer<PackagesHelmMetadataCacheRegistryConnectionCgBuilder> selection) {
        return $_field("packagesHelmMetadataCacheRegistries", new PackagesHelmMetadataCacheRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Helm Metadata Cache registries on this Geo node. Ignored if `geo_packages_helm_metadata_cache_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesHelmMetadataCacheRegistries(PackagesHelmMetadataCacheRegistryConnectionCgBuilder selection) {
        return $_field("packagesHelmMetadataCacheRegistries", selection);
    }

    /**
     * Find Helm Metadata Cache registries on this Geo node. Ignored if `geo_packages_helm_metadata_cache_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesHelmMetadataCacheRegistries(Consumer<PackagesHelmMetadataCacheRegistryConnectionCgBuilder> selection, Consumer<PackagesHelmMetadataCacheRegistriesArgs> options) {
        return $_field("packagesHelmMetadataCacheRegistries", new PackagesHelmMetadataCacheRegistryConnectionCgBuilder(), selection, new PackagesHelmMetadataCacheRegistriesArgs(), options);
    }

    /**
     * Find Helm Metadata Cache registries on this Geo node. Ignored if `geo_packages_helm_metadata_cache_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesHelmMetadataCacheRegistries(PackagesHelmMetadataCacheRegistryConnectionCgBuilder selection, Consumer<PackagesHelmMetadataCacheRegistriesArgs> options) {
        return $_field("packagesHelmMetadataCacheRegistries", selection, new PackagesHelmMetadataCacheRegistriesArgs(), options);
    }

    /**
     * Find Packages::Nuget::Symbols registries on this Geo node. Ignored if `geo_packages_nuget_symbol_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesNugetSymbolRegistries(Consumer<PackagesNugetSymbolRegistryConnectionCgBuilder> selection) {
        return $_field("packagesNugetSymbolRegistries", new PackagesNugetSymbolRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Packages::Nuget::Symbols registries on this Geo node. Ignored if `geo_packages_nuget_symbol_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesNugetSymbolRegistries(PackagesNugetSymbolRegistryConnectionCgBuilder selection) {
        return $_field("packagesNugetSymbolRegistries", selection);
    }

    /**
     * Find Packages::Nuget::Symbols registries on this Geo node. Ignored if `geo_packages_nuget_symbol_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesNugetSymbolRegistries(Consumer<PackagesNugetSymbolRegistryConnectionCgBuilder> selection, Consumer<PackagesNugetSymbolRegistriesArgs> options) {
        return $_field("packagesNugetSymbolRegistries", new PackagesNugetSymbolRegistryConnectionCgBuilder(), selection, new PackagesNugetSymbolRegistriesArgs(), options);
    }

    /**
     * Find Packages::Nuget::Symbols registries on this Geo node. Ignored if `geo_packages_nuget_symbol_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder packagesNugetSymbolRegistries(PackagesNugetSymbolRegistryConnectionCgBuilder selection, Consumer<PackagesNugetSymbolRegistriesArgs> options) {
        return $_field("packagesNugetSymbolRegistries", selection, new PackagesNugetSymbolRegistriesArgs(), options);
    }

    /**
     * Find Pages Deployment registries on this Geo node
     */
    public GeoNodeCgBuilder pagesDeploymentRegistries(Consumer<PagesDeploymentRegistryConnectionCgBuilder> selection) {
        return $_field("pagesDeploymentRegistries", new PagesDeploymentRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Pages Deployment registries on this Geo node
     */
    public GeoNodeCgBuilder pagesDeploymentRegistries(PagesDeploymentRegistryConnectionCgBuilder selection) {
        return $_field("pagesDeploymentRegistries", selection);
    }

    /**
     * Find Pages Deployment registries on this Geo node
     */
    public GeoNodeCgBuilder pagesDeploymentRegistries(Consumer<PagesDeploymentRegistryConnectionCgBuilder> selection, Consumer<PagesDeploymentRegistriesArgs> options) {
        return $_field("pagesDeploymentRegistries", new PagesDeploymentRegistryConnectionCgBuilder(), selection, new PagesDeploymentRegistriesArgs(), options);
    }

    /**
     * Find Pages Deployment registries on this Geo node
     */
    public GeoNodeCgBuilder pagesDeploymentRegistries(PagesDeploymentRegistryConnectionCgBuilder selection, Consumer<PagesDeploymentRegistriesArgs> options) {
        return $_field("pagesDeploymentRegistries", selection, new PagesDeploymentRegistriesArgs(), options);
    }

    /**
     * Find Personal Snippet Upload registries on this Geo node. Ignored if `geo_personal_snippet_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder personalSnippetUploadRegistries(Consumer<PersonalSnippetUploadRegistryConnectionCgBuilder> selection) {
        return $_field("personalSnippetUploadRegistries", new PersonalSnippetUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Personal Snippet Upload registries on this Geo node. Ignored if `geo_personal_snippet_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder personalSnippetUploadRegistries(PersonalSnippetUploadRegistryConnectionCgBuilder selection) {
        return $_field("personalSnippetUploadRegistries", selection);
    }

    /**
     * Find Personal Snippet Upload registries on this Geo node. Ignored if `geo_personal_snippet_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder personalSnippetUploadRegistries(Consumer<PersonalSnippetUploadRegistryConnectionCgBuilder> selection, Consumer<PersonalSnippetUploadRegistriesArgs> options) {
        return $_field("personalSnippetUploadRegistries", new PersonalSnippetUploadRegistryConnectionCgBuilder(), selection, new PersonalSnippetUploadRegistriesArgs(), options);
    }

    /**
     * Find Personal Snippet Upload registries on this Geo node. Ignored if `geo_personal_snippet_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder personalSnippetUploadRegistries(PersonalSnippetUploadRegistryConnectionCgBuilder selection, Consumer<PersonalSnippetUploadRegistriesArgs> options) {
        return $_field("personalSnippetUploadRegistries", selection, new PersonalSnippetUploadRegistriesArgs(), options);
    }

    /**
     * Find pipeline artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder pipelineArtifactRegistries(Consumer<PipelineArtifactRegistryConnectionCgBuilder> selection) {
        return $_field("pipelineArtifactRegistries", new PipelineArtifactRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find pipeline artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder pipelineArtifactRegistries(PipelineArtifactRegistryConnectionCgBuilder selection) {
        return $_field("pipelineArtifactRegistries", selection);
    }

    /**
     * Find pipeline artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder pipelineArtifactRegistries(Consumer<PipelineArtifactRegistryConnectionCgBuilder> selection, Consumer<PipelineArtifactRegistriesArgs> options) {
        return $_field("pipelineArtifactRegistries", new PipelineArtifactRegistryConnectionCgBuilder(), selection, new PipelineArtifactRegistriesArgs(), options);
    }

    /**
     * Find pipeline artifact registries on this Geo node.
     */
    public GeoNodeCgBuilder pipelineArtifactRegistries(PipelineArtifactRegistryConnectionCgBuilder selection, Consumer<PipelineArtifactRegistriesArgs> options) {
        return $_field("pipelineArtifactRegistries", selection, new PipelineArtifactRegistriesArgs(), options);
    }

    /**
     * Indicates whether the Geo node is the primary.
     */
    public GeoNodeCgBuilder primary() {
        return $_field("primary");
    }

    /**
     * Indicates whether the Geo node is the primary.
     */
    public GeoNodeCgBuilder primary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("primary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find Relation Export File Upload registries on this Geo node. Ignored if `geo_project_import_export_relation_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder projectImportExportRelationExportUploadUploadRegistries(Consumer<ProjectImportExportRelationExportUploadUploadRegistryConnectionCgBuilder> selection) {
        return $_field("projectImportExportRelationExportUploadUploadRegistries", new ProjectImportExportRelationExportUploadUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Relation Export File Upload registries on this Geo node. Ignored if `geo_project_import_export_relation_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder projectImportExportRelationExportUploadUploadRegistries(ProjectImportExportRelationExportUploadUploadRegistryConnectionCgBuilder selection) {
        return $_field("projectImportExportRelationExportUploadUploadRegistries", selection);
    }

    /**
     * Find Relation Export File Upload registries on this Geo node. Ignored if `geo_project_import_export_relation_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder projectImportExportRelationExportUploadUploadRegistries(Consumer<ProjectImportExportRelationExportUploadUploadRegistryConnectionCgBuilder> selection, Consumer<ProjectImportExportRelationExportUploadUploadRegistriesArgs> options) {
        return $_field("projectImportExportRelationExportUploadUploadRegistries", new ProjectImportExportRelationExportUploadUploadRegistryConnectionCgBuilder(), selection, new ProjectImportExportRelationExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * Find Relation Export File Upload registries on this Geo node. Ignored if `geo_project_import_export_relation_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder projectImportExportRelationExportUploadUploadRegistries(ProjectImportExportRelationExportUploadUploadRegistryConnectionCgBuilder selection, Consumer<ProjectImportExportRelationExportUploadUploadRegistriesArgs> options) {
        return $_field("projectImportExportRelationExportUploadUploadRegistries", selection, new ProjectImportExportRelationExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * Find Project registries on this Geo node. Ignored if `geo_project_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectRepositoryRegistries(Consumer<ProjectRepositoryRegistryConnectionCgBuilder> selection) {
        return $_field("projectRepositoryRegistries", new ProjectRepositoryRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Project registries on this Geo node. Ignored if `geo_project_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectRepositoryRegistries(ProjectRepositoryRegistryConnectionCgBuilder selection) {
        return $_field("projectRepositoryRegistries", selection);
    }

    /**
     * Find Project registries on this Geo node. Ignored if `geo_project_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectRepositoryRegistries(Consumer<ProjectRepositoryRegistryConnectionCgBuilder> selection, Consumer<ProjectRepositoryRegistriesArgs> options) {
        return $_field("projectRepositoryRegistries", new ProjectRepositoryRegistryConnectionCgBuilder(), selection, new ProjectRepositoryRegistriesArgs(), options);
    }

    /**
     * Find Project registries on this Geo node. Ignored if `geo_project_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectRepositoryRegistries(ProjectRepositoryRegistryConnectionCgBuilder selection, Consumer<ProjectRepositoryRegistriesArgs> options) {
        return $_field("projectRepositoryRegistries", selection, new ProjectRepositoryRegistriesArgs(), options);
    }

    /**
     * Find Project Topic Upload registries on this Geo node. Ignored if `geo_project_topic_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder projectTopicUploadRegistries(Consumer<ProjectTopicUploadRegistryConnectionCgBuilder> selection) {
        return $_field("projectTopicUploadRegistries", new ProjectTopicUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Project Topic Upload registries on this Geo node. Ignored if `geo_project_topic_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder projectTopicUploadRegistries(ProjectTopicUploadRegistryConnectionCgBuilder selection) {
        return $_field("projectTopicUploadRegistries", selection);
    }

    /**
     * Find Project Topic Upload registries on this Geo node. Ignored if `geo_project_topic_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder projectTopicUploadRegistries(Consumer<ProjectTopicUploadRegistryConnectionCgBuilder> selection, Consumer<ProjectTopicUploadRegistriesArgs> options) {
        return $_field("projectTopicUploadRegistries", new ProjectTopicUploadRegistryConnectionCgBuilder(), selection, new ProjectTopicUploadRegistriesArgs(), options);
    }

    /**
     * Find Project Topic Upload registries on this Geo node. Ignored if `geo_project_topic_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder projectTopicUploadRegistries(ProjectTopicUploadRegistryConnectionCgBuilder selection, Consumer<ProjectTopicUploadRegistriesArgs> options) {
        return $_field("projectTopicUploadRegistries", selection, new ProjectTopicUploadRegistriesArgs(), options);
    }

    /**
     * Find Project Upload registries on this Geo node. Ignored if `geo_project_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder projectUploadRegistries(Consumer<ProjectUploadRegistryConnectionCgBuilder> selection) {
        return $_field("projectUploadRegistries", new ProjectUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Project Upload registries on this Geo node. Ignored if `geo_project_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder projectUploadRegistries(ProjectUploadRegistryConnectionCgBuilder selection) {
        return $_field("projectUploadRegistries", selection);
    }

    /**
     * Find Project Upload registries on this Geo node. Ignored if `geo_project_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder projectUploadRegistries(Consumer<ProjectUploadRegistryConnectionCgBuilder> selection, Consumer<ProjectUploadRegistriesArgs> options) {
        return $_field("projectUploadRegistries", new ProjectUploadRegistryConnectionCgBuilder(), selection, new ProjectUploadRegistriesArgs(), options);
    }

    /**
     * Find Project Upload registries on this Geo node. Ignored if `geo_project_upload_replication` feature flag is disabled. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GeoNodeCgBuilder projectUploadRegistries(ProjectUploadRegistryConnectionCgBuilder selection, Consumer<ProjectUploadRegistriesArgs> options) {
        return $_field("projectUploadRegistries", selection, new ProjectUploadRegistriesArgs(), options);
    }

    /**
     * Find Project Wiki Repository registries on this Geo node. Ignored if `geo_project_wiki_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectWikiRepositoryRegistries(Consumer<ProjectWikiRepositoryRegistryConnectionCgBuilder> selection) {
        return $_field("projectWikiRepositoryRegistries", new ProjectWikiRepositoryRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Project Wiki Repository registries on this Geo node. Ignored if `geo_project_wiki_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectWikiRepositoryRegistries(ProjectWikiRepositoryRegistryConnectionCgBuilder selection) {
        return $_field("projectWikiRepositoryRegistries", selection);
    }

    /**
     * Find Project Wiki Repository registries on this Geo node. Ignored if `geo_project_wiki_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectWikiRepositoryRegistries(Consumer<ProjectWikiRepositoryRegistryConnectionCgBuilder> selection, Consumer<ProjectWikiRepositoryRegistriesArgs> options) {
        return $_field("projectWikiRepositoryRegistries", new ProjectWikiRepositoryRegistryConnectionCgBuilder(), selection, new ProjectWikiRepositoryRegistriesArgs(), options);
    }

    /**
     * Find Project Wiki Repository registries on this Geo node. Ignored if `geo_project_wiki_repository_replication` feature flag is disabled.
     */
    public GeoNodeCgBuilder projectWikiRepositoryRegistries(ProjectWikiRepositoryRegistryConnectionCgBuilder selection, Consumer<ProjectWikiRepositoryRegistriesArgs> options) {
        return $_field("projectWikiRepositoryRegistries", selection, new ProjectWikiRepositoryRegistriesArgs(), options);
    }

    /**
     * Maximum concurrency of repository backfill for the secondary node.
     */
    public GeoNodeCgBuilder reposMaxCapacity() {
        return $_field("reposMaxCapacity");
    }

    /**
     * Maximum concurrency of repository backfill for the secondary node.
     */
    public GeoNodeCgBuilder reposMaxCapacity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reposMaxCapacity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespaces that should be synced, if `selective_sync_type` == `namespaces`.
     */
    public GeoNodeCgBuilder selectiveSyncNamespaces(Consumer<NamespaceConnectionCgBuilder> selection) {
        return $_field("selectiveSyncNamespaces", new NamespaceConnectionCgBuilder(), selection);
    }

    /**
     * Namespaces that should be synced, if `selective_sync_type` == `namespaces`.
     */
    public GeoNodeCgBuilder selectiveSyncNamespaces(NamespaceConnectionCgBuilder selection) {
        return $_field("selectiveSyncNamespaces", selection);
    }

    /**
     * Namespaces that should be synced, if `selective_sync_type` == `namespaces`.
     */
    public GeoNodeCgBuilder selectiveSyncNamespaces(Consumer<NamespaceConnectionCgBuilder> selection, Consumer<SelectiveSyncNamespacesArgs> options) {
        return $_field("selectiveSyncNamespaces", new NamespaceConnectionCgBuilder(), selection, new SelectiveSyncNamespacesArgs(), options);
    }

    /**
     * Namespaces that should be synced, if `selective_sync_type` == `namespaces`.
     */
    public GeoNodeCgBuilder selectiveSyncNamespaces(NamespaceConnectionCgBuilder selection, Consumer<SelectiveSyncNamespacesArgs> options) {
        return $_field("selectiveSyncNamespaces", selection, new SelectiveSyncNamespacesArgs(), options);
    }

    /**
     * Repository storages whose projects should be synced, if `selective_sync_type` == `shards`.
     */
    public GeoNodeCgBuilder selectiveSyncShards() {
        return $_field("selectiveSyncShards");
    }

    /**
     * Repository storages whose projects should be synced, if `selective_sync_type` == `shards`.
     */
    public GeoNodeCgBuilder selectiveSyncShards(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectiveSyncShards", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if syncing is limited to only specific groups, or shards.
     */
    public GeoNodeCgBuilder selectiveSyncType() {
        return $_field("selectiveSyncType");
    }

    /**
     * Indicates if syncing is limited to only specific groups, or shards.
     */
    public GeoNodeCgBuilder selectiveSyncType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectiveSyncType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find snippet repository registries on this Geo node.
     */
    public GeoNodeCgBuilder snippetRepositoryRegistries(Consumer<SnippetRepositoryRegistryConnectionCgBuilder> selection) {
        return $_field("snippetRepositoryRegistries", new SnippetRepositoryRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find snippet repository registries on this Geo node.
     */
    public GeoNodeCgBuilder snippetRepositoryRegistries(SnippetRepositoryRegistryConnectionCgBuilder selection) {
        return $_field("snippetRepositoryRegistries", selection);
    }

    /**
     * Find snippet repository registries on this Geo node.
     */
    public GeoNodeCgBuilder snippetRepositoryRegistries(Consumer<SnippetRepositoryRegistryConnectionCgBuilder> selection, Consumer<SnippetRepositoryRegistriesArgs> options) {
        return $_field("snippetRepositoryRegistries", new SnippetRepositoryRegistryConnectionCgBuilder(), selection, new SnippetRepositoryRegistriesArgs(), options);
    }

    /**
     * Find snippet repository registries on this Geo node.
     */
    public GeoNodeCgBuilder snippetRepositoryRegistries(SnippetRepositoryRegistryConnectionCgBuilder selection, Consumer<SnippetRepositoryRegistriesArgs> options) {
        return $_field("snippetRepositoryRegistries", selection, new SnippetRepositoryRegistriesArgs(), options);
    }

    /**
     * Indicates if the secondary node will replicate blobs in Object Storage.
     */
    public GeoNodeCgBuilder syncObjectStorage() {
        return $_field("syncObjectStorage");
    }

    /**
     * Indicates if the secondary node will replicate blobs in Object Storage.
     */
    public GeoNodeCgBuilder syncObjectStorage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("syncObjectStorage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find terraform state version registries on this Geo node.
     */
    public GeoNodeCgBuilder terraformStateVersionRegistries(Consumer<TerraformStateVersionRegistryConnectionCgBuilder> selection) {
        return $_field("terraformStateVersionRegistries", new TerraformStateVersionRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find terraform state version registries on this Geo node.
     */
    public GeoNodeCgBuilder terraformStateVersionRegistries(TerraformStateVersionRegistryConnectionCgBuilder selection) {
        return $_field("terraformStateVersionRegistries", selection);
    }

    /**
     * Find terraform state version registries on this Geo node.
     */
    public GeoNodeCgBuilder terraformStateVersionRegistries(Consumer<TerraformStateVersionRegistryConnectionCgBuilder> selection, Consumer<TerraformStateVersionRegistriesArgs> options) {
        return $_field("terraformStateVersionRegistries", new TerraformStateVersionRegistryConnectionCgBuilder(), selection, new TerraformStateVersionRegistriesArgs(), options);
    }

    /**
     * Find terraform state version registries on this Geo node.
     */
    public GeoNodeCgBuilder terraformStateVersionRegistries(TerraformStateVersionRegistryConnectionCgBuilder selection, Consumer<TerraformStateVersionRegistriesArgs> options) {
        return $_field("terraformStateVersionRegistries", selection, new TerraformStateVersionRegistriesArgs(), options);
    }

    /**
     * Find Upload registries on this Geo node
     */
    public GeoNodeCgBuilder uploadRegistries(Consumer<UploadRegistryConnectionCgBuilder> selection) {
        return $_field("uploadRegistries", new UploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Upload registries on this Geo node
     */
    public GeoNodeCgBuilder uploadRegistries(UploadRegistryConnectionCgBuilder selection) {
        return $_field("uploadRegistries", selection);
    }

    /**
     * Find Upload registries on this Geo node
     */
    public GeoNodeCgBuilder uploadRegistries(Consumer<UploadRegistryConnectionCgBuilder> selection, Consumer<UploadRegistriesArgs> options) {
        return $_field("uploadRegistries", new UploadRegistryConnectionCgBuilder(), selection, new UploadRegistriesArgs(), options);
    }

    /**
     * Find Upload registries on this Geo node
     */
    public GeoNodeCgBuilder uploadRegistries(UploadRegistryConnectionCgBuilder selection, Consumer<UploadRegistriesArgs> options) {
        return $_field("uploadRegistries", selection, new UploadRegistriesArgs(), options);
    }

    /**
     * User-facing URL for the Geo node.
     */
    public GeoNodeCgBuilder url() {
        return $_field("url");
    }

    /**
     * User-facing URL for the Geo node.
     */
    public GeoNodeCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find User Permission Export File Upload registries on this Geo node. Ignored if `geo_user_permission_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder userPermissionExportUploadUploadRegistries(Consumer<UserPermissionExportUploadUploadRegistryConnectionCgBuilder> selection) {
        return $_field("userPermissionExportUploadUploadRegistries", new UserPermissionExportUploadUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find User Permission Export File Upload registries on this Geo node. Ignored if `geo_user_permission_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder userPermissionExportUploadUploadRegistries(UserPermissionExportUploadUploadRegistryConnectionCgBuilder selection) {
        return $_field("userPermissionExportUploadUploadRegistries", selection);
    }

    /**
     * Find User Permission Export File Upload registries on this Geo node. Ignored if `geo_user_permission_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder userPermissionExportUploadUploadRegistries(Consumer<UserPermissionExportUploadUploadRegistryConnectionCgBuilder> selection, Consumer<UserPermissionExportUploadUploadRegistriesArgs> options) {
        return $_field("userPermissionExportUploadUploadRegistries", new UserPermissionExportUploadUploadRegistryConnectionCgBuilder(), selection, new UserPermissionExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * Find User Permission Export File Upload registries on this Geo node. Ignored if `geo_user_permission_export_upload_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder userPermissionExportUploadUploadRegistries(UserPermissionExportUploadUploadRegistryConnectionCgBuilder selection, Consumer<UserPermissionExportUploadUploadRegistriesArgs> options) {
        return $_field("userPermissionExportUploadUploadRegistries", selection, new UserPermissionExportUploadUploadRegistriesArgs(), options);
    }

    /**
     * Find User Upload registries on this Geo node. Ignored if `geo_user_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder userUploadRegistries(Consumer<UserUploadRegistryConnectionCgBuilder> selection) {
        return $_field("userUploadRegistries", new UserUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find User Upload registries on this Geo node. Ignored if `geo_user_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder userUploadRegistries(UserUploadRegistryConnectionCgBuilder selection) {
        return $_field("userUploadRegistries", selection);
    }

    /**
     * Find User Upload registries on this Geo node. Ignored if `geo_user_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder userUploadRegistries(Consumer<UserUploadRegistryConnectionCgBuilder> selection, Consumer<UserUploadRegistriesArgs> options) {
        return $_field("userUploadRegistries", new UserUploadRegistryConnectionCgBuilder(), selection, new UserUploadRegistriesArgs(), options);
    }

    /**
     * Find User Upload registries on this Geo node. Ignored if `geo_user_upload_replication` feature flag is disabled. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GeoNodeCgBuilder userUploadRegistries(UserUploadRegistryConnectionCgBuilder selection, Consumer<UserUploadRegistriesArgs> options) {
        return $_field("userUploadRegistries", selection, new UserUploadRegistriesArgs(), options);
    }

    /**
     * Maximum concurrency of repository verification for the secondary node.
     */
    public GeoNodeCgBuilder verificationMaxCapacity() {
        return $_field("verificationMaxCapacity");
    }

    /**
     * Maximum concurrency of repository verification for the secondary node.
     */
    public GeoNodeCgBuilder verificationMaxCapacity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationMaxCapacity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find Vulnerability Archive Export Upload registries on this Geo node. Ignored if `geo_vulnerability_archive_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityArchiveExportUploadRegistries(Consumer<VulnerabilityArchiveExportUploadRegistryConnectionCgBuilder> selection) {
        return $_field("vulnerabilityArchiveExportUploadRegistries", new VulnerabilityArchiveExportUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Vulnerability Archive Export Upload registries on this Geo node. Ignored if `geo_vulnerability_archive_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityArchiveExportUploadRegistries(VulnerabilityArchiveExportUploadRegistryConnectionCgBuilder selection) {
        return $_field("vulnerabilityArchiveExportUploadRegistries", selection);
    }

    /**
     * Find Vulnerability Archive Export Upload registries on this Geo node. Ignored if `geo_vulnerability_archive_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityArchiveExportUploadRegistries(Consumer<VulnerabilityArchiveExportUploadRegistryConnectionCgBuilder> selection, Consumer<VulnerabilityArchiveExportUploadRegistriesArgs> options) {
        return $_field("vulnerabilityArchiveExportUploadRegistries", new VulnerabilityArchiveExportUploadRegistryConnectionCgBuilder(), selection, new VulnerabilityArchiveExportUploadRegistriesArgs(), options);
    }

    /**
     * Find Vulnerability Archive Export Upload registries on this Geo node. Ignored if `geo_vulnerability_archive_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityArchiveExportUploadRegistries(VulnerabilityArchiveExportUploadRegistryConnectionCgBuilder selection, Consumer<VulnerabilityArchiveExportUploadRegistriesArgs> options) {
        return $_field("vulnerabilityArchiveExportUploadRegistries", selection, new VulnerabilityArchiveExportUploadRegistriesArgs(), options);
    }

    /**
     * Find Vulnerability Export Part Upload registries on this Geo node. Ignored if `geo_vulnerability_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportPartUploadRegistries(Consumer<VulnerabilityExportPartUploadRegistryConnectionCgBuilder> selection) {
        return $_field("vulnerabilityExportPartUploadRegistries", new VulnerabilityExportPartUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Vulnerability Export Part Upload registries on this Geo node. Ignored if `geo_vulnerability_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportPartUploadRegistries(VulnerabilityExportPartUploadRegistryConnectionCgBuilder selection) {
        return $_field("vulnerabilityExportPartUploadRegistries", selection);
    }

    /**
     * Find Vulnerability Export Part Upload registries on this Geo node. Ignored if `geo_vulnerability_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportPartUploadRegistries(Consumer<VulnerabilityExportPartUploadRegistryConnectionCgBuilder> selection, Consumer<VulnerabilityExportPartUploadRegistriesArgs> options) {
        return $_field("vulnerabilityExportPartUploadRegistries", new VulnerabilityExportPartUploadRegistryConnectionCgBuilder(), selection, new VulnerabilityExportPartUploadRegistriesArgs(), options);
    }

    /**
     * Find Vulnerability Export Part Upload registries on this Geo node. Ignored if `geo_vulnerability_export_part_upload_replication` feature flag is disabled. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportPartUploadRegistries(VulnerabilityExportPartUploadRegistryConnectionCgBuilder selection, Consumer<VulnerabilityExportPartUploadRegistriesArgs> options) {
        return $_field("vulnerabilityExportPartUploadRegistries", selection, new VulnerabilityExportPartUploadRegistriesArgs(), options);
    }

    /**
     * Find Vulnerability Export Upload registries on this Geo node. Ignored if `geo_vulnerability_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportUploadRegistries(Consumer<VulnerabilityExportUploadRegistryConnectionCgBuilder> selection) {
        return $_field("vulnerabilityExportUploadRegistries", new VulnerabilityExportUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Vulnerability Export Upload registries on this Geo node. Ignored if `geo_vulnerability_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportUploadRegistries(VulnerabilityExportUploadRegistryConnectionCgBuilder selection) {
        return $_field("vulnerabilityExportUploadRegistries", selection);
    }

    /**
     * Find Vulnerability Export Upload registries on this Geo node. Ignored if `geo_vulnerability_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportUploadRegistries(Consumer<VulnerabilityExportUploadRegistryConnectionCgBuilder> selection, Consumer<VulnerabilityExportUploadRegistriesArgs> options) {
        return $_field("vulnerabilityExportUploadRegistries", new VulnerabilityExportUploadRegistryConnectionCgBuilder(), selection, new VulnerabilityExportUploadRegistriesArgs(), options);
    }

    /**
     * Find Vulnerability Export Upload registries on this Geo node. Ignored if `geo_vulnerability_export_upload_replication` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityExportUploadRegistries(VulnerabilityExportUploadRegistryConnectionCgBuilder selection, Consumer<VulnerabilityExportUploadRegistriesArgs> options) {
        return $_field("vulnerabilityExportUploadRegistries", selection, new VulnerabilityExportUploadRegistriesArgs(), options);
    }

    /**
     * Find Vulnerability Remediation Upload registries on this Geo node. Ignored if `geo_vulnerability_remediation_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityRemediationUploadRegistries(Consumer<VulnerabilityRemediationUploadRegistryConnectionCgBuilder> selection) {
        return $_field("vulnerabilityRemediationUploadRegistries", new VulnerabilityRemediationUploadRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Find Vulnerability Remediation Upload registries on this Geo node. Ignored if `geo_vulnerability_remediation_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityRemediationUploadRegistries(VulnerabilityRemediationUploadRegistryConnectionCgBuilder selection) {
        return $_field("vulnerabilityRemediationUploadRegistries", selection);
    }

    /**
     * Find Vulnerability Remediation Upload registries on this Geo node. Ignored if `geo_vulnerability_remediation_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityRemediationUploadRegistries(Consumer<VulnerabilityRemediationUploadRegistryConnectionCgBuilder> selection, Consumer<VulnerabilityRemediationUploadRegistriesArgs> options) {
        return $_field("vulnerabilityRemediationUploadRegistries", new VulnerabilityRemediationUploadRegistryConnectionCgBuilder(), selection, new VulnerabilityRemediationUploadRegistriesArgs(), options);
    }

    /**
     * Find Vulnerability Remediation Upload registries on this Geo node. Ignored if `geo_vulnerability_remediation_upload_replication` feature flag is disabled. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GeoNodeCgBuilder vulnerabilityRemediationUploadRegistries(VulnerabilityRemediationUploadRegistryConnectionCgBuilder selection, Consumer<VulnerabilityRemediationUploadRegistriesArgs> options) {
        return $_field("vulnerabilityRemediationUploadRegistries", selection, new VulnerabilityRemediationUploadRegistriesArgs(), options);
    }

    /**
     * Arguments of <code>abuseReportUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class AbuseReportUploadRegistriesArgs extends CgFieldBuilder<AbuseReportUploadRegistriesArgs> {

        public AbuseReportUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public AbuseReportUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public AbuseReportUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public AbuseReportUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public AbuseReportUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public AbuseReportUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public AbuseReportUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AbuseReportUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AbuseReportUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public AbuseReportUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public AbuseReportUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AbuseReportUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AbuseReportUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AbuseReportUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AbuseReportUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AbuseReportUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AbuseReportUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AbuseReportUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AbuseReportUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>achievementUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class AchievementUploadRegistriesArgs extends CgFieldBuilder<AchievementUploadRegistriesArgs> {

        public AchievementUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public AchievementUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public AchievementUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public AchievementUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public AchievementUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public AchievementUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public AchievementUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AchievementUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AchievementUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public AchievementUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public AchievementUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AchievementUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AchievementUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AchievementUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AchievementUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AchievementUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AchievementUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AchievementUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AchievementUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiVectorizableFileUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class AiVectorizableFileUploadRegistriesArgs extends CgFieldBuilder<AiVectorizableFileUploadRegistriesArgs> {

        public AiVectorizableFileUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public AiVectorizableFileUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public AiVectorizableFileUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public AiVectorizableFileUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public AiVectorizableFileUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public AiVectorizableFileUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public AiVectorizableFileUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AiVectorizableFileUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AiVectorizableFileUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public AiVectorizableFileUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public AiVectorizableFileUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiVectorizableFileUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiVectorizableFileUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiVectorizableFileUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiVectorizableFileUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiVectorizableFileUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiVectorizableFileUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiVectorizableFileUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiVectorizableFileUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>alertManagementMetricImageUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementMetricImageUploadRegistriesArgs extends CgFieldBuilder<AlertManagementMetricImageUploadRegistriesArgs> {

        public AlertManagementMetricImageUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public AlertManagementMetricImageUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public AlertManagementMetricImageUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public AlertManagementMetricImageUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public AlertManagementMetricImageUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public AlertManagementMetricImageUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public AlertManagementMetricImageUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AlertManagementMetricImageUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AlertManagementMetricImageUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public AlertManagementMetricImageUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public AlertManagementMetricImageUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementMetricImageUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementMetricImageUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementMetricImageUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementMetricImageUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementMetricImageUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementMetricImageUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementMetricImageUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementMetricImageUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>appearanceUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class AppearanceUploadRegistriesArgs extends CgFieldBuilder<AppearanceUploadRegistriesArgs> {

        public AppearanceUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public AppearanceUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public AppearanceUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public AppearanceUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public AppearanceUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public AppearanceUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public AppearanceUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AppearanceUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public AppearanceUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public AppearanceUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public AppearanceUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AppearanceUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AppearanceUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AppearanceUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AppearanceUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AppearanceUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AppearanceUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AppearanceUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AppearanceUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>bulkImportExportUploadUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class BulkImportExportUploadUploadRegistriesArgs extends CgFieldBuilder<BulkImportExportUploadUploadRegistriesArgs> {

        public BulkImportExportUploadUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public BulkImportExportUploadUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public BulkImportExportUploadUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public BulkImportExportUploadUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public BulkImportExportUploadUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public BulkImportExportUploadUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public BulkImportExportUploadUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public BulkImportExportUploadUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public BulkImportExportUploadUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public BulkImportExportUploadUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public BulkImportExportUploadUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BulkImportExportUploadUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BulkImportExportUploadUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BulkImportExportUploadUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BulkImportExportUploadUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BulkImportExportUploadUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BulkImportExportUploadUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BulkImportExportUploadUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BulkImportExportUploadUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciSecureFileRegistries</code>. The required ones are always parameters of the method.
     */
    public static class CiSecureFileRegistriesArgs extends CgFieldBuilder<CiSecureFileRegistriesArgs> {

        public CiSecureFileRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public CiSecureFileRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public CiSecureFileRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public CiSecureFileRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public CiSecureFileRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public CiSecureFileRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public CiSecureFileRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public CiSecureFileRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public CiSecureFileRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public CiSecureFileRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public CiSecureFileRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiSecureFileRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiSecureFileRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiSecureFileRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiSecureFileRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiSecureFileRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiSecureFileRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiSecureFileRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiSecureFileRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>containerRepositoryRegistries</code>. The required ones are always parameters of the method.
     */
    public static class ContainerRepositoryRegistriesArgs extends CgFieldBuilder<ContainerRepositoryRegistriesArgs> {

        public ContainerRepositoryRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public ContainerRepositoryRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public ContainerRepositoryRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public ContainerRepositoryRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public ContainerRepositoryRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public ContainerRepositoryRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public ContainerRepositoryRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ContainerRepositoryRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ContainerRepositoryRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public ContainerRepositoryRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public ContainerRepositoryRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerRepositoryRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerRepositoryRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerRepositoryRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerRepositoryRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerRepositoryRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerRepositoryRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerRepositoryRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerRepositoryRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dependencyListExportPartUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class DependencyListExportPartUploadRegistriesArgs extends CgFieldBuilder<DependencyListExportPartUploadRegistriesArgs> {

        public DependencyListExportPartUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyListExportPartUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyListExportPartUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyListExportPartUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyListExportPartUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyListExportPartUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyListExportPartUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyListExportPartUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyListExportPartUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyListExportPartUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyListExportPartUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyListExportPartUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyListExportPartUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyListExportPartUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyListExportPartUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyListExportPartUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyListExportPartUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyListExportPartUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyListExportPartUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dependencyListExportUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class DependencyListExportUploadRegistriesArgs extends CgFieldBuilder<DependencyListExportUploadRegistriesArgs> {

        public DependencyListExportUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyListExportUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyListExportUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyListExportUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyListExportUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyListExportUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyListExportUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyListExportUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyListExportUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyListExportUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyListExportUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyListExportUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyListExportUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyListExportUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyListExportUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyListExportUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyListExportUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyListExportUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyListExportUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dependencyProxyBlobRegistries</code>. The required ones are always parameters of the method.
     */
    public static class DependencyProxyBlobRegistriesArgs extends CgFieldBuilder<DependencyProxyBlobRegistriesArgs> {

        public DependencyProxyBlobRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyProxyBlobRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyProxyBlobRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyProxyBlobRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyProxyBlobRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyProxyBlobRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyProxyBlobRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyProxyBlobRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyProxyBlobRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyProxyBlobRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyProxyBlobRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyBlobRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyBlobRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyBlobRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyBlobRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyBlobRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyBlobRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyBlobRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyBlobRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dependencyProxyManifestRegistries</code>. The required ones are always parameters of the method.
     */
    public static class DependencyProxyManifestRegistriesArgs extends CgFieldBuilder<DependencyProxyManifestRegistriesArgs> {

        public DependencyProxyManifestRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyProxyManifestRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public DependencyProxyManifestRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyProxyManifestRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public DependencyProxyManifestRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyProxyManifestRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public DependencyProxyManifestRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyProxyManifestRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DependencyProxyManifestRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyProxyManifestRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public DependencyProxyManifestRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyManifestRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyManifestRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyManifestRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyManifestRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyManifestRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyManifestRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyManifestRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyManifestRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>designManagementActionUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class DesignManagementActionUploadRegistriesArgs extends CgFieldBuilder<DesignManagementActionUploadRegistriesArgs> {

        public DesignManagementActionUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public DesignManagementActionUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public DesignManagementActionUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public DesignManagementActionUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public DesignManagementActionUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public DesignManagementActionUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public DesignManagementActionUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DesignManagementActionUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DesignManagementActionUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public DesignManagementActionUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public DesignManagementActionUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignManagementActionUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignManagementActionUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignManagementActionUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignManagementActionUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignManagementActionUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignManagementActionUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignManagementActionUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignManagementActionUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>designManagementRepositoryRegistries</code>. The required ones are always parameters of the method.
     */
    public static class DesignManagementRepositoryRegistriesArgs extends CgFieldBuilder<DesignManagementRepositoryRegistriesArgs> {

        public DesignManagementRepositoryRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public DesignManagementRepositoryRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public DesignManagementRepositoryRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public DesignManagementRepositoryRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public DesignManagementRepositoryRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public DesignManagementRepositoryRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public DesignManagementRepositoryRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DesignManagementRepositoryRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public DesignManagementRepositoryRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public DesignManagementRepositoryRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public DesignManagementRepositoryRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignManagementRepositoryRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignManagementRepositoryRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignManagementRepositoryRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignManagementRepositoryRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignManagementRepositoryRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignManagementRepositoryRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignManagementRepositoryRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignManagementRepositoryRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groupUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class GroupUploadRegistriesArgs extends CgFieldBuilder<GroupUploadRegistriesArgs> {

        public GroupUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public GroupUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public GroupUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public GroupUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public GroupUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public GroupUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public GroupUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public GroupUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public GroupUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public GroupUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public GroupUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groupWikiRepositoryRegistries</code>. The required ones are always parameters of the method.
     */
    public static class GroupWikiRepositoryRegistriesArgs extends CgFieldBuilder<GroupWikiRepositoryRegistriesArgs> {

        public GroupWikiRepositoryRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public GroupWikiRepositoryRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public GroupWikiRepositoryRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public GroupWikiRepositoryRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public GroupWikiRepositoryRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public GroupWikiRepositoryRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public GroupWikiRepositoryRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public GroupWikiRepositoryRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public GroupWikiRepositoryRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public GroupWikiRepositoryRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public GroupWikiRepositoryRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupWikiRepositoryRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupWikiRepositoryRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupWikiRepositoryRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupWikiRepositoryRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupWikiRepositoryRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupWikiRepositoryRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupWikiRepositoryRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupWikiRepositoryRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>importExportUploadUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class ImportExportUploadUploadRegistriesArgs extends CgFieldBuilder<ImportExportUploadUploadRegistriesArgs> {

        public ImportExportUploadUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public ImportExportUploadUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public ImportExportUploadUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public ImportExportUploadUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public ImportExportUploadUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public ImportExportUploadUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public ImportExportUploadUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ImportExportUploadUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ImportExportUploadUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public ImportExportUploadUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public ImportExportUploadUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImportExportUploadUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImportExportUploadUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImportExportUploadUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImportExportUploadUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImportExportUploadUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImportExportUploadUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImportExportUploadUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImportExportUploadUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>issuableMetricImageUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class IssuableMetricImageUploadRegistriesArgs extends CgFieldBuilder<IssuableMetricImageUploadRegistriesArgs> {

        public IssuableMetricImageUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public IssuableMetricImageUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public IssuableMetricImageUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public IssuableMetricImageUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public IssuableMetricImageUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public IssuableMetricImageUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public IssuableMetricImageUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public IssuableMetricImageUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public IssuableMetricImageUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public IssuableMetricImageUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public IssuableMetricImageUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuableMetricImageUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuableMetricImageUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuableMetricImageUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuableMetricImageUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuableMetricImageUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuableMetricImageUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuableMetricImageUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuableMetricImageUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>jobArtifactRegistries</code>. The required ones are always parameters of the method.
     */
    public static class JobArtifactRegistriesArgs extends CgFieldBuilder<JobArtifactRegistriesArgs> {

        public JobArtifactRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public JobArtifactRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public JobArtifactRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public JobArtifactRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public JobArtifactRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public JobArtifactRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public JobArtifactRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public JobArtifactRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public JobArtifactRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public JobArtifactRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public JobArtifactRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobArtifactRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobArtifactRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobArtifactRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobArtifactRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobArtifactRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobArtifactRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobArtifactRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobArtifactRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>lfsObjectRegistries</code>. The required ones are always parameters of the method.
     */
    public static class LfsObjectRegistriesArgs extends CgFieldBuilder<LfsObjectRegistriesArgs> {

        public LfsObjectRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public LfsObjectRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public LfsObjectRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public LfsObjectRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public LfsObjectRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public LfsObjectRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public LfsObjectRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public LfsObjectRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public LfsObjectRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public LfsObjectRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public LfsObjectRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LfsObjectRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LfsObjectRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LfsObjectRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LfsObjectRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LfsObjectRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LfsObjectRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LfsObjectRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LfsObjectRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestDiffRegistries</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestDiffRegistriesArgs extends CgFieldBuilder<MergeRequestDiffRegistriesArgs> {

        public MergeRequestDiffRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public MergeRequestDiffRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public MergeRequestDiffRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public MergeRequestDiffRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public MergeRequestDiffRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public MergeRequestDiffRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public MergeRequestDiffRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public MergeRequestDiffRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public MergeRequestDiffRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public MergeRequestDiffRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public MergeRequestDiffRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestDiffRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestDiffRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestDiffRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestDiffRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestDiffRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestDiffRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestDiffRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestDiffRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>organizationDetailUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class OrganizationDetailUploadRegistriesArgs extends CgFieldBuilder<OrganizationDetailUploadRegistriesArgs> {

        public OrganizationDetailUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public OrganizationDetailUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public OrganizationDetailUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public OrganizationDetailUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public OrganizationDetailUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public OrganizationDetailUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public OrganizationDetailUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public OrganizationDetailUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public OrganizationDetailUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public OrganizationDetailUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public OrganizationDetailUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationDetailUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationDetailUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationDetailUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationDetailUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationDetailUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationDetailUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationDetailUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationDetailUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packageFileRegistries</code>. The required ones are always parameters of the method.
     */
    public static class PackageFileRegistriesArgs extends CgFieldBuilder<PackageFileRegistriesArgs> {

        public PackageFileRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public PackageFileRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public PackageFileRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public PackageFileRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public PackageFileRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public PackageFileRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public PackageFileRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackageFileRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackageFileRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public PackageFileRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public PackageFileRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackageFileRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackageFileRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackageFileRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackageFileRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackageFileRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackageFileRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackageFileRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackageFileRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packagesDebianProjectComponentFileRegistries</code>. The required ones are always parameters of the method.
     */
    public static class PackagesDebianProjectComponentFileRegistriesArgs extends CgFieldBuilder<PackagesDebianProjectComponentFileRegistriesArgs> {

        public PackagesDebianProjectComponentFileRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackagesDebianProjectComponentFileRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackagesDebianProjectComponentFileRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesDebianProjectComponentFileRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packagesHelmMetadataCacheRegistries</code>. The required ones are always parameters of the method.
     */
    public static class PackagesHelmMetadataCacheRegistriesArgs extends CgFieldBuilder<PackagesHelmMetadataCacheRegistriesArgs> {

        public PackagesHelmMetadataCacheRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public PackagesHelmMetadataCacheRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public PackagesHelmMetadataCacheRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public PackagesHelmMetadataCacheRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public PackagesHelmMetadataCacheRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public PackagesHelmMetadataCacheRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public PackagesHelmMetadataCacheRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackagesHelmMetadataCacheRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackagesHelmMetadataCacheRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public PackagesHelmMetadataCacheRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public PackagesHelmMetadataCacheRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesHelmMetadataCacheRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesHelmMetadataCacheRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesHelmMetadataCacheRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesHelmMetadataCacheRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesHelmMetadataCacheRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesHelmMetadataCacheRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesHelmMetadataCacheRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesHelmMetadataCacheRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packagesNugetSymbolRegistries</code>. The required ones are always parameters of the method.
     */
    public static class PackagesNugetSymbolRegistriesArgs extends CgFieldBuilder<PackagesNugetSymbolRegistriesArgs> {

        public PackagesNugetSymbolRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public PackagesNugetSymbolRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public PackagesNugetSymbolRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public PackagesNugetSymbolRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public PackagesNugetSymbolRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public PackagesNugetSymbolRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public PackagesNugetSymbolRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackagesNugetSymbolRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PackagesNugetSymbolRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public PackagesNugetSymbolRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public PackagesNugetSymbolRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesNugetSymbolRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesNugetSymbolRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesNugetSymbolRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesNugetSymbolRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesNugetSymbolRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesNugetSymbolRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesNugetSymbolRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesNugetSymbolRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pagesDeploymentRegistries</code>. The required ones are always parameters of the method.
     */
    public static class PagesDeploymentRegistriesArgs extends CgFieldBuilder<PagesDeploymentRegistriesArgs> {

        public PagesDeploymentRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public PagesDeploymentRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public PagesDeploymentRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public PagesDeploymentRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public PagesDeploymentRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public PagesDeploymentRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public PagesDeploymentRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PagesDeploymentRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PagesDeploymentRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public PagesDeploymentRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public PagesDeploymentRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PagesDeploymentRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PagesDeploymentRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PagesDeploymentRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PagesDeploymentRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PagesDeploymentRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PagesDeploymentRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PagesDeploymentRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PagesDeploymentRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>personalSnippetUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class PersonalSnippetUploadRegistriesArgs extends CgFieldBuilder<PersonalSnippetUploadRegistriesArgs> {

        public PersonalSnippetUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public PersonalSnippetUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public PersonalSnippetUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public PersonalSnippetUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public PersonalSnippetUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public PersonalSnippetUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public PersonalSnippetUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PersonalSnippetUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PersonalSnippetUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public PersonalSnippetUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public PersonalSnippetUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PersonalSnippetUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PersonalSnippetUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PersonalSnippetUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PersonalSnippetUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PersonalSnippetUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PersonalSnippetUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PersonalSnippetUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PersonalSnippetUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelineArtifactRegistries</code>. The required ones are always parameters of the method.
     */
    public static class PipelineArtifactRegistriesArgs extends CgFieldBuilder<PipelineArtifactRegistriesArgs> {

        public PipelineArtifactRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public PipelineArtifactRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public PipelineArtifactRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public PipelineArtifactRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public PipelineArtifactRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public PipelineArtifactRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public PipelineArtifactRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PipelineArtifactRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public PipelineArtifactRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public PipelineArtifactRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public PipelineArtifactRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineArtifactRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineArtifactRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineArtifactRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineArtifactRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineArtifactRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineArtifactRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineArtifactRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineArtifactRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectImportExportRelationExportUploadUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class ProjectImportExportRelationExportUploadUploadRegistriesArgs extends CgFieldBuilder<ProjectImportExportRelationExportUploadUploadRegistriesArgs> {

        public ProjectImportExportRelationExportUploadUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectImportExportRelationExportUploadUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectRepositoryRegistries</code>. The required ones are always parameters of the method.
     */
    public static class ProjectRepositoryRegistriesArgs extends CgFieldBuilder<ProjectRepositoryRegistriesArgs> {

        public ProjectRepositoryRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectRepositoryRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectRepositoryRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectRepositoryRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectRepositoryRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectRepositoryRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectRepositoryRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectRepositoryRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectRepositoryRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectRepositoryRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectRepositoryRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectRepositoryRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectRepositoryRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectRepositoryRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectRepositoryRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectRepositoryRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectRepositoryRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectRepositoryRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectRepositoryRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectTopicUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class ProjectTopicUploadRegistriesArgs extends CgFieldBuilder<ProjectTopicUploadRegistriesArgs> {

        public ProjectTopicUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectTopicUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectTopicUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectTopicUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectTopicUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectTopicUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectTopicUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectTopicUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectTopicUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectTopicUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectTopicUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectTopicUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectTopicUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectTopicUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectTopicUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectTopicUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectTopicUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectTopicUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectTopicUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class ProjectUploadRegistriesArgs extends CgFieldBuilder<ProjectUploadRegistriesArgs> {

        public ProjectUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectWikiRepositoryRegistries</code>. The required ones are always parameters of the method.
     */
    public static class ProjectWikiRepositoryRegistriesArgs extends CgFieldBuilder<ProjectWikiRepositoryRegistriesArgs> {

        public ProjectWikiRepositoryRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectWikiRepositoryRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public ProjectWikiRepositoryRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectWikiRepositoryRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public ProjectWikiRepositoryRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectWikiRepositoryRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public ProjectWikiRepositoryRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectWikiRepositoryRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public ProjectWikiRepositoryRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectWikiRepositoryRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public ProjectWikiRepositoryRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectWikiRepositoryRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectWikiRepositoryRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectWikiRepositoryRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectWikiRepositoryRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectWikiRepositoryRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectWikiRepositoryRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectWikiRepositoryRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectWikiRepositoryRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>selectiveSyncNamespaces</code>. The required ones are always parameters of the method.
     */
    public static class SelectiveSyncNamespacesArgs extends CgFieldBuilder<SelectiveSyncNamespacesArgs> {

        public SelectiveSyncNamespacesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SelectiveSyncNamespacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SelectiveSyncNamespacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SelectiveSyncNamespacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SelectiveSyncNamespacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SelectiveSyncNamespacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SelectiveSyncNamespacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SelectiveSyncNamespacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SelectiveSyncNamespacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>snippetRepositoryRegistries</code>. The required ones are always parameters of the method.
     */
    public static class SnippetRepositoryRegistriesArgs extends CgFieldBuilder<SnippetRepositoryRegistriesArgs> {

        public SnippetRepositoryRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public SnippetRepositoryRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public SnippetRepositoryRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public SnippetRepositoryRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public SnippetRepositoryRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public SnippetRepositoryRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public SnippetRepositoryRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public SnippetRepositoryRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public SnippetRepositoryRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public SnippetRepositoryRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public SnippetRepositoryRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnippetRepositoryRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnippetRepositoryRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnippetRepositoryRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnippetRepositoryRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnippetRepositoryRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnippetRepositoryRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnippetRepositoryRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnippetRepositoryRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>terraformStateVersionRegistries</code>. The required ones are always parameters of the method.
     */
    public static class TerraformStateVersionRegistriesArgs extends CgFieldBuilder<TerraformStateVersionRegistriesArgs> {

        public TerraformStateVersionRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public TerraformStateVersionRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public TerraformStateVersionRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public TerraformStateVersionRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public TerraformStateVersionRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public TerraformStateVersionRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public TerraformStateVersionRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public TerraformStateVersionRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public TerraformStateVersionRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public TerraformStateVersionRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public TerraformStateVersionRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TerraformStateVersionRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TerraformStateVersionRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TerraformStateVersionRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TerraformStateVersionRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TerraformStateVersionRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TerraformStateVersionRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TerraformStateVersionRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TerraformStateVersionRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>uploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class UploadRegistriesArgs extends CgFieldBuilder<UploadRegistriesArgs> {

        public UploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public UploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public UploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public UploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public UploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public UploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public UploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public UploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public UploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public UploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public UploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>userPermissionExportUploadUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class UserPermissionExportUploadUploadRegistriesArgs extends CgFieldBuilder<UserPermissionExportUploadUploadRegistriesArgs> {

        public UserPermissionExportUploadUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public UserPermissionExportUploadUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public UserPermissionExportUploadUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public UserPermissionExportUploadUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public UserPermissionExportUploadUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public UserPermissionExportUploadUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public UserPermissionExportUploadUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public UserPermissionExportUploadUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public UserPermissionExportUploadUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public UserPermissionExportUploadUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public UserPermissionExportUploadUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserPermissionExportUploadUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserPermissionExportUploadUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserPermissionExportUploadUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserPermissionExportUploadUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserPermissionExportUploadUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserPermissionExportUploadUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserPermissionExportUploadUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserPermissionExportUploadUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>userUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class UserUploadRegistriesArgs extends CgFieldBuilder<UserUploadRegistriesArgs> {

        public UserUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public UserUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public UserUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public UserUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public UserUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public UserUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public UserUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public UserUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public UserUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public UserUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public UserUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityArchiveExportUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityArchiveExportUploadRegistriesArgs extends CgFieldBuilder<VulnerabilityArchiveExportUploadRegistriesArgs> {

        public VulnerabilityArchiveExportUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityArchiveExportUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityArchiveExportUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityArchiveExportUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityExportPartUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityExportPartUploadRegistriesArgs extends CgFieldBuilder<VulnerabilityExportPartUploadRegistriesArgs> {

        public VulnerabilityExportPartUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityExportPartUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityExportPartUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityExportPartUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityExportPartUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityExportPartUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityExportPartUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityExportPartUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityExportPartUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityExportPartUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityExportPartUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityExportPartUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityExportPartUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityExportPartUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityExportPartUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityExportPartUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityExportPartUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityExportPartUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityExportPartUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityExportUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityExportUploadRegistriesArgs extends CgFieldBuilder<VulnerabilityExportUploadRegistriesArgs> {

        public VulnerabilityExportUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityExportUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityExportUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityExportUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityExportUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityExportUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityExportUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityExportUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityExportUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityExportUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityExportUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityExportUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityExportUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityExportUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityExportUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityExportUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityExportUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityExportUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityExportUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityRemediationUploadRegistries</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityRemediationUploadRegistriesArgs extends CgFieldBuilder<VulnerabilityRemediationUploadRegistriesArgs> {

        public VulnerabilityRemediationUploadRegistriesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("replicationState");
            $_arg("verificationState");
            $_arg("keyword");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityRemediationUploadRegistriesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters registries by their ID.
         */
        public VulnerabilityRemediationUploadRegistriesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityRemediationUploadRegistriesArgs replicationState() {
            return $_arg("replicationState");
        }

        /**
         * Filters registries by their replication state.
         */
        public VulnerabilityRemediationUploadRegistriesArgs replicationState(Consumer<CgArgBuilder> options) {
            return $_arg("replicationState", options);
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityRemediationUploadRegistriesArgs verificationState() {
            return $_arg("verificationState");
        }

        /**
         * Filters registries by their verification state.
         */
        public VulnerabilityRemediationUploadRegistriesArgs verificationState(Consumer<CgArgBuilder> options) {
            return $_arg("verificationState", options);
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityRemediationUploadRegistriesArgs keyword() {
            return $_arg("keyword");
        }

        /**
         * Filters registries by their attributes using a keyword. Deprecated in GitLab 17.9: A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance.
         *
         * @deprecated A keyword search feature on Geo registries will not be built in the UI due to<br>
         *                      poor search UX and performance. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public VulnerabilityRemediationUploadRegistriesArgs keyword(Consumer<CgArgBuilder> options) {
            return $_arg("keyword", options);
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityRemediationUploadRegistriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort registries by given criteria.
         */
        public VulnerabilityRemediationUploadRegistriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityRemediationUploadRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityRemediationUploadRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityRemediationUploadRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityRemediationUploadRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityRemediationUploadRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityRemediationUploadRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityRemediationUploadRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityRemediationUploadRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
