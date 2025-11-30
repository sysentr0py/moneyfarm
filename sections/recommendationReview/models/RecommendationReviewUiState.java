package com.moneyfarm.sections.recommendationReview.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendationReviewUiState.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\b\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "", "weight", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Weight;", "<init>", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Weight;)V", "itemWeight", "", "getItemWeight", "()I", "Weight", "CallToAction", "CurrentPortfolioSettings", "InvestmentAllocation", "InvestmentStyle", "RiskLevel", "Themes", "TimeHorizon", "UnsuitableRecommendations", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CallToAction;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentAllocation;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentStyle;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Themes;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$TimeHorizon;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$UnsuitableRecommendations;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class RecommendationReviewUiState {
    public static final int $stable = 0;
    private final Weight weight;

    public /* synthetic */ RecommendationReviewUiState(Weight weight, DefaultConstructorMarker defaultConstructorMarker) {
        this(weight);
    }

    private RecommendationReviewUiState(Weight weight) {
        this.weight = weight;
    }

    public final int getItemWeight() {
        return this.weight.ordinal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Weight;", "", "<init>", "(Ljava/lang/String;I)V", "CurrentPortfolioSettings", "InvestmentAllocation", "InvestmentStyle", "TimeHorizon", "RiskLevel", "Themes", "UnsuitableRecommendations", "CallToAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Weight {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Weight[] $VALUES;
        public static final Weight CurrentPortfolioSettings = new Weight("CurrentPortfolioSettings", 0);
        public static final Weight InvestmentAllocation = new Weight("InvestmentAllocation", 1);
        public static final Weight InvestmentStyle = new Weight("InvestmentStyle", 2);
        public static final Weight TimeHorizon = new Weight("TimeHorizon", 3);
        public static final Weight RiskLevel = new Weight("RiskLevel", 4);
        public static final Weight Themes = new Weight("Themes", 5);
        public static final Weight UnsuitableRecommendations = new Weight("UnsuitableRecommendations", 6);
        public static final Weight CallToAction = new Weight("CallToAction", 7);

        private static final /* synthetic */ Weight[] $values() {
            return new Weight[]{CurrentPortfolioSettings, InvestmentAllocation, InvestmentStyle, TimeHorizon, RiskLevel, Themes, UnsuitableRecommendations, CallToAction};
        }

        public static EnumEntries<Weight> getEntries() {
            return $ENTRIES;
        }

        public static Weight valueOf(String str) {
            return (Weight) Enum.valueOf(Weight.class, str);
        }

        public static Weight[] values() {
            return (Weight[]) $VALUES.clone();
        }

        private Weight(String str, int i) {
        }

        static {
            Weight[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CallToAction;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "<init>", "(Z)V", "getEnabled", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CallToAction extends RecommendationReviewUiState {
        public static final int $stable = 0;
        private final boolean enabled;

        public CallToAction() {
            this(false, 1, null);
        }

        public static /* synthetic */ CallToAction copy$default(CallToAction callToAction, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = callToAction.enabled;
            }
            return callToAction.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final CallToAction copy(boolean enabled) {
            return new CallToAction(enabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CallToAction) && this.enabled == ((CallToAction) other).enabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "CallToAction(enabled=" + this.enabled + ")";
        }

        public /* synthetic */ CallToAction(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public CallToAction(boolean z) {
            super(Weight.CallToAction, null);
            this.enabled = z;
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001)B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003Ja\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "riskLevelText", "", "timeHorizonText", "investmentFocusText", "investmentAllocationText", "themesText", "description", "suitable", "", "thematicCardState", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;)V", "getRiskLevelText", "()Ljava/lang/String;", "getTimeHorizonText", "getInvestmentFocusText", "getInvestmentAllocationText", "getThemesText", "getDescription", "getSuitable", "()Z", "getThematicCardState", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "ThematicCardState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CurrentPortfolioSettings extends RecommendationReviewUiState {
        public static final int $stable = 8;
        private final String description;
        private final String investmentAllocationText;
        private final String investmentFocusText;
        private final String riskLevelText;
        private final boolean suitable;
        private final ThematicCardState thematicCardState;
        private final String themesText;
        private final String timeHorizonText;

        public CurrentPortfolioSettings() {
            this(null, null, null, null, null, null, false, null, 255, null);
        }

        public static /* synthetic */ CurrentPortfolioSettings copy$default(CurrentPortfolioSettings currentPortfolioSettings, String str, String str2, String str3, String str4, String str5, String str6, boolean z, ThematicCardState thematicCardState, int i, Object obj) {
            if ((i & 1) != 0) {
                str = currentPortfolioSettings.riskLevelText;
            }
            if ((i & 2) != 0) {
                str2 = currentPortfolioSettings.timeHorizonText;
            }
            if ((i & 4) != 0) {
                str3 = currentPortfolioSettings.investmentFocusText;
            }
            if ((i & 8) != 0) {
                str4 = currentPortfolioSettings.investmentAllocationText;
            }
            if ((i & 16) != 0) {
                str5 = currentPortfolioSettings.themesText;
            }
            if ((i & 32) != 0) {
                str6 = currentPortfolioSettings.description;
            }
            if ((i & 64) != 0) {
                z = currentPortfolioSettings.suitable;
            }
            if ((i & 128) != 0) {
                thematicCardState = currentPortfolioSettings.thematicCardState;
            }
            boolean z2 = z;
            ThematicCardState thematicCardState2 = thematicCardState;
            String str7 = str5;
            String str8 = str6;
            return currentPortfolioSettings.copy(str, str2, str3, str4, str7, str8, z2, thematicCardState2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getRiskLevelText() {
            return this.riskLevelText;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTimeHorizonText() {
            return this.timeHorizonText;
        }

        /* renamed from: component3, reason: from getter */
        public final String getInvestmentFocusText() {
            return this.investmentFocusText;
        }

        /* renamed from: component4, reason: from getter */
        public final String getInvestmentAllocationText() {
            return this.investmentAllocationText;
        }

        /* renamed from: component5, reason: from getter */
        public final String getThemesText() {
            return this.themesText;
        }

        /* renamed from: component6, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getSuitable() {
            return this.suitable;
        }

        /* renamed from: component8, reason: from getter */
        public final ThematicCardState getThematicCardState() {
            return this.thematicCardState;
        }

        public final CurrentPortfolioSettings copy(String riskLevelText, String timeHorizonText, String investmentFocusText, String investmentAllocationText, String themesText, String description, boolean suitable, ThematicCardState thematicCardState) {
            Intrinsics.checkNotNullParameter(investmentFocusText, "investmentFocusText");
            Intrinsics.checkNotNullParameter(themesText, "themesText");
            Intrinsics.checkNotNullParameter(description, "description");
            return new CurrentPortfolioSettings(riskLevelText, timeHorizonText, investmentFocusText, investmentAllocationText, themesText, description, suitable, thematicCardState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentPortfolioSettings)) {
                return false;
            }
            CurrentPortfolioSettings currentPortfolioSettings = (CurrentPortfolioSettings) other;
            return Intrinsics.areEqual(this.riskLevelText, currentPortfolioSettings.riskLevelText) && Intrinsics.areEqual(this.timeHorizonText, currentPortfolioSettings.timeHorizonText) && Intrinsics.areEqual(this.investmentFocusText, currentPortfolioSettings.investmentFocusText) && Intrinsics.areEqual(this.investmentAllocationText, currentPortfolioSettings.investmentAllocationText) && Intrinsics.areEqual(this.themesText, currentPortfolioSettings.themesText) && Intrinsics.areEqual(this.description, currentPortfolioSettings.description) && this.suitable == currentPortfolioSettings.suitable && Intrinsics.areEqual(this.thematicCardState, currentPortfolioSettings.thematicCardState);
        }

        public int hashCode() {
            String str = this.riskLevelText;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.timeHorizonText;
            int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.investmentFocusText.hashCode()) * 31;
            String str3 = this.investmentAllocationText;
            int hashCode3 = (((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.themesText.hashCode()) * 31) + this.description.hashCode()) * 31) + Boolean.hashCode(this.suitable)) * 31;
            ThematicCardState thematicCardState = this.thematicCardState;
            return hashCode3 + (thematicCardState != null ? thematicCardState.hashCode() : 0);
        }

        public String toString() {
            return "CurrentPortfolioSettings(riskLevelText=" + this.riskLevelText + ", timeHorizonText=" + this.timeHorizonText + ", investmentFocusText=" + this.investmentFocusText + ", investmentAllocationText=" + this.investmentAllocationText + ", themesText=" + this.themesText + ", description=" + this.description + ", suitable=" + this.suitable + ", thematicCardState=" + this.thematicCardState + ")";
        }

        public /* synthetic */ CurrentPortfolioSettings(String str, String str2, String str3, String str4, String str5, String str6, boolean z, ThematicCardState thematicCardState, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? true : z, (i & 128) != 0 ? null : thematicCardState);
        }

        public final String getRiskLevelText() {
            return this.riskLevelText;
        }

        public final String getTimeHorizonText() {
            return this.timeHorizonText;
        }

        public final String getInvestmentFocusText() {
            return this.investmentFocusText;
        }

        public final String getInvestmentAllocationText() {
            return this.investmentAllocationText;
        }

        public final String getThemesText() {
            return this.themesText;
        }

        public final String getDescription() {
            return this.description;
        }

        public final boolean getSuitable() {
            return this.suitable;
        }

        public final ThematicCardState getThematicCardState() {
            return this.thematicCardState;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CurrentPortfolioSettings(String str, String str2, String investmentFocusText, String str3, String themesText, String description, boolean z, ThematicCardState thematicCardState) {
            super(Weight.CurrentPortfolioSettings, null);
            Intrinsics.checkNotNullParameter(investmentFocusText, "investmentFocusText");
            Intrinsics.checkNotNullParameter(themesText, "themesText");
            Intrinsics.checkNotNullParameter(description, "description");
            this.riskLevelText = str;
            this.timeHorizonText = str2;
            this.investmentFocusText = investmentFocusText;
            this.investmentAllocationText = str3;
            this.themesText = themesText;
            this.description = description;
            this.suitable = z;
            this.thematicCardState = thematicCardState;
        }

        /* compiled from: RecommendationReviewUiState.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "", "ToUnlock", "ToThematicFlow", "NotVisible", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState$NotVisible;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState$ToThematicFlow;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState$ToUnlock;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface ThematicCardState {

            /* compiled from: RecommendationReviewUiState.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState$ToUnlock;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class ToUnlock implements ThematicCardState {
                public static final int $stable = 0;
                private final Function0<Unit> onClick;

                public ToUnlock(Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    this.onClick = onClick;
                }

                public final Function0<Unit> getOnClick() {
                    return this.onClick;
                }
            }

            /* compiled from: RecommendationReviewUiState.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState$ToThematicFlow;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class ToThematicFlow implements ThematicCardState {
                public static final int $stable = 0;
                private final Function0<Unit> onClick;

                public ToThematicFlow(Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    this.onClick = onClick;
                }

                public final Function0<Unit> getOnClick() {
                    return this.onClick;
                }
            }

            /* compiled from: RecommendationReviewUiState.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState$NotVisible;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class NotVisible implements ThematicCardState {
                public static final int $stable = 0;
                public static final NotVisible INSTANCE = new NotVisible();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof NotVisible)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 1018418189;
                }

                public String toString() {
                    return "NotVisible";
                }

                private NotVisible() {
                }
            }
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentAllocation;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "activelyManagedChecked", "", "<init>", "(Z)V", "getActivelyManagedChecked", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InvestmentAllocation extends RecommendationReviewUiState {
        public static final int $stable = 0;
        private final boolean activelyManagedChecked;

        public InvestmentAllocation() {
            this(false, 1, null);
        }

        public static /* synthetic */ InvestmentAllocation copy$default(InvestmentAllocation investmentAllocation, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = investmentAllocation.activelyManagedChecked;
            }
            return investmentAllocation.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getActivelyManagedChecked() {
            return this.activelyManagedChecked;
        }

        public final InvestmentAllocation copy(boolean activelyManagedChecked) {
            return new InvestmentAllocation(activelyManagedChecked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InvestmentAllocation) && this.activelyManagedChecked == ((InvestmentAllocation) other).activelyManagedChecked;
        }

        public int hashCode() {
            return Boolean.hashCode(this.activelyManagedChecked);
        }

        public String toString() {
            return "InvestmentAllocation(activelyManagedChecked=" + this.activelyManagedChecked + ")";
        }

        public /* synthetic */ InvestmentAllocation(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }

        public final boolean getActivelyManagedChecked() {
            return this.activelyManagedChecked;
        }

        public InvestmentAllocation(boolean z) {
            super(Weight.InvestmentAllocation, null);
            this.activelyManagedChecked = z;
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentStyle;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "supportedStyles", "", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "enabledStyles", "selectedInvestmentStyle", "<init>", "(Ljava/util/Set;Ljava/util/Set;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;)V", "getSupportedStyles", "()Ljava/util/Set;", "getEnabledStyles", "getSelectedInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InvestmentStyle extends RecommendationReviewUiState {
        public static final int $stable = 8;
        private final Set<InvestmentStyleEntity> enabledStyles;
        private final InvestmentStyleEntity selectedInvestmentStyle;
        private final Set<InvestmentStyleEntity> supportedStyles;

        public InvestmentStyle() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InvestmentStyle copy$default(InvestmentStyle investmentStyle, Set set, Set set2, InvestmentStyleEntity investmentStyleEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                set = investmentStyle.supportedStyles;
            }
            if ((i & 2) != 0) {
                set2 = investmentStyle.enabledStyles;
            }
            if ((i & 4) != 0) {
                investmentStyleEntity = investmentStyle.selectedInvestmentStyle;
            }
            return investmentStyle.copy(set, set2, investmentStyleEntity);
        }

        public final Set<InvestmentStyleEntity> component1() {
            return this.supportedStyles;
        }

        public final Set<InvestmentStyleEntity> component2() {
            return this.enabledStyles;
        }

        /* renamed from: component3, reason: from getter */
        public final InvestmentStyleEntity getSelectedInvestmentStyle() {
            return this.selectedInvestmentStyle;
        }

        public final InvestmentStyle copy(Set<? extends InvestmentStyleEntity> supportedStyles, Set<? extends InvestmentStyleEntity> enabledStyles, InvestmentStyleEntity selectedInvestmentStyle) {
            Intrinsics.checkNotNullParameter(supportedStyles, "supportedStyles");
            Intrinsics.checkNotNullParameter(enabledStyles, "enabledStyles");
            Intrinsics.checkNotNullParameter(selectedInvestmentStyle, "selectedInvestmentStyle");
            return new InvestmentStyle(supportedStyles, enabledStyles, selectedInvestmentStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvestmentStyle)) {
                return false;
            }
            InvestmentStyle investmentStyle = (InvestmentStyle) other;
            return Intrinsics.areEqual(this.supportedStyles, investmentStyle.supportedStyles) && Intrinsics.areEqual(this.enabledStyles, investmentStyle.enabledStyles) && this.selectedInvestmentStyle == investmentStyle.selectedInvestmentStyle;
        }

        public int hashCode() {
            return (((this.supportedStyles.hashCode() * 31) + this.enabledStyles.hashCode()) * 31) + this.selectedInvestmentStyle.hashCode();
        }

        public String toString() {
            return "InvestmentStyle(supportedStyles=" + this.supportedStyles + ", enabledStyles=" + this.enabledStyles + ", selectedInvestmentStyle=" + this.selectedInvestmentStyle + ")";
        }

        public /* synthetic */ InvestmentStyle(Set set, Set set2, InvestmentStyleEntity investmentStyleEntity, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? SetsKt.emptySet() : set, (i & 2) != 0 ? SetsKt.emptySet() : set2, (i & 4) != 0 ? InvestmentStyleEntity.Classic : investmentStyleEntity);
        }

        public final Set<InvestmentStyleEntity> getSupportedStyles() {
            return this.supportedStyles;
        }

        public final Set<InvestmentStyleEntity> getEnabledStyles() {
            return this.enabledStyles;
        }

        public final InvestmentStyleEntity getSelectedInvestmentStyle() {
            return this.selectedInvestmentStyle;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public InvestmentStyle(Set<? extends InvestmentStyleEntity> supportedStyles, Set<? extends InvestmentStyleEntity> enabledStyles, InvestmentStyleEntity selectedInvestmentStyle) {
            super(Weight.InvestmentStyle, null);
            Intrinsics.checkNotNullParameter(supportedStyles, "supportedStyles");
            Intrinsics.checkNotNullParameter(enabledStyles, "enabledStyles");
            Intrinsics.checkNotNullParameter(selectedInvestmentStyle, "selectedInvestmentStyle");
            this.supportedStyles = supportedStyles;
            this.enabledStyles = enabledStyles;
            this.selectedInvestmentStyle = selectedInvestmentStyle;
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0004'()*BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "riskLevelData", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$RiskLevelData;", "pieChartData", "", "Lcom/moneyfarm/ds/composables/models/PieChartData;", "expectedReturnsData", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$ExpectedReturnsData;", "p0InfoData", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$P0InfoData;", "pensionData", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$PensionData;", "<init>", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$RiskLevelData;Ljava/util/List;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$ExpectedReturnsData;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$P0InfoData;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$PensionData;)V", "getRiskLevelData", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$RiskLevelData;", "getPieChartData", "()Ljava/util/List;", "getExpectedReturnsData", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$ExpectedReturnsData;", "getP0InfoData", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$P0InfoData;", "getPensionData", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$PensionData;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "RiskLevelData", "ExpectedReturnsData", "P0InfoData", "PensionData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RiskLevel extends RecommendationReviewUiState {
        public static final int $stable = 8;
        private final ExpectedReturnsData expectedReturnsData;
        private final P0InfoData p0InfoData;
        private final PensionData pensionData;
        private final List<PieChartData> pieChartData;
        private final RiskLevelData riskLevelData;

        public RiskLevel() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ RiskLevel copy$default(RiskLevel riskLevel, RiskLevelData riskLevelData, List list, ExpectedReturnsData expectedReturnsData, P0InfoData p0InfoData, PensionData pensionData, int i, Object obj) {
            if ((i & 1) != 0) {
                riskLevelData = riskLevel.riskLevelData;
            }
            if ((i & 2) != 0) {
                list = riskLevel.pieChartData;
            }
            if ((i & 4) != 0) {
                expectedReturnsData = riskLevel.expectedReturnsData;
            }
            if ((i & 8) != 0) {
                p0InfoData = riskLevel.p0InfoData;
            }
            if ((i & 16) != 0) {
                pensionData = riskLevel.pensionData;
            }
            PensionData pensionData2 = pensionData;
            ExpectedReturnsData expectedReturnsData2 = expectedReturnsData;
            return riskLevel.copy(riskLevelData, list, expectedReturnsData2, p0InfoData, pensionData2);
        }

        /* renamed from: component1, reason: from getter */
        public final RiskLevelData getRiskLevelData() {
            return this.riskLevelData;
        }

        public final List<PieChartData> component2() {
            return this.pieChartData;
        }

        /* renamed from: component3, reason: from getter */
        public final ExpectedReturnsData getExpectedReturnsData() {
            return this.expectedReturnsData;
        }

        /* renamed from: component4, reason: from getter */
        public final P0InfoData getP0InfoData() {
            return this.p0InfoData;
        }

        /* renamed from: component5, reason: from getter */
        public final PensionData getPensionData() {
            return this.pensionData;
        }

        public final RiskLevel copy(RiskLevelData riskLevelData, List<PieChartData> pieChartData, ExpectedReturnsData expectedReturnsData, P0InfoData p0InfoData, PensionData pensionData) {
            Intrinsics.checkNotNullParameter(riskLevelData, "riskLevelData");
            return new RiskLevel(riskLevelData, pieChartData, expectedReturnsData, p0InfoData, pensionData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RiskLevel)) {
                return false;
            }
            RiskLevel riskLevel = (RiskLevel) other;
            return Intrinsics.areEqual(this.riskLevelData, riskLevel.riskLevelData) && Intrinsics.areEqual(this.pieChartData, riskLevel.pieChartData) && Intrinsics.areEqual(this.expectedReturnsData, riskLevel.expectedReturnsData) && Intrinsics.areEqual(this.p0InfoData, riskLevel.p0InfoData) && Intrinsics.areEqual(this.pensionData, riskLevel.pensionData);
        }

        public int hashCode() {
            int hashCode = this.riskLevelData.hashCode() * 31;
            List<PieChartData> list = this.pieChartData;
            int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
            ExpectedReturnsData expectedReturnsData = this.expectedReturnsData;
            int hashCode3 = (hashCode2 + (expectedReturnsData == null ? 0 : expectedReturnsData.hashCode())) * 31;
            P0InfoData p0InfoData = this.p0InfoData;
            int hashCode4 = (hashCode3 + (p0InfoData == null ? 0 : p0InfoData.hashCode())) * 31;
            PensionData pensionData = this.pensionData;
            return hashCode4 + (pensionData != null ? pensionData.hashCode() : 0);
        }

        public String toString() {
            return "RiskLevel(riskLevelData=" + this.riskLevelData + ", pieChartData=" + this.pieChartData + ", expectedReturnsData=" + this.expectedReturnsData + ", p0InfoData=" + this.p0InfoData + ", pensionData=" + this.pensionData + ")";
        }

        public /* synthetic */ RiskLevel(RiskLevelData riskLevelData, List list, ExpectedReturnsData expectedReturnsData, P0InfoData p0InfoData, PensionData pensionData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new RiskLevelData(null, null, 0, 0, null, null, 63, null) : riskLevelData, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : expectedReturnsData, (i & 8) != 0 ? null : p0InfoData, (i & 16) != 0 ? null : pensionData);
        }

        public final RiskLevelData getRiskLevelData() {
            return this.riskLevelData;
        }

        public final List<PieChartData> getPieChartData() {
            return this.pieChartData;
        }

        public final ExpectedReturnsData getExpectedReturnsData() {
            return this.expectedReturnsData;
        }

        public final P0InfoData getP0InfoData() {
            return this.p0InfoData;
        }

        public final PensionData getPensionData() {
            return this.pensionData;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RiskLevel(RiskLevelData riskLevelData, List<PieChartData> list, ExpectedReturnsData expectedReturnsData, P0InfoData p0InfoData, PensionData pensionData) {
            super(Weight.RiskLevel, null);
            Intrinsics.checkNotNullParameter(riskLevelData, "riskLevelData");
            this.riskLevelData = riskLevelData;
            this.pieChartData = list;
            this.expectedReturnsData = expectedReturnsData;
            this.p0InfoData = p0InfoData;
            this.pensionData = pensionData;
        }

        /* compiled from: RecommendationReviewUiState.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u001e\b\u0002\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u0012\u0012\b\u0002\u0010\b\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0003\u0012\f\b\u0002\u0010\t\u001a\u00060\u0005j\u0002`\u0006\u0012\f\b\u0002\u0010\n\u001a\u00060\u0005j\u0002`\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0018\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u0003HÆ\u0003J\u0013\u0010\u0019\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0003HÆ\u0003J\r\u0010\u001a\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\r\u0010\u001b\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003Jm\u0010\u001e\u001a\u00020\u00002\u001e\b\u0002\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u00032\u0012\b\u0002\u0010\b\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u00032\f\b\u0002\u0010\t\u001a\u00060\u0005j\u0002`\u00062\f\b\u0002\u0010\n\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R'\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\b\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\t\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$RiskLevelData;", "", "riskLevels", "", "Lkotlin/Pair;", "", "Lcom/moneyfarm/sections/recommendationReview/composables/components/RiskLevel;", "", "suggestedRiskLevels", "recommendedRiskLevel", "selectedRiskLevel", "selectedRiskLevelTitle", "selectedRiskLevelDescription", "<init>", "(Ljava/util/List;Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)V", "getRiskLevels", "()Ljava/util/List;", "getSuggestedRiskLevels", "getRecommendedRiskLevel", "()I", "getSelectedRiskLevel", "getSelectedRiskLevelTitle", "()Ljava/lang/String;", "getSelectedRiskLevelDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class RiskLevelData {
            public static final int $stable = 8;
            private final int recommendedRiskLevel;
            private final List<Pair<Integer, String>> riskLevels;
            private final int selectedRiskLevel;
            private final String selectedRiskLevelDescription;
            private final String selectedRiskLevelTitle;
            private final List<Integer> suggestedRiskLevels;

            public RiskLevelData() {
                this(null, null, 0, 0, null, null, 63, null);
            }

            public static /* synthetic */ RiskLevelData copy$default(RiskLevelData riskLevelData, List list, List list2, int i, int i2, String str, String str2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    list = riskLevelData.riskLevels;
                }
                if ((i3 & 2) != 0) {
                    list2 = riskLevelData.suggestedRiskLevels;
                }
                if ((i3 & 4) != 0) {
                    i = riskLevelData.recommendedRiskLevel;
                }
                if ((i3 & 8) != 0) {
                    i2 = riskLevelData.selectedRiskLevel;
                }
                if ((i3 & 16) != 0) {
                    str = riskLevelData.selectedRiskLevelTitle;
                }
                if ((i3 & 32) != 0) {
                    str2 = riskLevelData.selectedRiskLevelDescription;
                }
                String str3 = str;
                String str4 = str2;
                return riskLevelData.copy(list, list2, i, i2, str3, str4);
            }

            public final List<Pair<Integer, String>> component1() {
                return this.riskLevels;
            }

            public final List<Integer> component2() {
                return this.suggestedRiskLevels;
            }

            /* renamed from: component3, reason: from getter */
            public final int getRecommendedRiskLevel() {
                return this.recommendedRiskLevel;
            }

            /* renamed from: component4, reason: from getter */
            public final int getSelectedRiskLevel() {
                return this.selectedRiskLevel;
            }

            /* renamed from: component5, reason: from getter */
            public final String getSelectedRiskLevelTitle() {
                return this.selectedRiskLevelTitle;
            }

            /* renamed from: component6, reason: from getter */
            public final String getSelectedRiskLevelDescription() {
                return this.selectedRiskLevelDescription;
            }

            public final RiskLevelData copy(List<Pair<Integer, String>> riskLevels, List<Integer> suggestedRiskLevels, int recommendedRiskLevel, int selectedRiskLevel, String selectedRiskLevelTitle, String selectedRiskLevelDescription) {
                Intrinsics.checkNotNullParameter(riskLevels, "riskLevels");
                Intrinsics.checkNotNullParameter(suggestedRiskLevels, "suggestedRiskLevels");
                Intrinsics.checkNotNullParameter(selectedRiskLevelTitle, "selectedRiskLevelTitle");
                Intrinsics.checkNotNullParameter(selectedRiskLevelDescription, "selectedRiskLevelDescription");
                return new RiskLevelData(riskLevels, suggestedRiskLevels, recommendedRiskLevel, selectedRiskLevel, selectedRiskLevelTitle, selectedRiskLevelDescription);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RiskLevelData)) {
                    return false;
                }
                RiskLevelData riskLevelData = (RiskLevelData) other;
                return Intrinsics.areEqual(this.riskLevels, riskLevelData.riskLevels) && Intrinsics.areEqual(this.suggestedRiskLevels, riskLevelData.suggestedRiskLevels) && this.recommendedRiskLevel == riskLevelData.recommendedRiskLevel && this.selectedRiskLevel == riskLevelData.selectedRiskLevel && Intrinsics.areEqual(this.selectedRiskLevelTitle, riskLevelData.selectedRiskLevelTitle) && Intrinsics.areEqual(this.selectedRiskLevelDescription, riskLevelData.selectedRiskLevelDescription);
            }

            public int hashCode() {
                return (((((((((this.riskLevels.hashCode() * 31) + this.suggestedRiskLevels.hashCode()) * 31) + Integer.hashCode(this.recommendedRiskLevel)) * 31) + Integer.hashCode(this.selectedRiskLevel)) * 31) + this.selectedRiskLevelTitle.hashCode()) * 31) + this.selectedRiskLevelDescription.hashCode();
            }

            public String toString() {
                return "RiskLevelData(riskLevels=" + this.riskLevels + ", suggestedRiskLevels=" + this.suggestedRiskLevels + ", recommendedRiskLevel=" + this.recommendedRiskLevel + ", selectedRiskLevel=" + this.selectedRiskLevel + ", selectedRiskLevelTitle=" + this.selectedRiskLevelTitle + ", selectedRiskLevelDescription=" + this.selectedRiskLevelDescription + ")";
            }

            public RiskLevelData(List<Pair<Integer, String>> riskLevels, List<Integer> suggestedRiskLevels, int i, int i2, String selectedRiskLevelTitle, String selectedRiskLevelDescription) {
                Intrinsics.checkNotNullParameter(riskLevels, "riskLevels");
                Intrinsics.checkNotNullParameter(suggestedRiskLevels, "suggestedRiskLevels");
                Intrinsics.checkNotNullParameter(selectedRiskLevelTitle, "selectedRiskLevelTitle");
                Intrinsics.checkNotNullParameter(selectedRiskLevelDescription, "selectedRiskLevelDescription");
                this.riskLevels = riskLevels;
                this.suggestedRiskLevels = suggestedRiskLevels;
                this.recommendedRiskLevel = i;
                this.selectedRiskLevel = i2;
                this.selectedRiskLevelTitle = selectedRiskLevelTitle;
                this.selectedRiskLevelDescription = selectedRiskLevelDescription;
            }

            /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
                java.lang.NullPointerException
                */
            public /* synthetic */ RiskLevelData(java.util.List r2, java.util.List r3, int r4, int r5, java.lang.String r6, java.lang.String r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
                /*
                    r1 = this;
                    r9 = r8 & 1
                    if (r9 == 0) goto L8
                    java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                L8:
                    r9 = r8 & 2
                    if (r9 == 0) goto L10
                    java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
                L10:
                    r9 = r8 & 4
                    r0 = -1
                    if (r9 == 0) goto L16
                    r4 = r0
                L16:
                    r9 = r8 & 8
                    if (r9 == 0) goto L1b
                    r5 = r0
                L1b:
                    r9 = r8 & 16
                    java.lang.String r0 = ""
                    if (r9 == 0) goto L22
                    r6 = r0
                L22:
                    r8 = r8 & 32
                    if (r8 == 0) goto L2e
                    r9 = r0
                    r7 = r5
                    r8 = r6
                    r5 = r3
                    r6 = r4
                    r3 = r1
                    r4 = r2
                    goto L35
                L2e:
                    r9 = r7
                    r8 = r6
                    r6 = r4
                    r7 = r5
                    r4 = r2
                    r5 = r3
                    r3 = r1
                L35:
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState.RiskLevel.RiskLevelData.<init>(java.util.List, java.util.List, int, int, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }

            public final List<Pair<Integer, String>> getRiskLevels() {
                return this.riskLevels;
            }

            public final List<Integer> getSuggestedRiskLevels() {
                return this.suggestedRiskLevels;
            }

            public final int getRecommendedRiskLevel() {
                return this.recommendedRiskLevel;
            }

            public final int getSelectedRiskLevel() {
                return this.selectedRiskLevel;
            }

            public final String getSelectedRiskLevelTitle() {
                return this.selectedRiskLevelTitle;
            }

            public final String getSelectedRiskLevelDescription() {
                return this.selectedRiskLevelDescription;
            }
        }

        /* compiled from: RecommendationReviewUiState.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$ExpectedReturnsData;", "", "title", "", "expectedReturnsTitle", "expectedReturnsValue", "bestReturnsTitle", "bestReturnsValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getExpectedReturnsTitle", "getExpectedReturnsValue", "getBestReturnsTitle", "getBestReturnsValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ExpectedReturnsData {
            public static final int $stable = 0;
            private final String bestReturnsTitle;
            private final String bestReturnsValue;
            private final String expectedReturnsTitle;
            private final String expectedReturnsValue;
            private final String title;

            public static /* synthetic */ ExpectedReturnsData copy$default(ExpectedReturnsData expectedReturnsData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = expectedReturnsData.title;
                }
                if ((i & 2) != 0) {
                    str2 = expectedReturnsData.expectedReturnsTitle;
                }
                if ((i & 4) != 0) {
                    str3 = expectedReturnsData.expectedReturnsValue;
                }
                if ((i & 8) != 0) {
                    str4 = expectedReturnsData.bestReturnsTitle;
                }
                if ((i & 16) != 0) {
                    str5 = expectedReturnsData.bestReturnsValue;
                }
                String str6 = str5;
                String str7 = str3;
                return expectedReturnsData.copy(str, str2, str7, str4, str6);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getExpectedReturnsTitle() {
                return this.expectedReturnsTitle;
            }

            /* renamed from: component3, reason: from getter */
            public final String getExpectedReturnsValue() {
                return this.expectedReturnsValue;
            }

            /* renamed from: component4, reason: from getter */
            public final String getBestReturnsTitle() {
                return this.bestReturnsTitle;
            }

            /* renamed from: component5, reason: from getter */
            public final String getBestReturnsValue() {
                return this.bestReturnsValue;
            }

            public final ExpectedReturnsData copy(String title, String expectedReturnsTitle, String expectedReturnsValue, String bestReturnsTitle, String bestReturnsValue) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(expectedReturnsTitle, "expectedReturnsTitle");
                Intrinsics.checkNotNullParameter(expectedReturnsValue, "expectedReturnsValue");
                Intrinsics.checkNotNullParameter(bestReturnsTitle, "bestReturnsTitle");
                Intrinsics.checkNotNullParameter(bestReturnsValue, "bestReturnsValue");
                return new ExpectedReturnsData(title, expectedReturnsTitle, expectedReturnsValue, bestReturnsTitle, bestReturnsValue);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExpectedReturnsData)) {
                    return false;
                }
                ExpectedReturnsData expectedReturnsData = (ExpectedReturnsData) other;
                return Intrinsics.areEqual(this.title, expectedReturnsData.title) && Intrinsics.areEqual(this.expectedReturnsTitle, expectedReturnsData.expectedReturnsTitle) && Intrinsics.areEqual(this.expectedReturnsValue, expectedReturnsData.expectedReturnsValue) && Intrinsics.areEqual(this.bestReturnsTitle, expectedReturnsData.bestReturnsTitle) && Intrinsics.areEqual(this.bestReturnsValue, expectedReturnsData.bestReturnsValue);
            }

            public int hashCode() {
                return (((((((this.title.hashCode() * 31) + this.expectedReturnsTitle.hashCode()) * 31) + this.expectedReturnsValue.hashCode()) * 31) + this.bestReturnsTitle.hashCode()) * 31) + this.bestReturnsValue.hashCode();
            }

            public String toString() {
                return "ExpectedReturnsData(title=" + this.title + ", expectedReturnsTitle=" + this.expectedReturnsTitle + ", expectedReturnsValue=" + this.expectedReturnsValue + ", bestReturnsTitle=" + this.bestReturnsTitle + ", bestReturnsValue=" + this.bestReturnsValue + ")";
            }

            public ExpectedReturnsData(String title, String expectedReturnsTitle, String expectedReturnsValue, String bestReturnsTitle, String bestReturnsValue) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(expectedReturnsTitle, "expectedReturnsTitle");
                Intrinsics.checkNotNullParameter(expectedReturnsValue, "expectedReturnsValue");
                Intrinsics.checkNotNullParameter(bestReturnsTitle, "bestReturnsTitle");
                Intrinsics.checkNotNullParameter(bestReturnsValue, "bestReturnsValue");
                this.title = title;
                this.expectedReturnsTitle = expectedReturnsTitle;
                this.expectedReturnsValue = expectedReturnsValue;
                this.bestReturnsTitle = bestReturnsTitle;
                this.bestReturnsValue = bestReturnsValue;
            }

            public final String getBestReturnsTitle() {
                return this.bestReturnsTitle;
            }

            public final String getBestReturnsValue() {
                return this.bestReturnsValue;
            }

            public final String getExpectedReturnsTitle() {
                return this.expectedReturnsTitle;
            }

            public final String getExpectedReturnsValue() {
                return this.expectedReturnsValue;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: RecommendationReviewUiState.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$P0InfoData;", "", "title", "", "subtitle", "performance", "descriptionShort", "descriptionLong", "ctaMoreLabel", "ctaCloseLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getPerformance", "getDescriptionShort", "getDescriptionLong", "getCtaMoreLabel", "getCtaCloseLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class P0InfoData {
            public static final int $stable = 0;
            private final String ctaCloseLabel;
            private final String ctaMoreLabel;
            private final String descriptionLong;
            private final String descriptionShort;
            private final String performance;
            private final String subtitle;
            private final String title;

            public static /* synthetic */ P0InfoData copy$default(P0InfoData p0InfoData, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = p0InfoData.title;
                }
                if ((i & 2) != 0) {
                    str2 = p0InfoData.subtitle;
                }
                if ((i & 4) != 0) {
                    str3 = p0InfoData.performance;
                }
                if ((i & 8) != 0) {
                    str4 = p0InfoData.descriptionShort;
                }
                if ((i & 16) != 0) {
                    str5 = p0InfoData.descriptionLong;
                }
                if ((i & 32) != 0) {
                    str6 = p0InfoData.ctaMoreLabel;
                }
                if ((i & 64) != 0) {
                    str7 = p0InfoData.ctaCloseLabel;
                }
                String str8 = str6;
                String str9 = str7;
                String str10 = str5;
                String str11 = str3;
                return p0InfoData.copy(str, str2, str11, str4, str10, str8, str9);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* renamed from: component3, reason: from getter */
            public final String getPerformance() {
                return this.performance;
            }

            /* renamed from: component4, reason: from getter */
            public final String getDescriptionShort() {
                return this.descriptionShort;
            }

            /* renamed from: component5, reason: from getter */
            public final String getDescriptionLong() {
                return this.descriptionLong;
            }

            /* renamed from: component6, reason: from getter */
            public final String getCtaMoreLabel() {
                return this.ctaMoreLabel;
            }

            /* renamed from: component7, reason: from getter */
            public final String getCtaCloseLabel() {
                return this.ctaCloseLabel;
            }

            public final P0InfoData copy(String title, String subtitle, String performance, String descriptionShort, String descriptionLong, String ctaMoreLabel, String ctaCloseLabel) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(performance, "performance");
                Intrinsics.checkNotNullParameter(descriptionShort, "descriptionShort");
                Intrinsics.checkNotNullParameter(descriptionLong, "descriptionLong");
                Intrinsics.checkNotNullParameter(ctaMoreLabel, "ctaMoreLabel");
                Intrinsics.checkNotNullParameter(ctaCloseLabel, "ctaCloseLabel");
                return new P0InfoData(title, subtitle, performance, descriptionShort, descriptionLong, ctaMoreLabel, ctaCloseLabel);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof P0InfoData)) {
                    return false;
                }
                P0InfoData p0InfoData = (P0InfoData) other;
                return Intrinsics.areEqual(this.title, p0InfoData.title) && Intrinsics.areEqual(this.subtitle, p0InfoData.subtitle) && Intrinsics.areEqual(this.performance, p0InfoData.performance) && Intrinsics.areEqual(this.descriptionShort, p0InfoData.descriptionShort) && Intrinsics.areEqual(this.descriptionLong, p0InfoData.descriptionLong) && Intrinsics.areEqual(this.ctaMoreLabel, p0InfoData.ctaMoreLabel) && Intrinsics.areEqual(this.ctaCloseLabel, p0InfoData.ctaCloseLabel);
            }

            public int hashCode() {
                return (((((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.performance.hashCode()) * 31) + this.descriptionShort.hashCode()) * 31) + this.descriptionLong.hashCode()) * 31) + this.ctaMoreLabel.hashCode()) * 31) + this.ctaCloseLabel.hashCode();
            }

            public String toString() {
                return "P0InfoData(title=" + this.title + ", subtitle=" + this.subtitle + ", performance=" + this.performance + ", descriptionShort=" + this.descriptionShort + ", descriptionLong=" + this.descriptionLong + ", ctaMoreLabel=" + this.ctaMoreLabel + ", ctaCloseLabel=" + this.ctaCloseLabel + ")";
            }

            public P0InfoData(String title, String subtitle, String performance, String descriptionShort, String descriptionLong, String ctaMoreLabel, String ctaCloseLabel) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(performance, "performance");
                Intrinsics.checkNotNullParameter(descriptionShort, "descriptionShort");
                Intrinsics.checkNotNullParameter(descriptionLong, "descriptionLong");
                Intrinsics.checkNotNullParameter(ctaMoreLabel, "ctaMoreLabel");
                Intrinsics.checkNotNullParameter(ctaCloseLabel, "ctaCloseLabel");
                this.title = title;
                this.subtitle = subtitle;
                this.performance = performance;
                this.descriptionShort = descriptionShort;
                this.descriptionLong = descriptionLong;
                this.ctaMoreLabel = ctaMoreLabel;
                this.ctaCloseLabel = ctaCloseLabel;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getPerformance() {
                return this.performance;
            }

            public final String getDescriptionShort() {
                return this.descriptionShort;
            }

            public final String getDescriptionLong() {
                return this.descriptionLong;
            }

            public final String getCtaMoreLabel() {
                return this.ctaMoreLabel;
            }

            public final String getCtaCloseLabel() {
                return this.ctaCloseLabel;
            }
        }

        /* compiled from: RecommendationReviewUiState.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$PensionData;", "", "title", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PensionData {
            public static final int $stable = 0;
            private final String description;
            private final String title;

            public static /* synthetic */ PensionData copy$default(PensionData pensionData, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pensionData.title;
                }
                if ((i & 2) != 0) {
                    str2 = pensionData.description;
                }
                return pensionData.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final PensionData copy(String title, String description) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                return new PensionData(title, description);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PensionData)) {
                    return false;
                }
                PensionData pensionData = (PensionData) other;
                return Intrinsics.areEqual(this.title, pensionData.title) && Intrinsics.areEqual(this.description, pensionData.description);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.description.hashCode();
            }

            public String toString() {
                return "PensionData(title=" + this.title + ", description=" + this.description + ")";
            }

            public PensionData(String title, String description) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                this.title = title;
                this.description = description;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001b\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0003HÆ\u0003J5\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Themes;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "themes", "", "Lcom/moneyfarm/sections/recommendationReview/models/ThemeModel;", "alerts", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/AlertStyle;", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getThemes", "()Ljava/util/List;", "getAlerts", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Themes extends RecommendationReviewUiState {
        public static final int $stable = 8;
        private final List<Pair<AlertStyle, String>> alerts;
        private final List<ThemeModel> themes;

        /* JADX WARN: Multi-variable type inference failed */
        public Themes() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Themes copy$default(Themes themes, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = themes.themes;
            }
            if ((i & 2) != 0) {
                list2 = themes.alerts;
            }
            return themes.copy(list, list2);
        }

        public final List<ThemeModel> component1() {
            return this.themes;
        }

        public final List<Pair<AlertStyle, String>> component2() {
            return this.alerts;
        }

        public final Themes copy(List<ThemeModel> themes, List<? extends Pair<? extends AlertStyle, String>> alerts) {
            Intrinsics.checkNotNullParameter(themes, "themes");
            Intrinsics.checkNotNullParameter(alerts, "alerts");
            return new Themes(themes, alerts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Themes)) {
                return false;
            }
            Themes themes = (Themes) other;
            return Intrinsics.areEqual(this.themes, themes.themes) && Intrinsics.areEqual(this.alerts, themes.alerts);
        }

        public int hashCode() {
            return (this.themes.hashCode() * 31) + this.alerts.hashCode();
        }

        public String toString() {
            return "Themes(themes=" + this.themes + ", alerts=" + this.alerts + ")";
        }

        public /* synthetic */ Themes(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
        }

        public final List<Pair<AlertStyle, String>> getAlerts() {
            return this.alerts;
        }

        public final List<ThemeModel> getThemes() {
            return this.themes;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Themes(List<ThemeModel> themes, List<? extends Pair<? extends AlertStyle, String>> alerts) {
            super(Weight.Themes, null);
            Intrinsics.checkNotNullParameter(themes, "themes");
            Intrinsics.checkNotNullParameter(alerts, "alerts");
            this.themes = themes;
            this.alerts = alerts;
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$TimeHorizon;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "selectedTimeHorizon", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "supportedTimeHorizon", "", "enabledTimeHorizon", "notification", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/AlertStyle;", "", "<init>", "(Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;Ljava/util/List;Ljava/util/List;Lkotlin/Pair;)V", "getSelectedTimeHorizon", "()Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "getSupportedTimeHorizon", "()Ljava/util/List;", "getEnabledTimeHorizon", "getNotification", "()Lkotlin/Pair;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TimeHorizon extends RecommendationReviewUiState {
        public static final int $stable = 8;
        private final List<TimeHorizonEntity> enabledTimeHorizon;
        private final Pair<AlertStyle, String> notification;
        private final TimeHorizonEntity selectedTimeHorizon;
        private final List<TimeHorizonEntity> supportedTimeHorizon;

        public TimeHorizon() {
            this(null, null, null, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TimeHorizon copy$default(TimeHorizon timeHorizon, TimeHorizonEntity timeHorizonEntity, List list, List list2, Pair pair, int i, Object obj) {
            if ((i & 1) != 0) {
                timeHorizonEntity = timeHorizon.selectedTimeHorizon;
            }
            if ((i & 2) != 0) {
                list = timeHorizon.supportedTimeHorizon;
            }
            if ((i & 4) != 0) {
                list2 = timeHorizon.enabledTimeHorizon;
            }
            if ((i & 8) != 0) {
                pair = timeHorizon.notification;
            }
            return timeHorizon.copy(timeHorizonEntity, list, list2, pair);
        }

        /* renamed from: component1, reason: from getter */
        public final TimeHorizonEntity getSelectedTimeHorizon() {
            return this.selectedTimeHorizon;
        }

        public final List<TimeHorizonEntity> component2() {
            return this.supportedTimeHorizon;
        }

        public final List<TimeHorizonEntity> component3() {
            return this.enabledTimeHorizon;
        }

        public final Pair<AlertStyle, String> component4() {
            return this.notification;
        }

        public final TimeHorizon copy(TimeHorizonEntity selectedTimeHorizon, List<? extends TimeHorizonEntity> supportedTimeHorizon, List<? extends TimeHorizonEntity> enabledTimeHorizon, Pair<? extends AlertStyle, String> notification) {
            Intrinsics.checkNotNullParameter(selectedTimeHorizon, "selectedTimeHorizon");
            Intrinsics.checkNotNullParameter(supportedTimeHorizon, "supportedTimeHorizon");
            Intrinsics.checkNotNullParameter(enabledTimeHorizon, "enabledTimeHorizon");
            return new TimeHorizon(selectedTimeHorizon, supportedTimeHorizon, enabledTimeHorizon, notification);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeHorizon)) {
                return false;
            }
            TimeHorizon timeHorizon = (TimeHorizon) other;
            return Intrinsics.areEqual(this.selectedTimeHorizon, timeHorizon.selectedTimeHorizon) && Intrinsics.areEqual(this.supportedTimeHorizon, timeHorizon.supportedTimeHorizon) && Intrinsics.areEqual(this.enabledTimeHorizon, timeHorizon.enabledTimeHorizon) && Intrinsics.areEqual(this.notification, timeHorizon.notification);
        }

        public int hashCode() {
            int hashCode = ((((this.selectedTimeHorizon.hashCode() * 31) + this.supportedTimeHorizon.hashCode()) * 31) + this.enabledTimeHorizon.hashCode()) * 31;
            Pair<AlertStyle, String> pair = this.notification;
            return hashCode + (pair == null ? 0 : pair.hashCode());
        }

        public String toString() {
            return "TimeHorizon(selectedTimeHorizon=" + this.selectedTimeHorizon + ", supportedTimeHorizon=" + this.supportedTimeHorizon + ", enabledTimeHorizon=" + this.enabledTimeHorizon + ", notification=" + this.notification + ")";
        }

        public /* synthetic */ TimeHorizon(TimeHorizonEntity.Undefined undefined, List list, List list2, Pair pair, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? TimeHorizonEntity.Undefined.INSTANCE : undefined, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? null : pair);
        }

        public final TimeHorizonEntity getSelectedTimeHorizon() {
            return this.selectedTimeHorizon;
        }

        public final List<TimeHorizonEntity> getSupportedTimeHorizon() {
            return this.supportedTimeHorizon;
        }

        public final List<TimeHorizonEntity> getEnabledTimeHorizon() {
            return this.enabledTimeHorizon;
        }

        public final Pair<AlertStyle, String> getNotification() {
            return this.notification;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TimeHorizon(TimeHorizonEntity selectedTimeHorizon, List<? extends TimeHorizonEntity> supportedTimeHorizon, List<? extends TimeHorizonEntity> enabledTimeHorizon, Pair<? extends AlertStyle, String> pair) {
            super(Weight.TimeHorizon, null);
            Intrinsics.checkNotNullParameter(selectedTimeHorizon, "selectedTimeHorizon");
            Intrinsics.checkNotNullParameter(supportedTimeHorizon, "supportedTimeHorizon");
            Intrinsics.checkNotNullParameter(enabledTimeHorizon, "enabledTimeHorizon");
            this.selectedTimeHorizon = selectedTimeHorizon;
            this.supportedTimeHorizon = supportedTimeHorizon;
            this.enabledTimeHorizon = enabledTimeHorizon;
            this.notification = pair;
        }
    }

    /* compiled from: RecommendationReviewUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$UnsuitableRecommendations;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UnsuitableRecommendations extends RecommendationReviewUiState {
        public static final int $stable = 0;
        public static final UnsuitableRecommendations INSTANCE = new UnsuitableRecommendations();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnsuitableRecommendations)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1227755114;
        }

        public String toString() {
            return "UnsuitableRecommendations";
        }

        private UnsuitableRecommendations() {
            super(Weight.UnsuitableRecommendations, null);
        }
    }
}
