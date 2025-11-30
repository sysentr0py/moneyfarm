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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioEsgScoreViewHolderModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioEsgScoreViewHolder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioEsgScoreViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "setItem", "", "data", "Lcom/moneyfarm/sections/portfolio/models/PortfolioEsgScoreViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioEsgScoreViewHolder extends AbsPortfolioViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ PortfolioEsgScoreViewHolder(ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PortfolioEsgScoreViewHolder(ViewGroup viewGroup) {
        super(new ComposeView(r1, null, 0, 6, null), viewGroup);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
    }

    /* compiled from: PortfolioEsgScoreViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioEsgScoreViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioEsgScoreViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioEsgScoreViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new PortfolioEsgScoreViewHolder(parent, null);
        }
    }

    public final void setItem(final PortfolioEsgScoreViewHolderModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setItem((AbsPortfolioViewHolderModel) data);
        View content = getContent();
        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) content).setContent(ComposableLambdaKt.composableLambdaInstance(-699140062, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioEsgScoreViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit item$lambda$2$lambda$1;
                item$lambda$2$lambda$1 = PortfolioEsgScoreViewHolder.setItem$lambda$2$lambda$1(PortfolioEsgScoreViewHolderModel.this, (Composer) obj, ((Integer) obj2).intValue());
                return item$lambda$2$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$2$lambda$1(final PortfolioEsgScoreViewHolderModel portfolioEsgScoreViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C27@973L449,27@958L464:PortfolioEsgScoreViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-699140062, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioEsgScoreViewHolder.setItem.<anonymous>.<anonymous> (PortfolioEsgScoreViewHolder.kt:27)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(961382558, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioEsgScoreViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$2$lambda$1$lambda$0;
                    item$lambda$2$lambda$1$lambda$0 = PortfolioEsgScoreViewHolder.setItem$lambda$2$lambda$1$lambda$0(PortfolioEsgScoreViewHolderModel.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit setItem$lambda$2$lambda$1$lambda$0(PortfolioEsgScoreViewHolderModel portfolioEsgScoreViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C28@995L409:PortfolioEsgScoreViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(961382558, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioEsgScoreViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioEsgScoreViewHolder.kt:28)");
            }
            EsgScoreContentKt.EsgScoreContent(portfolioEsgScoreViewHolderModel.getData(), portfolioEsgScoreViewHolderModel.getShowInfoBottomSheet(), PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
