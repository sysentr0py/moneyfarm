package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailState;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailStateIntent;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: FormDetailScreen.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\u001aT\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\nH\u0001¢\u0006\u0002\u0010\u000f\u001a^\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0001¢\u0006\u0002\u0010\u0018\u001a)\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u00012\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u001f\u001a\u0017\u0010 \u001a\u00020\u00012\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u001f¨\u0006!²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"FormDetailScreen", "", "requestId", "", "documentId", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailViewModel;", "onFinish", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", OnfidoLauncher.KEY_RESULT, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "FormDetailLayout", "state", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState;", "onMoveOn", "Lkotlin/Function0;", "onFormCheckChange", "status", "onDownloadClick", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FormSection", "maxLines", "", "value", "(Landroidx/compose/ui/Modifier;ILjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "PreviewFormDetailLayoutLight", "(Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState;Landroidx/compose/runtime/Composer;I)V", "PreviewFormDetailLayoutDark", "app_playStoreRelease", "formAccepted", "infoText", "expanded", "isTextTruncated"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FormDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailLayout$lambda$27(Modifier modifier, FormDetailState formDetailState, Function0 function0, Function1 function1, Function0 function02, int i, int i2, Composer composer, int i3) {
        FormDetailLayout(modifier, formDetailState, function0, function1, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailScreen$lambda$8(String str, String str2, Modifier modifier, FormDetailViewModel formDetailViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        FormDetailScreen(str, str2, modifier, formDetailViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormSection$lambda$41(Modifier modifier, int i, String str, int i2, int i3, Composer composer, int i4) {
        FormSection(modifier, i, str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutDark$lambda$59(FormDetailState formDetailState, int i, Composer composer, int i2) {
        PreviewFormDetailLayoutDark(formDetailState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutLight$lambda$50(FormDetailState formDetailState, int i, Composer composer, int i2) {
        PreviewFormDetailLayoutLight(formDetailState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FormDetailScreen(final String requestId, final String documentId, Modifier modifier, FormDetailViewModel formDetailViewModel, final Function1<? super Boolean, Unit> onFinish, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        FormDetailViewModel formDetailViewModel2;
        final Modifier modifier3;
        final FormDetailViewModel formDetailViewModel3;
        ScopeUpdateScope endRestartGroup;
        int i4;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer startRestartGroup = composer.startRestartGroup(2026004616);
        ComposerKt.sourceInformation(startRestartGroup, "C(FormDetailScreen)N(requestId,documentId,modifier,viewModel,onFinish)59@2874L29,61@2930L202,61@2909L223,74@3408L67,72@3225L66,73@3319L68,69@3138L343:FormDetailScreen.kt#emzlzl");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(requestId) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(documentId) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    formDetailViewModel2 = formDetailViewModel;
                    if (startRestartGroup.changedInstance(formDetailViewModel2)) {
                        i4 = 2048;
                        i3 |= i4;
                    }
                } else {
                    formDetailViewModel2 = formDetailViewModel;
                }
                i4 = 1024;
                i3 |= i4;
            } else {
                formDetailViewModel2 = formDetailViewModel;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(onFinish) ? 16384 : 8192;
            }
            if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.startDefaults();
                ComposerKt.sourceInformation(startRestartGroup, "58@2785L15");
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if (i5 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 8) != 0) {
                        startRestartGroup.startReplaceableGroup(-1614864554);
                        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                        if (current == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                        startRestartGroup.startReplaceableGroup(-924953623);
                        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(FormDetailViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                        startRestartGroup.endReplaceableGroup();
                        startRestartGroup.endReplaceableGroup();
                        i3 &= -7169;
                        formDetailViewModel2 = (FormDetailViewModel) resolveViewModel;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                }
                int i6 = i3;
                Modifier modifier4 = modifier2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2026004616, i6, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreen (FormDetailScreen.kt:58)");
                }
                final FormDetailViewModel formDetailViewModel4 = formDetailViewModel2;
                State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(formDetailViewModel2.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1370260370, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(formDetailViewModel4) | ((57344 & i6) == 16384);
                FormDetailScreenKt$FormDetailScreen$1$1 rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new FormDetailScreenKt$FormDetailScreen$1$1(formDetailViewModel4, onFinish, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 6);
                FormDetailState FormDetailScreen$lambda$0 = FormDetailScreen$lambda$0(collectAsStateWithLifecycle);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1370275531, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(formDetailViewModel4) | ((i6 & 14) == 4);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FormDetailScreen$lambda$3$lambda$2;
                            FormDetailScreen$lambda$3$lambda$2 = FormDetailScreenKt.FormDetailScreen$lambda$3$lambda$2(FormDetailViewModel.this, requestId);
                            return FormDetailScreen$lambda$3$lambda$2;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                Function0 function0 = (Function0) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1370269674, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean changedInstance3 = startRestartGroup.changedInstance(formDetailViewModel4);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit FormDetailScreen$lambda$5$lambda$4;
                            FormDetailScreen$lambda$5$lambda$4 = FormDetailScreenKt.FormDetailScreen$lambda$5$lambda$4(FormDetailViewModel.this, ((Boolean) obj).booleanValue());
                            return FormDetailScreen$lambda$5$lambda$4;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                Function1 function1 = (Function1) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1370272684, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean changedInstance4 = startRestartGroup.changedInstance(formDetailViewModel4) | ((i6 & b.p) == 32);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FormDetailScreen$lambda$7$lambda$6;
                            FormDetailScreen$lambda$7$lambda$6 = FormDetailScreenKt.FormDetailScreen$lambda$7$lambda$6(FormDetailViewModel.this, documentId);
                            return FormDetailScreen$lambda$7$lambda$6;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                FormDetailLayout(modifier4, FormDetailScreen$lambda$0, function0, function1, (Function0) rememberedValue4, startRestartGroup, (i6 >> 6) & 14, 0);
                startRestartGroup = startRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                formDetailViewModel3 = formDetailViewModel4;
            } else {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                formDetailViewModel3 = formDetailViewModel2;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FormDetailScreen$lambda$8;
                        FormDetailScreen$lambda$8 = FormDetailScreenKt.FormDetailScreen$lambda$8(requestId, documentId, modifier3, formDetailViewModel3, onFinish, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return FormDetailScreen$lambda$8;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailScreen$lambda$5$lambda$4(FormDetailViewModel formDetailViewModel, boolean z) {
        formDetailViewModel.onIntent(new FormDetailStateIntent.OnUserAcceptForm(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailScreen$lambda$7$lambda$6(FormDetailViewModel formDetailViewModel, String str) {
        formDetailViewModel.onIntent(new FormDetailStateIntent.OnDownload(str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailScreen$lambda$3$lambda$2(FormDetailViewModel formDetailViewModel, String str) {
        formDetailViewModel.onIntent(new FormDetailStateIntent.SubmitForm(str));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v23 */
    public static final void FormDetailLayout(Modifier modifier, final FormDetailState state, final Function0<Unit> onMoveOn, final Function1<? super Boolean, Unit> onFormCheckChange, final Function0<Unit> onDownloadClick, Composer composer, final int i, final int i2) {
        int i3;
        Object obj;
        ?? r15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onMoveOn, "onMoveOn");
        Intrinsics.checkNotNullParameter(onFormCheckChange, "onFormCheckChange");
        Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
        Composer startRestartGroup = composer.startRestartGroup(-516497905);
        ComposerKt.sourceInformation(startRestartGroup, "C(FormDetailLayout)N(modifier,state,onMoveOn,onFormCheckChange,onDownloadClick)80@3708L7,81@3747L7,82@3779L94:FormDetailScreen.kt#emzlzl");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onMoveOn) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onFormCheckChange) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onDownloadClick) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            Modifier modifier2 = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-516497905, i3, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailLayout (FormDetailScreen.kt:79)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume2;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1861729133, "CC(remember):FormDetailScreen.kt#9igjgp");
            boolean z = (i3 & b.p) == 32 || ((i3 & 64) != 0 && startRestartGroup.changed(state));
            Object rememberedValue = startRestartGroup.rememberedValue();
            int i5 = i3;
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                FormDetailState.FormState formState = state instanceof FormDetailState.FormState ? (FormDetailState.FormState) state : null;
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(formState != null ? formState.isAccepted() : false), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean z2 = state instanceof FormDetailState.FormState;
            FormDetailState.FormState formState2 = z2 ? (FormDetailState.FormState) state : null;
            File downloadPdf = formState2 != null ? formState2.getDownloadPdf() : null;
            if (downloadPdf == null) {
                startRestartGroup.startReplaceGroup(1879180610);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(1879180611);
                ComposerKt.sourceInformation(startRestartGroup, "*85@3974L95,85@3953L116");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1755506555, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(downloadPdf);
                FormDetailScreenKt$FormDetailLayout$1$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new FormDetailScreenKt$FormDetailLayout$1$1$1(context, downloadPdf, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(downloadPdf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                Unit unit = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(state, FormDetailState.Error.INSTANCE)) {
                if (!z2) {
                    startRestartGroup.startReplaceGroup(1861743857);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(1861764187);
                ComposerKt.sourceInformation(startRestartGroup, "102@4737L4492");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                Alignment.Horizontal start = Alignment.INSTANCE.getStart();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier3 = modifier2;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), start, startRestartGroup, 48);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1308648889, "C106@4938L21,103@4822L3092,162@7994L6,162@8026L1193,162@7927L1292:FormDetailScreen.kt#emzlzl");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, PaddingKt.m1221padding3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1125637892, "C110@5152L10,110@5190L6,110@5072L144,111@5233L9,112@5342L10,112@5383L6,112@5259L154,113@5430L10,114@5457L714,126@6188L9,128@6231L1202,152@7451L65,153@7533L10,157@7795L87,154@7560L340:FormDetailScreen.kt#emzlzl");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13653getDocumentW8benFlowTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH4(), startRestartGroup, 0, 0, 65530);
                SpacersKt.Spacer8(startRestartGroup, 0);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13652getDocumentW8benFlowSubtitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
                SpacersKt.Spacer24(startRestartGroup, 0);
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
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
                Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -490541982, "C115@5631L306,122@5959L194:FormDetailScreen.kt#emzlzl");
                modifier = modifier3;
                LinkSimpleKt.m12065LinkSimple64BRcE(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13644getDocumentW8benFlowSignDownloadJxLJQgU(), new MfSParam[0]), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0, null, null, null, new ButtonIcon.Left(HugeIcons.INSTANCE.getIcon("download-square-02")), false, onDownloadClick, startRestartGroup, (ButtonIcon.Left.$stable << 18) | ((i5 << 12) & 234881024), 188);
                AnimatedVisibilityKt.AnimatedVisibility(rowScopeInstance, ((FormDetailState.FormState) state).getDocumentIsRequest(), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableSingletons$FormDetailScreenKt.INSTANCE.m19555getLambda$448984177$app_playStoreRelease(), startRestartGroup, 1572870, 30);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SpacersKt.Spacer8(startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -656390299, "CC(remember):FormDetailScreen.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13645getDocumentW8benFlowSignInformation1JxLJQgU(), new MfSParam[0]));
                    sb.append(StringUtils.LF);
                    r15 = 1;
                    List listOf = CollectionsKt.listOf((Object[]) new MfSSmithersKey[]{MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13646getDocumentW8benFlowSignInformation2JxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13647getDocumentW8benFlowSignInformation3JxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13648getDocumentW8benFlowSignInformation4JxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13649getDocumentW8benFlowSignInformation5JxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13650getDocumentW8benFlowSignInformation6JxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13651getDocumentW8benFlowSignInformation7JxLJQgU())});
                    int i6 = 0;
                    for (Object obj2 : listOf) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String m12710unboximpl = ((MfSSmithersKey) obj2).m12710unboximpl();
                        if (i6 != CollectionsKt.getLastIndex(listOf)) {
                            sb.append("• ");
                        }
                        sb.append(smithersContext.mo10998smithersCeaDx_A(m12710unboximpl, new MfSParam[0]));
                        sb.append(StringUtils.LF);
                        i6 = i7;
                    }
                    obj = null;
                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(sb.toString(), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                } else {
                    obj = null;
                    r15 = 1;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                FormSection(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r15, obj), 0, FormDetailLayout$lambda$26$lambda$23$lambda$20((MutableState) rememberedValue3), startRestartGroup, 6, 2);
                SpacersKt.Spacer16(startRestartGroup, 0);
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13643getDocumentW8benFlowSignCheckboxJxLJQgU(), new MfSParam[0]);
                CheckboxState checkboxState = FormDetailLayout$lambda$10(mutableState) ? CheckboxState.Filled : CheckboxState.Empty;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -656341366, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState) | ((i5 & 7168) == 2048 ? r15 : false);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FormDetailLayout$lambda$26$lambda$23$lambda$22$lambda$21;
                            FormDetailLayout$lambda$26$lambda$23$lambda$22$lambda$21 = FormDetailScreenKt.FormDetailLayout$lambda$26$lambda$23$lambda$22$lambda$21(Function1.this, mutableState);
                            return FormDetailLayout$lambda$26$lambda$23$lambda$22$lambda$21;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TickersKt.CheckboxMarkdown(mo10998smithersCeaDx_A, (Function0) rememberedValue4, null, false, null, null, checkboxState, startRestartGroup, 0, 60);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SurfaceKt.m2553SurfaceFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r15, obj), null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-50161127, r15, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit FormDetailLayout$lambda$26$lambda$25;
                        FormDetailLayout$lambda$26$lambda$25 = FormDetailScreenKt.FormDetailLayout$lambda$26$lambda$25(SmithersContext.this, onMoveOn, mutableState, (Composer) obj3, ((Integer) obj4).intValue());
                        return FormDetailLayout$lambda$26$lambda$25;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1572870, 58);
                startRestartGroup = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(1879390109);
                ComposerKt.sourceInformation(startRestartGroup, "91@4129L566");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, null);
                Alignment.Horizontal start2 = Alignment.INSTANCE.getStart();
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(center, start2, startRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor4);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl4 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl4, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                }
                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1413038687, "C97@4625L28,92@4255L430:FormDetailScreen.kt#emzlzl");
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -876854448, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean z3 = (i5 & 57344) == 16384;
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (z3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FormDetailLayout$lambda$15$lambda$14$lambda$13;
                            FormDetailLayout$lambda$15$lambda$14$lambda$13 = FormDetailScreenKt.FormDetailLayout$lambda$15$lambda$14$lambda$13(Function0.this);
                            return FormDetailLayout$lambda$15$lambda$14$lambda$13;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, (Function0) rememberedValue5, 1, null), null, 0, startRestartGroup, EmptyStateData.Error.$stable, 6);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endReplaceGroup();
                modifier = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier4 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit FormDetailLayout$lambda$27;
                    FormDetailLayout$lambda$27 = FormDetailScreenKt.FormDetailLayout$lambda$27(Modifier.this, state, onMoveOn, onFormCheckChange, onDownloadClick, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    return FormDetailLayout$lambda$27;
                }
            });
        }
    }

    private static final boolean FormDetailLayout$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailLayout$lambda$15$lambda$14$lambda$13(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final String FormDetailLayout$lambda$26$lambda$23$lambda$20(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailLayout$lambda$26$lambda$23$lambda$22$lambda$21(Function1 function1, MutableState mutableState) {
        function1.invoke(Boolean.valueOf(!FormDetailLayout$lambda$10(mutableState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormDetailLayout$lambda$26$lambda$25(SmithersContext smithersContext, Function0 function0, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C163@8044L1161:FormDetailScreen.kt#emzlzl");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-50161127, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailLayout.<anonymous>.<anonymous> (FormDetailScreen.kt:163)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -123275047, "C164@8156L43,165@8220L437,179@9023L10,180@9088L6,174@8678L509:FormDetailScreen.kt#emzlzl");
            DividerKt.m2371DivideroMI9zvI(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0.0f, 0.0f, composer, 6, 14);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13635getDocumentW8benFlowCtaConfirmJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, FormDetailLayout$lambda$10(mutableState), false, function0, composer, ButtonSimpleStyle.Primary.$stable << 6, 184);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13638getDocumentW8benFlowDisclaimerJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 2, null), 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65016);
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void FormSection(Modifier modifier, int i, final String str, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        final Modifier modifier3;
        final int i6;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(1369903606);
        ComposerKt.sourceInformation(startRestartGroup, "C(FormSection)N(modifier,maxLines,value)191@9379L25,191@9362L42,192@9432L34,196@9606L7,197@9730L24,203@9879L823,199@9765L937:FormDetailScreen.kt#emzlzl");
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 = i;
            i4 |= startRestartGroup.changed(i5) ? 32 : 16;
            if ((i2 & 384) == 0) {
                i4 |= startRestartGroup.changed(str) ? 256 : 128;
            }
            if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                i6 = i5;
            } else {
                Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                int i9 = i8 != 0 ? 5 : i5;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1369903606, i4, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormSection (FormDetailScreen.kt:190)");
                }
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2077590001, "CC(remember):FormDetailScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState FormSection$lambda$29$lambda$28;
                            FormSection$lambda$29$lambda$28 = FormDetailScreenKt.FormSection$lambda$29$lambda$28();
                            return FormSection$lambda$29$lambda$28;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2077588296, "CC(remember):FormDetailScreen.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState2 = (MutableState) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                int i10 = FormSection$lambda$30(mutableState) ? Integer.MAX_VALUE : i9;
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(FormSection$lambda$30(mutableState) ? MfSSmithersKey.INSTANCE.m13909getGenericCtaReadLessJxLJQgU() : MfSSmithersKey.INSTANCE.m13910getGenericCtaReadMoreJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2077578770, "CC(remember):FormDetailScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FormSection$lambda$36$lambda$35;
                            FormSection$lambda$36$lambda$35 = FormDetailScreenKt.FormSection$lambda$36$lambda$35(MutableState.this);
                            return FormSection$lambda$36$lambda$35;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final LinkSimpleModel linkSimpleModel = new LinkSimpleModel(mo10998smithersCeaDx_A, false, false, null, null, (Function0) rememberedValue3, 30, null);
                final int i11 = i10;
                int i12 = (i4 & 14) | 27696;
                Modifier modifier4 = companion;
                SimpleCardWithHeaderKt.SimpleCardSectionWithLink(modifier4, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1481602070, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FormSection$lambda$40;
                        FormSection$lambda$40 = FormDetailScreenKt.FormSection$lambda$40(str, i11, linkSimpleModel, mutableState2, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return FormSection$lambda$40;
                    }
                }, startRestartGroup, 54), startRestartGroup, i12, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i6 = i9;
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FormSection$lambda$41;
                        FormSection$lambda$41 = FormDetailScreenKt.FormSection$lambda$41(Modifier.this, i6, str, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return FormSection$lambda$41;
                    }
                });
                return;
            }
            return;
        }
        i5 = i;
        if ((i2 & 384) == 0) {
        }
        if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FormSection$lambda$29$lambda$28() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean FormSection$lambda$30(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FormSection$lambda$31(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FormSection$lambda$33(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FormSection$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormSection$lambda$36$lambda$35(MutableState mutableState) {
        FormSection$lambda$31(mutableState, !FormSection$lambda$30(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormSection$lambda$40(String str, int i, LinkSimpleModel linkSimpleModel, final MutableState mutableState, MutableState mutableState2, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C204@9889L807:FormDetailScreen.kt#emzlzl");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1481602070, i2, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormSection.<anonymous> (FormDetailScreen.kt:204)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -729078808, "C215@10341L6,216@10411L10,217@10460L112,211@10167L419:FormDetailScreen.kt#emzlzl");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long m12679getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU();
            TextStyle body1 = MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1();
            ComposerKt.sourceInformationMarkerStart(composer, -1824625020, "CC(remember):FormDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit FormSection$lambda$40$lambda$39$lambda$38$lambda$37;
                        FormSection$lambda$40$lambda$39$lambda$38$lambda$37 = FormDetailScreenKt.FormSection$lambda$40$lambda$39$lambda$38$lambda$37(MutableState.this, (TextLayoutResult) obj);
                        return FormSection$lambda$40$lambda$39$lambda$38$lambda$37;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(str, fillMaxWidth$default2, m12679getRegular0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, i, 0, (Function1<? super TextLayoutResult, Unit>) rememberedValue, body1, composer, 48, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24568);
            if (FormSection$lambda$33(mutableState) || FormSection$lambda$30(mutableState2)) {
                composer.startReplaceGroup(-728630983);
                ComposerKt.sourceInformation(composer, "223@10651L21");
                LinkSimpleKt.m12066LinkSimpleD30ufTU(linkSimpleModel, null, 0, null, null, composer, 0, 30);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-739181554);
                composer.endReplaceGroup();
            }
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
    public static final Unit FormSection$lambda$40$lambda$39$lambda$38$lambda$37(MutableState mutableState, TextLayoutResult textLayoutResult) {
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        FormSection$lambda$34(mutableState, textLayoutResult.getDidOverflowHeight());
        return Unit.INSTANCE;
    }

    private static final void PreviewFormDetailLayoutLight(@PreviewParameter(provider = FormDetailStateProvider.class) final FormDetailState formDetailState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-850117319);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewFormDetailLayoutLight)N(state)232@10927L226,232@10912L241:FormDetailScreen.kt#emzlzl");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(formDetailState) : startRestartGroup.changedInstance(formDetailState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-850117319, i2, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.PreviewFormDetailLayoutLight (FormDetailScreen.kt:231)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1837558347, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFormDetailLayoutLight$lambda$49;
                    PreviewFormDetailLayoutLight$lambda$49 = FormDetailScreenKt.PreviewFormDetailLayoutLight$lambda$49(FormDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFormDetailLayoutLight$lambda$49;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFormDetailLayoutLight$lambda$50;
                    PreviewFormDetailLayoutLight$lambda$50 = FormDetailScreenKt.PreviewFormDetailLayoutLight$lambda$50(FormDetailState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFormDetailLayoutLight$lambda$50;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutLight$lambda$49(final FormDetailState formDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C233@10953L194,233@10937L210:FormDetailScreen.kt#emzlzl");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1837558347, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.PreviewFormDetailLayoutLight.<anonymous> (FormDetailScreen.kt:233)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1340558485, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFormDetailLayoutLight$lambda$49$lambda$48;
                    PreviewFormDetailLayoutLight$lambda$49$lambda$48 = FormDetailScreenKt.PreviewFormDetailLayoutLight$lambda$49$lambda$48(FormDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFormDetailLayoutLight$lambda$49$lambda$48;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutLight$lambda$49$lambda$48(FormDetailState formDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C236@11043L2,237@11083L2,238@11121L2,234@10967L170:FormDetailScreen.kt#emzlzl");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1340558485, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.PreviewFormDetailLayoutLight.<anonymous>.<anonymous> (FormDetailScreen.kt:234)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -213481833, "CC(remember):FormDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -213480553, "CC(remember):FormDetailScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewFormDetailLayoutLight$lambda$49$lambda$48$lambda$45$lambda$44;
                        PreviewFormDetailLayoutLight$lambda$49$lambda$48$lambda$45$lambda$44 = FormDetailScreenKt.PreviewFormDetailLayoutLight$lambda$49$lambda$48$lambda$45$lambda$44(((Boolean) obj).booleanValue());
                        return PreviewFormDetailLayoutLight$lambda$49$lambda$48$lambda$45$lambda$44;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -213479337, "CC(remember):FormDetailScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormDetailLayout(null, formDetailState, function0, function1, (Function0) rememberedValue3, composer, 28032, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutLight$lambda$49$lambda$48$lambda$45$lambda$44(boolean z) {
        return Unit.INSTANCE;
    }

    private static final void PreviewFormDetailLayoutDark(@PreviewParameter(provider = FormDetailStateProvider.class) final FormDetailState formDetailState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1975079083);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewFormDetailLayoutDark)N(state)247@11378L226,247@11363L241:FormDetailScreen.kt#emzlzl");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(formDetailState) : startRestartGroup.changedInstance(formDetailState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1975079083, i2, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.PreviewFormDetailLayoutDark (FormDetailScreen.kt:246)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1936099153, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFormDetailLayoutDark$lambda$58;
                    PreviewFormDetailLayoutDark$lambda$58 = FormDetailScreenKt.PreviewFormDetailLayoutDark$lambda$58(FormDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFormDetailLayoutDark$lambda$58;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFormDetailLayoutDark$lambda$59;
                    PreviewFormDetailLayoutDark$lambda$59 = FormDetailScreenKt.PreviewFormDetailLayoutDark$lambda$59(FormDetailState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFormDetailLayoutDark$lambda$59;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutDark$lambda$58(final FormDetailState formDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C248@11404L194,248@11388L210:FormDetailScreen.kt#emzlzl");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1936099153, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.PreviewFormDetailLayoutDark.<anonymous> (FormDetailScreen.kt:248)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(521725391, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFormDetailLayoutDark$lambda$58$lambda$57;
                    PreviewFormDetailLayoutDark$lambda$58$lambda$57 = FormDetailScreenKt.PreviewFormDetailLayoutDark$lambda$58$lambda$57(FormDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFormDetailLayoutDark$lambda$58$lambda$57;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutDark$lambda$58$lambda$57(FormDetailState formDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C251@11494L2,252@11534L2,253@11572L2,249@11418L170:FormDetailScreen.kt#emzlzl");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(521725391, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.PreviewFormDetailLayoutDark.<anonymous>.<anonymous> (FormDetailScreen.kt:249)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1133069999, "CC(remember):FormDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1133068719, "CC(remember):FormDetailScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewFormDetailLayoutDark$lambda$58$lambda$57$lambda$54$lambda$53;
                        PreviewFormDetailLayoutDark$lambda$58$lambda$57$lambda$54$lambda$53 = FormDetailScreenKt.PreviewFormDetailLayoutDark$lambda$58$lambda$57$lambda$54$lambda$53(((Boolean) obj).booleanValue());
                        return PreviewFormDetailLayoutDark$lambda$58$lambda$57$lambda$54$lambda$53;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1133067503, "CC(remember):FormDetailScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormDetailLayout(null, formDetailState, function0, function1, (Function0) rememberedValue3, composer, 28032, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormDetailLayoutDark$lambda$58$lambda$57$lambda$54$lambda$53(boolean z) {
        return Unit.INSTANCE;
    }

    private static final FormDetailState FormDetailScreen$lambda$0(State<? extends FormDetailState> state) {
        return state.getValue();
    }
}
