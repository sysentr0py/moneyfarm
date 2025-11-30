package com.moneyfarm.sections.quickactions;

import android.os.Parcelable;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.QuickActionListItemKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoreQuickActionsSheetFragment.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aM\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00060\u00052 \u0010\u0007\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"MoreQuickActionsSheetContent", "", "CustomActionType", "Landroid/os/Parcelable;", "actions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "([Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MoreQuickActionsSheetFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreQuickActionsSheetContent$lambda$8(QuickActionUIModel[] quickActionUIModelArr, Function2 function2, int i, Composer composer, int i2) {
        MoreQuickActionsSheetContent(quickActionUIModelArr, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <CustomActionType extends Parcelable> void MoreQuickActionsSheetContent(final QuickActionUIModel<CustomActionType>[] quickActionUIModelArr, final Function2<? super QuickActionUIModel.ClickAction<? extends CustomActionType>, ? super ITrackableEvent, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1508920629);
        ComposerKt.sourceInformation(startRestartGroup, "C(MoreQuickActionsSheetContent)N(actions,onQuickActionClick)93@4263L1270,93@4248L1285:MoreQuickActionsSheetFragment.kt#fgoeut");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(quickActionUIModelArr) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1508920629, i2, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent (MoreQuickActionsSheetFragment.kt:93)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2124639281, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MoreQuickActionsSheetContent$lambda$7;
                    MoreQuickActionsSheetContent$lambda$7 = MoreQuickActionsSheetFragmentKt.MoreQuickActionsSheetContent$lambda$7(quickActionUIModelArr, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return MoreQuickActionsSheetContent$lambda$7;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MoreQuickActionsSheetContent$lambda$8;
                    MoreQuickActionsSheetContent$lambda$8 = MoreQuickActionsSheetFragmentKt.MoreQuickActionsSheetContent$lambda$8(quickActionUIModelArr, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MoreQuickActionsSheetContent$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreQuickActionsSheetContent$lambda$7(final QuickActionUIModel[] quickActionUIModelArr, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@4285L1246,94@4269L1262:MoreQuickActionsSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2124639281, i, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent.<anonymous> (MoreQuickActionsSheetFragment.kt:94)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(895682799, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MoreQuickActionsSheetContent$lambda$7$lambda$6;
                    MoreQuickActionsSheetContent$lambda$7$lambda$6 = MoreQuickActionsSheetFragmentKt.MoreQuickActionsSheetContent$lambda$7$lambda$6(quickActionUIModelArr, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return MoreQuickActionsSheetContent$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreQuickActionsSheetContent$lambda$7$lambda$6(final QuickActionUIModel[] quickActionUIModelArr, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C95@4315L39,99@4454L1071,97@4364L1161:MoreQuickActionsSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(895682799, i, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent.<anonymous>.<anonymous> (MoreQuickActionsSheetFragment.kt:95)");
            }
            BottomSheetContentKt.BottomSheetContent(NestedScrollModifierKt.nestedScroll$default(Modifier.INSTANCE, NestedScrollInteropConnectionKt.rememberNestedScrollInteropConnection(null, composer, 0, 1), null, 2, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-455457720, true, new Function3() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5;
                    MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5 = MoreQuickActionsSheetFragmentKt.MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5(quickActionUIModelArr, function2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5(final QuickActionUIModel[] quickActionUIModelArr, final Function2 function2, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C100@4491L7,104@4629L886,102@4512L1003:MoreQuickActionsSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-455457720, i, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent.<anonymous>.<anonymous>.<anonymous> (MoreQuickActionsSheetFragment.kt:100)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 391801758, "CC(remember):MoreQuickActionsSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(quickActionUIModelArr) | composer.changedInstance(smithersContext) | composer.changed(function2);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = MoreQuickActionsSheetFragmentKt.MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(quickActionUIModelArr, function2, smithersContext, (LazyListScope) obj);
                        return MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(null, null, null, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 0, 495);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(final QuickActionUIModel[] quickActionUIModelArr, final Function2 function2, final SmithersContext smithersContext, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$$inlined$items$default$1 moreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(QuickActionUIModel<CustomActionType> quickActionUIModel) {
                return null;
            }
        };
        LazyColumn.items(quickActionUIModelArr.length, null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(quickActionUIModelArr[i]);
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1781742563, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposableLambda rememberComposableLambda;
                ComposerKt.sourceInformation(composer, "CN(it)250@12434L22:LazyDsl.kt#428nma");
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
                    ComposerKt.traceEventStart(-1781742563, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:250)");
                }
                final QuickActionUIModel quickActionUIModel = (QuickActionUIModel) quickActionUIModelArr[i];
                composer.startReplaceGroup(882169599);
                ComposerKt.sourceInformation(composer, "CN(action)*107@4747L35,108@4822L41,109@4899L64,106@4694L789:MoreQuickActionsSheetFragment.kt#fgoeut");
                IconInterface icon = quickActionUIModel.getIcon();
                final List<MfSSmithersKey> tags = quickActionUIModel.getTags();
                if (tags == null) {
                    composer.startReplaceGroup(882512364);
                    composer.endReplaceGroup();
                    rememberComposableLambda = null;
                } else {
                    composer.startReplaceGroup(882512365);
                    ComposerKt.sourceInformation(composer, "*112@5095L290");
                    final SmithersContext smithersContext2 = smithersContext;
                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-752867549, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$1$1$1$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope let, Composer composer2, int i4) {
                            Intrinsics.checkNotNullParameter(let, "$this$let");
                            ComposerKt.sourceInformation(composer2, "C*114@5220L101,114@5186L135:MoreQuickActionsSheetFragment.kt#fgoeut");
                            if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-752867549, i4, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MoreQuickActionsSheetFragment.kt:113)");
                            }
                            List<MfSSmithersKey> list = tags;
                            final SmithersContext smithersContext3 = smithersContext2;
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                final String m12710unboximpl = ((MfSSmithersKey) it.next()).m12710unboximpl();
                                MfTag.INSTANCE.WithText(MfTag.Style.Tip, null, null, ComposableLambdaKt.rememberComposableLambda(1572412869, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$1$1$1$1$1$1$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i5) {
                                        ComposerKt.sourceInformation(composer3, "C115@5262L21:MoreQuickActionsSheetFragment.kt#fgoeut");
                                        if (!composer3.shouldExecute((i5 & 3) != 2, i5 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1572412869, i5, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MoreQuickActionsSheetFragment.kt:115)");
                                        }
                                        TextKt.m2626Text4IGK_g(SmithersContext.this.mo10998smithersCeaDx_A(m12710unboximpl, new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer2, 54), composer2, (MfTag.$stable << 12) | 3078, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54);
                    composer.endReplaceGroup();
                }
                ComposableLambda composableLambda = rememberComposableLambda;
                boolean enabled = quickActionUIModel.getEnabled();
                final SmithersContext smithersContext3 = smithersContext;
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-446048584, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$1$1$1$1$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C107@4749L31:MoreQuickActionsSheetFragment.kt#fgoeut");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-446048584, i4, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MoreQuickActionsSheetFragment.kt:107)");
                        }
                        TextKt.m2626Text4IGK_g(SmithersContext.this.mo10998smithersCeaDx_A(quickActionUIModel.m20628getLabelJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54);
                final SmithersContext smithersContext4 = smithersContext;
                ComposableLambda rememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1362365079, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$1$1$1$1$1$1$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C108@4824L37:MoreQuickActionsSheetFragment.kt#fgoeut");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1362365079, i4, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MoreQuickActionsSheetFragment.kt:108)");
                        }
                        TextKt.m2626Text4IGK_g(SmithersContext.this.mo10998smithersCeaDx_A(quickActionUIModel.m20627getDescriptionJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54);
                IconInterface iconInterface = icon;
                ComposerKt.sourceInformationMarkerStart(composer, 305557583, "CC(remember):MoreQuickActionsSheetFragment.kt#9igjgp");
                boolean changed = composer.changed(function2) | composer.changedInstance(quickActionUIModel);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function2 function22 = function2;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$1$1$1$1$1$1$4$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function22.invoke(quickActionUIModel.getClickAction(), quickActionUIModel.getTrackingEvent());
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                QuickActionListItemKt.QuickActionListItem(rememberComposableLambda2, rememberComposableLambda3, null, iconInterface, (Function0) rememberedValue, composableLambda, false, enabled, composer, 54, 68);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
