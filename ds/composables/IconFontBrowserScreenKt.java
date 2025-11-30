package com.moneyfarm.ds.composables;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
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
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import com.mikepenz.iconics.typeface.ITypeface;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: IconFontBrowserScreen.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"IconFontBrowserScreen", "", "icons", "Lcom/mikepenz/iconics/typeface/ITypeface;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/mikepenz/iconics/typeface/ITypeface;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "IconFontBrowserScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease", "searchFilter", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IconFontBrowserScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconFontBrowserScreen$lambda$16(ITypeface iTypeface, Modifier modifier, int i, int i2, Composer composer, int i3) {
        IconFontBrowserScreen(iTypeface, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconFontBrowserScreenPreview$lambda$17(int i, Composer composer, int i2) {
        IconFontBrowserScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void IconFontBrowserScreen(final ITypeface icons, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(icons, "icons");
        Composer startRestartGroup = composer.startRestartGroup(-536316343);
        ComposerKt.sourceInformation(startRestartGroup, "C(IconFontBrowserScreen)N(icons,modifier)32@1416L22,32@1399L39,33@1470L7,34@1496L180,44@1740L294,52@2041L942,42@1682L1301:IconFontBrowserScreen.kt#o4hur0");
        int i3 = (i & 6) == 0 ? (startRestartGroup.changedInstance(icons) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-536316343, i3, -1, "com.moneyfarm.ds.composables.IconFontBrowserScreen (IconFontBrowserScreen.kt:31)");
                }
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -3925921, "CC(remember):IconFontBrowserScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState IconFontBrowserScreen$lambda$1$lambda$0;
                            IconFontBrowserScreen$lambda$1$lambda$0 = IconFontBrowserScreenKt.IconFontBrowserScreen$lambda$1$lambda$0();
                            return IconFontBrowserScreen$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume;
                String IconFontBrowserScreen$lambda$2 = IconFontBrowserScreen$lambda$2(mutableState);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -3923203, "CC(remember):IconFontBrowserScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(IconFontBrowserScreen$lambda$2);
                ArrayList rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    if (IconFontBrowserScreen$lambda$2(mutableState).length() == 0) {
                        rememberedValue2 = icons.getIcons();
                    } else {
                        List<String> icons2 = icons.getIcons();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : icons2) {
                            if (StringsKt.contains$default((CharSequence) obj, (CharSequence) IconFontBrowserScreen$lambda$2(mutableState), false, 2, (Object) null)) {
                                arrayList.add(obj);
                            }
                        }
                        rememberedValue2 = arrayList;
                    }
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final List list = (List) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(104708330, true, new Function2() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit IconFontBrowserScreen$lambda$10;
                        IconFontBrowserScreen$lambda$10 = IconFontBrowserScreenKt.IconFontBrowserScreen$lambda$10(MutableState.this, context, (Composer) obj2, ((Integer) obj3).intValue());
                        return IconFontBrowserScreen$lambda$10;
                    }
                }, startRestartGroup, 54);
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1571075089, true, new Function3() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        Unit IconFontBrowserScreen$lambda$15;
                        IconFontBrowserScreen$lambda$15 = IconFontBrowserScreenKt.IconFontBrowserScreen$lambda$15(list, icons, (PaddingValues) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        return IconFontBrowserScreen$lambda$15;
                    }
                }, startRestartGroup, 54);
                int i5 = (i3 & b.p) | 3072;
                composer2 = startRestartGroup;
                modifier3 = companion;
                MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, modifier3, null, rememberComposableLambda, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, rememberComposableLambda2, composer2, i5, 100663296, 262133);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit IconFontBrowserScreen$lambda$16;
                        IconFontBrowserScreen$lambda$16 = IconFontBrowserScreenKt.IconFontBrowserScreen$lambda$16(ITypeface.this, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        return IconFontBrowserScreen$lambda$16;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState IconFontBrowserScreen$lambda$1$lambda$0() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        return mutableStateOf$default;
    }

    private static final String IconFontBrowserScreen$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconFontBrowserScreen$lambda$10(final MutableState mutableState, final Context context, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@1841L21,49@1936L74,45@1754L270:IconFontBrowserScreen.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(104708330, i, -1, "com.moneyfarm.ds.composables.IconFontBrowserScreen.<anonymous> (IconFontBrowserScreen.kt:45)");
            }
            String IconFontBrowserScreen$lambda$2 = IconFontBrowserScreen$lambda$2(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 1840460575, "CC(remember):IconFontBrowserScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit IconFontBrowserScreen$lambda$10$lambda$7$lambda$6;
                        IconFontBrowserScreen$lambda$10$lambda$7$lambda$6 = IconFontBrowserScreenKt.IconFontBrowserScreen$lambda$10$lambda$7$lambda$6(MutableState.this, (String) obj);
                        return IconFontBrowserScreen$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1840463668, "CC(remember):IconFontBrowserScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit IconFontBrowserScreen$lambda$10$lambda$9$lambda$8;
                        IconFontBrowserScreen$lambda$10$lambda$9$lambda$8 = IconFontBrowserScreenKt.IconFontBrowserScreen$lambda$10$lambda$9$lambda$8(context);
                        return IconFontBrowserScreen$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfToolbarKt.MfSearchToolbar(IconFontBrowserScreen$lambda$2, function1, "Cancel", (Function0) rememberedValue2, null, null, null, null, null, composer, 384, 496);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconFontBrowserScreen$lambda$10$lambda$7$lambda$6(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconFontBrowserScreen$lambda$10$lambda$9$lambda$8(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        ((ComponentActivity) context).getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconFontBrowserScreen$lambda$15(final List list, final ITypeface iTypeface, PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)57@2236L741,53@2051L926:IconFontBrowserScreen.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1571075089, i, -1, "com.moneyfarm.ds.composables.IconFontBrowserScreen.<anonymous> (IconFontBrowserScreen.kt:53)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            GridCells.FixedSize fixedSize = new GridCells.FixedSize(Dp.m8848constructorimpl(90), null);
            Arrangement.HorizontalOrVertical spaceAround = Arrangement.INSTANCE.getSpaceAround();
            ComposerKt.sourceInformationMarkerStart(composer, -2025320682, "CC(remember):IconFontBrowserScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(list) | composer.changedInstance(iTypeface);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit IconFontBrowserScreen$lambda$15$lambda$14$lambda$13;
                        IconFontBrowserScreen$lambda$15$lambda$14$lambda$13 = IconFontBrowserScreenKt.IconFontBrowserScreen$lambda$15$lambda$14$lambda$13(list, iTypeface, (LazyGridScope) obj);
                        return IconFontBrowserScreen$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyGridDslKt.LazyVerticalGrid(fixedSize, fillMaxSize$default, null, null, false, null, spaceAround, null, false, null, (Function1) rememberedValue, composer, 1572912, 0, 956);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void IconFontBrowserScreenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1015490246);
        ComposerKt.sourceInformation(startRestartGroup, "C(IconFontBrowserScreenPreview)83@3171L63:IconFontBrowserScreen.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1015490246, i, -1, "com.moneyfarm.ds.composables.IconFontBrowserScreenPreview (IconFontBrowserScreen.kt:83)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$IconFontBrowserScreenKt.INSTANCE.getLambda$1588762942$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit IconFontBrowserScreenPreview$lambda$17;
                    IconFontBrowserScreenPreview$lambda$17 = IconFontBrowserScreenKt.IconFontBrowserScreenPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return IconFontBrowserScreenPreview$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconFontBrowserScreen$lambda$15$lambda$14$lambda$13(final List list, final ITypeface iTypeface, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        final IconFontBrowserScreenKt$IconFontBrowserScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 iconFontBrowserScreenKt$IconFontBrowserScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$IconFontBrowserScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String str) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((String) obj);
            }
        };
        LazyVerticalGrid.items(list.size(), null, null, new Function1<Integer, Object>() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$IconFontBrowserScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.ds.composables.IconFontBrowserScreenKt$IconFontBrowserScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$5
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyGridItemScope lazyGridItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyGridItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyGridItemScope lazyGridItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)539@23988L22:LazyGridDsl.kt#7791vq");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyGridItemScope) ? 4 : 2);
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
                    ComposerKt.traceEventStart(-1117249557, i3, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
                }
                String str = (String) list.get(i);
                composer.startReplaceGroup(1355566874);
                ComposerKt.sourceInformation(composer, "CN(key)*64@2465L6,65@2538L6,61@2337L616:IconFontBrowserScreen.kt#o4hur0");
                IIcon icon = iTypeface.getIcon(str);
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(AspectRatioKt.aspectRatio$default(BackgroundKt.m645backgroundbw27NRU(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(composer, 6).getExtraLarge()), 1.0f, false, 2, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer, 54);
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
                ComposerKt.sourceInformationMarkerStart(composer, 615522352, "C72@2848L51,73@2920L15:IconFontBrowserScreen.kt#o4hur0");
                UniconKt.m12227UniconfWhpE4E(icon, icon.getName(), null, 0L, false, 0, composer, 0, 60);
                TextKt.m2626Text4IGK_g(icon.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
