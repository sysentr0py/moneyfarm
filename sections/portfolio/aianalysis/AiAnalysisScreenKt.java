package com.moneyfarm.sections.portfolio.aianalysis;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.aianalysis.AiAnalysis;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.sections.quickactions.QuickActionsSectionKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AiAnalysisScreen.kt */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0095\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00052\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r0\n2\"\b\u0002\u0010\u000e\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00010\u000f2$\b\u0002\u0010\u0012\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r0\n\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001aS\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2$\u0010$\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010%H\u0003¢\u0006\u0002\u0010&\u001a\u001b\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\u0015\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010+\u001a\r\u0010,\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010-\u001a\r\u0010.\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010-\u001a\r\u0010/\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010-\u001a\r\u00100\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010-\u001a\r\u00101\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010-¨\u00062²\u0006\n\u00103\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\f\u00105\u001a\u0004\u0018\u000106X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u000208X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020!X\u008a\u008e\u0002"}, d2 = {"AiAnalysisScreen", "", "portfolioId", "", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$NavigationEvent;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent;", "quickActions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowCollapsedActions", "Lkotlin/Function1;", "(Ljava/lang/String;Lcom/moneyfarm/MviViewModel;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "EmptyStateContent", "onStartAnalysis", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GeneratingStateContent", "showFinalText", "", "(ZLandroidx/compose/runtime/Composer;I)V", "ReadyStateContent", "content", "formattedDate", "readingTimeMinutes", "", "createdAt", "Ljava/util/Date;", "onReadFullAnalysis", "Lkotlin/Function4;", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "ErrorStateContent", "onRetry", "ShimmyYaShimmyYay", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "AiAnalysisScreen_EmptyPreview", "(Landroidx/compose/runtime/Composer;I)V", "AiAnalysisScreen_GeneratingPreview", "AiAnalysisScreen_SlowPreview", "AiAnalysisScreen_ReadyPreview", "AiAnalysisScreen_ErrorPreview", "app_playStoreRelease", "uiState", "isLaunchingActivity", "composition", "Lcom/airbnb/lottie/LottieComposition;", "progress", "", "currentTextIndex", "cycleCount"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AiAnalysisScreenKt {

    /* compiled from: AiAnalysisScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiAnalysis.FailedOperation.values().length];
            try {
                iArr[AiAnalysis.FailedOperation.LOAD_REPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiAnalysis.FailedOperation.CREATE_REPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$21(String str, MviViewModel mviViewModel, List list, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        AiAnalysisScreen(str, mviViewModel, list, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen_EmptyPreview$lambda$56(int i, Composer composer, int i2) {
        AiAnalysisScreen_EmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen_ErrorPreview$lambda$60(int i, Composer composer, int i2) {
        AiAnalysisScreen_ErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen_GeneratingPreview$lambda$57(int i, Composer composer, int i2) {
        AiAnalysisScreen_GeneratingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen_ReadyPreview$lambda$59(int i, Composer composer, int i2) {
        AiAnalysisScreen_ReadyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen_SlowPreview$lambda$58(int i, Composer composer, int i2) {
        AiAnalysisScreen_SlowPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateContent$lambda$23(Function0 function0, int i, Composer composer, int i2) {
        EmptyStateContent(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorStateContent$lambda$54(Function0 function0, int i, Composer composer, int i2) {
        ErrorStateContent(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$35(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(int i) {
        return -i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneratingStateContent$lambda$41(boolean z, int i, Composer composer, int i2) {
        GeneratingStateContent(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReadyStateContent$lambda$50(String str, String str2, int i, Date date, Function4 function4, int i2, Composer composer, int i3) {
        ReadyStateContent(str, str2, i, date, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShimmyYaShimmyYay$lambda$55(String str, int i, Composer composer, int i2) {
        ShimmyYaShimmyYay(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$1$lambda$0(QuickActionUIModel.ClickAction clickAction, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(clickAction, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$3$lambda$2(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AiAnalysisScreen(final String portfolioId, MviViewModel<AiAnalysis.State, AiAnalysis.NavigationEvent, AiAnalysis.UserIntent> mviViewModel, List<QuickActionUIModel<PortfolioCustomClickAction>> list, Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> function2, Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        final MviViewModel<AiAnalysis.State, AiAnalysis.NavigationEvent, AiAnalysis.UserIntent> mviViewModel2;
        List<QuickActionUIModel<PortfolioCustomClickAction>> list2;
        int i4;
        Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> function22;
        int i5;
        Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> function12;
        final MviViewModel<AiAnalysis.State, AiAnalysis.NavigationEvent, AiAnalysis.UserIntent> mviViewModel3;
        final List<QuickActionUIModel<PortfolioCustomClickAction>> list3;
        final Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> function23;
        final Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> function13;
        ScopeUpdateScope endRestartGroup;
        final Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> function14;
        final List<QuickActionUIModel<PortfolioCustomClickAction>> list4;
        final Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> function24;
        boolean changedInstance;
        Object rememberedValue;
        boolean changedInstance2;
        Object rememberedValue2;
        Object rememberedValue3;
        boolean changedInstance3;
        Object rememberedValue4;
        boolean changedInstance4;
        Object rememberedValue5;
        int hashCode;
        Composer m5397constructorimpl;
        int i6;
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Composer startRestartGroup = composer.startRestartGroup(913431571);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisScreen)N(portfolioId,viewModel,quickActions,onQuickActionClick,onShowCollapsedActions)81@3897L7,82@3940L16,84@3990L81,84@3962L109,88@4111L83,92@4227L34,96@4399L220,94@4290L329,103@4687L599,115@5291L2211:AiAnalysisScreen.kt#f1cwjp");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(portfolioId) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                mviViewModel2 = mviViewModel;
                if (startRestartGroup.changedInstance(mviViewModel2)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                mviViewModel2 = mviViewModel;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            mviViewModel2 = mviViewModel;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            list2 = list;
            i3 |= startRestartGroup.changedInstance(list2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function22 = function2;
                i3 |= startRestartGroup.changedInstance(function22) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function12 = function1;
                    i3 |= startRestartGroup.changedInstance(function12) ? 16384 : 8192;
                    if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                        startRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(startRestartGroup, "76@3554L36,78@3772L11,79@3859L2");
                        if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                            if ((i2 & 2) != 0) {
                                startRestartGroup.startReplaceableGroup(-1614864554);
                                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                                if (current == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                                Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                                startRestartGroup.startReplaceableGroup(-924953623);
                                ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(AiAnalysisViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                                startRestartGroup.endReplaceableGroup();
                                startRestartGroup.endReplaceableGroup();
                                mviViewModel2 = (MviViewModel) resolveViewModel;
                                i3 &= -113;
                            }
                            if (i7 != 0) {
                                list2 = CollectionsKt.emptyList();
                            }
                            if (i4 != 0) {
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634423390, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                                Object rememberedValue6 = startRestartGroup.rememberedValue();
                                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue6 = new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda18
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit AiAnalysisScreen$lambda$1$lambda$0;
                                            AiAnalysisScreen$lambda$1$lambda$0 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$1$lambda$0((QuickActionUIModel.ClickAction) obj, (ITrackableEvent) obj2);
                                            return AiAnalysisScreen$lambda$1$lambda$0;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue6);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                function22 = (Function2) rememberedValue6;
                            }
                            if (i5 != 0) {
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634426165, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                                Object rememberedValue7 = startRestartGroup.rememberedValue();
                                if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda19
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            Unit AiAnalysisScreen$lambda$3$lambda$2;
                                            AiAnalysisScreen$lambda$3$lambda$2 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$3$lambda$2((List) obj);
                                            return AiAnalysisScreen$lambda$3$lambda$2;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue7);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                function14 = (Function1) rememberedValue7;
                                list4 = list2;
                                function24 = function22;
                                startRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(913431571, i3, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen (AiAnalysisScreen.kt:80)");
                                }
                                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object consume = startRestartGroup.consume(localContext);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                final Context context = (Context) consume;
                                final State collectAsState = SnapshotStateKt.collectAsState(mviViewModel2.getState(), null, startRestartGroup, 0, 1);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634430436, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                                int i8 = i3 & 14;
                                changedInstance = startRestartGroup.changedInstance(mviViewModel2) | (i8 != 4);
                                rememberedValue = startRestartGroup.rememberedValue();
                                if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = (Function2) new AiAnalysisScreenKt$AiAnalysisScreen$3$1(mviViewModel2, portfolioId, null);
                                    startRestartGroup.updateRememberedValue(rememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                EffectsKt.LaunchedEffect(portfolioId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, i8);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634434310, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                                changedInstance2 = startRestartGroup.changedInstance(mviViewModel2) | (i8 != 4);
                                rememberedValue2 = startRestartGroup.rememberedValue();
                                if (!changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda20
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit AiAnalysisScreen$lambda$7$lambda$6;
                                            AiAnalysisScreen$lambda$7$lambda$6 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$7$lambda$6(MviViewModel.this, portfolioId);
                                            return AiAnalysisScreen$lambda$7$lambda$6;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue2);
                                }
                                final Function0 function0 = (Function0) rememberedValue2;
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634437973, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                                rememberedValue3 = startRestartGroup.rememberedValue();
                                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                    startRestartGroup.updateRememberedValue(rememberedValue3);
                                }
                                final MutableState mutableState = (MutableState) rememberedValue3;
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634443663, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                                changedInstance3 = startRestartGroup.changedInstance(mviViewModel2) | (i8 != 4);
                                rememberedValue4 = startRestartGroup.rememberedValue();
                                if (!changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda21
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            Unit AiAnalysisScreen$lambda$12$lambda$11;
                                            AiAnalysisScreen$lambda$12$lambda$11 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$12$lambda$11(MviViewModel.this, portfolioId, mutableState, (ActivityResult) obj);
                                            return AiAnalysisScreen$lambda$12$lambda$11;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue4);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) rememberedValue4, startRestartGroup, 0);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634453258, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                                changedInstance4 = (i8 != 4) | startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(rememberLauncherForActivityResult);
                                rememberedValue5 = startRestartGroup.rememberedValue();
                                if (!changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue5 = new Function4() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda22
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                            Unit AiAnalysisScreen$lambda$14$lambda$13;
                                            AiAnalysisScreen$lambda$14$lambda$13 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$14$lambda$13(context, portfolioId, rememberLauncherForActivityResult, mutableState, (String) obj, (String) obj2, ((Integer) obj3).intValue(), (Date) obj4);
                                            return AiAnalysisScreen$lambda$14$lambda$13;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue5);
                                }
                                final Function4 function4 = (Function4) rememberedValue5;
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                startRestartGroup.startReusableNode();
                                if (!startRestartGroup.getInserting()) {
                                    startRestartGroup.createNode(constructor);
                                } else {
                                    startRestartGroup.useNode();
                                }
                                m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                }
                                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2074759168, "C122@5487L2009,118@5358L2138:AiAnalysisScreen.kt#f1cwjp");
                                final MviViewModel<AiAnalysis.State, AiAnalysis.NavigationEvent, AiAnalysis.UserIntent> mviViewModel4 = mviViewModel2;
                                CardSimpleKt.CardSimple(PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, null, ComposableLambdaKt.rememberComposableLambda(2004804475, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda23
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit AiAnalysisScreen$lambda$20$lambda$19;
                                        AiAnalysisScreen$lambda$20$lambda$19 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$20$lambda$19(Function0.this, function4, mviViewModel4, list4, collectAsState, function24, function14, (Composer) obj, ((Integer) obj2).intValue());
                                        return AiAnalysisScreen$lambda$20$lambda$19;
                                    }
                                }, startRestartGroup, 54), startRestartGroup, 3072, 6);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                startRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                mviViewModel3 = mviViewModel4;
                                list3 = list4;
                                function23 = function24;
                                function13 = function14;
                            }
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                            }
                        }
                        list4 = list2;
                        function24 = function22;
                        function14 = function12;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume2 = startRestartGroup.consume(localContext2);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final Context context2 = (Context) consume2;
                        final State collectAsState2 = SnapshotStateKt.collectAsState(mviViewModel2.getState(), null, startRestartGroup, 0, 1);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634430436, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                        int i82 = i3 & 14;
                        changedInstance = startRestartGroup.changedInstance(mviViewModel2) | (i82 != 4);
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (!changedInstance) {
                        }
                        rememberedValue = (Function2) new AiAnalysisScreenKt$AiAnalysisScreen$3$1(mviViewModel2, portfolioId, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        EffectsKt.LaunchedEffect(portfolioId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, i82);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634434310, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                        changedInstance2 = startRestartGroup.changedInstance(mviViewModel2) | (i82 != 4);
                        rememberedValue2 = startRestartGroup.rememberedValue();
                        if (!changedInstance2) {
                        }
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit AiAnalysisScreen$lambda$7$lambda$6;
                                AiAnalysisScreen$lambda$7$lambda$6 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$7$lambda$6(MviViewModel.this, portfolioId);
                                return AiAnalysisScreen$lambda$7$lambda$6;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                        final Function0 function02 = (Function0) rememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634437973, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                        rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        final MutableState mutableState2 = (MutableState) rememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ActivityResultContracts.StartActivityForResult startActivityForResult2 = new ActivityResultContracts.StartActivityForResult();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634443663, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                        changedInstance3 = startRestartGroup.changedInstance(mviViewModel2) | (i82 != 4);
                        rememberedValue4 = startRestartGroup.rememberedValue();
                        if (!changedInstance3) {
                        }
                        rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit AiAnalysisScreen$lambda$12$lambda$11;
                                AiAnalysisScreen$lambda$12$lambda$11 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$12$lambda$11(MviViewModel.this, portfolioId, mutableState2, (ActivityResult) obj);
                                return AiAnalysisScreen$lambda$12$lambda$11;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final ManagedActivityResultLauncher rememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult2, (Function1) rememberedValue4, startRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1634453258, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                        changedInstance4 = (i82 != 4) | startRestartGroup.changedInstance(context2) | startRestartGroup.changedInstance(rememberLauncherForActivityResult2);
                        rememberedValue5 = startRestartGroup.rememberedValue();
                        if (!changedInstance4) {
                        }
                        rememberedValue5 = new Function4() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                Unit AiAnalysisScreen$lambda$14$lambda$13;
                                AiAnalysisScreen$lambda$14$lambda$13 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$14$lambda$13(context2, portfolioId, rememberLauncherForActivityResult2, mutableState2, (String) obj, (String) obj2, ((Integer) obj3).intValue(), (Date) obj4);
                                return AiAnalysisScreen$lambda$14$lambda$13;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                        final Function4 function42 = (Function4) rememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        }
                        startRestartGroup.startReusableNode();
                        if (!startRestartGroup.getInserting()) {
                        }
                        m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl.getInserting()) {
                        }
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash2);
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2074759168, "C122@5487L2009,118@5358L2138:AiAnalysisScreen.kt#f1cwjp");
                        final MviViewModel mviViewModel42 = mviViewModel2;
                        CardSimpleKt.CardSimple(PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, null, ComposableLambdaKt.rememberComposableLambda(2004804475, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit AiAnalysisScreen$lambda$20$lambda$19;
                                AiAnalysisScreen$lambda$20$lambda$19 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$20$lambda$19(Function0.this, function42, mviViewModel42, list4, collectAsState2, function24, function14, (Composer) obj, ((Integer) obj2).intValue());
                                return AiAnalysisScreen$lambda$20$lambda$19;
                            }
                        }, startRestartGroup, 54), startRestartGroup, 3072, 6);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        mviViewModel3 = mviViewModel42;
                        list3 = list4;
                        function23 = function24;
                        function13 = function14;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        mviViewModel3 = mviViewModel2;
                        list3 = list2;
                        function23 = function22;
                        function13 = function12;
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit AiAnalysisScreen$lambda$21;
                                AiAnalysisScreen$lambda$21 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$21(portfolioId, mviViewModel3, list3, function23, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return AiAnalysisScreen$lambda$21;
                            }
                        });
                        return;
                    }
                    return;
                }
                function12 = function1;
                if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function22 = function2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function12 = function1;
            if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        list2 = list;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function22 = function2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function12 = function1;
        if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$7$lambda$6(MviViewModel mviViewModel, String str) {
        mviViewModel.onIntent(new AiAnalysis.UserIntent.CreateReport(str));
        return Unit.INSTANCE;
    }

    private static final void AiAnalysisScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AiAnalysisScreen$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$12$lambda$11(MviViewModel mviViewModel, String str, MutableState mutableState, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AiAnalysisScreen$lambda$10(mutableState, false);
        if (result.getResultCode() == 1001) {
            mviViewModel.onIntent(new AiAnalysis.UserIntent.CreateReport(str));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$14$lambda$13(Context context, String str, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, String content, String formattedDate, int i, Date createdAt) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(formattedDate, "formattedDate");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        if (!AiAnalysisScreen$lambda$9(mutableState)) {
            AiAnalysisScreen$lambda$10(mutableState, true);
            Intent intent = new Intent(context, (Class<?>) AiAnalysisFullActivity.class);
            intent.putExtra("extra_content", content);
            intent.putExtra("extra_formatted_date", formattedDate);
            intent.putExtra("extra_reading_time", i);
            intent.putExtra("extra_created_at", createdAt);
            intent.putExtra("extra_portfolio_id", str);
            managedActivityResultLauncher.launch(intent);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$20$lambda$19(Function0 function0, Function4 function4, final MviViewModel mviViewModel, final List list, State state, final Function2 function2, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@5501L1985:AiAnalysisScreen.kt#f1cwjp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2004804475, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen.<anonymous>.<anonymous> (AiAnalysisScreen.kt:123)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -330852859, "C:AiAnalysisScreen.kt#f1cwjp");
            final AiAnalysis.State AiAnalysisScreen$lambda$4 = AiAnalysisScreen$lambda$4(state);
            if (AiAnalysisScreen$lambda$4 instanceof AiAnalysis.State.Empty) {
                composer.startReplaceGroup(-1119050651);
                ComposerKt.sourceInformation(composer, "127@5681L52");
                EmptyStateContent(function0, composer, 0);
                composer.endReplaceGroup();
            } else if (AiAnalysisScreen$lambda$4 instanceof AiAnalysis.State.Generating) {
                composer.startReplaceGroup(-1119047234);
                ComposerKt.sourceInformation(composer, "128@5788L45");
                GeneratingStateContent(false, composer, 6);
                composer.endReplaceGroup();
            } else if (AiAnalysisScreen$lambda$4 instanceof AiAnalysis.State.Slow) {
                composer.startReplaceGroup(-1119044227);
                ComposerKt.sourceInformation(composer, "129@5882L44");
                GeneratingStateContent(true, composer, 6);
                composer.endReplaceGroup();
            } else if (AiAnalysisScreen$lambda$4 instanceof AiAnalysis.State.Ready) {
                composer.startReplaceGroup(-330528073);
                ComposerKt.sourceInformation(composer, "131@6002L362");
                AiAnalysis.State.Ready ready = (AiAnalysis.State.Ready) AiAnalysisScreen$lambda$4;
                ReadyStateContent(ready.getContent(), ready.getFormattedDate(), ready.getReadingTimeMinutes(), ready.getCreatedAt(), function4, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (!(AiAnalysisScreen$lambda$4 instanceof AiAnalysis.State.Error)) {
                    composer.startReplaceGroup(-1119051726);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-330065181);
                ComposerKt.sourceInformation(composer, "140@6480L556,140@6462L574");
                ComposerKt.sourceInformationMarkerStart(composer, -1119024579, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(AiAnalysisScreen$lambda$4) | composer.changedInstance(mviViewModel);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$16$lambda$15;
                            AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$16$lambda$15 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$16$lambda$15(AiAnalysis.State.this, mviViewModel);
                            return AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$16$lambda$15;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ErrorStateContent((Function0) rememberedValue, composer, 0);
                composer.endReplaceGroup();
            }
            if (list.isEmpty()) {
                composer.startReplaceGroup(-336469967);
            } else {
                composer.startReplaceGroup(-329390218);
                ComposerKt.sourceInformation(composer, "154@7163L291,154@7147L307");
                SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(2030388908, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$17;
                        AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$17 = AiAnalysisScreenKt.AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$17(list, function2, function1, (Composer) obj, ((Integer) obj2).intValue());
                        return AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$17;
                    }
                }, composer, 54), composer, 48, 1);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$16$lambda$15(AiAnalysis.State state, MviViewModel mviViewModel) {
        AiAnalysis.State.Error error = (AiAnalysis.State.Error) state;
        int i = WhenMappings.$EnumSwitchMapping$0[error.getFailedOperation().ordinal()];
        if (i == 1) {
            mviViewModel.onIntent(new AiAnalysis.UserIntent.LoadReport(error.getPortfolioId()));
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mviViewModel.onIntent(new AiAnalysis.UserIntent.CreateReport(error.getPortfolioId()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisScreen$lambda$20$lambda$19$lambda$18$lambda$17(List list, Function2 function2, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C155@7189L243:AiAnalysisScreen.kt#f1cwjp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2030388908, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAnalysisScreen.kt:155)");
            }
            QuickActionsSectionKt.QuickActionsSection(list, function2, function1, null, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyStateContent(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(989042714);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateContent)N(onStartAnalysis)169@7606L7,170@7618L742:AiAnalysisScreen.kt#f1cwjp");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(989042714, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.EmptyStateContent (AiAnalysisScreen.kt:168)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(400)), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1342172644, "C171@7683L671:AiAnalysisScreen.kt#f1cwjp");
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Generic(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14946getPortfolioAiReportEmptyTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14945getPortfolioAiReportEmptyDescriptionJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("sparkles"), new EmptyStateData.Cta(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14944getPortfolioAiReportEmptyCtaGenerateJxLJQgU(), new MfSParam[0]), EmptyStateData.Cta.Style.ButtonPrimary, function0), 1, null), boxScopeInstance.align(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), Alignment.INSTANCE.getCenter()), 0, startRestartGroup, EmptyStateData.Generic.$stable, 4);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateContent$lambda$23;
                    EmptyStateContent$lambda$23 = AiAnalysisScreenKt.EmptyStateContent$lambda$23(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateContent$lambda$23;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GeneratingStateContent(final boolean z, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-2054449365);
        ComposerKt.sourceInformation(startRestartGroup, "C(GeneratingStateContent)N(showFinalText)191@8464L7,192@8476L3873:AiAnalysisScreen.kt#f1cwjp");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2054449365, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.GeneratingStateContent (AiAnalysisScreen.kt:190)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(400)), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -447672380, "C198@8621L76,199@8706L59,200@8774L69,201@8852L54,202@8915L59,204@9003L97,205@9125L137,218@9759L33,219@9819L33,233@10247L38,238@10404L6,235@10295L1723,277@12027L10,280@12163L10,281@12218L6,278@12046L278,284@12333L10:AiAnalysisScreen.kt#f1cwjp");
            ShimmyYaShimmyYay("Lorem Ipsum is simply dummy text of the printing", startRestartGroup, 6);
            ShimmyYaShimmyYay("and typesetting industry. Lorem", startRestartGroup, 6);
            ShimmyYaShimmyYay("standard dummy text ever since the 1500s ", startRestartGroup, 6);
            ShimmyYaShimmyYay("took a galley of type and ", startRestartGroup, 6);
            ShimmyYaShimmyYay("took a galley of type and 25543", startRestartGroup, 6);
            LottieCompositionResult rememberLottieComposition = RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.RawRes.m10141boximpl(LottieCompositionSpec.RawRes.m10142constructorimpl(R.raw.ai_analysis_sparkles)), null, null, null, null, null, startRestartGroup, 0, 62);
            final LottieAnimationState animateLottieCompositionAsState = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(GeneratingStateContent$lambda$40$lambda$24(rememberLottieComposition), false, false, false, null, 0.0f, Integer.MAX_VALUE, null, false, false, startRestartGroup, 1572864, 958);
            List listOf = CollectionsKt.listOf((Object[]) new String[]{smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14951getPortfolioAiReportFullReportLoadingStep1JxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14952getPortfolioAiReportFullReportLoadingStep2JxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14953getPortfolioAiReportFullReportLoadingStep3JxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14954getPortfolioAiReportFullReportLoadingStep4JxLJQgU(), new MfSParam[0])});
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14955getPortfolioAiReportFullReportLoadingStep5JxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -430050314, "CC(remember):AiAnalysisScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -430048394, "CC(remember):AiAnalysisScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            MutableIntState mutableIntState2 = (MutableIntState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (!z) {
                startRestartGroup.startReplaceGroup(-446525846);
                ComposerKt.sourceInformation(startRestartGroup, "222@9917L310,222@9896L331");
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -430044981, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(listOf);
                AiAnalysisScreenKt$GeneratingStateContent$1$1$1 rememberedValue3 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new AiAnalysisScreenKt$GeneratingStateContent$1$1$1(listOf, mutableIntState2, mutableIntState, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 6);
            } else {
                startRestartGroup.startReplaceGroup(-456340787);
            }
            startRestartGroup.endReplaceGroup();
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
            Modifier align = columnScopeInstance.align(PaddingKt.m1222paddingVpY3zN4(BackgroundKt.m645backgroundbw27NRU(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12586getLightest0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), Alignment.INSTANCE.getCenterHorizontally());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, align);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1036791530, "C247@10819L12,245@10732L113:AiAnalysisScreen.kt#f1cwjp");
            LottieComposition GeneratingStateContent$lambda$40$lambda$24 = GeneratingStateContent$lambda$40$lambda$24(rememberLottieComposition);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1213482621, "CC(remember):AiAnalysisScreen.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(animateLottieCompositionAsState);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float GeneratingStateContent$lambda$40$lambda$25;
                        GeneratingStateContent$lambda$40$lambda$25 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$25(LottieAnimationState.this);
                        return Float.valueOf(GeneratingStateContent$lambda$40$lambda$25);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LottieAnimationKt.LottieAnimation(GeneratingStateContent$lambda$40$lambda$24, (Function0) rememberedValue4, null, false, false, false, false, null, false, null, null, null, false, false, null, null, false, startRestartGroup, 0, 0, 131068);
            Composer composer2 = startRestartGroup;
            if (z) {
                composer2.startReplaceGroup(-1036675901);
                ComposerKt.sourceInformation(composer2, "254@11017L10,255@11079L6,251@10896L302");
                TextKt.m2626Text4IGK_g(mo10998smithersCeaDx_A, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getLabel3(), composer2, 0, 3072, 57336);
                composer2 = composer2;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1036324485);
                ComposerKt.sourceInformation(composer2, "261@11358L202,259@11236L758");
                Object obj = listOf.get(GeneratingStateContent$lambda$40$lambda$27(mutableIntState));
                ComposerKt.sourceInformationMarkerStart(composer2, 1213500059, "CC(remember):AiAnalysisScreen.kt#9igjgp");
                Object rememberedValue5 = composer2.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ContentTransform GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37;
                            GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37((AnimatedContentTransitionScope) obj2);
                            return GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AnimatedContentKt.AnimatedContent(obj, null, (Function1) rememberedValue5, null, "text_animation", null, ComposableSingletons$AiAnalysisScreenKt.INSTANCE.m20273getLambda$764030973$app_playStoreRelease(), composer2, 1597824, 42);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacersKt.Spacer16(composer2, 0);
            Composer composer3 = composer2;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14943getPortfolioAiReportDisclaimerJxLJQgU(), new MfSParam[0]), columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getFooter1(), composer3, 0, 0, 65528);
            startRestartGroup = composer3;
            SpacersKt.Spacer32(startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit GeneratingStateContent$lambda$41;
                    GeneratingStateContent$lambda$41 = AiAnalysisScreenKt.GeneratingStateContent$lambda$41(z, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return GeneratingStateContent$lambda$41;
                }
            });
        }
    }

    private static final LottieComposition GeneratingStateContent$lambda$40$lambda$24(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float GeneratingStateContent$lambda$40$lambda$25(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GeneratingStateContent$lambda$40$lambda$27(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GeneratingStateContent$lambda$40$lambda$30(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37(AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically$default(null, new Function1() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$35;
                GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$35 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$35(((Integer) obj).intValue());
                return Integer.valueOf(GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$35);
            }
        }, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null)), EnterExitTransitionKt.slideOutVertically$default(null, new Function1() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36;
                GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(((Integer) obj).intValue());
                return Integer.valueOf(GeneratingStateContent$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36);
            }
        }, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReadyStateContent(final String str, final String str2, final int i, final Date date, final Function4<? super String, ? super String, ? super Integer, ? super Date, Unit> function4, Composer composer, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-198081111);
        ComposerKt.sourceInformation(startRestartGroup, "C(ReadyStateContent)N(content,formattedDate,readingTimeMinutes,createdAt,onReadFullAnalysis)290@12561L7,292@12574L2919:AiAnalysisScreen.kt#f1cwjp");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(date) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(function4) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-198081111, i3, -1, "com.moneyfarm.sections.portfolio.aianalysis.ReadyStateContent (AiAnalysisScreen.kt:289)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final View view = (View) consume;
            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(400));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1259height3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1008331199, "C297@12765L10,298@12820L6,295@12656L269,301@12934L2553:AiAnalysisScreen.kt#f1cwjp");
            int i4 = i3;
            TextKt.m2626Text4IGK_g(str2 + " · " + i + " min read", PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65528);
            Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 878347230, "C304@13021L213,319@13694L6,320@13773L6,321@13852L6,325@14009L3,309@13247L872,330@14267L401,327@14132L1345:AiAnalysisScreen.kt#f1cwjp");
            int i5 = i4 & 14;
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str, null, null, com.moneyfarm.designSystem.R.style.Body2, com.moneyfarm.designSystem.R.color.TextTitleRegular, 0, 0, startRestartGroup, i5, 102);
            Modifier background$default = BackgroundKt.background$default(boxScopeInstance.align(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(188)), Alignment.INSTANCE.getBottomCenter()), Brush.Companion.m6034verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m6094boximpl(Color.INSTANCE.m6139getTransparent0d7_KjU()), Color.m6094boximpl(Color.INSTANCE.m6139getTransparent0d7_KjU()), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU()), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU()), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -525826384, "CC(remember):AiAnalysisScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda25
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
            BoxKt.Box(ClickableKt.m687clickableoSLSa3U$default(background$default, false, null, null, null, (Function0) rememberedValue, 14, null), startRestartGroup, 0);
            Modifier align = boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter());
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -525817730, "CC(remember):AiAnalysisScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(view);
            PointerInputEventHandler rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$ReadyStateContent$1$1$2$1

                    /* compiled from: AiAnalysisScreen.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    @DebugMetadata(c = "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$ReadyStateContent$1$1$2$1$1", f = "AiAnalysisScreen.kt", i = {0}, l = {334}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
                    /* renamed from: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$ReadyStateContent$1$1$2$1$1, reason: invalid class name */
                    /* loaded from: classes10.dex */
                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ View $view;
                        private /* synthetic */ Object L$0;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$view = view;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                            */
                        /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
                        /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[RETURN] */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x002a -> B:5:0x002d). Please report as a decompilation issue!!! */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                            /*
                                r4 = this;
                                java.lang.Object r0 = r4.L$0
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r4.label
                                r3 = 1
                                if (r2 == 0) goto L1b
                                if (r2 != r3) goto L13
                                kotlin.ResultKt.throwOnFailure(r5)
                                goto L2d
                            L13:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r0)
                                throw r5
                            L1b:
                                kotlin.ResultKt.throwOnFailure(r5)
                            L1e:
                                r5 = r4
                                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                                r4.L$0 = r0
                                r4.label = r3
                                r2 = 0
                                java.lang.Object r5 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r2, r5, r3, r2)
                                if (r5 != r1) goto L2d
                                return r1
                            L2d:
                                androidx.compose.ui.input.pointer.PointerEvent r5 = (androidx.compose.ui.input.pointer.PointerEvent) r5
                                android.view.View r5 = r4.$view
                                android.view.ViewParent r5 = r5.getParent()
                                if (r5 == 0) goto L1e
                                r5.requestDisallowInterceptTouchEvent(r3)
                                goto L1e
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$ReadyStateContent$1$1$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object awaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(view, null), continuation);
                        return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(align, unit, (PointerInputEventHandler) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, pointerInput);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor3);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1989428146, "C346@15055L77,340@14701L449,348@15167L10,351@15328L10,352@15391L6,349@15194L242,354@15453L10:AiAnalysisScreen.kt#f1cwjp");
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14942getPortfolioAiReportCtaFullReportJxLJQgU(), new MfSParam[0]);
            LinkSimpleStyle.Normal normal = LinkSimpleStyle.Normal.INSTANCE;
            ButtonIcon.Right right = new ButtonIcon.Right(HugeIcons.INSTANCE.getIcon("arrow-right-01"));
            Modifier align2 = columnScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally());
            LinkSimpleStyle.Normal normal2 = normal;
            ButtonIcon.Right right2 = right;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -351456252, "CC(remember):AiAnalysisScreen.kt#9igjgp");
            boolean changedInstance2 = (i5 == 4) | ((57344 & i4) == 16384) | ((i4 & b.p) == 32) | ((i4 & 896) == 256) | startRestartGroup.changedInstance(date);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ReadyStateContent$lambda$49$lambda$48$lambda$47$lambda$46$lambda$45;
                        ReadyStateContent$lambda$49$lambda$48$lambda$47$lambda$46$lambda$45 = AiAnalysisScreenKt.ReadyStateContent$lambda$49$lambda$48$lambda$47$lambda$46$lambda$45(Function4.this, str, str2, i, date);
                        return ReadyStateContent$lambda$49$lambda$48$lambda$47$lambda$46$lambda$45;
                    }
                };
                startRestartGroup.updateRememberedValue(function0);
                rememberedValue3 = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleKt.m12065LinkSimple64BRcE(m12700smithersCeaDx_A, align2, 0, null, null, normal2, right2, false, (Function0) rememberedValue3, startRestartGroup, (LinkSimpleStyle.Normal.$stable << 15) | (ButtonIcon.Right.$stable << 18), 156);
            SpacersKt.Spacer16(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14943getPortfolioAiReportDisclaimerJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65530);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer32(startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ReadyStateContent$lambda$50;
                    ReadyStateContent$lambda$50 = AiAnalysisScreenKt.ReadyStateContent$lambda$50(str, str2, i, date, function4, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ReadyStateContent$lambda$50;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReadyStateContent$lambda$49$lambda$48$lambda$47$lambda$46$lambda$45(Function4 function4, String str, String str2, int i, Date date) {
        function4.invoke(str, str2, Integer.valueOf(i), date);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ErrorStateContent(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(933235541);
        ComposerKt.sourceInformation(startRestartGroup, "C(ErrorStateContent)N(onRetry)362@15589L7,363@15601L535:AiAnalysisScreen.kt#f1cwjp");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(933235541, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.ErrorStateContent (AiAnalysisScreen.kt:361)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(400)), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 943018936, "C371@16072L48,364@15666L464:AiAnalysisScreen.kt#f1cwjp");
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1554453195, "CC(remember):AiAnalysisScreen.kt#9igjgp");
            boolean z = (i2 & 14) == 4;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ErrorStateContent$lambda$53$lambda$52$lambda$51;
                        ErrorStateContent$lambda$53$lambda$52$lambda$51 = AiAnalysisScreenKt.ErrorStateContent$lambda$53$lambda$52$lambda$51(Function0.this);
                        return ErrorStateContent$lambda$53$lambda$52$lambda$51;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, (Function0) rememberedValue, 1, null), m1221padding3ABfNKs, 0, startRestartGroup, EmptyStateData.Error.$stable, 4);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ErrorStateContent$lambda$54;
                    ErrorStateContent$lambda$54 = AiAnalysisScreenKt.ErrorStateContent$lambda$54(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ErrorStateContent$lambda$54;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorStateContent$lambda$53$lambda$52$lambda$51(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void ShimmyYaShimmyYay(final String str, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1337712651);
        ComposerKt.sourceInformation(startRestartGroup, "C(ShimmyYaShimmyYay)N(text)384@16326L15,381@16249L98,386@16352L10:AiAnalysisScreen.kt#f1cwjp");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1337712651, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.ShimmyYaShimmyYay (AiAnalysisScreen.kt:380)");
            }
            TextKt.m2626Text4IGK_g(str, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, true, 0L, null, 0L, null, null, startRestartGroup, 54, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, i2 & 14, 3072, 122876);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer12(startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ShimmyYaShimmyYay$lambda$55;
                    ShimmyYaShimmyYay$lambda$55 = AiAnalysisScreenKt.ShimmyYaShimmyYay$lambda$55(str, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ShimmyYaShimmyYay$lambda$55;
                }
            });
        }
    }

    public static final void AiAnalysisScreen_EmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(377567983);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisScreen_EmptyPreview)392@16451L339:AiAnalysisScreen.kt#f1cwjp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(377567983, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen_EmptyPreview (AiAnalysisScreen.kt:391)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AiAnalysisScreenKt.INSTANCE.getLambda$1404582124$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisScreen_EmptyPreview$lambda$56;
                    AiAnalysisScreen_EmptyPreview$lambda$56 = AiAnalysisScreenKt.AiAnalysisScreen_EmptyPreview$lambda$56(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisScreen_EmptyPreview$lambda$56;
                }
            });
        }
    }

    public static final void AiAnalysisScreen_GeneratingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-749387978);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisScreen_GeneratingPreview)410@16889L345:AiAnalysisScreen.kt#f1cwjp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-749387978, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen_GeneratingPreview (AiAnalysisScreen.kt:409)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AiAnalysisScreenKt.INSTANCE.m20274getLambda$777095335$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisScreen_GeneratingPreview$lambda$57;
                    AiAnalysisScreen_GeneratingPreview$lambda$57 = AiAnalysisScreenKt.AiAnalysisScreen_GeneratingPreview$lambda$57(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisScreen_GeneratingPreview$lambda$57;
                }
            });
        }
    }

    public static final void AiAnalysisScreen_SlowPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(624508869);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisScreen_SlowPreview)428@17321L344:AiAnalysisScreen.kt#f1cwjp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(624508869, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen_SlowPreview (AiAnalysisScreen.kt:427)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AiAnalysisScreenKt.INSTANCE.m20275getLambda$866382296$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisScreen_SlowPreview$lambda$58;
                    AiAnalysisScreen_SlowPreview$lambda$58 = AiAnalysisScreenKt.AiAnalysisScreen_SlowPreview$lambda$58(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisScreen_SlowPreview$lambda$58;
                }
            });
        }
    }

    public static final void AiAnalysisScreen_ReadyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1711449403);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisScreen_ReadyPreview)446@17754L1280:AiAnalysisScreen.kt#f1cwjp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1711449403, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen_ReadyPreview (AiAnalysisScreen.kt:445)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AiAnalysisScreenKt.INSTANCE.m20272getLambda$684435262$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisScreen_ReadyPreview$lambda$59;
                    AiAnalysisScreen_ReadyPreview$lambda$59 = AiAnalysisScreenKt.AiAnalysisScreen_ReadyPreview$lambda$59(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisScreen_ReadyPreview$lambda$59;
                }
            });
        }
    }

    public static final void AiAnalysisScreen_ErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(248258922);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisScreen_ErrorPreview)483@19123L320:AiAnalysisScreen.kt#f1cwjp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(248258922, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreen_ErrorPreview (AiAnalysisScreen.kt:482)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AiAnalysisScreenKt.INSTANCE.getLambda$1275273063$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisScreen_ErrorPreview$lambda$60;
                    AiAnalysisScreen_ErrorPreview$lambda$60 = AiAnalysisScreenKt.AiAnalysisScreen_ErrorPreview$lambda$60(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisScreen_ErrorPreview$lambda$60;
                }
            });
        }
    }

    private static final AiAnalysis.State AiAnalysisScreen$lambda$4(State<? extends AiAnalysis.State> state) {
        return state.getValue();
    }
}
