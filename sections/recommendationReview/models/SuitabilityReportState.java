package com.moneyfarm.sections.recommendationReview.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntrySuitabilityReportConfirmationCardBinding;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedViewMarkdown;
import io.sentry.protocol.Request;
import io.supercharge.shimmerlayout.ShimmerLayout;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuitabilityReportState.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015JF\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u000fH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0003\u0016\u0017\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "", "checkboxLabel", "", "getCheckboxLabel", "()Ljava/lang/String;", "urlPlaceholder", "getUrlPlaceholder", "applyToUi", "", "binding", "Lcom/moneyfarm/databinding/EntrySuitabilityReportConfirmationCardBinding;", "onRetry", "Lkotlin/Function0;", "onDownload", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "onCheckboxChange", "", "Loading", "Error", "Success", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState$Error;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState$Loading;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface SuitabilityReportState {

    /* compiled from: SuitabilityReportState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static String getCheckboxLabel(SuitabilityReportState suitabilityReportState) {
            return SuitabilityReportState.super.getCheckboxLabel();
        }

        @Deprecated
        public static String getUrlPlaceholder(SuitabilityReportState suitabilityReportState) {
            return SuitabilityReportState.super.getUrlPlaceholder();
        }

        @Deprecated
        public static void applyToUi(SuitabilityReportState suitabilityReportState, EntrySuitabilityReportConfirmationCardBinding binding, Function0<Unit> onRetry, Function1<? super PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> onDownload, Function1<? super Boolean, Unit> onCheckboxChange) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(onRetry, "onRetry");
            Intrinsics.checkNotNullParameter(onDownload, "onDownload");
            Intrinsics.checkNotNullParameter(onCheckboxChange, "onCheckboxChange");
            SuitabilityReportState.super.applyToUi(binding, onRetry, onDownload, onCheckboxChange);
        }
    }

    default String getCheckboxLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15988getPortfolioSuitabilityReportLabelJxLJQgU(), new MfSParam[0]);
    }

    default String getUrlPlaceholder() {
        return "{documentURL}";
    }

    /* compiled from: SuitabilityReportState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState$Loading;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading implements SuitabilityReportState {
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
            return 759048368;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public void applyToUi(EntrySuitabilityReportConfirmationCardBinding entrySuitabilityReportConfirmationCardBinding, Function0<Unit> function0, Function1<? super PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> function1, Function1<? super Boolean, Unit> function12) {
            super.applyToUi(entrySuitabilityReportConfirmationCardBinding, function0, function1, function12);
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public String getCheckboxLabel() {
            return super.getCheckboxLabel();
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public String getUrlPlaceholder() {
            return super.getUrlPlaceholder();
        }
    }

    /* compiled from: SuitabilityReportState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState$Error;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "<init>", "()V", "errorLabel", "", "getErrorLabel", "()Ljava/lang/String;", "ctaLabel", "getCtaLabel", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements SuitabilityReportState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -591042948;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public void applyToUi(EntrySuitabilityReportConfirmationCardBinding entrySuitabilityReportConfirmationCardBinding, Function0<Unit> function0, Function1<? super PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> function1, Function1<? super Boolean, Unit> function12) {
            super.applyToUi(entrySuitabilityReportConfirmationCardBinding, function0, function1, function12);
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public String getCheckboxLabel() {
            return super.getCheckboxLabel();
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public String getUrlPlaceholder() {
            return super.getUrlPlaceholder();
        }

        public final String getErrorLabel() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
        }

        public final String getCtaLabel() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13911getGenericCtaRetryJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: SuitabilityReportState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState$Success;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "report", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;)V", "getReport", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Success implements SuitabilityReportState {
        public static final int $stable = 8;
        private final PortfolioRecommendationsExAnteSuitabilityReportEntity report;

        public static /* synthetic */ Success copy$default(Success success, PortfolioRecommendationsExAnteSuitabilityReportEntity portfolioRecommendationsExAnteSuitabilityReportEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioRecommendationsExAnteSuitabilityReportEntity = success.report;
            }
            return success.copy(portfolioRecommendationsExAnteSuitabilityReportEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioRecommendationsExAnteSuitabilityReportEntity getReport() {
            return this.report;
        }

        public final Success copy(PortfolioRecommendationsExAnteSuitabilityReportEntity report) {
            Intrinsics.checkNotNullParameter(report, "report");
            return new Success(report);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.report, ((Success) other).report);
        }

        public int hashCode() {
            return this.report.hashCode();
        }

        public String toString() {
            return "Success(report=" + this.report + ")";
        }

        public Success(PortfolioRecommendationsExAnteSuitabilityReportEntity report) {
            Intrinsics.checkNotNullParameter(report, "report");
            this.report = report;
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public void applyToUi(EntrySuitabilityReportConfirmationCardBinding entrySuitabilityReportConfirmationCardBinding, Function0<Unit> function0, Function1<? super PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> function1, Function1<? super Boolean, Unit> function12) {
            super.applyToUi(entrySuitabilityReportConfirmationCardBinding, function0, function1, function12);
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public String getCheckboxLabel() {
            return super.getCheckboxLabel();
        }

        public final PortfolioRecommendationsExAnteSuitabilityReportEntity getReport() {
            return this.report;
        }

        @Override // com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState
        public String getUrlPlaceholder() {
            return super.getUrlPlaceholder();
        }
    }

    default void applyToUi(EntrySuitabilityReportConfirmationCardBinding binding, final Function0<Unit> onRetry, final Function1<? super PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> onDownload, final Function1<? super Boolean, Unit> onCheckboxChange) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Intrinsics.checkNotNullParameter(onDownload, "onDownload");
        Intrinsics.checkNotNullParameter(onCheckboxChange, "onCheckboxChange");
        if (this instanceof Loading) {
            SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = binding.checkbox;
            selectionDetailedViewMarkdown.setMarkdown(getCheckboxLabel());
            SelectionBaseView.showCheckbox$default(selectionDetailedViewMarkdown, false, false, 2, null);
            Intrinsics.checkNotNull(selectionDetailedViewMarkdown);
            selectionDetailedViewMarkdown.setVisibility(4);
            NotificationView error = binding.error;
            Intrinsics.checkNotNullExpressionValue(error, "error");
            error.setVisibility(8);
            ShimmerLayout shimmerLayout = binding.skeleton;
            Intrinsics.checkNotNull(shimmerLayout);
            shimmerLayout.setVisibility(0);
            shimmerLayout.startShimmerAnimation();
            Intrinsics.checkNotNull(shimmerLayout);
            return;
        }
        if (this instanceof Error) {
            ShimmerLayout shimmerLayout2 = binding.skeleton;
            shimmerLayout2.stopShimmerAnimation();
            Intrinsics.checkNotNull(shimmerLayout2);
            shimmerLayout2.setVisibility(8);
            SelectionDetailedViewMarkdown checkbox = binding.checkbox;
            Intrinsics.checkNotNullExpressionValue(checkbox, "checkbox");
            checkbox.setVisibility(8);
            NotificationView notificationView = binding.error;
            NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
            Error error2 = (Error) this;
            notificationView.setText(error2.getErrorLabel());
            notificationView.setCTA(error2.getCtaLabel(), new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
            Intrinsics.checkNotNull(notificationView);
            notificationView.setVisibility(0);
            Intrinsics.checkNotNull(notificationView);
            return;
        }
        if (!(this instanceof Success)) {
            throw new NoWhenBranchMatchedException();
        }
        ShimmerLayout shimmerLayout3 = binding.skeleton;
        shimmerLayout3.stopShimmerAnimation();
        Intrinsics.checkNotNull(shimmerLayout3);
        shimmerLayout3.setVisibility(8);
        NotificationView error3 = binding.error;
        Intrinsics.checkNotNullExpressionValue(error3, "error");
        error3.setVisibility(8);
        final SelectionDetailedViewMarkdown selectionDetailedViewMarkdown2 = binding.checkbox;
        MarkdownView markdownView = selectionDetailedViewMarkdown2.getMarkdownView();
        MarkdownView.setText$default(markdownView, getCheckboxLabel(), null, new Function1() { // from class: com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean applyToUi$lambda$9$lambda$7$lambda$6;
                applyToUi$lambda$9$lambda$7$lambda$6 = SuitabilityReportState.applyToUi$lambda$9$lambda$7$lambda$6(SuitabilityReportState.this, onDownload, (String) obj);
                return Boolean.valueOf(applyToUi$lambda$9$lambda$7$lambda$6);
            }
        }, 2, null);
        markdownView.setVisibility(0);
        Intrinsics.checkNotNull(selectionDetailedViewMarkdown2);
        selectionDetailedViewMarkdown2.setVisibility(0);
        selectionDetailedViewMarkdown2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SuitabilityReportState.applyToUi$lambda$9$lambda$8(SelectionDetailedViewMarkdown.this, view);
            }
        });
        selectionDetailedViewMarkdown2.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState$applyToUi$6$3
            @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
            public void onCheckedChanged(boolean checked) {
                onCheckboxChange.invoke(Boolean.valueOf(checked));
            }
        });
        SelectionBaseView.showCheckbox$default(selectionDetailedViewMarkdown2, selectionDetailedViewMarkdown2.isChecked(), false, 2, null);
        Intrinsics.checkNotNull(selectionDetailedViewMarkdown2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean applyToUi$lambda$9$lambda$7$lambda$6(SuitabilityReportState suitabilityReportState, Function1 function1, String str) {
        if (!Intrinsics.areEqual(str, suitabilityReportState.getUrlPlaceholder())) {
            return true;
        }
        function1.invoke(((Success) suitabilityReportState).getReport());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static void applyToUi$lambda$9$lambda$8(SelectionDetailedViewMarkdown selectionDetailedViewMarkdown, View view) {
        SelectionBaseView.showCheckbox$default(selectionDetailedViewMarkdown, !selectionDetailedViewMarkdown.isChecked(), false, 2, null);
    }
}
