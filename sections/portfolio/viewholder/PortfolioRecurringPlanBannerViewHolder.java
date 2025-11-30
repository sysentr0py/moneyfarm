package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecurringPlanBannerViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioRecurringPlanBannerViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "setItem", "", "data", "Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioRecurringPlanBannerViewHolder extends AbsPortfolioViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ PortfolioRecurringPlanBannerViewHolder(Context context, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, viewGroup);
    }

    private PortfolioRecurringPlanBannerViewHolder(Context context, ViewGroup viewGroup) {
        super(new ComposeView(context, null, 0, 6, null), viewGroup);
    }

    /* compiled from: PortfolioRecurringPlanBannerViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioRecurringPlanBannerViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioRecurringPlanBannerViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioRecurringPlanBannerViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new PortfolioRecurringPlanBannerViewHolder(context, parent, null);
        }
    }

    public final void setItem(PortfolioRecurringPlanBannerViewHolderModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setItem((AbsPortfolioViewHolderModel) data);
        final PortfolioRecurringPlanBannerViewHolderModel.Content content = data.getContent();
        View content2 = getContent();
        Intrinsics.checkNotNull(content2, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) content2).setContent(ComposableLambdaKt.composableLambdaInstance(-1176381725, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit item$lambda$2$lambda$1;
                item$lambda$2$lambda$1 = PortfolioRecurringPlanBannerViewHolder.setItem$lambda$2$lambda$1(PortfolioRecurringPlanBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                return item$lambda$2$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$2$lambda$1(final PortfolioRecurringPlanBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1628L438,39@1613L453:PortfolioRecurringPlanBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1176381725, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolder.setItem.<anonymous>.<anonymous> (PortfolioRecurringPlanBannerViewHolder.kt:39)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-742570521, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$2$lambda$1$lambda$0;
                    item$lambda$2$lambda$1$lambda$0 = PortfolioRecurringPlanBannerViewHolder.setItem$lambda$2$lambda$1$lambda$0(PortfolioRecurringPlanBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$2$lambda$1$lambda$0;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$2$lambda$1$lambda$0(PortfolioRecurringPlanBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1650L398:PortfolioRecurringPlanBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-742570521, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioRecurringPlanBannerViewHolder.kt:40)");
            }
            PortfolioRecurringPlanBannerViewHolderKt.PortfolioRecurringPlanBanner(content, PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dp.m8848constructorimpl(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() + Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), 0.0f, 0.0f, 13, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
