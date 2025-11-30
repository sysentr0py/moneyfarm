package com.moneyfarm.sections.instrument.discovery.advancedFilters.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.None;
import com.moneyfarm.domain.entities.portfolio.BreakdownIdType;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter;
import com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.Request;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;

/* compiled from: AdvancedFilterGroup.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 $2\u00020\u0001:\u0013\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$B\u001b\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\f\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\t\u0082\u0001\u0012%&'()*+,-./0123456¨\u00067"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "", "title", "", "infoMessage", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/FilterInfoMessage;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/FilterInfoMessage;)V", "getTitle", "()Ljava/lang/String;", "getInfoMessage", "()Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/FilterInfoMessage;", "id", "getId$annotations", "()V", "getId", "id$delegate", "Lkotlin/Lazy;", "MarketCap", "AssetClass", "Sector", "Region", "DividendYeld", "PeRatio", "Beta", "Fees", "EtfTypes", "Ter", "Issuer", "BondType", "AnnualInterest", "YeldMaturity", "CouponType", "CouponFrequency", "BondMaturity", "BondIssuer", "Companion", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AnnualInterest;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AssetClass;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Beta;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondIssuer;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondMaturity;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondType;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponFrequency;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponType;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$DividendYeld;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$EtfTypes;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Fees;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Issuer;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$MarketCap;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$PeRatio;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Region;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Sector;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Ter;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$YeldMaturity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AdvancedFilterGroup {

    /* renamed from: id$delegate, reason: from kotlin metadata */
    private final Lazy id;
    private final FilterInfoMessage infoMessage;
    private final String title;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<BreakdownIdType> assetClassFilter = CollectionsKt.listOf((Object[]) new BreakdownIdType[]{BreakdownIdType.CashAndShortTermGovernmentBonds, BreakdownIdType.DevelopedMarketsGovernmentBonds, BreakdownIdType.InflationLinkedBonds, BreakdownIdType.InvestmentGradeCorporateBonds, BreakdownIdType.HighYieldAndEmergingMarketsBonds, BreakdownIdType.DevelopedMarketsEquity, BreakdownIdType.EmergingMarketsEquity, BreakdownIdType.CommoditiesAndRealEstate, BreakdownIdType.MultiAsset, BreakdownIdType.IndividualBond, BreakdownIdType.Cash, BreakdownIdType.Other});
    private static final List<BreakdownIdType> sectorsFilters = CollectionsKt.listOf((Object[]) new BreakdownIdType[]{BreakdownIdType.ConsumerCyclicals, BreakdownIdType.Energy, BreakdownIdType.Finance, BreakdownIdType.ConsumerNonCyclicals, BreakdownIdType.Industrials, BreakdownIdType.NonEnergyMaterials, BreakdownIdType.Technology, BreakdownIdType.Telecommunications, BreakdownIdType.Utilities, BreakdownIdType.NonCorporate, BreakdownIdType.Other});
    private static final List<BreakdownIdType> geographyFilter = CollectionsKt.listOf((Object[]) new BreakdownIdType[]{BreakdownIdType.China, BreakdownIdType.EmergingExChina, BreakdownIdType.Eurozone, BreakdownIdType.Global, BreakdownIdType.Japan, BreakdownIdType.Other, BreakdownIdType.OtherDeveloped, BreakdownIdType.UnitedKingdom, BreakdownIdType.UnitStates});

    public /* synthetic */ AdvancedFilterGroup(String str, FilterInfoMessage filterInfoMessage, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, filterInfoMessage);
    }

    public static /* synthetic */ void getId$annotations() {
    }

    private AdvancedFilterGroup(String str, FilterInfoMessage filterInfoMessage) {
        this.title = str;
        this.infoMessage = filterInfoMessage;
        this.id = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String id_delegate$lambda$0;
                id_delegate$lambda$0 = AdvancedFilterGroup.id_delegate$lambda$0();
                return id_delegate$lambda$0;
            }
        });
    }

    public final FilterInfoMessage getInfoMessage() {
        return this.infoMessage;
    }

    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String id_delegate$lambda$0() {
        return Uuid.INSTANCE.random().toString();
    }

    public final String getId() {
        return (String) this.id.getValue();
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$MarketCap;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$MarketCap$Type;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MarketCap extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Chip<Type>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public MarketCap() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MarketCap copy$default(MarketCap marketCap, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = marketCap.filters;
            }
            return marketCap.copy(list);
        }

        public final List<AdvancedFilter.Chip<Type>> component1() {
            return this.filters;
        }

        public final MarketCap copy(List<AdvancedFilter.Chip<Type>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new MarketCap(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MarketCap) && Intrinsics.areEqual(this.filters, ((MarketCap) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "MarketCap(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ MarketCap(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                EnumEntries<Type> entries = Type.getEntries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                for (Type type : entries) {
                    arrayList.add(new AdvancedFilter.Chip(type, MfS.INSTANCE.m12700smithersCeaDx_A(type.getLabel(), new MfSParam[0])));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.Chip<Type>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarketCap(List<AdvancedFilter.Chip<Type>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13573getDiscoverExecutionOnlySearchFilterMarketCapJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13573getDiscoverExecutionOnlySearchFilterMarketCapJxLJQgU(), MfSSmithersKey.INSTANCE.m13574getDiscoverExecutionOnlySearchFilterMarketCapInfoJxLJQgU(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AdvancedFilterGroup.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$MarketCap$Type;", "", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "SMALL", "MID", "LARGE", "MEGA", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            private final String label;
            public static final Type SMALL = new Type("SMALL", 0, MfSSmithersKey.INSTANCE.m13584getDiscoverExecutionOnlySearchFilterMarketCapSmallJxLJQgU());
            public static final Type MID = new Type("MID", 1, MfSSmithersKey.INSTANCE.m13581getDiscoverExecutionOnlySearchFilterMarketCapMidJxLJQgU());
            public static final Type LARGE = new Type("LARGE", 2, MfSSmithersKey.INSTANCE.m13575getDiscoverExecutionOnlySearchFilterMarketCapLargeJxLJQgU());
            public static final Type MEGA = new Type("MEGA", 3, MfSSmithersKey.INSTANCE.m13578getDiscoverExecutionOnlySearchFilterMarketCapMegaJxLJQgU());

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{SMALL, MID, LARGE, MEGA};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            private Type(String str, int i, String str2) {
                this.label = str2;
            }

            /* renamed from: getLabel-JxLJQgU, reason: not valid java name and from getter */
            public final String getLabel() {
                return this.label;
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AssetClass;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AssetClass extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.CheckBox<BreakdownIdType>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public AssetClass() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AssetClass copy$default(AssetClass assetClass, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = assetClass.filters;
            }
            return assetClass.copy(list);
        }

        public final List<AdvancedFilter.CheckBox<BreakdownIdType>> component1() {
            return this.filters;
        }

        public final AssetClass copy(List<AdvancedFilter.CheckBox<BreakdownIdType>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new AssetClass(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetClass) && Intrinsics.areEqual(this.filters, ((AssetClass) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "AssetClass(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ AssetClass(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                List<BreakdownIdType> assetClassFilter = AdvancedFilterGroup.INSTANCE.getAssetClassFilter();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assetClassFilter, 10));
                for (BreakdownIdType breakdownIdType : assetClassFilter) {
                    arrayList.add(new AdvancedFilter.CheckBox(breakdownIdType, PortfolioAnalyticsUtils.INSTANCE.toLabel(breakdownIdType, Criteria.AssetType)));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.CheckBox<BreakdownIdType>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AssetClass(List<AdvancedFilter.CheckBox<BreakdownIdType>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13551getDiscoverExecutionOnlySearchFilterAssetClassJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Sector;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$MultiChip;", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Sector extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.MultiChip<BreakdownIdType>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public Sector() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Sector copy$default(Sector sector, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = sector.filters;
            }
            return sector.copy(list);
        }

        public final List<AdvancedFilter.MultiChip<BreakdownIdType>> component1() {
            return this.filters;
        }

        public final Sector copy(List<AdvancedFilter.MultiChip<BreakdownIdType>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new Sector(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Sector) && Intrinsics.areEqual(this.filters, ((Sector) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "Sector(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ Sector(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                List<BreakdownIdType> sectorsFilters = AdvancedFilterGroup.INSTANCE.getSectorsFilters();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sectorsFilters, 10));
                for (BreakdownIdType breakdownIdType : sectorsFilters) {
                    arrayList.add(new AdvancedFilter.MultiChip(breakdownIdType, PortfolioAnalyticsUtils.INSTANCE.toLabel(breakdownIdType, Criteria.Sector)));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.MultiChip<BreakdownIdType>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Sector(List<AdvancedFilter.MultiChip<BreakdownIdType>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13599getDiscoverExecutionOnlySearchFilterSectorsJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Region;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$MultiChip;", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Region extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.MultiChip<BreakdownIdType>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public Region() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Region copy$default(Region region, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = region.filters;
            }
            return region.copy(list);
        }

        public final List<AdvancedFilter.MultiChip<BreakdownIdType>> component1() {
            return this.filters;
        }

        public final Region copy(List<AdvancedFilter.MultiChip<BreakdownIdType>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new Region(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Region) && Intrinsics.areEqual(this.filters, ((Region) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "Region(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ Region(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                List<BreakdownIdType> geographyFilter = AdvancedFilterGroup.INSTANCE.getGeographyFilter();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(geographyFilter, 10));
                for (BreakdownIdType breakdownIdType : geographyFilter) {
                    arrayList.add(new AdvancedFilter.MultiChip(breakdownIdType, PortfolioAnalyticsUtils.INSTANCE.toLabel(breakdownIdType, Criteria.Geography)));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.MultiChip<BreakdownIdType>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Region(List<AdvancedFilter.MultiChip<BreakdownIdType>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13596getDiscoverExecutionOnlySearchFilterRegionsJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$DividendYeld;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "Larrow/core/None;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class DividendYeld extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Range<None>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public DividendYeld() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DividendYeld copy$default(DividendYeld dividendYeld, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = dividendYeld.filters;
            }
            return dividendYeld.copy(list);
        }

        public final List<AdvancedFilter.Range<None>> component1() {
            return this.filters;
        }

        public final DividendYeld copy(List<AdvancedFilter.Range<None>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new DividendYeld(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DividendYeld) && Intrinsics.areEqual(this.filters, ((DividendYeld) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "DividendYeld(filters=" + this.filters + ")";
        }

        public final List<AdvancedFilter.Range<None>> getFilters() {
            return this.filters;
        }

        public /* synthetic */ DividendYeld(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.listOf(new AdvancedFilter.Range(None.INSTANCE, 0.0f, 10.0f, null, null, 24, null)) : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DividendYeld(List<AdvancedFilter.Range<None>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13563getDiscoverExecutionOnlySearchFilterDividendYieldJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13563getDiscoverExecutionOnlySearchFilterDividendYieldJxLJQgU(), MfSSmithersKey.INSTANCE.m13564xf664debc(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$PeRatio;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "Larrow/core/None;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PeRatio extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Range<None>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public PeRatio() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PeRatio copy$default(PeRatio peRatio, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = peRatio.filters;
            }
            return peRatio.copy(list);
        }

        public final List<AdvancedFilter.Range<None>> component1() {
            return this.filters;
        }

        public final PeRatio copy(List<AdvancedFilter.Range<None>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new PeRatio(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PeRatio) && Intrinsics.areEqual(this.filters, ((PeRatio) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "PeRatio(filters=" + this.filters + ")";
        }

        public final List<AdvancedFilter.Range<None>> getFilters() {
            return this.filters;
        }

        public /* synthetic */ PeRatio(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.listOf(new AdvancedFilter.Range(None.INSTANCE, 0.0f, 50.0f, null, null, 24, null)) : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PeRatio(List<AdvancedFilter.Range<None>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13594getDiscoverExecutionOnlySearchFilterPeRatioJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13594getDiscoverExecutionOnlySearchFilterPeRatioJxLJQgU(), MfSSmithersKey.INSTANCE.m13595getDiscoverExecutionOnlySearchFilterPeRatioInfoMarkdownJxLJQgU(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Beta;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "Larrow/core/None;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Beta extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Range<None>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public Beta() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Beta copy$default(Beta beta, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = beta.filters;
            }
            return beta.copy(list);
        }

        public final List<AdvancedFilter.Range<None>> component1() {
            return this.filters;
        }

        public final Beta copy(List<AdvancedFilter.Range<None>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new Beta(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Beta) && Intrinsics.areEqual(this.filters, ((Beta) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "Beta(filters=" + this.filters + ")";
        }

        public final List<AdvancedFilter.Range<None>> getFilters() {
            return this.filters;
        }

        public /* synthetic */ Beta(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.listOf(new AdvancedFilter.Range(None.INSTANCE, -1.0f, 4.0f, null, null, 24, null)) : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Beta(List<AdvancedFilter.Range<None>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13554getDiscoverExecutionOnlySearchFilterBetaJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13554getDiscoverExecutionOnlySearchFilterBetaJxLJQgU(), MfSSmithersKey.INSTANCE.m13555getDiscoverExecutionOnlySearchFilterBetaInfoMarkdownJxLJQgU(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Fees;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Fees extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Chip<PortfolioApplicationEntity.OrderType>> filters;

        /* compiled from: AdvancedFilterGroup.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PortfolioApplicationEntity.OrderType.values().length];
                try {
                    iArr[PortfolioApplicationEntity.OrderType.Recurring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PortfolioApplicationEntity.OrderType.OneOff.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Fees() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Fees copy$default(Fees fees, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = fees.filters;
            }
            return fees.copy(list);
        }

        public final List<AdvancedFilter.Chip<PortfolioApplicationEntity.OrderType>> component1() {
            return this.filters;
        }

        public final Fees copy(List<AdvancedFilter.Chip<PortfolioApplicationEntity.OrderType>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new Fees(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Fees) && Intrinsics.areEqual(this.filters, ((Fees) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "Fees(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ Fees(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            String m13593getDiscoverExecutionOnlySearchFilterNoFeesRegularOrderJxLJQgU;
            if ((i & 1) != 0) {
                EnumEntries<PortfolioApplicationEntity.OrderType> entries = PortfolioApplicationEntity.OrderType.getEntries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                for (PortfolioApplicationEntity.OrderType orderType : entries) {
                    MfS.Companion companion = MfS.INSTANCE;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[orderType.ordinal()];
                    if (i2 == 1) {
                        m13593getDiscoverExecutionOnlySearchFilterNoFeesRegularOrderJxLJQgU = MfSSmithersKey.INSTANCE.m13593getDiscoverExecutionOnlySearchFilterNoFeesRegularOrderJxLJQgU();
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m13593getDiscoverExecutionOnlySearchFilterNoFeesRegularOrderJxLJQgU = MfSSmithersKey.INSTANCE.m13592getDiscoverExecutionOnlySearchFilterNoFeesOneOffJxLJQgU();
                    }
                    arrayList.add(new AdvancedFilter.Chip(orderType, companion.m12700smithersCeaDx_A(m13593getDiscoverExecutionOnlySearchFilterNoFeesRegularOrderJxLJQgU, new MfSParam[0])));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.Chip<PortfolioApplicationEntity.OrderType>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Fees(List<AdvancedFilter.Chip<PortfolioApplicationEntity.OrderType>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13591getDiscoverExecutionOnlySearchFilterNoFeesJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$EtfTypes;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EtfTypes extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Chip<DetailedInstrumentEntity.EtpType>> filters;

        /* compiled from: AdvancedFilterGroup.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DetailedInstrumentEntity.EtpType.values().length];
                try {
                    iArr[DetailedInstrumentEntity.EtpType.NOTE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DetailedInstrumentEntity.EtpType.COMMODITY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DetailedInstrumentEntity.EtpType.FUND.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public EtfTypes() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EtfTypes copy$default(EtfTypes etfTypes, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = etfTypes.filters;
            }
            return etfTypes.copy(list);
        }

        public final List<AdvancedFilter.Chip<DetailedInstrumentEntity.EtpType>> component1() {
            return this.filters;
        }

        public final EtfTypes copy(List<AdvancedFilter.Chip<DetailedInstrumentEntity.EtpType>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new EtfTypes(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EtfTypes) && Intrinsics.areEqual(this.filters, ((EtfTypes) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "EtfTypes(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ EtfTypes(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            String m13569getDiscoverExecutionOnlySearchFilterEtfTypesNoteJxLJQgU;
            if ((i & 1) != 0) {
                EnumEntries<DetailedInstrumentEntity.EtpType> entries = DetailedInstrumentEntity.EtpType.getEntries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                for (DetailedInstrumentEntity.EtpType etpType : entries) {
                    MfS.Companion companion = MfS.INSTANCE;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[etpType.ordinal()];
                    if (i2 == 1) {
                        m13569getDiscoverExecutionOnlySearchFilterEtfTypesNoteJxLJQgU = MfSSmithersKey.INSTANCE.m13569getDiscoverExecutionOnlySearchFilterEtfTypesNoteJxLJQgU();
                    } else if (i2 == 2) {
                        m13569getDiscoverExecutionOnlySearchFilterEtfTypesNoteJxLJQgU = MfSSmithersKey.INSTANCE.m13567getDiscoverExecutionOnlySearchFilterEtfTypesCommodityJxLJQgU();
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m13569getDiscoverExecutionOnlySearchFilterEtfTypesNoteJxLJQgU = MfSSmithersKey.INSTANCE.m13568getDiscoverExecutionOnlySearchFilterEtfTypesFundJxLJQgU();
                    }
                    arrayList.add(new AdvancedFilter.Chip(etpType, companion.m12700smithersCeaDx_A(m13569getDiscoverExecutionOnlySearchFilterEtfTypesNoteJxLJQgU, new MfSParam[0])));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.Chip<DetailedInstrumentEntity.EtpType>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public EtfTypes(List<AdvancedFilter.Chip<DetailedInstrumentEntity.EtpType>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13566getDiscoverExecutionOnlySearchFilterEtfTypesJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Ter;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "Larrow/core/None;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Ter extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Range<None>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public Ter() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Ter copy$default(Ter ter, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = ter.filters;
            }
            return ter.copy(list);
        }

        public final List<AdvancedFilter.Range<None>> component1() {
            return this.filters;
        }

        public final Ter copy(List<AdvancedFilter.Range<None>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new Ter(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ter) && Intrinsics.areEqual(this.filters, ((Ter) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "Ter(filters=" + this.filters + ")";
        }

        public final List<AdvancedFilter.Range<None>> getFilters() {
            return this.filters;
        }

        public /* synthetic */ Ter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.listOf(new AdvancedFilter.Range(None.INSTANCE, 0.0f, 4.0f, null, null, 24, null)) : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ter(List<AdvancedFilter.Range<None>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13602getDiscoverExecutionOnlySearchFilterTerJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13602getDiscoverExecutionOnlySearchFilterTerJxLJQgU(), MfSSmithersKey.INSTANCE.m13603getDiscoverExecutionOnlySearchFilterTerInfoMarkdownJxLJQgU(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Issuer;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Issuer$EtfIssuer;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "EtfIssuer", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Issuer extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.CheckBox<EtfIssuer>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public Issuer() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Issuer copy$default(Issuer issuer, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = issuer.filters;
            }
            return issuer.copy(list);
        }

        public final List<AdvancedFilter.CheckBox<EtfIssuer>> component1() {
            return this.filters;
        }

        public final Issuer copy(List<AdvancedFilter.CheckBox<EtfIssuer>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new Issuer(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Issuer) && Intrinsics.areEqual(this.filters, ((Issuer) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "Issuer(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ Issuer(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                EnumEntries<EtfIssuer> entries = EtfIssuer.getEntries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                for (EtfIssuer etfIssuer : entries) {
                    arrayList.add(new AdvancedFilter.CheckBox(etfIssuer, etfIssuer.getLabelId()));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.CheckBox<EtfIssuer>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Issuer(List<AdvancedFilter.CheckBox<EtfIssuer>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13570getDiscoverExecutionOnlySearchFilterIssuerJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AdvancedFilterGroup.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Issuer$EtfIssuer;", "", "id", "", "labelId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabelId", "AMUNDI", "AXA", "BNP_PARIBAS", "FIDELITY", "FINECO", "FIRST_TRUST", "FRANKLIN", "GLOBAL_X", "HANETF", "HSBC", "INVESCO", "ISHARES", "JPMORGAN", "KRANESHARES", "L_AND_G", "OSSIAM", "PIMCO", "RIZE", "SPDR", "UBS", "VANECK", "VANGUARD", "WISDOMTREE", "XTRACKERS", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class EtfIssuer {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ EtfIssuer[] $VALUES;
            public static final EtfIssuer AMUNDI = new EtfIssuer("AMUNDI", 0, "Amundi", "Amundi");
            public static final EtfIssuer AXA = new EtfIssuer("AXA", 1, "AXA", "AXA");
            public static final EtfIssuer BNP_PARIBAS = new EtfIssuer("BNP_PARIBAS", 2, "BNP Paribas", "BNP Paribas");
            public static final EtfIssuer FIDELITY = new EtfIssuer("FIDELITY", 3, "Fidelity", "Fidelity");
            public static final EtfIssuer FINECO = new EtfIssuer("FINECO", 4, "Fineco", "Fineco");
            public static final EtfIssuer FIRST_TRUST = new EtfIssuer("FIRST_TRUST", 5, "First Trust", "First Trust");
            public static final EtfIssuer FRANKLIN = new EtfIssuer("FRANKLIN", 6, "Franklin", "Franklin");
            public static final EtfIssuer GLOBAL_X = new EtfIssuer("GLOBAL_X", 7, "Global X", "Global X");
            public static final EtfIssuer HANETF = new EtfIssuer("HANETF", 8, "HANetf", "HANetf");
            public static final EtfIssuer HSBC = new EtfIssuer("HSBC", 9, "HSBC", "HSBC");
            public static final EtfIssuer INVESCO = new EtfIssuer("INVESCO", 10, "Invesco", "Invesco");
            public static final EtfIssuer ISHARES = new EtfIssuer("ISHARES", 11, "iShares", "iShares");
            public static final EtfIssuer JPMORGAN = new EtfIssuer("JPMORGAN", 12, "JPMorgan", "JPMorgan");
            public static final EtfIssuer KRANESHARES = new EtfIssuer("KRANESHARES", 13, "KraneShares", "KraneShares");
            public static final EtfIssuer L_AND_G = new EtfIssuer("L_AND_G", 14, "L&G", "L&G");
            public static final EtfIssuer OSSIAM = new EtfIssuer("OSSIAM", 15, "Ossiam", "Ossiam");
            public static final EtfIssuer PIMCO = new EtfIssuer("PIMCO", 16, "PIMCO", "PIMCO");
            public static final EtfIssuer RIZE = new EtfIssuer("RIZE", 17, "Rize", "Rize");
            public static final EtfIssuer SPDR = new EtfIssuer("SPDR", 18, "SPDR", "SPDR");
            public static final EtfIssuer UBS = new EtfIssuer("UBS", 19, "UBS", "UBS");
            public static final EtfIssuer VANECK = new EtfIssuer("VANECK", 20, "VanEck", "VanEck");
            public static final EtfIssuer VANGUARD = new EtfIssuer("VANGUARD", 21, "Vanguard", "Vanguard");
            public static final EtfIssuer WISDOMTREE = new EtfIssuer("WISDOMTREE", 22, "WisdomTree", "WisdomTree");
            public static final EtfIssuer XTRACKERS = new EtfIssuer("XTRACKERS", 23, "Xtrackers", "Xtrackers");
            private final String id;
            private final String labelId;

            private static final /* synthetic */ EtfIssuer[] $values() {
                return new EtfIssuer[]{AMUNDI, AXA, BNP_PARIBAS, FIDELITY, FINECO, FIRST_TRUST, FRANKLIN, GLOBAL_X, HANETF, HSBC, INVESCO, ISHARES, JPMORGAN, KRANESHARES, L_AND_G, OSSIAM, PIMCO, RIZE, SPDR, UBS, VANECK, VANGUARD, WISDOMTREE, XTRACKERS};
            }

            public static EnumEntries<EtfIssuer> getEntries() {
                return $ENTRIES;
            }

            public static EtfIssuer valueOf(String str) {
                return (EtfIssuer) Enum.valueOf(EtfIssuer.class, str);
            }

            public static EtfIssuer[] values() {
                return (EtfIssuer[]) $VALUES.clone();
            }

            private EtfIssuer(String str, int i, String str2, String str3) {
                this.id = str2;
                this.labelId = str3;
            }

            public final String getId() {
                return this.id;
            }

            public final String getLabelId() {
                return this.labelId;
            }

            static {
                EtfIssuer[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondType;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondType$Type;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BondType extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Chip<Type>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public BondType() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BondType copy$default(BondType bondType, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bondType.filters;
            }
            return bondType.copy(list);
        }

        public final List<AdvancedFilter.Chip<Type>> component1() {
            return this.filters;
        }

        public final BondType copy(List<AdvancedFilter.Chip<Type>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new BondType(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BondType) && Intrinsics.areEqual(this.filters, ((BondType) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "BondType(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ BondType(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                EnumEntries<Type> entries = Type.getEntries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                for (Type type : entries) {
                    arrayList.add(new AdvancedFilter.Chip(type, MfS.INSTANCE.m12700smithersCeaDx_A(type.getLabel(), new MfSParam[0])));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.Chip<Type>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BondType(List<AdvancedFilter.Chip<Type>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13604getDiscoverExecutionOnlySearchFilterTypeBondJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AdvancedFilterGroup.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondType$Type;", "", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "GOVERNATIVE", "CORPORATE", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            private final String label;
            public static final Type GOVERNATIVE = new Type("GOVERNATIVE", 0, MfSSmithersKey.INSTANCE.m13606getDiscoverExecutionOnlySearchFilterTypeBondGovernativeJxLJQgU());
            public static final Type CORPORATE = new Type("CORPORATE", 1, MfSSmithersKey.INSTANCE.m13605getDiscoverExecutionOnlySearchFilterTypeBondCorporateJxLJQgU());

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{GOVERNATIVE, CORPORATE};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            private Type(String str, int i, String str2) {
                this.label = str2;
            }

            /* renamed from: getLabel-JxLJQgU, reason: not valid java name and from getter */
            public final String getLabel() {
                return this.label;
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AnnualInterest;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "Larrow/core/None;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AnnualInterest extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Range<None>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public AnnualInterest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnnualInterest copy$default(AnnualInterest annualInterest, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = annualInterest.filters;
            }
            return annualInterest.copy(list);
        }

        public final List<AdvancedFilter.Range<None>> component1() {
            return this.filters;
        }

        public final AnnualInterest copy(List<AdvancedFilter.Range<None>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new AnnualInterest(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnnualInterest) && Intrinsics.areEqual(this.filters, ((AnnualInterest) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "AnnualInterest(filters=" + this.filters + ")";
        }

        public final List<AdvancedFilter.Range<None>> getFilters() {
            return this.filters;
        }

        public /* synthetic */ AnnualInterest(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.listOf(new AdvancedFilter.Range(None.INSTANCE, 0.0f, 10.0f, null, null, 24, null)) : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnnualInterest(List<AdvancedFilter.Range<None>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13548getDiscoverExecutionOnlySearchFilterAnnualInterestJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13548getDiscoverExecutionOnlySearchFilterAnnualInterestJxLJQgU(), MfSSmithersKey.INSTANCE.m13549xe284ee31(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$YeldMaturity;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "Larrow/core/None;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class YeldMaturity extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Range<None>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public YeldMaturity() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ YeldMaturity copy$default(YeldMaturity yeldMaturity, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = yeldMaturity.filters;
            }
            return yeldMaturity.copy(list);
        }

        public final List<AdvancedFilter.Range<None>> component1() {
            return this.filters;
        }

        public final YeldMaturity copy(List<AdvancedFilter.Range<None>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new YeldMaturity(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof YeldMaturity) && Intrinsics.areEqual(this.filters, ((YeldMaturity) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "YeldMaturity(filters=" + this.filters + ")";
        }

        public final List<AdvancedFilter.Range<None>> getFilters() {
            return this.filters;
        }

        public /* synthetic */ YeldMaturity(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.listOf(new AdvancedFilter.Range(None.INSTANCE, 0.0f, 10.0f, null, null, 24, null)) : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public YeldMaturity(List<AdvancedFilter.Range<None>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13607getDiscoverExecutionOnlySearchFilterYieldMaturityJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13607getDiscoverExecutionOnlySearchFilterYieldMaturityJxLJQgU(), MfSSmithersKey.INSTANCE.m13608x3f5d781c(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponType;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$MultiChip;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CouponType extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.MultiChip<DetailedInstrumentEntity.InterestType>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public CouponType() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CouponType copy$default(CouponType couponType, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = couponType.filters;
            }
            return couponType.copy(list);
        }

        public final List<AdvancedFilter.MultiChip<DetailedInstrumentEntity.InterestType>> component1() {
            return this.filters;
        }

        public final CouponType copy(List<AdvancedFilter.MultiChip<DetailedInstrumentEntity.InterestType>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new CouponType(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CouponType) && Intrinsics.areEqual(this.filters, ((CouponType) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "CouponType(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ CouponType(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                EnumEntries<DetailedInstrumentEntity.InterestType> entries = DetailedInstrumentEntity.InterestType.getEntries();
                ArrayList arrayList = new ArrayList();
                for (Object obj : entries) {
                    if (((DetailedInstrumentEntity.InterestType) obj) != DetailedInstrumentEntity.InterestType.Unknown) {
                        arrayList.add(obj);
                    }
                }
                ArrayList<DetailedInstrumentEntity.InterestType> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (DetailedInstrumentEntity.InterestType interestType : arrayList2) {
                    String description = InstrumentUtils.INSTANCE.toDescription(interestType);
                    if (description == null) {
                        description = "";
                    }
                    arrayList3.add(new AdvancedFilter.MultiChip(interestType, description));
                }
                list = arrayList3;
            }
        }

        public final List<AdvancedFilter.MultiChip<DetailedInstrumentEntity.InterestType>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CouponType(List<AdvancedFilter.MultiChip<DetailedInstrumentEntity.InterestType>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13560getDiscoverExecutionOnlySearchFilterCouponTypeJxLJQgU(), new MfSParam[0]), new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13560getDiscoverExecutionOnlySearchFilterCouponTypeJxLJQgU(), MfSSmithersKey.INSTANCE.m13561xf65a1188(), null, 4, null), null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponFrequency;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CouponFrequency extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.CheckBox<DetailedInstrumentEntity.DateFrequency>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public CouponFrequency() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CouponFrequency copy$default(CouponFrequency couponFrequency, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = couponFrequency.filters;
            }
            return couponFrequency.copy(list);
        }

        public final List<AdvancedFilter.CheckBox<DetailedInstrumentEntity.DateFrequency>> component1() {
            return this.filters;
        }

        public final CouponFrequency copy(List<AdvancedFilter.CheckBox<DetailedInstrumentEntity.DateFrequency>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new CouponFrequency(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CouponFrequency) && Intrinsics.areEqual(this.filters, ((CouponFrequency) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "CouponFrequency(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ CouponFrequency(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                EnumEntries<DetailedInstrumentEntity.DateFrequency> entries = DetailedInstrumentEntity.DateFrequency.getEntries();
                ArrayList arrayList = new ArrayList();
                for (Object obj : entries) {
                    if (((DetailedInstrumentEntity.DateFrequency) obj) != DetailedInstrumentEntity.DateFrequency.UNKNOWN) {
                        arrayList.add(obj);
                    }
                }
                ArrayList<DetailedInstrumentEntity.DateFrequency> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (DetailedInstrumentEntity.DateFrequency dateFrequency : arrayList2) {
                    arrayList3.add(new AdvancedFilter.CheckBox(dateFrequency, InstrumentUtils.INSTANCE.toDescription(dateFrequency)));
                }
                list = arrayList3;
            }
        }

        public final List<AdvancedFilter.CheckBox<DetailedInstrumentEntity.DateFrequency>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public CouponFrequency(List<AdvancedFilter.CheckBox<DetailedInstrumentEntity.DateFrequency>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13557getDiscoverExecutionOnlySearchFilterCouponFrequencyJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondMaturity;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "Larrow/core/None;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BondMaturity extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.Range<None>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public BondMaturity() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BondMaturity copy$default(BondMaturity bondMaturity, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bondMaturity.filters;
            }
            return bondMaturity.copy(list);
        }

        public final List<AdvancedFilter.Range<None>> component1() {
            return this.filters;
        }

        public final BondMaturity copy(List<AdvancedFilter.Range<None>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new BondMaturity(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BondMaturity) && Intrinsics.areEqual(this.filters, ((BondMaturity) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "BondMaturity(filters=" + this.filters + ")";
        }

        public final List<AdvancedFilter.Range<None>> getFilters() {
            return this.filters;
        }

        public /* synthetic */ BondMaturity(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.listOf(new AdvancedFilter.Range(None.INSTANCE, LocalDate.now().getYear(), 2070.0f, null, null, 24, null)) : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BondMaturity(List<AdvancedFilter.Range<None>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13587getDiscoverExecutionOnlySearchFilterMaturityJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondIssuer;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", ECommerceParamNames.FILTERS, "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondIssuer$Issuer;", "<init>", "(Ljava/util/List;)V", "getFilters", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Issuer", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BondIssuer extends AdvancedFilterGroup {
        public static final int $stable = 0;
        private final List<AdvancedFilter.CheckBox<Issuer>> filters;

        /* JADX WARN: Multi-variable type inference failed */
        public BondIssuer() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BondIssuer copy$default(BondIssuer bondIssuer, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bondIssuer.filters;
            }
            return bondIssuer.copy(list);
        }

        public final List<AdvancedFilter.CheckBox<Issuer>> component1() {
            return this.filters;
        }

        public final BondIssuer copy(List<AdvancedFilter.CheckBox<Issuer>> filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new BondIssuer(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BondIssuer) && Intrinsics.areEqual(this.filters, ((BondIssuer) other).filters);
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        public String toString() {
            return "BondIssuer(filters=" + this.filters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ BondIssuer(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
            if ((i & 1) != 0) {
                EnumEntries<Issuer> entries = Issuer.getEntries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                for (Issuer issuer : entries) {
                    arrayList.add(new AdvancedFilter.CheckBox(issuer, issuer.getLabel()));
                }
                list = arrayList;
            }
        }

        public final List<AdvancedFilter.CheckBox<Issuer>> getFilters() {
            return this.filters;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BondIssuer(List<AdvancedFilter.CheckBox<Issuer>> filters) {
            super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13570getDiscoverExecutionOnlySearchFilterIssuerJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AdvancedFilterGroup.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondIssuer$Issuer;", "", "id", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "AUSTRIA", "BULGARIA", "FRANCE", "GERMANY", "ITALY", "NETHERLANDS", "POLAND", "ROMANIA", "SPAIN", "UNITED_KINGDOM", "EUROPEAN_UNION", "EURO_INV_BANK", "EFSF", "KREDINTANST_WIE", "GOLDMAN_SACHS", "GOLDMAN_SACHS_FIN", "GOLDMAN_SACHS_GRP", "GOLDMAN_SACHS_GROUP", "MEDIOBANCA", "COOPERATIVE_RABOB", "BMW_FINANCE", "BMW_US_CAPITAL", "DEUTSCHE_TELEKOM", "EON", "ORANGE", "VW_LEASING", "VW_FINANCIAL", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Issuer {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Issuer[] $VALUES;
            private final String id;
            private final String label;
            public static final Issuer AUSTRIA = new Issuer("AUSTRIA", 0, "AUSTRIA(REP OF);Austria", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.AT"), new MfSParam[0]));
            public static final Issuer BULGARIA = new Issuer("BULGARIA", 1, "BULGARIA(NAT REP);Bulgaria", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.BG"), new MfSParam[0]));
            public static final Issuer FRANCE = new Issuer("FRANCE", 2, "FRANCE(GOVT OF);France", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.FR"), new MfSParam[0]));
            public static final Issuer GERMANY = new Issuer("GERMANY", 3, "GERMANY(FED REP);Germany", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.DE"), new MfSParam[0]));
            public static final Issuer ITALY = new Issuer("ITALY", 4, "ITALY(REP OF);Italy", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.IT"), new MfSParam[0]));
            public static final Issuer NETHERLANDS = new Issuer("NETHERLANDS", 5, "NETHERLANDS KING;Netherlands", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.NL"), new MfSParam[0]));
            public static final Issuer POLAND = new Issuer("POLAND", 6, "POLAND(REP OF);Poland", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.PL"), new MfSParam[0]));
            public static final Issuer ROMANIA = new Issuer("ROMANIA", 7, "ROMANIA(REP OF);Romania", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.RO"), new MfSParam[0]));
            public static final Issuer SPAIN = new Issuer("SPAIN", 8, "SPAIN(KINGDOM OF);Spain", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.ES"), new MfSParam[0]));
            public static final Issuer UNITED_KINGDOM = new Issuer("UNITED_KINGDOM", 9, "UK(GOVT OF);United Kingdom", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.GB"), new MfSParam[0]));
            public static final Issuer EUROPEAN_UNION = new Issuer("EUROPEAN_UNION", 10, "EUROPEAN UNION;European Union", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("countries.EU"), new MfSParam[0]));
            public static final Issuer EURO_INV_BANK = new Issuer("EURO_INV_BANK", 11, "EURO INV BANK;Euro Inv. Bank", "Euro Inv. Bank");
            public static final Issuer EFSF = new Issuer("EFSF", 12, "EUROP FIN STAB FAC;Europe", "European Financial Stability Facility");
            public static final Issuer KREDINTANST_WIE = new Issuer("KREDINTANST_WIE", 13, "KREDITANST FUR WIE;Kreditanst fur wie", "Kreditanst fur wie");
            public static final Issuer GOLDMAN_SACHS = new Issuer("GOLDMAN_SACHS", 14, "Goldman Sachs;Goldman Sachs", "Goldman Sachs");
            public static final Issuer GOLDMAN_SACHS_FIN = new Issuer("GOLDMAN_SACHS_FIN", 15, "GOLDMAN SACHS FIN.;Goldman Sachs", "Goldman Sachs Financial");
            public static final Issuer GOLDMAN_SACHS_GRP = new Issuer("GOLDMAN_SACHS_GRP", 16, "GOLDMAN SACHS GRP;Goldman Sachs", "Goldman Sachs Grp");
            public static final Issuer GOLDMAN_SACHS_GROUP = new Issuer("GOLDMAN_SACHS_GROUP", 17, "The Goldman Sachs Group, Inc.;Goldman Sachs", "Goldman Sachs Group");
            public static final Issuer MEDIOBANCA = new Issuer("MEDIOBANCA", 18, "MEDIOBANCA SPA;Mediobanca SPA", "Mediobanca SPA");
            public static final Issuer COOPERATIVE_RABOB = new Issuer("COOPERATIVE_RABOB", 19, "COOPERATIEVE RABOB;Cooperative Rabob", "Cooperative Rabob");
            public static final Issuer BMW_FINANCE = new Issuer("BMW_FINANCE", 20, "BMW FINANCE NV;BMW Finance", "BMW Finance");
            public static final Issuer BMW_US_CAPITAL = new Issuer("BMW_US_CAPITAL", 21, "BMW US CAPITAL LLC;BMW US Capital", "BMW US Capital");
            public static final Issuer DEUTSCHE_TELEKOM = new Issuer("DEUTSCHE_TELEKOM", 22, "DEUTSCHE TELEKOM I;Deutsche Telekom", "Deutsche Telekom");
            public static final Issuer EON = new Issuer("EON", 23, "E.ON INTERNATIONAL;", "E.ON");
            public static final Issuer ORANGE = new Issuer("ORANGE", 24, "ORANGE;Orange", "Orange");
            public static final Issuer VW_LEASING = new Issuer("VW_LEASING", 25, "VOLKSWAGEN LEASING;Volkswagen", "Volkswagen Leasing");
            public static final Issuer VW_FINANCIAL = new Issuer("VW_FINANCIAL", 26, "VOLKSWGN FIN SV AG;Volkswagen", "Volkswagen Financial Service");

            private static final /* synthetic */ Issuer[] $values() {
                return new Issuer[]{AUSTRIA, BULGARIA, FRANCE, GERMANY, ITALY, NETHERLANDS, POLAND, ROMANIA, SPAIN, UNITED_KINGDOM, EUROPEAN_UNION, EURO_INV_BANK, EFSF, KREDINTANST_WIE, GOLDMAN_SACHS, GOLDMAN_SACHS_FIN, GOLDMAN_SACHS_GRP, GOLDMAN_SACHS_GROUP, MEDIOBANCA, COOPERATIVE_RABOB, BMW_FINANCE, BMW_US_CAPITAL, DEUTSCHE_TELEKOM, EON, ORANGE, VW_LEASING, VW_FINANCIAL};
            }

            public static EnumEntries<Issuer> getEntries() {
                return $ENTRIES;
            }

            public static Issuer valueOf(String str) {
                return (Issuer) Enum.valueOf(Issuer.class, str);
            }

            public static Issuer[] values() {
                return (Issuer[]) $VALUES.clone();
            }

            private Issuer(String str, int i, String str2, String str3) {
                this.id = str2;
                this.label = str3;
            }

            public final String getId() {
                return this.id;
            }

            public final String getLabel() {
                return this.label;
            }

            static {
                Issuer[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Companion;", "", "<init>", "()V", "assetClassFilter", "", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "getAssetClassFilter", "()Ljava/util/List;", "sectorsFilters", "getSectorsFilters", "geographyFilter", "getGeographyFilter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<BreakdownIdType> getAssetClassFilter() {
            return AdvancedFilterGroup.assetClassFilter;
        }

        public final List<BreakdownIdType> getSectorsFilters() {
            return AdvancedFilterGroup.sectorsFilters;
        }

        public final List<BreakdownIdType> getGeographyFilter() {
            return AdvancedFilterGroup.geographyFilter;
        }
    }
}
