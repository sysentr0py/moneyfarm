package com.moneyfarm.sections.pension.add.screens;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.DividerKt;
import androidx.compose.material.ProgressIndicatorKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.Firebase;
import com.google.firebase.crashlytics.FirebaseCrashlyticsKt;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.SignaturePadKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ReviewScreen.kt */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a¦\u0001\u0010\u0000\u001a\u00020\u00012A\u0010\u0002\u001a=\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u00032!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\f2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000eH\u0001¢\u0006\u0002\u0010\u0013\u001a\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u0016H\u0002\u001a\u001d\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u001a\u001aI\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010!\u001a)\u0010\"\u001a\u00020\u00012\b\b\u0002\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020'H\u0007¢\u0006\u0002\u0010(¨\u0006)²\u0006\n\u0010*\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u008a\u0084\u0002²\u0006\f\u00100\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002"}, d2 = {"ReviewScreen", "", "showBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "canCloseBottomSheet", "", "canClose", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "showTransferInfoItem", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;ZLandroidx/compose/runtime/Composer;I)V", "getBitmap", "Landroid/graphics/Bitmap;", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "FctDataRow", "title", "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ConfirmationBottomSheet", "message", "ctaText", "secondaryCtaText", "cta", "secondaryCta", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InfoItem", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "label", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "working", "termsAccepted", "showAlert", "requests", "", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "signature"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ReviewScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmationBottomSheet$lambda$65(String str, String str2, String str3, String str4, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        ConfirmationBottomSheet(str, str2, str3, str4, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FctDataRow$lambda$60(String str, String str2, int i, Composer composer, int i2) {
        FctDataRow(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoItem$lambda$67(IIcon iIcon, String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InfoItem(iIcon, str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$59(Function2 function2, Function1 function1, Function1 function12, AddPensionViewModel addPensionViewModel, boolean z, int i, Composer composer, int i2) {
        ReviewScreen(function2, function1, function12, addPensionViewModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ReviewScreen(final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, final Function1<? super Boolean, Unit> canCloseBottomSheet, final AddPensionViewModel viewModel, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final MutableState mutableState;
        Object obj;
        String str;
        float f;
        MutableState mutableState2;
        MutableState mutableState3;
        AddPensionViewModel addPensionViewModel;
        MutableState mutableState4;
        MutableState mutableState5;
        String str2;
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Intrinsics.checkNotNullParameter(canCloseBottomSheet, "canCloseBottomSheet");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(258811434);
        ComposerKt.sourceInformation(startRestartGroup, "C(ReviewScreen)N(showBottomSheet,hideBottomSheet,canCloseBottomSheet,viewModel,showTransferInfoItem)79@3578L7,80@3619L7,81@3684L25,81@3667L42,82@3752L25,82@3735L42,83@3816L25,83@3799L42,84@3888L16,85@3943L46,85@3926L63,87@4021L113,87@3995L139,99@4345L19572,93@4140L19777,526@24270L548,526@24249L569:ReviewScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(showBottomSheet) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(hideBottomSheet) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(canCloseBottomSheet) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(z) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(258811434, i2, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen (ReviewScreen.kt:78)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            final ComponentActivity componentActivity = (ComponentActivity) consume2;
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -390301661, "CC(remember):ReviewScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState ReviewScreen$lambda$1$lambda$0;
                        ReviewScreen$lambda$1$lambda$0 = ReviewScreenKt.ReviewScreen$lambda$1$lambda$0();
                        return ReviewScreen$lambda$1$lambda$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -390299485, "CC(remember):ReviewScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState ReviewScreen$lambda$5$lambda$4;
                        ReviewScreen$lambda$5$lambda$4 = ReviewScreenKt.ReviewScreen$lambda$5$lambda$4();
                        return ReviewScreen$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 48);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -390297437, "CC(remember):ReviewScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState ReviewScreen$lambda$9$lambda$8;
                        ReviewScreen$lambda$9$lambda$8 = ReviewScreenKt.ReviewScreen$lambda$9$lambda$8();
                        return ReviewScreen$lambda$9$lambda$8;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) rememberedValue3, startRestartGroup, 48);
            final State collectAsState = SnapshotStateKt.collectAsState(viewModel.m19999getCurrentRequests(), null, startRestartGroup, 0, 1);
            Object[] objArr4 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -390293352, "CC(remember):ReviewScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState ReviewScreen$lambda$14$lambda$13;
                        ReviewScreen$lambda$14$lambda$13 = ReviewScreenKt.ReviewScreen$lambda$14$lambda$13();
                        return ReviewScreen$lambda$14$lambda$13;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MutableState mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) rememberedValue4, startRestartGroup, 48);
            UserSignatureEntity ReviewScreen$lambda$15 = ReviewScreen$lambda$15(mutableState9);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -390290789, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(mutableState9) | startRestartGroup.changedInstance(viewModel);
            ReviewScreenKt$ReviewScreen$1$1 rememberedValue5 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new ReviewScreenKt$ReviewScreen$1$1(viewModel, mutableState9, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(ReviewScreen$lambda$15, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, startRestartGroup, 0);
            Modifier testTag = TestTagKt.testTag(PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), "list");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -390260962, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changed(collectAsState) | ((i2 & 14) == 4) | startRestartGroup.changed(mutableState6) | startRestartGroup.changedInstance(viewModel) | ((i2 & b.p) == 32) | startRestartGroup.changed(mutableState9) | ((i2 & 896) == 256) | startRestartGroup.changedInstance(componentActivity) | startRestartGroup.changed(mutableState7) | startRestartGroup.changed(mutableState8) | ((57344 & i2) == 16384);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState9;
                str = "CC(remember):ReviewScreen.kt#9igjgp";
                f = 0.0f;
                obj = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit ReviewScreen$lambda$55$lambda$54;
                        ReviewScreen$lambda$55$lambda$54 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54(SmithersContext.this, collectAsState, showBottomSheet, mutableState6, viewModel, hideBottomSheet, mutableState, canCloseBottomSheet, componentActivity, mutableState7, mutableState8, z, (LazyListScope) obj2);
                        return ReviewScreen$lambda$55$lambda$54;
                    }
                };
                mutableState2 = mutableState6;
                mutableState3 = mutableState8;
                addPensionViewModel = viewModel;
                startRestartGroup.updateRememberedValue(obj);
            } else {
                obj = rememberedValue6;
                mutableState2 = mutableState6;
                str = "CC(remember):ReviewScreen.kt#9igjgp";
                mutableState3 = mutableState8;
                f = 0.0f;
                mutableState = mutableState9;
                addPensionViewModel = viewModel;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(testTag, null, null, false, null, null, null, false, null, (Function1) obj, startRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            composer2 = startRestartGroup;
            if (!ReviewScreen$lambda$2(mutableState2)) {
                mutableState4 = mutableState3;
                mutableState5 = mutableState;
                str2 = str;
                composer2.startReplaceGroup(781894104);
            } else {
                composer2.startReplaceGroup(805649125);
                ComposerKt.sourceInformation(composer2, "517@24050L3,514@23946L291");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, f, 1, null);
                Unit unit = Unit.INSTANCE;
                str2 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, -389649971, str2);
                ReviewScreenKt$ReviewScreen$3$1 rememberedValue7 = composer2.rememberedValue();
                if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$3$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(fillMaxSize$default, unit, (PointerInputEventHandler) rememberedValue7);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, pointerInput);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1478601524, "C520@24127L100:ReviewScreen.kt#ig31en");
                Modifier align = boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter());
                mutableState4 = mutableState3;
                mutableState5 = mutableState;
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(align, 0L, 0.0f, 0L, 0, composer2, 0, 30);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -389642386, str2);
            boolean changedInstance2 = composer2.changedInstance(addPensionViewModel) | composer2.changed(mutableState2) | composer2.changed(mutableState4) | composer2.changed(mutableState5);
            ReviewScreenKt$ReviewScreen$5$1 rememberedValue8 = composer2.rememberedValue();
            if (changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new ReviewScreenKt$ReviewScreen$5$1(addPensionViewModel, mutableState2, mutableState4, mutableState5, null);
                composer2.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit ReviewScreen$lambda$59;
                    ReviewScreen$lambda$59 = ReviewScreenKt.ReviewScreen$lambda$59(Function2.this, hideBottomSheet, canCloseBottomSheet, viewModel, z, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return ReviewScreen$lambda$59;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ReviewScreen$lambda$1$lambda$0() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean ReviewScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReviewScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ReviewScreen$lambda$5$lambda$4() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean ReviewScreen$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ReviewScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ReviewScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReviewScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ReviewScreen$lambda$9$lambda$8() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        return mutableStateOf$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ReviewScreen$lambda$14$lambda$13() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        return mutableStateOf$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserSignatureEntity ReviewScreen$lambda$15(MutableState<UserSignatureEntity> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54(final SmithersContext smithersContext, State state, final Function2 function2, final MutableState mutableState, final AddPensionViewModel addPensionViewModel, final Function1 function1, final MutableState mutableState2, final Function1 function12, final ComponentActivity componentActivity, final MutableState mutableState3, MutableState mutableState4, final boolean z, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-560082625, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$18;
                ReviewScreen$lambda$55$lambda$54$lambda$18 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$18(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$18;
            }
        }), 3, null);
        final List<FindCheckTransferEntity> ReviewScreen$lambda$12 = ReviewScreen$lambda$12(state);
        final Function2 function22 = new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Object ReviewScreen$lambda$55$lambda$54$lambda$19;
                ReviewScreen$lambda$55$lambda$54$lambda$19 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$19(((Integer) obj).intValue(), (FindCheckTransferEntity) obj2);
                return ReviewScreen$lambda$55$lambda$54$lambda$19;
            }
        };
        LazyColumn.items(ReviewScreen$lambda$12.size(), new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$lambda$55$lambda$54$$inlined$itemsIndexed$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function2.this.invoke(Integer.valueOf(i), ReviewScreen$lambda$12.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$lambda$55$lambda$54$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                ReviewScreen$lambda$12.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$lambda$55$lambda$54$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, final int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final FindCheckTransferEntity findCheckTransferEntity = (FindCheckTransferEntity) ReviewScreen$lambda$12.get(i);
                composer.startReplaceGroup(1342697872);
                ComposerKt.sourceInformation(composer, "CN(index,request)*130@5657L8088,126@5514L8231,274@13758L9:ReviewScreen.kt#ig31en");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                CardBorder.Default r12 = CardBorder.Default.INSTANCE;
                final SmithersContext smithersContext2 = smithersContext;
                final Function2 function23 = function2;
                final MutableState mutableState5 = mutableState;
                final AddPensionViewModel addPensionViewModel2 = addPensionViewModel;
                final Function1 function13 = function1;
                CardSimpleKt.CardSimple(fillMaxWidth$default, r12, null, ComposableLambdaKt.rememberComposableLambda(-590977564, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        SmithersContext smithersContext3;
                        MutableState<Boolean> mutableState6;
                        AddPensionViewModel addPensionViewModel3;
                        Function1<String, Unit> function14;
                        String str;
                        String m13916getGenericNoJxLJQgU;
                        ComposerKt.sourceInformation(composer2, "C131@5675L8056:ReviewScreen.kt#ig31en");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-590977564, i4, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:131)");
                        }
                        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
                        final FindCheckTransferEntity findCheckTransferEntity2 = FindCheckTransferEntity.this;
                        final SmithersContext smithersContext4 = smithersContext2;
                        int i5 = i;
                        final Function2<String, Function2<? super Composer, ? super Integer, Unit>, Unit> function24 = function23;
                        final MutableState<Boolean> mutableState7 = mutableState5;
                        final AddPensionViewModel addPensionViewModel4 = addPensionViewModel2;
                        final Function1<String, Unit> function15 = function13;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
                        Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1677444738, "C136@5854L4272,262@13176L537:ReviewScreen.kt#ig31en");
                        Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1225paddingqDBjuR0$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                        Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                        }
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -892831532, "C146@6454L10,147@6520L6,142@6131L440,152@6761L1432,173@8359L6,149@6596L1823,176@8510L1372,197@10044L6,175@8444L1660:ReviewScreen.kt#ig31en");
                        TextKt.m2626Text4IGK_g(smithersContext4.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14672x5498f36d(), new MfSParam(MfSParam.Key.Value.INSTANCE, String.valueOf(i5 + 1))), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH6(), composer2, 0, 0, 65528);
                        Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 11, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 248311266, "CC(remember):ReviewScreen.kt#9igjgp");
                        boolean changedInstance = composer2.changedInstance(findCheckTransferEntity2) | composer2.changed(function24) | composer2.changedInstance(smithersContext4) | composer2.changed(mutableState7) | composer2.changedInstance(addPensionViewModel4) | composer2.changed(function15);
                        Object rememberedValue = composer2.rememberedValue();
                        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            smithersContext3 = smithersContext4;
                            mutableState6 = mutableState7;
                            addPensionViewModel3 = addPensionViewModel4;
                            function14 = function15;
                            rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    final String str2 = "edit_" + FindCheckTransferEntity.this.getId();
                                    Function2<String, Function2<? super Composer, ? super Integer, Unit>, Unit> function25 = function24;
                                    final SmithersContext smithersContext5 = smithersContext4;
                                    final MutableState<Boolean> mutableState8 = mutableState7;
                                    final AddPensionViewModel addPensionViewModel5 = addPensionViewModel4;
                                    final FindCheckTransferEntity findCheckTransferEntity3 = FindCheckTransferEntity.this;
                                    final Function1<String, Unit> function16 = function15;
                                    function25.invoke(str2, ComposableLambdaKt.composableLambdaInstance(-2012794913, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$1$1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i6) {
                                            ComposerKt.sourceInformation(composer3, "C160@7583L309,165@7953L126,155@6949L1172:ReviewScreen.kt#ig31en");
                                            if (!composer3.shouldExecute((i6 & 3) != 2, i6 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-2012794913, i6, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:155)");
                                            }
                                            String mo10998smithersCeaDx_A = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14650getPensionTransferFindCheckTransferPageReviewEditTitleJxLJQgU(), new MfSParam[0]);
                                            String mo10998smithersCeaDx_A2 = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14649x280d877d(), new MfSParam[0]);
                                            String mo10998smithersCeaDx_A3 = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14648x92086a1e(), new MfSParam[0]);
                                            String mo10998smithersCeaDx_A4 = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14647xa5117c68(), new MfSParam[0]);
                                            ComposerKt.sourceInformationMarkerStart(composer3, -1560606252, "CC(remember):ReviewScreen.kt#9igjgp");
                                            boolean changed = composer3.changed(mutableState8) | composer3.changedInstance(addPensionViewModel5) | composer3.changedInstance(findCheckTransferEntity3) | composer3.changed(function16) | composer3.changed(str2);
                                            final AddPensionViewModel addPensionViewModel6 = addPensionViewModel5;
                                            final FindCheckTransferEntity findCheckTransferEntity4 = findCheckTransferEntity3;
                                            final Function1<String, Unit> function17 = function16;
                                            final String str3 = str2;
                                            final MutableState<Boolean> mutableState9 = mutableState8;
                                            Object rememberedValue2 = composer3.rememberedValue();
                                            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$1$1$1$1$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        ReviewScreenKt.ReviewScreen$lambda$3(mutableState9, true);
                                                        AddPensionViewModel addPensionViewModel7 = AddPensionViewModel.this;
                                                        String uuid = findCheckTransferEntity4.getId().toString();
                                                        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                                                        addPensionViewModel7.onIntent(new AddPensionIntent.EditRequest(uuid));
                                                        function17.invoke(str3);
                                                    }
                                                };
                                                composer3.updateRememberedValue(rememberedValue2);
                                            }
                                            Function0 function0 = (Function0) rememberedValue2;
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ComposerKt.sourceInformationMarkerStart(composer3, -1560594595, "CC(remember):ReviewScreen.kt#9igjgp");
                                            boolean changed2 = composer3.changed(function16) | composer3.changed(str2);
                                            final Function1<String, Unit> function18 = function16;
                                            final String str4 = str2;
                                            Object rememberedValue3 = composer3.rememberedValue();
                                            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$1$1$1$2$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        function18.invoke(str4);
                                                    }
                                                };
                                                composer3.updateRememberedValue(rememberedValue3);
                                            }
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ReviewScreenKt.ConfirmationBottomSheet(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, function0, (Function0) rememberedValue3, composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }));
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue);
                        } else {
                            smithersContext3 = smithersContext4;
                            mutableState6 = mutableState7;
                            addPensionViewModel3 = addPensionViewModel4;
                            function14 = function15;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        final SmithersContext smithersContext5 = smithersContext3;
                        final AddPensionViewModel addPensionViewModel5 = addPensionViewModel3;
                        final MutableState<Boolean> mutableState8 = mutableState6;
                        final Function1<String, Unit> function16 = function14;
                        UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("pencil-edit-02"), null, ClickableKt.m687clickableoSLSa3U$default(m1225paddingqDBjuR0$default2, false, null, null, null, (Function0) rememberedValue, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer2, HugeIcons.$stable | 48, 48);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 248367174, "CC(remember):ReviewScreen.kt#9igjgp");
                        boolean changedInstance2 = composer2.changedInstance(findCheckTransferEntity2) | composer2.changed(function24) | composer2.changedInstance(smithersContext5) | composer2.changed(mutableState8) | composer2.changedInstance(addPensionViewModel5) | composer2.changed(function16);
                        Object rememberedValue2 = composer2.rememberedValue();
                        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            Object obj = new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$2$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    final String str2 = "delete_" + FindCheckTransferEntity.this.getId();
                                    Function2<String, Function2<? super Composer, ? super Integer, Unit>, Unit> function25 = function24;
                                    final SmithersContext smithersContext6 = smithersContext5;
                                    final MutableState<Boolean> mutableState9 = mutableState8;
                                    final AddPensionViewModel addPensionViewModel6 = addPensionViewModel5;
                                    final FindCheckTransferEntity findCheckTransferEntity3 = FindCheckTransferEntity.this;
                                    final Function1<String, Unit> function17 = function16;
                                    function25.invoke(str2, ComposableLambdaKt.composableLambdaInstance(1935049058, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$2$1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i6) {
                                            ComposerKt.sourceInformation(composer3, "C184@9310L295,189@9662L118,179@8688L1130:ReviewScreen.kt#ig31en");
                                            if (!composer3.shouldExecute((i6 & 3) != 2, i6 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1935049058, i6, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:179)");
                                            }
                                            String mo10998smithersCeaDx_A = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14646getPensionTransferFindCheckTransferPageReviewDeleteTitleJxLJQgU(), new MfSParam[0]);
                                            String mo10998smithersCeaDx_A2 = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14645x320ba59e(), new MfSParam[0]);
                                            String mo10998smithersCeaDx_A3 = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14644x14f783ff(), new MfSParam[0]);
                                            String mo10998smithersCeaDx_A4 = SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14643xdad72267(), new MfSParam[0]);
                                            ComposerKt.sourceInformationMarkerStart(composer3, -138673015, "CC(remember):ReviewScreen.kt#9igjgp");
                                            boolean changed = composer3.changed(mutableState9) | composer3.changedInstance(addPensionViewModel6) | composer3.changedInstance(findCheckTransferEntity3) | composer3.changed(function17) | composer3.changed(str2);
                                            final AddPensionViewModel addPensionViewModel7 = addPensionViewModel6;
                                            final FindCheckTransferEntity findCheckTransferEntity4 = findCheckTransferEntity3;
                                            final Function1<String, Unit> function18 = function17;
                                            final String str3 = str2;
                                            final MutableState<Boolean> mutableState10 = mutableState9;
                                            Object rememberedValue3 = composer3.rememberedValue();
                                            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$2$1$1$1$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        ReviewScreenKt.ReviewScreen$lambda$3(mutableState10, true);
                                                        AddPensionViewModel addPensionViewModel8 = AddPensionViewModel.this;
                                                        String uuid = findCheckTransferEntity4.getId().toString();
                                                        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                                                        addPensionViewModel8.onIntent(new AddPensionIntent.CancelRequest(uuid));
                                                        function18.invoke(str3);
                                                    }
                                                };
                                                composer3.updateRememberedValue(rememberedValue3);
                                            }
                                            Function0 function0 = (Function0) rememberedValue3;
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ComposerKt.sourceInformationMarkerStart(composer3, -138661928, "CC(remember):ReviewScreen.kt#9igjgp");
                                            boolean changed2 = composer3.changed(function17) | composer3.changed(str2);
                                            final Function1<String, Unit> function19 = function17;
                                            final String str4 = str2;
                                            Object rememberedValue4 = composer3.rememberedValue();
                                            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue4 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$2$1$3$1$1$1$2$1$1$2$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        function19.invoke(str4);
                                                    }
                                                };
                                                composer3.updateRememberedValue(rememberedValue4);
                                            }
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ReviewScreenKt.ConfirmationBottomSheet(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, function0, (Function0) rememberedValue4, composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }));
                                }
                            };
                            smithersContext5 = smithersContext5;
                            rememberedValue2 = (Function0) obj;
                            composer2.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("delete-02"), null, ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue2, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer2, HugeIcons.$stable | 48, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.startReplaceGroup(608431881);
                        ComposerKt.sourceInformation(composer2, "*201@10225L292,205@10542L10");
                        FindCheckTransferEntity.PensionProviderDetails pensionProviderDetails = findCheckTransferEntity2.getPensionProviderDetails();
                        String pensionProvider = pensionProviderDetails != null ? pensionProviderDetails.getPensionProvider() : null;
                        String mo10998smithersCeaDx_A = smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14670x712fe87(), new MfSParam[0]);
                        if (pensionProvider == null) {
                            pensionProvider = smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14695x41997055(), new MfSParam[0]);
                        }
                        ReviewScreenKt.FctDataRow(mo10998smithersCeaDx_A, pensionProvider, composer2, 0);
                        SpacersKt.Spacer16(composer2, 0);
                        Unit unit = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        FindCheckTransferEntity.PensionProviderDetails pensionProviderDetails2 = findCheckTransferEntity2.getPensionProviderDetails();
                        String policyReference = pensionProviderDetails2 != null ? pensionProviderDetails2.getPolicyReference() : null;
                        if (policyReference == null) {
                            composer2.startReplaceGroup(1681962893);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1681962894);
                            ComposerKt.sourceInformation(composer2, "*209@10675L207,213@10907L10");
                            ReviewScreenKt.FctDataRow(smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14671xdabbf427(), new MfSParam[0]), policyReference, composer2, 0);
                            SpacersKt.Spacer16(composer2, 0);
                            Unit unit2 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        FindCheckTransferEntity.PensionProviderDetails pensionProviderDetails3 = findCheckTransferEntity2.getPensionProviderDetails();
                        Double estimatedPensionValue = pensionProviderDetails3 != null ? pensionProviderDetails3.getEstimatedPensionValue() : null;
                        if (estimatedPensionValue == null) {
                            composer2.startReplaceGroup(1682337311);
                            composer2.endReplaceGroup();
                            str = null;
                        } else {
                            composer2.startReplaceGroup(1682337312);
                            ComposerKt.sourceInformation(composer2, "*221@11214L245,225@11484L10");
                            double doubleValue = estimatedPensionValue.doubleValue();
                            str = null;
                            MonetaryValue monetaryValue = new MonetaryValue(smithersContext5.currentPlatform(), 0, 2, null);
                            monetaryValue.setValue(new BigDecimal(doubleValue));
                            ReviewScreenKt.FctDataRow(smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14671xdabbf427(), new MfSParam[0]), monetaryValue.get_formattedValueWithCurrency(), composer2, 0);
                            SpacersKt.Spacer16(composer2, 0);
                            Unit unit4 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit5 = Unit.INSTANCE;
                        }
                        FindCheckTransferEntity.EmployerDetails employerDetails = findCheckTransferEntity2.getEmployerDetails();
                        String employerName = employerDetails != null ? employerDetails.getEmployerName() : str;
                        if (employerName == null) {
                            composer2.startReplaceGroup(1682887096);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1682887097);
                            ComposerKt.sourceInformation(composer2, "*229@11607L196,233@11828L10");
                            ReviewScreenKt.FctDataRow(smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14653x1df0454a(), new MfSParam[0]), employerName, composer2, 0);
                            SpacersKt.Spacer16(composer2, 0);
                            Unit unit6 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit7 = Unit.INSTANCE;
                        }
                        FindCheckTransferEntity.EmployerDetails employerDetails2 = findCheckTransferEntity2.getEmployerDetails();
                        String employmentLocation = employerDetails2 != null ? employerDetails2.getEmploymentLocation() : str;
                        if (employmentLocation == null) {
                            composer2.startReplaceGroup(1683234420);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1683234421);
                            ComposerKt.sourceInformation(composer2, "*237@11957L200,241@12182L10");
                            ReviewScreenKt.FctDataRow(smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14652x3acfabf4(), new MfSParam[0]), employmentLocation, composer2, 0);
                            SpacersKt.Spacer16(composer2, 0);
                            Unit unit8 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit9 = Unit.INSTANCE;
                        }
                        FindCheckTransferEntity.EmployerDetails employerDetails3 = findCheckTransferEntity2.getEmployerDetails();
                        String employmentIndustry = employerDetails3 != null ? employerDetails3.getEmploymentIndustry() : str;
                        if (employmentIndustry == null) {
                            composer2.startReplaceGroup(1683585526);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1683585527);
                            ComposerKt.sourceInformation(composer2, "*245@12311L198,249@12534L10");
                            ReviewScreenKt.FctDataRow(smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14654x8dd254e5(), new MfSParam[0]), employmentIndustry, composer2, 0);
                            SpacersKt.Spacer16(composer2, 0);
                            Unit unit10 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit11 = Unit.INSTANCE;
                        }
                        FindCheckTransferEntity.EmployerDetails employerDetails4 = findCheckTransferEntity2.getEmployerDetails();
                        String employmentStartDate = employerDetails4 != null ? employerDetails4.getEmploymentStartDate() : str;
                        if (employmentStartDate == null) {
                            composer2.startReplaceGroup(1683942987);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1683942988);
                            ComposerKt.sourceInformation(composer2, "*255@12870L227,259@13122L10");
                            LocalDate parse = LocalDate.parse(employmentStartDate, DateTimeFormatter.ISO_DATE);
                            FindCheckTransferEntity.EmployerDetails employerDetails5 = findCheckTransferEntity2.getEmployerDetails();
                            LocalDate parse2 = LocalDate.parse(employerDetails5 != null ? employerDetails5.getEmploymentEndDate() : str, DateTimeFormatter.ISO_DATE);
                            ReviewScreenKt.FctDataRow(smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14635x55801335(), new MfSParam[0]), parse.getYear() + " - " + parse2.getYear(), composer2, 0);
                            SpacersKt.Spacer16(composer2, 0);
                            Unit unit12 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit13 = Unit.INSTANCE;
                        }
                        String mo10998smithersCeaDx_A2 = smithersContext5.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14651xb8b717d(), new MfSParam[0]);
                        if (findCheckTransferEntity2.isEmployerContributing() == FindCheckTransferEntity.EmployerContribution.YES) {
                            m13916getGenericNoJxLJQgU = MfSSmithersKey.INSTANCE.m13926getGenericYesJxLJQgU();
                        } else {
                            m13916getGenericNoJxLJQgU = MfSSmithersKey.INSTANCE.m13916getGenericNoJxLJQgU();
                        }
                        ReviewScreenKt.FctDataRow(mo10998smithersCeaDx_A2, smithersContext5.mo10998smithersCeaDx_A(m13916getGenericNoJxLJQgU, new MfSParam[0]), composer2, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3126, 4);
                SpacersKt.Spacer8(composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1243785162, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$25;
                ReviewScreen$lambda$55$lambda$54$lambda$25 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$25(AddPensionViewModel.this, mutableState, smithersContext, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$25;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1604244873, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$26;
                ReviewScreen$lambda$55$lambda$54$lambda$26 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$26(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$26;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1964704584, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$38;
                ReviewScreen$lambda$55$lambda$54$lambda$38 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$38(MutableState.this, smithersContext, function2, addPensionViewModel, function12, function1, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$38;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1969803001, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$41;
                ReviewScreen$lambda$55$lambda$54$lambda$41 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$41(SmithersContext.this, componentActivity, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$41;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1609343290, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$46;
                ReviewScreen$lambda$55$lambda$54$lambda$46 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$46(SmithersContext.this, mutableState3, addPensionViewModel, componentActivity, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$46;
            }
        }), 3, null);
        if (ReviewScreen$lambda$10(mutableState4)) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1067543718, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ReviewScreen$lambda$55$lambda$54$lambda$47;
                    ReviewScreen$lambda$55$lambda$54$lambda$47 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$47(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ReviewScreen$lambda$55$lambda$54$lambda$47;
                }
            }), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1248883579, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$50;
                ReviewScreen$lambda$55$lambda$54$lambda$50 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$50(SmithersContext.this, mutableState, addPensionViewModel, mutableState3, mutableState2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$50;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(888423868, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$53;
                ReviewScreen$lambda$55$lambda$54$lambda$53 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$53(SmithersContext.this, z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$53;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$18(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C105@4622L10,106@4676L6,101@4374L341,108@4728L309,118@5213L10,119@5267L6,116@5050L349:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-560082625, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:101)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14664x14e3ee2b(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65528);
            AlertKt.Alert(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14661getPensionTransferFindCheckTransferPageReviewHeaderAlertJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), new AlertStyle.Tip(null, 1, null), null, false, composer, (AlertStyle.Tip.$stable << 9) | 6, 48);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14696xad396399(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ReviewScreen$lambda$55$lambda$54$lambda$19(int i, FindCheckTransferEntity request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return request.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$25(final AddPensionViewModel addPensionViewModel, MutableState mutableState, final SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C283@13987L105,287@14152L1085,278@13806L1431,310@15250L10:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1243785162, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:278)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z = !ReviewScreen$lambda$2(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1276626049, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$22$lambda$21;
                        ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$22$lambda$21 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$22$lambda$21(AddPensionViewModel.this);
                        return ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$22$lambda$21;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CardSimpleKt.CardSimple(ClickableKt.m687clickableoSLSa3U$default(fillMaxWidth$default, z, null, null, null, (Function0) rememberedValue, 14, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1276003672, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$24;
                    ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$24 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$24(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$24;
                }
            }, composer, 54), composer, 3120, 4);
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$22$lambda$21(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.AddAnotherFctRequest.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$25$lambda$24(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C288@14170L1053:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1276003672, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:288)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 704637312, "C297@14592L6,298@14685L6,294@14414L331,305@15092L10,306@15158L6,300@14766L439:ReviewScreen.kt#ig31en");
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("plus-sign"), null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 212);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14641xc95a6959(), new MfSParam[0]), RowScope.weight$default(rowScopeInstance, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65528);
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
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$26(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C314@15299L65,320@15649L10,321@15703L6,315@15377L365,327@16005L10,328@16059L6,323@15755L343:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1604244873, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:314)");
            }
            DividerKt.m2371DivideroMI9zvI(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), 0L, 0.0f, 0.0f, composer, 0, 14);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14639x48b367e1(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14692x206da7da(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$38(final MutableState mutableState, final SmithersContext smithersContext, final Function2 function2, final AddPensionViewModel addPensionViewModel, final Function1 function1, final Function1 function12, final MutableState mutableState2, LazyItemScope item, Composer composer, int i) {
        int i2;
        Unit unit;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C:ReviewScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(item) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1964704584, i2, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:333)");
            }
            UserSignatureEntity ReviewScreen$lambda$15 = ReviewScreen$lambda$15(mutableState);
            final Bitmap bitmap = ReviewScreen$lambda$15 != null ? getBitmap(ReviewScreen$lambda$15) : null;
            if (bitmap == null) {
                composer.startReplaceGroup(1300119214);
                composer.endReplaceGroup();
                unit = null;
            } else {
                composer.startReplaceGroup(1300119215);
                ComposerKt.sourceInformation(composer, "*334@16183L318,339@16518L10,340@16586L618,340@16545L659,355@17221L9");
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14690x9de392a2(), new MfSParam[0]), null, null, R.style.Body2, R.color.TextParagraphRegular, 0, 0, composer, 0, 102);
                SpacersKt.Spacer24(composer, 0);
                SignaturePadKt.SignatureCard(false, ComposableLambdaKt.rememberComposableLambda(-792381474, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$29$lambda$28;
                        ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$29$lambda$28 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$29$lambda$28(bitmap, (Composer) obj, ((Integer) obj2).intValue());
                        return ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$29$lambda$28;
                    }
                }, composer, 54), composer, 54);
                SpacersKt.Spacer8(composer, 0);
                composer.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                composer.startReplaceGroup(1704509755);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1301262526);
                ComposerKt.sourceInformation(composer, "*357@17270L314,362@17601L10,367@17787L2601,363@17628L2760,415@20405L9");
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14679x4f4a612f(), new MfSParam[0]), null, null, R.style.Body2, R.color.TextParagraphRegular, 0, 0, composer, 0, 102);
                SpacersKt.Spacer24(composer, 0);
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1605402497, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36;
                        ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36(SmithersContext.this, function2, addPensionViewModel, function1, mutableState, function12, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        return ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36;
                    }
                }, composer, 54), composer, 3126, 4);
                SpacersKt.Spacer8(composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$29$lambda$28(Bitmap bitmap, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C341@16608L578:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-792381474, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:341)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -356051486, "C351@17112L6,346@16803L361:ReviewScreen.kt#ig31en");
            ImageKt.m712Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmap), "", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), null, null, 0.0f, ColorFilter.Companion.m6145tintxETnrds$default(ColorFilter.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0, 2, null), 0, composer, 48, 184);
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
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36(SmithersContext smithersContext, final Function2 function2, final AddPensionViewModel addPensionViewModel, final Function1 function1, final MutableState mutableState, final Function1 function12, MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C368@17809L2561:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1605402497, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:368)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1236862590, "C377@18278L6,378@18375L6,374@18084L355,385@18767L10,386@18833L6,381@18465L419,389@18910L526,403@19786L562,398@19462L886:ReviewScreen.kt#ig31en");
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("pencil-edit-02"), null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 212);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14676xe0ea360b(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14675x435ab56(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), null, R.style.Body2, R.color.TextParagraphRegular, 0, TextAlign.INSTANCE.m8704getCentere0LSkKk(), composer, 0, 36);
            boolean z = !ReviewScreen$lambda$2(mutableState2);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14673xdd219d03(), new MfSParam[0]);
            Modifier.Companion companion = Modifier.INSTANCE;
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1840961349, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changed = composer.changed(function2) | composer.changedInstance(addPensionViewModel) | composer.changed(function1) | composer.changed(mutableState) | composer.changed(function12);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33;
                        ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(Function2.this, addPensionViewModel, function1, mutableState, function12);
                        return ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33;
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, companion, primary, null, null, null, z, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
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
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(Function2 function2, final AddPensionViewModel addPensionViewModel, final Function1 function1, final MutableState mutableState, final Function1 function12) {
        final String str = "UserSignatureSheet";
        function2.invoke("UserSignatureSheet", ComposableLambdaKt.composableLambdaInstance(1406382698, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32;
                ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32(AddPensionViewModel.this, function1, mutableState, function12, str, (Composer) obj, ((Integer) obj2).intValue());
                return ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32(AddPensionViewModel addPensionViewModel, Function1 function1, final MutableState mutableState, final Function1 function12, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C407@20092L200,407@20044L248:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1406382698, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:406)");
            }
            addPensionViewModel.onIntent(AddPensionIntent.ShowSignatureBottomSheet.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, -1380919630, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changed(function12);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                        ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(Function1.this, str, mutableState, (UserSignatureEntity) obj);
                        return ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SignatureBottomSheetScreenKt.SignatureBottomSheetScreen(function1, (Function1) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(Function1 function1, String str, MutableState mutableState, UserSignatureEntity userSignatureEntity) {
        Intrinsics.checkNotNullParameter(userSignatureEntity, "userSignatureEntity");
        mutableState.setValue(userSignatureEntity);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$41(SmithersContext smithersContext, final ComponentActivity componentActivity, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C424@20788L244,420@20467L579,433@21059L10:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1969803001, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:420)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14677xef27e39b(), new MfSParam[0]);
            int i2 = R.style.Footer1;
            int i3 = R.color.TextParagraphRegular;
            ComposerKt.sourceInformationMarkerStart(composer, -1099882611, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(componentActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean ReviewScreen$lambda$55$lambda$54$lambda$41$lambda$40$lambda$39;
                        ReviewScreen$lambda$55$lambda$54$lambda$41$lambda$40$lambda$39 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$41$lambda$40$lambda$39(ComponentActivity.this, (String) obj);
                        return Boolean.valueOf(ReviewScreen$lambda$55$lambda$54$lambda$41$lambda$40$lambda$39);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(mo10998smithersCeaDx_A, null, (Function1) rememberedValue, i2, i3, 0, 0, composer, 0, 98);
            SpacersKt.Spacer24(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ReviewScreen$lambda$55$lambda$54$lambda$41$lambda$40$lambda$39(ComponentActivity componentActivity, String str) {
        if (str == null) {
            return false;
        }
        CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, componentActivity, str, false, false, false, 0L, 60, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$46(SmithersContext smithersContext, final MutableState mutableState, final AddPensionViewModel addPensionViewModel, final ComponentActivity componentActivity, MutableState mutableState2, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C441@21359L10,442@21413L6,437@21108L344,449@21760L156,453@21954L244,445@21466L746,462@22225L10:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1609343290, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:437)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14638x4b999efc(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14637x2c3e82d7(), new MfSParam[0]);
            CheckboxState checkboxState = ReviewScreen$lambda$6(mutableState) ? CheckboxState.Filled : CheckboxState.Empty;
            boolean z = !ReviewScreen$lambda$2(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 390696598, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$43$lambda$42;
                        ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$43$lambda$42 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$43$lambda$42(AddPensionViewModel.this, mutableState);
                        return ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$43$lambda$42;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 390702894, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(componentActivity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$45$lambda$44;
                        ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$45$lambda$44 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$45$lambda$44(ComponentActivity.this, (String) obj);
                        return Boolean.valueOf(ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$45$lambda$44);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.CheckboxMarkdown(mo10998smithersCeaDx_A, function0, null, z, null, (Function1) rememberedValue2, checkboxState, composer, 0, 20);
            SpacersKt.Spacer24(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$43$lambda$42(AddPensionViewModel addPensionViewModel, MutableState mutableState) {
        ReviewScreen$lambda$7(mutableState, !ReviewScreen$lambda$6(mutableState));
        addPensionViewModel.onIntent(new AddPensionIntent.TermsAccepted(ReviewScreen$lambda$6(mutableState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ReviewScreen$lambda$55$lambda$54$lambda$46$lambda$45$lambda$44(ComponentActivity componentActivity, String str) {
        if (str == null) {
            return false;
        }
        CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, componentActivity, str, false, false, false, 0L, 60, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$47(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C467@22307L212,472@22536L10:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1067543718, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:467)");
            }
            AlertKt.Alert(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13921getGenericPlaceholderApiFailureSaveAlertErrorMessageJxLJQgU(), new MfSParam[0]), null, AlertStyle.Error.INSTANCE, null, false, composer, (AlertStyle.Error.$stable << 9) | 6, 52);
            SpacersKt.Spacer24(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$50(SmithersContext smithersContext, final MutableState mutableState, final AddPensionViewModel addPensionViewModel, MutableState mutableState2, MutableState mutableState3, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C483@22930L134,477@22599L465,487@23077L10:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1248883579, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:477)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14642getPensionTransferFindCheckTransferPageReviewCtaConfirmJxLJQgU(), new MfSParam[0]);
            boolean z = (ReviewScreen$lambda$2(mutableState) || !ReviewScreen$lambda$6(mutableState2) || ReviewScreen$lambda$15(mutableState3) == null) ? false : true;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1881255009, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ReviewScreen$lambda$55$lambda$54$lambda$50$lambda$49$lambda$48;
                        ReviewScreen$lambda$55$lambda$54$lambda$50$lambda$49$lambda$48 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$50$lambda$49$lambda$48(AddPensionViewModel.this, mutableState);
                        return ReviewScreen$lambda$55$lambda$54$lambda$50$lambda$49$lambda$48;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, primary, null, null, null, z, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            SpacersKt.Spacer24(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$50$lambda$49$lambda$48(AddPensionViewModel addPensionViewModel, MutableState mutableState) {
        ReviewScreen$lambda$3(mutableState, true);
        addPensionViewModel.onIntent(AddPensionIntent.ConfirmFctRequests.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$53(final SmithersContext smithersContext, final boolean z, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C494@23247L631,491@23126L752,509@23891L10:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(888423868, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:491)");
            }
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, CardStyle.Tertiary.INSTANCE, ComposableLambdaKt.rememberComposableLambda(856205358, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ReviewScreen$lambda$55$lambda$54$lambda$53$lambda$52;
                    ReviewScreen$lambda$55$lambda$54$lambda$53$lambda$52 = ReviewScreenKt.ReviewScreen$lambda$55$lambda$54$lambda$53$lambda$52(SmithersContext.this, z, (Composer) obj, ((Integer) obj2).intValue());
                    return ReviewScreen$lambda$55$lambda$54$lambda$53$lambda$52;
                }
            }, composer, 54), composer, (CardStyle.Tertiary.$stable << 6) | 3078, 2);
            SpacersKt.Spacer24(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewScreen$lambda$55$lambda$54$lambda$53$lambda$52(SmithersContext smithersContext, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C495@23265L599:ReviewScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(856205358, i, -1, "com.moneyfarm.sections.pension.add.screens.ReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewScreen.kt:495)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1524051849, "C496@23294L197,506@23836L10:ReviewScreen.kt#ig31en");
            InfoItem(HugeIcons.INSTANCE.getIcon("clock-01"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14667xe57391e6(), new MfSParam[0]), null, composer, HugeIcons.$stable, 4);
            if (z) {
                composer.startReplaceGroup(-1523818327);
                ComposerKt.sourceInformation(composer, "501@23564L229");
                InfoItem(HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14668x79b800e7(), new MfSParam[0]), null, composer, HugeIcons.$stable, 4);
            } else {
                composer.startReplaceGroup(-1547177602);
            }
            composer.endReplaceGroup();
            SpacersKt.Spacer16(composer, 0);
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

    private static final Bitmap getBitmap(UserSignatureEntity userSignatureEntity) {
        try {
            byte[] decode$default = Base64.decode$default(Base64.INSTANCE, userSignatureEntity.getData(), 0, 0, 6, (Object) null);
            return BitmapFactory.decodeByteArray(decode$default, 0, decode$default.length);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FctDataRow(final String str, String str2, Composer composer, final int i) {
        int i2;
        final String str3;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(638279620);
        ComposerKt.sourceInformation(startRestartGroup, "C(FctDataRow)N(title,value)566@25365L10,567@25415L6,561@25217L229,575@25600L10,576@25649L6,570@25452L232:ReviewScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            str3 = str2;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(638279620, i2, -1, "com.moneyfarm.sections.pension.add.screens.FctDataRow (ReviewScreen.kt:560)");
            }
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, i2 & 14, 0, 65528);
            str3 = str2;
            TextKt.m2626Text4IGK_g(str3, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer2, (i2 >> 3) & 14, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FctDataRow$lambda$60;
                    FctDataRow$lambda$60 = ReviewScreenKt.FctDataRow$lambda$60(str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FctDataRow$lambda$60;
                }
            });
        }
    }

    public static final void ConfirmationBottomSheet(final String title, final String message, final String ctaText, final String secondaryCtaText, final Function0<Unit> cta, Function0<Unit> secondaryCta, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(secondaryCtaText, "secondaryCtaText");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(secondaryCta, "secondaryCta");
        Composer startRestartGroup = composer.startRestartGroup(-1729594142);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConfirmationBottomSheet)N(title,message,ctaText,secondaryCtaText,cta,secondaryCta)585@25975L10,586@26021L6,582@25852L200,588@26057L185,593@26247L10,599@26406L16,594@26262L160,600@26427L9,606@26596L25,601@26441L180,607@26626L10:ReviewScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(message) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(ctaText) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(secondaryCtaText) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(cta) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(secondaryCta) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            function0 = secondaryCta;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1729594142, i2, -1, "com.moneyfarm.sections.pension.add.screens.ConfirmationBottomSheet (ReviewScreen.kt:581)");
            }
            int i3 = i2;
            TextKt.m2626Text4IGK_g(title, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, i2 & 14, 0, 65528);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(message, null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, startRestartGroup, (i3 >> 3) & 14, 102);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer16(startRestartGroup, 0);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 12396082, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean z = (i3 & 57344) == 16384;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConfirmationBottomSheet$lambda$62$lambda$61;
                        ConfirmationBottomSheet$lambda$62$lambda$61 = ReviewScreenKt.ConfirmationBottomSheet$lambda$62$lambda$61(Function0.this);
                        return ConfirmationBottomSheet$lambda$62$lambda$61;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaText, fillMaxWidth$default, primary, null, null, null, false, false, (Function0) rememberedValue, startRestartGroup, ((i3 >> 6) & 14) | 48 | (ButtonSimpleStyle.Primary.$stable << 6), 248);
            SpacersKt.Spacer8(startRestartGroup, 0);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 12402171, "CC(remember):ReviewScreen.kt#9igjgp");
            boolean z2 = (i3 & 458752) == 131072;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                function0 = secondaryCta;
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConfirmationBottomSheet$lambda$64$lambda$63;
                        ConfirmationBottomSheet$lambda$64$lambda$63 = ReviewScreenKt.ConfirmationBottomSheet$lambda$64$lambda$63(Function0.this);
                        return ConfirmationBottomSheet$lambda$64$lambda$63;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            } else {
                function0 = secondaryCta;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(secondaryCtaText, fillMaxWidth$default2, secondary, null, null, null, false, false, (Function0) rememberedValue2, startRestartGroup, ((i3 >> 9) & 14) | 48 | (ButtonSimpleStyle.Secondary.$stable << 6), 248);
            SpacersKt.Spacer16(startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            final Function0<Unit> function02 = function0;
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConfirmationBottomSheet$lambda$65;
                    ConfirmationBottomSheet$lambda$65 = ReviewScreenKt.ConfirmationBottomSheet$lambda$65(title, message, ctaText, secondaryCtaText, cta, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ConfirmationBottomSheet$lambda$65;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmationBottomSheet$lambda$62$lambda$61(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmationBottomSheet$lambda$64$lambda$63(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InfoItem(IIcon iIcon, final String label, Modifier modifier, Composer composer, final int i, final int i2) {
        HugeIcons hugeIcons;
        int i3;
        Modifier modifier2;
        final IIcon iIcon2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        int i4;
        Modifier modifier4;
        int hashCode;
        Composer m5397constructorimpl;
        int i5;
        Intrinsics.checkNotNullParameter(label, "label");
        Composer startRestartGroup = composer.startRestartGroup(1997879456);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoItem)N(icon,label,modifier)612@26753L691:ReviewScreen.kt#ig31en");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                hugeIcons = iIcon;
                if (startRestartGroup.changedInstance(hugeIcons)) {
                    i5 = 4;
                    i3 = i5 | i;
                }
            } else {
                hugeIcons = iIcon;
            }
            i5 = 2;
            i3 = i5 | i;
        } else {
            hugeIcons = iIcon;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(label) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 1) != 0) {
                        hugeIcons = HugeIcons.INSTANCE.getIcon("help-circle");
                        i3 &= -15;
                    }
                    if (i6 != 0) {
                        i4 = i3;
                        modifier4 = Modifier.INSTANCE;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1997879456, i4, -1, "com.moneyfarm.sections.pension.add.screens.InfoItem (ReviewScreen.kt:611)");
                        }
                        Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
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
                        Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 92323734, "C623@27169L6,618@26981L232,629@27350L10,630@27403L6,625@27222L216:ReviewScreen.kt#ig31en");
                        UniconKt.m12227UniconfWhpE4E(hugeIcons, null, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, startRestartGroup, (i4 & 14) | 48, 48);
                        IIcon iIcon3 = hugeIcons;
                        Modifier modifier5 = modifier4;
                        TextKt.m2626Text4IGK_g(label, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, (i4 >> 3) & 14, 0, 65528);
                        startRestartGroup = startRestartGroup;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        iIcon2 = iIcon3;
                        modifier3 = modifier5;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 1) != 0) {
                        i3 &= -15;
                    }
                }
                i4 = i3;
                modifier4 = modifier2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                }
                startRestartGroup.startReusableNode();
                if (!startRestartGroup.getInserting()) {
                }
                m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!m5397constructorimpl.getInserting()) {
                }
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash2);
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 92323734, "C623@27169L6,618@26981L232,629@27350L10,630@27403L6,625@27222L216:ReviewScreen.kt#ig31en");
                UniconKt.m12227UniconfWhpE4E(hugeIcons, null, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, startRestartGroup, (i4 & 14) | 48, 48);
                IIcon iIcon32 = hugeIcons;
                Modifier modifier52 = modifier4;
                TextKt.m2626Text4IGK_g(label, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, (i4 >> 3) & 14, 0, 65528);
                startRestartGroup = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                }
                iIcon2 = iIcon32;
                modifier3 = modifier52;
            } else {
                startRestartGroup.skipToGroupEnd();
                iIcon2 = hugeIcons;
                modifier3 = modifier2;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InfoItem$lambda$67;
                        InfoItem$lambda$67 = ReviewScreenKt.InfoItem$lambda$67(IIcon.this, label, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InfoItem$lambda$67;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final List<FindCheckTransferEntity> ReviewScreen$lambda$12(State<? extends List<FindCheckTransferEntity>> state) {
        return state.getValue();
    }
}
