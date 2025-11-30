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
import com.moneyfarm.sections.portfolio.composables.StatusContentKt;
import com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioStatusViewHolder.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioStatusViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "setItem", "", "data", "Lcom/moneyfarm/sections/portfolio/models/PortfolioStatusViewHolderModel;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioStatusViewHolder extends AbsPortfolioViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ PortfolioStatusViewHolder(ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PortfolioStatusViewHolder(ViewGroup viewGroup) {
        super(new ComposeView(r1, null, 0, 6, null), viewGroup);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
    }

    /* compiled from: PortfolioStatusViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioStatusViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioStatusViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioStatusViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new PortfolioStatusViewHolder(parent, null);
        }
    }

    public final void setItem(final PortfolioStatusViewHolderModel data, final Function1<? super UiModelCta.Action, Unit> onAction) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        super.setItem(data);
        if (data.getState() == ViewHolderState.READY) {
            View content = getContent();
            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
            ((ComposeView) content).setContent(ComposableLambdaKt.composableLambdaInstance(-202068791, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioStatusViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$2$lambda$1;
                    item$lambda$2$lambda$1 = PortfolioStatusViewHolder.setItem$lambda$2$lambda$1(PortfolioStatusViewHolderModel.this, onAction, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$2$lambda$1;
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$2$lambda$1(final PortfolioStatusViewHolderModel portfolioStatusViewHolderModel, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C30@1158L566,30@1143L581:PortfolioStatusViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-202068791, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioStatusViewHolder.setItem.<anonymous>.<anonymous> (PortfolioStatusViewHolder.kt:30)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(557429829, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioStatusViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$2$lambda$1$lambda$0;
                    item$lambda$2$lambda$1$lambda$0 = PortfolioStatusViewHolder.setItem$lambda$2$lambda$1$lambda$0(PortfolioStatusViewHolderModel.this, function1, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit setItem$lambda$2$lambda$1$lambda$0(PortfolioStatusViewHolderModel portfolioStatusViewHolderModel, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C31@1184L518:PortfolioStatusViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(557429829, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioStatusViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioStatusViewHolder.kt:31)");
            }
            StatusContentKt.StatusContent(portfolioStatusViewHolderModel.getData(), portfolioStatusViewHolderModel.getShowInfoBottomSheet(), function1, PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
