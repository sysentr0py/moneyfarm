package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioThemesAddViewHolderModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioThemesAddViewHolder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioThemesAddViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "setItem", "", "data", "Lcom/moneyfarm/sections/portfolio/models/PortfolioThemesAddViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioThemesAddViewHolder extends AbsPortfolioViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ PortfolioThemesAddViewHolder(ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PortfolioThemesAddViewHolder(ViewGroup viewGroup) {
        super(new ComposeView(r1, null, 0, 6, null), viewGroup);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
    }

    /* compiled from: PortfolioThemesAddViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioThemesAddViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioThemesAddViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioThemesAddViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new PortfolioThemesAddViewHolder(parent, null);
        }
    }

    public final void setItem(final PortfolioThemesAddViewHolderModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setItem((AbsPortfolioViewHolderModel) data);
        View content = getContent();
        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) content).setContent(ComposableLambdaKt.composableLambdaInstance(2019200222, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioThemesAddViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit item$lambda$3$lambda$2;
                item$lambda$3$lambda$2 = PortfolioThemesAddViewHolder.setItem$lambda$3$lambda$2(PortfolioThemesAddViewHolderModel.this, (Composer) obj, ((Integer) obj2).intValue());
                return item$lambda$3$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$3$lambda$2(final PortfolioThemesAddViewHolderModel portfolioThemesAddViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C29@1059L738,29@1044L753:PortfolioThemesAddViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2019200222, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioThemesAddViewHolder.setItem.<anonymous>.<anonymous> (PortfolioThemesAddViewHolder.kt:29)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1215257314, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioThemesAddViewHolder$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$3$lambda$2$lambda$1;
                    item$lambda$3$lambda$2$lambda$1 = PortfolioThemesAddViewHolder.setItem$lambda$3$lambda$2$lambda$1(PortfolioThemesAddViewHolderModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$3$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$3$lambda$2$lambda$1(final PortfolioThemesAddViewHolderModel portfolioThemesAddViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1546L211,30@1081L698:PortfolioThemesAddViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1215257314, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioThemesAddViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioThemesAddViewHolder.kt:30)");
            }
            InfoSmallCardKt.InfoSmallCard(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null), portfolioThemesAddViewHolderModel.getTitle(), portfolioThemesAddViewHolderModel.getContent(), Integer.valueOf(portfolioThemesAddViewHolderModel.getIllustration()), null, CardStyle.Tertiary.INSTANCE, ComposableLambdaKt.rememberComposableLambda(-747692278, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioThemesAddViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit item$lambda$3$lambda$2$lambda$1$lambda$0;
                    item$lambda$3$lambda$2$lambda$1$lambda$0 = PortfolioThemesAddViewHolder.setItem$lambda$3$lambda$2$lambda$1$lambda$0(PortfolioThemesAddViewHolderModel.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return item$lambda$3$lambda$2$lambda$1$lambda$0;
                }
            }, composer, 54), composer, (CardStyle.Tertiary.$stable << 15) | 1572864, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$3$lambda$2$lambda$1$lambda$0(PortfolioThemesAddViewHolderModel portfolioThemesAddViewHolderModel, ColumnScope InfoSmallCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
        ComposerKt.sourceInformation(composer, "C40@1576L155:PortfolioThemesAddViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-747692278, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioThemesAddViewHolder.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioThemesAddViewHolder.kt:40)");
            }
            LinkSimpleKt.m12065LinkSimple64BRcE(portfolioThemesAddViewHolderModel.getCtaLabel(), null, 0, null, null, null, null, false, portfolioThemesAddViewHolderModel.getCtaCallback(), composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
