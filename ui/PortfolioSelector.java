package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentPortfolioSelectorBinding;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.UIPortfolio;
import com.moneyfarm.ui.ButtonSimple;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioSelector.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/PortfolioSelector;", "Lcom/moneyfarm/ui/CardSelector;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPortfolioSelectorBinding;", "setupComponent", "", "portfolio", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioSelector extends CardSelector {
    public static final int $stable = 8;
    private final UiComponentPortfolioSelectorBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortfolioSelector(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortfolioSelector(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioSelector(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, null);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPortfolioSelectorBinding inflate = UiComponentPortfolioSelectorBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        CardView root = inflate.root;
        Intrinsics.checkNotNullExpressionValue(root, "root");
        CardView cardView = root;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
            cardView.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public /* synthetic */ PortfolioSelector(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setupComponent(UIPortfolio portfolio) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        UiComponentPortfolioSelectorBinding uiComponentPortfolioSelectorBinding = this.binding;
        uiComponentPortfolioSelectorBinding.portfolioInfo.setText(portfolio.getInfo());
        uiComponentPortfolioSelectorBinding.portfolioName.setText(portfolio.getName());
        uiComponentPortfolioSelectorBinding.performanceLayout.setupComponent(!portfolio.isEligibleForThemes(), portfolio.getPerformances().getPerformancesBefore(), portfolio.getPerformances().getThemesPercentage(), portfolio.getPerformances().getPerformancesAfter());
        ButtonSimple buttonSimple = uiComponentPortfolioSelectorBinding.cta;
        ButtonSimple.setText$default(buttonSimple, portfolio.getCtaLabel(), false, 2, null);
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        buttonSimple.setOnClickListener(portfolio.getCtaAction());
    }
}
