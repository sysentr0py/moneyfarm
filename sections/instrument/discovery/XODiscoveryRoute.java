package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NamedNavArgument;
import androidx.navigation.NamedNavArgumentKt;
import androidx.navigation.NavArgumentBuilder;
import androidx.navigation.NavType;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: XODiscoveryRoute.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute;", "", "Home", "Search", "AllAssets", "CollectionGroup", "AllAssetsFilters", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Home;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface XODiscoveryRoute {

    /* compiled from: XODiscoveryRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Home;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Home implements XODiscoveryRoute {
        public static final int $stable = 0;
        public static final Home INSTANCE = new Home();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$Home$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = XODiscoveryRoute.Home._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Home)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -750678477;
        }

        public String toString() {
            return "Home";
        }

        private Home() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute.Home", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Home> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: XODiscoveryRoute.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute;", AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSelectedAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Search implements XODiscoveryRoute {
        public static final int $stable = 0;
        private final AssetTypeEntity selectedAssetType;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$Search$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = XODiscoveryRoute.Search._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity", AssetTypeEntity.values());
        }

        public static /* synthetic */ Search copy$default(Search search, AssetTypeEntity assetTypeEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                assetTypeEntity = search.selectedAssetType;
            }
            return search.copy(assetTypeEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }

        public final Search copy(AssetTypeEntity selectedAssetType) {
            return new Search(selectedAssetType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Search) && this.selectedAssetType == ((Search) other).selectedAssetType;
        }

        public int hashCode() {
            AssetTypeEntity assetTypeEntity = this.selectedAssetType;
            if (assetTypeEntity == null) {
                return 0;
            }
            return assetTypeEntity.hashCode();
        }

        public String toString() {
            return "Search(selectedAssetType=" + this.selectedAssetType + ")";
        }

        /* compiled from: XODiscoveryRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Search> serializer() {
                return XODiscoveryRoute$Search$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Search(int i, AssetTypeEntity assetTypeEntity, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, XODiscoveryRoute$Search$$serializer.INSTANCE.getDescriptor());
            }
            this.selectedAssetType = assetTypeEntity;
        }

        public Search(AssetTypeEntity assetTypeEntity) {
            this.selectedAssetType = assetTypeEntity;
        }

        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }
    }

    /* compiled from: XODiscoveryRoute.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute;", AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "collectionId", "", "collectionTitle", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSelectedAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getCollectionId", "()Ljava/lang/String;", "getCollectionTitle", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class AllAssets implements XODiscoveryRoute {
        public static final int $stable = 0;
        private final String collectionId;
        private final String collectionTitle;
        private final AssetTypeEntity selectedAssetType;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$AllAssets$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = XODiscoveryRoute.AllAssets._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null, null};

        public AllAssets() {
            this((AssetTypeEntity) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity", AssetTypeEntity.values());
        }

        public static /* synthetic */ AllAssets copy$default(AllAssets allAssets, AssetTypeEntity assetTypeEntity, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                assetTypeEntity = allAssets.selectedAssetType;
            }
            if ((i & 2) != 0) {
                str = allAssets.collectionId;
            }
            if ((i & 4) != 0) {
                str2 = allAssets.collectionTitle;
            }
            return allAssets.copy(assetTypeEntity, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCollectionTitle() {
            return this.collectionTitle;
        }

        public final AllAssets copy(AssetTypeEntity selectedAssetType, String collectionId, String collectionTitle) {
            return new AllAssets(selectedAssetType, collectionId, collectionTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllAssets)) {
                return false;
            }
            AllAssets allAssets = (AllAssets) other;
            return this.selectedAssetType == allAssets.selectedAssetType && Intrinsics.areEqual(this.collectionId, allAssets.collectionId) && Intrinsics.areEqual(this.collectionTitle, allAssets.collectionTitle);
        }

        public int hashCode() {
            AssetTypeEntity assetTypeEntity = this.selectedAssetType;
            int hashCode = (assetTypeEntity == null ? 0 : assetTypeEntity.hashCode()) * 31;
            String str = this.collectionId;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.collectionTitle;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "AllAssets(selectedAssetType=" + this.selectedAssetType + ", collectionId=" + this.collectionId + ", collectionTitle=" + this.collectionTitle + ")";
        }

        /* compiled from: XODiscoveryRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AllAssets> serializer() {
                return XODiscoveryRoute$AllAssets$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AllAssets(int i, AssetTypeEntity assetTypeEntity, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.selectedAssetType = null;
            } else {
                this.selectedAssetType = assetTypeEntity;
            }
            if ((i & 2) == 0) {
                this.collectionId = null;
            } else {
                this.collectionId = str;
            }
            if ((i & 4) == 0) {
                this.collectionTitle = null;
            } else {
                this.collectionTitle = str2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(AllAssets self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.selectedAssetType != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.selectedAssetType);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.collectionId != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.collectionId);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.collectionTitle == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.collectionTitle);
        }

        public AllAssets(AssetTypeEntity assetTypeEntity, String str, String str2) {
            this.selectedAssetType = assetTypeEntity;
            this.collectionId = str;
            this.collectionTitle = str2;
        }

        public /* synthetic */ AllAssets(AssetTypeEntity assetTypeEntity, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : assetTypeEntity, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
        }

        public final String getCollectionId() {
            return this.collectionId;
        }

        public final String getCollectionTitle() {
            return this.collectionTitle;
        }

        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }
    }

    /* compiled from: XODiscoveryRoute.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute;", "type", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "<init>", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", "getSelectedAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class CollectionGroup implements XODiscoveryRoute {
        public static final int $stable = 0;
        private final AssetTypeEntity selectedAssetType;
        private final XOCollectionGroupUIModel.Type type;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$CollectionGroup$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = XODiscoveryRoute.CollectionGroup._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$CollectionGroup$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = XODiscoveryRoute.CollectionGroup._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel.Type", XOCollectionGroupUIModel.Type.values());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity", AssetTypeEntity.values());
        }

        public static /* synthetic */ CollectionGroup copy$default(CollectionGroup collectionGroup, XOCollectionGroupUIModel.Type type, AssetTypeEntity assetTypeEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                type = collectionGroup.type;
            }
            if ((i & 2) != 0) {
                assetTypeEntity = collectionGroup.selectedAssetType;
            }
            return collectionGroup.copy(type, assetTypeEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final XOCollectionGroupUIModel.Type getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }

        public final CollectionGroup copy(XOCollectionGroupUIModel.Type type, AssetTypeEntity selectedAssetType) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new CollectionGroup(type, selectedAssetType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionGroup)) {
                return false;
            }
            CollectionGroup collectionGroup = (CollectionGroup) other;
            return this.type == collectionGroup.type && this.selectedAssetType == collectionGroup.selectedAssetType;
        }

        public int hashCode() {
            int hashCode = this.type.hashCode() * 31;
            AssetTypeEntity assetTypeEntity = this.selectedAssetType;
            return hashCode + (assetTypeEntity == null ? 0 : assetTypeEntity.hashCode());
        }

        public String toString() {
            return "CollectionGroup(type=" + this.type + ", selectedAssetType=" + this.selectedAssetType + ")";
        }

        /* compiled from: XODiscoveryRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<CollectionGroup> serializer() {
                return XODiscoveryRoute$CollectionGroup$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ CollectionGroup(int i, XOCollectionGroupUIModel.Type type, AssetTypeEntity assetTypeEntity, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, XODiscoveryRoute$CollectionGroup$$serializer.INSTANCE.getDescriptor());
            }
            this.type = type;
            this.selectedAssetType = assetTypeEntity;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(CollectionGroup self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.selectedAssetType);
        }

        public CollectionGroup(XOCollectionGroupUIModel.Type type, AssetTypeEntity assetTypeEntity) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.selectedAssetType = assetTypeEntity;
        }

        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }

        public final XOCollectionGroupUIModel.Type getType() {
            return this.type;
        }
    }

    /* compiled from: XODiscoveryRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\rHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssetsFilters;", "", AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", ECommerceParamNames.FILTERS, "Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;)V", "getSelectedAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getFilters", "()Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", "buildRoute", "", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AllAssetsFilters {
        public static final int $stable = 0;
        private static final String BASE_PATH = "all-assets-filters";
        public static final String ROUTE_PATH = "all-assets-filters/{selectedAssetType}/{selectedSortField}/{selectedSortOrderBy}/{supportedSortOptions}";
        private final XOFiltersUIModel filters;
        private final AssetTypeEntity selectedAssetType;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final String SELECT_ASSET_TYPE_PARAM = "selectedAssetType";
        public static final String SELECTED_SORT_FIELD_PARAM = "selectedSortField";
        public static final String SELECTED_SORT_ORDER_BY_PARAM = "selectedSortOrderBy";
        public static final String SUPPORTED_SORT_OPTIONS_PARAM = "supportedSortOptions";
        private static final List<NamedNavArgument> arguments = CollectionsKt.listOf((Object[]) new NamedNavArgument[]{NamedNavArgumentKt.navArgument(SELECT_ASSET_TYPE_PARAM, new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$AllAssetsFilters$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit arguments$lambda$0;
                arguments$lambda$0 = XODiscoveryRoute.AllAssetsFilters.arguments$lambda$0((NavArgumentBuilder) obj);
                return arguments$lambda$0;
            }
        }), NamedNavArgumentKt.navArgument(SELECTED_SORT_FIELD_PARAM, new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$AllAssetsFilters$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit arguments$lambda$1;
                arguments$lambda$1 = XODiscoveryRoute.AllAssetsFilters.arguments$lambda$1((NavArgumentBuilder) obj);
                return arguments$lambda$1;
            }
        }), NamedNavArgumentKt.navArgument(SELECTED_SORT_ORDER_BY_PARAM, new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$AllAssetsFilters$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit arguments$lambda$2;
                arguments$lambda$2 = XODiscoveryRoute.AllAssetsFilters.arguments$lambda$2((NavArgumentBuilder) obj);
                return arguments$lambda$2;
            }
        }), NamedNavArgumentKt.navArgument(SUPPORTED_SORT_OPTIONS_PARAM, new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute$AllAssetsFilters$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit arguments$lambda$3;
                arguments$lambda$3 = XODiscoveryRoute.AllAssetsFilters.arguments$lambda$3((NavArgumentBuilder) obj);
                return arguments$lambda$3;
            }
        })});

        public static /* synthetic */ AllAssetsFilters copy$default(AllAssetsFilters allAssetsFilters, AssetTypeEntity assetTypeEntity, XOFiltersUIModel xOFiltersUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                assetTypeEntity = allAssetsFilters.selectedAssetType;
            }
            if ((i & 2) != 0) {
                xOFiltersUIModel = allAssetsFilters.filters;
            }
            return allAssetsFilters.copy(assetTypeEntity, xOFiltersUIModel);
        }

        /* renamed from: component1, reason: from getter */
        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }

        /* renamed from: component2, reason: from getter */
        public final XOFiltersUIModel getFilters() {
            return this.filters;
        }

        public final AllAssetsFilters copy(AssetTypeEntity selectedAssetType, XOFiltersUIModel filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new AllAssetsFilters(selectedAssetType, filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllAssetsFilters)) {
                return false;
            }
            AllAssetsFilters allAssetsFilters = (AllAssetsFilters) other;
            return this.selectedAssetType == allAssetsFilters.selectedAssetType && Intrinsics.areEqual(this.filters, allAssetsFilters.filters);
        }

        public int hashCode() {
            AssetTypeEntity assetTypeEntity = this.selectedAssetType;
            return ((assetTypeEntity == null ? 0 : assetTypeEntity.hashCode()) * 31) + this.filters.hashCode();
        }

        public String toString() {
            return "AllAssetsFilters(selectedAssetType=" + this.selectedAssetType + ", filters=" + this.filters + ")";
        }

        public AllAssetsFilters(AssetTypeEntity assetTypeEntity, XOFiltersUIModel filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.selectedAssetType = assetTypeEntity;
            this.filters = filters;
        }

        public final XOFiltersUIModel getFilters() {
            return this.filters;
        }

        public final AssetTypeEntity getSelectedAssetType() {
            return this.selectedAssetType;
        }

        public final String buildRoute() {
            String joinToString$default = CollectionsKt.joinToString$default(this.filters.getSupportedSortOptions(), ",", null, null, 0, null, null, 62, null);
            AssetTypeEntity assetTypeEntity = this.selectedAssetType;
            return "all-assets-filters/" + (assetTypeEntity != null ? assetTypeEntity.getKey() : null) + DomExceptionUtils.SEPARATOR + this.filters.getSelectedSort().getField().getKey() + DomExceptionUtils.SEPARATOR + this.filters.getSelectedSort().getOrderBy().getKey() + DomExceptionUtils.SEPARATOR + joinToString$default;
        }

        /* compiled from: XODiscoveryRoute.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssetsFilters$Companion;", "", "<init>", "()V", "SELECT_ASSET_TYPE_PARAM", "", "getSELECT_ASSET_TYPE_PARAM$annotations", "SELECTED_SORT_FIELD_PARAM", "getSELECTED_SORT_FIELD_PARAM$annotations", "SELECTED_SORT_ORDER_BY_PARAM", "getSELECTED_SORT_ORDER_BY_PARAM$annotations", "SUPPORTED_SORT_OPTIONS_PARAM", "getSUPPORTED_SORT_OPTIONS_PARAM$annotations", "BASE_PATH", "ROUTE_PATH", "arguments", "", "Landroidx/navigation/NamedNavArgument;", "getArguments", "()Ljava/util/List;", "fromSavedStateHandle", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssetsFilters;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ void getSELECTED_SORT_FIELD_PARAM$annotations() {
            }

            public static /* synthetic */ void getSELECTED_SORT_ORDER_BY_PARAM$annotations() {
            }

            public static /* synthetic */ void getSELECT_ASSET_TYPE_PARAM$annotations() {
            }

            public static /* synthetic */ void getSUPPORTED_SORT_OPTIONS_PARAM$annotations() {
            }

            private Companion() {
            }

            public final List<NamedNavArgument> getArguments() {
                return AllAssetsFilters.arguments;
            }

            public final AllAssetsFilters fromSavedStateHandle(SavedStateHandle savedStateHandle) {
                AssetTypeEntity assetTypeEntity;
                InstrumentsSortFieldEntity instrumentsSortFieldEntity;
                SortTypeEntity.Order order;
                InstrumentsSortFieldEntity instrumentsSortFieldEntity2;
                Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
                String str = (String) savedStateHandle.get(AllAssetsFilters.SELECT_ASSET_TYPE_PARAM);
                AssetTypeEntity[] values = AssetTypeEntity.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        assetTypeEntity = null;
                        break;
                    }
                    assetTypeEntity = values[i];
                    AssetTypeEntity assetTypeEntity2 = assetTypeEntity;
                    if (str != null && StringsKt.equals(str, assetTypeEntity2.getKey(), true)) {
                        break;
                    }
                    i++;
                }
                AssetTypeEntity assetTypeEntity3 = assetTypeEntity;
                String str2 = (String) savedStateHandle.get(AllAssetsFilters.SELECTED_SORT_FIELD_PARAM);
                InstrumentsSortFieldEntity[] values2 = InstrumentsSortFieldEntity.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        instrumentsSortFieldEntity = null;
                        break;
                    }
                    instrumentsSortFieldEntity = values2[i2];
                    InstrumentsSortFieldEntity instrumentsSortFieldEntity3 = instrumentsSortFieldEntity;
                    if (str2 != null && StringsKt.equals(str2, instrumentsSortFieldEntity3.getKey(), true)) {
                        break;
                    }
                    i2++;
                }
                InstrumentsSortFieldEntity instrumentsSortFieldEntity4 = instrumentsSortFieldEntity;
                if (instrumentsSortFieldEntity4 == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                InstrumentsSortFieldEntity instrumentsSortFieldEntity5 = instrumentsSortFieldEntity4;
                String str3 = (String) savedStateHandle.get(AllAssetsFilters.SELECTED_SORT_ORDER_BY_PARAM);
                SortTypeEntity.Order[] values3 = SortTypeEntity.Order.values();
                int length3 = values3.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length3) {
                        order = null;
                        break;
                    }
                    order = values3[i3];
                    SortTypeEntity.Order order2 = order;
                    if (str3 != null && StringsKt.equals(str3, order2.getKey(), true)) {
                        break;
                    }
                    i3++;
                }
                SortTypeEntity.Order order3 = order;
                if (order3 != null) {
                    SortTypeEntity sortTypeEntity = new SortTypeEntity(instrumentsSortFieldEntity5, order3);
                    Object obj = savedStateHandle.get(AllAssetsFilters.SUPPORTED_SORT_OPTIONS_PARAM);
                    if (obj == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    List<String> split$default = StringsKt.split$default((CharSequence) obj, new String[]{","}, false, 0, 6, (Object) null);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
                    for (String str4 : split$default) {
                        InstrumentsSortFieldEntity[] values4 = InstrumentsSortFieldEntity.values();
                        int length4 = values4.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length4) {
                                instrumentsSortFieldEntity2 = null;
                                break;
                            }
                            instrumentsSortFieldEntity2 = values4[i4];
                            InstrumentsSortFieldEntity instrumentsSortFieldEntity6 = instrumentsSortFieldEntity2;
                            if (str4 != null && StringsKt.equals(str4, instrumentsSortFieldEntity6.getKey(), true)) {
                                break;
                            }
                            i4++;
                        }
                        InstrumentsSortFieldEntity instrumentsSortFieldEntity7 = instrumentsSortFieldEntity2;
                        if (instrumentsSortFieldEntity7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        arrayList.add(instrumentsSortFieldEntity7);
                    }
                    return new AllAssetsFilters(assetTypeEntity3, new XOFiltersUIModel(sortTypeEntity, arrayList));
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit arguments$lambda$0(NavArgumentBuilder navArgument) {
            Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
            navArgument.setType(NavType.StringType);
            navArgument.setNullable(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit arguments$lambda$1(NavArgumentBuilder navArgument) {
            Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
            navArgument.setType(NavType.StringType);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit arguments$lambda$2(NavArgumentBuilder navArgument) {
            Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
            navArgument.setType(NavType.StringType);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit arguments$lambda$3(NavArgumentBuilder navArgument) {
            Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
            navArgument.setType(NavType.StringType);
            return Unit.INSTANCE;
        }
    }
}
