package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.sections.dashboard.investments.InvestmentsCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderRow.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001,BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0018\u0010\t\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u001b\u0010\"\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r\u0018\u00010\nHÆ\u0003J\t\u0010#\u001a\u00020\u000fHÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R#\u0010\t\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "totalMarketValueLabel", "", "totalMarketValue", "Ljava/math/BigDecimal;", "netContributionLabel", "netContribution", "profitAndLoss", "quickActions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsQuickActionUIModel;", "historicalValueState", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/List;Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;)V", "getTotalMarketValueLabel", "()Ljava/lang/String;", "getTotalMarketValue", "()Ljava/math/BigDecimal;", "getNetContributionLabel", "getNetContribution", "getProfitAndLoss", "getQuickActions", "()Ljava/util/List;", "getHistoricalValueState", "()Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "HistoricalValueState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class HeaderRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final HistoricalValueState historicalValueState;
    private final BigDecimal netContribution;
    private final String netContributionLabel;
    private final BigDecimal profitAndLoss;
    private final List<QuickActionUIModel<InvestmentsCustomClickAction>> quickActions;
    private final BigDecimal totalMarketValue;
    private final String totalMarketValueLabel;

    public static /* synthetic */ HeaderRow copy$default(HeaderRow headerRow, String str, BigDecimal bigDecimal, String str2, BigDecimal bigDecimal2, BigDecimal bigDecimal3, List list, HistoricalValueState historicalValueState, int i, Object obj) {
        if ((i & 1) != 0) {
            str = headerRow.totalMarketValueLabel;
        }
        if ((i & 2) != 0) {
            bigDecimal = headerRow.totalMarketValue;
        }
        if ((i & 4) != 0) {
            str2 = headerRow.netContributionLabel;
        }
        if ((i & 8) != 0) {
            bigDecimal2 = headerRow.netContribution;
        }
        if ((i & 16) != 0) {
            bigDecimal3 = headerRow.profitAndLoss;
        }
        if ((i & 32) != 0) {
            list = headerRow.quickActions;
        }
        if ((i & 64) != 0) {
            historicalValueState = headerRow.historicalValueState;
        }
        List list2 = list;
        HistoricalValueState historicalValueState2 = historicalValueState;
        BigDecimal bigDecimal4 = bigDecimal3;
        String str3 = str2;
        return headerRow.copy(str, bigDecimal, str3, bigDecimal2, bigDecimal4, list2, historicalValueState2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTotalMarketValueLabel() {
        return this.totalMarketValueLabel;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getTotalMarketValue() {
        return this.totalMarketValue;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNetContributionLabel() {
        return this.netContributionLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getNetContribution() {
        return this.netContribution;
    }

    /* renamed from: component5, reason: from getter */
    public final BigDecimal getProfitAndLoss() {
        return this.profitAndLoss;
    }

    public final List<QuickActionUIModel<InvestmentsCustomClickAction>> component6() {
        return this.quickActions;
    }

    /* renamed from: component7, reason: from getter */
    public final HistoricalValueState getHistoricalValueState() {
        return this.historicalValueState;
    }

    public final HeaderRow copy(String totalMarketValueLabel, BigDecimal totalMarketValue, String netContributionLabel, BigDecimal netContribution, BigDecimal profitAndLoss, List<QuickActionUIModel<InvestmentsCustomClickAction>> quickActions, HistoricalValueState historicalValueState) {
        Intrinsics.checkNotNullParameter(totalMarketValueLabel, "totalMarketValueLabel");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        Intrinsics.checkNotNullParameter(netContributionLabel, "netContributionLabel");
        Intrinsics.checkNotNullParameter(profitAndLoss, "profitAndLoss");
        Intrinsics.checkNotNullParameter(historicalValueState, "historicalValueState");
        return new HeaderRow(totalMarketValueLabel, totalMarketValue, netContributionLabel, netContribution, profitAndLoss, quickActions, historicalValueState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderRow)) {
            return false;
        }
        HeaderRow headerRow = (HeaderRow) other;
        return Intrinsics.areEqual(this.totalMarketValueLabel, headerRow.totalMarketValueLabel) && Intrinsics.areEqual(this.totalMarketValue, headerRow.totalMarketValue) && Intrinsics.areEqual(this.netContributionLabel, headerRow.netContributionLabel) && Intrinsics.areEqual(this.netContribution, headerRow.netContribution) && Intrinsics.areEqual(this.profitAndLoss, headerRow.profitAndLoss) && Intrinsics.areEqual(this.quickActions, headerRow.quickActions) && Intrinsics.areEqual(this.historicalValueState, headerRow.historicalValueState);
    }

    public int hashCode() {
        int hashCode = ((((this.totalMarketValueLabel.hashCode() * 31) + this.totalMarketValue.hashCode()) * 31) + this.netContributionLabel.hashCode()) * 31;
        BigDecimal bigDecimal = this.netContribution;
        int hashCode2 = (((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.profitAndLoss.hashCode()) * 31;
        List<QuickActionUIModel<InvestmentsCustomClickAction>> list = this.quickActions;
        return ((hashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.historicalValueState.hashCode();
    }

    public String toString() {
        return "HeaderRow(totalMarketValueLabel=" + this.totalMarketValueLabel + ", totalMarketValue=" + this.totalMarketValue + ", netContributionLabel=" + this.netContributionLabel + ", netContribution=" + this.netContribution + ", profitAndLoss=" + this.profitAndLoss + ", quickActions=" + this.quickActions + ", historicalValueState=" + this.historicalValueState + ")";
    }

    public final String getTotalMarketValueLabel() {
        return this.totalMarketValueLabel;
    }

    public final BigDecimal getTotalMarketValue() {
        return this.totalMarketValue;
    }

    public final String getNetContributionLabel() {
        return this.netContributionLabel;
    }

    public final BigDecimal getNetContribution() {
        return this.netContribution;
    }

    public final BigDecimal getProfitAndLoss() {
        return this.profitAndLoss;
    }

    public final List<QuickActionUIModel<InvestmentsCustomClickAction>> getQuickActions() {
        return this.quickActions;
    }

    public final HistoricalValueState getHistoricalValueState() {
        return this.historicalValueState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderRow(String totalMarketValueLabel, BigDecimal totalMarketValue, String netContributionLabel, BigDecimal bigDecimal, BigDecimal profitAndLoss, List<QuickActionUIModel<InvestmentsCustomClickAction>> list, HistoricalValueState historicalValueState) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(totalMarketValueLabel, "totalMarketValueLabel");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        Intrinsics.checkNotNullParameter(netContributionLabel, "netContributionLabel");
        Intrinsics.checkNotNullParameter(profitAndLoss, "profitAndLoss");
        Intrinsics.checkNotNullParameter(historicalValueState, "historicalValueState");
        this.totalMarketValueLabel = totalMarketValueLabel;
        this.totalMarketValue = totalMarketValue;
        this.netContributionLabel = netContributionLabel;
        this.netContribution = bigDecimal;
        this.profitAndLoss = profitAndLoss;
        this.quickActions = list;
        this.historicalValueState = historicalValueState;
    }

    /* compiled from: HeaderRow.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "", "Hidden", "Loading", "Empty", "Error", "Success", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Empty;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Error;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Hidden;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Loading;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface HistoricalValueState {

        /* compiled from: HeaderRow.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Hidden;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Hidden implements HistoricalValueState {
            public static final int $stable = 0;
            public static final Hidden INSTANCE = new Hidden();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Hidden)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1551217507;
            }

            public String toString() {
                return "Hidden";
            }

            private Hidden() {
            }
        }

        /* compiled from: HeaderRow.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Loading;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements HistoricalValueState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1419046743;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: HeaderRow.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Empty;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "data", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "<init>", "(Lcom/moneyfarm/ds/composables/EmptyStateData;)V", "getData", "()Lcom/moneyfarm/ds/composables/EmptyStateData;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Empty implements HistoricalValueState {
            public static final int $stable = EmptyStateData.$stable;
            private final EmptyStateData data;

            public static /* synthetic */ Empty copy$default(Empty empty, EmptyStateData emptyStateData, int i, Object obj) {
                if ((i & 1) != 0) {
                    emptyStateData = empty.data;
                }
                return empty.copy(emptyStateData);
            }

            /* renamed from: component1, reason: from getter */
            public final EmptyStateData getData() {
                return this.data;
            }

            public final Empty copy(EmptyStateData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Empty(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Empty) && Intrinsics.areEqual(this.data, ((Empty) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Empty(data=" + this.data + ")";
            }

            public Empty(EmptyStateData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final EmptyStateData getData() {
                return this.data;
            }
        }

        /* compiled from: HeaderRow.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Error;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "data", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "<init>", "(Lcom/moneyfarm/ds/composables/EmptyStateData;)V", "getData", "()Lcom/moneyfarm/ds/composables/EmptyStateData;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements HistoricalValueState {
            public static final int $stable = EmptyStateData.$stable;
            private final EmptyStateData data;

            public static /* synthetic */ Error copy$default(Error error, EmptyStateData emptyStateData, int i, Object obj) {
                if ((i & 1) != 0) {
                    emptyStateData = error.data;
                }
                return error.copy(emptyStateData);
            }

            /* renamed from: component1, reason: from getter */
            public final EmptyStateData getData() {
                return this.data;
            }

            public final Error copy(EmptyStateData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Error(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.data, ((Error) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Error(data=" + this.data + ")";
            }

            public Error(EmptyStateData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final EmptyStateData getData() {
                return this.data;
            }
        }

        /* compiled from: HeaderRow.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Success;", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "marketValue", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Success$Entry;", "netContribution", "<init>", "(Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Success$Entry;Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Success$Entry;)V", "getMarketValue", "()Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Success$Entry;", "getNetContribution", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Success implements HistoricalValueState {
            public static final int $stable = 8;
            private final Entry marketValue;
            private final Entry netContribution;

            public static /* synthetic */ Success copy$default(Success success, Entry entry, Entry entry2, int i, Object obj) {
                if ((i & 1) != 0) {
                    entry = success.marketValue;
                }
                if ((i & 2) != 0) {
                    entry2 = success.netContribution;
                }
                return success.copy(entry, entry2);
            }

            /* renamed from: component1, reason: from getter */
            public final Entry getMarketValue() {
                return this.marketValue;
            }

            /* renamed from: component2, reason: from getter */
            public final Entry getNetContribution() {
                return this.netContribution;
            }

            public final Success copy(Entry marketValue, Entry netContribution) {
                Intrinsics.checkNotNullParameter(marketValue, "marketValue");
                Intrinsics.checkNotNullParameter(netContribution, "netContribution");
                return new Success(marketValue, netContribution);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.marketValue, success.marketValue) && Intrinsics.areEqual(this.netContribution, success.netContribution);
            }

            public int hashCode() {
                return (this.marketValue.hashCode() * 31) + this.netContribution.hashCode();
            }

            public String toString() {
                return "Success(marketValue=" + this.marketValue + ", netContribution=" + this.netContribution + ")";
            }

            public Success(Entry marketValue, Entry netContribution) {
                Intrinsics.checkNotNullParameter(marketValue, "marketValue");
                Intrinsics.checkNotNullParameter(netContribution, "netContribution");
                this.marketValue = marketValue;
                this.netContribution = netContribution;
            }

            public final Entry getMarketValue() {
                return this.marketValue;
            }

            public final Entry getNetContribution() {
                return this.netContribution;
            }

            /* compiled from: HeaderRow.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState$Success$Entry;", "", "label", "", "series", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "lineColorRes", "", "fillColorRes", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/series/SeriesEntity;II)V", "getLabel", "()Ljava/lang/String;", "getSeries", "()Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "getLineColorRes", "()I", "getFillColorRes", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Entry {
                public static final int $stable = 8;
                private final int fillColorRes;
                private final String label;
                private final int lineColorRes;
                private final SeriesEntity series;

                public static /* synthetic */ Entry copy$default(Entry entry, String str, SeriesEntity seriesEntity, int i, int i2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        str = entry.label;
                    }
                    if ((i3 & 2) != 0) {
                        seriesEntity = entry.series;
                    }
                    if ((i3 & 4) != 0) {
                        i = entry.lineColorRes;
                    }
                    if ((i3 & 8) != 0) {
                        i2 = entry.fillColorRes;
                    }
                    return entry.copy(str, seriesEntity, i, i2);
                }

                /* renamed from: component1, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                /* renamed from: component2, reason: from getter */
                public final SeriesEntity getSeries() {
                    return this.series;
                }

                /* renamed from: component3, reason: from getter */
                public final int getLineColorRes() {
                    return this.lineColorRes;
                }

                /* renamed from: component4, reason: from getter */
                public final int getFillColorRes() {
                    return this.fillColorRes;
                }

                public final Entry copy(String label, SeriesEntity series, int lineColorRes, int fillColorRes) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(series, "series");
                    return new Entry(label, series, lineColorRes, fillColorRes);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Entry)) {
                        return false;
                    }
                    Entry entry = (Entry) other;
                    return Intrinsics.areEqual(this.label, entry.label) && Intrinsics.areEqual(this.series, entry.series) && this.lineColorRes == entry.lineColorRes && this.fillColorRes == entry.fillColorRes;
                }

                public int hashCode() {
                    return (((((this.label.hashCode() * 31) + this.series.hashCode()) * 31) + Integer.hashCode(this.lineColorRes)) * 31) + Integer.hashCode(this.fillColorRes);
                }

                public String toString() {
                    return "Entry(label=" + this.label + ", series=" + this.series + ", lineColorRes=" + this.lineColorRes + ", fillColorRes=" + this.fillColorRes + ")";
                }

                public Entry(String label, SeriesEntity series, int i, int i2) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(series, "series");
                    this.label = label;
                    this.series = series;
                    this.lineColorRes = i;
                    this.fillColorRes = i2;
                }

                public final int getFillColorRes() {
                    return this.fillColorRes;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final int getLineColorRes() {
                    return this.lineColorRes;
                }

                public final SeriesEntity getSeries() {
                    return this.series;
                }
            }
        }
    }
}
