package com.moneyfarm.sections.activities.trade;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionsInfoViewHolder.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/CorporateActionsInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionsInfoViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionsInfoViewHolder(final Context context) {
        super(new ComposeView(context, null, 0, 6, null));
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(510601448, true, new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoViewHolder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit _init_$lambda$5;
                _init_$lambda$5 = CorporateActionsInfoViewHolder._init_$lambda$5(context, (Composer) obj, ((Integer) obj2).intValue());
                return _init_$lambda$5;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(final Context context, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C23@860L740,23@845L755:CorporateActionsInfoViewHolder.kt#8g17nm");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(510601448, i, -1, "com.moneyfarm.sections.activities.trade.CorporateActionsInfoViewHolder.<anonymous> (CorporateActionsInfoViewHolder.kt:23)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1565981164, true, new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoViewHolder$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CorporateActionsInfoViewHolder.lambda$5$lambda$4(context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$5$lambda$4(final Context context, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C24@894L692,24@878L708:CorporateActionsInfoViewHolder.kt#8g17nm");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1565981164, i, -1, "com.moneyfarm.sections.activities.trade.CorporateActionsInfoViewHolder.<anonymous>.<anonymous> (CorporateActionsInfoViewHolder.kt:24)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-851382516, true, new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CorporateActionsInfoViewHolder.lambda$5$lambda$4$lambda$3(context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$5$lambda$4$lambda$3(final Context context, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C26@974L7,33@1355L213,25@916L652:CorporateActionsInfoViewHolder.kt#8g17nm");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-851382516, i, -1, "com.moneyfarm.sections.activities.trade.CorporateActionsInfoViewHolder.<anonymous>.<anonymous>.<anonymous> (CorporateActionsInfoViewHolder.kt:25)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12905getActivityDetailCorporateActionsCtaJxLJQgU(), new MfSParam[0]);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null);
            LinkSimpleStyle.Small small = LinkSimpleStyle.Small.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2134796671, "CC(remember):CorporateActionsInfoViewHolder.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoViewHolder$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CorporateActionsInfoViewHolder.lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(context);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default, 0, null, null, small, null, false, (Function0) rememberedValue, composer, LinkSimpleStyle.Small.$stable << 15, 220);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Context context) {
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity != null) {
            new CorporateActionsInfoSheetFragment().show(parentFragmentActivity.getSupportFragmentManager(), (String) null);
        }
        return Unit.INSTANCE;
    }
}
