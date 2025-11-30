package com.moneyfarm.core.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankAccountValidationOption.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/model/BankAccountValidationOption;", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "showChevronRight", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface BankAccountValidationOption extends FormCellSelectionDetailed {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    default boolean showChevronRight() {
        return true;
    }

    /* compiled from: BankAccountValidationOption.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean checked(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.getAccepted();
        }

        @Deprecated
        public static boolean enabled(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.get$enabled();
        }

        @Deprecated
        public static CharSequence getBadge(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.getBadge();
        }

        @Deprecated
        public static CharSequence getFooter(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.getFooter();
        }

        @Deprecated
        public static CharSequence getHeader(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.get$header();
        }

        @Deprecated
        public static int getIcon(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.get$icon();
        }

        @Deprecated
        public static SelectionBaseView.Style getSelectionViewStyle(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.getSelectionViewStyle();
        }

        @Deprecated
        public static CharSequence getText(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.get$text();
        }

        @Deprecated
        public static CellSelectionType getType(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.mo20870getType();
        }

        @Deprecated
        public static Function0<Unit> onClick(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.onClick();
        }

        @Deprecated
        public static CharSequence[] searchIn(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.searchIn();
        }

        @Deprecated
        public static boolean showCheckbox(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.showCheckbox();
        }

        @Deprecated
        public static boolean showChevronDown(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.showChevronDown();
        }

        @Deprecated
        public static boolean showRadioButton(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.showRadioButton();
        }

        @Deprecated
        public static IconInterface stateIcon(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.stateIcon();
        }

        @Deprecated
        public static boolean showChevronRight(BankAccountValidationOption bankAccountValidationOption) {
            return BankAccountValidationOption.super.showChevronRight();
        }
    }

    /* compiled from: BankAccountValidationOption.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/core/model/BankAccountValidationOption$Companion;", "", "<init>", "()V", "getBottomSheetUI", "Lcom/moneyfarm/MfViewModel$SelectionDetailedBottomSheetUI;", "appRouterNavigationLiveEvent", "Lcom/hadilq/liveevent/LiveEvent;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "activityEventLiveEvent", "Lcom/moneyfarm/MfViewModel$ActivityEvent;", "bankAccountId", "", FirebaseAnalytics.Param.DESTINATION, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final MfViewModel.SelectionDetailedBottomSheetUI getBottomSheetUI(LiveEvent<AppRoute.RouteTo> appRouterNavigationLiveEvent, LiveEvent<MfViewModel.ActivityEvent> activityEventLiveEvent, String bankAccountId, String destination) {
            Intrinsics.checkNotNullParameter(appRouterNavigationLiveEvent, "appRouterNavigationLiveEvent");
            Intrinsics.checkNotNullParameter(activityEventLiveEvent, "activityEventLiveEvent");
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13326getDashboardBankAccountVerifyTitleJxLJQgU(), new MfSParam[0]);
            List createListBuilder = CollectionsKt.createListBuilder();
            boolean isEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.BankAccountStatementUpload());
            createListBuilder.add(new BankAccountValidationOption$Companion$getBottomSheetUI$1$1(isEnabled, activityEventLiveEvent, appRouterNavigationLiveEvent, bankAccountId, destination));
            if (isEnabled) {
                createListBuilder.add(new BankAccountValidationOption$Companion$getBottomSheetUI$1$2(activityEventLiveEvent, appRouterNavigationLiveEvent, bankAccountId));
            }
            return new MfViewModel.SelectionDetailedBottomSheetUI(m12700smithersCeaDx_A, CollectionsKt.build(createListBuilder));
        }
    }
}
