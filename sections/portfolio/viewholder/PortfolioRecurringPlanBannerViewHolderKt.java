package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.BannerKt;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel;
import com.moneyfarm.ui.models.ImageModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecurringPlanBannerViewHolder.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"PortfolioRecurringPlanBanner", "", "data", "Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PortfolioRecurringPlanBannerPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioRecurringPlanBannerViewHolderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioRecurringPlanBanner$lambda$1(PortfolioRecurringPlanBannerViewHolderModel.Content content, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PortfolioRecurringPlanBanner(content, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioRecurringPlanBannerPreview$lambda$9(int i, Composer composer, int i2) {
        PortfolioRecurringPlanBannerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PortfolioRecurringPlanBanner(final PortfolioRecurringPlanBannerViewHolderModel.Content data, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-1206835451);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioRecurringPlanBanner)N(data,modifier)55@2277L7,61@2458L161,56@2289L363:PortfolioRecurringPlanBannerViewHolder.kt#fk5z8u");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1206835451, i3, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBanner (PortfolioRecurringPlanBannerViewHolder.kt:54)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            String title = data.getTitle();
            String description = data.getDescription();
            Function0<Unit> onDismiss = data.getOnDismiss();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -127686874, "CC(remember):PortfolioRecurringPlanBannerViewHolder.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m16866getRecurringPlanEmptyBannerImagePathJxLJQgU());
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BannerKt.Banner(modifier2, title, description, null, (String) rememberedValue, onDismiss, data.getButton(), startRestartGroup, ((i3 >> 3) & 14) | 24576, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolderKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioRecurringPlanBanner$lambda$1;
                    PortfolioRecurringPlanBanner$lambda$1 = PortfolioRecurringPlanBannerViewHolderKt.PortfolioRecurringPlanBanner$lambda$1(PortfolioRecurringPlanBannerViewHolderModel.Content.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioRecurringPlanBanner$lambda$1;
                }
            });
        }
    }

    public static final void PortfolioRecurringPlanBannerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-248190237);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioRecurringPlanBannerPreview)81@3139L2,83@3173L2,86@3202L145,86@3187L160:PortfolioRecurringPlanBannerViewHolder.kt#fk5z8u");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-248190237, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerPreview (PortfolioRecurringPlanBannerViewHolder.kt:73)");
            }
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ButtonSimpleSize.Small small = ButtonSimpleSize.Small.INSTANCE;
            ButtonSimpleStyle.Primary primary2 = primary;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2007366277, "CC(remember):PortfolioRecurringPlanBannerViewHolder.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolderKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleModel buttonSimpleModel = new ButtonSimpleModel("Setup Regular plan", false, false, null, small, primary2, (Function0) rememberedValue, 14, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2007367365, "CC(remember):PortfolioRecurringPlanBannerViewHolder.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolderKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final PortfolioRecurringPlanBannerViewHolderModel.Content content = new PortfolioRecurringPlanBannerViewHolderModel.Content("Regular investment plan", "Automatically purchase your favourite stocks, ETFs and more, each month.", buttonSimpleModel, (Function0) rememberedValue2);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1761275487, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolderKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioRecurringPlanBannerPreview$lambda$8;
                    PortfolioRecurringPlanBannerPreview$lambda$8 = PortfolioRecurringPlanBannerViewHolderKt.PortfolioRecurringPlanBannerPreview$lambda$8(PortfolioRecurringPlanBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioRecurringPlanBannerPreview$lambda$8;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolderKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioRecurringPlanBannerPreview$lambda$9;
                    PortfolioRecurringPlanBannerPreview$lambda$9 = PortfolioRecurringPlanBannerViewHolderKt.PortfolioRecurringPlanBannerPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioRecurringPlanBannerPreview$lambda$9;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioRecurringPlanBannerPreview$lambda$8(final PortfolioRecurringPlanBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@3228L113,87@3212L129:PortfolioRecurringPlanBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1761275487, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerPreview.<anonymous> (PortfolioRecurringPlanBannerViewHolder.kt:87)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-174703297, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolderKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7;
                    PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7 = PortfolioRecurringPlanBannerViewHolderKt.PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7(PortfolioRecurringPlanBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7(final PortfolioRecurringPlanBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@3264L67,88@3242L89:PortfolioRecurringPlanBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-174703297, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerPreview.<anonymous>.<anonymous> (PortfolioRecurringPlanBannerViewHolder.kt:88)");
            }
            CoilAsyncImagePreviewKt.CoilAsyncImagePreview(0, false, ComposableLambdaKt.rememberComposableLambda(27481804, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7$lambda$6;
                    PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7$lambda$6 = PortfolioRecurringPlanBannerViewHolderKt.PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7$lambda$6(PortfolioRecurringPlanBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioRecurringPlanBannerPreview$lambda$8$lambda$7$lambda$6(PortfolioRecurringPlanBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@3282L35:PortfolioRecurringPlanBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(27481804, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerPreview.<anonymous>.<anonymous>.<anonymous> (PortfolioRecurringPlanBannerViewHolder.kt:89)");
            }
            PortfolioRecurringPlanBanner(content, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
