package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.FeatureItem;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPlanUiState.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;", "", "Success", "Loading", "Error", "EmptyStateBanner", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$EmptyStateBanner;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Error;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Loading;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface RecurringPlanUiState {

    /* compiled from: RecurringPlanUiState.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u000501234BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J]\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;", "investmentContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$InvestmentContainer;", "paymentContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$PaymentContainer;", "currentPlan", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$Summary;", "topContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;", "bottomSheet", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;", "ctaLabel", "", "onCtaClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$InvestmentContainer;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$PaymentContainer;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$Summary;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getInvestmentContainer", "()Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$InvestmentContainer;", "getPaymentContainer", "()Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$PaymentContainer;", "getCurrentPlan", "()Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$Summary;", "getTopContainer", "()Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;", "getBottomSheet", "()Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;", "getCtaLabel", "()Ljava/lang/String;", "getOnCtaClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "InvestmentContainer", "Summary", "PaymentContainer", "TopContainer", "BottomSheet", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Success implements RecurringPlanUiState {
        public static final int $stable = 8;
        private final BottomSheet bottomSheet;
        private final String ctaLabel;
        private final Summary currentPlan;
        private final InvestmentContainer investmentContainer;
        private final Function0<Unit> onCtaClick;
        private final PaymentContainer paymentContainer;
        private final TopContainer topContainer;

        public static /* synthetic */ Success copy$default(Success success, InvestmentContainer investmentContainer, PaymentContainer paymentContainer, Summary summary, TopContainer topContainer, BottomSheet bottomSheet, String str, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                investmentContainer = success.investmentContainer;
            }
            if ((i & 2) != 0) {
                paymentContainer = success.paymentContainer;
            }
            if ((i & 4) != 0) {
                summary = success.currentPlan;
            }
            if ((i & 8) != 0) {
                topContainer = success.topContainer;
            }
            if ((i & 16) != 0) {
                bottomSheet = success.bottomSheet;
            }
            if ((i & 32) != 0) {
                str = success.ctaLabel;
            }
            if ((i & 64) != 0) {
                function0 = success.onCtaClick;
            }
            String str2 = str;
            Function0 function02 = function0;
            BottomSheet bottomSheet2 = bottomSheet;
            Summary summary2 = summary;
            return success.copy(investmentContainer, paymentContainer, summary2, topContainer, bottomSheet2, str2, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final InvestmentContainer getInvestmentContainer() {
            return this.investmentContainer;
        }

        /* renamed from: component2, reason: from getter */
        public final PaymentContainer getPaymentContainer() {
            return this.paymentContainer;
        }

        /* renamed from: component3, reason: from getter */
        public final Summary getCurrentPlan() {
            return this.currentPlan;
        }

        /* renamed from: component4, reason: from getter */
        public final TopContainer getTopContainer() {
            return this.topContainer;
        }

        /* renamed from: component5, reason: from getter */
        public final BottomSheet getBottomSheet() {
            return this.bottomSheet;
        }

        /* renamed from: component6, reason: from getter */
        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final Function0<Unit> component7() {
            return this.onCtaClick;
        }

        public final Success copy(InvestmentContainer investmentContainer, PaymentContainer paymentContainer, Summary currentPlan, TopContainer topContainer, BottomSheet bottomSheet, String ctaLabel, Function0<Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(investmentContainer, "investmentContainer");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            return new Success(investmentContainer, paymentContainer, currentPlan, topContainer, bottomSheet, ctaLabel, onCtaClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.investmentContainer, success.investmentContainer) && Intrinsics.areEqual(this.paymentContainer, success.paymentContainer) && Intrinsics.areEqual(this.currentPlan, success.currentPlan) && Intrinsics.areEqual(this.topContainer, success.topContainer) && Intrinsics.areEqual(this.bottomSheet, success.bottomSheet) && Intrinsics.areEqual(this.ctaLabel, success.ctaLabel) && Intrinsics.areEqual(this.onCtaClick, success.onCtaClick);
        }

        public int hashCode() {
            int hashCode = this.investmentContainer.hashCode() * 31;
            PaymentContainer paymentContainer = this.paymentContainer;
            int hashCode2 = (hashCode + (paymentContainer == null ? 0 : paymentContainer.hashCode())) * 31;
            Summary summary = this.currentPlan;
            int hashCode3 = (hashCode2 + (summary == null ? 0 : summary.hashCode())) * 31;
            TopContainer topContainer = this.topContainer;
            int hashCode4 = (hashCode3 + (topContainer == null ? 0 : topContainer.hashCode())) * 31;
            BottomSheet bottomSheet = this.bottomSheet;
            return ((((hashCode4 + (bottomSheet != null ? bottomSheet.hashCode() : 0)) * 31) + this.ctaLabel.hashCode()) * 31) + this.onCtaClick.hashCode();
        }

        public String toString() {
            return "Success(investmentContainer=" + this.investmentContainer + ", paymentContainer=" + this.paymentContainer + ", currentPlan=" + this.currentPlan + ", topContainer=" + this.topContainer + ", bottomSheet=" + this.bottomSheet + ", ctaLabel=" + this.ctaLabel + ", onCtaClick=" + this.onCtaClick + ")";
        }

        public Success(InvestmentContainer investmentContainer, PaymentContainer paymentContainer, Summary summary, TopContainer topContainer, BottomSheet bottomSheet, String ctaLabel, Function0<Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(investmentContainer, "investmentContainer");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            this.investmentContainer = investmentContainer;
            this.paymentContainer = paymentContainer;
            this.currentPlan = summary;
            this.topContainer = topContainer;
            this.bottomSheet = bottomSheet;
            this.ctaLabel = ctaLabel;
            this.onCtaClick = onCtaClick;
        }

        public final InvestmentContainer getInvestmentContainer() {
            return this.investmentContainer;
        }

        public final PaymentContainer getPaymentContainer() {
            return this.paymentContainer;
        }

        public final Summary getCurrentPlan() {
            return this.currentPlan;
        }

        public final TopContainer getTopContainer() {
            return this.topContainer;
        }

        public final BottomSheet getBottomSheet() {
            return this.bottomSheet;
        }

        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final Function0<Unit> getOnCtaClick() {
            return this.onCtaClick;
        }

        /* compiled from: RecurringPlanUiState.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$InvestmentContainer;", "", "totalFormatted", "", "instruments", "", "Lcom/moneyfarm/sections/addfunds/recurringPlan/BasicInvestmentListItem;", "loadMore", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getTotalFormatted", "()Ljava/lang/String;", "getInstruments", "()Ljava/util/List;", "getLoadMore", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InvestmentContainer {
            public static final int $stable = 8;
            private final List<BasicInvestmentListItem> instruments;
            private final boolean loadMore;
            private final String totalFormatted;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InvestmentContainer copy$default(InvestmentContainer investmentContainer, String str, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = investmentContainer.totalFormatted;
                }
                if ((i & 2) != 0) {
                    list = investmentContainer.instruments;
                }
                if ((i & 4) != 0) {
                    z = investmentContainer.loadMore;
                }
                return investmentContainer.copy(str, list, z);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTotalFormatted() {
                return this.totalFormatted;
            }

            public final List<BasicInvestmentListItem> component2() {
                return this.instruments;
            }

            /* renamed from: component3, reason: from getter */
            public final boolean getLoadMore() {
                return this.loadMore;
            }

            public final InvestmentContainer copy(String totalFormatted, List<BasicInvestmentListItem> instruments, boolean loadMore) {
                Intrinsics.checkNotNullParameter(totalFormatted, "totalFormatted");
                Intrinsics.checkNotNullParameter(instruments, "instruments");
                return new InvestmentContainer(totalFormatted, instruments, loadMore);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InvestmentContainer)) {
                    return false;
                }
                InvestmentContainer investmentContainer = (InvestmentContainer) other;
                return Intrinsics.areEqual(this.totalFormatted, investmentContainer.totalFormatted) && Intrinsics.areEqual(this.instruments, investmentContainer.instruments) && this.loadMore == investmentContainer.loadMore;
            }

            public int hashCode() {
                return (((this.totalFormatted.hashCode() * 31) + this.instruments.hashCode()) * 31) + Boolean.hashCode(this.loadMore);
            }

            public String toString() {
                return "InvestmentContainer(totalFormatted=" + this.totalFormatted + ", instruments=" + this.instruments + ", loadMore=" + this.loadMore + ")";
            }

            public InvestmentContainer(String totalFormatted, List<BasicInvestmentListItem> instruments, boolean z) {
                Intrinsics.checkNotNullParameter(totalFormatted, "totalFormatted");
                Intrinsics.checkNotNullParameter(instruments, "instruments");
                this.totalFormatted = totalFormatted;
                this.instruments = instruments;
                this.loadMore = z;
            }

            public /* synthetic */ InvestmentContainer(String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, list, (i & 4) != 0 ? false : z);
            }

            public final List<BasicInvestmentListItem> getInstruments() {
                return this.instruments;
            }

            public final boolean getLoadMore() {
                return this.loadMore;
            }

            public final String getTotalFormatted() {
                return this.totalFormatted;
            }
        }

        /* compiled from: RecurringPlanUiState.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$Summary;", "", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "title", "", "description", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getIcon", "()Lcom/mikepenz/iconics/typeface/IIcon;", "getTitle", "()Ljava/lang/String;", "getDescription", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Summary {
            public static final int $stable = 8;
            private final String description;
            private final IIcon icon;
            private final Function0<Unit> onClick;
            private final String title;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Summary copy$default(Summary summary, IIcon iIcon, String str, String str2, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    iIcon = summary.icon;
                }
                if ((i & 2) != 0) {
                    str = summary.title;
                }
                if ((i & 4) != 0) {
                    str2 = summary.description;
                }
                if ((i & 8) != 0) {
                    function0 = summary.onClick;
                }
                return summary.copy(iIcon, str, str2, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final IIcon getIcon() {
                return this.icon;
            }

            /* renamed from: component2, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component3, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final Function0<Unit> component4() {
                return this.onClick;
            }

            public final Summary copy(IIcon icon, String title, String description, Function0<Unit> onClick) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                return new Summary(icon, title, description, onClick);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Summary)) {
                    return false;
                }
                Summary summary = (Summary) other;
                return Intrinsics.areEqual(this.icon, summary.icon) && Intrinsics.areEqual(this.title, summary.title) && Intrinsics.areEqual(this.description, summary.description) && Intrinsics.areEqual(this.onClick, summary.onClick);
            }

            public int hashCode() {
                return (((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.onClick.hashCode();
            }

            public String toString() {
                return "Summary(icon=" + this.icon + ", title=" + this.title + ", description=" + this.description + ", onClick=" + this.onClick + ")";
            }

            public Summary(IIcon icon, String title, String description, Function0<Unit> onClick) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.icon = icon;
                this.title = title;
                this.description = description;
                this.onClick = onClick;
            }

            public final String getDescription() {
                return this.description;
            }

            public final IIcon getIcon() {
                return this.icon;
            }

            public final Function0<Unit> getOnClick() {
                return this.onClick;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: RecurringPlanUiState.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$PaymentContainer;", "", "totalFormatted", "", "payments", "", "Lcom/moneyfarm/sections/addfunds/recurringPlan/PaymentEntry;", "onCtaClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "getTotalFormatted", "()Ljava/lang/String;", "getPayments", "()Ljava/util/List;", "getOnCtaClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PaymentContainer {
            public static final int $stable = 8;
            private final Function0<Unit> onCtaClick;
            private final List<PaymentEntry> payments;
            private final String totalFormatted;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PaymentContainer copy$default(PaymentContainer paymentContainer, String str, List list, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = paymentContainer.totalFormatted;
                }
                if ((i & 2) != 0) {
                    list = paymentContainer.payments;
                }
                if ((i & 4) != 0) {
                    function0 = paymentContainer.onCtaClick;
                }
                return paymentContainer.copy(str, list, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTotalFormatted() {
                return this.totalFormatted;
            }

            public final List<PaymentEntry> component2() {
                return this.payments;
            }

            public final Function0<Unit> component3() {
                return this.onCtaClick;
            }

            public final PaymentContainer copy(String totalFormatted, List<PaymentEntry> payments, Function0<Unit> onCtaClick) {
                Intrinsics.checkNotNullParameter(totalFormatted, "totalFormatted");
                Intrinsics.checkNotNullParameter(payments, "payments");
                Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
                return new PaymentContainer(totalFormatted, payments, onCtaClick);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PaymentContainer)) {
                    return false;
                }
                PaymentContainer paymentContainer = (PaymentContainer) other;
                return Intrinsics.areEqual(this.totalFormatted, paymentContainer.totalFormatted) && Intrinsics.areEqual(this.payments, paymentContainer.payments) && Intrinsics.areEqual(this.onCtaClick, paymentContainer.onCtaClick);
            }

            public int hashCode() {
                return (((this.totalFormatted.hashCode() * 31) + this.payments.hashCode()) * 31) + this.onCtaClick.hashCode();
            }

            public String toString() {
                return "PaymentContainer(totalFormatted=" + this.totalFormatted + ", payments=" + this.payments + ", onCtaClick=" + this.onCtaClick + ")";
            }

            public PaymentContainer(String totalFormatted, List<PaymentEntry> payments, Function0<Unit> onCtaClick) {
                Intrinsics.checkNotNullParameter(totalFormatted, "totalFormatted");
                Intrinsics.checkNotNullParameter(payments, "payments");
                Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
                this.totalFormatted = totalFormatted;
                this.payments = payments;
                this.onCtaClick = onCtaClick;
            }

            public final Function0<Unit> getOnCtaClick() {
                return this.onCtaClick;
            }

            public final List<PaymentEntry> getPayments() {
                return this.payments;
            }

            public final String getTotalFormatted() {
                return this.totalFormatted;
            }
        }

        /* compiled from: RecurringPlanUiState.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;", "", "NoPayments", "InsufficientFunds", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer$InsufficientFunds;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer$NoPayments;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface TopContainer {

            /* compiled from: RecurringPlanUiState.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer$NoPayments;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class NoPayments implements TopContainer {
                public static final int $stable = 0;
                private final Function0<Unit> onClick;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ NoPayments copy$default(NoPayments noPayments, Function0 function0, int i, Object obj) {
                    if ((i & 1) != 0) {
                        function0 = noPayments.onClick;
                    }
                    return noPayments.copy(function0);
                }

                public final Function0<Unit> component1() {
                    return this.onClick;
                }

                public final NoPayments copy(Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    return new NoPayments(onClick);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof NoPayments) && Intrinsics.areEqual(this.onClick, ((NoPayments) other).onClick);
                }

                public int hashCode() {
                    return this.onClick.hashCode();
                }

                public String toString() {
                    return "NoPayments(onClick=" + this.onClick + ")";
                }

                public NoPayments(Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    this.onClick = onClick;
                }

                public final Function0<Unit> getOnClick() {
                    return this.onClick;
                }
            }

            /* compiled from: RecurringPlanUiState.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer$InsufficientFunds;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;", "alertCta", "Lcom/moneyfarm/ds/composables/AlertCta;", "<init>", "(Lcom/moneyfarm/ds/composables/AlertCta;)V", "getAlertCta", "()Lcom/moneyfarm/ds/composables/AlertCta;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class InsufficientFunds implements TopContainer {
                public static final int $stable = AlertCta.$stable;
                private final AlertCta alertCta;

                public static /* synthetic */ InsufficientFunds copy$default(InsufficientFunds insufficientFunds, AlertCta alertCta, int i, Object obj) {
                    if ((i & 1) != 0) {
                        alertCta = insufficientFunds.alertCta;
                    }
                    return insufficientFunds.copy(alertCta);
                }

                /* renamed from: component1, reason: from getter */
                public final AlertCta getAlertCta() {
                    return this.alertCta;
                }

                public final InsufficientFunds copy(AlertCta alertCta) {
                    Intrinsics.checkNotNullParameter(alertCta, "alertCta");
                    return new InsufficientFunds(alertCta);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof InsufficientFunds) && Intrinsics.areEqual(this.alertCta, ((InsufficientFunds) other).alertCta);
                }

                public int hashCode() {
                    return this.alertCta.hashCode();
                }

                public String toString() {
                    return "InsufficientFunds(alertCta=" + this.alertCta + ")";
                }

                public InsufficientFunds(AlertCta alertCta) {
                    Intrinsics.checkNotNullParameter(alertCta, "alertCta");
                    this.alertCta = alertCta;
                }

                public final AlertCta getAlertCta() {
                    return this.alertCta;
                }
            }
        }

        /* compiled from: RecurringPlanUiState.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;", "", "PickPaymentMethod", "Confirmation", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$Confirmation;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$PickPaymentMethod;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface BottomSheet {

            /* compiled from: RecurringPlanUiState.kt */
            @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010 \u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\t\u0010$\u001a\u00020\u0010HÆ\u0003Jq\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R%\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$PickPaymentMethod;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;", "autoPaymentAmount", "Ljava/math/BigDecimal;", "regularPlanAmount", "paymentEntries", "", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/PaymentEntry;", "", "adjustToAmount", "onUpdateLater", "Lkotlin/Function0;", "", "onAdjust", "key", "Ljava/util/UUID;", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/List;Ljava/math/BigDecimal;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/UUID;)V", "getAutoPaymentAmount", "()Ljava/math/BigDecimal;", "getRegularPlanAmount", "getPaymentEntries", "()Ljava/util/List;", "getAdjustToAmount", "getOnUpdateLater", "()Lkotlin/jvm/functions/Function0;", "getOnAdjust", "getKey", "()Ljava/util/UUID;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class PickPaymentMethod implements BottomSheet {
                public static final int $stable = 8;
                private final BigDecimal adjustToAmount;
                private final BigDecimal autoPaymentAmount;
                private final UUID key;
                private final Function0<Unit> onAdjust;
                private final Function0<Unit> onUpdateLater;
                private final List<Pair<PaymentEntry, Boolean>> paymentEntries;
                private final BigDecimal regularPlanAmount;

                public static /* synthetic */ PickPaymentMethod copy$default(PickPaymentMethod pickPaymentMethod, BigDecimal bigDecimal, BigDecimal bigDecimal2, List list, BigDecimal bigDecimal3, Function0 function0, Function0 function02, UUID uuid, int i, Object obj) {
                    if ((i & 1) != 0) {
                        bigDecimal = pickPaymentMethod.autoPaymentAmount;
                    }
                    if ((i & 2) != 0) {
                        bigDecimal2 = pickPaymentMethod.regularPlanAmount;
                    }
                    if ((i & 4) != 0) {
                        list = pickPaymentMethod.paymentEntries;
                    }
                    if ((i & 8) != 0) {
                        bigDecimal3 = pickPaymentMethod.adjustToAmount;
                    }
                    if ((i & 16) != 0) {
                        function0 = pickPaymentMethod.onUpdateLater;
                    }
                    if ((i & 32) != 0) {
                        function02 = pickPaymentMethod.onAdjust;
                    }
                    if ((i & 64) != 0) {
                        uuid = pickPaymentMethod.key;
                    }
                    Function0 function03 = function02;
                    UUID uuid2 = uuid;
                    Function0 function04 = function0;
                    List list2 = list;
                    return pickPaymentMethod.copy(bigDecimal, bigDecimal2, list2, bigDecimal3, function04, function03, uuid2);
                }

                /* renamed from: component1, reason: from getter */
                public final BigDecimal getAutoPaymentAmount() {
                    return this.autoPaymentAmount;
                }

                /* renamed from: component2, reason: from getter */
                public final BigDecimal getRegularPlanAmount() {
                    return this.regularPlanAmount;
                }

                public final List<Pair<PaymentEntry, Boolean>> component3() {
                    return this.paymentEntries;
                }

                /* renamed from: component4, reason: from getter */
                public final BigDecimal getAdjustToAmount() {
                    return this.adjustToAmount;
                }

                public final Function0<Unit> component5() {
                    return this.onUpdateLater;
                }

                public final Function0<Unit> component6() {
                    return this.onAdjust;
                }

                /* renamed from: component7, reason: from getter */
                public final UUID getKey() {
                    return this.key;
                }

                public final PickPaymentMethod copy(BigDecimal autoPaymentAmount, BigDecimal regularPlanAmount, List<Pair<PaymentEntry, Boolean>> paymentEntries, BigDecimal adjustToAmount, Function0<Unit> onUpdateLater, Function0<Unit> onAdjust, UUID key) {
                    Intrinsics.checkNotNullParameter(autoPaymentAmount, "autoPaymentAmount");
                    Intrinsics.checkNotNullParameter(regularPlanAmount, "regularPlanAmount");
                    Intrinsics.checkNotNullParameter(adjustToAmount, "adjustToAmount");
                    Intrinsics.checkNotNullParameter(onUpdateLater, "onUpdateLater");
                    Intrinsics.checkNotNullParameter(key, "key");
                    return new PickPaymentMethod(autoPaymentAmount, regularPlanAmount, paymentEntries, adjustToAmount, onUpdateLater, onAdjust, key);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PickPaymentMethod)) {
                        return false;
                    }
                    PickPaymentMethod pickPaymentMethod = (PickPaymentMethod) other;
                    return Intrinsics.areEqual(this.autoPaymentAmount, pickPaymentMethod.autoPaymentAmount) && Intrinsics.areEqual(this.regularPlanAmount, pickPaymentMethod.regularPlanAmount) && Intrinsics.areEqual(this.paymentEntries, pickPaymentMethod.paymentEntries) && Intrinsics.areEqual(this.adjustToAmount, pickPaymentMethod.adjustToAmount) && Intrinsics.areEqual(this.onUpdateLater, pickPaymentMethod.onUpdateLater) && Intrinsics.areEqual(this.onAdjust, pickPaymentMethod.onAdjust) && Intrinsics.areEqual(this.key, pickPaymentMethod.key);
                }

                public int hashCode() {
                    int hashCode = ((this.autoPaymentAmount.hashCode() * 31) + this.regularPlanAmount.hashCode()) * 31;
                    List<Pair<PaymentEntry, Boolean>> list = this.paymentEntries;
                    int hashCode2 = (((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.adjustToAmount.hashCode()) * 31) + this.onUpdateLater.hashCode()) * 31;
                    Function0<Unit> function0 = this.onAdjust;
                    return ((hashCode2 + (function0 != null ? function0.hashCode() : 0)) * 31) + this.key.hashCode();
                }

                public String toString() {
                    return "PickPaymentMethod(autoPaymentAmount=" + this.autoPaymentAmount + ", regularPlanAmount=" + this.regularPlanAmount + ", paymentEntries=" + this.paymentEntries + ", adjustToAmount=" + this.adjustToAmount + ", onUpdateLater=" + this.onUpdateLater + ", onAdjust=" + this.onAdjust + ", key=" + this.key + ")";
                }

                public PickPaymentMethod(BigDecimal autoPaymentAmount, BigDecimal regularPlanAmount, List<Pair<PaymentEntry, Boolean>> list, BigDecimal adjustToAmount, Function0<Unit> onUpdateLater, Function0<Unit> function0, UUID key) {
                    Intrinsics.checkNotNullParameter(autoPaymentAmount, "autoPaymentAmount");
                    Intrinsics.checkNotNullParameter(regularPlanAmount, "regularPlanAmount");
                    Intrinsics.checkNotNullParameter(adjustToAmount, "adjustToAmount");
                    Intrinsics.checkNotNullParameter(onUpdateLater, "onUpdateLater");
                    Intrinsics.checkNotNullParameter(key, "key");
                    this.autoPaymentAmount = autoPaymentAmount;
                    this.regularPlanAmount = regularPlanAmount;
                    this.paymentEntries = list;
                    this.adjustToAmount = adjustToAmount;
                    this.onUpdateLater = onUpdateLater;
                    this.onAdjust = function0;
                    this.key = key;
                }

                public final BigDecimal getAutoPaymentAmount() {
                    return this.autoPaymentAmount;
                }

                public final BigDecimal getRegularPlanAmount() {
                    return this.regularPlanAmount;
                }

                public final List<Pair<PaymentEntry, Boolean>> getPaymentEntries() {
                    return this.paymentEntries;
                }

                public final BigDecimal getAdjustToAmount() {
                    return this.adjustToAmount;
                }

                public final Function0<Unit> getOnUpdateLater() {
                    return this.onUpdateLater;
                }

                public final Function0<Unit> getOnAdjust() {
                    return this.onAdjust;
                }

                public final UUID getKey() {
                    return this.key;
                }
            }

            /* compiled from: RecurringPlanUiState.kt */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$Confirmation;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;", "title", "", "message", "positiveLabel", "onPositiveClick", "Lkotlin/Function0;", "", "negativeLabel", "onNegativeClick", "key", "Ljava/util/UUID;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/UUID;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getPositiveLabel", "getOnPositiveClick", "()Lkotlin/jvm/functions/Function0;", "getNegativeLabel", "getOnNegativeClick", "getKey", "()Ljava/util/UUID;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Confirmation implements BottomSheet {
                public static final int $stable = 8;
                private final UUID key;
                private final String message;
                private final String negativeLabel;
                private final Function0<Unit> onNegativeClick;
                private final Function0<Unit> onPositiveClick;
                private final String positiveLabel;
                private final String title;

                public static /* synthetic */ Confirmation copy$default(Confirmation confirmation, String str, String str2, String str3, Function0 function0, String str4, Function0 function02, UUID uuid, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = confirmation.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = confirmation.message;
                    }
                    if ((i & 4) != 0) {
                        str3 = confirmation.positiveLabel;
                    }
                    if ((i & 8) != 0) {
                        function0 = confirmation.onPositiveClick;
                    }
                    if ((i & 16) != 0) {
                        str4 = confirmation.negativeLabel;
                    }
                    if ((i & 32) != 0) {
                        function02 = confirmation.onNegativeClick;
                    }
                    if ((i & 64) != 0) {
                        uuid = confirmation.key;
                    }
                    Function0 function03 = function02;
                    UUID uuid2 = uuid;
                    String str5 = str4;
                    String str6 = str3;
                    return confirmation.copy(str, str2, str6, function0, str5, function03, uuid2);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                /* renamed from: component3, reason: from getter */
                public final String getPositiveLabel() {
                    return this.positiveLabel;
                }

                public final Function0<Unit> component4() {
                    return this.onPositiveClick;
                }

                /* renamed from: component5, reason: from getter */
                public final String getNegativeLabel() {
                    return this.negativeLabel;
                }

                public final Function0<Unit> component6() {
                    return this.onNegativeClick;
                }

                /* renamed from: component7, reason: from getter */
                public final UUID getKey() {
                    return this.key;
                }

                public final Confirmation copy(String title, String message, String positiveLabel, Function0<Unit> onPositiveClick, String negativeLabel, Function0<Unit> onNegativeClick, UUID key) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(positiveLabel, "positiveLabel");
                    Intrinsics.checkNotNullParameter(onPositiveClick, "onPositiveClick");
                    Intrinsics.checkNotNullParameter(negativeLabel, "negativeLabel");
                    Intrinsics.checkNotNullParameter(onNegativeClick, "onNegativeClick");
                    Intrinsics.checkNotNullParameter(key, "key");
                    return new Confirmation(title, message, positiveLabel, onPositiveClick, negativeLabel, onNegativeClick, key);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Confirmation)) {
                        return false;
                    }
                    Confirmation confirmation = (Confirmation) other;
                    return Intrinsics.areEqual(this.title, confirmation.title) && Intrinsics.areEqual(this.message, confirmation.message) && Intrinsics.areEqual(this.positiveLabel, confirmation.positiveLabel) && Intrinsics.areEqual(this.onPositiveClick, confirmation.onPositiveClick) && Intrinsics.areEqual(this.negativeLabel, confirmation.negativeLabel) && Intrinsics.areEqual(this.onNegativeClick, confirmation.onNegativeClick) && Intrinsics.areEqual(this.key, confirmation.key);
                }

                public int hashCode() {
                    return (((((((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.positiveLabel.hashCode()) * 31) + this.onPositiveClick.hashCode()) * 31) + this.negativeLabel.hashCode()) * 31) + this.onNegativeClick.hashCode()) * 31) + this.key.hashCode();
                }

                public String toString() {
                    return "Confirmation(title=" + this.title + ", message=" + this.message + ", positiveLabel=" + this.positiveLabel + ", onPositiveClick=" + this.onPositiveClick + ", negativeLabel=" + this.negativeLabel + ", onNegativeClick=" + this.onNegativeClick + ", key=" + this.key + ")";
                }

                public Confirmation(String title, String message, String positiveLabel, Function0<Unit> onPositiveClick, String negativeLabel, Function0<Unit> onNegativeClick, UUID key) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(positiveLabel, "positiveLabel");
                    Intrinsics.checkNotNullParameter(onPositiveClick, "onPositiveClick");
                    Intrinsics.checkNotNullParameter(negativeLabel, "negativeLabel");
                    Intrinsics.checkNotNullParameter(onNegativeClick, "onNegativeClick");
                    Intrinsics.checkNotNullParameter(key, "key");
                    this.title = title;
                    this.message = message;
                    this.positiveLabel = positiveLabel;
                    this.onPositiveClick = onPositiveClick;
                    this.negativeLabel = negativeLabel;
                    this.onNegativeClick = onNegativeClick;
                    this.key = key;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getMessage() {
                    return this.message;
                }

                public final String getPositiveLabel() {
                    return this.positiveLabel;
                }

                public final Function0<Unit> getOnPositiveClick() {
                    return this.onPositiveClick;
                }

                public final String getNegativeLabel() {
                    return this.negativeLabel;
                }

                public final Function0<Unit> getOnNegativeClick() {
                    return this.onNegativeClick;
                }

                public final UUID getKey() {
                    return this.key;
                }
            }
        }
    }

    /* compiled from: RecurringPlanUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Loading;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading implements RecurringPlanUiState {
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
            return 817384691;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
        }
    }

    /* compiled from: RecurringPlanUiState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Error;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements RecurringPlanUiState {
        public static final int $stable = 8;
        private final MfErrorEntity error;

        public static /* synthetic */ Error copy$default(Error error, MfErrorEntity mfErrorEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                mfErrorEntity = error.error;
            }
            return error.copy(mfErrorEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final MfErrorEntity getError() {
            return this.error;
        }

        public final Error copy(MfErrorEntity error) {
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public int hashCode() {
            MfErrorEntity mfErrorEntity = this.error;
            if (mfErrorEntity == null) {
                return 0;
            }
            return mfErrorEntity.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.error + ")";
        }

        public Error(MfErrorEntity mfErrorEntity) {
            this.error = mfErrorEntity;
        }

        public final MfErrorEntity getError() {
            return this.error;
        }
    }

    /* compiled from: RecurringPlanUiState.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$EmptyStateBanner;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;", "title", "", "description", "elements", "", "Lcom/moneyfarm/ds/composables/FeatureItem;", "ctaLabel", "onCtaClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getElements", "()Ljava/util/List;", "getCtaLabel", "getOnCtaClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EmptyStateBanner implements RecurringPlanUiState {
        public static final int $stable = 8;
        private final String ctaLabel;
        private final String description;
        private final List<FeatureItem> elements;
        private final Function0<Unit> onCtaClick;
        private final String title;

        public static /* synthetic */ EmptyStateBanner copy$default(EmptyStateBanner emptyStateBanner, String str, String str2, List list, String str3, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = emptyStateBanner.title;
            }
            if ((i & 2) != 0) {
                str2 = emptyStateBanner.description;
            }
            if ((i & 4) != 0) {
                list = emptyStateBanner.elements;
            }
            if ((i & 8) != 0) {
                str3 = emptyStateBanner.ctaLabel;
            }
            if ((i & 16) != 0) {
                function0 = emptyStateBanner.onCtaClick;
            }
            Function0 function02 = function0;
            List list2 = list;
            return emptyStateBanner.copy(str, str2, list2, str3, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final List<FeatureItem> component3() {
            return this.elements;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final Function0<Unit> component5() {
            return this.onCtaClick;
        }

        public final EmptyStateBanner copy(String title, String description, List<FeatureItem> elements, String ctaLabel, Function0<Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            return new EmptyStateBanner(title, description, elements, ctaLabel, onCtaClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyStateBanner)) {
                return false;
            }
            EmptyStateBanner emptyStateBanner = (EmptyStateBanner) other;
            return Intrinsics.areEqual(this.title, emptyStateBanner.title) && Intrinsics.areEqual(this.description, emptyStateBanner.description) && Intrinsics.areEqual(this.elements, emptyStateBanner.elements) && Intrinsics.areEqual(this.ctaLabel, emptyStateBanner.ctaLabel) && Intrinsics.areEqual(this.onCtaClick, emptyStateBanner.onCtaClick);
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.elements.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + this.onCtaClick.hashCode();
        }

        public String toString() {
            return "EmptyStateBanner(title=" + this.title + ", description=" + this.description + ", elements=" + this.elements + ", ctaLabel=" + this.ctaLabel + ", onCtaClick=" + this.onCtaClick + ")";
        }

        public EmptyStateBanner(String title, String description, List<FeatureItem> elements, String ctaLabel, Function0<Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            this.title = title;
            this.description = description;
            this.elements = elements;
            this.ctaLabel = ctaLabel;
            this.onCtaClick = onCtaClick;
        }

        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final String getDescription() {
            return this.description;
        }

        public final List<FeatureItem> getElements() {
            return this.elements;
        }

        public final Function0<Unit> getOnCtaClick() {
            return this.onCtaClick;
        }

        public final String getTitle() {
            return this.title;
        }
    }
}
