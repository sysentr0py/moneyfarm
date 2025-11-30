package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XODiscoveryParentModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001*BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003JS\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "", "portfolioId", "", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "supportedAssetTypesConfig", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel$AssetTypeConfig;", "initialSelectedAssetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "instrumentsWithPromo", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/XOProductEntity;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getSupportedAssetTypesConfig", "()Ljava/util/List;", "getInitialSelectedAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getLaunchMode", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "getInstrumentsWithPromo", "()Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "AssetTypeConfig", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XODiscoveryParentModel {
    public static final int $stable = 8;
    private final AssetTypeEntity initialSelectedAssetType;
    private final PromoFreeFeesEntity instrumentsWithPromo;
    private final XODiscoveryRootArgs.LaunchMode launchMode;
    private final String portfolioId;
    private final XOProductEntity product;
    private final List<AssetTypeConfig> supportedAssetTypesConfig;

    public static /* synthetic */ XODiscoveryParentModel copy$default(XODiscoveryParentModel xODiscoveryParentModel, String str, XOProductEntity xOProductEntity, List list, AssetTypeEntity assetTypeEntity, XODiscoveryRootArgs.LaunchMode launchMode, PromoFreeFeesEntity promoFreeFeesEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xODiscoveryParentModel.portfolioId;
        }
        if ((i & 2) != 0) {
            xOProductEntity = xODiscoveryParentModel.product;
        }
        if ((i & 4) != 0) {
            list = xODiscoveryParentModel.supportedAssetTypesConfig;
        }
        if ((i & 8) != 0) {
            assetTypeEntity = xODiscoveryParentModel.initialSelectedAssetType;
        }
        if ((i & 16) != 0) {
            launchMode = xODiscoveryParentModel.launchMode;
        }
        if ((i & 32) != 0) {
            promoFreeFeesEntity = xODiscoveryParentModel.instrumentsWithPromo;
        }
        XODiscoveryRootArgs.LaunchMode launchMode2 = launchMode;
        PromoFreeFeesEntity promoFreeFeesEntity2 = promoFreeFeesEntity;
        return xODiscoveryParentModel.copy(str, xOProductEntity, list, assetTypeEntity, launchMode2, promoFreeFeesEntity2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final XOProductEntity getProduct() {
        return this.product;
    }

    public final List<AssetTypeConfig> component3() {
        return this.supportedAssetTypesConfig;
    }

    /* renamed from: component4, reason: from getter */
    public final AssetTypeEntity getInitialSelectedAssetType() {
        return this.initialSelectedAssetType;
    }

    /* renamed from: component5, reason: from getter */
    public final XODiscoveryRootArgs.LaunchMode getLaunchMode() {
        return this.launchMode;
    }

    /* renamed from: component6, reason: from getter */
    public final PromoFreeFeesEntity getInstrumentsWithPromo() {
        return this.instrumentsWithPromo;
    }

    public final XODiscoveryParentModel copy(String portfolioId, XOProductEntity product, List<AssetTypeConfig> supportedAssetTypesConfig, AssetTypeEntity initialSelectedAssetType, XODiscoveryRootArgs.LaunchMode launchMode, PromoFreeFeesEntity instrumentsWithPromo) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(supportedAssetTypesConfig, "supportedAssetTypesConfig");
        return new XODiscoveryParentModel(portfolioId, product, supportedAssetTypesConfig, initialSelectedAssetType, launchMode, instrumentsWithPromo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XODiscoveryParentModel)) {
            return false;
        }
        XODiscoveryParentModel xODiscoveryParentModel = (XODiscoveryParentModel) other;
        return Intrinsics.areEqual(this.portfolioId, xODiscoveryParentModel.portfolioId) && this.product == xODiscoveryParentModel.product && Intrinsics.areEqual(this.supportedAssetTypesConfig, xODiscoveryParentModel.supportedAssetTypesConfig) && this.initialSelectedAssetType == xODiscoveryParentModel.initialSelectedAssetType && Intrinsics.areEqual(this.launchMode, xODiscoveryParentModel.launchMode) && Intrinsics.areEqual(this.instrumentsWithPromo, xODiscoveryParentModel.instrumentsWithPromo);
    }

    public int hashCode() {
        String str = this.portfolioId;
        int hashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.product.hashCode()) * 31) + this.supportedAssetTypesConfig.hashCode()) * 31;
        AssetTypeEntity assetTypeEntity = this.initialSelectedAssetType;
        int hashCode2 = (hashCode + (assetTypeEntity == null ? 0 : assetTypeEntity.hashCode())) * 31;
        XODiscoveryRootArgs.LaunchMode launchMode = this.launchMode;
        int hashCode3 = (hashCode2 + (launchMode == null ? 0 : launchMode.hashCode())) * 31;
        PromoFreeFeesEntity promoFreeFeesEntity = this.instrumentsWithPromo;
        return hashCode3 + (promoFreeFeesEntity != null ? promoFreeFeesEntity.hashCode() : 0);
    }

    public String toString() {
        return "XODiscoveryParentModel(portfolioId=" + this.portfolioId + ", product=" + this.product + ", supportedAssetTypesConfig=" + this.supportedAssetTypesConfig + ", initialSelectedAssetType=" + this.initialSelectedAssetType + ", launchMode=" + this.launchMode + ", instrumentsWithPromo=" + this.instrumentsWithPromo + ")";
    }

    public XODiscoveryParentModel(String str, XOProductEntity product, List<AssetTypeConfig> supportedAssetTypesConfig, AssetTypeEntity assetTypeEntity, XODiscoveryRootArgs.LaunchMode launchMode, PromoFreeFeesEntity promoFreeFeesEntity) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(supportedAssetTypesConfig, "supportedAssetTypesConfig");
        this.portfolioId = str;
        this.product = product;
        this.supportedAssetTypesConfig = supportedAssetTypesConfig;
        this.initialSelectedAssetType = assetTypeEntity;
        this.launchMode = launchMode;
        this.instrumentsWithPromo = promoFreeFeesEntity;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final XOProductEntity getProduct() {
        return this.product;
    }

    public final List<AssetTypeConfig> getSupportedAssetTypesConfig() {
        return this.supportedAssetTypesConfig;
    }

    public final AssetTypeEntity getInitialSelectedAssetType() {
        return this.initialSelectedAssetType;
    }

    public final XODiscoveryRootArgs.LaunchMode getLaunchMode() {
        return this.launchMode;
    }

    public final PromoFreeFeesEntity getInstrumentsWithPromo() {
        return this.instrumentsWithPromo;
    }

    /* compiled from: XODiscoveryParentModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel$AssetTypeConfig;", "", "type", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Z)V", "getType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getEnabled", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AssetTypeConfig {
        public static final int $stable = 0;
        private final boolean enabled;
        private final AssetTypeEntity type;

        public static /* synthetic */ AssetTypeConfig copy$default(AssetTypeConfig assetTypeConfig, AssetTypeEntity assetTypeEntity, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                assetTypeEntity = assetTypeConfig.type;
            }
            if ((i & 2) != 0) {
                z = assetTypeConfig.enabled;
            }
            return assetTypeConfig.copy(assetTypeEntity, z);
        }

        /* renamed from: component1, reason: from getter */
        public final AssetTypeEntity getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final AssetTypeConfig copy(AssetTypeEntity type, boolean enabled) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new AssetTypeConfig(type, enabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssetTypeConfig)) {
                return false;
            }
            AssetTypeConfig assetTypeConfig = (AssetTypeConfig) other;
            return this.type == assetTypeConfig.type && this.enabled == assetTypeConfig.enabled;
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "AssetTypeConfig(type=" + this.type + ", enabled=" + this.enabled + ")";
        }

        public AssetTypeConfig(AssetTypeEntity type, boolean z) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.enabled = z;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final AssetTypeEntity getType() {
            return this.type;
        }
    }
}
