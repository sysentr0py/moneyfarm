package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoreInfoNeededScreen.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"MoreInfoNeededScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MoreInfoNeededScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreInfoNeededScreen$lambda$3(AddPensionViewModel addPensionViewModel, int i, Composer composer, int i2) {
        MoreInfoNeededScreen(addPensionViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MoreInfoNeededScreen(final AddPensionViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(996588078);
        ComposerKt.sourceInformation(startRestartGroup, "C(MoreInfoNeededScreen)N(viewModel)16@694L7,22@991L435,18@707L725:MoreInfoNeededScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(996588078, i2, -1, "com.moneyfarm.sections.pension.add.screens.MoreInfoNeededScreen (MoreInfoNeededScreen.kt:15)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14602x686d0d28(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14601xaca0552b(), new MfSParam[0]), ComposableSingletons$MoreInfoNeededScreenKt.INSTANCE.getLambda$1455544999$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(752949160, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.MoreInfoNeededScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MoreInfoNeededScreen$lambda$2;
                    MoreInfoNeededScreen$lambda$2 = MoreInfoNeededScreenKt.MoreInfoNeededScreen$lambda$2(SmithersContext.this, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return MoreInfoNeededScreen$lambda$2;
                }
            }, startRestartGroup, 54), startRestartGroup, 3456);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.MoreInfoNeededScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MoreInfoNeededScreen$lambda$3;
                    MoreInfoNeededScreen$lambda$3 = MoreInfoNeededScreenKt.MoreInfoNeededScreen$lambda$3(AddPensionViewModel.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MoreInfoNeededScreen$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreInfoNeededScreen$lambda$2(SmithersContext smithersContext, final AddPensionViewModel addPensionViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C30@1332L84,23@1005L411:MoreInfoNeededScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(752949160, i, -1, "com.moneyfarm.sections.pension.add.screens.MoreInfoNeededScreen.<anonymous> (MoreInfoNeededScreen.kt:23)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14600x27f9bb17(), new MfSParam[0]);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2029648028, "CC(remember):MoreInfoNeededScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.MoreInfoNeededScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit MoreInfoNeededScreen$lambda$2$lambda$1$lambda$0;
                        MoreInfoNeededScreen$lambda$2$lambda$1$lambda$0 = MoreInfoNeededScreenKt.MoreInfoNeededScreen$lambda$2$lambda$1$lambda$0(AddPensionViewModel.this);
                        return MoreInfoNeededScreen$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1221padding3ABfNKs, primary, null, null, null, false, false, (Function0) rememberedValue, composer, ButtonSimpleStyle.Primary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreInfoNeededScreen$lambda$2$lambda$1$lambda$0(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.BackToDashboard.INSTANCE);
        return Unit.INSTANCE;
    }
}
