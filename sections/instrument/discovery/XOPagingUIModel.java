package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.paging.PagingData;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: XOPagingUIModel.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001(BM\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u001b\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n0\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010 \u001a\u00020\u000fHÆ\u0003J_\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010\"\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R#\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "CustomListItem", "", "selectableAssetTypes", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel$AssetTypeConfig;", "activeAssetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "pagingDataFlow", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem;", "filtersUIModel", "Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", "showAdvancedFilters", "", "<init>", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lkotlinx/coroutines/flow/Flow;Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;Z)V", "getSelectableAssetTypes", "()Ljava/util/List;", "getActiveAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getPagingDataFlow", "()Lkotlinx/coroutines/flow/Flow;", "getFiltersUIModel", "()Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", "getShowAdvancedFilters", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "ListItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XOPagingUIModel<CustomListItem> {
    public static final int $stable = 8;
    private final AssetTypeEntity activeAssetType;
    private final XOFiltersUIModel filtersUIModel;
    private final Flow<PagingData<ListItem<CustomListItem>>> pagingDataFlow;
    private final List<XODiscoveryParentModel.AssetTypeConfig> selectableAssetTypes;
    private final boolean showAdvancedFilters;

    public static /* synthetic */ XOPagingUIModel copy$default(XOPagingUIModel xOPagingUIModel, List list, AssetTypeEntity assetTypeEntity, Flow flow, XOFiltersUIModel xOFiltersUIModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xOPagingUIModel.selectableAssetTypes;
        }
        if ((i & 2) != 0) {
            assetTypeEntity = xOPagingUIModel.activeAssetType;
        }
        if ((i & 4) != 0) {
            flow = xOPagingUIModel.pagingDataFlow;
        }
        if ((i & 8) != 0) {
            xOFiltersUIModel = xOPagingUIModel.filtersUIModel;
        }
        if ((i & 16) != 0) {
            z = xOPagingUIModel.showAdvancedFilters;
        }
        boolean z2 = z;
        Flow flow2 = flow;
        return xOPagingUIModel.copy(list, assetTypeEntity, flow2, xOFiltersUIModel, z2);
    }

    public final List<XODiscoveryParentModel.AssetTypeConfig> component1() {
        return this.selectableAssetTypes;
    }

    /* renamed from: component2, reason: from getter */
    public final AssetTypeEntity getActiveAssetType() {
        return this.activeAssetType;
    }

    public final Flow<PagingData<ListItem<CustomListItem>>> component3() {
        return this.pagingDataFlow;
    }

    /* renamed from: component4, reason: from getter */
    public final XOFiltersUIModel getFiltersUIModel() {
        return this.filtersUIModel;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShowAdvancedFilters() {
        return this.showAdvancedFilters;
    }

    public final XOPagingUIModel<CustomListItem> copy(List<XODiscoveryParentModel.AssetTypeConfig> selectableAssetTypes, AssetTypeEntity activeAssetType, Flow<PagingData<ListItem<CustomListItem>>> pagingDataFlow, XOFiltersUIModel filtersUIModel, boolean showAdvancedFilters) {
        Intrinsics.checkNotNullParameter(pagingDataFlow, "pagingDataFlow");
        return new XOPagingUIModel<>(selectableAssetTypes, activeAssetType, pagingDataFlow, filtersUIModel, showAdvancedFilters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XOPagingUIModel)) {
            return false;
        }
        XOPagingUIModel xOPagingUIModel = (XOPagingUIModel) other;
        return Intrinsics.areEqual(this.selectableAssetTypes, xOPagingUIModel.selectableAssetTypes) && this.activeAssetType == xOPagingUIModel.activeAssetType && Intrinsics.areEqual(this.pagingDataFlow, xOPagingUIModel.pagingDataFlow) && Intrinsics.areEqual(this.filtersUIModel, xOPagingUIModel.filtersUIModel) && this.showAdvancedFilters == xOPagingUIModel.showAdvancedFilters;
    }

    public int hashCode() {
        List<XODiscoveryParentModel.AssetTypeConfig> list = this.selectableAssetTypes;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        AssetTypeEntity assetTypeEntity = this.activeAssetType;
        int hashCode2 = (((hashCode + (assetTypeEntity == null ? 0 : assetTypeEntity.hashCode())) * 31) + this.pagingDataFlow.hashCode()) * 31;
        XOFiltersUIModel xOFiltersUIModel = this.filtersUIModel;
        return ((hashCode2 + (xOFiltersUIModel != null ? xOFiltersUIModel.hashCode() : 0)) * 31) + Boolean.hashCode(this.showAdvancedFilters);
    }

    public String toString() {
        return "XOPagingUIModel(selectableAssetTypes=" + this.selectableAssetTypes + ", activeAssetType=" + this.activeAssetType + ", pagingDataFlow=" + this.pagingDataFlow + ", filtersUIModel=" + this.filtersUIModel + ", showAdvancedFilters=" + this.showAdvancedFilters + ")";
    }

    public XOPagingUIModel(List<XODiscoveryParentModel.AssetTypeConfig> list, AssetTypeEntity assetTypeEntity, Flow<PagingData<ListItem<CustomListItem>>> pagingDataFlow, XOFiltersUIModel xOFiltersUIModel, boolean z) {
        Intrinsics.checkNotNullParameter(pagingDataFlow, "pagingDataFlow");
        this.selectableAssetTypes = list;
        this.activeAssetType = assetTypeEntity;
        this.pagingDataFlow = pagingDataFlow;
        this.filtersUIModel = xOFiltersUIModel;
        this.showAdvancedFilters = z;
    }

    public final List<XODiscoveryParentModel.AssetTypeConfig> getSelectableAssetTypes() {
        return this.selectableAssetTypes;
    }

    public final AssetTypeEntity getActiveAssetType() {
        return this.activeAssetType;
    }

    public final Flow<PagingData<ListItem<CustomListItem>>> getPagingDataFlow() {
        return this.pagingDataFlow;
    }

    public final XOFiltersUIModel getFiltersUIModel() {
        return this.filtersUIModel;
    }

    public final boolean getShowAdvancedFilters() {
        return this.showAdvancedFilters;
    }

    /* compiled from: XOPagingUIModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem;", "CustomListItem", "", "Asset", TypedValues.Custom.NAME, "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem$Asset;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem$Custom;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ListItem<CustomListItem> {

        /* compiled from: XOPagingUIModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0003¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem$Asset;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem;", "", "value", "Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "constructor-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;)Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "getValue", "()Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class Asset implements ListItem {
            private final XOAssetItemUIModel value;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Asset m19311boximpl(XOAssetItemUIModel xOAssetItemUIModel) {
                return new Asset(xOAssetItemUIModel);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static XOAssetItemUIModel m19312constructorimpl(XOAssetItemUIModel value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return value;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19313equalsimpl(XOAssetItemUIModel xOAssetItemUIModel, Object obj) {
                return (obj instanceof Asset) && Intrinsics.areEqual(xOAssetItemUIModel, ((Asset) obj).m19317unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19314equalsimpl0(XOAssetItemUIModel xOAssetItemUIModel, XOAssetItemUIModel xOAssetItemUIModel2) {
                return Intrinsics.areEqual(xOAssetItemUIModel, xOAssetItemUIModel2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19315hashCodeimpl(XOAssetItemUIModel xOAssetItemUIModel) {
                return xOAssetItemUIModel.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19316toStringimpl(XOAssetItemUIModel xOAssetItemUIModel) {
                return "Asset(value=" + xOAssetItemUIModel + ")";
            }

            public boolean equals(Object obj) {
                return m19313equalsimpl(this.value, obj);
            }

            public int hashCode() {
                return m19315hashCodeimpl(this.value);
            }

            public String toString() {
                return m19316toStringimpl(this.value);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ XOAssetItemUIModel m19317unboximpl() {
                return this.value;
            }

            private /* synthetic */ Asset(XOAssetItemUIModel xOAssetItemUIModel) {
                this.value = xOAssetItemUIModel;
            }

            public final XOAssetItemUIModel getValue() {
                return this.value;
            }
        }

        /* compiled from: XOPagingUIModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0003\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0003¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem$Custom;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem;", "content", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "getContent", "()Ljava/lang/Object;", "Ljava/lang/Object;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class Custom<T> implements ListItem<T> {
            private final T content;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Custom m19318boximpl(Object obj) {
                return new Custom(obj);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static <T> Object m19319constructorimpl(T t) {
                return t;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19320equalsimpl(Object obj, Object obj2) {
                return (obj2 instanceof Custom) && Intrinsics.areEqual(obj, ((Custom) obj2).getContent());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19321equalsimpl0(Object obj, Object obj2) {
                return Intrinsics.areEqual(obj, obj2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19322hashCodeimpl(Object obj) {
                if (obj == null) {
                    return 0;
                }
                return obj.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19323toStringimpl(Object obj) {
                return "Custom(content=" + obj + ")";
            }

            public boolean equals(Object obj) {
                return m19320equalsimpl(this.content, obj);
            }

            public int hashCode() {
                return m19322hashCodeimpl(this.content);
            }

            public String toString() {
                return m19323toStringimpl(this.content);
            }

            /* renamed from: unbox-impl, reason: not valid java name and from getter */
            public final /* synthetic */ Object getContent() {
                return this.content;
            }

            /* JADX WARN: Multi-variable type inference failed */
            private /* synthetic */ Custom(Object obj) {
                this.content = obj;
            }

            public final T getContent() {
                return this.content;
            }
        }
    }
}
