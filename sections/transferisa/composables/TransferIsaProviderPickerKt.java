package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.LoadState;
import androidx.paging.LoadStates;
import androidx.paging.PagingData;
import androidx.paging.compose.LazyPagingItems;
import androidx.paging.compose.LazyPagingItemsKt;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.DividersKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: TransferIsaProviderPicker.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\r\u001a#\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\b\u0010\u0012\u001a\u00020\u0003H\u0007\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\r¨\u0006\u0014"}, d2 = {"TransferIsaProviderPicker", "", "state", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaProviderPickerUiState;", "onQueryChanged", "Lkotlin/Function1;", "", "onProviderSelected", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaProviderPickerUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Loader", "(Landroidx/compose/runtime/Composer;I)V", "Error", "onRetry", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaProviderPickerUiState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "transferIsaProviderPickerContent", "TransferIsaProviderPickerPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaProviderPickerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Error$lambda$16(TransferIsaProviderPickerUiState transferIsaProviderPickerUiState, Function0 function0, int i, Composer composer, int i2) {
        Error(transferIsaProviderPickerUiState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Loader$lambda$15(int i, Composer composer, int i2) {
        Loader(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaProviderPicker$lambda$13(TransferIsaProviderPickerUiState transferIsaProviderPickerUiState, Function1 function1, Function1 function12, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TransferIsaProviderPicker(transferIsaProviderPickerUiState, function1, function12, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaProviderPickerPreview$lambda$18(int i, Composer composer, int i2) {
        TransferIsaProviderPickerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferIsaProviderPicker(final TransferIsaProviderPickerUiState state, final Function1<? super String, Unit> onQueryChanged, final Function1<? super ProviderEntity, Unit> onProviderSelected, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        String str;
        FocusRequester focusRequester;
        Object rememberedValue;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onQueryChanged, "onQueryChanged");
        Intrinsics.checkNotNullParameter(onProviderSelected, "onProviderSelected");
        Composer startRestartGroup = composer.startRestartGroup(-11711002);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaProviderPicker)N(state,onQueryChanged,onProviderSelected,modifier)53@2319L29,54@2385L26,56@2417L2475,127@4919L284,127@4898L305:TransferIsaProviderPicker.kt#m1fsll");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onQueryChanged) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onProviderSelected) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            i4 = i3;
            if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-11711002, i4, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPicker (TransferIsaProviderPicker.kt:52)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1630636067, "CC(remember):TransferIsaProviderPicker.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new FocusRequester();
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                FocusRequester focusRequester2 = (FocusRequester) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final LazyPagingItems collectAsLazyPagingItems = LazyPagingItemsKt.collectAsLazyPagingItems(state.getProviders(), null, startRestartGroup, 0, 1);
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1204231708, "C65@2725L60,59@2483L312:TransferIsaProviderPicker.kt#m1fsll");
                Modifier modifier4 = companion;
                TextFieldKt.SearchTextField(state.getQueryValue(), onQueryChanged, FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), focusRequester2), false, null, ComposableLambdaKt.rememberComposableLambda(548312337, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TransferIsaProviderPicker$lambda$11$lambda$1;
                        TransferIsaProviderPicker$lambda$11$lambda$1 = TransferIsaProviderPickerKt.TransferIsaProviderPicker$lambda$11$lambda$1(TransferIsaProviderPickerUiState.this, (Composer) obj, ((Integer) obj2).intValue());
                        return TransferIsaProviderPicker$lambda$11$lambda$1;
                    }
                }, startRestartGroup, 54), startRestartGroup, (i4 & b.p) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
                LoadState refresh = collectAsLazyPagingItems.getLoadState().getRefresh();
                if (refresh instanceof LoadState.Error) {
                    startRestartGroup.startReplaceGroup(-1203913866);
                    ComposerKt.sourceInformation(startRestartGroup, "72@2925L16,72@2894L48");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -870118420, "CC(remember):TransferIsaProviderPicker.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(collectAsLazyPagingItems);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = (KFunction) new TransferIsaProviderPickerKt$TransferIsaProviderPicker$1$2$1(collectAsLazyPagingItems);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Error(state, (Function0) ((KFunction) rememberedValue3), startRestartGroup, i4 & 14);
                    startRestartGroup.endReplaceGroup();
                } else if (Intrinsics.areEqual(refresh, LoadState.Loading.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(-1203801026);
                    ComposerKt.sourceInformation(startRestartGroup, "76@3009L8");
                    Loader(startRestartGroup, 0);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!(refresh instanceof LoadState.NotLoading)) {
                        startRestartGroup.startReplaceGroup(-870120195);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(-1203665990);
                    ComposerKt.sourceInformation(startRestartGroup, "85@3298L1564,80@3090L1772");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -870104936, "CC(remember):TransferIsaProviderPicker.kt#9igjgp");
                    boolean changedInstance2 = ((i4 & 896) == 256) | startRestartGroup.changedInstance(collectAsLazyPagingItems) | startRestartGroup.changedInstance(state);
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9;
                                TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9 = TransferIsaProviderPickerKt.TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9(LazyPagingItems.this, onProviderSelected, state, (LazyListScope) obj);
                                return TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    str = "CC(remember):TransferIsaProviderPicker.kt#9igjgp";
                    focusRequester = focusRequester2;
                    LazyDslKt.LazyColumn(fillMaxWidth$default, null, m1218PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) rememberedValue4, startRestartGroup, 6, TypedValues.PositionType.TYPE_PERCENT_X);
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1630719522, str);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = (Function2) new TransferIsaProviderPickerKt$TransferIsaProviderPicker$2$1(focusRequester, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                }
                focusRequester = focusRequester2;
                str = "CC(remember):TransferIsaProviderPicker.kt#9igjgp";
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Unit unit2 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1630719522, str);
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TransferIsaProviderPicker$lambda$13;
                        TransferIsaProviderPicker$lambda$13 = TransferIsaProviderPickerKt.TransferIsaProviderPicker$lambda$13(TransferIsaProviderPickerUiState.this, onQueryChanged, onProviderSelected, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return TransferIsaProviderPicker$lambda$13;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        i4 = i3;
        if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaProviderPicker$lambda$11$lambda$1(TransferIsaProviderPickerUiState transferIsaProviderPickerUiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2743L28:TransferIsaProviderPicker.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(548312337, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPicker.<anonymous>.<anonymous> (TransferIsaProviderPicker.kt:66)");
            }
            TextKt.m2626Text4IGK_g(transferIsaProviderPickerUiState.getQueryPlaceholder(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9(final LazyPagingItems lazyPagingItems, final Function1 function1, final TransferIsaProviderPickerUiState transferIsaProviderPickerUiState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, lazyPagingItems.getItemCount(), null, null, ComposableLambdaKt.composableLambdaInstance(1449614522, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6;
                TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6 = TransferIsaProviderPickerKt.TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6(LazyPagingItems.this, function1, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6;
            }
        }), 6, null);
        LoadState append = lazyPagingItems.getLoadState().getAppend();
        if (append instanceof LoadState.Loading) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$TransferIsaProviderPickerKt.INSTANCE.m20990getLambda$1781190999$app_playStoreRelease(), 3, null);
        } else if (append instanceof LoadState.Error) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1539453394, true, new Function3() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$8;
                    TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$8 = TransferIsaProviderPickerKt.TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$8(TransferIsaProviderPickerUiState.this, lazyPagingItems, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$8;
                }
            }), 3, null);
        } else if (!(append instanceof LoadState.NotLoading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6(LazyPagingItems lazyPagingItems, final Function1 function1, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index):TransferIsaProviderPicker.kt#m1fsll");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1449614522, i3, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaProviderPicker.kt:87)");
            }
            final ProviderEntity providerEntity = (ProviderEntity) lazyPagingItems.get(i);
            if (providerEntity == null) {
                composer.startReplaceGroup(-429856428);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-429856427);
                ComposerKt.sourceInformation(composer, "*96@3828L6,97@3890L108,101@4129L10,102@4202L6,92@3607L650");
                if (i != 0) {
                    composer.startReplaceGroup(-801527952);
                    ComposerKt.sourceInformation(composer, "89@3541L5,89@3496L51");
                    DividersKt.m12016HorizontalDivider9IZ8Weo(null, 0.0f, CardBorder.Default.INSTANCE.getColor(composer, 6), composer, 0, 3);
                } else {
                    composer.startReplaceGroup(-804966813);
                }
                composer.endReplaceGroup();
                String name = providerEntity.getName();
                Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getShapes(composer, MoneyfarmTheme.$stable).getMedium());
                ComposerKt.sourceInformationMarkerStart(composer, -1688410037, "CC(remember):TransferIsaProviderPicker.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changedInstance(providerEntity);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4$lambda$3;
                            TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4$lambda$3 = TransferIsaProviderPickerKt.TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4$lambda$3(Function1.this, providerEntity);
                            return TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4$lambda$3;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextKt.m2626Text4IGK_g(name, PaddingKt.m1223paddingVpY3zN4$default(ClickableKt.m687clickableoSLSa3U$default(clip, false, null, null, null, (Function0) rememberedValue, 15, null), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4$lambda$3(Function1 function1, ProviderEntity providerEntity) {
        function1.invoke(providerEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaProviderPicker$lambda$11$lambda$10$lambda$9$lambda$8(TransferIsaProviderPickerUiState transferIsaProviderPickerUiState, LazyPagingItems lazyPagingItems, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C116@4692L16,116@4661L48:TransferIsaProviderPicker.kt#m1fsll");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1539453394, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaProviderPicker.kt:116)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1945963906, "CC(remember):TransferIsaProviderPicker.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(lazyPagingItems);
            TransferIsaProviderPickerKt$TransferIsaProviderPicker$1$3$1$2$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new TransferIsaProviderPickerKt$TransferIsaProviderPicker$1$3$1$2$1$1(lazyPagingItems);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Error(transferIsaProviderPickerUiState, (Function0) ((KFunction) rememberedValue), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Loader(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2061754657);
        ComposerKt.sourceInformation(startRestartGroup, "C(Loader)139@5246L194:TransferIsaProviderPicker.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2061754657, i, -1, "com.moneyfarm.sections.transferisa.composables.Loader (TransferIsaProviderPicker.kt:138)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -986267775, "C145@5407L27:TransferIsaProviderPicker.kt#m1fsll");
            ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Loader$lambda$15;
                    Loader$lambda$15 = TransferIsaProviderPickerKt.Loader$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Loader$lambda$15;
                }
            });
        }
    }

    private static final void Error(final TransferIsaProviderPickerUiState transferIsaProviderPickerUiState, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(654062374);
        ComposerKt.sourceInformation(startRestartGroup, "C(Error)N(state,onRetry)151@5542L331:TransferIsaProviderPicker.kt#m1fsll");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(transferIsaProviderPickerUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(654062374, i2, -1, "com.moneyfarm.sections.transferisa.composables.Error (TransferIsaProviderPicker.kt:150)");
            }
            AlertKt.Alert(transferIsaProviderPickerUiState.getErrorTitle(), transferIsaProviderPickerUiState.getErrorText(), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), AlertStyle.Warning.INSTANCE, new AlertCta.Link(transferIsaProviderPickerUiState.getErrorRetryLabel(), null, function0, 2, null), false, startRestartGroup, AlertStyle.Warning.$stable << 9, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Error$lambda$16;
                    Error$lambda$16 = TransferIsaProviderPickerKt.Error$lambda$16(TransferIsaProviderPickerUiState.this, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Error$lambda$16;
                }
            });
        }
    }

    public static final TransferIsaProviderPickerUiState transferIsaProviderPickerContent() {
        PagingData.Companion companion = PagingData.INSTANCE;
        List createListBuilder = CollectionsKt.createListBuilder();
        for (int i = 1; i < 21; i++) {
            createListBuilder.add(new ProviderEntity("id" + i, "Provider " + i, "Address " + i));
        }
        Unit unit = Unit.INSTANCE;
        return new TransferIsaProviderPickerUiState("Search", "", "Error loading providers", "We are currently experiencing an issue with loading the providers’ list", "Retry", FlowKt.flowOf(PagingData.Companion.from$default(companion, CollectionsKt.build(createListBuilder), new LoadStates(new LoadState.NotLoading(false), new LoadState.NotLoading(false), new LoadState.NotLoading(false)), null, 4, null)));
    }

    public static final void TransferIsaProviderPickerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(688742583);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaProviderPickerPreview)192@6806L303:TransferIsaProviderPicker.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(688742583, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerPreview (TransferIsaProviderPicker.kt:191)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaProviderPickerKt.INSTANCE.getLambda$1893426107$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaProviderPickerPreview$lambda$18;
                    TransferIsaProviderPickerPreview$lambda$18 = TransferIsaProviderPickerKt.TransferIsaProviderPickerPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaProviderPickerPreview$lambda$18;
                }
            });
        }
    }
}
