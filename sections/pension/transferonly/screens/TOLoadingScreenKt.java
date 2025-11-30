package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.sections.pension.add.screens.BaseAddPensionComposablesKt;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOLoading;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TOLoadingScreen.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aL\u0010\u0000\u001a\u00020\u00012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"TOLoadingScreen", "", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOLoading$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOLoading$UserIntent;", "navigateTo", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "route", "(Lcom/moneyfarm/MviViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TOLoadingScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOLoadingScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOLoadingScreen$lambda$1(MviViewModel mviViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        TOLoadingScreen(mviViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOLoadingScreen_Preview$lambda$2(int i, Composer composer, int i2) {
        TOLoadingScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if ((r23 & 1) != 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TOLoadingScreen(MviViewModel<TOLoading.State, TransferOnlyRoute, TOLoading.UserIntent> mviViewModel, final Function1<? super TransferOnlyRoute, Unit> navigateTo, Composer composer, final int i, final int i2) {
        final MviViewModel<TOLoading.State, TransferOnlyRoute, TOLoading.UserIntent> mviViewModel2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        Composer startRestartGroup = composer.startRestartGroup(1081483450);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOLoadingScreen)N(viewModel,navigateTo)15@790L100,15@748L142,21@896L15:TOLoadingScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mviViewModel2 = mviViewModel;
                if (startRestartGroup.changedInstance(mviViewModel2)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                mviViewModel2 = mviViewModel;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            mviViewModel2 = mviViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateTo) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "14@657L35");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    startRestartGroup.startReplaceableGroup(-1614864554);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TOLoadingViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    mviViewModel2 = (MviViewModel) resolveViewModel;
                    i3 &= -15;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1081483450, i3, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOLoadingScreen (TOLoadingScreen.kt:14)");
                }
                Flow<TransferOnlyRoute> navigationEvent = mviViewModel2.getNavigationEvent();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -76482114, "CC(remember):TOLoadingScreen.kt#9igjgp");
                boolean changedInstance = ((i3 & b.p) == 32) | startRestartGroup.changedInstance(mviViewModel2);
                TOLoadingScreenKt$TOLoadingScreen$1$1 rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new TOLoadingScreenKt$TOLoadingScreen$1$1(mviViewModel2, navigateTo, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(navigationEvent, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
                BaseAddPensionComposablesKt.LoadingScreen(null, startRestartGroup, 0, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOLoadingScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOLoadingScreen$lambda$1;
                    TOLoadingScreen$lambda$1 = TOLoadingScreenKt.TOLoadingScreen$lambda$1(MviViewModel.this, navigateTo, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TOLoadingScreen$lambda$1;
                }
            });
        }
    }

    public static final void TOLoadingScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1971149516);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOLoadingScreen_Preview)28@1022L189:TOLoadingScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1971149516, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOLoadingScreen_Preview (TOLoadingScreen.kt:27)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOLoadingScreenKt.INSTANCE.m20152getLambda$198482217$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOLoadingScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOLoadingScreen_Preview$lambda$2;
                    TOLoadingScreen_Preview$lambda$2 = TOLoadingScreenKt.TOLoadingScreen_Preview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOLoadingScreen_Preview$lambda$2;
                }
            });
        }
    }
}
