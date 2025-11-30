package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.EntryInvestmentsPortfolioBinding;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelNotification;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.AbsViewHolderSkeleton;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderPortfolio.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\u0011JP\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00112\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolio;", "Lcom/moneyfarm/ui/common/AbsViewHolderSkeleton;", "parent", "Landroid/view/ViewGroup;", "bindings", "Lcom/moneyfarm/databinding/EntryInvestmentsPortfolioBinding;", "skeletonLayoutRes", "", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/EntryInvestmentsPortfolioBinding;I)V", "setItem", "", "portfolioRow", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioRow;", "blurEnabled", "", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "addNotification", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "label", "", "cta", "ctaListener", "Landroid/view/View;", "cardListener", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderPortfolio extends AbsViewHolderSkeleton {
    private final EntryInvestmentsPortfolioBinding bindings;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ViewHolderPortfolio.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewHolderState.values().length];
            try {
                iArr[ViewHolderState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewHolderState.NOT_READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewHolderState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewHolderState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$16(View view) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderPortfolio(ViewGroup parent, EntryInvestmentsPortfolioBinding bindings, int i) {
        super(parent, r0, Integer.valueOf(i));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        CardView root = bindings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.bindings = bindings;
    }

    /* compiled from: ViewHolderPortfolio.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolio$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolio;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderPortfolio get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestmentsPortfolioBinding inflate = EntryInvestmentsPortfolioBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderPortfolio(parent, inflate, R.layout.entry_investments_portfolio_skeleton);
        }
    }

    public final void setItem(final PortfolioRow portfolioRow, boolean blurEnabled, final Function1<? super UiModelCta.Action, Unit> onAction) {
        boolean z;
        String formatAmount$default;
        Intrinsics.checkNotNullParameter(portfolioRow, "portfolioRow");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        AccountProductEntity product = portfolioRow.getProduct();
        final PortfolioDefinition portfolio = portfolioRow.getPortfolio();
        int i = WhenMappings.$EnumSwitchMapping$0[portfolioRow.getViewHolderState().ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                showSkeleton();
                return;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            hideSkeleton();
            View errorOverlay = this.bindings.errorOverlay;
            Intrinsics.checkNotNullExpressionValue(errorOverlay, "errorOverlay");
            errorOverlay.setVisibility(0);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolio$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderPortfolio.setItem$lambda$16(view);
                }
            });
            return;
        }
        hideSkeleton();
        LinearLayout linearLayout = this.bindings.notifications;
        linearLayout.removeAllViews();
        for (UiModelNotification uiModelNotification : CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(portfolioRow.getAddFundsNotification()), (Iterable) portfolioRow.getNotifications())) {
            Intrinsics.checkNotNull(linearLayout);
            DashboardViewHolderExtensionsKt.addNotification(linearLayout, uiModelNotification.getType(), uiModelNotification.getLabel(), uiModelNotification.getCtaLabel(), uiModelNotification.getCtaListener(), uiModelNotification.getCardListener());
        }
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(linearLayout.getChildCount() > 0 ? 0 : 8);
        TextView info = this.bindings.info;
        Intrinsics.checkNotNullExpressionValue(info, "info");
        DSExtensionsKt.setTextAndHideIfEmpty(info, portfolioRow.getPortfolioInfo());
        this.bindings.name.setText(portfolioRow.getPortfolioName());
        LinearLayout linearLayout2 = this.bindings.icons;
        linearLayout2.removeAllViews();
        Iterator<T> it = portfolioRow.getIcons().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            IconInterface iconInterface = (IconInterface) pair.component1();
            int intValue = ((Number) pair.component2()).intValue();
            ImageView imageView = new ImageView(linearLayout2.getContext());
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(IconInterface.drawable$default(iconInterface, context, Unicons.Common.InfoCircle.getSize(), 0, intValue, 4, null));
            linearLayout2.addView(imageView);
        }
        ButtonSimple buttonSimple = this.bindings.cta;
        Intrinsics.checkNotNull(buttonSimple);
        ButtonSimple buttonSimple2 = buttonSimple;
        final UiModelCta cta = portfolioRow.getCta();
        if (cta != null) {
            buttonSimple.setStyle(cta.getStyle());
            ButtonSimple.setText$default(buttonSimple, cta.getLabel(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolio$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderPortfolio.setItem$lambda$7$lambda$6$lambda$5(Function1.this, cta, view);
                }
            });
            z = true;
        } else {
            z = false;
        }
        buttonSimple2.setVisibility(z ? 0 : 8);
        this.bindings.marketValue.setBlurSupport(true);
        if (product.getInvestmentType() == PortfolioTypeEntity.LIFE_INSURANCE) {
            Double valueOf = Double.valueOf(portfolio.getMarketValue().doubleValue());
            Double d = valueOf.doubleValue() > 0.0d ? valueOf : null;
            if (d != null && (formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d.doubleValue(), false, false, (String) null, false, 30, (Object) null)) != null) {
                this.bindings.marketValue.setText(formatAmount$default, Boolean.valueOf(blurEnabled));
            }
            TextView sinceDate = this.bindings.sinceDate;
            Intrinsics.checkNotNullExpressionValue(sinceDate, "sinceDate");
            sinceDate.setVisibility(8);
            TextView performance = this.bindings.performance;
            Intrinsics.checkNotNullExpressionValue(performance, "performance");
            performance.setVisibility(8);
            TextView ytdLabel = this.bindings.ytdLabel;
            Intrinsics.checkNotNullExpressionValue(ytdLabel, "ytdLabel");
            ytdLabel.setVisibility(8);
            TextView performanceYTD = this.bindings.performanceYTD;
            Intrinsics.checkNotNullExpressionValue(performanceYTD, "performanceYTD");
            performanceYTD.setVisibility(8);
        } else {
            this.bindings.marketValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, portfolio.getMarketValue().doubleValue(), false, false, (String) null, false, 30, (Object) null), Boolean.valueOf(blurEnabled));
            Number performanceSinceInception = portfolioRow.getPerformanceSinceInception();
            if (performanceSinceInception != null) {
                TextView sinceDate2 = this.bindings.sinceDate;
                Intrinsics.checkNotNullExpressionValue(sinceDate2, "sinceDate");
                DSExtensionsKt.setTextAndHideIfEmpty(sinceDate2, portfolioRow.getFirstInvestmentOn());
                TextView performance2 = this.bindings.performance;
                Intrinsics.checkNotNullExpressionValue(performance2, "performance");
                performance2.setVisibility(0);
                ViewUtils.Companion companion = ViewUtils.INSTANCE;
                Double valueOf2 = Double.valueOf(performanceSinceInception.doubleValue());
                TextView performance3 = this.bindings.performance;
                Intrinsics.checkNotNullExpressionValue(performance3, "performance");
                companion.setPerformance(valueOf2, performance3, true);
            } else {
                TextView sinceDate3 = this.bindings.sinceDate;
                Intrinsics.checkNotNullExpressionValue(sinceDate3, "sinceDate");
                sinceDate3.setVisibility(8);
                TextView performance4 = this.bindings.performance;
                Intrinsics.checkNotNullExpressionValue(performance4, "performance");
                performance4.setVisibility(8);
            }
            Number performanceYTD2 = portfolioRow.getPerformanceYTD();
            if (performanceYTD2 != null) {
                TextView ytdLabel2 = this.bindings.ytdLabel;
                Intrinsics.checkNotNullExpressionValue(ytdLabel2, "ytdLabel");
                DSExtensionsKt.setTextAndHideIfEmpty(ytdLabel2, portfolioRow.getPerformanceYTDLabel());
                TextView performanceYTD3 = this.bindings.performanceYTD;
                Intrinsics.checkNotNullExpressionValue(performanceYTD3, "performanceYTD");
                performanceYTD3.setVisibility(0);
                ViewUtils.Companion companion2 = ViewUtils.INSTANCE;
                Double valueOf3 = Double.valueOf(performanceYTD2.doubleValue());
                TextView performanceYTD4 = this.bindings.performanceYTD;
                Intrinsics.checkNotNullExpressionValue(performanceYTD4, "performanceYTD");
                companion2.setPerformance(valueOf3, performanceYTD4, true);
            } else {
                String isaCashInterestRate = portfolioRow.getIsaCashInterestRate();
                if (isaCashInterestRate != null) {
                    TextView sinceDate4 = this.bindings.sinceDate;
                    Intrinsics.checkNotNullExpressionValue(sinceDate4, "sinceDate");
                    DSExtensionsKt.setTextAndHideIfEmpty(sinceDate4, portfolioRow.getFirstInvestmentOn());
                    TextView ytdLabel3 = this.bindings.ytdLabel;
                    Intrinsics.checkNotNullExpressionValue(ytdLabel3, "ytdLabel");
                    DSExtensionsKt.setTextAndHideIfEmpty(ytdLabel3, portfolioRow.getIsaCashInterestRateLabel());
                    TextView performanceYTD5 = this.bindings.performanceYTD;
                    Intrinsics.checkNotNullExpressionValue(performanceYTD5, "performanceYTD");
                    DSExtensionsKt.setTextAndHideIfEmpty(performanceYTD5, isaCashInterestRate);
                    ViewUtils.Companion companion3 = ViewUtils.INSTANCE;
                    TextView performanceYTD6 = this.bindings.performanceYTD;
                    Intrinsics.checkNotNullExpressionValue(performanceYTD6, "performanceYTD");
                    companion3.setTextColor(performanceYTD6, true);
                } else {
                    TextView ytdLabel4 = this.bindings.ytdLabel;
                    Intrinsics.checkNotNullExpressionValue(ytdLabel4, "ytdLabel");
                    ytdLabel4.setVisibility(8);
                    TextView performanceYTD7 = this.bindings.performanceYTD;
                    Intrinsics.checkNotNullExpressionValue(performanceYTD7, "performanceYTD");
                    performanceYTD7.setVisibility(8);
                }
            }
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolio$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderPortfolio.setItem$lambda$15(PortfolioRow.this, portfolio, view);
            }
        });
        View errorOverlay2 = this.bindings.errorOverlay;
        Intrinsics.checkNotNullExpressionValue(errorOverlay2, "errorOverlay");
        errorOverlay2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$7$lambda$6$lambda$5(Function1 function1, UiModelCta uiModelCta, View view) {
        function1.invoke(uiModelCta.getAction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$15(PortfolioRow portfolioRow, PortfolioDefinition portfolioDefinition, View view) {
        portfolioRow.getOnNavigateToPortfolioDetail().invoke(portfolioDefinition, portfolioRow.getPaymentStatus());
    }

    public static /* synthetic */ void addNotification$default(ViewHolderPortfolio viewHolderPortfolio, NotificationType notificationType, String str, String str2, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 16) != 0) {
            function12 = null;
        }
        viewHolderPortfolio.addNotification(notificationType, str, str2, function1, function12);
    }

    public final void addNotification(NotificationType type, String label, String cta, final Function1<? super View, Unit> ctaListener, final Function1<? super View, Unit> cardListener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        LinearLayout notifications = this.bindings.notifications;
        Intrinsics.checkNotNullExpressionValue(notifications, "notifications");
        DashboardViewHolderExtensionsKt.addNotification(notifications, type, label, cta, ctaListener != null ? new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolio$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        } : null, cardListener != null ? new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolio$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        } : null);
    }
}
