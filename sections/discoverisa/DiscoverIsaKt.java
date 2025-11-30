package com.moneyfarm.sections.discoverisa;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.discoverisa.UiState;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiscoverIsa.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a \u0010\t\u001a\u00020\u00012\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012¨\u0006\u0016"}, d2 = {"DiscoverIsa", "", "toolbarTitle", "", "onToolbarBack", "Lkotlin/Function0;", "state", "Lcom/moneyfarm/sections/discoverisa/UiState;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/discoverisa/UiState;Landroidx/compose/runtime/Composer;I)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DiscoverIsaContent", "alert", "Lcom/moneyfarm/sections/discoverisa/UiState$Alert;", "(Lcom/moneyfarm/sections/discoverisa/UiState$Alert;Landroidx/compose/runtime/Composer;I)V", "DiscoverIsaWithAlertContent", "(Landroidx/compose/runtime/Composer;I)V", "DiscoverIsaWithAlertPreview", "DiscoverIsaWithoutAlertContent", "DiscoverIsaWithoutAlertPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DiscoverIsaKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$12(String str, Function0 function0, UiState uiState, int i, Composer composer, int i2) {
        DiscoverIsa(str, function0, uiState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsaContent$lambda$24(UiState.Alert alert, int i, Composer composer, int i2) {
        DiscoverIsaContent(alert, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsaWithAlertContent$lambda$25(int i, Composer composer, int i2) {
        DiscoverIsaWithAlertContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsaWithAlertPreview$lambda$26(int i, Composer composer, int i2) {
        DiscoverIsaWithAlertPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsaWithoutAlertContent$lambda$27(int i, Composer composer, int i2) {
        DiscoverIsaWithoutAlertContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsaWithoutAlertPreview$lambda$28(int i, Composer composer, int i2) {
        DiscoverIsaWithoutAlertPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$15(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DiscoverIsa(final String toolbarTitle, final Function0<Unit> onToolbarBack, final UiState state, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(onToolbarBack, "onToolbarBack");
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-2126073289);
        ComposerKt.sourceInformation(startRestartGroup, "C(DiscoverIsa)N(toolbarTitle,onToolbarBack,state)44@1949L530,60@2486L1965,43@1920L2531:DiscoverIsa.kt#w8ladp");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(toolbarTitle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onToolbarBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(state) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2126073289, i2, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa (DiscoverIsa.kt:42)");
            }
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-661314088, true, new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsa$lambda$2;
                    DiscoverIsa$lambda$2 = DiscoverIsaKt.DiscoverIsa$lambda$2(toolbarTitle, onToolbarBack, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsa$lambda$2;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1245628417, true, new Function3() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit DiscoverIsa$lambda$11;
                    DiscoverIsa$lambda$11 = DiscoverIsaKt.DiscoverIsa$lambda$11(UiState.this, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return DiscoverIsa$lambda$11;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsa$lambda$12;
                    DiscoverIsa$lambda$12 = DiscoverIsaKt.DiscoverIsa$lambda$12(toolbarTitle, onToolbarBack, state, i, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsa$lambda$12;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$2(final String str, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@1998L58,50@2132L323,45@1963L506:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-661314088, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa.<anonymous> (DiscoverIsa.kt:45)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(190692033, true, new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsa$lambda$2$lambda$0;
                    DiscoverIsa$lambda$2$lambda$0 = DiscoverIsaKt.DiscoverIsa$lambda$2$lambda$0(str, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsa$lambda$2$lambda$0;
                }
            }, composer, 54), null, null, true, ComposableLambdaKt.rememberComposableLambda(639158469, true, new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsa$lambda$2$lambda$1;
                    DiscoverIsa$lambda$2$lambda$1 = DiscoverIsaKt.DiscoverIsa$lambda$2$lambda$1(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsa$lambda$2$lambda$1;
                }
            }, composer, 54), null, null, composer, 27654, 102);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$2$lambda$0(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@2020L18:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(190692033, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa.<anonymous>.<anonymous> (DiscoverIsa.kt:47)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$2$lambda$1(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@2154L283:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(639158469, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa.<anonymous>.<anonymous> (DiscoverIsa.kt:51)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableSingletons$DiscoverIsaKt.INSTANCE.getLambda$455472737$app_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$11(final UiState uiState, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)61@2507L1938:DiscoverIsa.kt#w8ladp");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1245628417, i2, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa.<anonymous> (DiscoverIsa.kt:61)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.padding(Modifier.INSTANCE, padding), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 504256544, "C66@2649L23,73@3004L1431,67@2685L1750:DiscoverIsa.kt#w8ladp");
            LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer, 0, 3);
            Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues m1215PaddingValuesYgX7TsA = PaddingKt.m1215PaddingValuesYgX7TsA(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -1092100816, "CC(remember):DiscoverIsa.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(uiState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8;
                        DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8 = DiscoverIsaKt.DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8(UiState.this, (LazyListScope) obj);
                        return DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(fillMaxSize$default2, rememberLazyListState, m1215PaddingValuesYgX7TsA, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 6, 488);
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
    public static final Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8(final UiState uiState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1041527100, true, new Function3() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3;
                DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3 = DiscoverIsaKt.DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3(UiState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2042067757, true, new Function3() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4;
                DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4 = DiscoverIsaKt.DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4(UiState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4;
            }
        }), 3, null);
        final List<UiState.Entry> entries = uiState.getEntries();
        final DiscoverIsaKt$DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$$inlined$items$default$1 discoverIsaKt$DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(UiState.Entry entry) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((UiState.Entry) obj);
            }
        };
        LazyColumn.items(entries.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(entries.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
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
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                UiState.Entry entry = (UiState.Entry) entries.get(i);
                composer.startReplaceGroup(344213236);
                ComposerKt.sourceInformation(composer, "CN(entry)*90@3650L343:DiscoverIsa.kt#w8ladp");
                StepChoiceKt.StepChoice(ClickableKt.m687clickableoSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, entry.getOnClick(), 15, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(entry.getIcon())), entry.getTitle(), entry.getSubtitle(), null, null, null, null, composer, 0, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-914407284, true, new Function3() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = DiscoverIsaKt.DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(UiState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3(UiState uiState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C77@3146L10,78@3208L6,75@3049L206:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1041527100, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiscoverIsa.kt:75)");
            }
            TextKt.m2626Text4IGK_g(uiState.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4(UiState uiState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C84@3417L10,85@3482L6,82@3317L216,87@3554L9:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2042067757, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiscoverIsa.kt:82)");
            }
            TextKt.m2626Text4IGK_g(uiState.getSubtitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            SpacersKt.Spacer8(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscoverIsa$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(UiState uiState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-914407284, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsa.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiscoverIsa.kt:100)");
            }
            UiState.Alert alert = uiState.getAlert();
            if (alert == null) {
                composer.startReplaceGroup(1870205990);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1870205991);
                ComposerKt.sourceInformation(composer, "*101@4107L10,102@4142L239");
                SpacersKt.Spacer16(composer, 0);
                AlertKt.Alert(null, alert.getMessage(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), alert.getStyle(), null, false, composer, 390, 48);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-604816578);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)117@4541L57,117@4526L72:DiscoverIsa.kt#w8ladp");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-604816578, i2, -1, "com.moneyfarm.sections.discoverisa.Preview (DiscoverIsa.kt:116)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-714191294, true, new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$14;
                    Preview$lambda$14 = DiscoverIsaKt.Preview$lambda$14(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$14;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$15;
                    Preview$lambda$15 = DiscoverIsaKt.Preview$lambda$15(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$14(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C118@4559L33,118@4551L41:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-714191294, i, -1, "com.moneyfarm.sections.discoverisa.Preview.<anonymous> (DiscoverIsa.kt:118)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1300666750, true, new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$14$lambda$13;
                    Preview$lambda$14$lambda$13 = DiscoverIsaKt.Preview$lambda$14$lambda$13(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$14$lambda$13;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$14$lambda$13(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C119@4573L9:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1300666750, i, -1, "com.moneyfarm.sections.discoverisa.Preview.<anonymous>.<anonymous> (DiscoverIsa.kt:119)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void DiscoverIsaContent(final UiState.Alert alert, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-428320082);
        ComposerKt.sourceInformation(startRestartGroup, "C(DiscoverIsaContent)N(alert)128@4742L2,137@5226L2,142@5468L2,147@5737L2,126@4675L1121:DiscoverIsa.kt#w8ladp");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(alert) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-428320082, i2, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsaContent (DiscoverIsa.kt:125)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 701266096, "CC(remember):DiscoverIsa.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            UiState.Entry[] entryArr = new UiState.Entry[3];
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("user-account");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 701281584, "CC(remember):DiscoverIsa.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda15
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
            entryArr[0] = new UiState.Entry(icon, "Managed ISA", "Let our experts manage your investments tailored to your risk level and goals", (Function0) rememberedValue2);
            HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("coins-01");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 701289328, "CC(remember):DiscoverIsa.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            entryArr[1] = new UiState.Entry(icon2, "Cash ISA", "Earn interest up to 4.92% AER tax-free with easy access to your funds", (Function0) rememberedValue3);
            HugeIcons icon3 = HugeIcons.INSTANCE.getIcon("filter-vertical");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 701297936, "CC(remember):DiscoverIsa.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            entryArr[2] = new UiState.Entry(icon3, "Do it yourself ISA", "Take control of your investments and pick individual stocks, shares, and funds.", (Function0) rememberedValue4);
            DiscoverIsa("ISA", function0, new UiState("Save Up to £20,000 Tax-Free with one of our ISAs", "Discover our Range of ISAs and choose the best fit for your savings goals", CollectionsKt.listOf((Object[]) entryArr), alert), startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsaContent$lambda$24;
                    DiscoverIsaContent$lambda$24 = DiscoverIsaKt.DiscoverIsaContent$lambda$24(UiState.Alert.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsaContent$lambda$24;
                }
            });
        }
    }

    public static final void DiscoverIsaWithAlertContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1433456646);
        ComposerKt.sourceInformation(startRestartGroup, "C(DiscoverIsaWithAlertContent)157@5871L186:DiscoverIsa.kt#w8ladp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1433456646, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsaWithAlertContent (DiscoverIsa.kt:156)");
            }
            DiscoverIsaContent(new UiState.Alert(new AlertStyle.Tip(null, 1, null), "Only 18 days left to invest until the end of the tax year"), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsaWithAlertContent$lambda$25;
                    DiscoverIsaWithAlertContent$lambda$25 = DiscoverIsaKt.DiscoverIsaWithAlertContent$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsaWithAlertContent$lambda$25;
                }
            });
        }
    }

    public static final void DiscoverIsaWithAlertPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1979187863);
        ComposerKt.sourceInformation(startRestartGroup, "C(DiscoverIsaWithAlertPreview)169@6214L53:DiscoverIsa.kt#w8ladp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1979187863, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsaWithAlertPreview (DiscoverIsa.kt:168)");
            }
            Preview(ComposableSingletons$DiscoverIsaKt.INSTANCE.m18711getLambda$1671990886$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsaWithAlertPreview$lambda$26;
                    DiscoverIsaWithAlertPreview$lambda$26 = DiscoverIsaKt.DiscoverIsaWithAlertPreview$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsaWithAlertPreview$lambda$26;
                }
            });
        }
    }

    public static final void DiscoverIsaWithoutAlertContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1442757564);
        ComposerKt.sourceInformation(startRestartGroup, "C(DiscoverIsaWithoutAlertContent)177@6345L46:DiscoverIsa.kt#w8ladp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1442757564, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsaWithoutAlertContent (DiscoverIsa.kt:176)");
            }
            DiscoverIsaContent(null, startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsaWithoutAlertContent$lambda$27;
                    DiscoverIsaWithoutAlertContent$lambda$27 = DiscoverIsaKt.DiscoverIsaWithoutAlertContent$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsaWithoutAlertContent$lambda$27;
                }
            });
        }
    }

    public static final void DiscoverIsaWithoutAlertPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-897026347);
        ComposerKt.sourceInformation(startRestartGroup, "C(DiscoverIsaWithoutAlertPreview)186@6551L56:DiscoverIsa.kt#w8ladp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-897026347, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsaWithoutAlertPreview (DiscoverIsa.kt:185)");
            }
            Preview(ComposableSingletons$DiscoverIsaKt.INSTANCE.getLambda$1178600690$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DiscoverIsaWithoutAlertPreview$lambda$28;
                    DiscoverIsaWithoutAlertPreview$lambda$28 = DiscoverIsaKt.DiscoverIsaWithoutAlertPreview$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DiscoverIsaWithoutAlertPreview$lambda$28;
                }
            });
        }
    }
}
